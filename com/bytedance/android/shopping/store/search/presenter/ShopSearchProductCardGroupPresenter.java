package com.bytedance.android.shopping.store.search.presenter;

import X.AbstractC605080NhX;
import X.C598380NSf;
import X.C604560Ngh;
import X.C604580Ngj;
import X.InterfaceC605120Nhb;
import X.InterfaceC605310Nhu;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.product.presenter.utils.ECProductCardFunctionUtils;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.search.repository.dto.LogPbDTO;
import com.bytedance.android.shopping.store.search.presenter.ShopSearchProductCardGroupPresenter;
import com.bytedance.android.shopping.store.search.router.ECShopSearchParam;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ShopSearchProductCardGroupPresenter extends AbstractC605080NhX {
    public final Lazy j;
    public final C604560Ngh k;
    public final C604580Ngj l;

    @Override // X.AbstractC605080NhX
    public final InterfaceC605310Nhu LLJLIL() {
        return this.l;
    }

    @Override // X.AbstractC605080NhX
    public final InterfaceC605120Nhb LLJLILLLLZIIL() {
        return this.k;
    }

    public final C598380NSf LLJZ() {
        return (C598380NSf) this.j.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Ngh] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Ngj] */
    public ShopSearchProductCardGroupPresenter(final Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 509));
        this.k = new InterfaceC605120Nhb() { // from class: X.0Ngh
            @Override // X.InterfaceC605120Nhb
            public final Function1<Integer, Unit> LIZIZ() {
                return null;
            }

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
            public final Integer LJIILLIIL() {
                return 1;
            }

            @Override // X.InterfaceC605120Nhb
            public final C605700NiX LJFF() {
                return this.LIZ.LLJZ().o;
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
            public final LayoutTypes LJ() {
                LayoutTypes value = this.LIZ.LLJZ().s.getValue();
                if (value == null) {
                    return LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
                }
                return value;
            }

            @Override // X.InterfaceC605120Nhb
            public final boolean isClickable() {
                return !this.LIZ.LLJZ().Zk1().isPreview();
            }

            @Override // X.InterfaceC605120Nhb
            public final C1886380z4z LJIILJJIL(Integer num) {
                C1886380z4z.LJII.getClass();
                return C612440NtP.LIZLLL("ec_shop_search_product_card");
            }
        };
        this.l = new InterfaceC605310Nhu() { // from class: X.0Ngj
            @Override // X.InterfaceC605310Nhu
            public final void LIZIZ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LIZ(View tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LIZJ(StoreV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC605310Nhu
            public final void LIZLLL(StoreV2ProductItemVO item) {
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
            public final void LJ(StoreV2ProductItemVO item) throws JSONException {
                String str;
                String imprId;
                Intrinsics.checkNotNullParameter(item, "item");
                if (this.LIZ.LLJZ().k.contains(item.a)) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                if (item instanceof C598300NRx) {
                    str = "a1.b7881.c1215.d7284";
                } else {
                    str = "a1.b7881.c9580.d5355";
                }
                sb.append(str);
                sb.append("_i");
                sb.append(item.w + 1);
                C604700Ngv.LIZLLL(this.LIZ.getView(), StringBuilderCache.release(sb), item, LJIIJ(item), this.LIZ.LLJZ());
                C598380NSf c598380NSfLLJZ = this.LIZ.LLJZ();
                Pair<String, String>[] pairArr = new Pair[9];
                pairArr[0] = TuplesKt.to("log_pb", GsonProtectorUtils.toJson(new Gson(), this.LIZ.LLJZ().b.getLogPb()));
                LogPbDTO logPb = this.LIZ.LLJZ().b.getLogPb();
                if (logPb != null) {
                    imprId = logPb.getImprId();
                } else {
                    imprId = null;
                }
                pairArr[1] = TuplesKt.to("impr_id", imprId);
                pairArr[2] = TuplesKt.to("search_id", this.LIZ.LLJZ().b.getSearchId());
                pairArr[3] = TuplesKt.to("search_result_id", item.a);
                pairArr[4] = TuplesKt.to("search_keyword", this.LIZ.LLJZ().Zk1().getSearchKeyword());
                pairArr[5] = TuplesKt.to("rank", String.valueOf(item.w));
                pairArr[6] = TuplesKt.to("enter_from", "search_store");
                pairArr[7] = TuplesKt.to("is_aladdin", "0");
                pairArr[8] = TuplesKt.to("token_type", "commodity");
                c598380NSfLLJZ.doEventAction("search_result_show", pairArr);
                this.LIZ.LLJZ().k.add(item.a);
            }

            public final Map<String, String> LJIIJ(StoreV2ProductItemVO item) throws JSONException {
                String str;
                String str2;
                String str3;
                String str4;
                Pair pair;
                Pair pair2;
                Intrinsics.checkNotNullParameter(item, "item");
                ECShopSearchParam eCShopSearchParamZk1 = ((C598380NSf) this.LIZ.getQContext().vmOfFragment(C598380NSf.class)).Zk1();
                StringBuilder sb = StringBuilderCache.get();
                if (item instanceof C598300NRx) {
                    str = "a1.b7881.c1215.d7284";
                } else {
                    str = "a1.b7881.c9580.d5355";
                }
                sb.append(str);
                sb.append("_i");
                sb.append(item.w + 1);
                Pair pairLIZIZ = C604860NhB.LIZIZ(this.LIZ.getView(), StringBuilderCache.release(sb));
                boolean zLIZJ = C337620D5h.LIZJ(this.LIZ.LLJZ().Zk1().getTabNameSecond());
                if (item instanceof C598300NRx) {
                    str2 = "search_result_102";
                } else {
                    str2 = "search_result_101";
                }
                String str5 = "products";
                if (!Intrinsics.areEqual(this.LIZ.LLJZ().Zk1().getTabName(), "products")) {
                    if (zLIZJ) {
                        str5 = "homepage_featured";
                    } else {
                        str5 = "search_result";
                    }
                }
                Map<String, String> mapLIZLLL = C604860NhB.LIZLLL(item);
                ShopSearchProductCardGroupPresenter shopSearchProductCardGroupPresenter = this.LIZ;
                Pair[] pairArr = new Pair[26];
                pairArr[0] = TuplesKt.to("tab_name", str5);
                pairArr[1] = TuplesKt.to("ecom_entrance_form", str5);
                String tabNameSecond = shopSearchProductCardGroupPresenter.LLJZ().Zk1().getTabNameSecond();
                if (tabNameSecond == null) {
                    tabNameSecond = str2;
                }
                pairArr[2] = TuplesKt.to("tab_name_second", tabNameSecond);
                String tabNameSecond2 = shopSearchProductCardGroupPresenter.LLJZ().Zk1().getTabNameSecond();
                if (tabNameSecond2 != null) {
                    str2 = tabNameSecond2;
                }
                pairArr[3] = TuplesKt.to("ecom_entrance_form_second", str2);
                pairArr[4] = TuplesKt.to("shop_id", shopSearchProductCardGroupPresenter.LLJZ().Zk1().getShopId());
                pairArr[5] = TuplesKt.to("follow_status", String.valueOf(shopSearchProductCardGroupPresenter.LLJZ().Zk1().getFollowStatus()));
                pairArr[6] = TuplesKt.to("entrance_info", shopSearchProductCardGroupPresenter.LLJZ().Zk1().getEntranceInfo());
                pairArr[7] = TuplesKt.to("author_id", eCShopSearchParamZk1.getAuthorId());
                pairArr[8] = TuplesKt.to("entrance_location", eCShopSearchParamZk1.getEntranceLocation());
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("search_id", shopSearchProductCardGroupPresenter.LLJZ().b.getSearchId());
                jSONObject.put("search_result_id", item.a);
                pairArr[9] = TuplesKt.to("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                if (!eCShopSearchParamZk1.isPreview()) {
                    str3 = "0";
                } else {
                    str3 = ProfileManager.VERSION;
                }
                pairArr[10] = TuplesKt.to("is_enter_preview", str3);
                pairArr[11] = TuplesKt.to("store_source_page", eCShopSearchParamZk1.getStoreSourcePage());
                pairArr[12] = TuplesKt.to("store_source_method", eCShopSearchParamZk1.getStoreSourceMethod());
                pairArr[13] = TuplesKt.to("store_group_type", eCShopSearchParamZk1.getStoreGroupType());
                pairArr[14] = TuplesKt.to("brand_verified", "0");
                pairArr[15] = TuplesKt.to("content_source", "shop");
                pairArr[16] = TuplesKt.to("source_page", "store_page");
                pairArr[17] = TuplesKt.to("store_type", "shop");
                pairArr[18] = TuplesKt.to("temp_id", shopSearchProductCardGroupPresenter.LLJZ().Zk1().getTempId());
                LayoutTypes value = shopSearchProductCardGroupPresenter.LLJZ().s.getValue();
                if (value != null && C604590Ngk.LIZ[value.ordinal()] == 1) {
                    str4 = "single_product";
                } else {
                    str4 = "double_product";
                }
                pairArr[19] = TuplesKt.to("product_form", str4);
                pairArr[20] = TuplesKt.to("page_name", shopSearchProductCardGroupPresenter.LLJZ().Zk1().getPageName());
                if (shopSearchProductCardGroupPresenter.LLJZ().Zk1().isEcShare()) {
                    pair = TuplesKt.to("share_content", shopSearchProductCardGroupPresenter.LLJZ().Zk1().getShareContent());
                } else {
                    pair = TuplesKt.to("", "");
                }
                pairArr[21] = pair;
                if (shopSearchProductCardGroupPresenter.LLJZ().Zk1().isEcShare()) {
                    pair2 = TuplesKt.to("share_object", shopSearchProductCardGroupPresenter.LLJZ().Zk1().getShareObject());
                } else {
                    pair2 = TuplesKt.to("", "");
                }
                pairArr[22] = pair2;
                pairArr[23] = pairLIZIZ;
                pairArr[24] = TuplesKt.to("bst_group_type", "product");
                pairArr[25] = TuplesKt.to("bst_tag", "bst_tag");
                mapLIZLLL.putAll(MapsKt__MapsKt.mapOf(pairArr));
                return mapLIZLLL;
            }

            @Override // X.InterfaceC605310Nhu
            public final void LJIIIIZZ(StoreV2ProductItemVO item) throws JSONException {
                String str;
                String imprId;
                String str2;
                String string;
                String strLJIIIIZZ;
                String str3;
                String str4;
                String str5;
                String strLJ;
                String str6;
                String strOptString;
                long type;
                IAdapterService iAdapterService;
                IVideoFloatWindowAdapter liveWindowService;
                Intrinsics.checkNotNullParameter(item, "item");
                HashMap map = new HashMap();
                String storeSourcePage = this.LIZ.LLJZ().Zk1().getStoreSourcePage();
                if (storeSourcePage == null) {
                    storeSourcePage = "store_page";
                }
                map.put("enter_from_merge", storeSourcePage);
                String storeSourceMethod = this.LIZ.LLJZ().Zk1().getStoreSourceMethod();
                if (storeSourceMethod == null) {
                    storeSourceMethod = "mini_Window";
                }
                map.put("enter_method", storeSourceMethod);
                map.put("data_type", "commerce_data");
                int i = ECProductCardFunctionUtils.LIZ;
                ECProductCardFunctionUtils.LIZIZ(item, this.LIZ.getQContext(), map);
                ECShopSearchParam eCShopSearchParamZk1 = ((C598380NSf) this.LIZ.getQContext().vmOfFragment(C598380NSf.class)).Zk1();
                JSONObject jSONObject = new JSONObject();
                String searchId = this.LIZ.LLJZ().b.getSearchId();
                if (searchId == null) {
                    searchId = "";
                }
                jSONObject.put("search_id", searchId);
                jSONObject.put("search_result_id", item.a);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                StringBuilder sb = StringBuilderCache.get();
                boolean z = item instanceof C598300NRx;
                if (z) {
                    str = "a1.b7881.c1215.d7284";
                } else {
                    str = "a1.b7881.c9580.d5355";
                }
                sb.append(str);
                sb.append("_i");
                sb.append(item.w + 1);
                String strRelease = StringBuilderCache.release(sb);
                Pair<String, String> pairLIZIZ = C604860NhB.LIZIZ(this.LIZ.getView(), strRelease);
                C604700Ngv.LIZJ(this.LIZ.getView(), strRelease, item, LJIIJ(item), this.LIZ.LLJZ());
                C598380NSf c598380NSfLLJZ = this.LIZ.LLJZ();
                Pair<String, String>[] pairArr = new Pair[11];
                pairArr[0] = TuplesKt.to("log_pb", GsonProtectorUtils.toJson(new Gson(), this.LIZ.LLJZ().b.getLogPb()));
                LogPbDTO logPb = this.LIZ.LLJZ().b.getLogPb();
                String strLJIIIIZZ2 = null;
                if (logPb != null) {
                    imprId = logPb.getImprId();
                } else {
                    imprId = null;
                }
                pairArr[1] = TuplesKt.to("impr_id", imprId);
                pairArr[2] = TuplesKt.to("search_id", this.LIZ.LLJZ().b.getSearchId());
                pairArr[3] = TuplesKt.to("search_result_id", item.a);
                pairArr[4] = TuplesKt.to("search_keyword", this.LIZ.LLJZ().Zk1().getSearchKeyword());
                pairArr[5] = TuplesKt.to("rank", String.valueOf(item.w));
                pairArr[6] = TuplesKt.to("enter_from", "search_store");
                pairArr[7] = TuplesKt.to("is_aladdin", "0");
                pairArr[8] = TuplesKt.to("token_type", "commodity");
                pairArr[9] = TuplesKt.to("button_type", "click_info");
                pairArr[10] = pairLIZIZ;
                c598380NSfLLJZ.doEventAction("search_result_click", pairArr);
                if (C337620D5h.LIZJ(item.l) && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
                    liveWindowService.stopShowFloat();
                }
                C0D5A.LIZ(item.a);
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(fragment);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                BcmParams bcmParams = new BcmParams();
                bcmParams.put("search_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                bcmParams.put("bst_group_type", "product");
                String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(strRelease, pageFinderVia, bcmParams);
                if (z) {
                    str2 = "search_result_102";
                } else {
                    str2 = "search_result_101";
                }
                String str7 = "products";
                if (!Intrinsics.areEqual(eCShopSearchParamZk1.getTabName(), "products")) {
                    if (C337620D5h.LIZJ(eCShopSearchParamZk1.getTabNameSecond())) {
                        str7 = "homepage_featured";
                    } else {
                        str7 = "product_card";
                    }
                }
                JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[24];
                jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("product_source_page", eCShopSearchParamZk1.getEntranceLocation());
                jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("source_method", str7);
                String tabNameSecond = eCShopSearchParamZk1.getTabNameSecond();
                if (tabNameSecond != null) {
                    str2 = tabNameSecond;
                }
                jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("source_method_second", str2);
                String tabLabel = eCShopSearchParamZk1.getTabLabel();
                if (tabLabel == null) {
                    tabLabel = "";
                }
                jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("tab_label", tabLabel);
                jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("page_name", eCShopSearchParamZk1.getPageName());
                jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("price_type", String.valueOf(item.h));
                Integer followStatus = eCShopSearchParamZk1.getFollowStatus();
                if (followStatus == null || (string = followStatus.toString()) == null) {
                    string = "";
                }
                jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("follow_status", string);
                String tempId = eCShopSearchParamZk1.getTempId();
                if (tempId == null) {
                    tempId = "";
                }
                jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("temp_id", tempId);
                jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("store_type", "shop");
                String storeSourcePage2 = eCShopSearchParamZk1.getStoreSourcePage();
                if (storeSourcePage2 == null) {
                    storeSourcePage2 = "";
                }
                jSONObjectEnvPairArr[9] = JsonDslUtilKt.objto("store_source_page", storeSourcePage2);
                String storeSourceMethod2 = eCShopSearchParamZk1.getStoreSourceMethod();
                if (storeSourceMethod2 == null) {
                    storeSourceMethod2 = "";
                }
                jSONObjectEnvPairArr[10] = JsonDslUtilKt.objto("store_source_method", storeSourceMethod2);
                String storeGroupType = eCShopSearchParamZk1.getStoreGroupType();
                if (storeGroupType == null) {
                    storeGroupType = "";
                }
                jSONObjectEnvPairArr[11] = JsonDslUtilKt.objto("store_group_type", storeGroupType);
                C600670NaQ c600670NaQ = item.v;
                if (c600670NaQ != null) {
                    strLJIIIIZZ = c600670NaQ.LJIIIIZZ();
                } else {
                    strLJIIIIZZ = null;
                }
                jSONObjectEnvPairArr[12] = JsonDslUtilKt.objto("room_id", String.valueOf(strLJIIIIZZ));
                List<ECRitTag> listLIZJ = item.LIZJ();
                String str8 = ProfileManager.VERSION;
                if (listLIZJ == null) {
                    str3 = "0";
                } else {
                    str3 = ProfileManager.VERSION;
                }
                jSONObjectEnvPairArr[13] = JsonDslUtilKt.objto("is_product_info", str3);
                if (!C337620D5h.LIZJ(item.h)) {
                    str4 = "0";
                } else {
                    str4 = ProfileManager.VERSION;
                }
                jSONObjectEnvPairArr[14] = JsonDslUtilKt.objto("is_price_info", str4);
                if (item.LIZIZ() == null) {
                    str5 = "0";
                } else {
                    str5 = ProfileManager.VERSION;
                }
                jSONObjectEnvPairArr[15] = JsonDslUtilKt.objto("is_recommend_info", str5);
                if (!eCShopSearchParamZk1.isStoreHotSearch()) {
                    str8 = "0";
                }
                jSONObjectEnvPairArr[16] = JsonDslUtilKt.objto("is_store_hot_search", str8);
                C604960NhL c604960NhL = item.f5328t;
                if (c604960NhL == null) {
                    strLJ = "";
                } else {
                    strLJ = c604960NhL.LJ();
                }
                jSONObjectEnvPairArr[17] = JsonDslUtilKt.objto("content_form", strLJ);
                jSONObjectEnvPairArr[18] = JsonDslUtilKt.objto("content_source", "shop");
                jSONObjectEnvPairArr[19] = JsonDslUtilKt.objto("product_ratio", item.LIZ());
                jSONObjectEnvPairArr[20] = JsonDslUtilKt.objto("search_keyword", this.LIZ.LLJZ().Zk1().getSearchKeyword());
                LayoutTypes value = this.LIZ.LLJZ().s.getValue();
                if (value != null && C604590Ngk.LIZ[value.ordinal()] == 1) {
                    str6 = "single_product";
                } else {
                    str6 = "double_product";
                }
                jSONObjectEnvPairArr[21] = JsonDslUtilKt.objto("product_form", str6);
                jSONObjectEnvPairArr[22] = JsonDslUtilKt.objto("source_page", "store_page");
                jSONObjectEnvPairArr[23] = JsonDslUtilKt.objto("ecom_entrance_form", "search_result");
                JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
                ShopSearchProductCardGroupPresenter shopSearchProductCardGroupPresenter = this.LIZ;
                if (eCShopSearchParamZk1.getProductBasicRequestParam().isCustom()) {
                    jSONObjectJsonObj.accumulate("customer_id", eCShopSearchParamZk1.getProductBasicRequestParam().getMaterialId());
                }
                if (eCShopSearchParamZk1.isEcShare()) {
                    jSONObjectJsonObj.accumulate("share_content", eCShopSearchParamZk1.getShareContent());
                    jSONObjectJsonObj.accumulate("share_object", eCShopSearchParamZk1.getShareObject());
                }
                Map<String, String> map2 = item.o;
                if (map2 != null) {
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        jSONObjectJsonObj.put(entry.getKey(), entry.getValue());
                    }
                }
                JSONObject jSONObjectLJIJI = C337620D5h.LJIJI((String) shopSearchProductCardGroupPresenter.LLJZ().Zk1().getPassThroughParam("pass_through_api"));
                if (jSONObjectLJIJI != null) {
                    jSONObjectJsonObj.put("ecom_scene_id", jSONObjectLJIJI.optString("ecom_scene_id"));
                }
                StringExtensionsKt.putJSONString(jSONObjectJsonObj, shopSearchProductCardGroupPresenter.LLJZ().Zk1().getEntranceInfo());
                JSONObject jSONObject2 = new JSONObject();
                String searchId2 = shopSearchProductCardGroupPresenter.LLJZ().b.getSearchId();
                if (searchId2 == null) {
                    searchId2 = "";
                }
                jSONObject2.put("search_id", searchId2);
                jSONObject2.put("search_result_id", item.a);
                jSONObjectJsonObj.put("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                if (C337620D5h.LIZJ(item.D)) {
                    String strLIZIZ = C605970Niy.LIZIZ(item.D, strCreateJumpSourceBtmToken);
                    if (strLIZIZ == null) {
                        return;
                    }
                    C602620NdZ c602620NdZ = C602620NdZ.LIZJ;
                    Context context = this.LIZ.getQContext().context();
                    String strValueOf = String.valueOf(eCShopSearchParamZk1.getFollowStatus());
                    Map<String, Object> mapYk1 = this.LIZ.LLJZ().Yk1();
                    mapYk1.put("uid", eCShopSearchParamZk1.getAuthorId());
                    mapYk1.put("product_id", item.a);
                    c602620NdZ.LIZIZ(context, strLIZIZ, strValueOf, jSONObjectJsonObj, mapYk1, null, null, false);
                } else {
                    C602620NdZ c602620NdZ2 = C602620NdZ.LIZJ;
                    Context context2 = this.LIZ.getQContext().context();
                    String str9 = item.b;
                    if (str9 == null || str9.length() <= 0) {
                        str9 = item.a;
                    }
                    String str10 = item.l;
                    String authorId = this.LIZ.LLJZ().Zk1().getAuthorId();
                    String secAuthorId = this.LIZ.LLJZ().Zk1().getSecAuthorId();
                    String str11 = item.a;
                    Integer followStatus2 = eCShopSearchParamZk1.getFollowStatus();
                    String str12 = item.b;
                    if (str12 == null) {
                        str12 = "";
                    }
                    jSONObjectJsonObj.put("promotion_id", str12);
                    jSONObjectJsonObj.put("carrier_source", "search_store");
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj);
                    JSONObjectEnvPair[] jSONObjectEnvPairArr2 = new JSONObjectEnvPair[1];
                    JSONObject jSONObjectLJIJI2 = C337620D5h.LJIJI((String) this.LIZ.LLJZ().Zk1().getPassThroughParam("pass_through_api"));
                    if (jSONObjectLJIJI2 == null || (strOptString = jSONObjectLJIJI2.optString("ecom_scene_id")) == null) {
                        strOptString = "";
                    }
                    jSONObjectEnvPairArr2[0] = JsonDslUtilKt.objto("ecom_scene_id", strOptString);
                    JSONObject jSONObjectJsonObj2 = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr2);
                    String str13 = (String) CollectionsKt___CollectionsKt.getOrNull(item.f, 0);
                    C600670NaQ c600670NaQ2 = item.v;
                    if (c600670NaQ2 != null) {
                        strLJIIIIZZ2 = c600670NaQ2.LJIIIIZZ();
                    }
                    Long l = item.c;
                    if (l != null) {
                        type = l.longValue();
                    } else {
                        type = SourceType.UNKNOWN.getType();
                    }
                    Map<String, Object> mapYk12 = this.LIZ.LLJZ().Yk1();
                    mapYk12.put("uid", eCShopSearchParamZk1.getAuthorId());
                    c602620NdZ2.LIZ(context2, str9, "store_page", str10, authorId, secAuthorId, str11, followStatus2, "search_result", null, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, jSONObjectJsonObj2, str13, true, null, strLJIIIIZZ2, type, Boolean.FALSE, mapYk12, null, null, null, null, null, strCreateJumpSourceBtmToken, null);
                }
                ECLogService eCLogService = ECLogService.INSTANCE;
                eCLogService.tag("SHOP").i("[click search product]productId:" + item.a);
                eCLogService.tag("SHOP").i("[click search product]secShopId:" + eCShopSearchParamZk1.getSecShopId());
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
