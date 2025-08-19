package com.bytedance.locallife.live.model;

/* loaded from: classes13.dex */
public enum CollectScene {
    Coupon(1),
    AutoCollect(2),
    Play(3),
    PopWindow(4);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    CollectScene(int i) {
        this.value = i;
    }
}
