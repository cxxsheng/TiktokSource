package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository;

import X.C09I5;
import X.C1B3X;
import X.C1B3Y;
import X.C2034307rG;
import X.C2202791B3a;
import X.C2202801B3b;
import X.C2202831B3e;
import X.C2384211IEu;
import X.C405990FpC;
import X.InterfaceC2202101B0j;
import X.InterfaceC2202891B3k;
import X.InterfaceC942300aWH;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes42.dex */
public final class PadMLVideoChannelOutFlowRepository extends MLVideoChannelOutFlowRepository implements InterfaceC2202101B0j {
    public final C2202801B3b LJIILJJIL;
    public final C2202791B3a LJIILL;
    public final Lazy LJIILLIIL;

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository
    public final FlowUseCase<C2202831B3e, MLViewChannelResponse> LJFF() {
        return new C1B3Y();
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository
    public final InterfaceC2202891B3k LJI() {
        return (InterfaceC2202891B3k) this.LJIILLIIL.getValue();
    }

    @Override // X.InterfaceC2202101B0j
    public final Flow<C09I5<C2034307rG>> LIZ(long j) {
        return FlowKt.flowOn(FlowKt.flow(new PadMLVideoChannelOutFlowRepository$loadRecommendUserData$$inlined$transform$1(this.LJIILL.LIZIZ(new C405990FpC(j, 10)), null)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }

    public PadMLVideoChannelOutFlowRepository(MLVideoChannelType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LJIILJJIL = new C2202801B3b();
        this.LJIILL = new C2202791B3a();
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(type, 916));
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository
    public final C2202831B3e LJIILIIL(C2202831B3e params) {
        Intrinsics.checkNotNullParameter(params, "params");
        int iLJIJJ = C2384211IEu.LIZIZ.LJIJJ() * 2;
        Map mutableMap = MapsKt__MapsKt.toMutableMap(params.LIZ);
        mutableMap.put("count", String.valueOf(iLJIJJ));
        return new C2202831B3e(mutableMap, params.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository
    public final void LIZJ(List<Aweme> source) {
        InterfaceC942300aWH interfaceC942300aWH;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(source, "source");
        ArrayList arrayList = new ArrayList();
        Iterator<C2Model> it = C1B3X.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C2Model next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C2Model c2Model = next;
            if ((c2Model instanceof InterfaceC942300aWH) && (interfaceC942300aWH = (InterfaceC942300aWH) c2Model) != null && (aweme = interfaceC942300aWH.getAweme()) != null) {
                arrayList.add(aweme);
            }
        }
        C1B3X.LIZ.clear();
        arrayList.addAll(source);
        source.clear();
        source.addAll(arrayList);
    }
}
