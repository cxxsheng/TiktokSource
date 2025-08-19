package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_system_volume_zero_toast")
/* loaded from: classes.dex */
public final class SystemVolumeToastZeroToastSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SystemVolumeToastZeroToastSetting$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.abtest.SystemVolumeToastZeroToastSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("im_system_volume_zero_toast", "请调高音量播放");
            if (stringValue == null) {
                Lazy lazy = SystemVolumeToastZeroToastSetting.LIZ;
                return "请调高音量播放";
            }
            return stringValue;
        }
    });
}
