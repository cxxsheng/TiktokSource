package com.ss.android.ugc.aweme.welfare.settings;

import android.text.TextUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("welfare_task_finish_text")
/* loaded from: classes.dex */
public final class WelfareSunlightSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((WelfareSunlightSetting$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.welfare.settings.WelfareSunlightSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("welfare_task_finish_text", "今日视频任务完成");
            if (!(!TextUtils.isEmpty(stringValue)) || stringValue == null) {
                return "今日视频任务完成";
            }
            return stringValue;
        }
    });
}
