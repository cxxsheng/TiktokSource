package com.ss.android.ugc.aweme.property;

import X.C421120GWl;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@SettingsKey("tools_ai_creation_lora_ugc_custom_keywords_config")
/* loaded from: classes2.dex */
public final class AICreationLoraUgcCustomKeywordsConfig {

    @Group(isDefault = true, value = "默认")
    public static final C421120GWl LIZ = new C421120GWl(18, 400);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(390));

    public static int LIZ() {
        Integer numLIZIZ;
        C421120GWl c421120GWl = (C421120GWl) LIZIZ.getValue();
        if (c421120GWl != null && (numLIZIZ = c421120GWl.LIZIZ()) != null) {
            return numLIZIZ.intValue();
        }
        return 400;
    }
}
