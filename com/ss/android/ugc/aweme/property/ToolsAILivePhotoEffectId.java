package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("tools_ai_live_photo_request_effect_id")
/* loaded from: classes.dex */
public final class ToolsAILivePhotoEffectId {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ToolsAILivePhotoEffectId$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.property.ToolsAILivePhotoEffectId$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "tools_ai_live_photo_request_effect_id", 31744, "113088589");
        }
    });
}
