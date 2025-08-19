package com.ss.bytertc.engine.video;

/* loaded from: classes31.dex */
public enum EffectTouchType {
    TOUCH_BEGAN(0),
    TOUCH_MOVED(1),
    TOUCH_STATIONARY(2),
    TOUCH_ENDED(3),
    TOUCH_CANCELED(4);

    public final int value;

    public int getValue() {
        return this.value;
    }

    EffectTouchType(int i) {
        this.value = i;
    }
}
