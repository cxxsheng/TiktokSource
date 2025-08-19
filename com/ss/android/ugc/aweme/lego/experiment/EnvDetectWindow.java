package com.ss.android.ugc.aweme.lego.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("lego_env_detect_window")
/* loaded from: classes21.dex */
public final class EnvDetectWindow {

    @Group(isDefault = true, value = "默认值")
    public static final long DEFAULT = 2000001000;
    public static final String REPO_LEGO_ENV_DETECT_WINDOW = "repo_lego_env_detect_window";
    public static final int WINDOW_MASK = 100000000;
    public static final EnvDetectWindow INSTANCE = new EnvDetectWindow();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1004));
    public static final Lazy window$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1005));
    public static final Lazy updateDuration$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1003));

    public final long getUpdateDuration() {
        return ((Number) updateDuration$delegate.getValue()).longValue();
    }

    public final long getValue() {
        return ((Number) value$delegate.getValue()).longValue();
    }

    public final long getWindow() {
        return ((Number) window$delegate.getValue()).longValue();
    }

    public final void update() {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).storeLong(REPO_LEGO_ENV_DETECT_WINDOW, ABManager.getInstance().getLongValue(true, "lego_env_detect_window", 31744, DEFAULT));
    }
}
