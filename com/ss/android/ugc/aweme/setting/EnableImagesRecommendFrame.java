package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("enable_images_recommend_frame_upload")
/* loaded from: classes.dex */
public final class EnableImagesRecommendFrame {
    public static final EnableImagesRecommendFrame INSTANCE = new EnableImagesRecommendFrame();

    @Group(isDefault = true, value = "默认开启")
    public static final boolean DEFAULT = true;

    public final boolean getDEFAULT() {
        return DEFAULT;
    }

    @JvmStatic
    public static final boolean enable() {
        return SettingsManager.getInstance().getBooleanValue("enable_images_recommend_frame_upload", true);
    }
}
