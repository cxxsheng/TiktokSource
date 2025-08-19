package com.ss.android.ugc.aweme.lego.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("lego_resource_extra_thread_monitor_enable")
/* loaded from: classes21.dex */
public final class ResourceExtraThreadMonitorEnable {

    @Group(isDefault = true, value = "默认")
    public static final boolean DEFAULT = false;
    public static final String REPO_NAME = "repo_lego_resource_extra_thread_monitor_enable";
    public static final ResourceExtraThreadMonitorEnable INSTANCE = new ResourceExtraThreadMonitorEnable();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1191));

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }

    public final void update() {
        if (ProcessRuntime.INSTANCE.checkProcess(1)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_lego_experiment", 1).storeBoolean(REPO_NAME, ABManager.getInstance().getBooleanValue(true, "lego_resource_extra_thread_monitor_enable", 31744, false));
        }
    }
}
