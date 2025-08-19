package com.ss.android.ugc.aweme.teen.launch.util;

import X.C1239470iFa;
import X.RunnableC1239480iFb;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TeenLaunchTaskUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Function0 callback, Function0 predicate) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (((Boolean) predicate.invoke()).booleanValue()) {
            boolean z = C1239470iFa.LIZ;
            C1239470iFa.LIZJ(new ALambdaS858S0100000_27(callback, 225));
        } else {
            callback.invoke();
        }
    }

    public static void LIZIZ(Function0 callback, Function0 predicate) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (((Boolean) predicate.invoke()).booleanValue()) {
            boolean z = C1239470iFa.LIZ;
            ALambdaS858S0100000_27 aLambdaS858S0100000_27 = new ALambdaS858S0100000_27(callback, 226);
            if (!C1239470iFa.LIZ()) {
                aLambdaS858S0100000_27.invoke();
                return;
            }
            if (C1239470iFa.LIZIZ) {
                aLambdaS858S0100000_27.invoke();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("run FirstFrame Task: ");
                sb.append(aLambdaS858S0100000_27);
                sb.append(", directly");
                StringBuilderCache.release(sb);
                return;
            }
            RunnableC1239480iFb runnableC1239480iFb = new RunnableC1239480iFb(aLambdaS858S0100000_27, true);
            C1239470iFa.LIZLLL.add(runnableC1239480iFb);
            C1239470iFa.LJ.postDelayed(runnableC1239480iFb, PageSessionHandleDelay.DEFAULT);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("run FirstFrame Task: ");
            sb2.append(aLambdaS858S0100000_27);
            sb2.append(", delay");
            StringBuilderCache.release(sb2);
            return;
        }
        callback.invoke();
    }
}
