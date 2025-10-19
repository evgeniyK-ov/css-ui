package ru.cpm.css.ui.view;

import com.vaadin.flow.component.accordion.Accordion;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLink;

@Route("") // Корневой URL
@PageTitle("Главная страница")
public class MainView extends AppLayout {

  public MainView() {
    createHeader();
    createDrawer();

  }

  private void createHeader() {
    H1 logo = new H1("Мое приложение");
    logo.addClassNames("text-l", "m-m");

    HorizontalLayout header = new HorizontalLayout(
        new DrawerToggle(),
        logo
    );

    header.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.CENTER);
    header.setWidth("100%");
    header.addClassNames("py-0", "px-m");

    addToNavbar(header);
  }

  private void createDrawer() {
    Accordion accordion = new Accordion();
    accordion.setWidthFull();
    accordion.add("Главное", createMain());
    accordion.add("Настройки", createSetting());
    addToDrawer(accordion);
  }

  VerticalLayout createMain() {
    VerticalLayout drawerLayout = new VerticalLayout();

    drawerLayout.add(
        new RouterLink("Основная функциональность", SettingView.class)
    );
    return drawerLayout;
  }

  VerticalLayout createSetting() {
    VerticalLayout drawerLayout = new VerticalLayout();

    drawerLayout.add(
        new RouterLink("Настройки", SettingView.class),
        new RouterLink("Пользователи", SettingView.class)
    );
    return drawerLayout;
  }

}
