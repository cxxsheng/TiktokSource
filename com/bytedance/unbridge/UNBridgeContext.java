package com.bytedance.unbridge;

import X.C19865212hD;
import com.bytedance.unbridge.model.BridgeMsg;
import com.bytedance.unbridge.utils.LogUtil;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class UNBridgeContext {
    public BridgeMsg bridgeMsg;

    public BridgeMsg getBridgeMsg() {
        return this.bridgeMsg;
    }

    public UNBridgeContext(BridgeMsg bridgeMsg) {
        this.bridgeMsg = bridgeMsg;
    }

    public void callBackResult(Map<String, Object> map) throws JSONException {
        JSONObject jSONObjectLJFF;
        BridgeMsg bridgeMsg = this.bridgeMsg;
        if (bridgeMsg != null) {
            if (map != null) {
                jSONObjectLJFF = C19865212hD.LJFF(bridgeMsg, new JSONObject(map));
            } else {
                jSONObjectLJFF = C19865212hD.LJFF(bridgeMsg, null);
            }
            e.a(jSONObjectLJFF);
            return;
        }
        LogUtil.w("callBackResult：bridgeMsg null.");
    }

    public void callBackResult(JSONObject jSONObject) {
        BridgeMsg bridgeMsg = this.bridgeMsg;
        if (bridgeMsg != null) {
            e.a(C19865212hD.LJFF(bridgeMsg, jSONObject));
        } else {
            LogUtil.w("callBackResult：bridgeMsg null.");
        }
    }

    public void callBackFailed(int i, String str) {
        BridgeMsg bridgeMsg = this.bridgeMsg;
        if (bridgeMsg != null) {
            e.a(C19865212hD.LJ(bridgeMsg, i, str, "I"));
        } else {
            LogUtil.w("callBackFailed：bridgeMsg null.");
        }
    }

    public void callBackFailed(int i, String str, String str2) {
        BridgeMsg bridgeMsg = this.bridgeMsg;
        if (bridgeMsg != null) {
            e.a(C19865212hD.LJ(bridgeMsg, i, str, str2));
        } else {
            LogUtil.w("callBackFailed：bridgeMsg null.");
        }
    }
}
