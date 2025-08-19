package com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("studio_save_local_opt_review_bach_effect_id")
/* loaded from: classes.dex */
public final class SaveLocalBachDetectEffectId {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SaveLocalBachDetectEffectId$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.publish.editsavelocal.bachdetect.SaveLocalBachDetectEffectId$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("studio_save_local_opt_review_bach_effect_id", "114515595");
        }
    });
}
