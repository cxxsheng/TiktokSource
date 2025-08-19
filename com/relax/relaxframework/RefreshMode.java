package com.relax.relaxframework;

/* loaded from: classes16.dex */
public enum RefreshMode {
    None("none"),
    Page("page"),
    Fold("fold");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    RefreshMode(String str) {
        this.value = str;
    }
}
