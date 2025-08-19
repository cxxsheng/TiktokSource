package com.ss.android.ugc.aweme.lego.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("task_condition_dynamic_enable")
/* loaded from: classes21.dex */
public final class DynamicConditionEnable {

    @Group(isDefault = true, value = "默认值")
    public static final boolean DEFAULT = false;
    public static final String REPO_TASK_CONDITION_DYNAMIC_ENABLE = "repo_task_condition_dynamic_enable";
    public static final DynamicConditionEnable INSTANCE = new DynamicConditionEnable();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1002));

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }

    public final void updateConfig() {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).storeBoolean(REPO_TASK_CONDITION_DYNAMIC_ENABLE, ABManager.getInstance().getBooleanValue(true, "task_condition_dynamic_enable", 31744, false));
    }
}
