package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.im.core.abtest.SdkOptionsConvLabelConfig;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("im_multitab_data_control_settings")
/* loaded from: classes37.dex */
public final class IMMessagesNewTabLabelDataControl {
    public static final IMMessagesNewTabLabelDataControl INSTANCE = new IMMessagesNewTabLabelDataControl();

    @Group(isDefault = true, value = "默认配置")
    public static final SdkOptionsConvLabelConfig CONFIG = new SdkOptionsConvLabelConfig();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(431));

    @JvmStatic
    public static final int getQueryUnlabeledConvNum$im_export_release() {
        SdkOptionsConvLabelConfig value = INSTANCE.getValue();
        if (value != null) {
            return value.LIZ();
        }
        return LivePhotoEditExperiments.DEFAULT;
    }

    private final SdkOptionsConvLabelConfig getValue() {
        return (SdkOptionsConvLabelConfig) value$delegate.getValue();
    }
}
