package com.ua.amazonua.domain;

/**
 * Одна характеристика товару: назва + значення (напр. "Колір" → "Чорний").
 *
 * ШАР: domain. Окремий файл (а не вкладений клас) — один тип = один файл,
 * щоб структуру було видно з дерева пакетів.
 */
public class Characteristic {

    private String title;
    private String value;

    public Characteristic() {
    }

    public Characteristic(String title, String value) {
        this.title = title;
        this.value = value;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
