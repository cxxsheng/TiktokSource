package com.ss.android.ugc.aweme.detail.c2recommend.guide;

import X.C554910Lio;
import X.InterfaceC1659530tB6;
import X.InterfaceC21624819dL;
import Y.AObjectS151S0100000_13;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.c2page.common.exp.C2RouterReplaceExp;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class C2InternalFlowOpt2Component extends AbsFeedComponent {
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C554910Lio f9309m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "C2InternalFlowOpt2Component";
    }

    public final C2AcViewModel LJJZ() {
        return (C2AcViewModel) this.k.getValue();
    }

    public final VerticalViewPager LJL() {
        return (VerticalViewPager) this.l.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        LJJZ().f.setValue(Boolean.FALSE);
        VerticalViewPager verticalViewPagerLJL = LJL();
        if (verticalViewPagerLJL != null) {
            verticalViewPagerLJL.LJJIJIIJIL(this.f9309m);
        }
        super.onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        if (C2RouterReplaceExp.LIZ()) {
            C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
            String eventType = this.a.getFeedParamP().getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            c2VariableStore.getClass();
            C2VariableStore.LJIJJ(null, eventType, "");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Lio] */
    public C2InternalFlowOpt2Component(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS538S0200000_13(this, feedContext, 6));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 159));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(feedContext, 151));
        this.f9309m = new InterfaceC21624819dL() { // from class: X.0Lio
            @Override // X.InterfaceC21624819dL
            public final void LIZ(Float f, Float f2, Integer num) {
                Integer numValueOf;
                if (this.LIZ.LJJLIL() == 0 && num != null) {
                    if (num.intValue() == 1 || num.intValue() == 2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("viewPager?.scrollY ");
                        VerticalViewPager verticalViewPagerLJL = this.LIZ.LJL();
                        Integer numValueOf2 = null;
                        if (verticalViewPagerLJL != null) {
                            numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(verticalViewPagerLJL));
                        } else {
                            numValueOf = null;
                        }
                        sb.append(numValueOf);
                        StringBuilderCache.release(sb);
                        VerticalViewPager verticalViewPagerLJL2 = this.LIZ.LJL();
                        if (verticalViewPagerLJL2 != null) {
                            numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(verticalViewPagerLJL2));
                        }
                        if (C0G0D.LJI(numValueOf2) > 5) {
                            this.LIZ.LJJZ().f.setValue(Boolean.FALSE);
                        }
                        VerticalViewPager verticalViewPagerLJL3 = this.LIZ.LJL();
                        if (verticalViewPagerLJL3 != null) {
                            verticalViewPagerLJL3.LJJIJIIJIL(this);
                        }
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment;
        LifecycleOwner viewLifecycleOwner;
        BaseDataFlowViewModel baseDataFlowViewModel;
        BaseDataFlowViewModel<T, K>.a aVar;
        NextLiveData<Boolean> nextLiveData;
        VerticalViewPager verticalViewPagerLJL;
        if (LJJZ().f.getValue().booleanValue() && (verticalViewPagerLJL = LJL()) != null) {
            verticalViewPagerLJL.LJIIIIZZ(this.f9309m);
        }
        if (LJJZ().f.getValue().booleanValue() && (fragment = getFragment()) != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null && (baseDataFlowViewModel = (BaseDataFlowViewModel) this.j.getValue()) != null && (aVar = baseDataFlowViewModel.f10126t) != null && (nextLiveData = BaseDataFlowViewModel.this.n) != null) {
            nextLiveData.observe(viewLifecycleOwner, new AObjectS151S0100000_13(this, 17));
        }
    }
}
