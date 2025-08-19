package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("bdp_pad_opti_config")
/* loaded from: classes12.dex */
public final class BdpPadOptiConfigAB {
    public static final BdpPadOptiConfigAB INSTANCE = new BdpPadOptiConfigAB();

    @Group
    public static final BdpPadOptiConfig VALUE = new BdpPadOptiConfig(false);

    public final BdpPadOptiConfig getVALUE() {
        return VALUE;
    }

    public final boolean getEnable() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        BdpPadOptiConfig bdpPadOptiConfig = VALUE;
        BdpPadOptiConfig bdpPadOptiConfig2 = (BdpPadOptiConfig) settingsManager.getValueSafely("bdp_pad_opti_config", BdpPadOptiConfig.class, bdpPadOptiConfig);
        if (bdpPadOptiConfig2 != null) {
            bdpPadOptiConfig = bdpPadOptiConfig2;
        }
        return bdpPadOptiConfig.getEnable();
    }
}
