# 🛍️ Online Khmer Shop

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-0095D5?style=for-the-badge&logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?style=for-the-badge&logo=android&logoColor=white)
![Material Design 3](https://img.shields.io/badge/Material%20Design%203-757575?style=for-the-badge&logo=materialdesign&logoColor=white)

**Online Khmer Shop** is a modern, native Android e-commerce application built with **Jetpack Compose**. It provides a seamless shopping experience for beauty and cosmetic products, featuring a clean UI, intuitive navigation, and a robust feature set tailored for the Khmer market.

---

## 📱 App Overview

The application is designed to offer a premium shopping experience with a focus on aesthetics and usability. It follows the **MVVM (Model-View-ViewModel)** architecture pattern to ensure code scalability and maintainability.

### Key Features

* **👋 Welcome & Onboarding**: Engaging onboarding screen with brand messaging and easy access to Sign In/Sign Up.
* **🏠 Dynamic Home Dashboard**:
  * **Promotional Banners**: Highlighted new collections and discounts.
  * **Category Browsing**: Easy access to Skincare, Makeup, Hair Care, and more.
  * **Featured Products**: Curated list of top-rated items.
  * **Personalized Recommendations**: Tailored product suggestions.
* **🧴 Product Details**: Rich product visualization with image carousels, detailed descriptions, seller info, and ratings.
* **🛒 Shopping Cart**: Comprehensive cart management with quantity adjustments and pricing summaries (Subtotal, Delivery Fee, Tax).
* **❤️ Wishlist**: Save favorite items for later.
* **🔔 Notifications**: Stay updated with order status and promotions.
* **👤 User Profile**: Manage account settings, orders, and addresses.

---

## 🛠️ Tech Stack

* **Language**: [Kotlin](https://kotlinlang.org/) (JVM 21+)
* **UI Toolkit**: [Jetpack Compose](https://developer.android.com/jetpack/compose) (Modern, declarative UI)
* **Navigation**: [Navigation Component](https://developer.android.com/guide/navigation) (Type-safe, graph-based navigation)
* **Architecture**: MVVM (Model-View-ViewModel)
* **Icons**: Material Icons Extended

---

## 🎨 UI/UX Design System

The app utilizes a vibrant and trustworthy color palette to enhance user engagement.

### Color Palette

| Color Name | Hex Code | Usage |
| :--- | :--- | :--- |
| **Primary Green** | `#4CAF50` | CTA Buttons (Buy Now, Checkout), Active States |
| **Accent Orange** | `#FF9800` | Promotional Banners, Highlights |
| **Rating Yellow** | `#FFC107` | Star Ratings, Reviews |
| **Text Dark** | `#212121` | Primary Headings, Titles |
| **Text Light** | `#757575` | Secondary Text, Descriptions |
| **Divider** | `#BDBDBD` | Borders, Separators |
| **Background** | `#FFFFFF` | Clean White Backgrounds |

---

## 🚀 Getting Started

Follow these instructions to get a copy of the project up and running on your local machine for development and testing purposes.

### Prerequisites

* **Android Studio**: Ladybug or newer (recommended for Compose previews).
* **JDK**: Java Development Kit 17 or 21.
* **Android SDK**: API Level 24 (Min) to 34 (Target).

### Installation

1. **Clone the repository**

    ```bash
    git clone https://github.com/sisovin/OnlineKhmerShop.git
    ```

2. **Open in Android Studio**
    * Launch Android Studio.
    * Select "Open" and navigate to the cloned directory.
3. **Sync Gradle**
    * Allow Android Studio to download dependencies and sync the project.
4. **Run the App**
    * Connect an Android device or start an Emulator.
    * Click the **Run** button (▶️) or press `Shift + F10`.

---

## 📂 Project Structure

```
com.peanech.onlinekhmershop
├── domain
│   └── model          # Data classes (Product, Category, etc.)
├── ui
│   ├── navigation     # Navigation graph and route definitions
│   ├── presentation   # UI Screens and Composables
│   │   ├── auth       # Sign In / Sign Up
│   │   ├── cart       # Cart Screen
│   │   ├── detail     # Product Detail Screen
│   │   ├── home       # Home Screen & Dashboard
│   │   ├── list       # See All Lists (Categories, Products)
│   │   ├── notification # Notifications Screen
│   │   ├── profile    # User Profile
│   │   ├── welcome    # Welcome/Onboarding
│   │   └── wishlist   # Wishlist Screen
│   └── theme          # Theme, Color, Type definitions
└── MainActivity.kt    # Application Entry Point
```

---

## 🤝 Contributing

Contributions are what make the open-source community such an amazing place to learn, inspire, and create. Any contributions you make are **greatly appreciated**.

1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 📄 License

Distributed under the MIT License. See `LICENSE` for more information.

---

<p align="center">
  Built with ❤️ by Peanech
</p>
