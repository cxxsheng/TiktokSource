package com.tt.miniapp;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface IJsRuntimeDebugger {
    void connect();

    void destroy();

    void disconnect();

    boolean isConnected();

    void sendMessageToV8(JSONObject jSONObject);

    void setup();
}
