package com.facebook.common.time;

import X.InterfaceC1885000z2l;
import android.os.SystemClock;

/* loaded from: classes32.dex */
public class AwakeTimeSinceBootClock implements InterfaceC1885000z2l {
    public static final AwakeTimeSinceBootClock INSTANCE = new AwakeTimeSinceBootClock();

    public static AwakeTimeSinceBootClock get() {
        return INSTANCE;
    }

    @Override // X.InterfaceC1885000z2l
    public long now() {
        return SystemClock.uptimeMillis();
    }
}
