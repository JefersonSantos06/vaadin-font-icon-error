package com.example.application.views;

import com.vaadin.flow.component.icon.FontIcon;

public enum FontAwesome {
    FA_HOUSE("fa-house"),
    FA_CIRCLE_USER("fa-circle-user"),
    FA_IMAGE("fa-image"),
    FA_FILE("fa-file"),
    FA_CAMERA("fa-camera"),
    FA_CALENDAR("fa-calendar"),
    FA_USER("fa-user"),
    ;

    private final String iconClass;

    FontAwesome(final String iconClass) {
        this.iconClass = iconClass;
    }

    public FontIcon create() {
        return new FontIcon("fa-solid", this.iconClass);
    }
}