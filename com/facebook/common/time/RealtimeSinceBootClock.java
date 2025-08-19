package com.facebook.common.time;

import X.InterfaceC1885000z2l;
import android.os.SystemClock;

/* loaded from: classes32.dex */
public class RealtimeSinceBootClock implements InterfaceC1885000z2l {
    public static final RealtimeSinceBootClock INSTANCE = new RealtimeSinceBootClock();

    public static RealtimeSinceBootClock get() {
        return INSTANCE;
    }

    @Override // X.InterfaceC1885000z2l
    public long now() {
        return SystemClock.elapsedRealtime();
    }
}
