package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("tools_edit_get_cover_setting")
/* loaded from: classes10.dex */
public final class EditCoverSetting {
    public static final EditCoverSetting INSTANCE = new EditCoverSetting();

    @Group(isDefault = true, value = "默认尺寸 540 * 960")
    public static final EditCoverConfig DEFAULT = new EditCoverConfig(540, 960);

    public final EditCoverConfig getDEFAULT() {
        return DEFAULT;
    }

    @JvmStatic
    public static final EditCoverConfig getConfig() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        EditCoverConfig editCoverConfig = DEFAULT;
        EditCoverConfig editCoverConfig2 = (EditCoverConfig) settingsManager.getValueSafely("tools_edit_get_cover_setting", EditCoverConfig.class, editCoverConfig);
        if (editCoverConfig2 != null) {
            return editCoverConfig2;
        }
        return editCoverConfig;
    }
}
