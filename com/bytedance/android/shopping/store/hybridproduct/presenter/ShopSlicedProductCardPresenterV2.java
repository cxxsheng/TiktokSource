package com.bytedance.android.shopping.store.hybridproduct.presenter;

import X.C597980NQr;
import X.C602430NdG;
import X.C604860NhB;
import X.ViewOnLayoutChangeListenerC604780Nh3;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.product.presenter.utils.ECProductCardFunctionUtils;
import com.bytedance.android.ec.store.repository.vo.ShopSlcProductItemV2;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.view.LottieAnimationViewWithPlayCount;
import com.bytedance.android.shopping.store.hybridproduct.ECShopHybridProductViewModel;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class ShopSlicedProductCardPresenterV2 extends QFragmentPresenter implements View.OnClickListener {
    public final SlcTemplateViewInfo a;
    public final LayoutTypes b;
    public final ECStoreViewModel c;
    public final Lazy d;
    public final Map<String, Object> e;
    public final Map<String, Object> f;
    public final Set<String> g;
    public final Set<Map<String, String>> h;
    public ShopSlcProductItemV2 i;
    public String j;
    public ViewOnLayoutChangeListenerC604780Nh3 k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7265m;
    public final Lazy n;

    public final ECShopHybridProductViewModel LLJZ() {
        return (ECShopHybridProductViewModel) this.d.getValue();
    }

    public final void LLJJL() {
        WeakReference<LottieAnimationViewWithPlayCount> weakReference;
        LottieAnimationViewWithPlayCount lottieAnimationViewWithPlayCount;
        String str;
        ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ = LLJZ();
        if (eCShopHybridProductViewModelLLJZ != null && (weakReference = eCShopHybridProductViewModelLLJZ.u) != null && (lottieAnimationViewWithPlayCount = weakReference.get()) != null) {
            ShopSlcProductItemV2 shopSlcProductItemV2 = this.i;
            if (shopSlcProductItemV2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentItem");
                shopSlcProductItemV2 = null;
            }
            List<String> list = shopSlcProductItemV2.n;
            if (list != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                View view = this.l;
                int i = ECProductCardFunctionUtils.LIZ;
                ECProductCardFunctionUtils.LIZ(getQContext().context(), str, view, lottieAnimationViewWithPlayCount);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        SlcTemplateViewInfo slcTemplateViewInfo;
        View view;
        SlcTemplateContext templateContext;
        super.onUnBind();
        SlcTemplateViewInfo slcTemplateViewInfo2 = this.a;
        if (slcTemplateViewInfo2 != null && (templateContext = slcTemplateViewInfo2.getTemplateContext()) != null) {
            templateContext.unregisterTemplateService(this.j);
        }
        if (this.k != null && (slcTemplateViewInfo = this.a) != null && (view = slcTemplateViewInfo.getView()) != null) {
            view.removeOnLayoutChangeListener(this.k);
        }
    }

    public final String LLJLIL() {
        LayoutTypes value;
        String str;
        C602430NdG<LayoutTypes> c602430NdG;
        ShopSlcProductItemV2 shopSlcProductItemV2 = this.i;
        ShopSlcProductItemV2 shopSlcProductItemV22 = null;
        if (shopSlcProductItemV2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentItem");
            shopSlcProductItemV2 = null;
        }
        if (!Intrinsics.areEqual(shopSlcProductItemV2.f, "__GUESS_LIKE_PRODUCTS_CUR_STORE_SECTION__")) {
            ShopSlcProductItemV2 shopSlcProductItemV23 = this.i;
            if (shopSlcProductItemV23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentItem");
                shopSlcProductItemV23 = null;
            }
            if (!Intrinsics.areEqual(shopSlcProductItemV23.f, "__GUESS_LIKE_PRODUCTS_CROSS_SHOP_SECTION__")) {
                StringBuilder sb = StringBuilderCache.get();
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ = LLJZ();
                if (eCShopHybridProductViewModelLLJZ != null && (c602430NdG = eCShopHybridProductViewModelLLJZ.k) != null) {
                    value = c602430NdG.getValue();
                } else {
                    value = null;
                }
                if (value == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE) {
                    str = "a1.b6269.c2429.d00357";
                } else {
                    str = "a1.b6269.c2429.d3147";
                }
                sb.append(str);
                sb.append("_i");
                ShopSlcProductItemV2 shopSlcProductItemV24 = this.i;
                if (shopSlcProductItemV24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentItem");
                } else {
                    shopSlcProductItemV22 = shopSlcProductItemV24;
                }
                sb.append(shopSlcProductItemV22.g);
                return StringBuilderCache.release(sb);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("a1.b6269.c2429.d54148_i");
        ShopSlcProductItemV2 shopSlcProductItemV25 = this.i;
        if (shopSlcProductItemV25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("currentItem");
        } else {
            shopSlcProductItemV22 = shopSlcProductItemV25;
        }
        sb2.append(shopSlcProductItemV22.g + 1);
        return StringBuilderCache.release(sb2);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLJL(this, view);
        } else {
            OperateMonitor.onClick(view, ShopSlicedProductCardPresenterV2.class.getName());
            LLJL(this, view);
        }
    }

    public final String LLJLLL(ShopSlcProductItemV2 shopSlcProductItemV2) {
        LLJZ();
        LLJZ();
        if (Intrinsics.areEqual(shopSlcProductItemV2.f, "__GUESS_LIKE_PRODUCTS_CROSS_SHOP_SECTION__")) {
            return "cross_recommend_product";
        }
        if (Intrinsics.areEqual(shopSlcProductItemV2.f, "__GUESS_LIKE_PRODUCTS_CUR_STORE_SECTION__")) {
            return "102";
        }
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual((Object) null, bool)) {
            return "live_product";
        }
        if (Intrinsics.areEqual((Object) null, bool)) {
            return "living_product";
        }
        return "101";
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.0Nh3] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r12) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.hybridproduct.presenter.ShopSlicedProductCardPresenterV2.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0266  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LLJL(com.bytedance.android.shopping.store.hybridproduct.presenter.ShopSlicedProductCardPresenterV2 r23, android.view.View r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.hybridproduct.presenter.ShopSlicedProductCardPresenterV2.LLJL(com.bytedance.android.shopping.store.hybridproduct.presenter.ShopSlicedProductCardPresenterV2, android.view.View):void");
    }

    public final Map<String, String> LLJLILLLLZIIL(String str, ShopSlcProductItemV2 shopSlcProductItemV2) {
        String str2;
        String string;
        String pageName;
        String strRelease;
        String preProductId;
        String preRoomId;
        String preGroupId;
        String searchParams;
        Pair pair;
        Pair pair2;
        String string2;
        ECStoreParam eCStoreParam;
        String shareObject;
        ECStoreParam eCStoreParam2;
        ECStoreParam eCStoreParam3;
        String shareContent;
        ECStoreParam eCStoreParam4;
        C602430NdG<LayoutTypes> c602430NdG;
        LayoutTypes value;
        ECStoreParam eCStoreParam5;
        ECStoreParam eCStoreParam6;
        ECStoreParam eCStoreParam7;
        ECStoreParam eCStoreParam8;
        ECStoreParam eCStoreParam9;
        String string3;
        String pageName2;
        String strRelease2;
        String searchParams2;
        Pair pair3;
        Pair pair4;
        Integer value2;
        Integer value3;
        String string4;
        C602430NdG<Integer> c602430NdG2;
        C602430NdG<Integer> c602430NdG3;
        ECStoreParam eCStoreParam10;
        String shareObject2;
        ECStoreParam eCStoreParam11;
        ECStoreParam eCStoreParam12;
        String shareContent2;
        ECStoreParam eCStoreParam13;
        C602430NdG<LayoutTypes> c602430NdG4;
        LayoutTypes value4;
        ECStoreParam eCStoreParam14;
        ECStoreParam eCStoreParam15;
        ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ = LLJZ();
        if (eCShopHybridProductViewModelLLJZ != null) {
            str2 = eCShopHybridProductViewModelLLJZ.f7258t;
        } else {
            str2 = null;
        }
        String str3 = "double_product";
        String str4 = "0";
        if (Intrinsics.areEqual(str, "click_product")) {
            Map<String, String> mapLIZJ = C604860NhB.LIZJ(shopSlcProductItemV2);
            ECStoreParam eCStoreParam16 = ((ECShopHybridProductViewModel) getQContext().vmOfFragment(ECShopHybridProductViewModel.class)).f;
            Pair[] pairArr = new Pair[24];
            ECStoreViewModel eCStoreViewModel = this.c;
            if (eCStoreViewModel == null || (string3 = Integer.valueOf(eCStoreViewModel.ql1()).toString()) == null) {
                string3 = "";
            }
            pairArr[0] = TuplesKt.to("shop_extra_status_type", string3);
            ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ2 = LLJZ();
            if (eCShopHybridProductViewModelLLJZ2 != null && (eCStoreParam15 = eCShopHybridProductViewModelLLJZ2.f) != null) {
                pageName2 = eCStoreParam15.getPageName();
            } else {
                pageName2 = null;
            }
            if (!Intrinsics.areEqual(pageName2, "classification_secondary_page")) {
                strRelease2 = "";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('_');
                sb.append(shopSlcProductItemV2.g);
                strRelease2 = StringBuilderCache.release(sb);
            }
            pairArr[1] = TuplesKt.to("tab_label", strRelease2);
            pairArr[2] = TuplesKt.to("category_id", null);
            pairArr[3] = TuplesKt.to("tab_type", null);
            pairArr[4] = TuplesKt.to("page_version", null);
            pairArr[5] = TuplesKt.to("ecom_entrance_form", str2);
            pairArr[6] = TuplesKt.to("brand_verified", "0");
            ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ3 = LLJZ();
            if (eCShopHybridProductViewModelLLJZ3 != null && (eCStoreParam14 = eCShopHybridProductViewModelLLJZ3.f) != null) {
                searchParams2 = eCStoreParam14.getSearchParams();
            } else {
                searchParams2 = null;
            }
            pairArr[7] = TuplesKt.to("search_params", searchParams2);
            pairArr[8] = TuplesKt.to("pre_product_id", eCStoreParam16.getPreProductId());
            pairArr[9] = TuplesKt.to("pre_room_id", eCStoreParam16.getPreRoomId());
            pairArr[10] = TuplesKt.to("pre_group_id", eCStoreParam16.getPreGroupId());
            pairArr[11] = TuplesKt.to("content_source", "shop");
            ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ4 = LLJZ();
            if (eCShopHybridProductViewModelLLJZ4 != null && (c602430NdG4 = eCShopHybridProductViewModelLLJZ4.k) != null && (value4 = c602430NdG4.getValue()) != null && C597980NQr.LIZ[value4.ordinal()] == 1) {
                str3 = "single_product";
            }
            pairArr[12] = TuplesKt.to("product_form", str3);
            pairArr[13] = TuplesKt.to("tab_name", str2);
            pairArr[14] = TuplesKt.to("tab_name_second", LLJLLL(shopSlcProductItemV2));
            ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ5 = LLJZ();
            if (eCShopHybridProductViewModelLLJZ5 != null && eCShopHybridProductViewModelLLJZ5.bl1()) {
                str4 = ProfileManager.VERSION;
            }
            pairArr[15] = TuplesKt.to("is_discount_selected", str4);
            ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ6 = LLJZ();
            if (eCShopHybridProductViewModelLLJZ6 != null && (eCStoreParam12 = eCShopHybridProductViewModelLLJZ6.f) != null && eCStoreParam12.isEcShare()) {
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ7 = LLJZ();
                if (eCShopHybridProductViewModelLLJZ7 != null && (eCStoreParam13 = eCShopHybridProductViewModelLLJZ7.f) != null) {
                    shareContent2 = eCStoreParam13.getShareContent();
                } else {
                    shareContent2 = null;
                }
                pair3 = TuplesKt.to("share_content", shareContent2);
            } else {
                pair3 = TuplesKt.to("", "");
            }
            pairArr[16] = pair3;
            ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ8 = LLJZ();
            if (eCShopHybridProductViewModelLLJZ8 != null && (eCStoreParam10 = eCShopHybridProductViewModelLLJZ8.f) != null && eCStoreParam10.isEcShare()) {
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ9 = LLJZ();
                if (eCShopHybridProductViewModelLLJZ9 != null && (eCStoreParam11 = eCShopHybridProductViewModelLLJZ9.f) != null) {
                    shareObject2 = eCStoreParam11.getShareObject();
                } else {
                    shareObject2 = null;
                }
                pair4 = TuplesKt.to("share_object", shareObject2);
            } else {
                pair4 = TuplesKt.to("", "");
            }
            pairArr[17] = pair4;
            pairArr[18] = TuplesKt.to("btm_index", String.valueOf(shopSlcProductItemV2.g + 1));
            pairArr[19] = TuplesKt.to("bst_group_type", "product");
            ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ10 = LLJZ();
            if (eCShopHybridProductViewModelLLJZ10 != null && (c602430NdG3 = eCShopHybridProductViewModelLLJZ10.E) != null) {
                value2 = c602430NdG3.getValue();
            } else {
                value2 = null;
            }
            pairArr[20] = TuplesKt.to("product_view_num", String.valueOf(value2));
            ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ11 = LLJZ();
            if (eCShopHybridProductViewModelLLJZ11 != null && (c602430NdG2 = eCShopHybridProductViewModelLLJZ11.F) != null) {
                value3 = c602430NdG2.getValue();
            } else {
                value3 = null;
            }
            pairArr[21] = TuplesKt.to("product_total_num", String.valueOf(value3));
            pairArr[22] = TuplesKt.to("product_click_index", String.valueOf(shopSlcProductItemV2.h));
            pairArr[23] = TuplesKt.to("bst_tag", "bst_tag");
            mapLIZJ.putAll(MapsKt__MapsKt.mapOf(pairArr));
            if (Intrinsics.areEqual(shopSlcProductItemV2.f, "__GUESS_LIKE_PRODUCTS_CROSS_SHOP_SECTION__")) {
                mapLIZJ.put("module_name", "cross_recommend_product");
            }
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            String strLLJLIL = LLJLIL();
            PageFinder pageFinderVia = PageFinder.via(getFragment());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            for (Map.Entry<String, Object> entry : btmSDK.createReportParams(strLLJLIL, pageFinderVia).entrySet()) {
                String key = entry.getKey();
                Object value5 = entry.getValue();
                if (value5 != null) {
                    string4 = value5.toString();
                } else {
                    string4 = null;
                }
                mapLIZJ.put(key, string4);
            }
            return mapLIZJ;
        }
        if (Intrinsics.areEqual(str, "show_product")) {
            Map<String, String> mapLIZJ2 = C604860NhB.LIZJ(shopSlcProductItemV2);
            Pair[] pairArr2 = new Pair[21];
            ECStoreViewModel eCStoreViewModel2 = this.c;
            if (eCStoreViewModel2 == null || (string = Integer.valueOf(eCStoreViewModel2.ql1()).toString()) == null) {
                string = "";
            }
            pairArr2[0] = TuplesKt.to("shop_extra_status_type", string);
            ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ12 = LLJZ();
            if (eCShopHybridProductViewModelLLJZ12 != null && (eCStoreParam9 = eCShopHybridProductViewModelLLJZ12.f) != null) {
                pageName = eCStoreParam9.getPageName();
            } else {
                pageName = null;
            }
            if (!Intrinsics.areEqual(pageName, "classification_secondary_page")) {
                strRelease = "";
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('_');
                sb2.append(shopSlcProductItemV2.g);
                strRelease = StringBuilderCache.release(sb2);
            }
            pairArr2[1] = TuplesKt.to("tab_label", strRelease);
            pairArr2[2] = TuplesKt.to("category_id", null);
            pairArr2[3] = TuplesKt.to("tab_type", null);
            pairArr2[4] = TuplesKt.to("page_version", null);
            pairArr2[5] = TuplesKt.to("ecom_entrance_form", str2);
            ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ13 = LLJZ();
            if (eCShopHybridProductViewModelLLJZ13 != null && (eCStoreParam8 = eCShopHybridProductViewModelLLJZ13.f) != null) {
                preProductId = eCStoreParam8.getPreProductId();
            } else {
                preProductId = null;
            }
            pairArr2[6] = TuplesKt.to("pre_product_id", preProductId);
            ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ14 = LLJZ();
            if (eCShopHybridProductViewModelLLJZ14 != null && (eCStoreParam7 = eCShopHybridProductViewModelLLJZ14.f) != null) {
                preRoomId = eCStoreParam7.getPreRoomId();
            } else {
                preRoomId = null;
            }
            pairArr2[7] = TuplesKt.to("pre_room_id", preRoomId);
            ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ15 = LLJZ();
            if (eCShopHybridProductViewModelLLJZ15 != null && (eCStoreParam6 = eCShopHybridProductViewModelLLJZ15.f) != null) {
                preGroupId = eCStoreParam6.getPreGroupId();
            } else {
                preGroupId = null;
            }
            pairArr2[8] = TuplesKt.to("pre_group_id", preGroupId);
            pairArr2[9] = TuplesKt.to("brand_verified", "0");
            ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ16 = LLJZ();
            if (eCShopHybridProductViewModelLLJZ16 != null && (eCStoreParam5 = eCShopHybridProductViewModelLLJZ16.f) != null) {
                searchParams = eCStoreParam5.getSearchParams();
            } else {
                searchParams = null;
            }
            pairArr2[10] = TuplesKt.to("search_params", searchParams);
            pairArr2[11] = TuplesKt.to("content_source", "shop");
            ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ17 = LLJZ();
            if (eCShopHybridProductViewModelLLJZ17 != null && (c602430NdG = eCShopHybridProductViewModelLLJZ17.k) != null && (value = c602430NdG.getValue()) != null && C597980NQr.LIZ[value.ordinal()] == 1) {
                str3 = "single_product";
            }
            pairArr2[12] = TuplesKt.to("product_form", str3);
            pairArr2[13] = TuplesKt.to("btm_index", String.valueOf(shopSlcProductItemV2.g + 1));
            pairArr2[14] = TuplesKt.to("tab_name", str2);
            pairArr2[15] = TuplesKt.to("tab_name_second", LLJLLL(shopSlcProductItemV2));
            ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ18 = LLJZ();
            if (eCShopHybridProductViewModelLLJZ18 != null && eCShopHybridProductViewModelLLJZ18.bl1()) {
                str4 = ProfileManager.VERSION;
            }
            pairArr2[16] = TuplesKt.to("is_discount_selected", str4);
            ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ19 = LLJZ();
            if (eCShopHybridProductViewModelLLJZ19 != null && (eCStoreParam3 = eCShopHybridProductViewModelLLJZ19.f) != null && eCStoreParam3.isEcShare()) {
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ20 = LLJZ();
                if (eCShopHybridProductViewModelLLJZ20 != null && (eCStoreParam4 = eCShopHybridProductViewModelLLJZ20.f) != null) {
                    shareContent = eCStoreParam4.getShareContent();
                } else {
                    shareContent = null;
                }
                pair = TuplesKt.to("share_content", shareContent);
            } else {
                pair = TuplesKt.to("", "");
            }
            pairArr2[17] = pair;
            ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ21 = LLJZ();
            if (eCShopHybridProductViewModelLLJZ21 != null && (eCStoreParam = eCShopHybridProductViewModelLLJZ21.f) != null && eCStoreParam.isEcShare()) {
                ECShopHybridProductViewModel eCShopHybridProductViewModelLLJZ22 = LLJZ();
                if (eCShopHybridProductViewModelLLJZ22 != null && (eCStoreParam2 = eCShopHybridProductViewModelLLJZ22.f) != null) {
                    shareObject = eCStoreParam2.getShareObject();
                } else {
                    shareObject = null;
                }
                pair2 = TuplesKt.to("share_object", shareObject);
            } else {
                pair2 = TuplesKt.to("", "");
            }
            pairArr2[18] = pair2;
            pairArr2[19] = TuplesKt.to("bst_group_type", "product");
            pairArr2[20] = TuplesKt.to("bst_tag", "bst_tag");
            mapLIZJ2.putAll(MapsKt__MapsKt.mapOf(pairArr2));
            if (Intrinsics.areEqual(shopSlcProductItemV2.f, "__GUESS_LIKE_PRODUCTS_CROSS_SHOP_SECTION__")) {
                mapLIZJ2.put("module_name", "cross_recommend_product");
            }
            BtmSDK btmSDK2 = BtmSDK.INSTANCE;
            String strLLJLIL2 = LLJLIL();
            PageFinder pageFinderVia2 = PageFinder.via(getFragment());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            for (Map.Entry<String, Object> entry2 : btmSDK2.createReportParams(strLLJLIL2, pageFinderVia2).entrySet()) {
                String key2 = entry2.getKey();
                Object value6 = entry2.getValue();
                if (value6 != null) {
                    string2 = value6.toString();
                } else {
                    string2 = null;
                }
                mapLIZJ2.put(key2, string2);
            }
            return mapLIZJ2;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopSlicedProductCardPresenterV2(Fragment fragment, SlcTemplateViewInfo slcTemplateViewInfo, LayoutTypes layoutTypes, ECStoreViewModel storeViewModel) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(layoutTypes, "layoutTypes");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        this.a = slcTemplateViewInfo;
        this.b = layoutTypes;
        this.c = storeViewModel;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(this, fragment, 105));
        this.e = new LinkedHashMap();
        this.f = new LinkedHashMap();
        this.g = new LinkedHashSet();
        this.h = new LinkedHashSet();
        this.j = "";
        this.f7265m = LazyKt__LazyJVMKt.lazy(new ALambdaS539S0200000_14(fragment, this, 104));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 461));
    }
}
