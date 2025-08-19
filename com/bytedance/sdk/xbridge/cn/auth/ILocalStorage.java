package com.bytedance.sdk.xbridge.cn.auth;

import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface ILocalStorage {
    String read(String str);

    JSONObject readObject(String str);

    void write(String str, String str2);

    void writeObject(String str, JSONObject jSONObject);
}
