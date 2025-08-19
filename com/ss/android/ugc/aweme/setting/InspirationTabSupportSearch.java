package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("inspiration_tab_support_search")
/* loaded from: classes2.dex */
public final class InspirationTabSupportSearch {
    public static final InspirationTabSupportSearch INSTANCE = new InspirationTabSupportSearch();

    @Group(isDefault = true, value = "默认配置")
    public static final InspirationSearchConfig DEFAULT_CONFIG = new InspirationSearchConfig(false, 15, 20, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    public static final Lazy config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(539));

    @JvmStatic
    public static final boolean enable() {
        return INSTANCE.getConfig().getEnable();
    }

    private final InspirationSearchConfig getConfig() {
        return (InspirationSearchConfig) config$delegate.getValue();
    }

    @JvmStatic
    public static final int searchFetchCount() {
        return INSTANCE.getConfig().getSearchFetchCount();
    }

    @JvmStatic
    public static final long searchTimeOut() {
        return INSTANCE.getConfig().getSearchTimeOut();
    }

    @JvmStatic
    public static final int sugMaxCount() {
        return INSTANCE.getConfig().getSugMaxCount();
    }
}
