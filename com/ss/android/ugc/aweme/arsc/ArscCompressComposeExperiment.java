package com.ss.android.ugc.aweme.arsc;

import X.C21735219v9;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS343S0000000_45;

@ABKey("arsc_compress_performance_ab_v3")
/* loaded from: classes41.dex */
public final class ArscCompressComposeExperiment {

    @Group(isDefault = true, value = "关闭所有优化")
    public static final C21735219v9 LIZ = new C21735219v9();
    public static final Lazy LIZIZ;

    static {
        new C21735219v9();
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS343S0000000_45.get$arr$(4));
    }
}
