package com.bytedance.android.window.shop.product.presenter.hotsale;

import X.AbstractC609130No4;
import X.C06TT;
import X.C337620D5h;
import X.C601050Nb2;
import X.C604970NhM;
import X.C605920Nit;
import X.C605960Nix;
import X.C606020Nj3;
import X.C606040Nj5;
import X.C608240Nmd;
import X.C608470Nn0;
import X.C608480Nn1;
import X.C608520Nn5;
import X.C608610NnE;
import X.C608620NnF;
import X.C608860Nnd;
import X.C608970Nno;
import X.InterfaceC608690NnM;
import X.InterfaceC609110No2;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.ECUrlBuilder;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.response.anchorv3.SourceType;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.window.base.common.datachannel.ECWindowProductForm;
import com.bytedance.android.ec.window.base.product.holder.WindowLayoutTypes;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.window.shop.home.ECWindowParam;
import com.bytedance.android.window.shop.home.tab.BaseTabViewModel;
import com.bytedance.android.window.shop.home.tab.WindowTabEventReporter;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.android.window.shop.product.utils.WindowBstReport;
import com.bytedance.android.window.shop.router.WindowEntranceInfoExtKt;
import com.bytedance.android.window.shop.router.WindowEntranceInfoScene;
import com.bytedance.android.window.shop.widget.product.WindowFollowCouponTagView;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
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
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS471S0000000_7;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECWindowHotSaleProductGroupPresenter extends AbstractC609130No4 {
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final C608520Nn5 l;

    /* renamed from: m, reason: collision with root package name */
    public final ECWindowHotSaleProductGroupPresenter$behavior$1 f7352m;
    public final Function1<Integer, Unit> n;
    public final Function3<String, String, Long, Unit> o;

    @Override // X.AbstractC609130No4
    public final InterfaceC609110No2 LLJL() {
        return this.f7352m;
    }

    @Override // X.AbstractC609130No4
    public final InterfaceC608690NnM LLJLIL() {
        return this.l;
    }

    public final ECWindowViewModel LLJZ() {
        return (ECWindowViewModel) this.i.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Nn5] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.bytedance.android.window.shop.product.presenter.hotsale.ECWindowHotSaleProductGroupPresenter$behavior$1] */
    public ECWindowHotSaleProductGroupPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 809));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 808));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 807));
        this.l = new InterfaceC608690NnM() { // from class: X.0Nn5
            @Override // X.InterfaceC608690NnM
            public final void LJI() {
            }

            @Override // X.InterfaceC608690NnM
            public final boolean isClickable() {
                return true;
            }

            @Override // X.InterfaceC608690NnM
            public final WindowLayoutTypes LJ() {
                return WindowLayoutTypes.RECYCLER_VIEW_ITEM_SINGLE;
            }

            @Override // X.InterfaceC608690NnM
            public final Function1<Integer, Unit> LIZIZ() {
                return this.LIZ.n;
            }

            @Override // X.InterfaceC608690NnM
            public final Function3<String, String, Long, Unit> LIZLLL() {
                return this.LIZ.o;
            }

            @Override // X.InterfaceC608690NnM
            public final String LIZ() {
                return this.LIZ.LLJZ().i.getSecAuthorId();
            }

            @Override // X.InterfaceC608690NnM
            public final String LIZJ() {
                return this.LIZ.LLJZ().i.getAuthorId();
            }

            @Override // X.InterfaceC608690NnM
            public final C612570Ntc LJFF() {
                return this.LIZ.LLJZ().s;
            }

            @Override // X.InterfaceC608690NnM
            public final C1886380z4z LJII() {
                C1886380z4z.LJII.getClass();
                return C612440NtP.LJ("ec_window_hotsale_product_card");
            }
        };
        this.f7352m = new InterfaceC609110No2() { // from class: com.bytedance.android.window.shop.product.presenter.hotsale.ECWindowHotSaleProductGroupPresenter$behavior$1
            @Override // X.InterfaceC609110No2
            public final void LIZ(View tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            @Override // X.InterfaceC609110No2
            public final void LJ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LJFF(WindowFollowCouponTagView tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
            }

            @Override // X.InterfaceC609110No2
            public final void LJIIIZ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }

            @Override // X.InterfaceC609110No2
            public final void LIZJ(WindowV2ProductItemVO item) {
                Intrinsics.checkNotNullParameter(item, "item");
                ((BaseTabViewModel) this.LIZ.j.getValue()).bl1(new ALambdaS539S0200000_14(this.LIZ, item, 141));
            }

            @Override // X.InterfaceC609110No2
            public final void LIZIZ(WindowV2ProductItemVO item) throws JSONException {
                Intrinsics.checkNotNullParameter(item, "item");
                if (C06TT.LIZ(item.a.hashCode())) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("c3406.d8964_i");
                sb.append(item.C.LIZ(C608240Nmd.LJJIII));
                this.LIZ.LLJZIJLIL(item, WindowTabEventReporter.HotSaleProductClickArea.OTHER, StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC609110No2
            public final void LIZLLL(WindowV2ProductItemVO item) throws JSONException {
                Intrinsics.checkNotNullParameter(item, "item");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("c3406.d09577_i");
                sb.append(item.C.LIZ(C608240Nmd.LJJIII));
                this.LIZ.LLJZIJLIL(item, WindowTabEventReporter.HotSaleProductClickArea.BUY, StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC609110No2
            public final void LJI(WindowV2ProductItemVO item) throws JSONException {
                Intrinsics.checkNotNullParameter(item, "item");
                ECWindowParam eCWindowParam = this.LIZ.LLJZ().i;
                ECWindowProductForm eCWindowProductForm = ECWindowProductForm.SINGLE_PRODUCT;
                QContext qContext = this.LIZ.getQContext();
                FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
                if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                    fragmentActivityFindFragmentActivity = qContext.activity();
                }
                Map mapLIZ = WindowTabEventReporter.LIZ(item, eCWindowParam, eCWindowProductForm, fragmentActivityFindFragmentActivity, "live_top_101");
                Map<String, String> map = item.q;
                if (map != null) {
                    mapLIZ.putAll(map);
                }
                mapLIZ.put("bst_group_type", "product");
                mapLIZ.put("bst_tag", "bst_tag");
                View view = this.LIZ.getView();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("c3406.d8964_i");
                sb.append(item.C.LIZ(C608240Nmd.LJJIII));
                String strRelease = StringBuilderCache.release(sb);
                ECWindowViewModel reporter = this.LIZ.LLJZ();
                Intrinsics.checkNotNullParameter(reporter, "reporter");
                WindowBstReport.LJ(view, strRelease, item, new C608620NnF(mapLIZ, reporter));
                if (!((BaseTabViewModel) this.LIZ.j.getValue()).cl1(C608240Nmd.LJIIIZ, item.a)) {
                    return;
                }
                ((BaseTabViewModel) this.LIZ.j.getValue()).bl1(AFLambdaS311S0000000_14.get$arr$(490));
            }

            @Override // X.InterfaceC609110No2
            public final void LJII(C608970Nno item) throws JSONException {
                Intrinsics.checkNotNullParameter(item, "item");
                ECWindowHotSaleProductGroupPresenter eCWindowHotSaleProductGroupPresenter = this.LIZ;
                eCWindowHotSaleProductGroupPresenter.getClass();
                C608860Nnd c608860Nnd = item.S;
                Long lValueOf = null;
                if (c608860Nnd != null) {
                    lValueOf = Long.valueOf(c608860Nnd.b);
                }
                long jLJII = C337620D5h.LJII(lValueOf);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("c3406.d65850_i");
                sb.append(item.C.LIZ(C608240Nmd.LJJIII));
                String strRelease = StringBuilderCache.release(sb);
                ECUrlBuilder eCUrlBuilder = new ECUrlBuilder("sslocal://goods/window/innerflow");
                eCUrlBuilder.addNotNullParam("author_id", eCWindowHotSaleProductGroupPresenter.LLJZ().i.getAuthorId());
                eCUrlBuilder.addNotNullParam("uid", eCWindowHotSaleProductGroupPresenter.LLJZ().i.getAuthorId());
                eCUrlBuilder.addNotNullParam("sec_uid", eCWindowHotSaleProductGroupPresenter.LLJZ().i.getSecAuthorId());
                eCUrlBuilder.addNotNullParam("enter_from", eCWindowHotSaleProductGroupPresenter.LLJZ().i.getEnterFrom());
                eCUrlBuilder.addNotNullParam("enter_method", eCWindowHotSaleProductGroupPresenter.LLJZ().i.getEnterMethod());
                eCUrlBuilder.addNotNullParam("which_account", eCWindowHotSaleProductGroupPresenter.LLJZ().i.getWhichAccount());
                eCUrlBuilder.addNotNullParam("search_hint", PluginResourcesKt.pluginResources(eCWindowHotSaleProductGroupPresenter.getQContext().context()).getString(R.string.__res_0x7f1118fe));
                eCUrlBuilder.addNotNullParam("product_source_page", eCWindowHotSaleProductGroupPresenter.LLJZ().i.getEntranceLocation());
                eCUrlBuilder.addNotNullParam("store_source_page", eCWindowHotSaleProductGroupPresenter.LLJZ().i.getStoreSourcePage());
                eCUrlBuilder.addNotNullParam("store_source_method", eCWindowHotSaleProductGroupPresenter.LLJZ().i.getStoreSourceMethod());
                eCUrlBuilder.addNotNullParam("store_group_type", eCWindowHotSaleProductGroupPresenter.LLJZ().i.getStoreGroupType());
                eCUrlBuilder.addNotNullParam("search_params", eCWindowHotSaleProductGroupPresenter.LLJZ().i.getSearchParams());
                eCUrlBuilder.addNotNullParam("entrance_location", eCWindowHotSaleProductGroupPresenter.LLJZ().i.getEntranceLocation());
                eCUrlBuilder.addNotNullParam("tmp_id", eCWindowHotSaleProductGroupPresenter.LLJZ().i.getTempId());
                eCUrlBuilder.addNotNullParam("inner_flow_type", "5");
                eCUrlBuilder.addNotNullParam("custom_ids", String.valueOf(jLJII));
                eCUrlBuilder.addNotNullParam("pass_through_api", (String) eCWindowHotSaleProductGroupPresenter.LLJZ().i.getPassThroughParam("pass_through_api"));
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(eCWindowHotSaleProductGroupPresenter.getView());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                eCUrlBuilder.addNotNullParam("source_btm_token", btmSDK.createJumpSourceBtmToken(strRelease, pageFinderVia, C606020Nj3.LIZ(item, eCWindowHotSaleProductGroupPresenter.LLJZ().i.getAuthorId())));
                eCWindowHotSaleProductGroupPresenter.LLJZ().N.LIZJ();
                ECRouterService.INSTANCE.openSchema(eCWindowHotSaleProductGroupPresenter.getQContext().context(), eCUrlBuilder.build());
                ECWindowParam eCWindowParam = eCWindowHotSaleProductGroupPresenter.LLJZ().i;
                ECWindowProductForm eCWindowProductForm = ECWindowProductForm.SINGLE_PRODUCT;
                QContext qContext = eCWindowHotSaleProductGroupPresenter.getQContext();
                FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
                if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
                    fragmentActivityFindFragmentActivity = qContext.activity();
                }
                Map<String, String> mapLIZ = WindowTabEventReporter.LIZ(item, eCWindowParam, eCWindowProductForm, fragmentActivityFindFragmentActivity, "live_top_101");
                Map<String, String> map = item.q;
                if (map != null) {
                    mapLIZ.putAll(map);
                }
                mapLIZ.put("click_area", String.valueOf(WindowTabEventReporter.HotSaleProductClickArea.WATCH_PLAY_BACK.getPosition()));
                eCWindowHotSaleProductGroupPresenter.LLJZ().doEventAction("click_product", mapLIZ, new Pair[0]);
            }

            @Override // X.InterfaceC609110No2
            public final void LJIIIIZZ(WindowV2ProductItemVO item) throws JSONException {
                Intrinsics.checkNotNullParameter(item, "item");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("c3406.d18983_i");
                sb.append(item.C.LIZ(C608240Nmd.LJJIII));
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder(StringBuilderCache.release(sb), Boolean.FALSE);
                btmItemBuilder.withBtmPage(this.LIZ.k.getValue());
                String strCreateBtmId = BtmSDK.INSTANCE.createBtmId(btmItemBuilder.build());
                ECWindowViewModel eCWindowViewModelLLJZ = this.LIZ.LLJZ();
                QContext qContext = this.LIZ.getQContext();
                FragmentActivity activity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
                if (!(activity instanceof FragmentActivity) || activity == null) {
                    activity = qContext.activity();
                }
                ECWindowParam shopParam = this.LIZ.LLJZ().i;
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(shopParam, "shopParam");
                Map<String, String> mapLIZIZ = WindowTabEventReporter.LIZIZ(shopParam);
                mapLIZIZ.put("product_id", item.a);
                mapLIZIZ.put("commodity_id", item.b);
                mapLIZIZ.put("carrier_source", "store_page");
                mapLIZIZ.put("source_method", "live_top");
                mapLIZIZ.put("source_method_second", "live_top_101");
                ECWindowProductForm eCWindowProductForm = ECWindowProductForm.SINGLE_PRODUCT;
                mapLIZIZ.put("product_form", eCWindowProductForm.getDes());
                mapLIZIZ.put("product_source_page", shopParam.getEntranceLocation());
                mapLIZIZ.put("store_source_page", shopParam.getStoreSourcePage());
                mapLIZIZ.put("store_source_method", shopParam.getStoreSourceMethod());
                mapLIZIZ.put("store_group_type", shopParam.getStoreGroupType());
                mapLIZIZ.put("btm_id", strCreateBtmId);
                PageFinder pageFinderVia = PageFinder.via(strCreateBtmId);
                JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[8];
                jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("author_id", shopParam.getAuthorId());
                String str = item.b;
                if (str == null) {
                    str = "";
                }
                jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("promotion_id", str);
                jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("carrier_source", "store_page");
                jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("source_method", "live_top");
                jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("source_method_second", "live_top_101");
                jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("product_form", eCWindowProductForm.getDes());
                jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("bst_group_type", "product");
                jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("btm_id", String.valueOf(strCreateBtmId));
                JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
                C608470Nn0.LIZIZ(activity, jSONObjectJsonObj);
                JSONObject jSONObjectAppendEntranceInfo = EcomBcmTracker.appendEntranceInfo(pageFinderVia, jSONObjectJsonObj);
                if (jSONObjectAppendEntranceInfo == null) {
                    jSONObjectAppendEntranceInfo = new JSONObject();
                }
                mapLIZIZ.put("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectAppendEntranceInfo));
                eCWindowViewModelLLJZ.doEventAction("click_add_to_cart", mapLIZIZ, TuplesKt.to("bst_group_type", "product"));
            }
        };
        this.n = new ALambdaS898S0100000_14(this, 488);
        this.o = AFLambdaS471S0000000_7.get$arr$(1);
    }

    public final void LLJZIJLIL(WindowV2ProductItemVO windowV2ProductItemVO, WindowTabEventReporter.HotSaleProductClickArea hotSaleProductClickArea, String str) throws JSONException {
        String string;
        String str2;
        String strLIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strLJIIIIZZ;
        long type;
        String strOptString;
        String strLJIIIIZZ2;
        HashMap map = new HashMap();
        String storeSourcePage = LLJZ().i.getStoreSourcePage();
        if (storeSourcePage == null) {
            storeSourcePage = "store_page";
        }
        map.put("enter_from_merge", storeSourcePage);
        String storeSourceMethod = LLJZ().i.getStoreSourceMethod();
        if (storeSourceMethod == null) {
            storeSourceMethod = "mini_window";
        }
        map.put("enter_method", storeSourceMethod);
        map.put("data_type", "commerce_data");
        int i = C605960Nix.LIZ;
        C605960Nix.LIZ(windowV2ProductItemVO, getQContext(), map);
        ECWindowParam eCWindowParam = LLJZ().i;
        JSONObject jSONObjectLIZLLL = C605920Nit.LIZLLL(windowV2ProductItemVO, eCWindowParam.getSearchParams());
        C606040Nj5.LIZ(windowV2ProductItemVO.a);
        JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[22];
        jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("product_source_page", eCWindowParam.getEntranceLocation());
        jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("carrier_source", eCWindowParam.getPageName());
        jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("source_method", "live_top");
        jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("source_method_second", "live_top_101");
        Integer followStatus = eCWindowParam.getFollowStatus();
        String str3 = "";
        if (followStatus == null || (string = followStatus.toString()) == null) {
            string = "";
        }
        jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("follow_status", string);
        jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("tab_label", "list_card");
        String tempId = eCWindowParam.getTempId();
        if (tempId == null) {
            tempId = "";
        }
        jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("temp_id", tempId);
        jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("ecom_group_type", "product");
        String storeSourcePage2 = eCWindowParam.getStoreSourcePage();
        if (storeSourcePage2 == null) {
            storeSourcePage2 = "";
        }
        jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("store_source_page", storeSourcePage2);
        String storeSourceMethod2 = eCWindowParam.getStoreSourceMethod();
        if (storeSourceMethod2 == null) {
            storeSourceMethod2 = "";
        }
        jSONObjectEnvPairArr[9] = JsonDslUtilKt.objto("store_source_method", storeSourceMethod2);
        String storeGroupType = eCWindowParam.getStoreGroupType();
        if (storeGroupType == null) {
            storeGroupType = "";
        }
        jSONObjectEnvPairArr[10] = JsonDslUtilKt.objto("store_group_type", storeGroupType);
        jSONObjectEnvPairArr[11] = JsonDslUtilKt.objto("pre_product_id", LLJZ().i.getPreProductId());
        jSONObjectEnvPairArr[12] = JsonDslUtilKt.objto("pre_room_id", LLJZ().i.getPreRoomId());
        jSONObjectEnvPairArr[13] = JsonDslUtilKt.objto("pre_group_id", LLJZ().i.getPreGroupId());
        jSONObjectEnvPairArr[14] = JsonDslUtilKt.objto("store_type", "window");
        String str4 = windowV2ProductItemVO.b;
        if (str4 == null || str4.length() <= 0) {
            str4 = windowV2ProductItemVO.a;
        }
        jSONObjectEnvPairArr[15] = JsonDslUtilKt.objto("promotion_id", str4);
        boolean zLIZJ = C337620D5h.LIZJ(windowV2ProductItemVO.i);
        String str5 = ProfileManager.VERSION;
        if (!zLIZJ) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        jSONObjectEnvPairArr[16] = JsonDslUtilKt.objto("is_price_info", str2);
        if (windowV2ProductItemVO.LIZIZ() == null) {
            str5 = "0";
        }
        jSONObjectEnvPairArr[17] = JsonDslUtilKt.objto("is_recommend_info", str5);
        C604970NhM c604970NhM = windowV2ProductItemVO.v;
        if (c604970NhM == null) {
            strLIZ = "";
        } else {
            strLIZ = c604970NhM.LIZ();
        }
        jSONObjectEnvPairArr[18] = JsonDslUtilKt.objto("content_form", strLIZ);
        jSONObjectEnvPairArr[19] = JsonDslUtilKt.objto("content_source", "shop");
        String whichAccount = LLJZ().i.getWhichAccount();
        if (whichAccount == null) {
            whichAccount = "";
        }
        jSONObjectEnvPairArr[20] = JsonDslUtilKt.objto("which_account", whichAccount);
        jSONObjectEnvPairArr[21] = JsonDslUtilKt.objto("bst_group_type", "product");
        JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
        if (eCWindowParam.isEcShare()) {
            jSONObjectJsonObj.accumulate("share_content", eCWindowParam.getShareContent());
            jSONObjectJsonObj.accumulate("share_object", eCWindowParam.getShareObject());
        }
        Map<String, String> map2 = windowV2ProductItemVO.q;
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                jSONObjectJsonObj.put(entry.getKey(), entry.getValue());
            }
        }
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull((String) LLJZ().i.getPassThroughParam("pass_through_api"));
        if (jSONObjectOrNull != null) {
            jSONObjectJsonObj.put("ecom_scene_id", jSONObjectOrNull.optString("ecom_scene_id"));
        }
        JSONObject jSONObjectLIZ = WindowEntranceInfoExtKt.LIZ(jSONObjectJsonObj, WindowEntranceInfoScene.ENTER_PRODUCT_DETAIL, null);
        PageFinder pageFinderVia = PageFinder.via(getFragment());
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, null);
        btmItemBuilder.withPageFinder(pageFinderVia);
        if (C337620D5h.LIZJ(windowV2ProductItemVO.E)) {
            String str6 = windowV2ProductItemVO.E;
            Intrinsics.checkNotNull(str6);
            PageFinder pageFinderVia2 = PageFinder.via(getFragment());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            String strLIZJ = C606020Nj3.LIZJ(C606020Nj3.LIZ(windowV2ProductItemVO, LLJZ().i.getAuthorId()), pageFinderVia2, str6, str);
            C608480Nn1 c608480Nn1 = C608480Nn1.LJFF;
            Context context = getQContext().context();
            String strValueOf = String.valueOf(LLJZ().i.getFollowStatus());
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("uid", LLJZ().i.getAuthorId()), TuplesKt.to("product_id", windowV2ProductItemVO.a));
            C601050Nb2 c601050Nb2 = windowV2ProductItemVO.w;
            if (c601050Nb2 != null) {
                strLJIIIIZZ2 = c601050Nb2.LJIIIIZZ();
            } else {
                strLJIIIIZZ2 = null;
            }
            c608480Nn1.LIZJ(context, strLIZJ, strValueOf, jSONObjectLIZ, mapMutableMapOf, strLJIIIIZZ2, null, false);
        } else {
            btmItemBuilder.willJumpToNextPage();
            PageFinder pageFinderVia3 = PageFinder.via(getView());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia3, "via(...)");
            C605920Nit.LJFF(pageFinderVia3, LLJZ().i.getAuthorId(), windowV2ProductItemVO);
            C608480Nn1 c608480Nn12 = C608480Nn1.LJFF;
            Context context2 = getQContext().context();
            String str7 = windowV2ProductItemVO.b;
            if (str7 == null || str7.length() <= 0) {
                str7 = windowV2ProductItemVO.a;
            }
            String pageName = eCWindowParam.getPageName();
            String str8 = windowV2ProductItemVO.f5334m;
            String authorId = eCWindowParam.getAuthorId();
            String secAuthorId = eCWindowParam.getSecAuthorId();
            String str9 = windowV2ProductItemVO.a;
            Integer followStatus2 = eCWindowParam.getFollowStatus();
            String whichAccount2 = eCWindowParam.getWhichAccount();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ);
            if (jSONObjectLIZLLL != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            JSONObjectEnvPair[] jSONObjectEnvPairArr2 = new JSONObjectEnvPair[1];
            JSONObject jSONObjectOrNull2 = StringExtensionsKt.toJSONObjectOrNull((String) LLJZ().i.getPassThroughParam("pass_through_api"));
            if (jSONObjectOrNull2 != null && (strOptString = jSONObjectOrNull2.optString("ecom_scene_id")) != null) {
                str3 = strOptString;
            }
            jSONObjectEnvPairArr2[0] = JsonDslUtilKt.objto("ecom_scene_id", str3);
            JSONObject jSONObjectJsonObj2 = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr2);
            String str10 = (String) CollectionsKt___CollectionsKt.getOrNull(windowV2ProductItemVO.h, 0);
            C601050Nb2 c601050Nb22 = windowV2ProductItemVO.w;
            if (c601050Nb22 != null) {
                strLJIIIIZZ = c601050Nb22.LJIIIIZZ();
            } else {
                strLJIIIIZZ = null;
            }
            Long l = windowV2ProductItemVO.c;
            if (l != null) {
                type = l.longValue();
            } else {
                type = SourceType.UNKNOWN.getType();
            }
            c608480Nn12.LIZIZ(context2, str7, pageName, str8, authorId, secAuthorId, str9, followStatus2, "list_card", whichAccount2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, jSONObjectJsonObj2, str10, true, null, strLJIIIIZZ, type, Boolean.FALSE, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("uid", LLJZ().i.getAuthorId())), (String) windowV2ProductItemVO.C.LIZ(C608240Nmd.LJJ), (String) windowV2ProductItemVO.C.LIZ(C608240Nmd.LJJI), null, null, null, null, null);
        }
        ECWindowParam eCWindowParam2 = LLJZ().i;
        ECWindowProductForm eCWindowProductForm = ECWindowProductForm.SINGLE_PRODUCT;
        QContext qContext = getQContext();
        FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(qContext.context());
        if (!(fragmentActivityFindFragmentActivity instanceof FragmentActivity) || fragmentActivityFindFragmentActivity == null) {
            fragmentActivityFindFragmentActivity = qContext.activity();
        }
        Map eventParams = WindowTabEventReporter.LIZ(windowV2ProductItemVO, eCWindowParam2, eCWindowProductForm, fragmentActivityFindFragmentActivity, "live_top_101");
        Map<String, String> map3 = windowV2ProductItemVO.q;
        if (map3 != null) {
            eventParams.putAll(map3);
        }
        if (hotSaleProductClickArea != null) {
            eventParams.put("click_area", String.valueOf(hotSaleProductClickArea.getPosition()));
        }
        View view = getView();
        ECWindowViewModel reporter = LLJZ();
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        WindowBstReport.LIZLLL(view, str, windowV2ProductItemVO, new C608610NnE(eventParams, reporter));
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("WINDOW");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[click hotsale product]productId:");
        sb.append(windowV2ProductItemVO.a);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("WINDOW");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[click hotsale product]secAuthorId:");
        sb2.append(eCWindowParam.getSecAuthorId());
        eCLoggerTag2.i(StringBuilderCache.release(sb2));
    }
}
