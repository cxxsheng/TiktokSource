package com.ss.bytertc.engine.data;

/* loaded from: classes8.dex */
public enum SEICountPerFrame {
    SEI_COUNT_PER_FRAME_SINGLE(0),
    SEI_COUNT_PER_FRAME_MULTI(1);

    public int value;

    public int value() {
        return this.value;
    }

    public static SEICountPerFrame fromId(int i) {
        for (SEICountPerFrame sEICountPerFrame : values()) {
            if (sEICountPerFrame.value() == i) {
                return sEICountPerFrame;
            }
        }
        return null;
    }

    SEICountPerFrame(int i) {
        this.value = i;
    }
}
