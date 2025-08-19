package com.ss.android.ugc.aweme.videoquality.evaluation.result;

import X.C753160TZn;
import java.io.File;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS173S0101000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class VQEvaluationPublishResult {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ() {
        AFLambdaS327S0000000_29 block = AFLambdaS327S0000000_29.get$arr$(734);
        Intrinsics.checkNotNullParameter(block, "block");
        C753160TZn.LIZ();
    }

    public static void LIZ(File file) {
        if (file != null && !file.exists()) {
            file.mkdirs();
        }
    }

    public static void LIZLLL(Object obj) {
        new ALambdaS860S0100000_29(obj, 1170);
        C753160TZn.LIZ();
    }

    public static void LIZIZ(int i, Throwable th) {
        new ALambdaS173S0101000_29(i, th, 10);
        C753160TZn.LIZ();
    }
}
