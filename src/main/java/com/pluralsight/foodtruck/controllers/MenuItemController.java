package com.pluralsight.foodtruck.controllers;

import com.pluralsight.foodtruck.models.MenuItem;
import com.pluralsight.foodtruck.service.MenuItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

// Receives every request for /menu-items and decides the answer.
// Ticket 1: this class is not a controller yet.
// add the annotations to make this a REST controller
// add the annotation to make this controller the endpoint for the url
//     http://localhost:8080/menu-items
// add the annotation to allow requests from another origin
public class MenuItemController {
    // a menu item controller depends on the service layer
    private MenuItemService menuItemService;

    // add a constructor so that Spring hands over the menuItemService

    // add the annotation for a GET action
    //     GET http://localhost:8080/menu-items
    public List<MenuItem> getAll() {
        // return every menu item (200 OK)
        return null;
    }

    // add the annotation for a GET action; the url includes the id
    //     GET http://localhost:8080/menu-items/3
    public MenuItem getById(@PathVariable int id) {
        // return the menu item with this id (200 OK)
        // an unknown id answers 404 Not Found, with a message that names the id
        return null;
    }

    // add the annotation for a POST action
    //     POST http://localhost:8080/menu-items     body: a menu item
    public ResponseEntity<MenuItem> create(@RequestBody MenuItem menuItem) {
        // insert the menu item and return it, with its new id, with status 201 Created
        return null;
    }

    // add the annotation for a PUT action; the url includes the id
    //     PUT http://localhost:8080/menu-items/3     body: a menu item
    public MenuItem update(@PathVariable int id, @RequestBody MenuItem menuItem) {
        // replace every field of the menu item and return it (200 OK)
        // an unknown id answers 404 Not Found
        return null;
    }

    // add the annotation for a DELETE action; the url includes the id
    //     DELETE http://localhost:8080/menu-items/3
    public ResponseEntity<Void> delete(@PathVariable int id) {
        // delete the menu item and answer 204 No Content
        // an unknown id answers 404 Not Found
        return null;
    }
}
