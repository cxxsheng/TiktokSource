package com.bytedance.android.shopping.store.lifecycle;

import X.C0NRZ;
import X.C0NWV;
import X.C0NXQ;
import X.C0NY9;
import X.C598100NRd;
import X.C598120NRf;
import X.InterfaceC599510NWo;
import android.content.Context;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.preload.resource.PageType;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.hybrid.entity.ECStorePreloadInfoResponse;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS159S0101000_14;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class StoreLogLifecycle implements InterfaceC599510NWo {
    public ECStoreParam LIZ;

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

    @Override // X.InterfaceC599510NWo
    public final void LJIIJJI(ECShopHeadInfoBlock response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
        ECTaskManager eCTaskManagerLIZ = C0NRZ.LIZ();
        ALambdaS539S0200000_14 aLambdaS539S0200000_14 = new ALambdaS539S0200000_14(this, response, 106);
        eCTaskManagerLIZ.getClass();
        ECTaskManager.LIZIZ(aLambdaS539S0200000_14);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILIIL(Context context, ECStoreParam eCStoreParam) {
        C0NWV.LJIIIZ(context, eCStoreParam);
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
    public final void LJI(Throwable th, CommerceBaseResponse commerceBaseResponse) {
        Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
        ECTaskManager eCTaskManagerLIZ = C0NRZ.LIZ();
        ALambdaS288S0300000_14 aLambdaS288S0300000_14 = new ALambdaS288S0300000_14(th, this, commerceBaseResponse, 29);
        eCTaskManagerLIZ.getClass();
        ECTaskManager.LIZIZ(aLambdaS288S0300000_14);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIZI(int i, int i2) {
        Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
        ECTaskManager eCTaskManagerLIZ = C0NRZ.LIZ();
        ALambdaS159S0101000_14 aLambdaS159S0101000_14 = new ALambdaS159S0101000_14(i2, this, 3);
        eCTaskManagerLIZ.getClass();
        ECTaskManager.LIZIZ(aLambdaS159S0101000_14);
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
    public final void LJIJJLI(ECStoreViewModel viewModel, ECStoreParam storeParam, int i) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        C0NWV.LJFF(viewModel, storeParam);
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("SHOP");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onDestroy]entranceInfo:");
        sb.append(storeParam.getEntranceInfo());
        eCLoggerTag.i(StringBuilderCache.release(sb));
        ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("SHOP");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[onDestroy]secShopId:");
        sb2.append(storeParam.getSecShopId());
        eCLoggerTag2.i(StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJIL(Context context, ECStoreParam storeParam, JSONObject jSONObject, PageType pageType) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C0NWV.LJI(storeParam, pageType);
        this.LIZ = storeParam;
        Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
        ECTaskManager eCTaskManagerLIZ = C0NRZ.LIZ();
        ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(storeParam, 1028);
        eCTaskManagerLIZ.getClass();
        ECTaskManager.LIZIZ(aLambdaS838S0100000_7);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJLIJ(ECStoreViewModel eCStoreViewModel, StoreTabConfig storeTabConfig, ECStoreParam eCStoreParam, JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        C0NWV.LJII(eCStoreViewModel, eCStoreParam);
    }
}
