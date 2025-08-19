package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@SettingsKey("support_unify_aigc_edit_loading_config")
/* loaded from: classes2.dex */
public final class SupportUnifyAIGCEditLoadingConfig {
    public static final SupportUnifyAIGCEditLoadingConfig INSTANCE = new SupportUnifyAIGCEditLoadingConfig();

    @Group("config")
    public static final Map<String, UnifyLoadingTimeConsumingModel> DEFAULT = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("prop", new UnifyLoadingTimeConsumingModel(30000, 30000, 60000, null, null, false)));
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(548));
    public static final Lazy getConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(549));

    public final Map<String, UnifyLoadingTimeConsumingModel> getDEFAULT() {
        return DEFAULT;
    }

    public final Map<String, UnifyLoadingTimeConsumingModel> getConfig() {
        return (Map) config$delegate.getValue();
    }

    public final Map<String, UnifyLoadingTimeConsumingModel> getGetConfig() {
        return (Map) getConfig$delegate.getValue();
    }
}
