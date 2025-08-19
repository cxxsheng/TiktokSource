package com.ss.android.ugc.aweme.compliance.protection.timelock;

import android.content.Context;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS129S0101000_28;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class OsTimeLockRouter {
    public static void LIZ(Context context, boolean z, int i, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (TeenModeServiceProxy.INSTANCE.isTerminalTeen()) {
            ALambdaS129S0101000_28 aLambdaS129S0101000_28 = new ALambdaS129S0101000_28(i, context, 0);
            Lazy lazy = TeenageEERefactorExp.LIZ;
            TeenageEERefactorExp.LIZ(new ALambdaS553S0200000_28(context, (Context) aLambdaS129S0101000_28, (Function1<? super Boolean, Unit>) 35), new ALambdaS553S0200000_28(context, (Context) aLambdaS129S0101000_28, (Function1<? super Boolean, Unit>) 36));
        } else {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//settimelock");
            smartRouteBuildRoute.withParam("SetTimeLockActivityKeyType", i);
            smartRouteBuildRoute.withParam("SetTimeLockActivityKeyFromParent", z);
            smartRouteBuildRoute.withParam("enter_from", str);
            smartRouteBuildRoute.open();
        }
    }
}
