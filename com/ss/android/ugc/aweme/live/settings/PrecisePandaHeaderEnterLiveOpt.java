package com.ss.android.ugc.aweme.live.settings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.ClearCacheWhenAccountChange;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;

@ClearCacheWhenAccountChange
@NoCache
@ABKey(exposure = true, preciseExperiment = true, value = "live_panda_head_enter_live_opt")
/* loaded from: classes.dex */
public final class PrecisePandaHeaderEnterLiveOpt {

    @Group("预留聚合优化开关")
    public static final int COMPOSITE_OPT = 2;

    @Group(isDefault = true, value = "线上现状")
    public static final int DEFAULT = 0;
    public static final PrecisePandaHeaderEnterLiveOpt INSTANCE = new PrecisePandaHeaderEnterLiveOpt();

    @Group("进房预拉流优化")
    public static final int PRE_PULL_STREAM_OPT = 1;

    private final int getValue() {
        return ABManager.getInstance().getIntValue(false, "live_panda_head_enter_live_opt", 31744, 0);
    }

    public final boolean enablePrePullStream() {
        if (getValue() == 1 || getValue() == 2) {
            return true;
        }
        return false;
    }
}
