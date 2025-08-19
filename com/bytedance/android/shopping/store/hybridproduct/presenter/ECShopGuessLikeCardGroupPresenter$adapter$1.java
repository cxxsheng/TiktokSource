package com.bytedance.android.shopping.store.hybridproduct.presenter;

import X.C1886380z4z;
import X.C596990NMw;
import X.C602430NdG;
import X.C605700NiX;
import X.C605710NiY;
import X.C612440NtP;
import X.InterfaceC605120Nhb;
import android.view.View;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS487S0200000_14;

/* loaded from: classes7.dex */
public final class ECShopGuessLikeCardGroupPresenter$adapter$1 implements InterfaceC605120Nhb {
    public final /* synthetic */ ECShopGuessLikeCardGroupPresenter LIZ;

    @Override // X.InterfaceC605120Nhb
    public final Function3<String, String, Long, Unit> LIZLLL() {
        return null;
    }

    @Override // X.InterfaceC605120Nhb
    public final String LJI() {
        return null;
    }

    @Override // X.InterfaceC605120Nhb
    public final void LJII(View view) {
    }

    @Override // X.InterfaceC605120Nhb
    public final C605710NiY<ECVideoPlayer> LJIIIIZZ() {
        return null;
    }

    @Override // X.InterfaceC605120Nhb
    public final long LJIIIZ() {
        return -1L;
    }

    @Override // X.InterfaceC605120Nhb
    public final C1886380z4z LJIIJJI(Integer num) {
        return null;
    }

    @Override // X.InterfaceC605120Nhb
    public final C602430NdG<C596990NMw> LJIIL() {
        return null;
    }

    @Override // X.InterfaceC605120Nhb
    public final boolean LJIILIIL(StoreV2ProductItemVO storeV2ProductItemVO) {
        return false;
    }

    @Override // X.InterfaceC605120Nhb
    public final boolean LJIILL(StoreV2ProductItemVO storeV2ProductItemVO) {
        return false;
    }

    @Override // X.InterfaceC605120Nhb
    public final Function1<Integer, Unit> LIZIZ() {
        return new ALambdaS487S0200000_14(this.LIZ, this, 69);
    }

    @Override // X.InterfaceC605120Nhb
    public final C605700NiX LJFF() {
        return this.LIZ.LLLFFI().x;
    }

    @Override // X.InterfaceC605120Nhb
    public final C605700NiX LJIIJ() {
        ECStoreViewModel eCStoreViewModel = this.LIZ.j;
        if (eCStoreViewModel != null) {
            return eCStoreViewModel.b1;
        }
        return null;
    }

    @Override // X.InterfaceC605120Nhb
    public final Integer LJIILLIIL() {
        return this.LIZ.LLLFFI().o;
    }

    @Override // X.InterfaceC605120Nhb
    public final boolean isClickable() {
        return !this.LIZ.LLLFFI().f.isPreview();
    }

    @Override // X.InterfaceC605120Nhb
    public final String LIZ() {
        return this.LIZ.LLLFFI().f.getStoreAccountParam().getSecUserId();
    }

    @Override // X.InterfaceC605120Nhb
    public final String LIZJ() {
        return this.LIZ.LLLFFI().f.getStoreAccountParam().getUserId();
    }

    @Override // X.InterfaceC605120Nhb
    public final LayoutTypes LJ() {
        LayoutTypes value = this.LIZ.LLLFFI().k.getValue();
        if (value == null) {
            return LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
        }
        return value;
    }

    public ECShopGuessLikeCardGroupPresenter$adapter$1(ECShopGuessLikeCardGroupPresenter eCShopGuessLikeCardGroupPresenter) {
        this.LIZ = eCShopGuessLikeCardGroupPresenter;
    }

    @Override // X.InterfaceC605120Nhb
    public final C1886380z4z LJIILJJIL(Integer num) {
        C1886380z4z.LJII.getClass();
        return C612440NtP.LIZLLL("ec_shop_home_guess_like_product_card");
    }
}
