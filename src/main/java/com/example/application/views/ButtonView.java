package com.example.application.views;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouteAlias;
import org.jetbrains.annotations.NotNull;

@PageTitle("Buttons")
@Route("")
@RouteAlias("buttons")
@Menu(order = 0)
public class ButtonView extends HorizontalLayout {

    public ButtonView() {
        this.add(
                createButton(FontAwesome.FA_CALENDAR),
                createButton(FontAwesome.FA_HOUSE),
                createButton(FontAwesome.FA_FILE),
                createButton(FontAwesome.FA_USER)
        );
    }

    @NotNull
    private static Button createButton(final FontAwesome font) {
        final var button = new Button();
        button.setIcon(font.create());
        button.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);
        return button;
    }
}
