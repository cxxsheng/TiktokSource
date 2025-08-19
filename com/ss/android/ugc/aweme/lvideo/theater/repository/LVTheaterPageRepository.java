package com.ss.android.ugc.aweme.lvideo.theater.repository;

import X.C09I3;
import X.C09I6;
import X.C09KN;
import X.C1G07;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.ss.android.ugc.aweme.feed.model.longvideo.GuideConfig;
import com.ss.android.ugc.aweme.lvideo.filter.utils.RetorfitUtilsKt;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadState;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadType;
import com.ss.android.ugc.aweme.lvideo.theater.model.PageEntityType;
import com.ss.android.ugc.aweme.lvideo.theater.repository.sub.EntityRepository;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes45.dex */
public final class LVTheaterPageRepository {
    public final CoroutineScope LIZ;
    public final Lazy LIZIZ;
    public final EntityRepository LIZJ;
    public final C09I3 LIZLLL;
    public final MutableSharedFlow<C09KN> LJ;
    public final SharedFlow<C09KN> LJFF;
    public final MutableSharedFlow<GuideConfig> LJI;
    public final SharedFlow<GuideConfig> LJII;
    public final MutableStateFlow<LoadState> LJIIIIZZ;
    public final StateFlow<LoadState> LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public final StateFlow LJIIL;
    public String LJIILIIL;
    public PageEntityType LJIILJJIL;
    public int LJIILL;
    public String LJIILLIIL;
    public boolean LJIIZILJ;
    public Job LJIJ;

    public final void LIZ() {
        boolean z = true;
        if (this.LJIILL == 1 || this.LJIILJJIL != PageEntityType.Channel) {
            z = false;
        }
        if (z) {
            if (this.LJIIJ && this.LJIIJJI) {
                EventBusWrapper.post(new C1G07("page_render_finish"));
                return;
            }
            return;
        }
        if (!this.LJIIJ) {
            return;
        }
        EventBusWrapper.post(new C1G07("page_render_finish"));
    }

    public LVTheaterPageRepository(CoroutineScope viewModelScope) {
        Intrinsics.checkNotNullParameter(viewModelScope, "viewModelScope");
        this.LIZ = viewModelScope;
        Lazy lazyLIZ = RetorfitUtilsKt.LIZ(TheaterApiV2.class);
        this.LIZIZ = lazyLIZ;
        EntityRepository entityRepository = new EntityRepository((TheaterApiV2) lazyLIZ.getValue());
        this.LIZJ = entityRepository;
        C09I3 c09i3 = new C09I3((TheaterApiV2) lazyLIZ.getValue());
        this.LIZLLL = c09i3;
        MutableSharedFlow<C09KN> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.LJ = mutableSharedFlowMutableSharedFlow$default;
        this.LJFF = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        MutableSharedFlow<GuideConfig> mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.LJI = mutableSharedFlowMutableSharedFlow$default2;
        this.LJII = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default2);
        MutableStateFlow<LoadState> MutableStateFlow = StateFlowKt.MutableStateFlow(LoadState.Normal);
        this.LJIIIIZZ = MutableStateFlow;
        this.LJIIIZ = FlowKt.asStateFlow(MutableStateFlow);
        this.LJIIL = FlowKt.stateIn(FlowKt.combine(entityRepository.LIZIZ, c09i3.LIZIZ, new LVTheaterPageRepository$data$1(this, null)), viewModelScope, SharingStarted.Companion.getEagerly(), C09I6.LIZIZ);
        this.LJIILIIL = "";
        this.LJIILJJIL = PageEntityType.Channel;
        this.LJIILLIIL = "";
    }

    public final void LIZIZ(Function0<Unit> function0) {
        if (this.LJIIZILJ) {
            return;
        }
        this.LJIIZILJ = true;
        Job job = this.LJIJ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        EntityRepository entityRepository = this.LIZJ;
        String str = this.LJIILIIL;
        PageEntityType pageEntityType = this.LJIILJJIL;
        int i = this.LJIILL;
        LoadType loadType = LoadType.REFRESH;
        FlowKt.launchIn(FlowKt.onCompletion(FlowKt.onEach(ResultKt.LJI(entityRepository.LIZ(str, pageEntityType, i, loadType, this.LJIILLIIL), new ALambdaS477S0200000_4(this, (LVTheaterPageRepository) function0, (Function0<Unit>) 91)), new LVTheaterPageRepository$refresh$2(this, null)), new LVTheaterPageRepository$refresh$3(this, null)), this.LIZ);
        if (this.LJIILL != 1 && this.LJIILJJIL == PageEntityType.Channel) {
            this.LJIIIIZZ.setValue(LoadState.Loading);
            FlowKt.launchIn(FlowKt.onCompletion(ResultKt.LJFF(ResultKt.LJI(this.LIZLLL.LIZ(loadType), new ALambdaS888S0100000_4(this, 569)), new ALambdaS888S0100000_4(this, 570)), new LVTheaterPageRepository$refresh$6(this, null)), this.LIZ);
        }
    }
}
