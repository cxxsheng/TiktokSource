package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("app_background_fast_switch_ab")
/* loaded from: classes21.dex */
public final class AppBackgroundSwitchAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AppBackgroundSwitchAB$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.AppBackgroundSwitchAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = AppBackgroundSwitchAB.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "app_background_fast_switch_ab", "com/ss/android/ugc/aweme/experiment/AppBackgroundSwitchAB", "default"));
        }
    });
    public static final PublishSubject<Boolean> LIZIZ;
    public static final AtomicBoolean LIZJ;
    public static final Lazy LIZLLL;
    public static long LJ;
    public static int LJFF;
    public static boolean LJI;

    public static int LIZIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    static {
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZIZ = publishSubjectCreate;
        LIZJ = new AtomicBoolean(false);
        LIZLLL = LazyKt__LazyJVMKt.lazy((AppBackgroundSwitchAB$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.experiment.AppBackgroundSwitchAB$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AppBackgroundSwitchAB$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static io.reactivex.Observable LIZ() {
        /*
            boolean r0 = X.C440180H7t.LIZJ()
            if (r0 == 0) goto L5c
            int r0 = LIZIZ()
            if (r0 <= 0) goto L5c
            java.util.concurrent.atomic.AtomicBoolean r1 = com.ss.android.ugc.aweme.experiment.AppBackgroundSwitchAB.LIZJ
            r0 = 0
            r2 = 1
            boolean r0 = r1.compareAndSet(r0, r2)
            if (r0 == 0) goto L49
            int r0 = LIZIZ()
            int r0 = r0 / 100
            int r0 = r0 / 10
            r0 = r0 & 1
            if (r0 != r2) goto L55
            com.bytedance.ies.ugc.appcontext.AppMonitor r1 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            com.bytedance.ies.ugc.appcontext.AppMonitorProcessHelper r0 = r1.getProcessHelper()
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.experiment.AppBackgroundSwitchAB.LJI = r2
            com.bytedance.ies.ugc.appcontext.AppMonitorProcessHelper r0 = r1.getProcessHelper()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            io.reactivex.Observable r3 = r0.LJ()
        L37:
            r0 = 57
            kotlin.jvm.internal.AFLambdaS385S0000000_27 r2 = kotlin.jvm.internal.AFLambdaS385S0000000_27.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS385S0000000_27 r2 = (kotlin.jvm.internal.AFLambdaS385S0000000_27) r2
            Y.AConsumerS114S0100000_27 r1 = new Y.AConsumerS114S0100000_27
            r0 = 39
            r1.<init>(r2, r0)
            r3.subscribe(r1)
        L49:
            io.reactivex.subjects.PublishSubject<java.lang.Boolean> r0 = com.ss.android.ugc.aweme.experiment.AppBackgroundSwitchAB.LIZIZ
            io.reactivex.Observable r1 = r0.share()
            java.lang.String r0 = "share(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L55:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            io.reactivex.Observable r3 = r0.getAppEnterBackgroundOb()
            goto L37
        L5c:
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            io.reactivex.Observable r0 = r0.getAppEnterBackgroundOb()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.experiment.AppBackgroundSwitchAB.LIZ():io.reactivex.Observable");
    }
}
