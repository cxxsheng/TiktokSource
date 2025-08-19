package com.ss.android.ugc.aweme.hamlet.impl.vbridge;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IVBridge {
    void call(String str);

    void call(String str, Map<String, Object> map);

    void call(String str, Map<String, Object> map, VBridgeCallback vBridgeCallback);

    void call(String str, Map<String, Object> map, VBridgeCallback vBridgeCallback, long j);

    void handleMsgFromRemote(JSONObject jSONObject, IVBridgeRemoteMsgHook iVBridgeRemoteMsgHook);

    boolean hasNativeAPI(String str);

    void listen(String str, VBridgeEventCallback vBridgeEventCallback);

    void registerAPI(IVBridgeAPI iVBridgeAPI);

    void registerModule(IVBridgeModule iVBridgeModule);

    void sendEvent(String str, Map<String, Object> map);

    void setCallbackTimeout(long j);

    void setCheckParamNull(boolean z);

    void unListen(String str);

    void unListen(String str, VBridgeEventCallback vBridgeEventCallback);
}
