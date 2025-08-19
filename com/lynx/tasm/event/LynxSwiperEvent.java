package com.lynx.tasm.event;

/* loaded from: classes7.dex */
public class LynxSwiperEvent extends LynxDetailEvent {
    public void setScrollParmas(int i) {
        addDetail("current", Integer.valueOf(i));
    }

    public LynxSwiperEvent(int i, String str) {
        super(i, str);
    }

    public static LynxSwiperEvent createSwiperEvent(int i, String str) {
        return new LynxSwiperEvent(i, str);
    }
}
