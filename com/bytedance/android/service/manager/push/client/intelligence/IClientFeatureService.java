package com.bytedance.android.service.manager.push.client.intelligence;

import org.json.JSONObject;

/* loaded from: classes3.dex */
public interface IClientFeatureService {
    void getClientFeatureAsync(IFeatureCallBack iFeatureCallBack, String str);

    JSONObject getClientFeatureSync(String str);
}
