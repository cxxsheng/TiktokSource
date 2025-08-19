package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("bdp_xscreen_drag_config")
/* loaded from: classes.dex */
public final class BdpXScreenDragConfigAB {
    public static final BdpXScreenDragConfigAB INSTANCE = new BdpXScreenDragConfigAB();

    @Group
    public static final BdpXScreenDragConfig VALUE = new BdpXScreenDragConfig(false);

    public final BdpXScreenDragConfig getVALUE() {
        return VALUE;
    }

    public final boolean getEnable() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        BdpXScreenDragConfig bdpXScreenDragConfig = VALUE;
        BdpXScreenDragConfig bdpXScreenDragConfig2 = (BdpXScreenDragConfig) settingsManager.getValueSafely("bdp_xscreen_drag_config", BdpXScreenDragConfig.class, bdpXScreenDragConfig);
        if (bdpXScreenDragConfig2 != null) {
            bdpXScreenDragConfig = bdpXScreenDragConfig2;
        }
        return bdpXScreenDragConfig.getEnable();
    }
}
