package com.bytedance.locallife.live.lynx.syncjsb;

import X.AbstractC1511000pJX;
import X.C02MG;
import X.C2321321Fmx;
import X.C2321541FnJ;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS0S0301101_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class StartAnimationMethod extends AbstractC1511000pJX {
    @Override // X.AbstractC1511000pJX
    public final String LIZJ() {
        return "startAnimation";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartAnimationMethod(String uniqueKey) {
        super(uniqueKey);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
    }

    @Override // X.AbstractC1511000pJX
    public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C2321541FnJ c2321541FnJ = this.LIZIZ;
        if (c2321541FnJ == null) {
            return AbstractC1511000pJX.LIZIZ("targetView is null");
        }
        Integer numLIZIZ = C02MG.LIZIZ("type", data);
        if (numLIZIZ != null) {
            int iIntValue = numLIZIZ.intValue();
            Float fLIZ = C02MG.LIZ("end_value", data);
            if (fLIZ != null) {
                float fFloatValue = fLIZ.floatValue();
                Long lLIZJ = C02MG.LIZJ("duration", data);
                if (lLIZJ != null) {
                    C2321321Fmx.LJII(new ALambdaS0S0301101_31((HashMap) data, (HashMap<String, Object>) iIntValue, (int) c2321541FnJ, (C2321541FnJ) fFloatValue, (float) lLIZJ.longValue(), (long) this, (StartAnimationMethod) 0));
                    return AbstractC1511000pJX.LIZLLL(this, null, 3);
                }
                return AbstractC1511000pJX.LIZIZ("duration is null");
            }
            return AbstractC1511000pJX.LIZIZ("end_value is null");
        }
        return AbstractC1511000pJX.LIZIZ("type is null");
    }

    public static void LJI(C2321541FnJ c2321541FnJ, int i) {
        c2321541FnJ.onEvent("animationEvent", CollectionsKt__CollectionsJVMKt.listOf(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("event", Integer.valueOf(i)))));
    }
}
