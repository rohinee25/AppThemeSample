# Status Bar Theming Guide

This document explains how status bar color is set in this Android application using both **XML themes** and **Java code**.

## Overview

The status bar color can be customized in two ways:
1. **XML Theme** - Defined in `themes.xml` (applies app-wide)
2. **Java Code** - Programmatically set in `MainActivity.java` (per-activity control)

---

## 1. XML Theme Configuration

### Files Modified:

#### `res/values/colors.xml`
Added custom status bar colors:
```xml
<color name="status_bar_color">#FF1976D2</color> <!-- Material Blue -->
<color name="status_bar_color_dark">#FF0D47A1</color> <!-- Dark Blue for night mode -->
```

#### `res/values/themes.xml`
Set status bar color in the app theme:
```xml
<item name="android:statusBarColor">@color/status_bar_color</item>
<item name="android:windowTranslucentStatus">false</item>
<item name="android:windowDrawsSystemBarBackgrounds">true</item>
```

#### `res/values-night/themes.xml`
Different status bar color for dark mode:
```xml
<item name="android:statusBarColor">@color/status_bar_color_dark</item>
```

---

## 2. Java Code Configuration

### MainActivity.java

The `setStatusBarColor()` method demonstrates programmatic control:

```java
private void setStatusBarColor() {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
        Window window = getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        
        // Set status bar color
        window.setStatusBarColor(ContextCompat.getColor(this, R.color.status_bar_color));
    }
}
```

### Key Points:

- **API Level Check**: Status bar customization requires API 21+ (Lollipop)
- **Window Flags**: `FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS` allows custom status bar colors
- **ContextCompat**: Safely retrieves color resources

---

## 3. Which Method Takes Precedence?

**Java code overrides XML theme settings** when both are present.

In this app:
- XML theme sets the default status bar color
- Java code in `MainActivity.onCreate()` can override it programmatically

---

## 4. Customization Options

### Change Status Bar Color

**Option A - Edit colors.xml:**
```xml
<color name="status_bar_color">#YOUR_COLOR_HERE</color>
```

**Option B - Modify Java code:**
```java
window.setStatusBarColor(Color.parseColor("#YOUR_COLOR_HERE"));
```

### Make Status Bar Translucent

```java
window.addFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
```

### Change Icon Color (Light/Dark Icons)

For **dark icons** on light status bar (API 23+):
```java
if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
    window.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
}
```

For **light icons** on dark status bar:
```java
window.getDecorView().setSystemUiVisibility(0); // Remove the flag
```

---

## 5. Best Practices

1. ✅ **Use XML themes** for consistent app-wide status bar colors
2. ✅ **Use Java code** when you need different colors per activity or dynamic changes
3. ✅ Always check API level before setting status bar properties
4. ✅ Ensure good contrast between status bar and icons
5. ✅ Test on both light and dark modes

---

## 6. File Structure

```
app/src/main/
├── java/me/rohinee/samplethemeapp/
│   └── MainActivity.java              # Java code for status bar
├── res/
│   ├── layout/
│   │   └── activity_main.xml          # Main activity layout
│   ├── values/
│   │   ├── colors.xml                 # Color definitions
│   │   └── themes.xml                 # Light theme with status bar
│   └── values-night/
│       └── themes.xml                 # Dark theme with status bar
└── AndroidManifest.xml                # App configuration
```

---

## 7. Testing

Run the app and observe:
- Status bar color changes to Material Blue (#1976D2)
- In night mode, it changes to Dark Blue (#0D47A1)
- Icons in status bar remain visible with good contrast

---

## 8. Troubleshooting

**Status bar not changing?**
- Check minimum SDK version is 21+ in `build.gradle`
- Verify theme is applied in `AndroidManifest.xml`
- Ensure `android:windowDrawsSystemBarBackgrounds` is true

**Icons not visible?**
- Adjust icon color using `SYSTEM_UI_FLAG_LIGHT_STATUS_BAR`
- Choose darker status bar color for light icons

---

## Summary

✨ This app demonstrates **both XML and Java approaches** to status bar theming, giving you flexibility to:
- Set a default app-wide color via XML themes
- Override it per-activity with Java code
- Support light and dark modes automatically

Happy theming! 🎨
