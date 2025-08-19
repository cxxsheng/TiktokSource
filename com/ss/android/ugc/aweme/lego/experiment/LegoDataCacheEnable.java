package com.ss.android.ugc.aweme.lego.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("lego_data_cache_enable")
/* loaded from: classes21.dex */
public final class LegoDataCacheEnable {

    @Group(isDefault = true, value = "禁用")
    public static final int DEFAULT = 0;
    public static final int ENABLE_REPORT_HELPER = 4;
    public static final int ENABLE_SESSION_HANDLER = 2;
    public static final int ENABLE_SESSION_HELPER = 1;
    public static final String REPO_SESSION_CACHE_ENABLE = "repo_lego_data_cache_enable";
    public static final LegoDataCacheEnable INSTANCE = new LegoDataCacheEnable();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1156));
    public static final Lazy enableSessionHelper$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1155));
    public static final Lazy enableSessionHandler$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1154));
    public static final Lazy enableReportHelper$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1153));

    public final boolean getEnableReportHelper() {
        return ((Boolean) enableReportHelper$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableSessionHandler() {
        return ((Boolean) enableSessionHandler$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableSessionHelper() {
        return ((Boolean) enableSessionHelper$delegate.getValue()).booleanValue();
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    public final void updateConfig() {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).storeInt(REPO_SESSION_CACHE_ENABLE, ABManager.getInstance().getIntValue(true, "lego_data_cache_enable", 31744, 0));
    }
}
