package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component;

import X.C03GA;
import X.C1B8J;
import X.C551960Le3;
import X.InterfaceC551120Lch;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS65S0201000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes6.dex */
public final class C2EnterLoadMoreComponent extends C1B8J {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 80));

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        int i = LJIILIIL().getArguments().LIZ.LIZIZ.LIZJ.LJFF;
        C2FeedAbsFlow c2FeedAbsFlow = (C2FeedAbsFlow) this.b.getValue();
        Fragment fragment = LJIILIIL().getFragment();
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (c2FeedAbsFlow != null && i > 0) {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            BaseDataFlowViewModel.this.n.observe(fragment, new C03GA(new ALambdaS897S0100000_13(booleanRef, 82)));
            BaseDataFlowViewModel.this.j.observe(fragment, new C03GA(new ALambdaS897S0100000_13(booleanRef, 83)));
            c2FeedAbsFlow.Il1(new C551960Le3(new ALambdaS65S0201000_13(booleanRef, (Ref.BooleanRef) c2FeedAbsFlow, (C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet>) i, 2)));
        }
    }
}
