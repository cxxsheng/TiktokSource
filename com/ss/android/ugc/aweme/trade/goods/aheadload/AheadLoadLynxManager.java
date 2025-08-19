package com.ss.android.ugc.aweme.trade.goods.aheadload;

import X.C028L;
import X.C1279410jI0;
import X.C1534250pv2;
import X.C16RF;
import X.C16RH;
import X.C1910770ziK;
import X.C1915260zpZ;
import X.C1915560zq3;
import X.C1915610zq8;
import X.C1918310zuU;
import X.C1GFB;
import X.C20820216Sn;
import X.InterfaceC1918100zu9;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxError;
import com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.trade.goods.img.GoodsDetailImagePreloader;
import com.ss.android.ugc.aweme.trade.goods.opt.GoodsLynxTimingApiManager;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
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
    public final C16RH LIZIZ;
    public final InterfaceC1918100zu9 LIZJ;
    public final ConcurrentHashMap<String, IPoiLynxKitDelegate> LIZLLL;
    public final ConcurrentHashMap<String, List<ICubeListener>> LJ;
    public final ConcurrentHashMap<String, C1910770ziK> LJFF;
    public final ConcurrentHashSet<String> LJI;
    public final ConcurrentHashSet<String> LJII;
    public final Map<String, String> LJIIIIZZ;
    public final Map<String, CubeInternalSchemaModel> LJIIIZ;
    public final Map<String, Object> LJIIJ;
    public final List<String> LJIIJJI;
    public final List<String> LJIIL;
    public Disposable LJIILIIL;
    public DitoPage LJIILJJIL;

    public final Map<String, Object> LIZJ(String str) {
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094 A[PHI: r1
      0x0094: PHI (r1v13 java.lang.String) = (r1v12 java.lang.String), (r1v15 java.lang.String) binds: [B:28:0x0092, B:26:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r18, com.bytedance.ies.ugc.aweme.dito.data.DitoPage r19) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.aheadload.AheadLoadLynxManager.LIZ(com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel, com.bytedance.ies.ugc.aweme.dito.data.DitoPage):void");
    }

    public AheadLoadLynxManager(AtomicInteger successfulRequestCount, C16RH page, InterfaceC1918100zu9 goodsDetailBizContext) {
        Intrinsics.checkNotNullParameter(successfulRequestCount, "successfulRequestCount");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(goodsDetailBizContext, "goodsDetailBizContext");
        this.LIZ = successfulRequestCount;
        this.LIZIZ = page;
        this.LIZJ = goodsDetailBizContext;
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = new ConcurrentHashMap<>();
        this.LJFF = new ConcurrentHashMap<>();
        this.LJI = new ConcurrentHashSet<>();
        this.LJII = new ConcurrentHashSet<>();
        this.LJIIIIZZ = new LinkedHashMap();
        this.LJIIIZ = new LinkedHashMap();
        this.LJIIJ = new LinkedHashMap();
        this.LJIIJJI = new ArrayList();
        this.LJIIL = new ArrayList();
    }

    public final void LIZLLL(DitoViewModel ditoViewModel, String str, DitoNode ditoNode) {
        String str2;
        this.LJI.add(str);
        Map<String, String> template = ditoNode.getTemplate();
        String str3 = "";
        if (template == null || (str2 = template.get("url")) == null) {
            str2 = "";
        }
        List<String> list = C028L.LIZ;
        Pair[] pairArr = new Pair[1];
        String str4 = ditoViewModel.y.get("dito_trace_session_id");
        if (str4 == null) {
            str4 = "";
        }
        pairArr[0] = TuplesKt.to("trace_session_id", str4);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (C1534250pv2.LIZ()) {
            mapMutableMapOf.put("cube_data_direct_pass", ProfileManager.VERSION);
        }
        JsonObject jsonObject = null;
        String strLIZ = C028L.LIZ(str2, mapMutableMapOf, null, 12);
        if (strLIZ != null) {
            str3 = strLIZ;
        }
        this.LJIIIIZZ.put(str, str3);
        C1GFB c1gfb = C1GFB.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1gfb.getClass();
        CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFB.LIZLLL(jCurrentTimeMillis, str3);
        this.LJIIIZ.put(str, cubeInternalSchemaModelLIZLLL);
        IPoiLynxKitDelegate iPoiLynxKitDelegateKZ = this.LIZIZ.kZ(cubeInternalSchemaModelLIZLLL, new ALambdaS167S1100000_42(this, str, 24));
        if (iPoiLynxKitDelegateKZ != null) {
            this.LIZLLL.put(str, iPoiLynxKitDelegateKZ);
        }
        try {
            Map<String, Object> map = this.LJIIJ;
            Gson gson = ditoViewModel.n;
            C1279410jI0 data = ditoNode.getData();
            if (data != null) {
                jsonObject = data.LIZ;
            }
            map.put(str, gson.fromJson((JsonElement) jsonObject, Object.class));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.ahe2.ahe3", "salycari", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LIZIZ(DitoViewModel ditoViewModel, Map.Entry<String, DitoNode> entry, int i) {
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
                C1GFB c1gfb = C1GFB.LIZ;
                AheadLoadLynxManager$doLoadNow$1$1 aheadLoadLynxManager$doLoadNow$1$1 = (AheadLoadLynxManager$doLoadNow$1$1) new Function1<String, String>() { // from class: com.ss.android.ugc.aweme.trade.goods.aheadload.AheadLoadLynxManager$doLoadNow$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ String invoke(String str2) {
                        String schema = str2;
                        Intrinsics.checkNotNullParameter(schema, "schema");
                        List<String> list = C028L.LIZ;
                        String strLIZ = C028L.LIZ(schema, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("preload", "0")), null, 12);
                        if (strLIZ != null) {
                            return strLIZ;
                        }
                        return schema;
                    }
                };
                c1gfb.getClass();
                C1GFB.LIZ(cubeInternalSchemaModel, aheadLoadLynxManager$doLoadNow$1$1);
            } else {
                z = false;
            }
            final C1910770ziK c1910770ziK = new C1910770ziK();
            this.LJFF.put(key, c1910770ziK);
            ICubeListener.Base base = new ICubeListener.Base(value, c1910770ziK) { // from class: X.0zpM
                public final DitoNode a;
                public final C1910770ziK b;
                public final boolean c;

                @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                public final void onDataUpdated(CubeContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    LIZ(null, context, null);
                }

                @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                public final void onLoadSuccess(CubeContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    LIZ(null, context, null);
                }

                @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                public final void loadTemplateError(Throwable th) {
                    String message;
                    C1910770ziK c1910770ziK2 = this.b;
                    if (th == null || (message = th.getMessage()) == null) {
                        message = "load template failed";
                    }
                    C1909840zgp.LJFF(c1910770ziK2, message, "load_template_failed");
                }

                @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                public final void onBeforeUpdateData(Map<String, Object> data) {
                    Map<String, Object> btmParams;
                    Intrinsics.checkNotNullParameter(data, "data");
                    if (this.c && (btmParams = this.a.getBtmParams()) != null) {
                        data.put("btmParams", btmParams);
                    }
                }

                @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                public final void onLoadUriSucceed(String uri, CubeContext context) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(context, "context");
                    LIZ(null, context, null);
                }

                @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                public final void onReceivedError(CubeContext context, CubeLynxError cubeLynxError) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    LIZ("lynx_error", context, cubeLynxError);
                }

                {
                    Intrinsics.checkNotNullParameter(value, "ditoNode");
                    Intrinsics.checkNotNullParameter(c1910770ziK, "customComponentStats");
                    this.a = value;
                    this.b = c1910770ziK;
                    Dito dito = Dito.LIZ;
                    this.c = Dito.LIZJ().getEnableBtmParamsToLynxData();
                }

                @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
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
                        C1910770ziK c1910770ziK2 = this.b;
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
                        c1910770ziK2.LIZ = MapsKt__MapsKt.mapOf(pairArr);
                    }
                    if (th != null) {
                        String str3 = "";
                        if (th instanceof CubeLynxError) {
                            C1910770ziK c1910770ziK3 = this.b;
                            CubeLynxError cubeLynxError = (CubeLynxError) th;
                            String message = cubeLynxError.getMessage();
                            if (message != null) {
                                str3 = message;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("lynx_");
                            sb.append(cubeLynxError.getErrorCode());
                            C1909840zgp.LJFF(c1910770ziK3, str3, StringBuilderCache.release(sb));
                            return;
                        }
                        C1910770ziK c1910770ziK4 = this.b;
                        String message2 = th.getMessage();
                        if (message2 != null) {
                            str3 = message2;
                        }
                        C1909840zgp.LJFF(c1910770ziK4, str3, str2);
                    }
                }
            };
            C20820216Sn c20820216Sn = new C20820216Sn(ditoViewModel, key, value, i);
            final C16RF c16rf = this.LIZJ.r0().D4;
            ICubeListener.Base base2 = new ICubeListener.Base(z, c16rf) { // from class: X.16Sq
                public final boolean a;
                public final C16RO b;
                public final AtomicBoolean c;

                @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                public final void onLoadSuccess(CubeContext context) {
                    String statisticFrom;
                    Intrinsics.checkNotNullParameter(context, "context");
                    super.onLoadSuccess(context);
                    this.c.set(true);
                    C16RO c16ro = this.b;
                    ResourceInfo resourceInfo = context.LJIILLIIL;
                    if (resourceInfo != null) {
                        statisticFrom = resourceInfo.getStatisticFrom();
                    } else {
                        statisticFrom = null;
                    }
                    c16ro.LIZ(statisticFrom);
                }

                @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                public final void onPageUpdate(CubeContext context) {
                    String statisticFrom;
                    Intrinsics.checkNotNullParameter(context, "context");
                    super.onPageUpdate(context);
                    if (this.a && this.c.compareAndSet(false, true)) {
                        C16RO c16ro = this.b;
                        ResourceInfo resourceInfo = context.LJIILLIIL;
                        if (resourceInfo != null) {
                            statisticFrom = resourceInfo.getStatisticFrom();
                        } else {
                            statisticFrom = null;
                        }
                        c16ro.LIZ(statisticFrom);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(c16rf, "renderStateManager");
                    this.a = z;
                    this.b = c16rf;
                    this.c = new AtomicBoolean(false);
                }
            };
            ICubeListener.Base base3 = new ICubeListener.Base() { // from class: X.16R6
                @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                public final void onFirstScreen(CubeContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    super.onFirstScreen(context);
                    iPoiLynxKitDelegate.syncFlush();
                }
            };
            iPoiLynxKitDelegate.addCubeListener(base);
            iPoiLynxKitDelegate.addCubeListener(c20820216Sn);
            iPoiLynxKitDelegate.addCubeListener(base2);
            iPoiLynxKitDelegate.addCubeListener(base3);
            this.LJ.put(key, CollectionsKt__CollectionsKt.listOf((Object[]) new ICubeListener.Base[]{base, c20820216Sn, base2, base3}));
            c20820216Sn.e = SystemClock.elapsedRealtime();
            iPoiLynxKitDelegate.setOnSizeChangedListener(new ALambdaS567S0200000_42(c20820216Sn, iPoiLynxKitDelegate, 53));
            String str2 = "";
            if (str == null) {
                str = "";
            }
            C1915560zq3.LIZ(str, iPoiLynxKitDelegate);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str3 = ditoViewModel.y.get("dito_trace_session_id");
            if (str3 == null) {
                str3 = "";
            }
            linkedHashMap.put("trace_session_id", str3);
            linkedHashMap.put("pageQueryItems", ditoViewModel.A);
            C1915610zq8 c1915610zq8LIZLLL = C1915260zpZ.LIZLLL(ditoViewModel.d);
            if ((c1915610zq8LIZLLL != null && c1915610zq8LIZLLL.LIZJ()) || GoodsDetailImagePreloader.Companion.LIZIZ(str3)) {
                linkedHashMap.put("preloadImgToMem", 1);
            }
            linkedHashMap.putAll(LIZJ(key));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            String str4 = ditoViewModel.y.get("dito_trace_session_id");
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
                C1918310zuU.LIZ(Intrinsics.areEqual(this.LIZJ.g1().E3().LIZIZ().LIZLLL(), Boolean.TRUE), iPoiLynxKitDelegate, cubeInternalSchemaModel, linkedHashMap2, linkedHashMap);
            } else {
                iPoiLynxKitDelegate.updateGlobalProps(linkedHashMap, cubeInternalSchemaModel);
                iPoiLynxKitDelegate.load(cubeInternalSchemaModel, new ALambdaS510S0200000_37((Map) linkedHashMap2, (Map<String, Object>) ditoViewModel, (DitoViewModel) 91));
            }
        }
    }
}
