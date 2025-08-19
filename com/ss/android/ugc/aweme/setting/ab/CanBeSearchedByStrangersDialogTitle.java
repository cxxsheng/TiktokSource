package com.ss.android.ugc.aweme.setting.ab;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("can_be_searched_by_strangers_dialog_title")
/* loaded from: classes.dex */
public final class CanBeSearchedByStrangersDialogTitle {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<String>() { // from class: com.ss.android.ugc.aweme.setting.ab.CanBeSearchedByStrangersDialogTitle$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("can_be_searched_by_strangers_dialog_title", "可以被陌生人搜索到");
        }
    });
}
