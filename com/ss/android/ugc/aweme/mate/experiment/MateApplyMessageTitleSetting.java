package com.ss.android.ugc.aweme.mate.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("mate_apply_message_title")
/* loaded from: classes.dex */
public final class MateApplyMessageTitleSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MateApplyMessageTitleSetting$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.mate.experiment.MateApplyMessageTitleSetting$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("mate_apply_message_title", "附一句话告诉对方我是谁");
            if (stringValue == null) {
                return "附一句话告诉对方我是谁";
            }
            return stringValue;
        }
    });
}
