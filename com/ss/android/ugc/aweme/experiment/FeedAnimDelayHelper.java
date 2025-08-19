package com.ss.android.ugc.aweme.experiment;

import X.RunnableC1256220igb;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS123S1000000_28;
import kotlin.jvm.internal.ALambdaS204S1100000_28;
import kotlin.jvm.internal.ALambdaS23S2300000_28;
import kotlin.jvm.internal.ALambdaS73S2100000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class FeedAnimDelayHelper {
    public final TransmitHandler LIZ;
    public final Map<Object, Runnable> LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;

    public final void LIZLLL() {
        LJFF(new ALambdaS859S0100000_28(this, 221));
    }

    public FeedAnimDelayHelper() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedAnimDelayHelper_<init>_mainHandler");
        this.LIZ = transmitHandler;
        this.LIZIZ = new LinkedHashMap();
        this.LIZLLL = "";
    }

    public final void LIZIZ(String str) {
        LJFF(new ALambdaS204S1100000_28(this, str, 3));
    }

    public final void LIZJ(final String str) {
        LJFF(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper$onResume$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    r3 = this;
                    boolean r0 = com.ss.android.ugc.aweme.experiment.FYPAnimationDelayExperiment.LIZIZ()
                    r2 = 1
                    if (r0 == 0) goto L14
                    java.util.Map<java.lang.Object, java.lang.Runnable> r0 = com.ss.android.ugc.aweme.experiment.FYPAnimationDelayExperiment.LIZ
                    boolean r0 = com.ss.android.ugc.aweme.experiment.FYPAnimationDelayExperiment.LIZJ
                    if (r0 != 0) goto L14
                    com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper r0 = r3.this$0
                    r0.LIZJ = r2
                L11:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L14:
                    int r0 = com.ss.android.ugc.aweme.experiment.FirstFrameAnimationDelayTime.LIZ()
                    if (r0 == 0) goto L11
                    com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper r1 = r3.this$0
                    r1.LIZJ = r2
                    java.lang.String r0 = r3
                    if (r0 != 0) goto L24
                    java.lang.String r0 = ""
                L24:
                    r1.LIZLLL = r0
                    java.util.Map<java.lang.Object, java.lang.Runnable> r0 = r1.LIZIZ
                    java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                    java.util.Collection r0 = r0.values()
                    java.util.Iterator r1 = r0.iterator()
                L32:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto L42
                    java.lang.Object r0 = r1.next()
                    java.lang.Runnable r0 = (java.lang.Runnable) r0
                    r0.run()
                    goto L32
                L42:
                    com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper r0 = r3.this$0
                    java.util.Map<java.lang.Object, java.lang.Runnable> r0 = r0.LIZIZ
                    java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                    r0.clear()
                    goto L11
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper$onResume$1.invoke():java.lang.Object");
            }
        });
    }

    public final void LJFF(Function0<Unit> function0) {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            function0.invoke();
        } else {
            this.LIZ.post(new RunnableC1256220igb(function0));
        }
    }

    public final void LJ(String str, String str2) {
        if (FYPAnimationDelayExperiment.LIZIZ() && FYPAnimationDelayExperiment.LIZIZ()) {
            FYPAnimationDelayExperiment.LIZLLL(new ALambdaS123S1000000_28(str, 2));
        }
        LJFF(new ALambdaS73S2100000_28(this, str, str2, 0));
    }

    public final void LIZ(Aweme aweme, String str, Runnable start, String str2) {
        Intrinsics.checkNotNullParameter(start, "start");
        if (!FYPAnimationDelayExperiment.LIZIZ() && FirstFrameAnimationDelayTime.LIZ() == 0) {
            start.run();
        } else {
            LJFF(new ALambdaS23S2300000_28(str, start, aweme, str2, this, 0));
        }
    }
}
