package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@SettingsKey("support_unify_aigc_edit_loading_ugc_lora_consuming")
/* loaded from: classes2.dex */
public final class SupportUnifyAIGCEditLoadingUGCLoraConsuming {
    public static final SupportUnifyAIGCEditLoadingUGCLoraConsuming INSTANCE = new SupportUnifyAIGCEditLoadingUGCLoraConsuming();

    @Group("config")
    public static final UGCLoraTimeConsuming DEFAULT = new UGCLoraTimeConsuming(24000, 45000);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(553));

    public final UGCLoraTimeConsuming getDEFAULT() {
        return DEFAULT;
    }

    public final UGCLoraTimeConsuming getConfig() {
        return (UGCLoraTimeConsuming) config$delegate.getValue();
    }
}
