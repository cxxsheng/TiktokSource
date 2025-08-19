package com.bytedance.helios.mark.proxy;

/* loaded from: classes3.dex */
public final class SensitiveMarkEnable {
    public static final SensitiveMarkEnable INSTANCE = new SensitiveMarkEnable();
    public static boolean enable;

    public final boolean getEnable() {
        return enable;
    }

    public final void enable(boolean z) {
        enable = z;
    }

    public final void setEnable(boolean z) {
        enable = z;
    }
}
