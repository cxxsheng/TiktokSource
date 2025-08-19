package com.bytedance.locallife.biz.mob.interceptor;

import X.C1014730cP6;
import X.InterfaceC1015310cQ2;
import android.content.Context;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class BizLifecycleEnterIdInterceptor implements InterfaceC1015310cQ2 {
    public BizLifecycleEnterIdInterceptor() {
        HostServiceUtilsKt.LJIIL().LJI();
    }

    @Override // X.InterfaceC1015310cQ2
    public final void LIZ(Context context, C1014730cP6 trackModel) {
        Intrinsics.checkNotNullParameter(trackModel, "trackModel");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object objLIZIZ = trackModel.LIZIZ.LIZIZ();
        if (objLIZIZ instanceof Map) {
            for (Map.Entry entry : ((Map) objLIZIZ).entrySet()) {
                linkedHashMap.put(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
            }
        } else if (objLIZIZ instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) objLIZIZ;
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "params.keys()");
            while (itKeys.hasNext()) {
                String it = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(it, "it");
                String strOptString = jSONObject.optString(it);
                Intrinsics.checkNotNullExpressionValue(strOptString, "params.optString(it)");
                linkedHashMap.put(it, strOptString);
            }
        }
        HostServiceUtilsKt.LJIIL().LJIJ(context, trackModel.LIZ, linkedHashMap, new ALambdaS907S0100000_23(trackModel, 177));
    }
}
