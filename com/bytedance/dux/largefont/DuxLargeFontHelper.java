package com.bytedance.dux.largefont;

import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.api.IDuxComponentService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DuxLargeFontHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(45));

    public static boolean LIZ(DuxComponent duxComponent, Boolean bool) {
        Intrinsics.checkNotNullParameter(duxComponent, "<this>");
        if (bool == null) {
            Pair<Boolean, Boolean> pairLJ = ((IDuxComponentService) LIZ.getValue()).LJ(duxComponent.getId());
            if (pairLJ == null) {
                return true;
            }
            boolean zBooleanValue = pairLJ.getFirst().booleanValue();
            boolean zBooleanValue2 = pairLJ.getSecond().booleanValue();
            if (zBooleanValue && !zBooleanValue2) {
                return true;
            }
            return false;
        }
        return bool.booleanValue();
    }
}
