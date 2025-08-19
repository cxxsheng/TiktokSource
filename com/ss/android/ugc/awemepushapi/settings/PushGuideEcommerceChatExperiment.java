package com.ss.android.ugc.awemepushapi.settings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.NoCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@NoCache
@ABKey("ecommerce_chat_push_guide_migrate")
/* loaded from: classes.dex */
public final class PushGuideEcommerceChatExperiment {
    public static final PushGuideEcommerceChatExperiment INSTANCE = new PushGuideEcommerceChatExperiment();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PushGuideEcommerceChatExperiment$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.awemepushapi.settings.PushGuideEcommerceChatExperiment$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(false, "ecommerce_chat_push_guide_migrate", 31744, false));
        }
    });

    public final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
