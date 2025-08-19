package com.bytedance.kmp.live.ug.livetab.skylight.tabs;

/* loaded from: classes54.dex */
public enum MultiTabScene {
    REVISIT_MULTI_TAB("tab"),
    TOP_BAR("tab_top");

    public final String scene;

    public final String getScene() {
        return this.scene;
    }

    MultiTabScene(String str) {
        this.scene = str;
    }
}
