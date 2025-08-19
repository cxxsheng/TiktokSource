package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("tools_ai_creation_lora_ref_image_local_check_effect_id")
/* loaded from: classes.dex */
public final class AICreationLoraRefImageLocalCheckEffectId {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AICreationLoraRefImageLocalCheckEffectId$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.property.AICreationLoraRefImageLocalCheckEffectId$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("tools_ai_creation_lora_ref_image_local_check_effect_id", "88533862");
        }
    });
}
