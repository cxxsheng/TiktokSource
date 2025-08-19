package com.bytedance.jarvis.experiencemap.deprecated.usersense.touch;

/* loaded from: classes14.dex */
public final class ShadowScroll {
    public static volatile ShadowScroll LIZ;

    public static ShadowScroll LIZ() {
        if (LIZ == null) {
            synchronized (ShadowScroll.class) {
                if (LIZ == null) {
                    LIZ = new ShadowScroll();
                }
            }
        }
        return LIZ;
    }
}
