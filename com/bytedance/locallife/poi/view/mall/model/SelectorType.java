package com.bytedance.locallife.poi.view.mall.model;

/* loaded from: classes38.dex */
public enum SelectorType {
    NONE(-1),
    FLOOR(0),
    CATEGORY(1),
    SORT(2);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    SelectorType(int i) {
        this.value = i;
    }
}
