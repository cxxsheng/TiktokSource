package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("use_new_image_type_in_cut_video")
/* loaded from: classes.dex */
public final class UseNewImageTypeInCutVideo {

    @Group(isDefault = true, value = "default")
    public static final int DEFAULT = 0;
    public static final UseNewImageTypeInCutVideo INSTANCE = new UseNewImageTypeInCutVideo();

    public final int getDEFAULT() {
        return DEFAULT;
    }

    public final boolean useVEJudge() {
        if (SettingsManager.getInstance().getIntValue("use_new_image_type_in_cut_video", 0) != 0) {
            return false;
        }
        return true;
    }

    public final boolean useDataJudge() {
        if (SettingsManager.getInstance().getIntValue("use_new_image_type_in_cut_video", 0) != 1) {
            return false;
        }
        return true;
    }
}
