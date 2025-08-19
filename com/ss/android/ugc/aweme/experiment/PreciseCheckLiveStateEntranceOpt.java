package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.ClearCacheWhenAccountChange;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;

@ClearCacheWhenAccountChange
@NoCache
@ABKey(exposure = true, preciseExperiment = true, value = "precise_check_live_state_entrance_opt")
/* loaded from: classes.dex */
public final class PreciseCheckLiveStateEntranceOpt {

    @Group("预留聚合优化开关")
    public static final int COMPOSITE_OPT = 3;

    @Group(isDefault = true, value = "线上现状")
    public static final int DEFAULT = 0;

    @Group("仅关注列表")
    public static final int FOLLOW_LIST_ONLY_ENABLE = 2;
    public static final PreciseCheckLiveStateEntranceOpt INSTANCE = new PreciseCheckLiveStateEntranceOpt();

    @Group("仅关注天窗")
    public static final int SKYLIGHT_ONLY_ENABLE = 1;

    private final int getValue() {
        return ABManager.getInstance().getIntValue(false, "precise_check_live_state_entrance_opt", 31744, 0);
    }

    public final boolean enableSkylight() {
        if (getValue() == 1 || getValue() == 3) {
            return true;
        }
        return false;
    }

    public final boolean enableFollowList() {
        if (getValue() != 2 && getValue() != 3) {
            return false;
        }
        return true;
    }
}
