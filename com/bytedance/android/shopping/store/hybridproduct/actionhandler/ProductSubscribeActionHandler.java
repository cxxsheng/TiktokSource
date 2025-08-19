package com.bytedance.android.shopping.store.hybridproduct.actionhandler;

import X.C0AQC;
import X.C2002907mC;
import X.C597200NNr;
import X.C598430NSk;
import X.C605280Nhr;
import X.C605430Ni6;
import X.C616110NzK;
import X.InterfaceC604800Nh5;
import X.InterfaceC605340Nhx;
import Y.AConsumerS101S0100000_14;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.store.repository.vo.ShopSlcProductItemV2;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.home.api.ECStoreApi;
import com.bytedance.android.shopping.store.hybridproduct.dto.SubscribeProductRes;
import com.bytedance.android.shopping.store.slicecard.SliceActionType;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ProductSubscribeActionHandler implements InterfaceC604800Nh5 {
    public final InterfaceC605340Nhx LIZ;
    public C597200NNr LIZIZ;
    public ShopSlcProductItemV2 LIZJ;
    public C605280Nhr LIZLLL;

    public final void LJ(View view) {
        String str;
        String str2;
        Observable observableIo2main;
        ECStoreApi.LIZ.getClass();
        ECStoreApi eCStoreApi = C598430NSk.LIZIZ;
        if (eCStoreApi != null) {
            String shopId = this.LIZ.getShopId();
            C605280Nhr c605280Nhr = this.LIZLLL;
            Long lValueOf = null;
            if (c605280Nhr != null) {
                str = c605280Nhr.LIZ;
                str2 = c605280Nhr.LIZIZ;
                lValueOf = Long.valueOf(c605280Nhr.LIZJ);
            } else {
                str = null;
                str2 = null;
            }
            Observable<SubscribeProductRes> observableSubscribeProduct = eCStoreApi.subscribeProduct(shopId, new C2002907mC(CollectionsKt__CollectionsJVMKt.listOf(new C0AQC(str, str2, lValueOf))), "product_tab_timing_sale_product", "0", this.LIZ.getPassThroughApi());
            if (observableSubscribeProduct != null && (observableIo2main = SchedulerUtilKt.io2main(observableSubscribeProduct)) != null) {
                observableIo2main.subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14(this, view, 68), 62), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(165), 62));
            }
        }
    }

    public ProductSubscribeActionHandler(InterfaceC605340Nhx behavior, Fragment fragment) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = behavior;
    }

    @Override // X.InterfaceC604800Nh5
    public final void LIZJ(StoreV2ProductItemVO item, View target, Map<String, ? extends Object> map) {
        long jLIZ;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(target, "target");
        if (!this.LIZ.isClickable()) {
            return;
        }
        C597200NNr c597200NNr = (C597200NNr) item;
        this.LIZIZ = c597200NNr;
        Intrinsics.checkNotNullParameter(c597200NNr, "<this>");
        String str = c597200NNr.a;
        String str2 = c597200NNr.d;
        C616110NzK c616110NzK = c597200NNr.u;
        if (c616110NzK != null) {
            jLIZ = c616110NzK.LIZ();
        } else {
            jLIZ = 0;
        }
        C605280Nhr c605280Nhr = new C605280Nhr(str, str2, jLIZ, Intrinsics.areEqual(c597200NNr.V.get("product_is_appointed"), Boolean.TRUE));
        this.LIZLLL = c605280Nhr;
        if (c605280Nhr.LIZLLL) {
            return;
        }
        LJ(target);
    }

    @Override // X.InterfaceC604800Nh5
    public final void LIZIZ(SliceActionType sliceActionType, StoreV2ProductItemVO storeV2ProductItemVO, View view, Map<String, ? extends Object> map) {
        C605430Ni6.LIZ(sliceActionType, storeV2ProductItemVO, view);
    }

    @Override // X.InterfaceC604800Nh5
    public final void LIZLLL(SliceActionType sliceActionType, ShopSlcProductItemV2 shopSlcProductItemV2, View view, Map<String, ? extends Object> map) {
        C605430Ni6.LIZIZ(sliceActionType, shopSlcProductItemV2, view);
    }

    @Override // X.InterfaceC604800Nh5
    public final void LIZ(ShopSlcProductItemV2 item, View target, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(target, "target");
        if (!this.LIZ.isClickable()) {
            return;
        }
        this.LIZJ = item;
        C605280Nhr c605280Nhr = new C605280Nhr(item.i, item.q, item.r, Intrinsics.areEqual(item.d.get("product_is_appointed"), Boolean.TRUE));
        this.LIZLLL = c605280Nhr;
        if (c605280Nhr.LIZLLL) {
            return;
        }
        LJ(target);
    }
}
