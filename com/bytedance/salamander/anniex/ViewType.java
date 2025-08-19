package com.bytedance.salamander.anniex;

/* loaded from: classes49.dex */
public enum ViewType {
    Page(0),
    Popup(1),
    Card(2);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    ViewType(long j) {
        this.value = j;
    }
}
