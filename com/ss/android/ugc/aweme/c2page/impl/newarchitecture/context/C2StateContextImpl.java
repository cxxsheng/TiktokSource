package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.context;

import X.C0ME3;
import X.C0MEI;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.context.LoadMoreStatus;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.context.RefreshStatus;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2FeedStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes6.dex */
public final class C2StateContextImpl {
    public final C0ME3 LIZ;
    public final MutableSharedFlow<RefreshStatus> LIZIZ;
    public final MutableStateFlow<Boolean> LIZJ;
    public final MutableStateFlow<Boolean> LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final MutableSharedFlow<LoadMoreStatus> LJII;

    public final boolean LIZJ() {
        return this.LIZJ.getValue().booleanValue();
    }

    public final boolean LIZLLL() {
        return this.LIZLLL.getValue().booleanValue();
    }

    public final void LJ() {
        C0ME3 c0me3 = this.LIZ;
        c0me3.WE0(Reflection.getOrCreateKotlinClass(C0MEI.class), c0me3.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS897S0100000_13(this, 91));
    }

    public final void LIZ(LoadMoreStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        BuildersKt__Builders_commonKt.launch$default(this.LIZ.LLJIJIL(), null, null, new C2StateContextImpl$emitLoadMoreStatus$1(this, status, null), 3, null);
    }

    public final void LIZIZ(RefreshStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        BuildersKt__Builders_commonKt.launch$default(this.LIZ.LLJIJIL(), null, null, new C2StateContextImpl$emitRefreshStatus$1(this, status, null), 3, null);
    }

    public final void LJI(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        FlowKt.launchIn(FlowKt.onEach(this.LIZJ, new C2StateContextImpl$observeInitSucceeded$1(action, null)), this.LIZ.LLJIJIL());
    }

    public final void LJII(Function1<? super LoadMoreStatus, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        FlowKt.launchIn(FlowKt.onEach(this.LJII, new C2StateContextImpl$observeLoadMoreStatus$1(action, null)), this.LIZ.LLJIJIL());
    }

    public final void LJIIIIZZ(Function1<? super Boolean, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        FlowKt.launchIn(FlowKt.onEach(this.LIZLLL, new C2StateContextImpl$observePageVisibilityChange$1(action, null)), this.LIZ.LLJIJIL());
    }

    public final void LJIIIZ(Function1<? super RefreshStatus, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        FlowKt.launchIn(FlowKt.onEach(this.LIZIZ, new C2StateContextImpl$observeRefreshStatus$1(action, null)), this.LIZ.LLJIJIL());
    }

    public C2StateContextImpl(C0ME3 archContext) {
        Intrinsics.checkNotNullParameter(archContext, "archContext");
        this.LIZ = archContext;
        this.LIZIZ = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        Boolean bool = Boolean.FALSE;
        this.LIZJ = StateFlowKt.MutableStateFlow(bool);
        this.LIZLLL = StateFlowKt.MutableStateFlow(bool);
        this.LJII = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    }

    public final void LJFF(Function1<? super Boolean, Unit> action) {
        C2FeedStatus status;
        MutableStateFlow<Boolean> feedAtTop;
        Flow flowOnEach;
        Intrinsics.checkNotNullParameter(action, "action");
        C2Feed c2Feed = ((C2FeedComponent) this.LIZ.N20(Reflection.getOrCreateKotlinClass(C2FeedComponent.class))).q;
        if (c2Feed != null && (status = c2Feed.getStatus()) != null && (feedAtTop = status.getFeedAtTop()) != null && (flowOnEach = FlowKt.onEach(feedAtTop, new C2StateContextImpl$observeFeedAtTopStatus$1(action, null))) != null) {
            FlowKt.launchIn(flowOnEach, this.LIZ.LLJIJIL());
        }
    }
}
