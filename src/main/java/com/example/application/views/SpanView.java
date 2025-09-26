package com.example.application.views;

import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import org.jetbrains.annotations.NotNull;

@PageTitle("Span")
@Route("spans")
@Menu(order = 1)
public class SpanView extends HorizontalLayout {

    public SpanView() {
        this.add(
                createSpan(FontAwesome.FA_CALENDAR),
                createSpan(FontAwesome.FA_HOUSE),
                createSpan(FontAwesome.FA_FILE),
                createSpan(FontAwesome.FA_USER)
        );
    }

    @NotNull
    private static Span createSpan(final FontAwesome font) {
        return new Span(font.create());
    }
}
