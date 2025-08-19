package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component;

import X.C0ME3;
import X.C1301560jrj;
import X.C1B8J;
import X.C1B9R;
import Y.AObjectS182S0100000_46;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2FirstFrameSupportExp;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class RecFirstFrameCallbackComponent extends C1B8J {
    public boolean d;
    public int e;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 275));
    public final int c = ((Number) C2FirstFrameSupportExp.LIZ.getValue()).intValue();
    public final AObjectS182S0100000_46 f = new AObjectS182S0100000_46(this, 30);
    public final AObjectS182S0100000_46 g = new AObjectS182S0100000_46(this, 29);

    public final C1301560jrj LJJIIJZLJL() {
        return (C1301560jrj) this.b.getValue();
    }

    @Override // X.C1B8J
    public final void LJIL() {
        C1301560jrj c1301560jrjLJJIIJZLJL;
        NextLiveData<Boolean> nextLiveData;
        BaseDataFlowViewModel<T, ?>.a aVar;
        NextLiveData<Boolean> nextLiveData2;
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = LJIILIIL().getArguments().LJFF;
        if (c2FeedAbsFlow != null && (aVar = c2FeedAbsFlow.f10126t) != null && (nextLiveData2 = BaseDataFlowViewModel.this.j) != null) {
            nextLiveData2.removeObserver(this.f);
        }
        if (this.c > 0 && (c1301560jrjLJJIIJZLJL = LJJIIJZLJL()) != null && (nextLiveData = c1301560jrjLJJIIJZLJL.a) != null) {
            nextLiveData.removeObserver(this.g);
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        C1301560jrj c1301560jrjLJJIIJZLJL;
        NextLiveData<Boolean> nextLiveData;
        BaseDataFlowViewModel<T, ?>.a aVar;
        NextLiveData<Boolean> nextLiveData2;
        Intrinsics.checkNotNullParameter(view, "view");
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1B9R.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 143));
        C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow = LJIILIIL().getArguments().LJFF;
        if (c2FeedAbsFlow != null && (aVar = c2FeedAbsFlow.f10126t) != null && (nextLiveData2 = BaseDataFlowViewModel.this.j) != null) {
            nextLiveData2.observe(LJIILIIL().getFragment(), this.f);
        }
        if (this.c > 0 && (c1301560jrjLJJIIJZLJL = LJJIIJZLJL()) != null && (nextLiveData = c1301560jrjLJJIIJZLJL.a) != null) {
            nextLiveData.observe(LJIILIIL().getFragment(), this.g);
        }
    }
}
