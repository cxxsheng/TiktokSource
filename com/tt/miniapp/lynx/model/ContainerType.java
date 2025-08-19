package com.tt.miniapp.lynx.model;

/* loaded from: classes43.dex */
public enum ContainerType {
    LYNX_PAGE("lynx_page"),
    LYNX_POPUP("lynx_popup"),
    LYNX_CARD("lynx_card"),
    NATIVE_COMP("native_comp");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    ContainerType(String str) {
        this.value = str;
    }
}
