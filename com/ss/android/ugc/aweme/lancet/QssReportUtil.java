package com.ss.android.ugc.aweme.lancet;

import X.C03IG;
import X.InterfaceC1236270iAQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class QssReportUtil {
    public static final QssReportUtil INSTANCE = new QssReportUtil();

    @JvmStatic
    public static final void findChildThreadDoViewReport(String stacktrace_message) {
        Object objInvoke;
        Intrinsics.checkNotNullParameter(stacktrace_message, "stacktrace_message");
        try {
            Function0<Object> function0 = C03IG.LIZ.get(InterfaceC1236270iAQ.class);
            if (function0 != null) {
                objInvoke = function0.invoke();
            } else {
                objInvoke = null;
            }
            if (!(objInvoke instanceof InterfaceC1236270iAQ)) {
                objInvoke = null;
            }
            InterfaceC1236270iAQ interfaceC1236270iAQ = (InterfaceC1236270iAQ) objInvoke;
            if (interfaceC1236270iAQ != null) {
                interfaceC1236270iAQ.reportInfo("ProxyDecorView", stacktrace_message);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.la.QssReportUtil", "findChildThreadDoViewReport", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
