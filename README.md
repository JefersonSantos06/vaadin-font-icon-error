# Demo: FontIcon blowing up on iOS (Vaadin)

This project demonstrates a visual issue in Vaadin when using font-based icons (FontIcon / Font Awesome) on iOS (iPhone). The goal is to serve as a minimal reproducible example repository to open an issue in Vaadin.

## Problem summary
- Affected environment: iOS. The issue does not occur on desktop browsers or Android.
- Symptom: when a FontIcon is used directly inside components like Button or in layouts (e.g., HorizontalLayout), the icon “blows up” outside the container, taking up the entire screen or a large portion of it.
- Correct behavior: when the same icon is placed inside a <span>, the size and positioning are correct.

## How to reproduce
The project has three routes that show the same set of icons in different contexts:

1) Buttons (route "/" or "/buttons")
    - Class: com.example.application.views.ButtonView
    - The icons are used as the Button component’s icon.

2) Spans (route "/spans")
    - Class: com.example.application.views.SpanView
    - The icons are rendered inside a <span> element.

3) Direct (route "/direct")
    - Class: com.example.application.views.DirectView
    - The icons are added directly to the Layout.

## Environment where it was observed
- iOS 16 and 17, Safari and Chrome.