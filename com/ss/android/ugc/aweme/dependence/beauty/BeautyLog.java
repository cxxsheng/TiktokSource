package com.ss.android.ugc.aweme.dependence.beauty;

import X.InterfaceC1393910mGg;

/* loaded from: classes24.dex */
public final class BeautyLog {
    public static final BeautyLog LIZ = new BeautyLog();
    public static InterfaceC1393910mGg LIZIZ;

    public static void LIZIZ(String str) {
        InterfaceC1393910mGg interfaceC1393910mGg = LIZIZ;
        if (interfaceC1393910mGg != null) {
            interfaceC1393910mGg.i(str);
        }
    }

    public static void LIZJ(String str) {
        InterfaceC1393910mGg interfaceC1393910mGg = LIZIZ;
        if (interfaceC1393910mGg != null) {
            interfaceC1393910mGg.w(str);
        }
    }

    public final void e(String str) {
        InterfaceC1393910mGg interfaceC1393910mGg = LIZIZ;
        if (interfaceC1393910mGg != null) {
            interfaceC1393910mGg.e(str);
        }
    }

    public static void LIZ(Throwable th) {
        InterfaceC1393910mGg interfaceC1393910mGg = LIZIZ;
        if (interfaceC1393910mGg != null) {
            interfaceC1393910mGg.LIZ(th);
        } else {
            if (th == null) {
                return;
            }
            th.getMessage();
        }
    }
}
