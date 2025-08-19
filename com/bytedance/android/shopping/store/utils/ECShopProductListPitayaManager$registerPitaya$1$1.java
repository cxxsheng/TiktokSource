package com.bytedance.android.shopping.store.utils;

import com.bytedance.pitaya.api.PTYMessageHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class ECShopProductListPitayaManager$registerPitaya$1$1 implements PTYMessageHandler {
    @Override // com.bytedance.pitaya.api.PTYMessageHandler
    public JSONObject onMessage(JSONObject message) throws JSONException {
        Intrinsics.checkNotNullParameter(message, "message");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_ready", 1);
        return jSONObject;
    }
}
