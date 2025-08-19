package com.ss.android.ugc.aweme.search.components.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

@ABKey("json_to_map_with_map_writer")
/* loaded from: classes15.dex */
public final class AwemeJsonMapWriterExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(478));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static void LIZJ(Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (LIZ()) {
            action.invoke();
        }
    }

    public static Object LIZIZ(Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!LIZ()) {
            return action.invoke();
        }
        return null;
    }
}
