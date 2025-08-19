package com.ss.android.ugc.aweme.hamlet.impl.vbridge;

import com.ss.android.ugc.aweme.hamlet.impl.vbridge.model.BridgeMsg;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.utils.MsgPacker;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.utils.VBridgeLogger;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class VBridgeContext {
    public BridgeMsg bridgeMsg;
    public String mCurrentTunnel;

    public BridgeMsg getBridgeMsg() {
        return this.bridgeMsg;
    }

    public boolean needCallback() {
        BridgeMsg bridgeMsg = this.bridgeMsg;
        if (bridgeMsg != null && bridgeMsg.getCallbackId() != 0) {
            return true;
        }
        return false;
    }

    public void callBackResult(JSONObject jSONObject) {
        BridgeMsg bridgeMsg = this.bridgeMsg;
        if (bridgeMsg != null) {
            RemoteUtil.callRemoteBridge(this.mCurrentTunnel, MsgPacker.packetCallbackMsg(bridgeMsg, jSONObject));
        } else {
            VBridgeLogger.w("callBackResult：bridgeMsg null.");
        }
    }

    public void callBackResult(Map<String, Object> map) {
        BridgeMsg bridgeMsg = this.bridgeMsg;
        if (bridgeMsg != null) {
            RemoteUtil.callRemoteBridge(this.mCurrentTunnel, MsgPacker.packetCallbackMsg(bridgeMsg, map));
        } else {
            VBridgeLogger.w("callBackResult：bridgeMsg null.");
        }
    }

    public VBridgeContext(String str, BridgeMsg bridgeMsg) {
        this.mCurrentTunnel = str;
        this.bridgeMsg = bridgeMsg;
    }

    public void callBackFailed(int i, String str) {
        BridgeMsg bridgeMsg = this.bridgeMsg;
        if (bridgeMsg != null) {
            RemoteUtil.callRemoteBridge(this.mCurrentTunnel, MsgPacker.packetCallbackFailMsg(bridgeMsg, i, str));
        } else {
            VBridgeLogger.w("callBackFailed：bridgeMsg null.");
        }
    }
}
