package com.bytedance.minigame.merge.appbase.media.chooser.data;

import org.json.JSONArray;

/* loaded from: classes4.dex */
public interface BdpMediaHandleCallback {
    void onFail(int i, String str);

    void onSuccess(JSONArray jSONArray);
}
