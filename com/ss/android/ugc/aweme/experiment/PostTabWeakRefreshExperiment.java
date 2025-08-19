package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("post_tab_weak_refresh_experiment")
/* loaded from: classes44.dex */
public final class PostTabWeakRefreshExperiment {

    @Group(isDefault = true, value = "对照组")
    public static final WeakRefreshConfig LIZ = new WeakRefreshConfig();
    public static final Lazy LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(118));
        LIZIZ = lazy;
        LIZJ = ((WeakRefreshConfig) lazy.getValue()).getForceRefreshInterval();
        LIZLLL = ((WeakRefreshConfig) lazy.getValue()).getWeakRefreshCount();
    }
}
