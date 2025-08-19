package com.lynx.animax.util;

import X.C1518550pVi;
import X.InterfaceC2338771Ga0;
import com.lynx.animax.base.bridge.ReadableMap;

/* loaded from: classes48.dex */
public class AnimaXMetricsCallback {
    public final InterfaceC2338771Ga0 LIZ;
    public final String LIZIZ;

    public AnimaXMetricsCallback(InterfaceC2338771Ga0 interfaceC2338771Ga0, String str) {
        this.LIZ = interfaceC2338771Ga0;
        this.LIZIZ = str;
    }

    public void onMetricsReady(ReadableMap readableMap, ReadableMap readableMap2) {
        this.LIZ.LIZJ(new C1518550pVi(readableMap, readableMap2, this.LIZIZ));
    }
}
