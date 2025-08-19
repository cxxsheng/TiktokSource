package com.bytedance.locallife.cube.api.config;

/* loaded from: classes32.dex */
public enum ApplicableScene {
    ALL(0),
    SMART_PRERENDER(1),
    INPAGE_PRELOAD(2);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    ApplicableScene(int i) {
        this.value = i;
    }
}
