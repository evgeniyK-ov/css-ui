package ru.cpm.css.ui.view;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "setting", layout = MainView.class)
@PageTitle("Настройки")
public class SettingView extends VerticalLayout {

  public SettingView() {
    add("Настройки приложения");
  }

}
