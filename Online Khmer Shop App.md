Here's a comprehensive **UI/UX Design Specification Document** for my OnlineKhmerShop (com.peanech.onlinekhmershop), using **Jetpack Compose**, **Navigation Component**, and **Native Android practices**.

---

## 🧾 Online Khmer Shop — UI/UX Design Specification

### 📌 Development Stack
- **Language**: Kotlin / Java (JVM 21+)
- **UI Toolkit**: Jetpack Compose (replacing XML layouts)
- **Navigation**: Navigation Component (structured graph-based navigation)
- **Architecture**: MVVM recommended for state management and composable separation

---

## 🎨 Color Scheme Reference (from attached image)
| Element | Color | Usage |
|--------|-------|-------|
| Primary Green | `#4CAF50` | CTA buttons ("Let's Get Started", "Buy Now", "Checkout") |
| Accent Orange | `#FF9800` | Promotional banners, highlights |
| Background White | `#FFFFFF` | Screen backgrounds |
| Text Dark Gray | `#212121` | Primary text |
| Text Light Gray | `#757575` | Secondary text, descriptions |
| Divider Gray | `#BDBDBD` | Separators, borders |
| Rating Yellow | `#FFC107` | Star ratings |

---

## 🖼️ 1. Welcome Screen

### Purpose
First-time user onboarding with brand messaging and CTA.

### Layout
- **Portrait image** (centered top)
- **Promotional text stack**:
  - "Unveiling a World Beauty & Cosmetic Products!"
  - "Browse the latest styles from top brands"
  - "Get personalized recommendations"
  - "Enjoy fast, free shipping"
- **CTA Button**: "Let's Get Started"
  - Color: Primary Green `#4CAF50`
  - Shape: Rounded corners
  - Typography: Bold, white text
- **Link**: "Already have an account? Sign In"
  - Placement: Bottom center
  - Style: Underlined, Text Light Gray

### UX Notes
- Use `AnimatedVisibility` for fade-in transitions
- Ensure accessibility with contrast ratios and TalkBack support

---

## 🏠 2. Home Screen

### Purpose
Landing page for logged-in users with product discovery.

### Sections

#### 🔶 Banner
- "New Collection" with **50% discount** promo
- Background: Accent Orange `#FF9800`
- Typography: Bold white text
- Optional: `HorizontalPager` for rotating banners

#### 🗂️ Categories
- Grid layout (2x2 or horizontal scroll)
- Items: Skincare, Make up, Hair Care, Parlunes
- Icons or thumbnails with labels
- Card background: Light Gray or White with subtle shadow

#### 🌟 Featured Products
- Horizontal scroll list
- Cards with:
  - Product image
  - Name
  - Price
  - Rating (stars in Rating Yellow `#FFC107`)
- Example: "edu perfume" — $250, 4.6 stars

#### 🎯 Recommendations
- Vertical list or grid
- Similar layout to featured products
- Personalized based on user profile

### UX Notes
- Use `LazyColumn` and `LazyRow` for performance
- Integrate `rememberScrollState` for smooth UX
- Consider `SwipeRefresh` for pull-to-refresh

---

## 🧴 3. Product Detail Screen

### Purpose
Showcase product with rich visuals and purchase CTA.

### Layout
- **Product Image**: Centered, surrounded by decorative leaves
- **Seller Info**: "Seller: Jemmy Hanks"
- **Carousel**: Horizontal image slider (`Pager`)
- **Description**: Scrollable text block
- **Buy Now Button**:
  - Label: "Buy Now"
  - Color: Primary Green `#4CAF50`
  - Typography: Bold white
  - Shape: Rounded corners

### UX Notes
- Use `ModalBottomSheet` for extended details or reviews
- Animate carousel transitions with `AnimatedContent`

---

## 🛒 4. Cart Screen

### Purpose
Review and finalize purchases.

### Layout
- **Title**: "My Cart"
- **Item List**:
  - Product name, quantity, price
  - Example:
    - Jean Ceat: $48 (2 units)
    - Pink singlet: $28 (1 unit)
- **Pricing Summary**:
  - Subtotal
  - Fee Delivery
  - Total Tax
  - Total
- **Checkout Button**:
  - Label: "Checkout"
  - Color: Primary Green `#4CAF50`
  - Typography: Bold white
  - Shape: Rounded corners

### UX Notes
- Use `LazyColumn` for item list
- Animate item removal with `AnimatedVisibility`
- Consider `Snackbar` for cart updates

---

## 🧭 Navigation Structure

| Screen | Route Name |
|--------|------------|
| Welcome | `welcome_screen` |
| Home | `home_screen` |
| Product Detail | `product_detail_screen` |
| Cart | `cart_screen` |

- Use `NavHost` and `NavController` for screen transitions
- Pass product ID or cart state via `navArguments`

---
