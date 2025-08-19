package com.bytedance.sysmonitor.monitors;

import X.AbstractC1263610isW;

/* loaded from: classes21.dex */
public class GLBufferMonitor extends AbstractC1263610isW {
    public static volatile GLBufferMonitor sInstance;

    public static native void nPrint(String str);

    public static native void nStart(int i, String str);

    public static native void nStop();

    @Override // X.AbstractC1263610isW
    public void stop() {
        super.stop();
        if (AbstractC1263610isW.loadLibrary()) {
            nStop();
        }
    }

    public static synchronized GLBufferMonitor getInstance() {
        if (sInstance == null) {
            synchronized (GLBufferMonitor.class) {
                sInstance = new GLBufferMonitor();
            }
        }
        return sInstance;
    }

    @Override // X.AbstractC1263610isW
    public void print(String str) {
        super.print(str);
        if (AbstractC1263610isW.loadLibrary()) {
            nPrint(str);
        }
    }

    @Override // X.AbstractC1263610isW
    public void start(int i, String str) {
        super.start(i, str);
        if (AbstractC1263610isW.loadLibrary()) {
            nStart(i, str);
        }
    }
}
