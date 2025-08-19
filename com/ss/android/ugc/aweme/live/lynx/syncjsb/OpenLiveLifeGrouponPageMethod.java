package com.ss.android.ugc.aweme.live.lynx.syncjsb;

import X.AbstractC1510460pIf;
import X.C1FZO;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS556S0200000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class OpenLiveLifeGrouponPageMethod extends AbstractC1510460pIf {
    @Override // X.AbstractC1510460pIf
    public final String LIZJ() {
        return "openLiveLifeGrouponPage";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenLiveLifeGrouponPageMethod(String uniqueKey) {
        super(uniqueKey);
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
    }

    @Override // X.AbstractC1510460pIf
    public final HashMap<String, Object> LJFF(HashMap<String, Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C1FZO.LJII(new ALambdaS556S0200000_31((HashMap) data, (HashMap<String, Object>) this, (OpenLiveLifeGrouponPageMethod) 79));
        return AbstractC1510460pIf.LIZLLL(this, null, 3);
    }
}
