import {
  createContext,
  useContext,
  useState,
  useEffect,
  useCallback,
  ReactNode,
} from 'react';
import { CartItem, cartAPI } from '../api/api';
import { useAuth } from './AuthContext';

interface CartContextType {
  items: CartItem[];
  addToCart: (productId: number, quantity: number) => Promise<void>;
  updateQuantity: (itemId: number, quantity: number) => Promise<void>;
  removeItem: (itemId: number) => Promise<void>;
  clearCart: () => Promise<void>;
  refreshCart: () => Promise<void>;
  totalItems: number;
  totalPrice: number;
}

const CartContext = createContext<CartContextType | undefined>(undefined);

export function CartProvider({ children }: { children: ReactNode }) {
  const [items, setItems] = useState<CartItem[]>([]);
  const { user } = useAuth();

  const refreshCart = useCallback(async () => {
    if (user) {
      try {
        const response = await cartAPI.getItems(user.id);
        setItems(response.data);
      } catch {
        setItems([]);
      }
    } else {
      setItems([]);
    }
  }, [user]);

  useEffect(() => {
    refreshCart();
  }, [refreshCart]);

  const addToCart = async (productId: number, quantity: number) => {
    if (!user) return;
    await cartAPI.addItem(user.id, productId, quantity);
    await refreshCart();
  };

  const updateQuantity = async (itemId: number, quantity: number) => {
    await cartAPI.updateItem(itemId, quantity);
    await refreshCart();
  };

  const removeItem = async (itemId: number) => {
    await cartAPI.removeItem(itemId);
    await refreshCart();
  };

  const clearCart = async () => {
    if (!user) return;
    await cartAPI.clear(user.id);
    setItems([]);
  };

  const totalItems = items.reduce((sum, item) => sum + item.quantity, 0);
  const totalPrice = items.reduce(
    (sum, item) => sum + item.product.price * item.quantity,
    0
  );

  return (
    <CartContext.Provider
      value={{
        items,
        addToCart,
        updateQuantity,
        removeItem,
        clearCart,
        refreshCart,
        totalItems,
        totalPrice,
      }}
    >
      {children}
    </CartContext.Provider>
  );
}

export function useCart() {
  const context = useContext(CartContext);
  if (!context) {
    throw new Error('useCart must be used within a CartProvider');
  }
  return context;
}
