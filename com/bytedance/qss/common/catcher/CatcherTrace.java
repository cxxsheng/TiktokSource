package com.bytedance.qss.common.catcher;

import X.C03IG;
import X.InterfaceC1236280iAR;
import kotlin.jvm.functions.Function0;

/* loaded from: classes21.dex */
public class CatcherTrace {
    public static void reportThrowable(Throwable th, String str, String str2, String str3, String str4) {
        Object objInvoke;
        try {
            Function0<Object> function0 = C03IG.LIZ.get(InterfaceC1236280iAR.class);
            if (function0 != null) {
                objInvoke = function0.invoke();
            } else {
                objInvoke = null;
            }
            if (!(objInvoke instanceof InterfaceC1236280iAR)) {
                objInvoke = null;
            }
            InterfaceC1236280iAR interfaceC1236280iAR = (InterfaceC1236280iAR) objInvoke;
            if (interfaceC1236280iAR != null) {
                interfaceC1236280iAR.reportInfo(str, str2, str3, th, str4);
            }
        } catch (Throwable unused) {
        }
    }
}
