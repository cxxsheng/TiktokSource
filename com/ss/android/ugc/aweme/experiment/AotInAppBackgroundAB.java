package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

@ABKey("aot_in_app_background")
/* loaded from: classes21.dex */
public final class AotInAppBackgroundAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(596));

    public static boolean LIZIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            if (appMonitor.getProcessHelper() != null) {
                Intrinsics.checkNotNull(appMonitor.getProcessHelper());
                return !r0.LJI();
            }
        }
        if (((Boolean) AotInBackgroundAB.LIZ.getValue()).booleanValue() && AppMonitor.INSTANCE.isAppBackground()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(Y.ARunnableS160S0200000_27 r4) {
        /*
            java.lang.String r0 = "block"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.AotInAppBackgroundAB.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L42
            com.bytedance.ies.ugc.appcontext.AppMonitor r1 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            com.bytedance.ies.ugc.appcontext.AppMonitorProcessHelper r0 = r1.getProcessHelper()
            if (r0 == 0) goto L42
            com.bytedance.ies.ugc.appcontext.AppMonitorProcessHelper r0 = r1.getProcessHelper()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            io.reactivex.Observable r1 = r0.LJ()
        L26:
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r3 = r1.observeOn(r0)
            if (r3 == 0) goto L41
            kotlin.jvm.internal.ALambdaS911S0100000_27 r2 = new kotlin.jvm.internal.ALambdaS911S0100000_27
            r0 = 40
            r2.<init>(r4, r0)
            Y.AConsumerS114S0100000_27 r1 = new Y.AConsumerS114S0100000_27
            r0 = 38
            r1.<init>(r2, r0)
            r3.subscribe(r1)
        L41:
            return
        L42:
            io.reactivex.Observable r1 = com.ss.android.ugc.aweme.experiment.AppBackgroundSwitchAB.LIZ()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.experiment.AotInAppBackgroundAB.LIZ(Y.ARunnableS160S0200000_27):void");
    }
}
