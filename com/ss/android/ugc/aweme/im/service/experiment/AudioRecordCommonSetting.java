package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("im_audio_kit_record_common_setting")
/* loaded from: classes37.dex */
public final class AudioRecordCommonSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final CommonSettingData LIZ = new CommonSettingData("douyin_im_input_stream", true, 1000, CameraPositionSearchWaitTime.DEFAULT, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(430));

    public static final CommonSettingData LIZ() {
        return (CommonSettingData) LIZIZ.getValue();
    }
}
