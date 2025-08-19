package com.ss.android.ugc.aweme.services.share_story.abs;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.collections.ArraysKt___ArraysKt;

@SettingsKey("creation_share_story_in_new_arch_supported_video_types")
/* loaded from: classes.dex */
public final class ShareStoryNewArchV2SupportedVideoTypes {
    public static final ShareStoryNewArchV2SupportedVideoTypes INSTANCE = new ShareStoryNewArchV2SupportedVideoTypes();

    @Group(isDefault = true, value = "默认值")
    public static final String[] DEFAULT = new String[0];

    public final boolean isSupported(Aweme aweme) {
        String[] strArr;
        if (aweme == null) {
            return false;
        }
        SettingsManager settingsManager = SettingsManager.getInstance();
        String[] strArr2 = DEFAULT;
        String[] strArr3 = (String[]) settingsManager.getValueSafely("creation_share_story_in_new_arch_supported_video_types", String[].class, strArr2);
        if (strArr3 == null) {
            strArr = strArr2;
        } else {
            strArr = strArr3;
        }
        if (strArr.length != 0) {
            if (strArr3 != null) {
                strArr2 = strArr3;
            }
            if (!ArraysKt___ArraysKt.contains(strArr2, String.valueOf(aweme.getAwemeType()))) {
                return false;
            }
        }
        return true;
    }
}
