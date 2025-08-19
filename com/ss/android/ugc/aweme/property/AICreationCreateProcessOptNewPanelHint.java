package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("tools_ai_creation_lora_optimize_upload_tips")
/* loaded from: classes.dex */
public final class AICreationCreateProcessOptNewPanelHint {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AICreationCreateProcessOptNewPanelHint$hint$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.property.AICreationCreateProcessOptNewPanelHint$hint$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            String stringValue = ABManager.getInstance().getStringValue(true, "tools_ai_creation_lora_optimize_upload_tips", 31744, "上传 3-10 张照片，轻松制作专属写真。");
            if (stringValue == null) {
                return "";
            }
            return stringValue;
        }
    });
}
