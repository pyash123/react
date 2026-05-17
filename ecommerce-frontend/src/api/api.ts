import axios from 'axios';

const API_BASE_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080';

const api = axios.create({
  baseURL: `${API_BASE_URL}/api`,
  headers: {
    'Content-Type': 'application/json',
  },
});

export interface Product {
  id: number;
  name: string;
  description: string;
  price: number;
  imageUrl: string;
  category: string;
  stockQuantity: number;
  active: boolean;
}

export interface User {
  id: number;
  username: string;
  email: string;
  firstName: string;
  lastName: string;
  role: string;
  message: string;
}

export interface CartItem {
  id: number;
  user: User;
  product: Product;
  quantity: number;
}

export interface OrderItem {
  id: number;
  product: Product;
  quantity: number;
  priceAtPurchase: number;
}

export interface Order {
  id: number;
  user: User;
  items: OrderItem[];
  totalAmount: number;
  status: string;
  shippingAddress: string;
  shippingCity: string;
  shippingState: string;
  shippingZipCode: string;
  createdAt: string;
}

export const authAPI = {
  login: (username: string, password: string) =>
    api.post<User>('/auth/login', { username, password }),
  register: (data: {
    username: string;
    email: string;
    password: string;
    firstName: string;
    lastName: string;
  }) => api.post<User>('/auth/register', data),
};

export const productAPI = {
  getAll: () => api.get<Product[]>('/products'),
  getById: (id: number) => api.get<Product>(`/products/${id}`),
  getByCategory: (category: string) =>
    api.get<Product[]>(`/products/category/${category}`),
  search: (query: string) =>
    api.get<Product[]>(`/products/search?query=${query}`),
};

export const cartAPI = {
  getItems: (userId: number) => api.get<CartItem[]>(`/cart/${userId}`),
  addItem: (userId: number, productId: number, quantity: number) =>
    api.post<CartItem>(`/cart/${userId}`, { productId, quantity }),
  updateItem: (itemId: number, quantity: number) =>
    api.put<CartItem>(`/cart/item/${itemId}`, { quantity }),
  removeItem: (itemId: number) => api.delete(`/cart/item/${itemId}`),
  clear: (userId: number) => api.delete(`/cart/${userId}/clear`),
};

export const orderAPI = {
  create: (
    userId: number,
    data: {
      shippingAddress: string;
      shippingCity: string;
      shippingState: string;
      shippingZipCode: string;
    }
  ) => api.post<Order>(`/orders/${userId}`, data),
  getUserOrders: (userId: number) =>
    api.get<Order[]>(`/orders/user/${userId}`),
  getById: (orderId: number) => api.get<Order>(`/orders/${orderId}`),
};

export default api;
