package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("main_thread_biased_config")
/* loaded from: classes21.dex */
public final class MainThreadBiasedOpt {

    @Group(english = "default", isDefault = true, value = "不优化")
    public static final ThreadBiasedConfig LIZ = new ThreadBiasedConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(741));
}
