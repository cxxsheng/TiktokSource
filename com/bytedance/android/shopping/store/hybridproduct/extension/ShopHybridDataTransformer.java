package com.bytedance.android.shopping.store.hybridproduct.extension;

import X.C0NQK;
import X.C0NQL;
import X.C0NQM;
import X.C0NQU;
import X.C0NV1;
import X.C0NV4;
import X.C2347331Gno;
import X.C2347341Gnp;
import X.C596770NMa;
import X.C596800NMd;
import X.C597200NNr;
import X.C597210NNs;
import X.C597950NQo;
import X.C598000NQt;
import X.C598010NQu;
import X.C602990NeA;
import X.C604720Ngx;
import X.C604890NhE;
import X.C604900NhF;
import com.bytedance.android.ec.hybrid.list.ECHybridListItemType;
import com.bytedance.android.ec.store.repository.vo.ShopSlcProductItemV2;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.home.entity.Module;
import com.bytedance.android.shopping.store.hybridproduct.dto.ECShopEndDTO;
import com.bytedance.android.shopping.store.hybridproduct.dto.ECShopFooterDTO;
import com.bytedance.android.shopping.store.repository.dto.DividingLineDTO;
import com.bytedance.android.shopping.store.repository.dto.DymallRecommendInfoResponseDTO;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes7.dex */
public final class ShopHybridDataTransformer {
    public static final Map<Integer, C596770NMa> LIZ;

    static {
        Integer numValueOf = Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD.getType());
        C604890NhE c604890NhE = StoreV2ProductItemVO.R;
        Integer numValueOf2 = Integer.valueOf(ECHybridListItemType.SHOP_MEMBER_CARD.getType());
        C0NV1 c0nv1 = C0NV4.j;
        Integer numValueOf3 = Integer.valueOf(ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD.getType());
        C597210NNs c597210NNs = C597200NNr.W;
        Integer numValueOf4 = Integer.valueOf(ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_NEW.getType());
        C604720Ngx c604720Ngx = ShopSlcProductItemV2.v;
        LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_SORT_FILTER.getType()), C596800NMd.LIZ(C598010NQu.class, new ShopHybridDataTransformer$customSingleTransformers$1(C598000NQt.e))), TuplesKt.to(numValueOf, C596800NMd.LIZ(C604900NhF.class, new ShopHybridDataTransformer$customSingleTransformers$2(c604890NhE))), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_SINGLE.getType()), C596800NMd.LIZ(C604900NhF.class, new ShopHybridDataTransformer$customSingleTransformers$3(c604890NhE))), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_CUR_STORE_GUESS_LIKE.getType()), C596800NMd.LIZ(C604900NhF.class, new ShopHybridDataTransformer$customSingleTransformers$4(c604890NhE))), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_CUR_STORE_GUESS_LIKE_SINGLE.getType()), C596800NMd.LIZ(C604900NhF.class, new ShopHybridDataTransformer$customSingleTransformers$5(c604890NhE))), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_GUESS_LIKE.getType()), C596800NMd.LIZ(C604900NhF.class, new ShopHybridDataTransformer$customSingleTransformers$6(c604890NhE))), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_GUESS_LIKE_SINGLE.getType()), C596800NMd.LIZ(C604900NhF.class, new ShopHybridDataTransformer$customSingleTransformers$7(c604890NhE))), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_MALL_CARD.getType()), C596800NMd.LIZ(DymallRecommendInfoResponseDTO.class, new ShopHybridDataTransformer$customSingleTransformers$8(C602990NeA.h))), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_RECOMMEND_FEED_DIVIDER.getType()), C596800NMd.LIZ(DividingLineDTO.class, new ShopHybridDataTransformer$customSingleTransformers$9(C597950NQo.c))), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCTS_FOOTER.getType()), C596800NMd.LIZ(ECShopFooterDTO.class, new ShopHybridDataTransformer$customSingleTransformers$10(C0NQK.b))), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_EMPTY.getType()), C596800NMd.LIZ(C0NQU.class, new ShopHybridDataTransformer$customSingleTransformers$11(C0NQL.b))), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_END.getType()), C596800NMd.LIZ(ECShopEndDTO.class, new ShopHybridDataTransformer$customSingleTransformers$12(C0NQM.a))), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_PRODUCT_LIST_EMPTY_NEW.getType()), C596800NMd.LIZ(C2347331Gno.class, new ShopHybridDataTransformer$customSingleTransformers$13(C2347341Gnp.l))), TuplesKt.to(numValueOf2, C596800NMd.LIZ(Module.class, new ShopHybridDataTransformer$customSingleTransformers$14(c0nv1))), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_MEMBER_CARD_SINGLE.getType()), C596800NMd.LIZ(Module.class, new ShopHybridDataTransformer$customSingleTransformers$15(c0nv1))), TuplesKt.to(numValueOf3, C596800NMd.LIZ(C604900NhF.class, new ShopHybridDataTransformer$customSingleTransformers$16(c597210NNs))), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_SINGLE.getType()), C596800NMd.LIZ(C604900NhF.class, new ShopHybridDataTransformer$customSingleTransformers$17(c597210NNs))), TuplesKt.to(numValueOf4, C596800NMd.LIZ(String.class, new ShopHybridDataTransformer$customSingleTransformers$18(c604720Ngx))), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_SLICE_PRODUCT_CARD_SINGLE_NEW.getType()), C596800NMd.LIZ(String.class, new ShopHybridDataTransformer$customSingleTransformers$19(c604720Ngx))), TuplesKt.to(Integer.valueOf(ECHybridListItemType.SHOP_SLICE_CLOTHES_PREVIEW.getType()), C596800NMd.LIZ(String.class, new ShopHybridDataTransformer$customSingleTransformers$20(c604720Ngx))));
    }
}
