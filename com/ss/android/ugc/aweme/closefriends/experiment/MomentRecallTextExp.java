package com.ss.android.ugc.aweme.closefriends.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("moment_recall_text")
/* loaded from: classes.dex */
public final class MomentRecallTextExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MomentRecallTextExp$text$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.closefriends.experiment.MomentRecallTextExp$text$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = SettingsManager.getInstance().getStringValue("moment_recall_text", "当前内容处于非公开状态,已自动跳转");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            return stringValue;
        }
    });
}
