package com.ss.android.ugc.aweme.pangolin.listener;

import com.ss.android.ugc.aweme.rewarded_ad.model.RewardInfo;

/* loaded from: classes40.dex */
public interface PangolinRewardVideoAdRewardAgainListener {

    public interface Callback {
        void onError(int i, String str);

        void onSuccess(RewardInfo rewardInfo);
    }

    void getNextRewardInfo(RewardInfo rewardInfo, int i, Callback callback);

    void postReward(RewardInfo rewardInfo, int i, Callback callback);
}
