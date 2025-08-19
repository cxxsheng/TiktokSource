package com.ss.android.ugc.aweme.comment.api.bravo;

import X.C1058920dYN;
import X.C1058930dYO;
import android.app.Activity;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommentConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class BravoCommentExtKt {
    public static final ICommentController LIZ(ICommentController iCommentController, Activity activity, BravoConfig<?> bravoConfig, BravoCommentConfig bravoCommentConfig, C1058930dYO compatInterfaces) {
        Intrinsics.checkNotNullParameter(iCommentController, "<this>");
        Intrinsics.checkNotNullParameter(bravoConfig, "bravoConfig");
        Intrinsics.checkNotNullParameter(bravoCommentConfig, "bravoCommentConfig");
        Intrinsics.checkNotNullParameter(compatInterfaces, "compatInterfaces");
        C1058920dYN c1058920dYNLJFF = iCommentController.LJ(activity, bravoConfig, bravoCommentConfig, compatInterfaces.LIZJ, compatInterfaces.LIZLLL, compatInterfaces.LJ).LJFF();
        ALambdaS961S0100000_24 aLambdaS961S0100000_24 = new ALambdaS961S0100000_24(compatInterfaces, 13);
        c1058920dYNLJFF.getClass();
        c1058920dYNLJFF.LIZIZ = aLambdaS961S0100000_24;
        c1058920dYNLJFF.LIZJ = new ALambdaS908S0100000_24(compatInterfaces, 157);
        return c1058920dYNLJFF.LIZ;
    }
}
