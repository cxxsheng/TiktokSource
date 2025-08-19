package com.bytedance.minigame.merge.appbase.service.protocol.cloudgame;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class CloudMiniGameApiService extends ContextService<BdpAppContext> {
    public abstract void callbackResult(String str, String str2, String str3, String str4, String str5, JSONArray jSONArray, JSONObject jSONObject, JSONObject jSONObject2);

    public abstract void invokeApi(String str, String str2, JSONObject jSONObject);

    public abstract void invokeOnOffApi(String str, String str2, String str3);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudMiniGameApiService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
