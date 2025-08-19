package com.ss.android.ugc.aweme.horizon.experiment;

import X.C1665100tK5;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("PhotosFpsOptAB")
/* loaded from: classes28.dex */
public final class PhotosFpsOptAB {

    @Group(isDefault = true, value = "线上，不优化")
    public static final PhotosFpsOptConfig LIZ = new PhotosFpsOptConfig(false, null, -1);
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final C1665100tK5 LIZLLL;
    public static final long LJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS331S0000000_33.get$arr$(441));
        LIZIZ = lazy;
        LIZJ = ((PhotosFpsOptConfig) lazy.getValue()).getJatoOpt();
        LIZLLL = ((PhotosFpsOptConfig) lazy.getValue()).getNitaViewConfig();
        LJ = ((PhotosFpsOptConfig) lazy.getValue()).getPageScrollMinGapMs();
    }
}
