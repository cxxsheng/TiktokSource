package com.bytedance.minigame.merge.appbase.service.protocol.fansgroup;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface CreateGroupInfoCallback {
    void onFailure(int i, String str);

    void onSuccess(JSONObject jSONObject);
}
