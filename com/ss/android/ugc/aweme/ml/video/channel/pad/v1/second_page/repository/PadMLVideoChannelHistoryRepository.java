package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.second_page.repository;

import X.C09FF;
import X.C09I5;
import X.C09IA;
import X.C1B38;
import X.C1B3W;
import X.C2202801B3b;
import X.InterfaceC2202891B3k;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes42.dex */
public final class PadMLVideoChannelHistoryRepository extends MLVideoChannelOutFlowRepository {
    public long LJIILJJIL;
    public final C2202801B3b LJIILL;
    public final Lazy LJIILLIIL;
    public boolean LJIIZILJ;

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository
    public final InterfaceC2202891B3k LJI() {
        return (InterfaceC2202891B3k) this.LJIILLIIL.getValue();
    }

    public PadMLVideoChannelHistoryRepository(MLVideoChannelType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LJIILJJIL = 0L;
        this.LJIILL = new C2202801B3b();
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(type, 917));
        this.LJIIZILJ = true;
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository
    public final Flow<C09I5<C1B3W>> LJIIJJI(PullType pullType) {
        Intrinsics.checkNotNullParameter(pullType, "pullType");
        if (pullType == PullType.REFRESH) {
            this.LJIILJJIL = 0L;
            this.LJIIZILJ = true;
        }
        if (this.LJIIZILJ) {
            return FlowKt.flowOn(FlowKt.flow(new PadMLVideoChannelHistoryRepository$loadNetwork$$inlined$transform$1(this.LJIILL.LIZIZ(new C09FF(this.LJIILJJIL, 12)), null, this, pullType)), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
        }
        return FlowKt.flowOf(new C09IA(new Exception("do not have more Data")));
    }

    @Override // com.ss.android.ugc.aweme.ml.video.channel.repository.MLVideoChannelOutFlowRepository
    public final Flow<C09I5<C1B3W>> LIZLLL(List<? extends C2Model> list, boolean z, C1B38 c1b38) {
        Intrinsics.checkNotNullParameter(list, "list");
        return LJIIJJI(PullType.REFRESH);
    }
}
