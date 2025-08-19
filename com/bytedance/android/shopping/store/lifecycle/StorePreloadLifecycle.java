package com.bytedance.android.shopping.store.lifecycle;

import X.C0D25;
import X.C0E43;
import X.C0NRZ;
import X.C0NWV;
import X.C0NXQ;
import X.C0NY9;
import X.C597900NQj;
import X.C598100NRd;
import X.C598120NRf;
import X.InterfaceC599510NWo;
import android.content.Context;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.opt.asyncInflate.InflateTransaction;
import com.bytedance.android.ec.store.product.ProductTabFirstScreenOpt;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import com.bytedance.android.ec.store.utils.taskmanager.ExecutorType;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.preload.resource.ECStoreResourcePreloadManager;
import com.bytedance.android.shopping.store.home.preload.resource.PageType;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.hybrid.entity.ECStorePreloadInfoResponse;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class StorePreloadLifecycle implements InterfaceC599510NWo {
    public final ConcurrentLinkedQueue<SlcTemplateViewInfo> LIZ = new ConcurrentLinkedQueue<>();
    public final ConcurrentLinkedQueue<SlcTemplateViewInfo> LIZIZ = new ConcurrentLinkedQueue<>();

    @Override // X.InterfaceC599510NWo
    public final void LIZIZ(int i, int i2) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LIZJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJFF(C598120NRf c598120NRf, long j) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJI(Throwable th, CommerceBaseResponse commerceBaseResponse) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJII() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILJJIL(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILL() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILLIIL(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIZILJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIJJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJI() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIFFI(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJII() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIJ(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIJZLJL() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIZ(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIZI(int i, int i2) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJIIJIL() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJL(StoreTabConfig storeTabConfig, int i, int i2, Integer num, Integer num2, String str, String str2, String str3) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIL() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJI(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJJIZL(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void onPause() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJ(StoreTabConfig tabConfig) {
        Intrinsics.checkNotNullParameter(tabConfig, "tabConfig");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIIZ(Context preContext) {
        Intrinsics.checkNotNullParameter(preContext, "preContext");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIJJI(ECShopHeadInfoBlock response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIJ(ECStorePreloadInfoResponse preloadInfo) {
        Intrinsics.checkNotNullParameter(preloadInfo, "preloadInfo");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIJI(ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIL(C0NY9 item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIII(ECStorePreloadInfoResponse preloadInfo) {
        Intrinsics.checkNotNullParameter(preloadInfo, "preloadInfo");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJJI(ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
    }

    public final void LJJJJJ(C597900NQj factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        ECShopABSettings.LIZ.getClass();
        if (ECShopABSettings.LJIIL() == 5 || ECShopABSettings.LJIIL() == 100) {
            Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
            ECTaskManager eCTaskManagerLIZ = C0NRZ.LIZ();
            ALambdaS539S0200000_14 aLambdaS539S0200000_14 = new ALambdaS539S0200000_14(factory, this, 108);
            eCTaskManagerLIZ.getClass();
            C0E43.LIZ.LIZ(ExecutorType.COMPUTE_HIGH_LEVEL, aLambdaS539S0200000_14);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIZ(StoreTabConfig storeTabConfig, Map<String, Object> map) {
        C0NWV.LIZIZ(storeTabConfig, map);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJ(int i, ECHybridListAdapter listAdapter) {
        Intrinsics.checkNotNullParameter(listAdapter, "listAdapter");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILIIL(Context context, ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        C0NWV.LJIIIZ(context, storeParam);
        ECStoreResourcePreloadManager value = ECStoreResourcePreloadManager.LIZJ.getValue();
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        value.LIZIZ(applicationContext, storeParam);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIJJLI(ECStoreViewModel eCStoreViewModel, ECStoreParam eCStoreParam, int i) {
        C0NWV.LJFF(eCStoreViewModel, eCStoreParam);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJIIJI(ECStoreParam eCStoreParam, C0NXQ c0nxq, CommerceBaseResponse commerceBaseResponse) {
        C0NWV.LIZLLL(eCStoreParam, c0nxq, commerceBaseResponse);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJIL(ECStoreParam eCStoreParam, C598100NRd c598100NRd, CommerceBaseResponse commerceBaseResponse) {
        C0NWV.LJIIJ(eCStoreParam, c598100NRd, commerceBaseResponse);
    }

    @Override // X.InterfaceC599510NWo
    public void onBizEvent(String str, Map<String, ? extends Object> map, JSONObject jSONObject) {
        C0NWV.onBizEvent(this, str, map, jSONObject);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIL(StoreTabConfig storeTabConfig, JSONObject filterParams, String str) {
        Intrinsics.checkNotNullParameter(filterParams, "filterParams");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJIL(Context context, ECStoreParam storeParam, JSONObject jSONObject, PageType pageType) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C0NWV.LJI(storeParam, pageType);
        ECStoreResourcePreloadManager.LIZJ.getValue().getClass();
        if (context != null) {
            ShoppingAsyncInflater shoppingAsyncInflater = ShoppingAsyncInflater.Companion.get(PluginResourcesKt.pluginContext(context, true));
            C0D25.LIZ.getClass();
            C0D25.LIZ(context);
            InflateTransaction inflateTransactionAsyncInflate = shoppingAsyncInflater.asyncInflate();
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0eae, "ec_store_layout_header_live");
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0e7d, "ec_shop_layout_product_sortbar_and_filter");
            if (storeParam.isWhiteBrand()) {
                inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0e62, 4, "ec_shop_layout_info_area_second_item");
            }
            if (ECStoreResourcePreloadManager.LIZJ(storeParam, pageType)) {
                inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0ece, 8, "ec_store_product_card_info_taglist");
                inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0ecd, 4, "ec_store_product_card_info_price_v2");
            }
            inflateTransactionAsyncInflate.commit();
            InflateTransaction inflateTransactionAsyncInflate2 = shoppingAsyncInflater.asyncInflate();
            inflateTransactionAsyncInflate2.addTarget(R.layout.__res_0x7f0d0e9e, 5, "ec_store_layout_root_tab_layout_item");
            inflateTransactionAsyncInflate2.addTarget(R.layout.__res_0x7f0d0ec4, 5, "ec_store_layout_sub_tab_layout_item_top");
            inflateTransactionAsyncInflate2.addTarget(R.layout.__res_0x7f0d34cb, "shopping_layout_store_v2_product_footer_item");
            inflateTransactionAsyncInflate2.commit();
            InflateTransaction inflateTransactionAsyncInflate3 = shoppingAsyncInflater.asyncInflate();
            if (ECStoreResourcePreloadManager.LIZJ(storeParam, pageType)) {
                inflateTransactionAsyncInflate3.addTarget(R.layout.__res_0x7f0d342d, "shopping_fragment_shop_hybrid_product_list");
                inflateTransactionAsyncInflate3.addTarget(R.layout.__res_0x7f0d34cc, "shopping_layout_store_v2_product_list");
                inflateTransactionAsyncInflate3.addTarget(R.layout.__res_0x7f0d3590, "store_discount_filter_layout");
                inflateTransactionAsyncInflate3.addTarget(ProductTabFirstScreenOpt.LIZJ, 4, "shopping_layout_store_product_card_single_row_biger_v3");
                inflateTransactionAsyncInflate3.addTarget(R.layout.__res_0x7f0d34bd, "shopping_layout_status_view_loading");
            }
            inflateTransactionAsyncInflate3.commit();
            InflateTransaction inflateTransactionAsyncInflate4 = shoppingAsyncInflater.asyncInflate();
            inflateTransactionAsyncInflate4.addTarget(R.layout.__res_0x7f0d0eb1, 3, "ec_store_layout_hybrid_tab");
            inflateTransactionAsyncInflate4.addTarget(R.layout.__res_0x7f0d349c, "shopping_layout_shop_sort_bar");
            inflateTransactionAsyncInflate4.addTarget(R.layout.__res_0x7f0d34bf, 2, "shopping_layout_store_bottom_img_wrapper");
            inflateTransactionAsyncInflate4.addTarget(R.layout.__res_0x7f0d0eb0, "ec_store_layout_header_live_status");
            if (ECStoreResourcePreloadManager.LIZJ(storeParam, pageType)) {
                inflateTransactionAsyncInflate4.addTarget(R.layout.__res_0x7f0d0f3f, 4, "ecommerce_store_item_sort");
                inflateTransactionAsyncInflate4.addTarget(ProductTabFirstScreenOpt.LIZIZ, 6, "shopping_layout_store_product_card_double_row_radius_v3");
            }
            inflateTransactionAsyncInflate4.commit();
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJLIJ(ECStoreViewModel eCStoreViewModel, StoreTabConfig storeTabConfig, ECStoreParam eCStoreParam, JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        C0NWV.LJII(eCStoreViewModel, eCStoreParam);
    }
}
