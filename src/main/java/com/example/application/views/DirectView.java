package com.example.application.views;

import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.Menu;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@PageTitle("Direct")
@Route("direct")
@Menu(order = 2)
public class DirectView extends HorizontalLayout {

    public DirectView() {
        this.add(
                FontAwesome.FA_CALENDAR.create(),
                FontAwesome.FA_HOUSE.create(),
                FontAwesome.FA_FILE.create(),
                FontAwesome.FA_USER.create()
        );
    }
}
