package com.bytedance.locallife.live.lynx.syncjsb;

import X.AbstractC1511000pJX;
import X.C2321321Fmx;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class OpenLiveLifeGrouponPageMethod extends AbstractC1511000pJX {
    @Override // X.AbstractC1511000pJX
    public final String LIZJ() {
        return "openLiveLifeGrouponPage";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenLiveLifeGrouponPageMethod(String uniqueKey) {
        super(uniqueKey);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
    }

    @Override // X.AbstractC1511000pJX
    public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C2321321Fmx.LJII(new ALambdaS556S0200000_31((HashMap) data, (HashMap<String, Object>) this, (OpenLiveLifeGrouponPageMethod) 54));
        return AbstractC1511000pJX.LIZLLL(this, null, 3);
    }
}
