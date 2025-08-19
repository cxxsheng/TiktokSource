package com.bytedance.locallife.poi.poidetail.container.helper;

import X.C1905550zZu;
import X.C1917940ztt;
import com.bytedance.locallife.poi.experiment.PoiChunkDelayStrategyExperiment;
import com.bytedance.locallife.poi.fragment.PoiDetailBizContainerFragment;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiChunkLoadStrategyHelper {
    public final PoiDetailBizContainerFragment LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final HashSet<String> LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public PoiChunkLoadStrategyHelper(PoiDetailBizContainerFragment fragment, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = z;
        C1917940ztt c1917940ztt = (C1917940ztt) PoiChunkDelayStrategyExperiment.LIZIZ.getValue();
        this.LIZJ = 1500L;
        this.LIZLLL = 500L;
        int i = C1905550zZu.LIZ;
        int iLIZ = C1905550zZu.LIZ(fragment.getContext());
        this.LIZJ = c1917940ztt.LIZ(iLIZ);
        this.LIZLLL = c1917940ztt.LIZIZ(iLIZ);
        this.LJ = new HashSet<>();
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 211));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 212));
    }
}
