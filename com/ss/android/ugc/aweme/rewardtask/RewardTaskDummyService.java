package com.ss.android.ugc.aweme.rewardtask;

import com.ss.android.ugc.aweme.rewardtask.api.IRewardTaskService;

/* loaded from: classes12.dex */
public class RewardTaskDummyService implements IRewardTaskService {
    public static volatile RewardTaskDummyService LIZ;

    public static RewardTaskDummyService LIZ() {
        if (LIZ == null) {
            synchronized (RewardTaskDummyService.class) {
                if (LIZ == null) {
                    LIZ = new RewardTaskDummyService();
                }
            }
        }
        return LIZ;
    }
}
