package com.ss.android.ugc.aweme.experiment;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

@ABKey("app_compat_skip_inset_opt")
/* loaded from: classes31.dex */
public final class AppCompatSkipInsetOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(252));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZ() == 3) {
            Lazy lazy = AppCompatSkipInsetList.LIZ;
            String simpleName = context.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return AppCompatSkipInsetList.LIZ(simpleName);
        }
        return false;
    }

    public static boolean LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iLIZ = LIZ() % 10;
        if (iLIZ == 0) {
            return false;
        }
        if (iLIZ != 1 && iLIZ != 2 && iLIZ != 3) {
            return false;
        }
        Lazy lazy = AppCompatSkipInsetList.LIZ;
        String simpleName = context.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        boolean zLIZ = AppCompatSkipInsetList.LIZ(simpleName);
        if (!zLIZ && (context instanceof ContextThemeWrapper) && LIZ() / 10 == 1) {
            String simpleName2 = ((ContextWrapper) context).getBaseContext().getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
            return AppCompatSkipInsetList.LIZ(simpleName2);
        }
        return zLIZ;
    }
}
