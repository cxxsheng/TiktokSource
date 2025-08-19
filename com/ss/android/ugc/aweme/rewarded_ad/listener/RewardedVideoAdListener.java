package com.ss.android.ugc.aweme.rewarded_ad.listener;

import org.json.JSONObject;

/* loaded from: classes40.dex */
public interface RewardedVideoAdListener {
    void onComplete(int i, int i2, int i3);

    void onError(int i, String str, JSONObject jSONObject);

    void onSuccess();
}
