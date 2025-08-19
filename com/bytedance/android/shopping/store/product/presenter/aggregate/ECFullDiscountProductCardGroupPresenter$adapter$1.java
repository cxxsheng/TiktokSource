package com.bytedance.android.shopping.store.product.presenter.aggregate;

import X.C1886380z4z;
import X.C596990NMw;
import X.C602430NdG;
import X.C605700NiX;
import X.C605710NiY;
import X.C612440NtP;
import X.InterfaceC605120Nhb;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1001S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECFullDiscountProductCardGroupPresenter$adapter$1 implements InterfaceC605120Nhb {
    public final /* synthetic */ ECFullDiscountProductCardGroupPresenter LIZ;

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
    public final C605700NiX LJIIJ() {
        return null;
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
    public final LayoutTypes LJ() {
        return LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
    }

    @Override // X.InterfaceC605120Nhb
    public final Integer LJIILLIIL() {
        return 1;
    }

    @Override // X.InterfaceC605120Nhb
    public final Function1<Integer, Unit> LIZIZ() {
        return new ALambdaS898S0100000_14(this.LIZ, 339);
    }

    @Override // X.InterfaceC605120Nhb
    public final Function3<String, String, Long, Unit> LIZLLL() {
        return new ALambdaS1001S0100000_14(this.LIZ, 15);
    }

    @Override // X.InterfaceC605120Nhb
    public final C605700NiX LJFF() {
        return this.LIZ.LLJZ().q;
    }

    @Override // X.InterfaceC605120Nhb
    public final String LIZ() {
        return this.LIZ.LLJZ().Zk1().getStoreAccountParam().getSecUserId();
    }

    @Override // X.InterfaceC605120Nhb
    public final String LIZJ() {
        return this.LIZ.LLJZ().Zk1().getStoreAccountParam().getUserId();
    }

    @Override // X.InterfaceC605120Nhb
    public final boolean isClickable() {
        return !this.LIZ.LLJZ().Zk1().isPreview();
    }

    @Override // X.InterfaceC605120Nhb
    public final String LJI() {
        JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[6];
        String storeSourcePage = this.LIZ.LLJZ().Zk1().getStoreSourcePage();
        String str = "";
        if (storeSourcePage == null) {
            storeSourcePage = "";
        }
        jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("store_source_page", storeSourcePage);
        String storeSourceMethod = this.LIZ.LLJZ().Zk1().getStoreSourceMethod();
        if (storeSourceMethod == null) {
            storeSourceMethod = "";
        }
        jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("store_source_method", storeSourceMethod);
        String storeGroupType = this.LIZ.LLJZ().Zk1().getStoreGroupType();
        if (storeGroupType == null) {
            storeGroupType = "";
        }
        jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("store_group_type", storeGroupType);
        jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("enter_from", this.LIZ.LLJZ().Zk1().getEnterFrom());
        String tempId = this.LIZ.LLJZ().Zk1().getTempId();
        if (tempId == null) {
            tempId = "";
        }
        jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("temp_id", tempId);
        String materialId = this.LIZ.LLJZ().Zk1().getProductBasicRequestParam().getMaterialId();
        if (materialId != null) {
            str = materialId;
        }
        jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("customer_id", str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public ECFullDiscountProductCardGroupPresenter$adapter$1(ECFullDiscountProductCardGroupPresenter eCFullDiscountProductCardGroupPresenter) {
        this.LIZ = eCFullDiscountProductCardGroupPresenter;
    }

    @Override // X.InterfaceC605120Nhb
    public final C1886380z4z LJIILJJIL(Integer num) {
        C1886380z4z.LJII.getClass();
        return C612440NtP.LIZLLL("ec_shop_aggregate_product_card");
    }
}
