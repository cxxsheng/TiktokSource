package com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter;

import X.C02TX;
import X.C0ME3;
import X.C1165404aP;
import X.C1AFW;
import X.C1B4T;
import X.C20292414Ln;
import X.C20295314Mq;
import com.bytedance.ies.ugc.aweme.hangout.feed.context.PageContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import java.util.List;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedPreloadPresenter extends C20295314Mq {
    public final C20292414Ln k;

    @Override // X.C20295314Mq, X.AbstractC20295414Mr
    public final void LLJZ(C1AFW<Aweme, ?, ?> fluentManager) {
        Intrinsics.checkNotNullParameter(fluentManager, "fluentManager");
    }

    @Override // X.C20295314Mq
    public final List<Aweme> LLL() {
        return this.k.nl1();
    }

    @Override // X.AbstractC20295414Mr, com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter
    public final void LLJJL() {
        super.LLJJL();
        BaseDataFlowViewModel<T, K>.a aVar = this.k.f10126t;
        BaseDataFlowViewModel.this.h.observe(getFragment(), new C1165404aP(new ALambdaS513S0200000_40((BaseDataFlowViewModel.a) aVar, (BaseDataFlowViewModel<Aweme, C02TX>.a) this, (FeedPreloadPresenter) 4)));
        BaseDataFlowViewModel.this.c.observe(getFragment(), new C1165404aP(new ALambdaS924S0100000_40(this, 14)));
        BaseDataFlowViewModel.this.j.observe(getFragment(), new C1165404aP(new ALambdaS924S0100000_40(this, 15)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedPreloadPresenter(PageContext pageContext, C0ME3 c2Context) {
        super(pageContext, R.id.cyz);
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        C1B4T c1b4tVl0 = c2Context.vl0();
        Intrinsics.checkNotNull(c1b4tVl0, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.hangout.feed.c2.flow.HangoutC2Flow");
        this.k = (C20292414Ln) c1b4tVl0;
    }
}
