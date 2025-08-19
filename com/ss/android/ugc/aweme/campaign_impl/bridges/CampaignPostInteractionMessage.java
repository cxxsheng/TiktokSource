package com.ss.android.ugc.aweme.campaign_impl.bridges;

import com.bytedance.apm.ApmAgent;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class CampaignPostInteractionMessage extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "campaign.postInteractionMessage";
    public final XBridgeMethod.Access b = XBridgeMethod.Access.PRIVATE;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final XBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    public static void LIZ(int i, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enterMethod", str);
        jSONObject.put("name", str2);
        jSONObject.put("result", i);
        ApmAgent.monitorEvent("campaign_post_Inter_msg_jsb", jSONObject, new JSONObject(), new JSONObject());
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.ies.xbridge.XReadableMap r27, final com.bytedance.ies.xbridge.XBridgeMethod.Callback r28, com.bytedance.ies.xbridge.XBridgePlatformType r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.campaign_impl.bridges.CampaignPostInteractionMessage.handle(com.bytedance.ies.xbridge.XReadableMap, com.bytedance.ies.xbridge.XBridgeMethod$Callback, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }
}
