package com.ss.android.ugc.aweme.lancet;

import X.AbstractC392601Xt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("player_permission_check_opt2")
/* loaded from: classes.dex */
public final class PermissionCheckOpt extends AbstractC392601Xt {

    @Group(isDefault = true, value = "关闭")
    public static final int DISABLE = 0;
    public static final PermissionCheckOpt INSTANCE = new PermissionCheckOpt();

    @Group("开启")
    public static final int ENABLE = 1;

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public String kevaKey() {
        return "player_permission_check_opt2";
    }

    @JvmStatic
    public static final boolean isEnable() {
        if (INSTANCE.getValue().intValue() == ENABLE) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public Integer abValue() {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_permission_check_opt2", 31744, 0));
    }
}
