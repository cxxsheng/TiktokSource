package com.bytedance.android.shopping.store.hybridproduct.holder.creator;

import X.C0NO6;
import X.C0NOI;
import X.C0NON;
import X.C0NOO;
import X.C0NQA;
import X.C0NQB;
import X.C0NQC;
import X.C0NQD;
import X.C0NQE;
import X.C0NQF;
import X.C0NQG;
import X.C0NQI;
import X.C0NQJ;
import X.C0NQZ;
import X.C597220NNt;
import X.C597250NNw;
import X.C597810NQa;
import X.C597820NQb;
import X.C597830NQc;
import X.C597840NQd;
import X.C605070NhW;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.hybrid.list.ECHybridListItemType;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function5;

/* loaded from: classes7.dex */
public final class ECShopHybridHolderFactory extends C0NQZ {
    public static final Map<Integer, Function5<Fragment, ViewGroup, C605070NhW, ECShopHybridProductViewModel, ECStoreViewModel, C0NOI>> LIZ;

    static {
        Integer numValueOf = Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD.getType());
        C0NO6 c0no6 = C597220NNt.v;
        Integer numValueOf2 = Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_CUR_STORE_GUESS_LIKE.getType());
        C0NOO c0noo = C0NON.s;
        Integer numValueOf3 = Integer.valueOf(ECHybridListItemType.SHOP_MEMBER_CARD.getType());
        C0NQA c0nqa = C0NQD.s;
        Integer numValueOf4 = Integer.valueOf(ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD.getType());
        C597830NQc c597830NQc = C597250NNw.s;
        Integer numValueOf5 = Integer.valueOf(ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_NEW.getType());
        C597840NQd c597840NQd = C597820NQb.v;
        LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_SORT_FILTER.getType()), new ECShopHybridHolderFactory$windowHolderCreators$1(C0NQB.f1840t)), TuplesKt.to(numValueOf, new ECShopHybridHolderFactory$windowHolderCreators$2(c0no6)), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_SINGLE.getType()), new ECShopHybridHolderFactory$windowHolderCreators$3(c0no6)), TuplesKt.to(numValueOf2, new ECShopHybridHolderFactory$windowHolderCreators$4(c0noo)), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_CUR_STORE_GUESS_LIKE_SINGLE.getType()), new ECShopHybridHolderFactory$windowHolderCreators$5(c0noo)), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_GUESS_LIKE.getType()), new ECShopHybridHolderFactory$windowHolderCreators$6(c0noo)), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_GUESS_LIKE_SINGLE.getType()), new ECShopHybridHolderFactory$windowHolderCreators$7(c0noo)), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_MALL_CARD.getType()), new ECShopHybridHolderFactory$windowHolderCreators$8(C0NQF.s)), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_RECOMMEND_FEED_DIVIDER.getType()), new ECShopHybridHolderFactory$windowHolderCreators$9(C0NQC.s)), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCTS_FOOTER.getType()), new ECShopHybridHolderFactory$windowHolderCreators$10(C0NQI.s)), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_EMPTY.getType()), new ECShopHybridHolderFactory$windowHolderCreators$11(C0NQJ.r)), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_END.getType()), new ECShopHybridHolderFactory$windowHolderCreators$12(C0NQG.r)), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_EMPTY_NEW.getType()), new ECShopHybridHolderFactory$windowHolderCreators$13(C0NQE.s)), TuplesKt.to(numValueOf3, new ECShopHybridHolderFactory$windowHolderCreators$14(c0nqa)), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_MEMBER_CARD_SINGLE.getType()), new ECShopHybridHolderFactory$windowHolderCreators$15(c0nqa)), TuplesKt.to(numValueOf4, new ECShopHybridHolderFactory$windowHolderCreators$16(c597830NQc)), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_SINGLE.getType()), new ECShopHybridHolderFactory$windowHolderCreators$17(c597830NQc)), TuplesKt.to(numValueOf5, new ECShopHybridHolderFactory$windowHolderCreators$18(c597840NQd)), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_SINGLE_NEW.getType()), new ECShopHybridHolderFactory$windowHolderCreators$19(c597840NQd)), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_SLICE_CLOTHES_PREVIEW.getType()), new ECShopHybridHolderFactory$windowHolderCreators$20(C597810NQa.x)));
    }
}
