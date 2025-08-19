package com.ss.android.ugc.aweme.aliyun_verify_api;

import android.content.Context;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public interface IAliYunFacade {

    public interface ProxyZIMCallback {
        boolean response(JSONObject jSONObject);
    }

    String getMetaInfos(Context context);

    JSONObject getSession();

    void install(Context context);

    void verify(Context context, String str, boolean z, ProxyZIMCallback proxyZIMCallback);

    void verify(Context context, String str, boolean z, HashMap<String, String> map, ProxyZIMCallback proxyZIMCallback);
}
