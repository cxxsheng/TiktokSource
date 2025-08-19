package com.ss.android.ugc.aweme.image.experiment;

import X.C1885100z2v;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("ignore_cache_only_first")
/* loaded from: classes32.dex */
public final class ABIgnoreCacheOnlyFirst {

    @Group(isDefault = true, value = "默认不优化")
    public static final C1885100z2v LIZ = new C1885100z2v();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(548));

    public static C1885100z2v LIZ() {
        return (C1885100z2v) LIZIZ.getValue();
    }
}
