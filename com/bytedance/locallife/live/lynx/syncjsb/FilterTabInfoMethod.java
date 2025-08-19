package com.bytedance.locallife.live.lynx.syncjsb;

import X.AbstractC1511000pJX;
import X.C02MG;
import X.C1511100pJh;
import X.C2321321Fmx;
import com.bytedance.locallife.live.goodsshelves.manager.ShelfDefaultTabManager;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS11S0111000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class FilterTabInfoMethod extends AbstractC1511000pJX {
    @Override // X.AbstractC1511000pJX
    public final String LIZJ() {
        return "filterTabInfo";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterTabInfoMethod(String uniqueKey) {
        super(uniqueKey);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
    }

    @Override // X.AbstractC1511000pJX
    public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        Integer numLIZIZ = C02MG.LIZIZ("tabId", data);
        if (numLIZIZ != null) {
            iLIZIZ = numLIZIZ.intValue();
        } else {
            iLIZIZ = ShelfDefaultTabManager.LIZIZ();
        }
        C2321321Fmx.LJII(new ALambdaS11S0111000_31(this, iLIZIZ, C1511100pJh.LIZ(data, "need_showing", false), 0));
        return AbstractC1511000pJX.LIZLLL(this, null, 3);
    }
}
