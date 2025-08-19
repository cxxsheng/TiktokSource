package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.JvmStatic;

@ABKey("studio_live_photo_effect_duration")
/* loaded from: classes.dex */
public final class LivePhotoEditExperiments {

    @Group(isDefault = true, value = "DEFAULT")
    public static final int DEFAULT = 500;
    public static final LivePhotoEditExperiments INSTANCE = new LivePhotoEditExperiments();

    @JvmStatic
    public static final int getValue() {
        return ABManager.getInstance().getIntValue(true, "studio_live_photo_effect_duration", 31744, DEFAULT);
    }
}
