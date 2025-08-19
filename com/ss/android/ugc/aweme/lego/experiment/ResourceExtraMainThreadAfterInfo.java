package com.ss.android.ugc.aweme.lego.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("lego_resource_extra_main_thread_after_info")
/* loaded from: classes21.dex */
public final class ResourceExtraMainThreadAfterInfo {

    @Group(isDefault = true, value = "默认")
    public static final long DEFAULT = 0;
    public static final String REPO_LEGO_RESOURCE_EXTRA_MAIN_THREAD_AFTER_INFO = "repo_lego_resource_extra_main_thread_after_info";
    public static final ResourceExtraMainThreadAfterInfo INSTANCE = new ResourceExtraMainThreadAfterInfo();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1188));

    public final CpuScheduleInfo getValue() {
        return (CpuScheduleInfo) value$delegate.getValue();
    }

    public final void update() {
        if (ProcessRuntime.INSTANCE.checkProcess(1)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_lego_experiment", 1).storeLong(REPO_LEGO_RESOURCE_EXTRA_MAIN_THREAD_AFTER_INFO, ABManager.getInstance().getLongValue(true, "lego_resource_extra_main_thread_after_info", 31744, 0L));
        }
    }
}
