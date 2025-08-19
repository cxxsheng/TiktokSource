package com.bytedance.unbridge;

import X.InterfaceC493040JFb;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public interface IUNBridge {
    void call(String str);

    void call(String str, Map<String, Object> map);

    void call(String str, Map<String, Object> map, UNBridgeCallback uNBridgeCallback);

    void call(String str, Map<String, Object> map, UNBridgeCallback uNBridgeCallback, long j);

    void call(String str, JSONObject jSONObject);

    void call(String str, JSONObject jSONObject, UNBridgeCallback uNBridgeCallback);

    void call(String str, JSONObject jSONObject, UNBridgeCallback uNBridgeCallback, long j);

    InterfaceC493040JFb getBridgeInterceptor();

    void handleMsgFromUnity(String str);

    String handleMsgFromUnitySync(String str);

    String handleUnityMixCall(String str);

    boolean hasNativeAPI(String str);

    void listen(String str, UNBridgeCallback uNBridgeCallback);

    void registerEvent(String str);

    void registerModule(IBridgeModule iBridgeModule);

    void sendEvent(String str, Map<String, Object> map);

    void sendEvent(String str, JSONObject jSONObject);

    void setBridgeInterceptor(InterfaceC493040JFb interfaceC493040JFb);

    void setCallbackTimeout(long j);

    void setCheckParamNull(boolean z);

    void unListen(String str);
}
