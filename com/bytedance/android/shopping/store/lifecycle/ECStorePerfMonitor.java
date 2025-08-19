package com.bytedance.android.shopping.store.lifecycle;

import X.C0NRZ;
import X.C0NVT;
import X.C0NVU;
import X.C0NWV;
import X.C0NXQ;
import X.C0NY9;
import X.C337620D5h;
import X.C358040Du3;
import X.C467601l9;
import X.C598100NRd;
import X.C598120NRf;
import X.C598980NUn;
import X.C599390NWc;
import X.C599400NWd;
import X.C599410NWe;
import X.C599420NWf;
import X.InterfaceC599510NWo;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.MutableContextWrapper;
import android.util.LruCache;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.entity.ShopAPIPreloadConfig;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.store.utils.taskmanager.ECTaskManager;
import com.bytedance.android.ec.store.utils.taskmanager.TaskPriority;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECShopHeadInfoBlock;
import com.bytedance.android.shopping.store.home.entity.ECStoreHomeTabResponseTabkit;
import com.bytedance.android.shopping.store.home.preload.data.ECStoreDataManager;
import com.bytedance.android.shopping.store.home.preload.data.ECStoreTabKitAPIDataCacheManager;
import com.bytedance.android.shopping.store.home.preload.resource.PageType;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.hybrid.entity.ECStorePreloadInfoResponse;
import com.bytedance.android.shopping.store.router.ShopHelper;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS133S0400000_14;
import kotlin.jvm.internal.ALambdaS288S0300000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECStorePerfMonitor implements InterfaceC599510NWo {
    public static final /* synthetic */ int LJIIL = 0;
    public final String LIZ;
    public ECStoreParam LIZIZ;
    public long LIZJ;
    public String LIZLLL;
    public long LJ;
    public long LJFF;
    public final Map<Integer, StoreTabConfig> LJI;
    public final Map<Integer, C599420NWf> LJII;
    public final Map<Integer, C599410NWe> LJIIIIZZ;
    public final C599390NWc LJIIIZ;
    public final C599400NWd LJIIJ;
    public C0NVT LJIIJJI;

    @Override // X.InterfaceC599510NWo
    public final void LIZIZ(int i, int i2) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJI(Throwable th, CommerceBaseResponse commerceBaseResponse) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILLIIL(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIJ(StoreTabConfig storeTabConfig) {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJIIJIL() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJL(StoreTabConfig storeTabConfig, int i, int i2, Integer num, Integer num2, String str, String str2, String str3) {
    }

    @Override // X.InterfaceC599510NWo
    public final void onPause() {
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILL() {
        this.LJ = System.currentTimeMillis();
    }

    @Override // X.InterfaceC599510NWo
    public final void LIZJ() {
        this.LJIIIZ.LJ = System.currentTimeMillis();
    }

    @Override // X.InterfaceC599510NWo
    public final void LIZLLL() {
        this.LJIIIZ.LJIILL = System.currentTimeMillis();
    }

    @Override // X.InterfaceC599510NWo
    public final void LJII() {
        this.LJIIIZ.LJIJJLI = System.currentTimeMillis();
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIZILJ() {
        this.LJIIIZ.LJIL = System.currentTimeMillis();
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIJJ() {
        this.LJIIIZ.LJJI = System.currentTimeMillis();
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJI() {
        this.LJIIIZ.LJIIL = System.currentTimeMillis();
        C599390NWc c599390NWc = this.LJIIIZ;
        c599390NWc.LJIILIIL = c599390NWc.LJIIL;
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJII() {
        this.LJIIIZ.LJJ = System.currentTimeMillis();
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIJZLJL() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJFF = jCurrentTimeMillis;
        this.LJIIIZ.LJIIIZ = jCurrentTimeMillis;
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJ() {
        this.LJIIIZ.LJIIJJI = System.currentTimeMillis();
        this.LJIIIZ.LJIJJ = true;
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIL() {
        this.LJIIIZ.LJFF = System.currentTimeMillis();
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJ() {
        this.LJIIIZ.LJII = System.currentTimeMillis();
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJJ() {
        this.LJIIIZ.LIZLLL = System.currentTimeMillis();
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIL(C0NY9 item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIIZ(Context preContext) {
        Intrinsics.checkNotNullParameter(preContext, "preContext");
        this.LJIIIZ.LIZ = System.currentTimeMillis();
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIJ(ECStorePreloadInfoResponse preloadInfo) {
        Intrinsics.checkNotNullParameter(preloadInfo, "preloadInfo");
        this.LJIIIZ.LJIIIIZZ = System.currentTimeMillis();
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIJI(ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        this.LJIIIZ.LIZIZ = System.currentTimeMillis();
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIII(ECStorePreloadInfoResponse preloadInfo) {
        Intrinsics.checkNotNullParameter(preloadInfo, "preloadInfo");
        this.LJIIIZ.LJIIJ = System.currentTimeMillis();
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJJI(ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        this.LJIIIZ.LJIILJJIL = System.currentTimeMillis();
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIJJI(ECShopHeadInfoBlock response) {
        Map<String, String> perfLogExtra;
        Intrinsics.checkNotNullParameter(response, "response");
        this.LJIIIZ.LJI = System.currentTimeMillis();
        C0NVT c0nvt = this.LJIIJJI;
        if (c0nvt != null && (perfLogExtra = response.getPerfLogExtra()) != null) {
            c0nvt.LIZ.putAll(perfLogExtra);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJJIZL(StoreTabConfig storeTabConfig) {
        Integer numValueOf;
        Map<Integer, C599410NWe> map = this.LJIIIIZZ;
        if (storeTabConfig != null) {
            numValueOf = Integer.valueOf(storeTabConfig.getTabId());
        } else {
            numValueOf = null;
        }
        C599410NWe c599410NWe = (C599410NWe) ((LinkedHashMap) map).get(numValueOf);
        if (c599410NWe != null) {
            c599410NWe.LIZJ = System.currentTimeMillis();
        }
    }

    public ECStorePerfMonitor(String entranceClassName) {
        Intrinsics.checkNotNullParameter(entranceClassName, "entranceClassName");
        this.LIZ = entranceClassName;
        this.LIZJ = -1L;
        this.LJ = -1L;
        this.LJFF = -1L;
        this.LJI = new LinkedHashMap();
        this.LJII = new LinkedHashMap();
        this.LJIIIIZZ = new LinkedHashMap();
        this.LJIIIZ = new C599390NWc();
        this.LJIIJ = new C599400NWd();
    }

    @Override // X.InterfaceC599510NWo
    public final void LJ(StoreTabConfig tabConfig) {
        Intrinsics.checkNotNullParameter(tabConfig, "tabConfig");
        if (tabConfig.getDefaultSelected()) {
            tabConfig.setMonitorId(this.LIZLLL);
        } else {
            tabConfig.setMonitorId(UUID.randomUUID().toString());
        }
        this.LJI.put(Integer.valueOf(tabConfig.getTabId()), tabConfig);
        this.LJII.put(Integer.valueOf(tabConfig.getTabId()), new C599420NWf());
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILJJIL(StoreTabConfig storeTabConfig) {
        if (storeTabConfig == null) {
            ECExceptionMonitor.ensureNotReachHere(new Throwable("onFetchDynamicTabDataEnd tabConfig is empty"));
            return;
        }
        C599420NWf c599420NWf = (C599420NWf) ((LinkedHashMap) this.LJII).get(Integer.valueOf(storeTabConfig.getTabId()));
        if (c599420NWf != null) {
            c599420NWf.LIZLLL = Long.valueOf(System.currentTimeMillis());
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIFFI(StoreTabConfig storeTabConfig) {
        this.LJIIIZ.LJIILLIIL = System.currentTimeMillis();
        if (storeTabConfig != null) {
            C599420NWf c599420NWf = (C599420NWf) ((LinkedHashMap) this.LJII).get(Integer.valueOf(storeTabConfig.getTabId()));
            if (c599420NWf != null) {
                c599420NWf.LIZIZ = System.currentTimeMillis();
            }
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIZ(StoreTabConfig storeTabConfig) {
        if (storeTabConfig == null) {
            ECExceptionMonitor.ensureNotReachHere(new Throwable("onFetchDynamicTabData tabConfig is empty"));
            return;
        }
        C599420NWf c599420NWf = (C599420NWf) ((LinkedHashMap) this.LJII).get(Integer.valueOf(storeTabConfig.getTabId()));
        if (c599420NWf != null) {
            c599420NWf.LIZJ = Long.valueOf(System.currentTimeMillis());
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder("", Boolean.FALSE);
        if (context instanceof MutableContextWrapper) {
            while (!(context instanceof Activity) && (context instanceof ContextWrapper)) {
                context = ((ContextWrapper) context).getBaseContext();
                Intrinsics.checkNotNullExpressionValue(context, "getBaseContext(...)");
            }
        }
        Unit unit = null;
        if (!(context instanceof Activity)) {
            context = null;
        }
        btmItemBuilder.withBtmPage(context);
        JSONObject jSONObjectCreateBtmChain = btmSDK.createBtmChain(btmItemBuilder.build());
        try {
            C0NVT c0nvt = this.LJIIJJI;
            if (c0nvt != null) {
                String string = JSONObjectProtectorUtils.getString(jSONObjectCreateBtmChain, "btm");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                c0nvt.LIZ("btm", string);
            }
            C0NVT c0nvt2 = this.LJIIJJI;
            if (c0nvt2 != null) {
                String string2 = JSONObjectProtectorUtils.getString(jSONObjectCreateBtmChain, "btm_pre");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                c0nvt2.LIZ("btm_pre", string2);
            }
            C0NVT c0nvt3 = this.LJIIJJI;
            if (c0nvt3 != null) {
                String string3 = JSONObjectProtectorUtils.getString(jSONObjectCreateBtmChain, "btm_ppre");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                c0nvt3.LIZ("btm_ppre", string3);
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.lif.ECStorePerfMonitor", "ores3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJI(StoreTabConfig storeTabConfig) throws JSONException {
        Integer numValueOf;
        C0NVT c0nvt;
        ECStoreParam eCStoreParam = this.LIZIZ;
        if (eCStoreParam != null) {
            Map<Integer, C599410NWe> map = this.LJIIIIZZ;
            if (storeTabConfig != null) {
                numValueOf = Integer.valueOf(storeTabConfig.getTabId());
            } else {
                numValueOf = null;
            }
            C599410NWe c599410NWe = (C599410NWe) TypeIntrinsics.asMutableMap(map).remove(numValueOf);
            if (c599410NWe != null && (c0nvt = this.LJIIJJI) != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("t_filter_click", c599410NWe.LIZ);
                jSONObject.put("t_request_start", c599410NWe.LIZIZ);
                jSONObject.put("t_request_end", c599410NWe.LIZJ);
                jSONObject.put("t_page_show", System.currentTimeMillis());
                ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                if (eCAppInfoService.isLocalTest() || eCAppInfoService.isDebug()) {
                    jSONObject.put("debug_filter_total_duration", System.currentTimeMillis() - c599410NWe.LIZ);
                    jSONObject.put("debug_filter_api_duration", c599410NWe.LIZJ - c599410NWe.LIZIZ);
                    jSONObject.put("debug_filter_render_duration", System.currentTimeMillis() - c599410NWe.LIZJ);
                }
                JSONObject jSONObject2 = c599410NWe.LIZLLL;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                String str = c599410NWe.LJ;
                if (str != null) {
                    C467601l9.LIZ(str, jSONObject2);
                }
                C0NVT.LIZJ(c0nvt, "ec_perf_duration_shop_product", storeTabConfig, eCStoreParam, jSONObject2, jSONObject, 32);
            }
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJ(int i, ECHybridListAdapter listAdapter) {
        Intrinsics.checkNotNullParameter(listAdapter, "listAdapter");
    }

    @Override // X.InterfaceC599510NWo
    public final void LJFF(C598120NRf c598120NRf, long j) {
        if (c598120NRf == null) {
            return;
        }
        C599420NWf c599420NWf = (C599420NWf) ((LinkedHashMap) this.LJII).get(Integer.valueOf(c598120NRf.hashCode()));
        if (c599420NWf != null) {
            c599420NWf.LIZ = j;
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIILIIL(Context context, ECStoreParam storeParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LIZJ = System.currentTimeMillis();
        this.LIZLLL = string;
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIIZI(int i, int i2) {
        StoreTabConfig storeTabConfig = (StoreTabConfig) ((LinkedHashMap) this.LJI).get(Integer.valueOf(i));
        if (storeTabConfig != null && !storeTabConfig.getDefaultSelected()) {
            this.LIZJ = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIZ(StoreTabConfig tabConfig, Map<String, Object> metaInfo) {
        long j;
        long jLongValue;
        Long l;
        Long l2;
        Intrinsics.checkNotNullParameter(tabConfig, "tabConfig");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        C599420NWf c599420NWf = (C599420NWf) ((LinkedHashMap) this.LJII).get(Integer.valueOf(tabConfig.getTabId()));
        long jLongValue2 = -1;
        if (c599420NWf != null) {
            j = c599420NWf.LIZIZ;
        } else {
            j = -1;
        }
        metaInfo.put("monitor_start_time", Long.valueOf(j));
        metaInfo.put("monitor_total_start_time", Long.valueOf(this.LIZJ));
        if (tabConfig.isFetchDynamicTabInitialData()) {
            C599420NWf c599420NWf2 = (C599420NWf) ((LinkedHashMap) this.LJII).get(Integer.valueOf(tabConfig.getTabId()));
            if (c599420NWf2 != null && (l2 = c599420NWf2.LIZJ) != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = -1;
            }
        } else {
            jLongValue = this.LJ;
        }
        metaInfo.put("monitor_fetch_start_time", Long.valueOf(jLongValue));
        if (tabConfig.isFetchDynamicTabInitialData()) {
            C599420NWf c599420NWf3 = (C599420NWf) ((LinkedHashMap) this.LJII).get(Integer.valueOf(tabConfig.getTabId()));
            if (c599420NWf3 != null && (l = c599420NWf3.LIZLLL) != null) {
                jLongValue2 = l.longValue();
            }
        } else {
            jLongValue2 = this.LJFF;
        }
        metaInfo.put("monitor_fetch_end_time", Long.valueOf(jLongValue2));
        metaInfo.put("monitor_enter_type", Integer.valueOf(!tabConfig.getDefaultSelected() ? 1 : 0));
    }

    @Override // X.InterfaceC599510NWo
    public void onBizEvent(String str, Map<String, ? extends Object> map, JSONObject jSONObject) {
        C0NWV.onBizEvent(this, str, map, jSONObject);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIIL(StoreTabConfig storeTabConfig, JSONObject filterParams, String str) {
        Intrinsics.checkNotNullParameter(filterParams, "filterParams");
        if (storeTabConfig == null) {
            return;
        }
        Map<Integer, C599410NWe> map = this.LJIIIIZZ;
        Integer numValueOf = Integer.valueOf(storeTabConfig.getTabId());
        C599410NWe c599410NWe = new C599410NWe();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c599410NWe.LIZ = jCurrentTimeMillis;
        c599410NWe.LIZIZ = jCurrentTimeMillis;
        c599410NWe.LIZLLL = filterParams;
        c599410NWe.LJ = str;
        map.put(numValueOf, c599410NWe);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJIIJI(ECStoreParam storeParam, C0NXQ infoData, CommerceBaseResponse response) {
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Intrinsics.checkNotNullParameter(infoData, "infoData");
        Intrinsics.checkNotNullParameter(response, "response");
        C0NVT c0nvt = this.LJIIJJI;
        if (c0nvt != null && (map = infoData.LJIIL) != null) {
            c0nvt.LIZ.putAll(map);
        }
        Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
        ECTaskManager eCTaskManagerLIZ = C0NRZ.LIZ();
        ALambdaS288S0300000_14 aLambdaS288S0300000_14 = new ALambdaS288S0300000_14(response, this, storeParam, 28);
        eCTaskManagerLIZ.getClass();
        ECTaskManager.LIZJ(aLambdaS288S0300000_14);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJJIL(ECStoreParam storeParam, C598100NRd tabData, CommerceBaseResponse response) {
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Intrinsics.checkNotNullParameter(tabData, "tabData");
        Intrinsics.checkNotNullParameter(response, "response");
        C0NVT c0nvt = this.LJIIJJI;
        if (c0nvt != null && (map = tabData.LJ) != null) {
            c0nvt.LIZ.putAll(map);
        }
        Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
        ECTaskManager eCTaskManagerLIZ = C0NRZ.LIZ();
        ALambdaS133S0400000_14 aLambdaS133S0400000_14 = new ALambdaS133S0400000_14(response, storeParam, tabData, this, 6);
        eCTaskManagerLIZ.getClass();
        ECTaskManager.LIZJ(aLambdaS133S0400000_14);
    }

    @Override // X.InterfaceC599510NWo
    public final void LJIJJLI(ECStoreViewModel viewModel, ECStoreParam storeParam, int i) throws JSONException {
        Object obj;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Lazy<ECStoreDataManager> lazy = ECStoreDataManager.LIZJ;
        ECStoreDataManager eCStoreDataManagerLIZ = C598980NUn.LIZ();
        String uniqueId = ShopHelper.LIZLLL(storeParam);
        eCStoreDataManagerLIZ.getClass();
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        ECStoreTabKitAPIDataCacheManager eCStoreTabKitAPIDataCacheManagerLIZLLL = eCStoreDataManagerLIZ.LIZLLL();
        eCStoreTabKitAPIDataCacheManagerLIZLLL.getClass();
        if ((eCStoreTabKitAPIDataCacheManagerLIZLLL.LIZIZ.get(uniqueId) != null || eCStoreTabKitAPIDataCacheManagerLIZLLL.LIZJ.get(uniqueId) != null) && eCStoreTabKitAPIDataCacheManagerLIZLLL.LIZLLL.get(uniqueId) != null) {
            Triple<ECShopHeadInfoBlock, Long, ShopAPIPreloadConfig> triple = eCStoreTabKitAPIDataCacheManagerLIZLLL.LIZJ.get(uniqueId);
            Triple<ECStoreHomeTabResponseTabkit, Long, ShopAPIPreloadConfig> triple2 = eCStoreTabKitAPIDataCacheManagerLIZLLL.LIZLLL.get(uniqueId);
            ShopAPIPreloadConfig third = triple.getThird();
            if (System.currentTimeMillis() - (triple.getSecond().longValue() + (C337620D5h.LJFF(0, third.getValidDur()) * 1000)) > 120000) {
                eCStoreTabKitAPIDataCacheManagerLIZLLL.LIZJ.remove(uniqueId);
                eCStoreTabKitAPIDataCacheManagerLIZLLL.LIZLLL.remove(uniqueId);
            } else if (Intrinsics.areEqual(third.getEnableReinitValid(), Boolean.TRUE)) {
                third.setEnableReinitValid(Boolean.FALSE);
                third.setValidDur(third.getReinitValidDur());
                LruCache<String, Triple<ECShopHeadInfoBlock, Long, ShopAPIPreloadConfig>> lruCache = eCStoreTabKitAPIDataCacheManagerLIZLLL.LIZJ;
                lruCache.put(uniqueId, new Triple<>(lruCache.get(uniqueId).getFirst(), Long.valueOf(System.currentTimeMillis()), third));
                eCStoreTabKitAPIDataCacheManagerLIZLLL.LIZLLL.put(uniqueId, new Triple<>(triple2.getFirst(), Long.valueOf(System.currentTimeMillis()), third));
            }
        }
        Object value = null;
        boolean durationReported = false;
        boolean z = false;
        for (Map.Entry entry : ((LinkedHashMap) this.LJI).entrySet()) {
            if (((StoreTabConfig) entry.getValue()).getDefaultSelected()) {
                durationReported = ((StoreTabConfig) entry.getValue()).getDurationReported();
                value = entry.getValue();
            } else if (!z && !((StoreTabConfig) entry.getValue()).getDurationReported()) {
                z = false;
            } else {
                z = true;
            }
        }
        C0NVT c0nvt = this.LJIIJJI;
        if (c0nvt != null) {
            StoreTabConfig storeTabConfig = (StoreTabConfig) value;
            JSONObject jSONObject = new JSONObject();
            String str = ProfileManager.VERSION;
            if (!durationReported) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            jSONObject.put("ec_perf_duration_shop_default_reported", obj);
            if (!z) {
                str = "0";
            }
            jSONObject.put("ec_perf_duration_shop_switch_reported", str);
            jSONObject.put("stay_duration", System.currentTimeMillis() - this.LJIIIZ.LIZ);
            C0NVT.LIZJ(c0nvt, "ec_perf_shop_page_destory", storeTabConfig, storeParam, jSONObject, null, 48);
        }
    }

    public static void LJJJJJ(ECStorePerfMonitor eCStorePerfMonitor, C358040Du3 c358040Du3, StoreTabConfig storeTabConfig, ECStoreParam eCStoreParam) {
        C0NVT c0nvt = eCStorePerfMonitor.LJIIJJI;
        if (c0nvt != null) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, Object> entry : c358040Du3.LIZJ.LIZ().entrySet()) {
                try {
                    Result.m1866constructorimpl(jSONObject.put(entry.getKey(), entry.getValue()));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.lif.ECStorePerfMonitor", "rnet1per2e", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry<String, Object> entry2 : c358040Du3.LIZ.LIZ().entrySet()) {
                try {
                    Result.m1866constructorimpl(jSONObject2.put(entry2.getKey(), entry2.getValue()));
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.sh.sto.lif.ECStorePerfMonitor", "rnet1per2e", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
            for (Map.Entry<String, Object> entry3 : c358040Du3.LIZIZ.LIZ().entrySet()) {
                try {
                    Result.m1866constructorimpl(jSONObject2.put(entry3.getKey(), entry3.getValue()));
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.a.sh.sto.lif.ECStorePerfMonitor", "rnet1per2e", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th3));
                }
            }
            C0NVT.LIZJ(c0nvt, "ec_perf_duration_shop_net", storeTabConfig, eCStoreParam, jSONObject, jSONObject2, 32);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJIL(Context context, ECStoreParam storeParam, JSONObject jSONObject, PageType pageType) {
        JSONObject jSONObject2;
        String strOptString;
        C0NVT c0nvt;
        C0NVT c0nvt2;
        C0NVT c0nvt3;
        C0NVT c0nvt4;
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZIZ = storeParam;
        this.LJIIJJI = C0NVU.LIZIZ(Long.valueOf(storeParam.getLifecycleMonitorId()));
        this.LJIIIZ.LIZJ = System.currentTimeMillis();
        C0NVT c0nvt5 = this.LJIIJJI;
        if (c0nvt5 != null) {
            c0nvt5.LIZ("sec_shop_id", storeParam.getSecShopId());
        }
        C0NVT c0nvt6 = this.LJIIJJI;
        if (c0nvt6 != null) {
            c0nvt6.LIZ("entrance_location", storeParam.getEntranceLocation());
        }
        C0NVT c0nvt7 = this.LJIIJJI;
        if (c0nvt7 != null) {
            c0nvt7.LIZ("entrance_class_name", this.LIZ);
        }
        if (jSONObject != null) {
            String strOptString2 = jSONObject.optString("enable_common_ad_track");
            if (strOptString2 != null && (c0nvt4 = this.LJIIJJI) != null) {
                c0nvt4.LIZ("enable_common_ad_track", strOptString2);
            }
            String strOptString3 = jSONObject.optString("is_from_ad");
            if (strOptString3 != null && (c0nvt3 = this.LJIIJJI) != null) {
                c0nvt3.LIZ("is_from_ad", strOptString3);
            }
            String strOptString4 = jSONObject.optString("creative_id");
            if (strOptString4 != null && (c0nvt2 = this.LJIIJJI) != null) {
                c0nvt2.LIZ("creative_id", strOptString4);
            }
            String strOptString5 = jSONObject.optString("log_extra");
            if (strOptString5 != null && (jSONObject2 = StringExtensionsKt.toJSONObject(strOptString5)) != null && (strOptString = jSONObject2.optString("rit")) != null && (c0nvt = this.LJIIJJI) != null) {
                c0nvt.LIZ("ad_rit", strOptString);
            }
        }
        C0NVT c0nvt8 = this.LJIIJJI;
        if (c0nvt8 != null) {
            C0NVT.LIZJ(c0nvt8, "ec_perf_page_start_store", null, storeParam, null, null, 58);
        }
    }

    @Override // X.InterfaceC599510NWo
    public final void LJJIJLIJ(ECStoreViewModel viewModel, final StoreTabConfig storeTabConfig, final ECStoreParam storeParam, final JSONObject jSONObject, final JSONObject jSONObject2, boolean z) {
        Object objValueOf;
        long jCurrentTimeMillis;
        long jLongValue;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(storeParam, "storeParam");
        C599390NWc c599390NWc = this.LJIIIZ;
        Object obj = null;
        if (jSONObject2 == null) {
            objValueOf = null;
        } else {
            try {
                objValueOf = Long.valueOf(jSONObject2.optLong("t_page_show"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.lif.ECStorePerfMonitor", "grea1pagssta8", "java/lang/Throwable", ProfileManager.VERSION);
                objValueOf = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objValueOf);
            }
        }
        Result.m1866constructorimpl(objValueOf);
        if (!Result.m1872isFailureimpl(objValueOf)) {
            obj = objValueOf;
        }
        Long l = (Long) obj;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = -1;
        }
        c599390NWc.LJIIZILJ = jLongValue;
        this.LJIIIZ.LJIJI = ((Boolean) viewModel.R4.getValue()).booleanValue();
        if (z) {
            return;
        }
        C599390NWc c599390NWc2 = this.LJIIIZ;
        c599390NWc2.LJIJ = c599390NWc2.LJIIZILJ;
        Lazy<ECTaskManager> lazy = ECTaskManager.LIZIZ;
        C0NRZ.LIZ().LIZ(storeParam.getLifecycleMonitorId(), TaskPriority.AFTER_FIRST_SCREEN_IDLE, new Function0<Unit>() { // from class: com.bytedance.android.shopping.store.lifecycle.ECStorePerfMonitor$onPageShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x0255  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0370  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x02c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:67:0x0319 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 901
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.store.lifecycle.ECStorePerfMonitor$onPageShow$1.invoke():java.lang.Object");
            }
        });
    }
}
