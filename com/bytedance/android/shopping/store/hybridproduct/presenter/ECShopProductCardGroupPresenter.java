package com.bytedance.android.shopping.store.hybridproduct.presenter;

import O.O;
import X.AbstractC605080NhX;
import X.C2062907vs;
import X.C337620D5h;
import X.C604830Nh8;
import X.C604860NhB;
import X.C604870NhC;
import X.C605020NhR;
import X.C605560NiJ;
import X.InterfaceC605120Nhb;
import X.InterfaceC605270Nhq;
import X.InterfaceC605310Nhu;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.ec.store.preload.ShopImagePreloadConfig;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.repository.dto.MarketingDataDTO;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.setting.ECStoreSettings;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ShopMarketingScene;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopProductCardGroupPresenter;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECShopProductCardGroupPresenter extends AbstractC605080NhX {
    public static final Lazy<ShopImagePreloadConfig> q = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(409));
    public final ECStoreViewModel j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<String, Object> f7262m;
    public final ECShopProductCardGroupPresenter$adapter$1 n;
    public final C604830Nh8 o;
    public final C604870NhC p;

    @Override // X.AbstractC605080NhX
    public final InterfaceC605310Nhu LLJLIL() {
        return this.o;
    }

    @Override // X.AbstractC605080NhX
    public final InterfaceC605120Nhb LLJLILLLLZIIL() {
        return this.n;
    }

    @Override // X.AbstractC605080NhX
    public final InterfaceC605270Nhq LLJLLL() {
        return this.p;
    }

    @Override // X.AbstractC605080NhX, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    public final ECShopHybridProductViewModel LLLFFI() {
        return (ECShopHybridProductViewModel) this.l.getValue();
    }

    public final String LLJZ(StoreV2ProductItemVO storeV2ProductItemVO) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        if (this.n.LJ() == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE) {
            str = "a1.b6269.c2429.d00357";
        } else {
            str = "a1.b6269.c2429.d3147";
        }
        sb.append(str);
        sb.append("_i");
        sb.append(storeV2ProductItemVO.x + 1);
        return StringBuilderCache.release(sb);
    }

    public final String LLL(StoreV2ProductItemVO storeV2ProductItemVO) {
        List<C605560NiJ> listLIZIZ;
        C2062907vs c2062907vs = storeV2ProductItemVO.K;
        if (c2062907vs != null && (listLIZIZ = c2062907vs.LIZIZ()) != null) {
            return CollectionsKt___CollectionsKt.joinToString$default(listLIZIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS368S0000000_14.get$arr$(167), 30, null);
        }
        return null;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0Nh8] */
    public ECShopProductCardGroupPresenter(final Fragment fragment, ECStoreViewModel eCStoreViewModel) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.j = eCStoreViewModel;
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(410));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 458));
        this.f7262m = new LinkedHashMap();
        this.n = new ECShopProductCardGroupPresenter$adapter$1(this);
        this.o = new InterfaceC605310Nhu() { // from class: X.0Nh8
            @Override // X.InterfaceC605310Nhu
            public final void LIZIZ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LIZ(View tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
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
                ECStoreViewModel eCStoreViewModel2 = this.LIZ.j;
                if (eCStoreViewModel2 != null) {
                    eCStoreViewModel2.Jl1(ShopMarketingScene.CART_UPDATE, null);
                }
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
                if (value != null && C605030NhS.LIZ[value.ordinal()] == 1) {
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
            public final void LJIIIIZZ(StoreV2ProductItemVO item) throws JSONException {
                boolean zLIZ;
                String entranceLocation;
                String strRelease;
                String string;
                String str;
                String strLJIIIIZZ;
                String str2;
                String str3;
                String str4;
                String strLJ;
                String transMeta;
                String str5;
                String str6;
                String strLIZLLL;
                Integer numLJFF;
                String strLIZLLL2;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                String strLIZLLL3;
                String transMeta2;
                int i;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
                String strOptString;
                JSONObject jSONObject;
                long type;
                Map<String, Object> mapLl1;
                Map<String, Object> mapPlus;
                Map<String, Object> mapLl12;
                C602640Ndb c602640Ndb;
                Intrinsics.checkNotNullParameter(item, "item");
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLLFFI = this.LIZ.LLLFFI();
                C605720NiZ c605720NiZLIZ = ECStoreSettings.LIZ();
                if (c605720NiZLIZ != null) {
                    zLIZ = c605720NiZLIZ.LIZ();
                } else {
                    zLIZ = false;
                }
                C604790Nh4.LIZ(eCShopHybridProductViewModelLLLFFI, item, zLIZ);
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                String strLLJZ = this.LIZ.LLJZ(item);
                PageFinder pageFinderVia = PageFinder.via(fragment);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                BcmParams bcmParams = new BcmParams();
                bcmParams.put("bst_group_type", "product");
                bcmParams.merge((Map<String, ? extends Object>) item.Q.getValue());
                String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(strLLJZ, pageFinderVia, bcmParams);
                ECStoreParam eCStoreParam = this.LIZ.LLLFFI().f;
                ECStoreViewModel eCStoreViewModel2 = this.LIZ.j;
                if (eCStoreViewModel2 != null && (c602640Ndb = eCStoreViewModel2.p2) != null) {
                    c602640Ndb.LJIIJ();
                }
                ECStoreViewModel eCStoreViewModel3 = this.LIZ.j;
                if (eCStoreViewModel3 != null) {
                    eCStoreViewModel3.H2 = true;
                }
                JSONObject jSONObjectLJ = C604860NhB.LJ(eCStoreParam.getSearchParams(), item);
                String str7 = this.LIZ.LLLFFI().f7258t;
                Integer numLJFF2 = null;
                if (!(!StringsKt__StringsKt.isBlank(str7))) {
                    str7 = null;
                }
                if (str7 == null) {
                    if (Intrinsics.areEqual(this.LIZ.LLLFFI().f.getPageName(), "classification_secondary_page")) {
                        str7 = "classification";
                    } else if (eCStoreParam.getProductBasicRequestParam().isCustom()) {
                        str7 = "featured";
                    } else {
                        str7 = "products";
                    }
                }
                C0D5A.LIZ(item.a);
                this.LIZ.LLLFFI();
                JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[32];
                if (Intrinsics.areEqual(this.LIZ.LLLFFI().f.getShareContent(), "shop")) {
                    entranceLocation = "share_alert";
                } else {
                    entranceLocation = eCStoreParam.getEntranceLocation();
                }
                jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("product_source_page", entranceLocation);
                jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("source_method", str7);
                if (!Intrinsics.areEqual(this.LIZ.LLLFFI().f.getPageName(), "classification_secondary_page")) {
                    strRelease = "";
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('_');
                    sb.append(item.w);
                    strRelease = StringBuilderCache.release(sb);
                }
                jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("tab_label", strRelease);
                jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("category_id", "");
                jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("tab_type", "");
                jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("page_version", "");
                jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("page_name", eCStoreParam.getPageName());
                jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("price_type", String.valueOf(item.h));
                Integer followStatus = eCStoreParam.getFollowStatus();
                if (followStatus == null || (string = followStatus.toString()) == null) {
                    string = "";
                }
                jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("follow_status", string);
                String tempId = eCStoreParam.getTempId();
                if (tempId == null) {
                    tempId = "";
                }
                jSONObjectEnvPairArr[9] = JsonDslUtilKt.objto("temp_id", tempId);
                jSONObjectEnvPairArr[10] = JsonDslUtilKt.objto("store_type", "shop");
                String storeSourcePage = eCStoreParam.getStoreSourcePage();
                if (storeSourcePage == null) {
                    storeSourcePage = "";
                }
                jSONObjectEnvPairArr[11] = JsonDslUtilKt.objto("store_source_page", storeSourcePage);
                String storeSourceMethod = eCStoreParam.getStoreSourceMethod();
                if (storeSourceMethod == null) {
                    storeSourceMethod = "";
                }
                jSONObjectEnvPairArr[12] = JsonDslUtilKt.objto("store_source_method", storeSourceMethod);
                String storeGroupType = eCStoreParam.getStoreGroupType();
                if (storeGroupType == null) {
                    storeGroupType = "";
                }
                jSONObjectEnvPairArr[13] = JsonDslUtilKt.objto("store_group_type", storeGroupType);
                String liveAnchorId = eCStoreParam.getLiveAnchorId();
                if (liveAnchorId == null) {
                    liveAnchorId = "";
                }
                jSONObjectEnvPairArr[14] = JsonDslUtilKt.objto("live_anchor_id", liveAnchorId);
                jSONObjectEnvPairArr[15] = JsonDslUtilKt.objto("pre_product_id", eCStoreParam.getPreProductId());
                jSONObjectEnvPairArr[16] = JsonDslUtilKt.objto("pre_room_id", eCStoreParam.getPreRoomId());
                jSONObjectEnvPairArr[17] = JsonDslUtilKt.objto("pre_group_id", eCStoreParam.getPreGroupId());
                jSONObjectEnvPairArr[18] = JsonDslUtilKt.objto("product_ratio", item.LIZ());
                LayoutTypes value = this.LIZ.LLLFFI().k.getValue();
                if (value != null && C605030NhS.LIZ[value.ordinal()] == 1) {
                    str = "single_product";
                } else {
                    str = "double_product";
                }
                jSONObjectEnvPairArr[19] = JsonDslUtilKt.objto("product_form", str);
                C600670NaQ c600670NaQ = item.v;
                if (c600670NaQ != null) {
                    strLJIIIIZZ = c600670NaQ.LJIIIIZZ();
                } else {
                    strLJIIIIZZ = null;
                }
                jSONObjectEnvPairArr[20] = JsonDslUtilKt.objto("room_id", String.valueOf(strLJIIIIZZ));
                if (item.LIZJ() == null) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                jSONObjectEnvPairArr[21] = JsonDslUtilKt.objto("is_product_info", str2);
                if (!C337620D5h.LIZJ(item.h)) {
                    str3 = "0";
                } else {
                    str3 = ProfileManager.VERSION;
                }
                jSONObjectEnvPairArr[22] = JsonDslUtilKt.objto("is_price_info", str3);
                if (item.LIZIZ() == null) {
                    str4 = "0";
                } else {
                    str4 = ProfileManager.VERSION;
                }
                jSONObjectEnvPairArr[23] = JsonDslUtilKt.objto("is_recommend_info", str4);
                C604960NhL c604960NhL = item.f5328t;
                if (c604960NhL == null) {
                    strLJ = "";
                } else {
                    strLJ = c604960NhL.LJ();
                }
                jSONObjectEnvPairArr[24] = JsonDslUtilKt.objto("content_form", strLJ);
                jSONObjectEnvPairArr[25] = JsonDslUtilKt.objto("content_source", "shop");
                MarketingDataDTO marketingDataDTO = item.E;
                if (marketingDataDTO != null) {
                    transMeta = marketingDataDTO.getTransMeta();
                } else {
                    transMeta = null;
                }
                if (C337620D5h.LIZJ(transMeta)) {
                    str5 = "return_coin";
                } else if (Intrinsics.areEqual((Object) null, Boolean.TRUE)) {
                    str5 = "live_product";
                } else {
                    str5 = "101";
                }
                jSONObjectEnvPairArr[26] = JsonDslUtilKt.objto("source_method_second", str5);
                if (!this.LIZ.LLLFFI().bl1()) {
                    str6 = "0";
                } else {
                    str6 = ProfileManager.VERSION;
                }
                jSONObjectEnvPairArr[27] = JsonDslUtilKt.objto("is_discount_selected", str6);
                jSONObjectEnvPairArr[28] = JsonDslUtilKt.objto("dynamic_product_status", item.I.getStatus());
                jSONObjectEnvPairArr[29] = JsonDslUtilKt.objto("dismiss_live_strand", 1);
                C605190Nhi c605190Nhi = item.H;
                if (c605190Nhi == null || (strLIZLLL = c605190Nhi.LIZLLL()) == null) {
                    strLIZLLL = "";
                }
                jSONObjectEnvPairArr[30] = JsonDslUtilKt.objto("shop_video_id", strLIZLLL);
                C605190Nhi c605190Nhi2 = item.H;
                if (c605190Nhi2 != null) {
                    numLJFF2 = c605190Nhi2.LJFF();
                }
                jSONObjectEnvPairArr[31] = JsonDslUtilKt.objto("shop_video_source", String.valueOf(numLJFF2));
                JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
                ECShopProductCardGroupPresenter eCShopProductCardGroupPresenter = this.LIZ;
                if (eCStoreParam.getProductBasicRequestParam().isCustom()) {
                    jSONObjectJsonObj.accumulate("customer_id", eCStoreParam.getProductBasicRequestParam().getMaterialId());
                }
                if (eCStoreParam.isEcShare()) {
                    jSONObjectJsonObj.accumulate("share_content", eCStoreParam.getShareContent());
                    jSONObjectJsonObj.accumulate("share_object", eCStoreParam.getShareObject());
                }
                jSONObjectJsonObj.accumulate("icon_type", eCShopProductCardGroupPresenter.LLLFFI().f.getPassThroughParam("icon_type"));
                Map<String, String> map = item.o;
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        jSONObjectJsonObj.put(entry.getKey(), entry.getValue());
                    }
                }
                JSONObject jSONObjectLJIJI = C337620D5h.LJIJI((String) eCShopProductCardGroupPresenter.LLLFFI().f.getPassThroughParam("pass_through_api"));
                if (jSONObjectLJIJI != null) {
                    jSONObjectJsonObj.put("ecom_scene_id", jSONObjectLJIJI.optString("ecom_scene_id"));
                }
                if (C337620D5h.LIZJ(item.D)) {
                    String strLIZIZ = C605970Niy.LIZIZ(item.D, strCreateJumpSourceBtmToken);
                    if (strLIZIZ == null) {
                        return;
                    }
                    C602620NdZ c602620NdZ = C602620NdZ.LIZJ;
                    Context context = this.LIZ.getQContext().context();
                    String strValueOf = String.valueOf(eCStoreParam.getFollowStatus());
                    ECStoreViewModel eCStoreViewModel4 = this.LIZ.j;
                    if (eCStoreViewModel4 != null && (mapLl12 = eCStoreViewModel4.ll1()) != null) {
                        mapLl12.put("product_id", item.a);
                    } else {
                        mapLl12 = null;
                    }
                    jSONObject = null;
                    c602620NdZ.LIZIZ(context, strLIZIZ, strValueOf, jSONObjectJsonObj, mapLl12, "", null, item.f5326O);
                } else {
                    C605190Nhi c605190Nhi3 = item.H;
                    if (c605190Nhi3 != null) {
                        numLJFF = c605190Nhi3.LJFF();
                    } else {
                        numLJFF = null;
                    }
                    C605190Nhi c605190Nhi4 = item.H;
                    if (c605190Nhi4 != null) {
                        strLIZLLL2 = c605190Nhi4.LIZLLL();
                    } else {
                        strLIZLLL2 = null;
                    }
                    if (numLJFF != null && ((numLJFF.intValue() == 2 || numLJFF.intValue() == 1) && strLIZLLL2 != null && !StringsKt__StringsKt.isBlank(strLIZLLL2))) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("config_type", ProfileManager.VERSION);
                        jSONObject2.put("content_type", String.valueOf(3 - numLJFF.intValue()));
                        jSONObject2.put("item_id", strLIZLLL2);
                        jSONObject2.put("start_time", "0");
                        jSONObject2.put("auto_play", true);
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    C602620NdZ c602620NdZ2 = C602620NdZ.LIZJ;
                    Context context2 = this.LIZ.getQContext().context();
                    String str8 = item.b;
                    if (str8 == null || str8.length() <= 0) {
                        str8 = item.a;
                    }
                    if (numLJFF != null && numLJFF.intValue() == 3) {
                        C605190Nhi c605190Nhi5 = item.H;
                        if (c605190Nhi5 != null) {
                            strLIZLLL3 = c605190Nhi5.LIZLLL();
                        } else {
                            strLIZLLL3 = null;
                        }
                    } else {
                        strLIZLLL3 = item.l;
                    }
                    String strLIZJ = this.LIZ.n.LIZJ();
                    if (strLIZJ == null) {
                        strLIZJ = "";
                    }
                    String strLIZ = this.LIZ.n.LIZ();
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    String str9 = item.a;
                    Integer followStatus2 = eCStoreParam.getFollowStatus();
                    String whichAccount = eCStoreParam.getWhichAccount();
                    String str10 = item.b;
                    if (str10 == null) {
                        str10 = "";
                    }
                    jSONObjectJsonObj.put("promotion_id", str10);
                    jSONObjectJsonObj.put("carrier_source", "store_page");
                    MarketingDataDTO marketingDataDTO2 = item.E;
                    if (marketingDataDTO2 == null || (transMeta2 = marketingDataDTO2.getTransMeta()) == null) {
                        transMeta2 = "";
                    }
                    jSONObjectJsonObj.put("trans_meta", transMeta2);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj);
                    if (jSONObjectLJ != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ);
                        i = 1;
                    } else {
                        i = 1;
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
                    }
                    JSONObjectEnvPair[] jSONObjectEnvPairArr2 = new JSONObjectEnvPair[i];
                    JSONObject jSONObjectLJIJI2 = C337620D5h.LJIJI((String) this.LIZ.LLLFFI().f.getPassThroughParam("pass_through_api"));
                    if (jSONObjectLJIJI2 == null || (strOptString = jSONObjectLJIJI2.optString("ecom_scene_id")) == null) {
                        strOptString = "";
                    }
                    jSONObjectEnvPairArr2[0] = JsonDslUtilKt.objto("ecom_scene_id", strOptString);
                    JSONObject jSONObjectJsonObj2 = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr2);
                    String str11 = (String) CollectionsKt___CollectionsKt.getOrNull(item.f, 0);
                    jSONObject = null;
                    Long l = item.c;
                    if (l != null) {
                        type = l.longValue();
                    } else {
                        type = SourceType.UNKNOWN.getType();
                    }
                    ECStoreViewModel eCStoreViewModel5 = this.LIZ.j;
                    if (eCStoreViewModel5 != null) {
                        mapLl1 = eCStoreViewModel5.ll1();
                    } else {
                        mapLl1 = null;
                    }
                    c602620NdZ2.LIZ(context2, str8, "store_page", strLIZLLL3, strLIZJ, strLIZ, str9, followStatus2, str7, whichAccount, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, jSONObjectJsonObj2, str11, true, null, null, type, Boolean.FALSE, mapLl1, null, null, null, null, item.G, strCreateJumpSourceBtmToken, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                ECShopProductCardGroupPresenter eCShopProductCardGroupPresenter2 = this.LIZ;
                C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(eCShopProductCardGroupPresenter2.LLLFFI().f.getLifecycleMonitorId()));
                if (c599500NWnLIZ != null) {
                    c599500NWnLIZ.onBizEvent("click_product", eCShopProductCardGroupPresenter2.LLJZIJLIL("click_product", item), jSONObject);
                }
                Map<String, String> mapLLJZIJLIL = this.LIZ.LLJZIJLIL("click_product", item);
                if (mapLLJZIJLIL == null || (mapPlus = MapsKt__MapsKt.plus(mapLLJZIJLIL, this.LIZ.f7262m)) == null) {
                    mapPlus = this.LIZ.f7262m;
                }
                C604700Ngv.LIZJ(this.LIZ.getView(), this.LIZ.LLJZ(item), item, mapPlus, this.LIZ.LLLFFI());
                ECALogService eCALogService = ECALogService.INSTANCE;
                eCALogService.logINFO("SHOP", O.C("[click product]productId:", item.a));
                eCALogService.logINFO("SHOP", O.C("[click product]secShopId:", eCStoreParam.getSecShopId()));
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJI(StoreV2ProductItemVO item, int i) {
                int i2;
                String str;
                String strLIZIZ;
                List<C605560NiJ> listLIZIZ;
                C605560NiJ c605560NiJ;
                Intrinsics.checkNotNullParameter(item, "item");
                this.LIZ.LLLFFI().s.add(item.a);
                EventBusWrapper.post(new C0NJP());
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLLFFI = this.LIZ.LLLFFI();
                Pair<String, String>[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("product_id", item.a);
                LayoutTypes value = this.LIZ.LLLFFI().k.getValue();
                if (value == null) {
                    i2 = -1;
                } else {
                    i2 = C605030NhS.LIZ[value.ordinal()];
                }
                if (i2 == 1) {
                    str = "single_product";
                } else {
                    str = "double_product";
                }
                pairArr[1] = TuplesKt.to("product_form", str);
                pairArr[2] = TuplesKt.to("page_name", "store_page");
                C2062907vs c2062907vs = item.K;
                if (c2062907vs == null || (listLIZIZ = c2062907vs.LIZIZ()) == null || (c605560NiJ = (C605560NiJ) CollectionsKt___CollectionsKt.getOrNull(listLIZIZ, i)) == null || (strLIZIZ = c605560NiJ.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                pairArr[3] = TuplesKt.to("sku_id", strLIZIZ);
                eCShopHybridProductViewModelLLLFFI.doEventAction("click_transparent_sku", pairArr);
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJII(C597200NNr c597200NNr, Map map, List list, List list2) {
                C605510NiE.LIZ(c597200NNr, map, list, list2);
            }
        };
        this.p = new C604870NhC(this);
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
            Pair[] pairArr = new Pair[27];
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
            if (value != null && C605020NhR.LIZ[value.ordinal()] == 1) {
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
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder(LLJZ(storeV2ProductItemVO), null);
            btmItemBuilder.withPageFinder(PageFinder.via(getFragment()));
            pairArr[20] = TuplesKt.to("btm_id", btmItemBuilder.obtainEventBtmParams());
            pairArr[21] = TuplesKt.to("btm_index", String.valueOf(storeV2ProductItemVO.w + 1));
            pairArr[22] = TuplesKt.to("bst_group_type", "product");
            pairArr[23] = TuplesKt.to("product_view_num", String.valueOf(LLLFFI().E.getValue()));
            pairArr[24] = TuplesKt.to("product_total_num", String.valueOf(LLLFFI().F.getValue()));
            pairArr[25] = TuplesKt.to("product_click_index", String.valueOf(storeV2ProductItemVO.x));
            pairArr[26] = TuplesKt.to("bst_tag", "bst_tag");
            mapLIZLLL.putAll(MapsKt__MapsKt.mapOf(pairArr));
            return mapLIZLLL;
        }
        if (Intrinsics.areEqual(str, "show_product")) {
            Map<String, String> mapLIZLLL2 = C604860NhB.LIZLLL(storeV2ProductItemVO);
            Pair[] pairArr2 = new Pair[24];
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
            if (value2 != null && C605020NhR.LIZ[value2.ordinal()] == 1) {
                str5 = "single_product";
            }
            pairArr2[11] = TuplesKt.to("product_form", str5);
            pairArr2[12] = TuplesKt.to("sku_ids", LLL(storeV2ProductItemVO));
            BtmItemBuilder btmItemBuilder2 = new BtmItemBuilder(LLJZ(storeV2ProductItemVO), null);
            btmItemBuilder2.withPageFinder(PageFinder.via(getFragment()));
            pairArr2[13] = TuplesKt.to("btm_id", btmItemBuilder2.obtainEventBtmParams());
            pairArr2[14] = TuplesKt.to("btm_index", String.valueOf(storeV2ProductItemVO.w + 1));
            if (C337620D5h.LIZJ(storeV2ProductItemVO.e)) {
                str2 = "102";
            } else {
                str2 = "101";
            }
            pairArr2[15] = TuplesKt.to("title_type", str2);
            pairArr2[16] = TuplesKt.to("pay_price", String.valueOf(storeV2ProductItemVO.j));
            pairArr2[17] = TuplesKt.to("tab_name", str4);
            pairArr2[18] = TuplesKt.to("tab_name_second", LLLFF(storeV2ProductItemVO));
            if (LLLFFI().bl1()) {
                str6 = ProfileManager.VERSION;
            }
            pairArr2[19] = TuplesKt.to("is_discount_selected", str6);
            if (LLLFFI().f.isEcShare()) {
                pair = TuplesKt.to("share_content", LLLFFI().f.getShareContent());
            } else {
                pair = TuplesKt.to("", "");
            }
            pairArr2[20] = pair;
            if (LLLFFI().f.isEcShare()) {
                pair2 = TuplesKt.to("share_object", LLLFFI().f.getShareObject());
            } else {
                pair2 = TuplesKt.to("", "");
            }
            pairArr2[21] = pair2;
            pairArr2[22] = TuplesKt.to("bst_group_type", "product");
            pairArr2[23] = TuplesKt.to("bst_tag", "bst_tag");
            mapLIZLLL2.putAll(MapsKt__MapsKt.mapOf(pairArr2));
            return mapLIZLLL2;
        }
        return null;
    }
}
