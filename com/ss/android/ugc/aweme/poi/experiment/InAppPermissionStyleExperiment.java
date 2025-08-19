package com.ss.android.ugc.aweme.poi.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import defpackage.h2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

@ABKey("groupon_location_inapp_optimize_v2")
/* loaded from: classes26.dex */
public final class InAppPermissionStyleExperiment {

    @Group(isDefault = true, value = "线上样式")
    public static final h2 LIZ = new h2(false, 10000, null);
    public static final Lazy LIZIZ;

    static {
        new h2(true, 10000, null);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(352));
    }
}
