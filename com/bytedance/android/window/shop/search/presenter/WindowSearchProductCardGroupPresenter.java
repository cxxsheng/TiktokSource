package com.bytedance.android.window.shop.search.presenter;

import X.AbstractC609130No4;
import X.C0NT8;
import X.C599260NVp;
import X.C605950Niw;
import X.InterfaceC608690NnM;
import X.InterfaceC609110No2;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.window.base.common.param.WindowLogPbDTO;
import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ecom.bcm.track.api.extensions.EcomBcmTrackExtKt;
import com.bytedance.android.window.shop.product.utils.WindowBstReport;
import com.bytedance.android.window.shop.search.presenter.WindowSearchProductCardGroupPresenter;
import com.bytedance.android.window.shop.search.router.ECWindowSearchParam;
import com.bytedance.android.window.shop.widget.product.WindowFollowCouponTagView;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.HashMap;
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
public final class WindowSearchProductCardGroupPresenter extends AbstractC609130No4 {
    public final String i;
    public final Lazy j;
    public final C599260NVp k;
    public final C605950Niw l;

    @Override // X.AbstractC609130No4
    public final InterfaceC609110No2 LLJL() {
        return this.l;
    }

    @Override // X.AbstractC609130No4
    public final InterfaceC608690NnM LLJLIL() {
        return this.k;
    }

    public final C0NT8 LLJZ() {
        return (C0NT8) this.j.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0NVp] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Niw] */
    public WindowSearchProductCardGroupPresenter(final Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.i = "metaInfo";
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 834));
        this.k = new InterfaceC608690NnM() { // from class: X.0NVp
            @Override // X.InterfaceC608690NnM
            public final Function1<Integer, Unit> LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC608690NnM
            public final Function3<String, String, Long, Unit> LIZLLL() {
                return null;
            }

            @Override // X.InterfaceC608690NnM
            public final void LJI() {
            }

            @Override // X.InterfaceC608690NnM
            public final C612570Ntc LJFF() {
                return this.LIZ.LLJZ().o;
            }

            @Override // X.InterfaceC608690NnM
            public final C1886380z4z LJII() {
                C1886380z4z.LJII.getClass();
                return C612440NtP.LJ("ec_window_search_product_card");
            }

            @Override // X.InterfaceC608690NnM
            public final String LIZ() {
                String secAuthorId = this.LIZ.LLJZ().Yk1().getSecAuthorId();
                if (secAuthorId == null) {
                    return "";
                }
                return secAuthorId;
            }

            @Override // X.InterfaceC608690NnM
            public final String LIZJ() {
                String authorId = this.LIZ.LLJZ().Yk1().getAuthorId();
                if (authorId == null) {
                    return "";
                }
                return authorId;
            }

            @Override // X.InterfaceC608690NnM
            public final WindowLayoutTypes LJ() {
                WindowLayoutTypes value = this.LIZ.LLJZ().s.getValue();
                if (value == null) {
                    return WindowLayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE;
                }
                return value;
            }

            @Override // X.InterfaceC608690NnM
            public final boolean isClickable() {
                return !this.LIZ.LLJZ().Yk1().isPreview();
            }
        };
        this.l = new InterfaceC609110No2() { // from class: X.0Niw
            @Override // X.InterfaceC609110No2
            public final void LJIIIZ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LIZ(View tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            @Override // X.InterfaceC609110No2
            public final void LIZLLL(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LJFF(WindowFollowCouponTagView tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            @Override // X.InterfaceC609110No2
            public final void LJII(C608970Nno item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LIZJ(WindowV2ProductItemVO item) {
                String str;
                Intrinsics.checkNotNullParameter(item, "item");
                StringBuilder sb = StringBuilderCache.get();
                if (item instanceof C608840Nnb) {
                    str = "a1.b7881.c1215.d4718";
                } else {
                    str = "a1.b7881.c9580.d89587";
                }
                sb.append(str);
                sb.append("_i");
                sb.append(item.y + 1);
                String strRelease = StringBuilderCache.release(sb);
                C0NT8 c0nt8LLJZ = this.LIZ.LLJZ();
                PageFinder pageFinderVia = PageFinder.via(fragment);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                Pair[] pairArr = new Pair[5];
                String authorId = this.LIZ.LLJZ().Yk1().getAuthorId();
                if (authorId == null) {
                    authorId = "";
                }
                pairArr[0] = TuplesKt.to("author_id", authorId);
                pairArr[1] = TuplesKt.to("entrance_location", "store_page_product_card");
                pairArr[2] = TuplesKt.to("enter_from", "store_page_product_card");
                pairArr[3] = TuplesKt.to("store_type", "shop");
                pairArr[4] = TuplesKt.to("product_id", item.a);
                c0nt8LLJZ.doAnyEventActionWithBtm(strRelease, pageFinderVia, "show_store_entrance", MapsKt__MapsKt.mapOf(pairArr), new Pair[0]);
            }

            @Override // X.InterfaceC609110No2
            public final void LJIIIIZZ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
                this.LIZ.LLJZ().doEventAction("click_add_to_cart", C605920Nit.LIZJ(item), TuplesKt.to("ecom_entrance_form", "featured"), TuplesKt.to("temp_id", this.LIZ.LLJZ().Yk1().getTempId()), TuplesKt.to("customer_id", this.LIZ.LLJZ().Yk1().getProductBasicRequestParam().getMaterialId()), TuplesKt.to("page_type", "product_list"), TuplesKt.to("search_params", this.LIZ.LLJZ().Yk1().getSearchParams()), TuplesKt.to("follow_status", String.valueOf(this.LIZ.LLJZ().Yk1().getFollowStatus())), TuplesKt.to("bst_group_type", "product"));
            }

            @Override // X.InterfaceC609110No2
            public final void LJI(WindowV2ProductItemVO item) throws JSONException {
                String imprId;
                String str;
                Intrinsics.checkNotNullParameter(item, "item");
                if (this.LIZ.LLJZ().Yk1().isPreview()) {
                    return;
                }
                if (!this.LIZ.LLJZ().k.contains(item.a)) {
                    StringBuilder sb = StringBuilderCache.get();
                    if (item instanceof C608840Nnb) {
                        str = "a1.b7881.c1215.d7284";
                    } else {
                        str = "a1.b7881.c9580.d5355";
                    }
                    sb.append(str);
                    sb.append("_i");
                    sb.append(item.y + 1);
                    String strRelease = StringBuilderCache.release(sb);
                    View view = this.LIZ.getView();
                    Map eventParams = LJIIJ(item, "show_product");
                    if (eventParams == null) {
                        eventParams = MapsKt__MapsKt.emptyMap();
                    }
                    C0NT8 reporter = this.LIZ.LLJZ();
                    Intrinsics.checkNotNullParameter(eventParams, "eventParams");
                    Intrinsics.checkNotNullParameter(reporter, "reporter");
                    WindowBstReport.LJ(view, strRelease, item, new C608620NnF(eventParams, reporter));
                }
                C0NT8 c0nt8LLJZ = this.LIZ.LLJZ();
                Pair<String, String>[] pairArr = new Pair[9];
                pairArr[0] = TuplesKt.to("log_pb", GsonProtectorUtils.toJson(new Gson(), this.LIZ.LLJZ().b.getLogPb()));
                WindowLogPbDTO logPb = this.LIZ.LLJZ().b.getLogPb();
                if (logPb != null) {
                    imprId = logPb.getImprId();
                } else {
                    imprId = null;
                }
                pairArr[1] = TuplesKt.to("impr_id", imprId);
                pairArr[2] = TuplesKt.to("search_id", this.LIZ.LLJZ().b.getSearchId());
                pairArr[3] = TuplesKt.to("search_result_id", item.a);
                pairArr[4] = TuplesKt.to("search_keyword", this.LIZ.LLJZ().Yk1().getSearchKeyword());
                pairArr[5] = TuplesKt.to("rank", String.valueOf(item.y));
                pairArr[6] = TuplesKt.to("enter_from", "search_window");
                pairArr[7] = TuplesKt.to("is_aladdin", "0");
                pairArr[8] = TuplesKt.to("token_type", "commodity");
                c0nt8LLJZ.doEventAction("search_result_show", pairArr);
                this.LIZ.LLJZ().k.add(item.a);
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x00db A[Catch: all -> 0x012e, TRY_ENTER, TryCatch #0 {all -> 0x012e, blocks: (B:29:0x00db, B:31:0x00e1, B:38:0x0104, B:39:0x0107, B:43:0x011b, B:45:0x0129, B:34:0x00f0, B:36:0x00f6, B:40:0x010c), top: B:69:0x00a1 }] */
            @Override // X.InterfaceC609110No2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJ(com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO r15) {
                /*
                    Method dump skipped, instructions count: 524
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C605950Niw.LJ(com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO):void");
            }

            @Override // X.InterfaceC609110No2
            public final void LIZIZ(WindowV2ProductItemVO item) throws JSONException {
                String str;
                String imprId;
                String string;
                String str2;
                String str3;
                String str4;
                String str5;
                String strLIZ;
                String strOptString;
                String strLJIIIIZZ;
                long type;
                String strLJIIIIZZ2;
                Intrinsics.checkNotNullParameter(item, "item");
                HashMap map = new HashMap();
                String storeSourcePage = this.LIZ.LLJZ().Yk1().getStoreSourcePage();
                if (storeSourcePage == null) {
                    storeSourcePage = "store_page";
                }
                map.put("enter_from_merge", storeSourcePage);
                String storeSourceMethod = this.LIZ.LLJZ().Yk1().getStoreSourceMethod();
                if (storeSourceMethod == null) {
                    storeSourceMethod = "mini_Window";
                }
                map.put("enter_method", storeSourceMethod);
                map.put("data_type", "commerce_data");
                int i = C605960Nix.LIZ;
                C605960Nix.LIZ(item, this.LIZ.getQContext(), map);
                ECWindowSearchParam eCWindowSearchParamYk1 = ((C0NT8) this.LIZ.getQContext().vmOfFragment(C0NT8.class)).Yk1();
                JSONObject jSONObject = new JSONObject();
                String searchId = this.LIZ.LLJZ().b.getSearchId();
                String str6 = "";
                if (searchId == null) {
                    searchId = "";
                }
                jSONObject.put("search_id", searchId);
                jSONObject.put("search_result_id", item.a);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                StringBuilder sb = StringBuilderCache.get();
                if (item instanceof C608840Nnb) {
                    str = "a1.b7881.c1215.d7284";
                } else {
                    str = "a1.b7881.c9580.d5355";
                }
                sb.append(str);
                sb.append("_i");
                sb.append(item.y + 1);
                String strRelease = StringBuilderCache.release(sb);
                Pair<String, String> pairLIZIZ = C605920Nit.LIZIZ(this.LIZ.getView(), strRelease, false);
                C0NT8 c0nt8LLJZ = this.LIZ.LLJZ();
                Pair<String, String>[] pairArr = new Pair[11];
                pairArr[0] = TuplesKt.to("log_pb", GsonProtectorUtils.toJson(new Gson(), this.LIZ.LLJZ().b.getLogPb()));
                WindowLogPbDTO logPb = this.LIZ.LLJZ().b.getLogPb();
                if (logPb != null) {
                    imprId = logPb.getImprId();
                } else {
                    imprId = null;
                }
                pairArr[1] = TuplesKt.to("impr_id", imprId);
                pairArr[2] = TuplesKt.to("search_id", this.LIZ.LLJZ().b.getSearchId());
                pairArr[3] = TuplesKt.to("search_result_id", item.a);
                pairArr[4] = TuplesKt.to("search_keyword", this.LIZ.LLJZ().Yk1().getSearchKeyword());
                pairArr[5] = TuplesKt.to("rank", String.valueOf(item.y));
                pairArr[6] = TuplesKt.to("enter_from", "search_store");
                String str7 = "0";
                pairArr[7] = TuplesKt.to("is_aladdin", "0");
                pairArr[8] = TuplesKt.to("token_type", "commodity");
                pairArr[9] = TuplesKt.to("button_type", "click_info");
                pairArr[10] = pairLIZIZ;
                c0nt8LLJZ.doEventAction("search_result_click", pairArr);
                JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[23];
                jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("product_source_page", eCWindowSearchParamYk1.getEntranceLocation());
                jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("carrier_source", eCWindowSearchParamYk1.getPageName());
                jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("source_method", "search_result");
                Integer followStatus = eCWindowSearchParamYk1.getFollowStatus();
                if (followStatus == null || (string = followStatus.toString()) == null) {
                    string = "";
                }
                jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("follow_status", string);
                jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("price_type", String.valueOf(item.i));
                if (eCWindowSearchParamYk1.getProductBasicRequestParam().isCustom()) {
                    str2 = "featured";
                } else {
                    str2 = "products";
                }
                jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("tab_label", str2);
                String tempId = eCWindowSearchParamYk1.getTempId();
                if (tempId == null) {
                    tempId = "";
                }
                jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("temp_id", tempId);
                String storeSourcePage2 = eCWindowSearchParamYk1.getStoreSourcePage();
                if (storeSourcePage2 == null) {
                    storeSourcePage2 = "";
                }
                jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("store_source_page", storeSourcePage2);
                String storeSourceMethod2 = eCWindowSearchParamYk1.getStoreSourceMethod();
                if (storeSourceMethod2 == null) {
                    storeSourceMethod2 = "";
                }
                jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("store_source_method", storeSourceMethod2);
                String storeGroupType = eCWindowSearchParamYk1.getStoreGroupType();
                if (storeGroupType == null) {
                    storeGroupType = "";
                }
                jSONObjectEnvPairArr[9] = JsonDslUtilKt.objto("store_group_type", storeGroupType);
                jSONObjectEnvPairArr[10] = JsonDslUtilKt.objto("store_type", "window");
                String str8 = item.b;
                if (str8 == null || str8.length() <= 0) {
                    str8 = item.a;
                }
                jSONObjectEnvPairArr[11] = JsonDslUtilKt.objto("promotion_id", str8);
                if (item.LIZLLL() == null) {
                    str3 = "0";
                } else {
                    str3 = ProfileManager.VERSION;
                }
                jSONObjectEnvPairArr[12] = JsonDslUtilKt.objto("is_product_info", str3);
                if (!C337620D5h.LIZJ(item.i)) {
                    str4 = "0";
                } else {
                    str4 = ProfileManager.VERSION;
                }
                jSONObjectEnvPairArr[13] = JsonDslUtilKt.objto("is_price_info", str4);
                if (item.LIZIZ() == null) {
                    str5 = "0";
                } else {
                    str5 = ProfileManager.VERSION;
                }
                jSONObjectEnvPairArr[14] = JsonDslUtilKt.objto("is_recommend_info", str5);
                C604970NhM c604970NhM = item.v;
                if (c604970NhM == null) {
                    strLIZ = "";
                } else {
                    strLIZ = c604970NhM.LIZ();
                }
                jSONObjectEnvPairArr[15] = JsonDslUtilKt.objto("content_form", strLIZ);
                if (eCWindowSearchParamYk1.isStoreHotSearch()) {
                    str7 = ProfileManager.VERSION;
                }
                jSONObjectEnvPairArr[16] = JsonDslUtilKt.objto("is_store_hot_search", str7);
                jSONObjectEnvPairArr[17] = JsonDslUtilKt.objto("content_source", "shop");
                jSONObjectEnvPairArr[18] = JsonDslUtilKt.objto("search_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                jSONObjectEnvPairArr[19] = JsonDslUtilKt.objto("search_keyword", this.LIZ.LLJZ().Yk1().getSearchKeyword());
                jSONObjectEnvPairArr[20] = JsonDslUtilKt.objto("source_page", "store_page");
                jSONObjectEnvPairArr[21] = JsonDslUtilKt.objto("ecom_entrance_form", "search_result");
                jSONObjectEnvPairArr[22] = JsonDslUtilKt.objto("which_account", "");
                JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
                WindowSearchProductCardGroupPresenter windowSearchProductCardGroupPresenter = this.LIZ;
                if (eCWindowSearchParamYk1.getProductBasicRequestParam().isCustom()) {
                    jSONObjectJsonObj.accumulate("customer_id", eCWindowSearchParamYk1.getProductBasicRequestParam().getMaterialId());
                }
                if (eCWindowSearchParamYk1.isEcShare()) {
                    jSONObjectJsonObj.accumulate("share_content", eCWindowSearchParamYk1.getShareContent());
                    jSONObjectJsonObj.accumulate("share_object", eCWindowSearchParamYk1.getShareObject());
                }
                Map<String, String> map2 = item.q;
                if (map2 != null) {
                    for (Map.Entry<String, String> entry : map2.entrySet()) {
                        jSONObjectJsonObj.put(entry.getKey(), entry.getValue());
                    }
                }
                JSONObject jSONObjectLJIJI = C337620D5h.LJIJI((String) windowSearchProductCardGroupPresenter.LLJZ().Yk1().getPassThroughParam("pass_through_api"));
                if (jSONObjectLJIJI != null) {
                    jSONObjectJsonObj.put("ecom_scene_id", jSONObjectLJIJI.optString("ecom_scene_id"));
                }
                C606040Nj5.LIZ(item.a);
                BcmParams bcmParams = new BcmParams();
                bcmParams.put("search_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                bcmParams.put("bst_group_type", "product");
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder(strRelease, Boolean.TRUE);
                btmItemBuilder.withView(this.LIZ.getView());
                EcomBcmTrackExtKt.setUnitEcomTrackParams(btmItemBuilder, bcmParams);
                String strCreateBtmId = btmItemBuilder.createBtmId();
                if (C337620D5h.LIZJ(item.E)) {
                    String str9 = item.E;
                    Intrinsics.checkNotNull(str9);
                    PageFinder pageFinderVia = PageFinder.via(this.LIZ.getView());
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    String strLIZJ = C606020Nj3.LIZJ(BcmParams.Companion.fromMap((Map) item.M.getValue()), pageFinderVia, str9, strRelease);
                    C608480Nn1 c608480Nn1 = C608480Nn1.LJFF;
                    Context context = this.LIZ.getQContext().context();
                    String strValueOf = String.valueOf(eCWindowSearchParamYk1.getFollowStatus());
                    Pair[] pairArr2 = new Pair[2];
                    String authorId = eCWindowSearchParamYk1.getAuthorId();
                    if (authorId == null) {
                        authorId = "";
                    }
                    pairArr2[0] = TuplesKt.to("uid", authorId);
                    pairArr2[1] = TuplesKt.to("product_id", item.a);
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr2);
                    C601050Nb2 c601050Nb2 = item.w;
                    if (c601050Nb2 != null) {
                        strLJIIIIZZ2 = c601050Nb2.LJIIIIZZ();
                    } else {
                        strLJIIIIZZ2 = null;
                    }
                    c608480Nn1.LIZJ(context, strLIZJ, strValueOf, jSONObjectJsonObj, mapMutableMapOf, strLJIIIIZZ2, null, false);
                } else {
                    C608480Nn1 c608480Nn12 = C608480Nn1.LJFF;
                    Context context2 = this.LIZ.getQContext().context();
                    String str10 = item.b;
                    if (str10 == null || str10.length() <= 0) {
                        str10 = item.a;
                    }
                    String pageName = eCWindowSearchParamYk1.getPageName();
                    String str11 = item.f5334m;
                    String authorId2 = eCWindowSearchParamYk1.getAuthorId();
                    if (authorId2 == null) {
                        authorId2 = "";
                    }
                    String secAuthorId = eCWindowSearchParamYk1.getSecAuthorId();
                    if (secAuthorId == null) {
                        secAuthorId = "";
                    }
                    String str12 = item.a;
                    Integer followStatus2 = eCWindowSearchParamYk1.getFollowStatus();
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj);
                    JSONObjectEnvPair[] jSONObjectEnvPairArr2 = new JSONObjectEnvPair[1];
                    JSONObject jSONObjectLJIJI2 = C337620D5h.LJIJI((String) this.LIZ.LLJZ().Yk1().getPassThroughParam("pass_through_api"));
                    if (jSONObjectLJIJI2 == null || (strOptString = jSONObjectLJIJI2.optString("ecom_scene_id")) == null) {
                        strOptString = "";
                    }
                    jSONObjectEnvPairArr2[0] = JsonDslUtilKt.objto("ecom_scene_id", strOptString);
                    JSONObject jSONObjectJsonObj2 = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr2);
                    String str13 = (String) CollectionsKt___CollectionsKt.getOrNull(item.h, 0);
                    C601050Nb2 c601050Nb22 = item.w;
                    if (c601050Nb22 != null) {
                        strLJIIIIZZ = c601050Nb22.LJIIIIZZ();
                    } else {
                        strLJIIIIZZ = null;
                    }
                    Long l = item.c;
                    if (l != null) {
                        type = l.longValue();
                    } else {
                        type = SourceType.UNKNOWN.getType();
                    }
                    Pair[] pairArr3 = new Pair[1];
                    String authorId3 = eCWindowSearchParamYk1.getAuthorId();
                    if (authorId3 == null) {
                        authorId3 = "";
                    }
                    pairArr3[0] = TuplesKt.to("uid", authorId3);
                    c608480Nn12.LIZIZ(context2, str10, pageName, str11, authorId2, secAuthorId, str12, followStatus2, "search_result", null, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, jSONObjectJsonObj2, str13, true, null, strLJIIIIZZ, type, Boolean.FALSE, MapsKt__MapsKt.mutableMapOf(pairArr3), (String) item.C.LIZ(C608240Nmd.LJJ), (String) item.C.LIZ(C608240Nmd.LJJI), null, null, null, null, null);
                }
                View view = this.LIZ.getView();
                Map eventParams = LJIIJ(item, "click_product");
                if (eventParams == null) {
                    eventParams = MapsKt__MapsKt.emptyMap();
                }
                C0NT8 reporter = this.LIZ.LLJZ();
                Intrinsics.checkNotNullParameter(eventParams, "eventParams");
                Intrinsics.checkNotNullParameter(reporter, "reporter");
                WindowBstReport.LIZLLL(view, strCreateBtmId, item, new C608610NnE(eventParams, reporter));
                ECLogService eCLogService = ECLogService.INSTANCE;
                ECLogService.ECLogger eCLoggerTag = eCLogService.tag("WINDOW");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[click search product]productId:");
                sb2.append(item.a);
                eCLoggerTag.i(StringBuilderCache.release(sb2));
                ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("WINDOW");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[click search product]secAuthorId:");
                String secAuthorId2 = eCWindowSearchParamYk1.getSecAuthorId();
                if (secAuthorId2 != null) {
                    str6 = secAuthorId2;
                }
                sb3.append(str6);
                eCLoggerTag2.i(StringBuilderCache.release(sb3));
            }

            public final Map LJIIJ(WindowV2ProductItemVO item, String eventName) throws JSONException {
                Pair pair;
                Pair pair2;
                Pair pair3;
                Pair pair4;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(item, "item");
                boolean zAreEqual = Intrinsics.areEqual(eventName, "click_product");
                String str = ProfileManager.VERSION;
                String str2 = "share_alert";
                String str3 = "a1.b7881.c1215.d7284";
                if (zAreEqual) {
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
                    if (!(item instanceof C608840Nnb)) {
                        str3 = "a1.b7881.c9580.d5355";
                    }
                    sb.append(str3);
                    sb.append("_i");
                    sb.append(item.y + 1);
                    Pair pairLIZIZ = C605920Nit.LIZIZ(this.LIZ.getView(), StringBuilderCache.release(sb), false);
                    Map mapLIZJ = C605920Nit.LIZJ(item);
                    WindowSearchProductCardGroupPresenter windowSearchProductCardGroupPresenter = this.LIZ;
                    Pair[] pairArr = new Pair[17];
                    if (!Intrinsics.areEqual(windowSearchProductCardGroupPresenter.LLJZ().Yk1().getShareContent(), "showcase")) {
                        str2 = "search_result";
                    }
                    pairArr[0] = TuplesKt.to("ecom_entrance_form", str2);
                    String authorId = windowSearchProductCardGroupPresenter.LLJZ().Yk1().getAuthorId();
                    if (authorId == null) {
                        authorId = "";
                    }
                    pairArr[1] = TuplesKt.to("author_id", authorId);
                    pairArr[2] = TuplesKt.to("entrance_location", windowSearchProductCardGroupPresenter.LLJZ().Yk1().getEntranceLocation());
                    pairArr[3] = TuplesKt.to("search_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    if (!windowSearchProductCardGroupPresenter.LLJZ().Yk1().isPreview()) {
                        str = "0";
                    }
                    pairArr[4] = TuplesKt.to("is_enter_preview", str);
                    pairArr[5] = TuplesKt.to("store_source_page", windowSearchProductCardGroupPresenter.LLJZ().Yk1().getStoreSourcePage());
                    pairArr[6] = TuplesKt.to("store_source_method", windowSearchProductCardGroupPresenter.LLJZ().Yk1().getStoreSourceMethod());
                    pairArr[7] = TuplesKt.to("store_group_type", windowSearchProductCardGroupPresenter.LLJZ().Yk1().getStoreGroupType());
                    pairArr[8] = TuplesKt.to("brand_verified", "0");
                    pairArr[9] = TuplesKt.to("content_source", "shop");
                    pairArr[10] = TuplesKt.to("source_page", "store_page");
                    pairArr[11] = TuplesKt.to("store_type", "window");
                    if (windowSearchProductCardGroupPresenter.LLJZ().Yk1().isEcShare()) {
                        pair3 = TuplesKt.to("share_content", windowSearchProductCardGroupPresenter.LLJZ().Yk1().getShareContent());
                    } else {
                        pair3 = TuplesKt.to("", "");
                    }
                    pairArr[12] = pair3;
                    if (windowSearchProductCardGroupPresenter.LLJZ().Yk1().isEcShare()) {
                        pair4 = TuplesKt.to("share_object", windowSearchProductCardGroupPresenter.LLJZ().Yk1().getShareObject());
                    } else {
                        pair4 = TuplesKt.to("", "");
                    }
                    pairArr[13] = pair4;
                    pairArr[14] = pairLIZIZ;
                    pairArr[15] = TuplesKt.to("bst_group_type", "product");
                    pairArr[16] = TuplesKt.to("bst_tag", "bst_tag");
                    mapLIZJ.putAll(MapsKt__MapsKt.mapOf(pairArr));
                    return mapLIZJ;
                }
                if (Intrinsics.areEqual(eventName, "show_product")) {
                    JSONObject jSONObject2 = new JSONObject();
                    String searchId2 = this.LIZ.LLJZ().b.getSearchId();
                    if (searchId2 == null) {
                        searchId2 = "";
                    }
                    jSONObject2.put("search_id", searchId2);
                    jSONObject2.put("search_result_id", item.a);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                    StringBuilder sb2 = StringBuilderCache.get();
                    if (!(item instanceof C608840Nnb)) {
                        str3 = "a1.b7881.c9580.d5355";
                    }
                    sb2.append(str3);
                    sb2.append("_i");
                    sb2.append(item.y + 1);
                    Pair pairLIZIZ2 = C605920Nit.LIZIZ(this.LIZ.getView(), StringBuilderCache.release(sb2), false);
                    Map mapLIZJ2 = C605920Nit.LIZJ(item);
                    WindowSearchProductCardGroupPresenter windowSearchProductCardGroupPresenter2 = this.LIZ;
                    Pair[] pairArr2 = new Pair[17];
                    if (!Intrinsics.areEqual(windowSearchProductCardGroupPresenter2.LLJZ().Yk1().getShareContent(), "showcase")) {
                        str2 = "search_result";
                    }
                    pairArr2[0] = TuplesKt.to("ecom_entrance_form", str2);
                    String authorId2 = windowSearchProductCardGroupPresenter2.LLJZ().Yk1().getAuthorId();
                    if (authorId2 == null) {
                        authorId2 = "";
                    }
                    pairArr2[1] = TuplesKt.to("author_id", authorId2);
                    pairArr2[2] = TuplesKt.to("entrance_location", windowSearchProductCardGroupPresenter2.LLJZ().Yk1().getEntranceLocation());
                    pairArr2[3] = TuplesKt.to("search_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                    if (!windowSearchProductCardGroupPresenter2.LLJZ().Yk1().isPreview()) {
                        str = "0";
                    }
                    pairArr2[4] = TuplesKt.to("is_enter_preview", str);
                    pairArr2[5] = TuplesKt.to("store_source_page", windowSearchProductCardGroupPresenter2.LLJZ().Yk1().getStoreSourcePage());
                    pairArr2[6] = TuplesKt.to("store_source_method", windowSearchProductCardGroupPresenter2.LLJZ().Yk1().getStoreSourceMethod());
                    pairArr2[7] = TuplesKt.to("store_group_type", windowSearchProductCardGroupPresenter2.LLJZ().Yk1().getStoreGroupType());
                    pairArr2[8] = TuplesKt.to("brand_verified", "0");
                    pairArr2[9] = TuplesKt.to("content_source", "shop");
                    pairArr2[10] = TuplesKt.to("source_page", "store_page");
                    pairArr2[11] = TuplesKt.to("store_type", "window");
                    pairArr2[12] = pairLIZIZ2;
                    pairArr2[13] = TuplesKt.to("bst_group_type", "product");
                    pairArr2[14] = TuplesKt.to("bst_tag", "bst_tag");
                    if (windowSearchProductCardGroupPresenter2.LLJZ().Yk1().isEcShare()) {
                        pair = TuplesKt.to("share_content", windowSearchProductCardGroupPresenter2.LLJZ().Yk1().getShareContent());
                    } else {
                        pair = TuplesKt.to("", "");
                    }
                    pairArr2[15] = pair;
                    if (windowSearchProductCardGroupPresenter2.LLJZ().Yk1().isEcShare()) {
                        pair2 = TuplesKt.to("share_object", windowSearchProductCardGroupPresenter2.LLJZ().Yk1().getShareObject());
                    } else {
                        pair2 = TuplesKt.to("", "");
                    }
                    pairArr2[16] = pair2;
                    mapLIZJ2.putAll(MapsKt__MapsKt.mapOf(pairArr2));
                    return mapLIZJ2;
                }
                return null;
            }
        };
    }
}
