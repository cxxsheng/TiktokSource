package com.bytedance.android.window.shop.home.presenter;

import X.C612650Ntk;
import X.InterfaceC611070NrC;
import X.InterfaceC611160NrL;
import Y.AObjectS152S0100000_14;
import android.view.View;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.window.base.common.floatelement.WindowCartEntryConfig;
import com.bytedance.android.window.shop.home.ECWindowDialogFragment;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowFloatCartEntryPresenter extends AbsWindowFloatPresenter {
    public final Function0<Integer> f;
    public final Lazy g;

    @Override // com.bytedance.android.window.shop.home.presenter.AbsWindowFloatPresenter
    public final boolean T() {
        return true;
    }

    @Override // com.bytedance.android.window.shop.home.presenter.AbsWindowFloatPresenter
    public final InterfaceC611160NrL U() {
        return new InterfaceC611160NrL() { // from class: X.0Nr9
            @Override // X.InterfaceC611160NrL
            public final void onHidden() {
            }

            @Override // X.InterfaceC611160NrL
            public final void LIZ() {
                this.LIZ.a0().doEventAction("show_cart_entrance", TuplesKt.to("page_name", "store_page"), TuplesKt.to("click_area", "icon"), TuplesKt.to("author_id", this.LIZ.a0().i.getAuthorId()));
            }

            @Override // X.InterfaceC611160NrL
            public final void onClick() {
                this.LIZ.a0().doEventAction("click_cart_entrance", TuplesKt.to("page_name", "store_page"), TuplesKt.to("click_area", "icon"), TuplesKt.to("author_id", this.LIZ.a0().i.getAuthorId()));
            }
        };
    }

    @Override // com.bytedance.android.window.shop.home.presenter.AbsWindowFloatPresenter
    public final InterfaceC611070NrC V() {
        return new InterfaceC611070NrC() { // from class: X.0NrA
            @Override // X.InterfaceC611070NrC
            public final C612640Ntj LIZ() {
                return this.LIZ.a0().A;
            }

            @Override // X.InterfaceC611070NrC
            public final C612640Ntj LIZIZ() {
                return this.LIZ.a0().D;
            }

            @Override // X.InterfaceC611070NrC
            public final C612650Ntk<WindowCartEntryConfig> LIZLLL() {
                return this.LIZ.a0().o;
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

            @Override // X.InterfaceC611070NrC
            public final void LIZJ(View view) {
                this.LIZ.a0().F.setValue(new WeakReference<>(view));
            }
        };
    }

    public final ECWindowViewModel a0() {
        return (ECWindowViewModel) this.g.getValue();
    }

    public ECWindowFloatCartEntryPresenter(Function0<Integer> getViewHeight) {
        Intrinsics.checkNotNullParameter(getViewHeight, "getViewHeight");
        this.f = getViewHeight;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 666));
    }

    @Override // com.bytedance.android.window.shop.home.presenter.AbsWindowFloatPresenter
    public final void Y(int i) {
        if (i == 0) {
            W().LIZJ(getView());
        } else {
            W().LIZJ(null);
        }
    }

    @Override // com.bytedance.android.window.shop.home.presenter.AbsWindowFloatPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.a = ECQuickUtilKt.uniqueFragment(getQContext(), ECWindowDialogFragment.class);
        super.onBind(qModel);
        C612650Ntk<WindowCartEntryConfig> c612650NtkLIZLLL = W().LIZLLL();
        if (c612650NtkLIZLLL != null) {
            c612650NtkLIZLLL.LIZIZ(X(), new AObjectS152S0100000_14(this, 297), false);
        }
    }
}
