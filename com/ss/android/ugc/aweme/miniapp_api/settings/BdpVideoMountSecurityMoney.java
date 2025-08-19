package com.ss.android.ugc.aweme.miniapp_api.settings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("bdp_video_mount_security_money_config")
/* loaded from: classes33.dex */
public final class BdpVideoMountSecurityMoney {
    public static final BdpVideoMountSecurityMoney INSTANCE = new BdpVideoMountSecurityMoney();

    @Group
    public static final BdpVideoMountSecurityMoneyConfig VALUE = new BdpVideoMountSecurityMoneyConfig();

    public final BdpVideoMountSecurityMoneyConfig getVALUE() {
        return VALUE;
    }

    public final boolean getEnable() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        BdpVideoMountSecurityMoneyConfig bdpVideoMountSecurityMoneyConfig = VALUE;
        BdpVideoMountSecurityMoneyConfig bdpVideoMountSecurityMoneyConfig2 = (BdpVideoMountSecurityMoneyConfig) settingsManager.getValueSafely("bdp_video_mount_security_money_config", BdpVideoMountSecurityMoneyConfig.class, bdpVideoMountSecurityMoneyConfig);
        if (bdpVideoMountSecurityMoneyConfig2 != null) {
            bdpVideoMountSecurityMoneyConfig = bdpVideoMountSecurityMoneyConfig2;
        }
        return bdpVideoMountSecurityMoneyConfig.getEnable();
    }

    public final String getSchema() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        BdpVideoMountSecurityMoneyConfig bdpVideoMountSecurityMoneyConfig = VALUE;
        BdpVideoMountSecurityMoneyConfig bdpVideoMountSecurityMoneyConfig2 = (BdpVideoMountSecurityMoneyConfig) settingsManager.getValueSafely("bdp_video_mount_security_money_config", BdpVideoMountSecurityMoneyConfig.class, bdpVideoMountSecurityMoneyConfig);
        if (bdpVideoMountSecurityMoneyConfig2 != null) {
            bdpVideoMountSecurityMoneyConfig = bdpVideoMountSecurityMoneyConfig2;
        }
        return bdpVideoMountSecurityMoneyConfig.getSchema();
    }
}
