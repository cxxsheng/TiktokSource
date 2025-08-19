package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

@SettingsKey("detail_camera_entrance_filter")
/* loaded from: classes38.dex */
public final class DetailCameraFilterSceneSetting {
    public static final DetailCameraFilterSceneSetting INSTANCE = new DetailCameraFilterSceneSetting();

    @Group(isDefault = true, value = "默认过滤场景List")
    public static final String[] defaultValue = {"offline_mode", "inside_flashback", "chat", "experience_more_page", "homepage_pad_kids", "homepage_pad_kids_tab"};
    public static final Lazy configValue$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(282));

    public final String[] getDefaultValue() {
        return defaultValue;
    }

    public final String[] getConfigValue() {
        return (String[]) configValue$delegate.getValue();
    }

    @JvmStatic
    public static final boolean filterCamera(String str) {
        if (str != null) {
            return ArraysKt___ArraysKt.contains(INSTANCE.getConfigValue(), str);
        }
        return false;
    }
}
