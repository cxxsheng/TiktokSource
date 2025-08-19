package com.bytedance.locallife.pdp.aheadload;

import X.C028M;
import X.C1276160jCl;
import X.C1279420jI1;
import X.C1534040puh;
import X.C16R5;
import X.C16RG;
import X.C16RK;
import X.C1910780ziL;
import X.C1915230zpW;
import X.C1915270zpa;
import X.C1915600zq7;
import X.C1915720zqJ;
import X.C1917390zt0;
import X.C1GFA;
import X.C20820316So;
import X.InterfaceC1916910zsE;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.locallife.cube.api.config.CubeContext;
import com.bytedance.locallife.cube.api.i.ICubeListener;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.cube.api.model.CubeLynxError;
import com.bytedance.locallife.cube.api.model.DelegateStatus;
import com.bytedance.locallife.dito.common.settings.DitoCommonSettings;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.pdp.opt.GoodsLynxTimingApiManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS167S1100000_42;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AheadLoadLynxManager {
    public final AtomicInteger LIZ;
    public final C16RG LIZIZ;
    public final InterfaceC1916910zsE LIZJ;
    public final ConcurrentHashMap<String, IPoiLynxKitDelegate> LIZLLL;
    public final ConcurrentHashMap<String, List<ICubeListener>> LJ;
    public final ConcurrentHashMap<String, C1910780ziL> LJFF;
    public final C1276160jCl<String> LJI;
    public final C1276160jCl<String> LJII;
    public final Map<String, String> LJIIIIZZ;
    public final Map<String, CubeInternalSchemaModel> LJIIIZ;
    public final Map<String, Object> LJIIJ;
    public final List<String> LJIIJJI;
    public final List<String> LJIIL;
    public Disposable LJIILIIL;
    public DitoPage LJIILJJIL;

    public final Map<String, Object> LIZIZ(String str) {
        String pageId;
        DitoPageInfo pageInfo;
        String pageKey;
        DitoPageInfo pageInfo2;
        DitoPageInfo pageInfo3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("dito_node_tag", str);
        DitoPage ditoPage = this.LJIILJJIL;
        String id = null;
        if (ditoPage != null && (pageInfo3 = ditoPage.getPageInfo()) != null) {
            id = pageInfo3.getId();
        }
        String str2 = "";
        if (id == null) {
            id = "";
        }
        linkedHashMap.put("dito_page_entity_id", id);
        DitoPage ditoPage2 = this.LJIILJJIL;
        if (ditoPage2 == null || (pageInfo2 = ditoPage2.getPageInfo()) == null || (pageId = pageInfo2.getPageId()) == null) {
            pageId = "";
        }
        linkedHashMap.put("dito_page_id", pageId);
        DitoPage ditoPage3 = this.LJIILJJIL;
        if (ditoPage3 != null && (pageInfo = ditoPage3.getPageInfo()) != null && (pageKey = pageInfo.getPageKey()) != null) {
            str2 = pageKey;
        }
        linkedHashMap.put("dito_page_key", str2);
        return linkedHashMap;
    }

    public AheadLoadLynxManager(AtomicInteger successfulRequestCount, C16RG page, InterfaceC1916910zsE goodsDetailBizContext) {
        Intrinsics.checkNotNullParameter(successfulRequestCount, "successfulRequestCount");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(goodsDetailBizContext, "goodsDetailBizContext");
        this.LIZ = successfulRequestCount;
        this.LIZIZ = page;
        this.LIZJ = goodsDetailBizContext;
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = new ConcurrentHashMap<>();
        this.LJFF = new ConcurrentHashMap<>();
        this.LJI = new C1276160jCl<>();
        this.LJII = new C1276160jCl<>();
        this.LJIIIIZZ = new LinkedHashMap();
        this.LJIIIZ = new LinkedHashMap();
        this.LJIIJ = new LinkedHashMap();
        this.LJIIJJI = new ArrayList();
        this.LJIIL = new ArrayList();
    }

    public final void LIZJ(DitoViewModel ditoViewModel, String str, DitoNode ditoNode) {
        String str2;
        JsonObject jsonObject;
        this.LJI.add(str);
        Map<String, String> template = ditoNode.getTemplate();
        String str3 = "";
        if (template == null || (str2 = template.get("url")) == null) {
            str2 = "";
        }
        List<String> list = C028M.LIZ;
        Pair[] pairArr = new Pair[1];
        String str4 = ditoViewModel.z.get("dito_trace_session_id");
        if (str4 == null) {
            str4 = "";
        }
        pairArr[0] = TuplesKt.to("trace_session_id", str4);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (C1534040puh.LIZ()) {
            mapMutableMapOf.put("cube_data_direct_pass", ProfileManager.VERSION);
        }
        String strLIZ = C028M.LIZ(str2, mapMutableMapOf);
        if (strLIZ != null) {
            str3 = strLIZ;
        }
        this.LJIIIIZZ.put(str, str3);
        C1GFA c1gfa = C1GFA.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1gfa.getClass();
        CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFA.LIZLLL(jCurrentTimeMillis, str3);
        this.LJIIIZ.put(str, cubeInternalSchemaModelLIZLLL);
        IPoiLynxKitDelegate iPoiLynxKitDelegateEK = this.LIZIZ.EK(cubeInternalSchemaModelLIZLLL, new ALambdaS167S1100000_42(this, str, 2));
        if (iPoiLynxKitDelegateEK != null) {
            this.LIZLLL.put(str, iPoiLynxKitDelegateEK);
        }
        try {
            Map<String, Object> map = this.LJIIJ;
            Gson gson = ditoViewModel.f7976m;
            C1279420jI1 data = ditoNode.getData();
            if (data != null) {
                jsonObject = data.LIZ;
            } else {
                jsonObject = null;
            }
            map.put(str, gson.fromJson((JsonElement) jsonObject, Object.class));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.pd.ahe2.ahe3", "salycari", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LIZ(DitoViewModel ditoViewModel, Map.Entry<String, DitoNode> entry, int i) {
        DelegateStatus delegateStatusLIZ;
        final boolean z;
        String key = entry.getKey();
        final DitoNode value = entry.getValue();
        String str = (String) ((LinkedHashMap) this.LJIIIIZZ).get(key);
        CubeInternalSchemaModel cubeInternalSchemaModel = (CubeInternalSchemaModel) ((LinkedHashMap) this.LJIIIZ).get(key);
        final IPoiLynxKitDelegate iPoiLynxKitDelegate = this.LIZLLL.get(key);
        Object obj = ((LinkedHashMap) this.LJIIJ).get(key);
        if (obj != null && cubeInternalSchemaModel != null && iPoiLynxKitDelegate != null && iPoiLynxKitDelegate.getCubeContext().LIZ() != DelegateStatus.DESTROYED) {
            CubeContext cubeContext = iPoiLynxKitDelegate.getCubeContext();
            if (cubeContext != null) {
                delegateStatusLIZ = cubeContext.LIZ();
            } else {
                delegateStatusLIZ = null;
            }
            if (delegateStatusLIZ != DelegateStatus.INIT) {
                z = true;
                C1GFA c1gfa = C1GFA.LIZ;
                AheadLoadLynxManager$doLoadNow$1$1 aheadLoadLynxManager$doLoadNow$1$1 = (AheadLoadLynxManager$doLoadNow$1$1) new Function1<String, String>() { // from class: com.bytedance.locallife.pdp.aheadload.AheadLoadLynxManager$doLoadNow$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ String invoke(String str2) {
                        String schema = str2;
                        Intrinsics.checkNotNullParameter(schema, "schema");
                        List<String> list = C028M.LIZ;
                        String strLIZ = C028M.LIZ(schema, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("preload", "0")));
                        if (strLIZ != null) {
                            return strLIZ;
                        }
                        return schema;
                    }
                };
                c1gfa.getClass();
                C1GFA.LIZ(cubeInternalSchemaModel, aheadLoadLynxManager$doLoadNow$1$1);
            } else {
                z = false;
            }
            final C1910780ziL c1910780ziL = new C1910780ziL();
            this.LJFF.put(key, c1910780ziL);
            ICubeListener.Base base = new ICubeListener.Base(value, c1910780ziL) { // from class: X.0zpL
                public final DitoNode a;
                public final C1910780ziL b;
                public final boolean c;

                @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
                public final void onDataUpdated(CubeContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    LIZ(null, context, null);
                }

                @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
                public final void onLoadSuccess(CubeContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    LIZ(null, context, null);
                }

                @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
                public final void loadTemplateError(Throwable th) {
                    String message;
                    C1910780ziL c1910780ziL2 = this.b;
                    if (th == null || (message = th.getMessage()) == null) {
                        message = "load template failed";
                    }
                    C1910160zhL.LJFF(c1910780ziL2, message, "load_template_failed");
                }

                @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
                public final void onBeforeUpdateData(Map<String, Object> data) {
                    Map<String, Object> btmParams;
                    Intrinsics.checkNotNullParameter(data, "data");
                    if (this.c && (btmParams = this.a.getBtmParams()) != null) {
                        data.put("btmParams", btmParams);
                    }
                }

                @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
                public final void onLoadUriSucceed(String uri, CubeContext context) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(context, "context");
                    LIZ(null, context, null);
                }

                @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
                public final void onReceivedError(CubeContext context, CubeLynxError cubeLynxError) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    LIZ("lynx_error", context, cubeLynxError);
                }

                {
                    Intrinsics.checkNotNullParameter(value, "ditoNode");
                    Intrinsics.checkNotNullParameter(c1910780ziL, "customComponentStats");
                    this.a = value;
                    this.b = c1910780ziL;
                    this.c = DitoCommonSettings.LIZ().getEnableBtmParamsToLynxData();
                }

                @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
                public final void onLoadUriFailed(String uri, CubeContext context, Throwable cause) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(cause, "cause");
                    LIZ("load_uri_failed", context, cause);
                }

                public final void LIZ(String str2, CubeContext cubeContext2, Throwable th) {
                    Long lValueOf;
                    Map<String, ? extends Object> map = this.b.LIZ;
                    if (map == null || !map.containsKey("geckoId")) {
                        C1910780ziL c1910780ziL2 = this.b;
                        Pair[] pairArr = new Pair[2];
                        ResourceInfo resourceInfo = cubeContext2.LJIILLIIL;
                        String statisticFrom = null;
                        if (resourceInfo != null) {
                            lValueOf = Long.valueOf(resourceInfo.getVersion());
                        } else {
                            lValueOf = null;
                        }
                        pairArr[0] = TuplesKt.to("geckoId", lValueOf);
                        ResourceInfo resourceInfo2 = cubeContext2.LJIILLIIL;
                        if (resourceInfo2 != null) {
                            statisticFrom = resourceInfo2.getStatisticFrom();
                        }
                        pairArr[1] = TuplesKt.to("resFrom", statisticFrom);
                        c1910780ziL2.LIZ = MapsKt__MapsKt.mapOf(pairArr);
                    }
                    if (th != null) {
                        String str3 = "";
                        if (th instanceof CubeLynxError) {
                            C1910780ziL c1910780ziL3 = this.b;
                            String message = th.getMessage();
                            if (message != null) {
                                str3 = message;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("lynx_");
                            sb.append(((CubeLynxError) th).getErrorCode());
                            C1910160zhL.LJFF(c1910780ziL3, str3, StringBuilderCache.release(sb));
                            return;
                        }
                        C1910780ziL c1910780ziL4 = this.b;
                        String message2 = th.getMessage();
                        if (message2 != null) {
                            str3 = message2;
                        }
                        C1910160zhL.LJFF(c1910780ziL4, str3, str2);
                    }
                }
            };
            C20820316So c20820316So = new C20820316So(ditoViewModel, key, value, i);
            final C16RK c16rk = this.LIZJ.r0().D4;
            ICubeListener.Base base2 = new ICubeListener.Base(z, c16rk) { // from class: X.16Sp
                public final boolean a;
                public final C16RN b;
                public final AtomicBoolean c;

                @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
                public final void onLoadSuccess(CubeContext context) {
                    String statisticFrom;
                    Intrinsics.checkNotNullParameter(context, "context");
                    super.onLoadSuccess(context);
                    this.c.set(true);
                    C16RN c16rn = this.b;
                    ResourceInfo resourceInfo = context.LJIILLIIL;
                    if (resourceInfo != null) {
                        statisticFrom = resourceInfo.getStatisticFrom();
                    } else {
                        statisticFrom = null;
                    }
                    c16rn.LIZ(statisticFrom);
                }

                @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
                public final void onPageUpdate(CubeContext context) {
                    String statisticFrom;
                    Intrinsics.checkNotNullParameter(context, "context");
                    super.onPageUpdate(context);
                    if (this.a && this.c.compareAndSet(false, true)) {
                        C16RN c16rn = this.b;
                        ResourceInfo resourceInfo = context.LJIILLIIL;
                        if (resourceInfo != null) {
                            statisticFrom = resourceInfo.getStatisticFrom();
                        } else {
                            statisticFrom = null;
                        }
                        c16rn.LIZ(statisticFrom);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(c16rk, "renderStateManager");
                    this.a = z;
                    this.b = c16rk;
                    this.c = new AtomicBoolean(false);
                }
            };
            ICubeListener.Base base3 = new ICubeListener.Base() { // from class: X.16SC
                @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
                public final void onFirstScreen(CubeContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    super.onFirstScreen(context);
                    iPoiLynxKitDelegate.syncFlush();
                }
            };
            iPoiLynxKitDelegate.addCubeListener(base);
            iPoiLynxKitDelegate.addCubeListener(c20820316So);
            iPoiLynxKitDelegate.addCubeListener(base2);
            iPoiLynxKitDelegate.addCubeListener(base3);
            this.LJ.put(key, CollectionsKt__CollectionsKt.listOf((Object[]) new ICubeListener.Base[]{base, c20820316So, base2, base3}));
            c20820316So.e = SystemClock.elapsedRealtime();
            iPoiLynxKitDelegate.setOnSizeChangedListener(new ALambdaS567S0200000_42(c20820316So, iPoiLynxKitDelegate, 10));
            String str2 = "";
            if (str == null) {
                str = "";
            }
            C1915270zpa.LIZ(str, iPoiLynxKitDelegate);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str3 = ditoViewModel.z.get("dito_trace_session_id");
            if (str3 == null) {
                str3 = "";
            }
            linkedHashMap.put("trace_session_id", str3);
            linkedHashMap.put("pageQueryItems", ditoViewModel.B);
            C1915600zq7 c1915600zq7LIZLLL = C1915230zpW.LIZLLL(ditoViewModel.d);
            if ((c1915600zq7LIZLLL != null && c1915600zq7LIZLLL.LIZJ()) || C1915720zqJ.LIZ(str3)) {
                linkedHashMap.put("preloadImgToMem", 1);
            }
            linkedHashMap.put("imageSimpleCache", 1);
            linkedHashMap.putAll(LIZIZ(key));
            C16R5.LIZ(linkedHashMap);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            String str4 = ditoViewModel.z.get("dito_trace_session_id");
            if (str4 != null) {
                str2 = str4;
            }
            linkedHashMap2.put("trace_session_id", str2);
            linkedHashMap2.put("rawData", obj);
            linkedHashMap2.put("render_from_cache_data", "0");
            linkedHashMap2.put("goods_detail_container_inject_native_item", this.LIZIZ.Qc());
            linkedHashMap2.put("init_open_time", String.valueOf((System.currentTimeMillis() - SystemClock.elapsedRealtime()) + this.LIZIZ.Ca()));
            GoodsLynxTimingApiManager.LIZ(linkedHashMap2, GoodsLynxTimingApiManager.FLAG.COMMON);
            if (z) {
                linkedHashMap2.put("preload", Boolean.FALSE);
                GoodsLynxTimingApiManager.LIZ(linkedHashMap2, GoodsLynxTimingApiManager.FLAG.PRELOAD);
                C1917390zt0.LIZ(Intrinsics.areEqual(this.LIZJ.g1().E3().LIZIZ().LIZLLL(), Boolean.TRUE), iPoiLynxKitDelegate, cubeInternalSchemaModel, linkedHashMap2, linkedHashMap);
            } else {
                iPoiLynxKitDelegate.updateGlobalProps(linkedHashMap, cubeInternalSchemaModel);
                iPoiLynxKitDelegate.load(cubeInternalSchemaModel, new ALambdaS510S0200000_37((Map) linkedHashMap2, (Map<String, Object>) ditoViewModel, (DitoViewModel) 40));
            }
        }
    }
}
