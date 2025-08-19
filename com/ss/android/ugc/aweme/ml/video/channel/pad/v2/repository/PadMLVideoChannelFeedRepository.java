package com.ss.android.ugc.aweme.ml.video.channel.pad.v2.repository;

import X.C09I5;
import X.C1B3Y;
import X.C2034307rG;
import X.C2202791B3a;
import X.C2202831B3e;
import X.C405990FpC;
import X.InterfaceC2202101B0j;
import X.InterfaceC2202891B3k;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v2.strategy.PadMLFeedPageLayoutStrategy;
import com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes42.dex */
public final class PadMLVideoChannelFeedRepository extends MLVideoChannelOutFlowRepository implements InterfaceC2202101B0j {
    public final C2202791B3a LJIILJJIL;
    public final C1B3Y LJIILL;
    public final PadMLFeedPageLayoutStrategy LJIILLIIL;

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository
    public final FlowUseCase LJFF() {
        return this.LJIILL;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository
    public final InterfaceC2202891B3k LJI() {
        return this.LJIILLIIL;
    }

    public PadMLVideoChannelFeedRepository(MLVideoChannelType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LJIILJJIL = new C2202791B3a();
        this.LJIILL = new C1B3Y();
        this.LJIILLIIL = new PadMLFeedPageLayoutStrategy(type);
    }

    @Override // X.InterfaceC2202101B0j
    public final Flow<C09I5<C2034307rG>> LIZ(long j) {
        return FlowKt.flowOn(FlowKt.flow(new PadMLVideoChannelFeedRepository$loadRecommendUserData$$inlined$transform$1(this.LJIILJJIL.LIZIZ(new C405990FpC(j, 3)), null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository
    public final C2202831B3e LJIILIIL(C2202831B3e params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Map mutableMap = MapsKt__MapsKt.toMutableMap(params.LIZ);
        mutableMap.put("count", "15");
        return new C2202831B3e(mutableMap, params.LIZIZ);
    }
}
