package com.ss.android.ugc.aweme.minigame_impl.merge.abtest.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("sc_game_merge")
/* loaded from: classes.dex */
public final class BdpScGameMergeAb {
    public static final BdpScGameMergeAb INSTANCE = new BdpScGameMergeAb();

    public final boolean isScGameMerge() {
        int intValue = ABManager.getInstance().getIntValue(true, "sc_game_merge", 31744, -1);
        if (intValue == -1 || intValue == 1) {
            return true;
        }
        return false;
    }
}
