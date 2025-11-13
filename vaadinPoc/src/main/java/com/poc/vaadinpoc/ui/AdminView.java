package com.poc.vaadinpoc.ui;

import com.poc.vaadinpoc.backend.Book;
import com.poc.vaadinpoc.backend.BookService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import jakarta.annotation.security.RolesAllowed;
import org.vaadin.crudui.crud.impl.GridCrud;

@Route("admin")
@RolesAllowed("ADMIN")
public class AdminView extends VerticalLayout {

    public AdminView(BookService bookService) {

        var gridCrud = new GridCrud<>(Book.class, bookService);

        gridCrud.getGrid().setColumns("title", "published", "rating");
        gridCrud.getCrudFormFactory().setVisibleProperties("title", "published", "rating");
        add(new H1("Admin View"));
        add(gridCrud);

        var grid = new Grid<>(Book.class, false);
        grid.addColumn(Book::getTitle).setHeader("Title");
        grid.addColumn(Book::getPublished).setHeader("Published");
        grid.addColumn(Book::getRating).setHeader("Rating");
        grid.addComponentColumn(book -> new Button(new Icon(VaadinIcon.TOOLS))).setHeader("RequestDeployment");
        grid.setItems(bookService.findAll());
        add(grid);
    }
}
