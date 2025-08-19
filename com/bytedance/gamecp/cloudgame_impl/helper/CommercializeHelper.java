package com.bytedance.gamecp.cloudgame_impl.helper;

import X.AbstractC197420125v;
import X.AnonymousClass1258;
import X.C19776212Iz;
import X.C1EWE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS138S0101000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CommercializeHelper extends AbstractC197420125v {
    public final Map<String, String> c;

    @Override // X.AbstractC197420125v
    public final void LJFF() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommercializeHelper(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = new LinkedHashMap();
        LIZ(new ALambdaS870S0100000_39(this, 239));
    }

    public final void LJIIJ(int i) {
        if (i < 0) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", "commercialize");
        Gson gson = C19776212Iz.LIZJ;
        linkedHashMap.put("data", GsonProtectorUtils.toJson(gson, this.c));
        String json = GsonProtectorUtils.toJson(gson, linkedHashMap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendToGameSDK msg = \n ");
        sb.append(json);
        C1EWE.LIZIZ(4, "CommercializeHelper", StringBuilderCache.release(sb));
        CustomGameMessageHelper customGameMessageHelper = this.a.LJIILIIL;
        Intrinsics.checkNotNull(json);
        customGameMessageHelper.LJIILIIL(json, new ALambdaS138S0101000_39(this, i, 0));
    }
}
