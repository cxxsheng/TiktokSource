package com.ss.android.ugc.aweme.framework.services.dyext.utils;

import com.GlobalProxyLancet;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* loaded from: classes5.dex */
public final class CoroutineExtKt {
    public static final CoroutineScope createCoroutineScope() {
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        return CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault().plus(completableJobJob$default).plus(new CoroutineExtKt$createCoroutineScope$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key)).plus(new CoroutineName("ServiceManagerExt")));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.coroutines.CoroutineContext getCallCoroutineContext(kotlinx.coroutines.CoroutineScope r2, android.os.Handler r3) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r1 = 0
            if (r3 != 0) goto L18
            android.os.Looper r0 = android.os.Looper.myLooper()
            if (r0 == 0) goto L20
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r3 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            r3.<init>(r0)
            java.lang.String r0 = "CoroutineExtKt_getCallCoroutineContext"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r3, r0)
        L18:
            r0 = 1
            kotlinx.coroutines.android.HandlerDispatcher r0 = kotlinx.coroutines.android.HandlerDispatcherKt.from$default(r3, r1, r0, r1)
            if (r0 == 0) goto L20
            return r0
        L20:
            kotlin.coroutines.CoroutineContext r0 = r2.getCoroutineContext()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.framework.services.dyext.utils.CoroutineExtKt.getCallCoroutineContext(kotlinx.coroutines.CoroutineScope, android.os.Handler):kotlin.coroutines.CoroutineContext");
    }
}
