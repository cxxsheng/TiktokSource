package com.bytedance.api_control.event;

import com.bytedance.bpea.basics.CertContext;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ExceptionReporter {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Throwable th, PrivacyEventLegacy privacyEventLegacy) {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        String name = threadCurrentThread.getName();
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ExceptionReporter$reportMonitorInvokeException$1(th, "monitor_api_end_exception", privacyEventLegacy, name));
    }

    public static void LIZ(String str, Throwable th, CertContext certContext) {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        String name = threadCurrentThread.getName();
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ExceptionReporter$reportBPEAInvokeException$1(th, str, certContext, name));
    }
}
