package com.ss.android.ugc.asve.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("edit_page_return_save_draft_back_action_config")
/* loaded from: classes.dex */
public final class EditPageReturnSaveDraftBackActionConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((EditPageReturnSaveDraftBackActionConfig$value$2) new Function0<String>() { // from class: com.ss.android.ugc.asve.setting.EditPageReturnSaveDraftBackActionConfig$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("edit_page_return_save_draft_back_action_config", "streak_achievement");
        }
    });
}
