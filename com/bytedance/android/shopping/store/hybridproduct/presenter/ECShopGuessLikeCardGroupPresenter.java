package com.bytedance.android.shopping.store.hybridproduct.presenter;

import X.AbstractC605080NhX;
import X.C01IS;
import X.C2062907vs;
import X.C337620D5h;
import X.C604850NhA;
import X.C604860NhB;
import X.C604990NhO;
import X.C605560NiJ;
import X.InterfaceC605120Nhb;
import X.InterfaceC605310Nhu;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.repository.dto.MarketingDataDTO;
import com.bytedance.android.ec.store.repository.vo.ProductCardType;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopGuessLikeCardGroupPresenter;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class ECShopGuessLikeCardGroupPresenter extends AbstractC605080NhX {
    public final ECStoreViewModel j;
    public final boolean k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final ECShopGuessLikeCardGroupPresenter$adapter$1 f7261m;
    public final C604850NhA n;

    @Override // X.AbstractC605080NhX
    public final InterfaceC605310Nhu LLJLIL() {
        return this.n;
    }

    @Override // X.AbstractC605080NhX
    public final InterfaceC605120Nhb LLJLILLLLZIIL() {
        return this.f7261m;
    }

    public final ECShopHybridProductViewModel LLLFFI() {
        return (ECShopHybridProductViewModel) this.l.getValue();
    }

    public final String LLJZ(StoreV2ProductItemVO storeV2ProductItemVO) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("a1.b6269.c2429.d54148_i");
        sb.append(storeV2ProductItemVO.x + 1);
        return StringBuilderCache.release(sb);
    }

    public final String LLL(StoreV2ProductItemVO storeV2ProductItemVO) {
        List<C605560NiJ> listLIZIZ;
        String strJoinToString$default;
        C2062907vs c2062907vs = storeV2ProductItemVO.K;
        if (c2062907vs == null || (listLIZIZ = c2062907vs.LIZIZ()) == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLIZIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS368S0000000_14.get$arr$(166), 30, null)) == null) {
            return "";
        }
        return strJoinToString$default;
    }

    public final String LLLFF(StoreV2ProductItemVO storeV2ProductItemVO) {
        String transMeta;
        MarketingDataDTO marketingDataDTO = storeV2ProductItemVO.E;
        if (marketingDataDTO != null) {
            transMeta = marketingDataDTO.getTransMeta();
        } else {
            transMeta = null;
        }
        if (C337620D5h.LIZJ(transMeta)) {
            return "return_coin";
        }
        LLLFFI().getClass();
        LLLFFI().getClass();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual((Object) null, bool)) {
            return "live_product";
        }
        if (Intrinsics.areEqual((Object) null, bool)) {
            return "living_product";
        }
        return "101";
    }

    public final Map<String, String> LLJZIJLIL(String str, StoreV2ProductItemVO storeV2ProductItemVO) {
        String strRelease;
        String str2;
        Pair pair;
        Pair pair2;
        String strRelease2;
        String str3;
        Pair pair3;
        Pair pair4;
        String str4 = LLLFFI().f7258t;
        String str5 = "double_product";
        String str6 = "0";
        if (Intrinsics.areEqual(str, "click_product")) {
            Map<String, String> mapLIZLLL = C604860NhB.LIZLLL(storeV2ProductItemVO);
            ECStoreParam eCStoreParam = ((ECShopHybridProductViewModel) getQContext().vmOfFragment(ECShopHybridProductViewModel.class)).f;
            Pair[] pairArr = new Pair[26];
            if (!Intrinsics.areEqual(LLLFFI().f.getPageName(), "classification_secondary_page")) {
                strRelease2 = "";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('_');
                sb.append(storeV2ProductItemVO.w);
                strRelease2 = StringBuilderCache.release(sb);
            }
            pairArr[0] = TuplesKt.to("tab_label", strRelease2);
            pairArr[1] = TuplesKt.to("category_id", null);
            pairArr[2] = TuplesKt.to("tab_type", null);
            pairArr[3] = TuplesKt.to("page_version", null);
            pairArr[4] = TuplesKt.to("ecom_entrance_form", str4);
            pairArr[5] = TuplesKt.to("brand_verified", "0");
            pairArr[6] = TuplesKt.to("search_params", LLLFFI().f.getSearchParams());
            pairArr[7] = TuplesKt.to("pre_product_id", eCStoreParam.getPreProductId());
            pairArr[8] = TuplesKt.to("pre_room_id", eCStoreParam.getPreRoomId());
            pairArr[9] = TuplesKt.to("pre_group_id", eCStoreParam.getPreGroupId());
            pairArr[10] = TuplesKt.to("content_source", "shop");
            LayoutTypes value = LLLFFI().k.getValue();
            if (value != null && C604990NhO.LIZ[value.ordinal()] == 1) {
                str5 = "single_product";
            }
            pairArr[11] = TuplesKt.to("product_form", str5);
            pairArr[12] = TuplesKt.to("sku_ids", LLL(storeV2ProductItemVO));
            if (C337620D5h.LIZJ(storeV2ProductItemVO.e)) {
                str3 = "102";
            } else {
                str3 = "101";
            }
            pairArr[13] = TuplesKt.to("title_type", str3);
            pairArr[14] = TuplesKt.to("pay_price", String.valueOf(storeV2ProductItemVO.j));
            pairArr[15] = TuplesKt.to("tab_name", str4);
            pairArr[16] = TuplesKt.to("tab_name_second", LLLFF(storeV2ProductItemVO));
            if (LLLFFI().bl1()) {
                str6 = ProfileManager.VERSION;
            }
            pairArr[17] = TuplesKt.to("is_discount_selected", str6);
            if (LLLFFI().f.isEcShare()) {
                pair3 = TuplesKt.to("share_content", LLLFFI().f.getShareContent());
            } else {
                pair3 = TuplesKt.to("", "");
            }
            pairArr[18] = pair3;
            if (LLLFFI().f.isEcShare()) {
                pair4 = TuplesKt.to("share_object", LLLFFI().f.getShareObject());
            } else {
                pair4 = TuplesKt.to("", "");
            }
            pairArr[19] = pair4;
            pairArr[20] = TuplesKt.to("btm_index", String.valueOf(storeV2ProductItemVO.w + 1));
            pairArr[21] = TuplesKt.to("bst_group_type", "product");
            pairArr[22] = TuplesKt.to("product_view_num", String.valueOf(LLLFFI().E.getValue()));
            pairArr[23] = TuplesKt.to("product_total_num", String.valueOf(LLLFFI().F.getValue()));
            pairArr[24] = TuplesKt.to("product_click_index", String.valueOf(storeV2ProductItemVO.x));
            pairArr[25] = TuplesKt.to("bst_tag", "bst_tag");
            mapLIZLLL.putAll(MapsKt__MapsKt.mapOf(pairArr));
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            String strLLJZ = LLJZ(storeV2ProductItemVO);
            PageFinder pageFinderVia = PageFinder.via(getFragment());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            mapLIZLLL.putAll(C01IS.LIZIZ(btmSDK.createReportParams(strLLJZ, pageFinderVia)));
            return mapLIZLLL;
        }
        if (Intrinsics.areEqual(str, "show_product")) {
            Map<String, String> mapLIZLLL2 = C604860NhB.LIZLLL(storeV2ProductItemVO);
            Pair[] pairArr2 = new Pair[23];
            if (!Intrinsics.areEqual(LLLFFI().f.getPageName(), "classification_secondary_page")) {
                strRelease = "";
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('_');
                sb2.append(storeV2ProductItemVO.w);
                strRelease = StringBuilderCache.release(sb2);
            }
            pairArr2[0] = TuplesKt.to("tab_label", strRelease);
            pairArr2[1] = TuplesKt.to("category_id", null);
            pairArr2[2] = TuplesKt.to("tab_type", null);
            pairArr2[3] = TuplesKt.to("page_version", null);
            pairArr2[4] = TuplesKt.to("ecom_entrance_form", str4);
            pairArr2[5] = TuplesKt.to("pre_product_id", LLLFFI().f.getPreProductId());
            pairArr2[6] = TuplesKt.to("pre_room_id", LLLFFI().f.getPreRoomId());
            pairArr2[7] = TuplesKt.to("pre_group_id", LLLFFI().f.getPreGroupId());
            pairArr2[8] = TuplesKt.to("brand_verified", "0");
            pairArr2[9] = TuplesKt.to("search_params", LLLFFI().f.getSearchParams());
            pairArr2[10] = TuplesKt.to("content_source", "shop");
            LayoutTypes value2 = LLLFFI().k.getValue();
            if (value2 != null && C604990NhO.LIZ[value2.ordinal()] == 1) {
                str5 = "single_product";
            }
            pairArr2[11] = TuplesKt.to("product_form", str5);
            pairArr2[12] = TuplesKt.to("sku_ids", LLL(storeV2ProductItemVO));
            pairArr2[13] = TuplesKt.to("btm_index", String.valueOf(storeV2ProductItemVO.w + 1));
            if (C337620D5h.LIZJ(storeV2ProductItemVO.e)) {
                str2 = "102";
            } else {
                str2 = "101";
            }
            pairArr2[14] = TuplesKt.to("title_type", str2);
            pairArr2[15] = TuplesKt.to("pay_price", String.valueOf(storeV2ProductItemVO.j));
            pairArr2[16] = TuplesKt.to("tab_name", str4);
            pairArr2[17] = TuplesKt.to("tab_name_second", LLLFF(storeV2ProductItemVO));
            if (LLLFFI().bl1()) {
                str6 = ProfileManager.VERSION;
            }
            pairArr2[18] = TuplesKt.to("is_discount_selected", str6);
            if (LLLFFI().f.isEcShare()) {
                pair = TuplesKt.to("share_content", LLLFFI().f.getShareContent());
            } else {
                pair = TuplesKt.to("", "");
            }
            pairArr2[19] = pair;
            if (LLLFFI().f.isEcShare()) {
                pair2 = TuplesKt.to("share_object", LLLFFI().f.getShareObject());
            } else {
                pair2 = TuplesKt.to("", "");
            }
            pairArr2[20] = pair2;
            pairArr2[21] = TuplesKt.to("bst_group_type", "product");
            pairArr2[22] = TuplesKt.to("bst_tag", "bst_tag");
            mapLIZLLL2.putAll(MapsKt__MapsKt.mapOf(pairArr2));
            BtmSDK btmSDK2 = BtmSDK.INSTANCE;
            String strLLJZ2 = LLJZ(storeV2ProductItemVO);
            PageFinder pageFinderVia2 = PageFinder.via(getFragment());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            mapLIZLLL2.putAll(C01IS.LIZIZ(btmSDK2.createReportParams(strLLJZ2, pageFinderVia2)));
            return mapLIZLLL2;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0NhA] */
    public ECShopGuessLikeCardGroupPresenter(final Fragment fragment, ECStoreViewModel eCStoreViewModel, boolean z) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.j = eCStoreViewModel;
        this.k = z;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 451));
        this.f7261m = new ECShopGuessLikeCardGroupPresenter$adapter$1(this);
        this.n = new InterfaceC605310Nhu() { // from class: X.0NhA
            @Override // X.InterfaceC605310Nhu
            public final void LIZ(View tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LIZIZ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJIIIZ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LIZJ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
                this.LIZ.LLLFFI().doEventAction("add_to_cart_show", this.LIZ.LLJZIJLIL("show_product", item), new Pair[0]);
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJFF(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
                this.LIZ.LLLFFI().doEventAction("add_cart_toast_show", C604860NhB.LIZLLL(item), TuplesKt.to("page_name", "store_page"), TuplesKt.to("ecom_group_type", "product_card"), TuplesKt.to("bst_group_type", "product"));
            }

            @Override // X.InterfaceC605310Nhu
            public final void LIZLLL(StoreV2ProductItemVO item) {
                String str;
                String str2;
                String entranceLocation;
                Intrinsics.checkNotNullParameter(item, "item");
                String str3 = this.LIZ.LLLFFI().f7258t;
                if (!(!StringsKt__StringsKt.isBlank(str3)) || str3 == null) {
                    if (Intrinsics.areEqual(this.LIZ.LLLFFI().f.getPageName(), "classification_secondary_page")) {
                        str3 = "classification";
                    } else if (this.LIZ.LLLFFI().f.getProductBasicRequestParam().isCustom()) {
                        str3 = "featured";
                    } else {
                        str3 = "products";
                    }
                }
                JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[10];
                jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("carrier_source", "store_page");
                jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("store_type", "shop");
                jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("source_method", str3);
                jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("source_method_second", "101");
                LayoutTypes value = this.LIZ.LLLFFI().k.getValue();
                if (value != null && C605000NhP.LIZ[value.ordinal()] == 1) {
                    str = "single_product";
                } else {
                    str = "double_product";
                }
                jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("product_form", str);
                if (this.LIZ.LLLFFI().bl1()) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("is_discount_selected", str2);
                if (Intrinsics.areEqual(this.LIZ.LLLFFI().f.getShareContent(), "shop")) {
                    entranceLocation = "share_alert";
                } else {
                    entranceLocation = this.LIZ.LLLFFI().f.getEntranceLocation();
                }
                jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("product_source_page", entranceLocation);
                String storeSourcePage = this.LIZ.LLLFFI().f.getStoreSourcePage();
                String str4 = "";
                if (storeSourcePage == null) {
                    storeSourcePage = "";
                }
                jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("store_source_page", storeSourcePage);
                String storeSourceMethod = this.LIZ.LLLFFI().f.getStoreSourceMethod();
                if (storeSourceMethod == null) {
                    storeSourceMethod = "";
                }
                jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("store_source_method", storeSourceMethod);
                String storeGroupType = this.LIZ.LLLFFI().f.getStoreGroupType();
                if (storeGroupType != null) {
                    str4 = storeGroupType;
                }
                jSONObjectEnvPairArr[9] = JsonDslUtilKt.objto("store_group_type", str4);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr));
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                this.LIZ.LLLFFI().doEventAction("click_add_to_cart", C604860NhB.LIZLLL(item), TuplesKt.to("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString), TuplesKt.to("bst_group_type", "product"));
                this.LIZ.LLLFFI().doEventAction("add_to_cart_click", this.LIZ.LLJZIJLIL("click_product", item), new Pair[0]);
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJ(StoreV2ProductItemVO item) {
                boolean z2;
                String transMeta;
                String str;
                String str2;
                String string;
                Intrinsics.checkNotNullParameter(item, "item");
                if (this.LIZ.LLLFFI().f.isPreview() || this.LIZ.LLLFFI().l.contains(item.a)) {
                    return;
                }
                if (item.P.getType() >= ProductCardType.CROSS_SHOP_GOTO_SHOP.getType() && item.P.getType() <= ProductCardType.CROSS_SHOP_GOTO_DETAIL.getType()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    ECShopHybridProductViewModel eCShopHybridProductViewModelLLLFFI = this.LIZ.LLLFFI();
                    String strLLJZ = this.LIZ.LLJZ(item);
                    PageFinder pageFinderVia = PageFinder.via(fragment);
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    eCShopHybridProductViewModelLLLFFI.doAnyEventActionWithBtm(strLLJZ, pageFinderVia, "show_ecom_component", MapsKt__MapsKt.mapOf(TuplesKt.to("module_name", "cross_recommend_product"), TuplesKt.to("tab_name_second", "cross_recommend_product")), new Pair[0]);
                    str = "cross_recommend_product";
                } else {
                    MarketingDataDTO marketingDataDTO = item.E;
                    if (marketingDataDTO != null) {
                        transMeta = marketingDataDTO.getTransMeta();
                    } else {
                        transMeta = null;
                    }
                    if (C337620D5h.LIZJ(transMeta)) {
                        str = "return_coin";
                    } else if (this.LIZ.k) {
                        str = "102";
                    } else {
                        str = "store_feed";
                    }
                }
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLLFFI2 = this.LIZ.LLLFFI();
                String strLLJZ2 = this.LIZ.LLJZ(item);
                PageFinder pageFinderVia2 = PageFinder.via(fragment);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                Map<String, ? extends Object> mapLIZLLL = C604860NhB.LIZLLL(item);
                ECShopGuessLikeCardGroupPresenter eCShopGuessLikeCardGroupPresenter = this.LIZ;
                if (eCShopGuessLikeCardGroupPresenter.k) {
                    mapLIZLLL.put("ecom_entrance_form", eCShopGuessLikeCardGroupPresenter.LLLFFI().f7258t);
                } else if (!mapLIZLLL.containsKey("ecom_entrance_form")) {
                    Map<String, String> map = item.o;
                    if (map == null || (str2 = map.get("ecom_entrance_from")) == null) {
                        str2 = "guess_you_like";
                    }
                    mapLIZLLL.put("ecom_entrance_form", str2);
                    mapLIZLLL.remove("ecom_entrance_from");
                }
                if (z2) {
                    mapLIZLLL.put("module_name", "cross_recommend_product");
                }
                Pair<String, ? extends Object>[] pairArr = new Pair[5];
                ECStoreViewModel eCStoreViewModel2 = this.LIZ.j;
                if (eCStoreViewModel2 == null || (string = Integer.valueOf(eCStoreViewModel2.ql1()).toString()) == null) {
                    string = "";
                }
                pairArr[0] = TuplesKt.to("shop_extra_status_type", string);
                pairArr[1] = TuplesKt.to("product_form", "double_product");
                pairArr[2] = TuplesKt.to("tab_name", "products");
                pairArr[3] = TuplesKt.to("tab_name_second", str);
                pairArr[4] = TuplesKt.to("module_form", "store_shop_page");
                eCShopHybridProductViewModelLLLFFI2.doAnyEventActionWithBtm(strLLJZ2, pageFinderVia2, "show_product", mapLIZLLL, pairArr);
                this.LIZ.LLLFFI().l.add(item.a);
            }

            /* JADX WARN: Removed duplicated region for block: B:101:0x02ff  */
            /* JADX WARN: Removed duplicated region for block: B:102:0x0302  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x01e6  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x023d  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x0248  */
            /* JADX WARN: Removed duplicated region for block: B:78:0x0262  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x028f  */
            /* JADX WARN: Removed duplicated region for block: B:93:0x02e5  */
            @Override // X.InterfaceC605310Nhu
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIIIIZZ(com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO r58) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1086
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C604850NhA.LJIIIIZZ(com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO):void");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJI(StoreV2ProductItemVO item, int i) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJII(C597200NNr c597200NNr, Map map, List list, List list2) {
                C605510NiE.LIZ(c597200NNr, map, list, list2);
            }
        };
    }
}
