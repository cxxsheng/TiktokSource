package com.ss.android.ugc.aweme.pad_impl.performance.experiment;

import X.C786180Ulx;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("pad_event_distributor")
/* loaded from: classes13.dex */
public final class PadEventDistributorExperiment {

    @Group(isDefault = true)
    public static final C786180Ulx LIZ = new C786180Ulx(false, false, 160, false, 500, 0.99f);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(790));

    public static C786180Ulx LIZ() {
        return (C786180Ulx) LIZIZ.getValue();
    }
}
