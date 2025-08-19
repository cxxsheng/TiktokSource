package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import X.C2081507ys;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;

@ABKey("ec_opt_host_keep_alive")
/* loaded from: classes54.dex */
public final class EcomPreConnectExperiment {
    public static boolean LIZIZ;

    @Group(isDefault = true, value = "关闭电商域名保活")
    public static final C2081507ys LIZ = new C2081507ys(null, null, null, null);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((EcomPreConnectExperiment$VALUE$2) new Function0<C2081507ys>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment$VALUE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C2081507ys invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                C2081507ys c2081507ys = EcomPreConnectExperiment.LIZ;
                C2081507ys c2081507ys2 = (C2081507ys) aBManager.getValueSafely(true, "ec_opt_host_keep_alive", 31744, C2081507ys.class, c2081507ys);
                if (c2081507ys2 == null) {
                    C2081507ys c2081507ys3 = EcomPreConnectExperiment.LIZ;
                } else {
                    c2081507ys = c2081507ys2;
                }
                EcomPreConnectExperiment.LIZIZ = true;
                return c2081507ys;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.pre15.EcomPreConnectExperiment$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C2081507ys c2081507ys4 = EcomPreConnectExperiment.LIZ;
                return EcomPreConnectExperiment.LIZ;
            }
        }
    });

    @JvmStatic
    public static final Object LIZ(Continuation<? super C2081507ys> continuation) {
        if (LIZIZ) {
            return LIZJ.getValue();
        }
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), new EcomPreConnectExperiment$config$2(null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZIZ(kotlin.coroutines.Continuation<? super java.lang.Boolean> r5) {
        /*
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment$isEnable$1
            if (r0 == 0) goto L43
            r4 = r5
            com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment$isEnable$1 r4 = (com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment$isEnable$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L43
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L37
            if (r0 != r1) goto L49
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            X.07ys r3 = (X.C2081507ys) r3
            java.lang.Integer r0 = r3.LIZIZ()
            if (r0 == 0) goto L35
            int r0 = r0.intValue()
            if (r0 != r1) goto L35
        L30:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
            return r0
        L35:
            r1 = 0
            goto L30
        L37:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.label = r1
            java.lang.Object r3 = LIZ(r4)
            if (r3 != r2) goto L22
            return r2
        L43:
            com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment$isEnable$1 r4 = new com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment$isEnable$1
            r4.<init>(r5)
            goto L12
        L49:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment.LIZIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super java.lang.Boolean> r5) {
        /*
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment$needMatchPortrait$1
            if (r0 == 0) goto L43
            r4 = r5
            com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment$needMatchPortrait$1 r4 = (com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment$needMatchPortrait$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L43
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L37
            if (r0 != r1) goto L49
            kotlin.ResultKt.throwOnFailure(r3)
        L22:
            X.07ys r3 = (X.C2081507ys) r3
            java.lang.Integer r0 = r3.LJI()
            if (r0 == 0) goto L35
            int r0 = r0.intValue()
            if (r0 != r1) goto L35
        L30:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
            return r0
        L35:
            r1 = 0
            goto L30
        L37:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.label = r1
            java.lang.Object r3 = LIZ(r4)
            if (r3 != r2) goto L22
            return r2
        L43:
            com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment$needMatchPortrait$1 r4 = new com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment$needMatchPortrait$1
            r4.<init>(r5)
            goto L12
        L49:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.preconnect.EcomPreConnectExperiment.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
