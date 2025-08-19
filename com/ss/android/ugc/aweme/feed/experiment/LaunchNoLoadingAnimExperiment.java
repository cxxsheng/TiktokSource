package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("launch_no_loading_anim")
/* loaded from: classes21.dex */
public final class LaunchNoLoadingAnimExperiment {
    public static boolean LIZ = true;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS325S0000000_27.get$arr$(865));
    public static volatile boolean LIZJ;

    @JvmStatic
    public static final void LIZ() {
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("key_launch_no_loading_anim", ABManager.getInstance().getBooleanValue(true, "launch_no_loading_anim", 31744, false));
    }
}
