package com.bytedance.android.shopping.store.product.presenter.aggregate;

import X.AbstractC605080NhX;
import X.C604620Ngn;
import X.InterfaceC605120Nhb;
import X.InterfaceC605310Nhu;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.product.presenter.utils.ECProductCardFunctionUtils;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.shopping.store.aggregate.ShopAggregateParam;
import com.bytedance.android.shopping.store.aggregate.viewmodel.ShopAggregatePageProductViewModel;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECFullDiscountProductCardGroupPresenter extends AbstractC605080NhX {
    public final Lazy j;
    public final ECFullDiscountProductCardGroupPresenter$adapter$1 k;
    public final C604620Ngn l;

    @Override // X.AbstractC605080NhX
    public final InterfaceC605310Nhu LLJLIL() {
        return this.l;
    }

    @Override // X.AbstractC605080NhX
    public final InterfaceC605120Nhb LLJLILLLLZIIL() {
        return this.k;
    }

    public final ShopAggregatePageProductViewModel LLJZ() {
        return (ShopAggregatePageProductViewModel) this.j.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Ngn] */
    public ECFullDiscountProductCardGroupPresenter(final Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 496));
        this.k = new ECFullDiscountProductCardGroupPresenter$adapter$1(this);
        this.l = new InterfaceC605310Nhu() { // from class: X.0Ngn
            @Override // X.InterfaceC605310Nhu
            public final void LIZ(View tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LIZIZ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LIZJ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJFF(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJIIIZ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LIZLLL(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
                this.LIZ.LLJZ().doEventAction("click_add_to_cart", C604860NhB.LIZLLL(item), TuplesKt.to("ecom_entrance_form", "featured"), TuplesKt.to("temp_id", this.LIZ.LLJZ().Zk1().getTempId()), TuplesKt.to("customer_id", this.LIZ.LLJZ().Zk1().getProductBasicRequestParam().getMaterialId()), TuplesKt.to("page_type", "product_list"), TuplesKt.to("search_params", this.LIZ.LLJZ().Zk1().getSearchParams()), TuplesKt.to("follow_status", String.valueOf(this.LIZ.LLJZ().Zk1().getFollowStatus())), TuplesKt.to("bst_group_type", "product"));
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJ(StoreV2ProductItemVO item) {
                Pair pair;
                Pair pair2;
                Intrinsics.checkNotNullParameter(item, "item");
                if (this.LIZ.LLJZ().Zk1().isPreview()) {
                    return;
                }
                if (!this.LIZ.LLJZ().i.contains(item.a)) {
                    Map mapLIZLLL = C604860NhB.LIZLLL(item);
                    Pair[] pairArr = new Pair[14];
                    pairArr[0] = TuplesKt.to("ecom_entrance_form", "homepage_featured");
                    pairArr[1] = TuplesKt.to("tab_label", "fulldiscount");
                    pairArr[2] = TuplesKt.to("temp_id", this.LIZ.LLJZ().Zk1().getTempId());
                    pairArr[3] = TuplesKt.to("customer_id", this.LIZ.LLJZ().Zk1().getProductBasicRequestParam().getMaterialId());
                    pairArr[4] = TuplesKt.to("page_type", "product_list");
                    pairArr[5] = TuplesKt.to("search_params", this.LIZ.LLJZ().Zk1().getSearchParams());
                    pairArr[6] = TuplesKt.to("content_source", "shop");
                    pairArr[7] = TuplesKt.to("tab_name", "homepage_featured");
                    pairArr[8] = TuplesKt.to("tab_name_second", this.LIZ.LLJZ().Zk1().getTabNameSecond());
                    pairArr[9] = TuplesKt.to("source_method", "homepage_featured");
                    pairArr[10] = TuplesKt.to("carrier_source", "store_page");
                    pairArr[11] = TuplesKt.to("bst_group_type", "product");
                    if (this.LIZ.LLJZ().Zk1().isEcShare()) {
                        pair = TuplesKt.to("share_content", this.LIZ.LLJZ().Zk1().getShareContent());
                    } else {
                        pair = TuplesKt.to("", "");
                    }
                    pairArr[12] = pair;
                    if (this.LIZ.LLJZ().Zk1().isEcShare()) {
                        pair2 = TuplesKt.to("share_object", this.LIZ.LLJZ().Zk1().getShareObject());
                    } else {
                        pair2 = TuplesKt.to("", "");
                    }
                    pairArr[13] = pair2;
                    Map mapPlus = MapsKt__MapsKt.plus(mapLIZLLL, MapsKt__MapsKt.mapOf(pairArr));
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("a1.b741019.c2429.d3147_i");
                    sb.append(item.w);
                    String strRelease = StringBuilderCache.release(sb);
                    PageFinder pageFinderVia = PageFinder.via(this.LIZ.getView());
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    btmSDK.createReportParams(strRelease, pageFinderVia);
                    View view = this.LIZ.getView();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("a1.b741019.c2429.d3147_i");
                    sb2.append(item.w);
                    C604700Ngv.LIZLLL(view, StringBuilderCache.release(sb2), item, mapPlus, this.LIZ.LLJZ());
                }
                this.LIZ.LLJZ().i.add(item.a);
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJIIIIZZ(StoreV2ProductItemVO item) throws JSONException {
                String string;
                String strLJIIIIZZ;
                String str;
                String str2;
                String strLJ;
                int i;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                String strOptString;
                String strLJIIIIZZ2;
                long type;
                Pair pair;
                Pair pair2;
                String str3;
                Intrinsics.checkNotNullParameter(item, "item");
                HashMap map = new HashMap();
                String storeSourcePage = this.LIZ.LLJZ().Zk1().getStoreSourcePage();
                if (storeSourcePage == null) {
                    storeSourcePage = "store_page";
                }
                map.put("enter_from_merge", storeSourcePage);
                String storeSourceMethod = this.LIZ.LLJZ().Zk1().getStoreSourceMethod();
                if (storeSourceMethod == null) {
                    storeSourceMethod = "mini_window";
                }
                map.put("enter_method", storeSourceMethod);
                map.put("data_type", "commerce_data");
                int i2 = ECProductCardFunctionUtils.LIZ;
                ECProductCardFunctionUtils.LIZIZ(item, this.LIZ.getQContext(), map);
                ShopAggregateParam shopAggregateParamZk1 = ((ShopAggregatePageProductViewModel) this.LIZ.getQContext().vmOfFragment(ShopAggregatePageProductViewModel.class)).Zk1();
                JSONObject jSONObjectLJ = C604860NhB.LJ(shopAggregateParamZk1.getSearchParams(), item);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("a1.b741019.c2429.d3147_i");
                sb.append(item.w);
                String strRelease = StringBuilderCache.release(sb);
                new BtmItemBuilder("", null).withPageFinder(PageFinder.via(fragment));
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(fragment);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                BcmParams bcmParams = new BcmParams();
                bcmParams.put("bst_group_type", "product");
                String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(strRelease, pageFinderVia, bcmParams);
                C0D5A.LIZ(item.a);
                JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[21];
                jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("product_source_page", shopAggregateParamZk1.getEntranceLocation());
                jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("source_method", "homepage_featured");
                String tabNameSecond = shopAggregateParamZk1.getTabNameSecond();
                if (tabNameSecond == null) {
                    tabNameSecond = "";
                }
                jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("source_method_second", tabNameSecond);
                Integer followStatus = shopAggregateParamZk1.getFollowStatus();
                if (followStatus == null || (string = followStatus.toString()) == null) {
                    string = "";
                }
                jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("follow_status", string);
                String tempId = shopAggregateParamZk1.getTempId();
                if (tempId == null) {
                    tempId = "";
                }
                jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("temp_id", tempId);
                jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("tab_label", shopAggregateParamZk1.getTabLabel());
                jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("price_type", String.valueOf(item.h));
                String storeSourcePage2 = shopAggregateParamZk1.getStoreSourcePage();
                if (storeSourcePage2 == null) {
                    storeSourcePage2 = "";
                }
                jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("store_source_page", storeSourcePage2);
                String storeSourceMethod2 = shopAggregateParamZk1.getStoreSourceMethod();
                if (storeSourceMethod2 == null) {
                    storeSourceMethod2 = "";
                }
                jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("store_source_method", storeSourceMethod2);
                String storeGroupType = shopAggregateParamZk1.getStoreGroupType();
                if (storeGroupType == null) {
                    storeGroupType = "";
                }
                jSONObjectEnvPairArr[9] = JsonDslUtilKt.objto("store_group_type", storeGroupType);
                jSONObjectEnvPairArr[10] = JsonDslUtilKt.objto("pre_product_id", this.LIZ.LLJZ().Zk1().getPreProductId());
                jSONObjectEnvPairArr[11] = JsonDslUtilKt.objto("pre_room_id", this.LIZ.LLJZ().Zk1().getPreRoomId());
                jSONObjectEnvPairArr[12] = JsonDslUtilKt.objto("pre_group_id", this.LIZ.LLJZ().Zk1().getPreGroupId());
                jSONObjectEnvPairArr[13] = JsonDslUtilKt.objto("store_type", "shop");
                C600670NaQ c600670NaQ = item.v;
                if (c600670NaQ != null) {
                    strLJIIIIZZ = c600670NaQ.LJIIIIZZ();
                } else {
                    strLJIIIIZZ = null;
                }
                jSONObjectEnvPairArr[14] = JsonDslUtilKt.objto("room_id", String.valueOf(strLJIIIIZZ));
                List<ECRitTag> listLIZJ = item.LIZJ();
                String str4 = ProfileManager.VERSION;
                if (listLIZJ == null) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                jSONObjectEnvPairArr[15] = JsonDslUtilKt.objto("is_product_info", str);
                if (!C337620D5h.LIZJ(item.h)) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                jSONObjectEnvPairArr[16] = JsonDslUtilKt.objto("is_price_info", str2);
                if (item.LIZIZ() == null) {
                    str4 = "0";
                }
                jSONObjectEnvPairArr[17] = JsonDslUtilKt.objto("is_recommend_info", str4);
                C604960NhL c604960NhL = item.f5328t;
                if (c604960NhL == null) {
                    strLJ = "";
                } else {
                    strLJ = c604960NhL.LJ();
                }
                jSONObjectEnvPairArr[18] = JsonDslUtilKt.objto("content_form", strLJ);
                String tabNameSecond2 = shopAggregateParamZk1.getTabNameSecond();
                if (tabNameSecond2 == null) {
                    tabNameSecond2 = "";
                }
                jSONObjectEnvPairArr[19] = JsonDslUtilKt.objto("tab_name_second", tabNameSecond2);
                jSONObjectEnvPairArr[20] = JsonDslUtilKt.objto("content_source", "shop");
                JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
                Map<String, String> map2 = item.o;
                if (map2 != null) {
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        jSONObjectJsonObj.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObjectJsonObj.accumulate("customer_id", shopAggregateParamZk1.getProductBasicRequestParam().getMaterialId());
                String str5 = (String) shopAggregateParamZk1.getPassThroughParam("pass_through_api");
                if (str5 != null) {
                    String strOptString2 = C337620D5h.LJIIZILJ(str5).optString("ecom_scene_id");
                    Intrinsics.checkNotNull(strOptString2);
                    if (StringsKt__StringsKt.indexOf$default((CharSequence) strOptString2, "1003", 0, false, 6, (Object) null) == -1) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strOptString2);
                        if (strOptString2 == null || strOptString2.length() == 0) {
                            str3 = "";
                        } else {
                            str3 = Constants.ACCEPT_TIME_SEPARATOR_SP;
                        }
                        sb2.append(str3);
                        sb2.append("1003");
                        StringBuilderCache.release(sb2);
                    }
                }
                if (shopAggregateParamZk1.isEcShare()) {
                    jSONObjectJsonObj.accumulate("share_content", shopAggregateParamZk1.getShareContent());
                    jSONObjectJsonObj.accumulate("share_object", shopAggregateParamZk1.getShareObject());
                }
                if (C337620D5h.LIZJ(item.D)) {
                    String strLIZIZ = C605970Niy.LIZIZ(item.D, strCreateJumpSourceBtmToken);
                    if (strLIZIZ == null) {
                        return;
                    }
                    C602620NdZ c602620NdZ = C602620NdZ.LIZJ;
                    Context context = this.LIZ.getQContext().context();
                    String strValueOf = String.valueOf(shopAggregateParamZk1.getFollowStatus());
                    Map<String, Object> mapYk1 = this.LIZ.LLJZ().Yk1();
                    mapYk1.put("product_id", item.a);
                    c602620NdZ.LIZIZ(context, strLIZIZ, strValueOf, jSONObjectJsonObj, mapYk1, null, null, false);
                } else {
                    C602620NdZ c602620NdZ2 = C602620NdZ.LIZJ;
                    Context context2 = this.LIZ.getQContext().context();
                    String str6 = item.b;
                    if (str6 == null || str6.length() <= 0) {
                        str6 = item.a;
                    }
                    String pageName = shopAggregateParamZk1.getPageName();
                    String str7 = item.l;
                    String strLIZJ = this.LIZ.k.LIZJ();
                    if (strLIZJ == null) {
                        strLIZJ = "";
                    }
                    String strLIZ = this.LIZ.k.LIZ();
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    String str8 = item.a;
                    Integer followStatus2 = shopAggregateParamZk1.getFollowStatus();
                    String whichAccount = shopAggregateParamZk1.getWhichAccount();
                    String str9 = item.b;
                    if (str9 == null) {
                        str9 = "";
                    }
                    jSONObjectJsonObj.put("promotion_id", str9);
                    jSONObjectJsonObj.put("carrier_source", shopAggregateParamZk1.getPageName());
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj);
                    if (jSONObjectLJ != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ);
                        i = 1;
                    } else {
                        i = 1;
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                    }
                    JSONObjectEnvPair[] jSONObjectEnvPairArr2 = new JSONObjectEnvPair[i];
                    JSONObject jSONObjectLJIJI = C337620D5h.LJIJI((String) this.LIZ.LLJZ().Zk1().getPassThroughParam("pass_through_api"));
                    if (jSONObjectLJIJI == null || (strOptString = jSONObjectLJIJI.optString("ecom_scene_id")) == null) {
                        strOptString = "";
                    }
                    jSONObjectEnvPairArr2[0] = JsonDslUtilKt.objto("ecom_scene_id", strOptString);
                    JSONObject jSONObjectJsonObj2 = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr2);
                    String str10 = (String) CollectionsKt___CollectionsKt.getOrNull(item.f, 0);
                    C600670NaQ c600670NaQ2 = item.v;
                    if (c600670NaQ2 != null) {
                        strLJIIIIZZ2 = c600670NaQ2.LJIIIIZZ();
                    } else {
                        strLJIIIIZZ2 = null;
                    }
                    Long l = item.c;
                    if (l != null) {
                        type = l.longValue();
                    } else {
                        type = SourceType.UNKNOWN.getType();
                    }
                    c602620NdZ2.LIZ(context2, str6, pageName, str7, strLIZJ, strLIZ, str8, followStatus2, "featured", whichAccount, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, jSONObjectJsonObj2, str10, true, null, strLJIIIIZZ2, type, Boolean.FALSE, this.LIZ.LLJZ().Yk1(), null, null, null, null, null, strCreateJumpSourceBtmToken, null);
                }
                Map mapLIZLLL = C604860NhB.LIZLLL(item);
                Pair[] pairArr = new Pair[14];
                pairArr[0] = TuplesKt.to("ecom_entrance_form", "homepage_featured");
                pairArr[1] = TuplesKt.to("tab_label", "fulldiscount");
                pairArr[2] = TuplesKt.to("temp_id", this.LIZ.LLJZ().Zk1().getTempId());
                pairArr[3] = TuplesKt.to("customer_id", this.LIZ.LLJZ().Zk1().getProductBasicRequestParam().getMaterialId());
                pairArr[4] = TuplesKt.to("page_type", "product_list");
                pairArr[5] = TuplesKt.to("search_params", this.LIZ.LLJZ().Zk1().getSearchParams());
                pairArr[6] = TuplesKt.to("content_source", "shop");
                pairArr[7] = TuplesKt.to("tab_name", "homepage_featured");
                pairArr[8] = TuplesKt.to("tab_name_second", this.LIZ.LLJZ().Zk1().getTabNameSecond());
                pairArr[9] = TuplesKt.to("source_method", "homepage_featured");
                pairArr[10] = TuplesKt.to("carrier_source", "store_page");
                pairArr[11] = TuplesKt.to("bst_group_type", "product");
                if (this.LIZ.LLJZ().Zk1().isEcShare()) {
                    pair = TuplesKt.to("share_content", this.LIZ.LLJZ().Zk1().getShareContent());
                } else {
                    pair = TuplesKt.to("", "");
                }
                pairArr[12] = pair;
                if (this.LIZ.LLJZ().Zk1().isEcShare()) {
                    pair2 = TuplesKt.to("share_object", this.LIZ.LLJZ().Zk1().getShareObject());
                } else {
                    pair2 = TuplesKt.to("", "");
                }
                pairArr[13] = pair2;
                Map mapPlus = MapsKt__MapsKt.plus(mapLIZLLL, MapsKt__MapsKt.mapOf(pairArr));
                C604700Ngv.LIZJ(this.LIZ.getView(), "a1.b741019.c2429.d3147_i" + item.w, item, mapPlus, this.LIZ.LLJZ());
                ECLogService eCLogService = ECLogService.INSTANCE;
                eCLogService.tag("SHOP").i("[click fulldiscount product]productId:" + item.a);
                eCLogService.tag("SHOP").i("[click fulldiscount product]secShopId:" + shopAggregateParamZk1.getSecShopId());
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
