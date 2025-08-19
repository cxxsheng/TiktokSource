package com.ss.android.ugc.aweme.goldbooster_api.popup;

import X.C1130120fPD;
import X.C1144960fn9;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes19.dex */
public final class UpdatePendantInfoParams extends C1144960fn9 {

    @SerializedName("reward_info")
    public final C1130120fPD rewardInfo;

    public final C1130120fPD getRewardInfo() {
        return this.rewardInfo;
    }

    public UpdatePendantInfoParams() {
        this(null);
    }

    public UpdatePendantInfoParams(C1130120fPD c1130120fPD) {
        this.rewardInfo = c1130120fPD;
    }
}
