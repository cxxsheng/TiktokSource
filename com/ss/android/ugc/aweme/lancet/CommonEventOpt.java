package com.ss.android.ugc.aweme.lancet;

import X.AbstractC392601Xt;
import X.C2319031FjG;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("player_common_event_opt")
/* loaded from: classes.dex */
public final class CommonEventOpt extends AbstractC392601Xt {

    @Group(isDefault = true, value = "关闭")
    public static final int DISABLE = 0;
    public static final CommonEventOpt INSTANCE = new CommonEventOpt();

    @Group("开启")
    public static final int ENABLE = 1;

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public String kevaKey() {
        return "player_common_event_opt";
    }

    @JvmStatic
    public static final boolean isEnable() {
        if (C2319031FjG.LJ() || INSTANCE.getValue().intValue() == ENABLE) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public Integer abValue() {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_common_event_opt", 31744, 0));
    }
}
