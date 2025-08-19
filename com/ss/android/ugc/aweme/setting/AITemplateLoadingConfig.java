package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("tools_ai_template_loading_config")
/* loaded from: classes2.dex */
public final class AITemplateLoadingConfig {
    public static final AITemplateLoadingConfig INSTANCE = new AITemplateLoadingConfig();

    @Group(isDefault = true, value = "config")
    public static final UnifyLoadingTimeConsumingModel DEFAULT = new UnifyLoadingTimeConsumingModel(30000, 30000, 60000, new PollingConfig(5000), new PollingConfig(60000), false);
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(530));

    public final UnifyLoadingTimeConsumingModel getDEFAULT() {
        return DEFAULT;
    }

    public final UnifyLoadingTimeConsumingModel getValue() {
        return (UnifyLoadingTimeConsumingModel) value$delegate.getValue();
    }
}
