package com.ss.android.ugc.aweme.experiment;

import X.C924550a3e;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("live_scrollable_area")
/* loaded from: classes16.dex */
public final class LiveScrollableAreaExp {

    @Group(isDefault = true, value = "默认配置")
    public static final C924550a3e LIZ = new C924550a3e();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(753));

    public static C924550a3e LIZ() {
        return (C924550a3e) LIZIZ.getValue();
    }
}
