package com.bytedance.caijing.sdk.infra.base.api.adreward;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes35.dex */
public interface AdRewardService extends ICJService {

    public interface AdRewardCallback {
        void onResult(int i, String str, int i2);
    }

    void openAdReward(Context context, int i, String str, String str2, String str3, String str4, AdRewardCallback adRewardCallback);
}
