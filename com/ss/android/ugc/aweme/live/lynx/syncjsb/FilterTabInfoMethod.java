package com.ss.android.ugc.aweme.live.lynx.syncjsb;

import X.AbstractC1510460pIf;
import X.C1510510pIk;
import X.C1FZO;
import X.C513001sT;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.ShelfDefaultTabManager;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS11S0111000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class FilterTabInfoMethod extends AbstractC1510460pIf {
    @Override // X.AbstractC1510460pIf
    public final String LIZJ() {
        return "filterTabInfo";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterTabInfoMethod(String uniqueKey) {
        super(uniqueKey);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
    }

    @Override // X.AbstractC1510460pIf
    public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        Integer numLIZIZ = C513001sT.LIZIZ("tabId", data);
        if (numLIZIZ != null) {
            iLIZIZ = numLIZIZ.intValue();
        } else {
            iLIZIZ = ShelfDefaultTabManager.LIZIZ();
        }
        C1FZO.LJII(new ALambdaS11S0111000_31(this, iLIZIZ, C1510510pIk.LIZ(data, "need_showing", false), 1));
        return AbstractC1510460pIf.LIZLLL(this, null, 3);
    }
}
