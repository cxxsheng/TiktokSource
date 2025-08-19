package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.performance;

import X.AbstractC20207713vM;
import X.C1B8J;
import X.C20207613vL;
import X.InterfaceC551120Lch;
import Y.AContinuationS690S0100000_46;
import Y.AObjectS181S0100000_44;
import Y.AObjectS182S0100000_46;
import Y.ASListenerS32S0100000_46;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class VideoPreloadComponent extends C1B8J {
    public boolean e;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 243));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 242));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 244));
    public final AObjectS182S0100000_46 f = new AObjectS182S0100000_46(this, 21);
    public final AObjectS182S0100000_46 g = new AObjectS182S0100000_46(this, 20);
    public final AObjectS181S0100000_44 h = new AObjectS181S0100000_44(this, 68);
    public final AObjectS182S0100000_46 i = new AObjectS182S0100000_46(this, 19);
    public final ASListenerS32S0100000_46 j = new ASListenerS32S0100000_46(this, 3);

    public final C2Feed LJJIIJZLJL() {
        return (C2Feed) this.c.getValue();
    }

    public final C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet> LJJIIZI() {
        return (C2FeedAbsFlow) this.b.getValue();
    }

    public final void LJJIJ() {
        long jLJII;
        AbstractC20207713vM abstractC20207713vMLJIIJ;
        C20207613vL c20207613vL;
        C2Feed c2FeedLJJIIJZLJL = LJJIIJZLJL();
        if (c2FeedLJJIIJZLJL != null && (abstractC20207713vMLJIIJ = c2FeedLJJIIJZLJL.LJIIJ()) != null && (c20207613vL = abstractC20207713vMLJIIJ.LIZIZ) != null) {
            jLJII = c20207613vL.LJII();
        } else {
            jLJII = 100;
        }
        Task.delay(jLJII).continueWith(new AContinuationS690S0100000_46(this, 0));
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        BaseDataFlowViewModel<T, ? extends FlowAwemeSet>.a aVar;
        MutableLiveData<Boolean> mutableLiveData;
        BaseDataFlowViewModel<T, ? extends FlowAwemeSet>.a aVar2;
        NextLiveData<Boolean> nextLiveData;
        BaseDataFlowViewModel<T, ? extends FlowAwemeSet>.a aVar3;
        NextLiveData<Boolean> nextLiveData2;
        C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet> c2FeedAbsFlowLJJIIZI = LJJIIZI();
        if (c2FeedAbsFlowLJJIIZI != null && (aVar3 = c2FeedAbsFlowLJJIIZI.f10126t) != null && (nextLiveData2 = BaseDataFlowViewModel.this.j) != null) {
            nextLiveData2.removeObserver(this.f);
        }
        C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet> c2FeedAbsFlowLJJIIZI2 = LJJIIZI();
        if (c2FeedAbsFlowLJJIIZI2 != null && (aVar2 = c2FeedAbsFlowLJJIIZI2.f10126t) != null && (nextLiveData = BaseDataFlowViewModel.this.n) != null) {
            nextLiveData.removeObserver(this.g);
        }
        LJJIIZI().H.removeObserver(this.i);
        C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet> c2FeedAbsFlowLJJIIZI3 = LJJIIZI();
        if (c2FeedAbsFlowLJJIIZI3 != null && (aVar = c2FeedAbsFlowLJJIIZI3.f10126t) != null && (mutableLiveData = BaseDataFlowViewModel.this.c) != null) {
            mutableLiveData.removeObserver(this.h);
        }
        C2Feed c2FeedLJJIIJZLJL = LJJIIJZLJL();
        if (c2FeedLJJIIJZLJL != null) {
            c2FeedLJJIIJZLJL.LJJ(this.j);
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        BaseDataFlowViewModel<T, ? extends FlowAwemeSet>.a aVar;
        MutableLiveData<Boolean> mutableLiveData;
        BaseDataFlowViewModel<T, ? extends FlowAwemeSet>.a aVar2;
        NextLiveData<Boolean> nextLiveData;
        BaseDataFlowViewModel<T, ? extends FlowAwemeSet>.a aVar3;
        NextLiveData<Boolean> nextLiveData2;
        Intrinsics.checkNotNullParameter(view, "view");
        LifecycleOwner viewLifecycleOwner = LJIILIIL().getFragment().getViewLifecycleOwner();
        C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet> c2FeedAbsFlowLJJIIZI = LJJIIZI();
        if (c2FeedAbsFlowLJJIIZI != null && (aVar3 = c2FeedAbsFlowLJJIIZI.f10126t) != null && (nextLiveData2 = BaseDataFlowViewModel.this.j) != null) {
            nextLiveData2.observe(viewLifecycleOwner, this.f);
        }
        C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet> c2FeedAbsFlowLJJIIZI2 = LJJIIZI();
        if (c2FeedAbsFlowLJJIIZI2 != null && (aVar2 = c2FeedAbsFlowLJJIIZI2.f10126t) != null && (nextLiveData = BaseDataFlowViewModel.this.n) != null) {
            nextLiveData.observe(viewLifecycleOwner, this.g);
        }
        LJJIIZI().H.observe(viewLifecycleOwner, this.i);
        C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet> c2FeedAbsFlowLJJIIZI3 = LJJIIZI();
        if (c2FeedAbsFlowLJJIIZI3 != null && (aVar = c2FeedAbsFlowLJJIIZI3.f10126t) != null && (mutableLiveData = BaseDataFlowViewModel.this.c) != null) {
            mutableLiveData.observe(viewLifecycleOwner, this.h);
        }
        C2Feed c2FeedLJJIIJZLJL = LJJIIJZLJL();
        if (c2FeedLJJIIJZLJL != null) {
            c2FeedLJJIIJZLJL.LIZIZ(this.j);
        }
    }
}
