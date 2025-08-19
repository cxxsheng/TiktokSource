package com.bytedance.kmp.live.commonui.feed.vm;

import X.AbstractC385490ExE;
import X.C385460ExB;
import X.C385470ExC;
import X.C385480ExD;
import X.C385640ExT;
import X.C385650ExU;
import X.C385680ExX;
import X.C388510F5a;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.kmp.live.commonui.feed.DuxStatusEnum;
import com.bytedance.kmp.live.commonui.feed.FlexListDataCenter;
import com.bytedance.kmp.live.commonui.feed.FlexListDataRepository;
import com.bytedance.kmp.live.ug.livetab.skylight.util.OperationPageALogger;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class FlexListViewModel<P, R> extends C388510F5a {
    public final C385460ExB<P, R> b;
    public final MutableStateFlow<C385640ExT<P, R>> c;
    public final StateFlow<C385640ExT<P, R>> d;
    public final MutableStateFlow<C385680ExX> e;
    public final FlexListDataRepository<P, R> f;
    public final Function1<List<? extends R>, Unit> g;

    @Override // X.C388510F5a, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        FlexListDataCenter<P, R> flexListDataCenter = this.b.LJ;
        Function1<List<? extends R>, Unit> listener = this.g;
        flexListDataCenter.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        flexListDataCenter.LIZJ.remove(listener);
    }

    public final void al1() {
        C385640ExT<P, R> value;
        C385640ExT<P, R> c385640ExT;
        DuxStatusEnum duxStatusEnum;
        C385640ExT<P, R> value2;
        C385640ExT<P, R> c385640ExT2;
        DuxStatusEnum duxStatusEnum2;
        AbstractC385490ExE<P, R> value3 = this.f.LJ.getValue();
        if (value3 instanceof C385480ExD) {
            OperationPageALogger.LIZIZ("transitionState success");
            MutableStateFlow<C385640ExT<P, R>> mutableStateFlow = this.c;
            do {
                value2 = mutableStateFlow.getValue();
                c385640ExT2 = value2;
                if (this.b.LJ.LIZJ().size() == 0) {
                    duxStatusEnum2 = DuxStatusEnum.EMPTY;
                } else {
                    duxStatusEnum2 = DuxStatusEnum.HIDE;
                }
            } while (!mutableStateFlow.compareAndSet(value2, C385640ExT.LIZ(c385640ExT2, null, duxStatusEnum2, null, null, 13)));
            return;
        }
        if (!(value3 instanceof C385470ExC)) {
            return;
        }
        OperationPageALogger.LIZ(((C385470ExC) value3).LIZIZ);
        MutableStateFlow<C385640ExT<P, R>> mutableStateFlow2 = this.c;
        do {
            value = mutableStateFlow2.getValue();
            c385640ExT = value;
            if (this.b.LJ.LIZJ().size() == 0) {
                duxStatusEnum = DuxStatusEnum.ERROR;
            } else {
                duxStatusEnum = DuxStatusEnum.HIDE;
            }
        } while (!mutableStateFlow2.compareAndSet(value, C385640ExT.LIZ(c385640ExT, null, duxStatusEnum, null, null, 13)));
    }

    public final void Zk1(boolean z) {
        C385680ExX value;
        MutableStateFlow<C385680ExX> mutableStateFlow = this.e;
        do {
            value = mutableStateFlow.getValue();
            this.e.getValue().getClass();
        } while (!mutableStateFlow.compareAndSet(value, new C385680ExX(z)));
    }

    public FlexListViewModel(C385460ExB<P, R> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.b = config;
        MutableStateFlow<C385640ExT<P, R>> MutableStateFlow = StateFlowKt.MutableStateFlow(new C385640ExT(0));
        this.c = MutableStateFlow;
        this.d = FlowKt.asStateFlow(MutableStateFlow);
        this.e = StateFlowKt.MutableStateFlow(new C385680ExX(true));
        this.f = new FlexListDataRepository<>(config, ViewModelKt.getViewModelScope(this));
        ALambdaS892S0100000_8 aLambdaS892S0100000_8 = new ALambdaS892S0100000_8((FlexListViewModel) this, 103);
        this.g = aLambdaS892S0100000_8;
        FlexListDataCenter<P, R> flexListDataCenter = config.LJ;
        flexListDataCenter.getClass();
        flexListDataCenter.LIZ = this;
        flexListDataCenter.LIZJ.add(aLambdaS892S0100000_8);
        C385650ExU<P, R> c385650ExU = config.LJFF;
        c385650ExU.getClass();
        c385650ExU.LIZ = this;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FlexListViewModel$listQuery$1(this, null), 3, null);
        OperationPageALogger.LIZIZ("listenResult called");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FlexListViewModel$listenResult$1(this, null), 3, null);
    }
}
