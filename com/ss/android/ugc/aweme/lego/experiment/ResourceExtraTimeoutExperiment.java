package com.ss.android.ugc.aweme.lego.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("lego_resource_extra_timeout_experiment")
/* loaded from: classes21.dex */
public final class ResourceExtraTimeoutExperiment {

    @Group(isDefault = true, value = "默认")
    public static final long DEFAULT = 0;
    public static final String REPO_LEGO_RESOURCE_EXTRA_TIMEOUT_VALUE = "repo_lego_resource_extra_timeout_value";
    public static volatile boolean timeout;
    public static final ResourceExtraTimeoutExperiment INSTANCE = new ResourceExtraTimeoutExperiment();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1192));

    public final boolean getTimeout() {
        return timeout;
    }

    public final long getValue$lego_release() {
        return ((Number) value$delegate.getValue()).longValue();
    }

    public final void update() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_lego_experiment", 1).storeLong(REPO_LEGO_RESOURCE_EXTRA_TIMEOUT_VALUE, ABManager.getInstance().getLongValue(true, "lego_resource_extra_timeout_experiment", 31744, 0L));
    }

    public final void setTimeout(boolean z) {
        timeout = z;
    }
}
