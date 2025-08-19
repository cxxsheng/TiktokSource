package com.ss.android.ttve.nativePort;

import X.InterfaceC1765290vvg;

/* loaded from: classes30.dex */
public class TEAudioMetricsCallback {
    public InterfaceC1765290vvg listener;

    public void setListener(Object obj) {
        this.listener = (InterfaceC1765290vvg) obj;
    }

    public static boolean onProgressChanged(Object obj, int i, float f, String str) {
        TEAudioMetricsCallback tEAudioMetricsCallback;
        InterfaceC1765290vvg interfaceC1765290vvg;
        if ((obj instanceof TEAudioMetricsCallback) && (tEAudioMetricsCallback = (TEAudioMetricsCallback) obj) != null && (interfaceC1765290vvg = tEAudioMetricsCallback.listener) != null && interfaceC1765290vvg.LIZ()) {
            return true;
        }
        return false;
    }
}
