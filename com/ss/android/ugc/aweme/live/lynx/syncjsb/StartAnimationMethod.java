package com.ss.android.ugc.aweme.live.lynx.syncjsb;

import X.AbstractC1510460pIf;
import X.C1FZO;
import X.C2321491FnE;
import X.C513001sT;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS0S0301101_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class StartAnimationMethod extends AbstractC1510460pIf {
    @Override // X.AbstractC1510460pIf
    public final String LIZJ() {
        return "startAnimation";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartAnimationMethod(String uniqueKey) {
        super(uniqueKey);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
    }

    @Override // X.AbstractC1510460pIf
    public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C2321491FnE c2321491FnE = this.LIZIZ;
        if (c2321491FnE == null) {
            return AbstractC1510460pIf.LIZIZ("targetView is null");
        }
        Integer numLIZIZ = C513001sT.LIZIZ("type", data);
        if (numLIZIZ != null) {
            int iIntValue = numLIZIZ.intValue();
            Float fLIZ = C513001sT.LIZ("end_value", data);
            if (fLIZ != null) {
                float fFloatValue = fLIZ.floatValue();
                Long lLIZJ = C513001sT.LIZJ("duration", data);
                if (lLIZJ != null) {
                    C1FZO.LJII(new ALambdaS0S0301101_31((HashMap) data, (HashMap<String, Object>) iIntValue, (int) c2321491FnE, (C2321491FnE) fFloatValue, (float) lLIZJ.longValue(), (long) this, (StartAnimationMethod) 1));
                    return AbstractC1510460pIf.LIZLLL(this, null, 3);
                }
                return AbstractC1510460pIf.LIZIZ("duration is null");
            }
            return AbstractC1510460pIf.LIZIZ("end_value is null");
        }
        return AbstractC1510460pIf.LIZIZ("type is null");
    }

    public static void LJI(C2321491FnE c2321491FnE, int i) {
        c2321491FnE.onEvent("animationEvent", CollectionsKt__CollectionsJVMKt.listOf(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("event", Integer.valueOf(i)))));
    }
}
