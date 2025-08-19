package com.ss.android.ugc.aweme.lego.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("lego_resource_extra_lock")
/* loaded from: classes21.dex */
public final class ResourceExtraLock {

    @Group(isDefault = true, value = "默认")
    public static final long DEFAULT = 0;
    public static final long ENABLE_MASK = 1;
    public static final String REPO_LEGO_RESOURCE_EXTRA_LOCK = "repo_lego_resource_extra_lock";
    public static final ResourceExtraLock INSTANCE = new ResourceExtraLock();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1187));
    public static final Lazy enableLock$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1186));

    public final boolean getEnableLock() {
        return ((Boolean) enableLock$delegate.getValue()).booleanValue();
    }

    public final long getValue() {
        return ((Number) value$delegate.getValue()).longValue();
    }

    public final void update() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_lego_experiment", 1).storeLong(REPO_LEGO_RESOURCE_EXTRA_LOCK, ABManager.getInstance().getLongValue(true, "lego_resource_extra_lock", 31744, 0L));
    }
}
