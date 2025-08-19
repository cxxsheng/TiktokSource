package com.ss.android.ugc.aweme.hamlet.impl.vbridge;

import com.ss.android.ugc.aweme.hamlet.impl.vbridge.model.BridgeMsg;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IVBridgeRemoteMsgHook {
    void afterHandleRemoteCallback(boolean z, BridgeMsg bridgeMsg, JSONObject jSONObject);

    void onRemoteCallMsg(BridgeMsg bridgeMsg);
}
