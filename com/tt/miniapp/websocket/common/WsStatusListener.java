package com.tt.miniapp.websocket.common;

import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class WsStatusListener {
    public void onClosed(int i, String str) {
    }

    public void onClosing(int i, String str) {
    }

    public void onFailure(Throwable th) {
    }

    public void onMessage(String str) {
    }

    public void onMessage(byte[] bArr) {
    }

    public void onOpen(JSONObject jSONObject) {
    }
}
