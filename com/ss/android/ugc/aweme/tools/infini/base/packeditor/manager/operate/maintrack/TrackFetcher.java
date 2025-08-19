package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack;

import X.C766990Tw6;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseFetcher;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class TrackFetcher extends BaseFetcher<TrackModel> {
    public final C766990Tw6 LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    public TrackFetcher(C766990Tw6 nleTrackMsg) {
        Intrinsics.checkNotNullParameter(nleTrackMsg, "nleTrackMsg");
        this.LIZ = nleTrackMsg;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(275));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(529));
    }
}
