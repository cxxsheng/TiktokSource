package com.ss.android.ugc.aweme.lancet.network;

import X.AbstractC392601Xt;
import X.C333501Ba;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.player.ab.PlayerSettingMaxLengthFixSizeLocalAB;
import me.ele.lancet.base.Origin;

/* loaded from: classes.dex */
public class StreamParserLancet {
    public static int DEF_MAX_SIZE;

    static {
        int iIntValue;
        C333501Ba c333501Ba = new AbstractC392601Xt() { // from class: X.01Ba
            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final String kevaKey() {
                return "player_setting_max_length_fix_size";
            }

            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final Integer abValue() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_setting_max_length_fix_size", 31744, 0));
            }
        };
        if (c333501Ba.getValue().intValue() > 0) {
            iIntValue = c333501Ba.getValue().intValue();
        } else {
            iIntValue = ((Number) PlayerSettingMaxLengthFixSizeLocalAB.LIZ.getValue()).intValue();
        }
        DEF_MAX_SIZE = iIntValue;
    }

    public static int getMaxLength(int i) {
        int i2;
        if (i <= 0 && (i2 = DEF_MAX_SIZE) > 0) {
            return i2;
        }
        return ((Integer) Origin.call()).intValue();
    }
}
