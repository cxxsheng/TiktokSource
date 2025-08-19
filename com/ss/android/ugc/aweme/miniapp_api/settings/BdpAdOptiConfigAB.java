package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("bdp_ad_opti_config")
/* loaded from: classes.dex */
public final class BdpAdOptiConfigAB {
    public static final BdpAdOptiConfigAB INSTANCE = new BdpAdOptiConfigAB();

    @Group
    public static final BdpAdOptiConfig VALUE = new BdpAdOptiConfig(false);

    public final BdpAdOptiConfig getVALUE() {
        return VALUE;
    }

    public final boolean getEnable() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        BdpAdOptiConfig bdpAdOptiConfig = VALUE;
        BdpAdOptiConfig bdpAdOptiConfig2 = (BdpAdOptiConfig) settingsManager.getValueSafely("bdp_ad_opti_config", BdpAdOptiConfig.class, bdpAdOptiConfig);
        if (bdpAdOptiConfig2 != null) {
            bdpAdOptiConfig = bdpAdOptiConfig2;
        }
        return bdpAdOptiConfig.getEnable();
    }
}
