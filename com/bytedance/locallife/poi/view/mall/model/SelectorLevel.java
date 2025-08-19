package com.bytedance.locallife.poi.view.mall.model;

/* loaded from: classes38.dex */
public enum SelectorLevel {
    HEAD_TYPE("head_tab"),
    SECOND_TYPE("second_tab"),
    THIRD_TYPE("third_tab");

    public final String level;

    public final String getLevel() {
        return this.level;
    }

    SelectorLevel(String str) {
        this.level = str;
    }
}
