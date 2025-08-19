package com.bytedance.sysmonitor.monitors;

import X.AbstractC1263610isW;

/* loaded from: classes21.dex */
public class GLMonitor extends AbstractC1263610isW {
    public static volatile GLMonitor LIZ;

    public static native void nPrint(String str);

    public static native void nStart(int i, String str);

    public static native void nStop();

    @Override // X.AbstractC1263610isW
    public final void stop() {
        super.stop();
        if (AbstractC1263610isW.loadLibrary()) {
            nStop();
        }
    }

    public static synchronized GLMonitor LIZ() {
        if (LIZ == null) {
            synchronized (GLMonitor.class) {
                LIZ = new GLMonitor();
            }
        }
        return LIZ;
    }

    @Override // X.AbstractC1263610isW
    public final void print(String str) {
        super.print(str);
        if (AbstractC1263610isW.loadLibrary()) {
            nPrint(str);
        }
    }

    @Override // X.AbstractC1263610isW
    public final void start(int i, String str) {
        super.start(i, str);
        if (AbstractC1263610isW.loadLibrary()) {
            nStart(i, str);
        }
    }
}
