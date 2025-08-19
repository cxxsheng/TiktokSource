package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("bdp_toolbar_top_level")
/* loaded from: classes.dex */
public final class BdpToolbarTopLevelAB {
    public static final BdpToolbarTopLevelAB INSTANCE = new BdpToolbarTopLevelAB();

    @Group
    public static final BdpToolbarTopLevelABConfig VALUE = new BdpToolbarTopLevelABConfig(1);

    public final BdpToolbarTopLevelABConfig getVALUE() {
        return VALUE;
    }

    public final boolean getEnable() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        BdpToolbarTopLevelABConfig bdpToolbarTopLevelABConfig = VALUE;
        BdpToolbarTopLevelABConfig bdpToolbarTopLevelABConfig2 = (BdpToolbarTopLevelABConfig) settingsManager.getValueSafely("bdp_toolbar_top_level", BdpToolbarTopLevelABConfig.class, bdpToolbarTopLevelABConfig);
        if (bdpToolbarTopLevelABConfig2 != null) {
            bdpToolbarTopLevelABConfig = bdpToolbarTopLevelABConfig2;
        }
        if (bdpToolbarTopLevelABConfig.getEnable() == 1) {
            return true;
        }
        return false;
    }
}
