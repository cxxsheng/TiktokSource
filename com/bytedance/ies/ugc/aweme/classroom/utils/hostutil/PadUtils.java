package com.bytedance.ies.ugc.aweme.classroom.utils.hostutil;

import android.content.Context;
import android.graphics.Point;
import com.bytedance.classroom.hostapi.foundation.IHostPad;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostPad;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PadUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(260));

    public static boolean LIZJ() {
        IBaseHostPad iBaseHostPad = (IBaseHostPad) LIZ.getValue();
        if (iBaseHostPad != null) {
            return iBaseHostPad.isPad();
        }
        return false;
    }

    public static Point LIZIZ(Context context, Point point) {
        Intrinsics.checkNotNullParameter(point, "point");
        IHostPad iHostPad = (IHostPad) LIZ.getValue();
        if (iHostPad != null) {
            return iHostPad.getScreenSize(context, point);
        }
        return null;
    }

    public static void LIZ(Function0 phoneOperation, Function0 padOperation) {
        Intrinsics.checkNotNullParameter(phoneOperation, "phoneOperation");
        Intrinsics.checkNotNullParameter(padOperation, "padOperation");
        IHostPad iHostPad = (IHostPad) LIZ.getValue();
        if (iHostPad != null) {
            iHostPad.executeOperationInDifferentMode(new ALambdaS881S0100000_50(phoneOperation, (Function0<Unit>) 100), new ALambdaS881S0100000_50(padOperation, (Function0<Unit>) 101));
        }
    }
}
