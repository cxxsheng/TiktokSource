package com.ss.android.ugc.aweme.c2recommend.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("c2_applog_flush_exp")
/* loaded from: classes24.dex */
public final class C2ApplogFlushExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C2ApplogFlushConfig LIZ = new C2ApplogFlushConfig(false, false, false, 12.0f, 12.0f);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(173));

    public static C2ApplogFlushConfig LIZ() {
        return (C2ApplogFlushConfig) LIZIZ.getValue();
    }
}
