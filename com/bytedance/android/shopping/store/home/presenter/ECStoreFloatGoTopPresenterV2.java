package com.bytedance.android.shopping.store.home.presenter;

import X.C598120NRf;
import X.InterfaceC602060Ncf;
import X.InterfaceC602070Ncg;
import Y.AObjectS152S0100000_14;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.store.common.floatelement.StoreCartEntryConfig;
import com.bytedance.android.shopping.store.home.view.LottieAnimationViewWithPlayCount;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS539S0200000_14;

/* loaded from: classes7.dex */
public final class ECStoreFloatGoTopPresenterV2 extends ECShopAbsFloatPresenter {
    public final Lazy g;

    @Override // com.bytedance.android.shopping.store.home.presenter.ECShopAbsFloatPresenter
    public final InterfaceC602060Ncf U() {
        return new InterfaceC602060Ncf() { // from class: X.0Nca
            @Override // X.InterfaceC602060Ncf
            public final void LIZ() {
                this.LIZ.b0().C3.setValue(1);
            }

            @Override // X.InterfaceC602060Ncf
            public final void onHidden() {
                this.LIZ.b0().C3.setValue(0);
            }

            @Override // X.InterfaceC602060Ncf
            public final void onClick() {
                this.LIZ.b0().r4.LIZ(Boolean.FALSE);
                this.LIZ.b0().q4.LIZ(new Object());
                C2330211G3c.LIZLLL(this.LIZ.b0(), new C090S() { // from class: X.0Ncb
                });
                C2330211G3c.LIZLLL(this.LIZ.b0(), new C090S() { // from class: X.0Ncc
                });
            }
        };
    }

    @Override // com.bytedance.android.shopping.store.home.presenter.ECShopAbsFloatPresenter
    public final InterfaceC602070Ncg V() {
        return new InterfaceC602070Ncg() { // from class: X.0NcZ
            @Override // X.InterfaceC602070Ncg
            public final void LIZJ(LottieAnimationViewWithPlayCount lottieAnimationViewWithPlayCount) {
            }

            @Override // X.InterfaceC602070Ncg
            public final C602430NdG<StoreCartEntryConfig> LJ() {
                return null;
            }

            @Override // X.InterfaceC602070Ncg
            public final void LJFF(View view) {
            }

            @Override // X.InterfaceC602070Ncg
            public final C602430NdG<Pair<Integer, Integer>> LIZ() {
                return this.LIZ.b0().n4;
            }

            @Override // X.InterfaceC602070Ncg
            public final C602430NdG<Integer> LIZIZ() {
                return this.LIZ.b0().p4;
            }

            @Override // X.InterfaceC602070Ncg
            public final C602430NdG<Float> LIZLLL() {
                return this.LIZ.b0().C1;
            }
        };
    }

    public final ECStoreViewModel b0() {
        return (ECStoreViewModel) this.g.getValue();
    }

    @Override // com.bytedance.android.shopping.store.home.presenter.ECShopAbsFloatPresenter
    public final boolean T() {
        Boolean value;
        C598120NRf c598120NRf = b0().W;
        if (c598120NRf == null) {
            return false;
        }
        if ((!c598120NRf.LJIIIIZZ() && !c598120NRf.LJI()) || (value = b0().r4.getValue()) == null || !value.booleanValue()) {
            return false;
        }
        return true;
    }

    public ECStoreFloatGoTopPresenterV2(Fragment fragment) {
        super(fragment);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(fragment, this, 94));
    }

    @Override // com.bytedance.android.shopping.store.home.presenter.ECShopAbsFloatPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        b0().r4.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 70), false);
    }
}
