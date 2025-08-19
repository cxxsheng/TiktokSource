package com.bytedance.android.window.shop.home.presenter;

import X.InterfaceC611070NrC;
import X.InterfaceC611160NrL;
import Y.AObjectS152S0100000_14;
import android.view.View;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.window.base.common.floatelement.WindowCartEntryConfig;
import com.bytedance.android.window.shop.home.ECWindowDialogFragment;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.home.tab.WindowTabEventReporter;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowFloatGoTopPresenter extends AbsWindowFloatPresenter {
    public final Function0<Integer> f;
    public final Lazy g;

    @Override // com.bytedance.android.window.shop.home.presenter.AbsWindowFloatPresenter
    public final InterfaceC611160NrL U() {
        return new InterfaceC611160NrL() { // from class: X.0Nqp
            @Override // X.InterfaceC611160NrL
            public final void onHidden() {
            }

            @Override // X.InterfaceC611160NrL
            public final void LIZ() {
                this.LIZ.a0().doEventAction("store_show_totop", TuplesKt.to("page_name", "store_page"), TuplesKt.to("click_area", "icon"), TuplesKt.to("author_id", this.LIZ.a0().i.getAuthorId()));
            }

            @Override // X.InterfaceC611160NrL
            public final void onClick() {
                ECWindowViewModel reporter = this.LIZ.a0();
                ECWindowParam shopParam = this.LIZ.a0().i;
                Intrinsics.checkNotNullParameter(reporter, "reporter");
                Intrinsics.checkNotNullParameter(shopParam, "shopParam");
                reporter.doEventAction("store_click_totop", WindowTabEventReporter.LIZIZ(shopParam), new Pair[0]);
                this.LIZ.a0().G.setValue(new Object());
                this.LIZ.a0().H.setValue(Boolean.FALSE);
            }
        };
    }

    @Override // com.bytedance.android.window.shop.home.presenter.AbsWindowFloatPresenter
    public final InterfaceC611070NrC V() {
        return new InterfaceC611070NrC() { // from class: X.0NrB
            @Override // X.InterfaceC611070NrC
            public final void LIZJ(View view) {
            }

            @Override // X.InterfaceC611070NrC
            public final C612650Ntk<WindowCartEntryConfig> LIZLLL() {
                return null;
            }

            @Override // X.InterfaceC611070NrC
            public final C612640Ntj LIZ() {
                return this.LIZ.a0().A;
            }

            @Override // X.InterfaceC611070NrC
            public final C612640Ntj LIZIZ() {
                return this.LIZ.a0().D;
            }

            @Override // X.InterfaceC611070NrC
            public final int LJ() {
                return this.LIZ.f.invoke().intValue();
            }

            @Override // X.InterfaceC611070NrC
            public final C612640Ntj LJFF() {
                C612640Ntj<Pair<Integer, Integer>> c612640Ntj = this.LIZ.a0().w;
                Intrinsics.checkNotNull(c612640Ntj, "null cannot be cast to non-null type com.bytedance.android.ec.window.base.common.livedata.ECWindowLiveData<kotlin.Any>");
                return c612640Ntj;
            }
        };
    }

    public final ECWindowViewModel a0() {
        return (ECWindowViewModel) this.g.getValue();
    }

    @Override // com.bytedance.android.window.shop.home.presenter.AbsWindowFloatPresenter
    public final boolean T() {
        Boolean value = a0().H.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    public ECWindowFloatGoTopPresenter(Function0<Integer> getViewHeight) {
        Intrinsics.checkNotNullParameter(getViewHeight, "getViewHeight");
        this.f = getViewHeight;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 667));
    }

    @Override // com.bytedance.android.window.shop.home.presenter.AbsWindowFloatPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.a = ECQuickUtilKt.uniqueFragment(getQContext(), ECWindowDialogFragment.class);
        super.onBind(qModel);
        a0().H.LIZIZ(X(), new AObjectS152S0100000_14(this, 298), false);
    }
}
