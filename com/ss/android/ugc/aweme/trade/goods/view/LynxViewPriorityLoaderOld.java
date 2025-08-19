package com.ss.android.ugc.aweme.trade.goods.view;

import X.AnonymousClass0221;
import X.C028L;
import X.C1534250pv2;
import X.C16OK;
import X.C16PJ;
import X.C16QL;
import X.C16TI;
import X.C16TN;
import X.C16TR;
import X.C16UB;
import X.C16V9;
import X.C1910320zhb;
import X.C1914810zoq;
import X.C1915260zpZ;
import X.C1915560zq3;
import X.C1915610zq8;
import X.C1918310zuU;
import X.C1GFB;
import X.C20306114Qu;
import X.C20821816Td;
import X.C20822616Tl;
import X.InterfaceC19513911Gc;
import X.InterfaceC20823416Tt;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxError;
import com.bytedance.ies.ugc.aweme.cube.api.model.DelegateStatus;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.model.LynxDitoModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.trade.goods.container.view.DefaultViewVisibilityDirector;
import com.ss.android.ugc.aweme.trade.goods.img.GoodsDetailImagePreloader;
import com.ss.android.ugc.aweme.trade.goods.opt.GoodsLynxTimingApiManager;
import com.ss.android.ugc.aweme.trade.goods.view.LynxViewPriorityLoaderOld;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS2S1500100_42;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class LynxViewPriorityLoaderOld implements C16TR {
    public static final int LJIILL = C16PJ.LJI();
    public static final int LJIILLIIL = 1000;
    public DitoFragment LIZ;
    public final Function1<String, Unit> LIZIZ;
    public final C16UB LIZJ;
    public final InterfaceC19513911Gc LIZLLL;
    public final C16TI LJ;
    public final ConcurrentHashMap<String, Object> LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final InterfaceC20823416Tt LJIIIIZZ;
    public final AtomicInteger LJIIIZ;
    public final List<C20822616Tl> LJIIJ;
    public final AtomicInteger LJIIJJI;
    public final AtomicInteger LJIIL;
    public boolean LJIILIIL;
    public final TransmitHandler LJIILJJIL;

    @Override // X.C16TR
    public final void reset() {
        QmiHandler.removeCallbacksAndMessages2(this.LJIILJJIL, null);
        this.LJIIJ.clear();
        this.LIZ = null;
    }

    public final void LJII(boolean z) {
        String str;
        if (!z) {
            return;
        }
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()) && C20821816Td.LIZ(this.LIZ)) {
            return;
        }
        this.LJIIIZ.decrementAndGet();
        if (this.LJIIIZ.get() <= 0) {
            QmiHandler.removeCallbacksAndMessages2(this.LJIILJJIL, null);
            List<C20822616Tl> mLowPriorityUnloadList = this.LJIIJ;
            Intrinsics.checkNotNullExpressionValue(mLowPriorityUnloadList, "mLowPriorityUnloadList");
            for (C20822616Tl c20822616Tl : mLowPriorityUnloadList) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadIfNeed: ");
                sb.append(ThreadMethodProxy.currentThread());
                sb.append(" - ");
                LynxDitoModel lynxDitoModel = c20822616Tl.LIZ.LIZJ;
                if (lynxDitoModel != null) {
                    str = lynxDitoModel.LIZIZ.LIZIZ;
                } else {
                    str = null;
                }
                sb.append(str);
                ALog.i("LynxViewPriorityLoader", StringBuilderCache.release(sb));
                C16TN c16tn = c20822616Tl.LIZ;
                LJIIIIZZ(c16tn.LIZ, c16tn.LIZIZ, c16tn.LIZJ, c16tn.LIZLLL, false, SystemClock.elapsedRealtime() - c20822616Tl.LIZ.LJ);
            }
            this.LJIIJ.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(final IPoiLynxKitDelegate iPoiLynxKitDelegate, final BaseDitoView<?> baseDitoView) {
        C16V9 c16v9;
        InterfaceC20823416Tt interfaceC20823416Tt;
        View viewRealView = iPoiLynxKitDelegate.realView();
        if (viewRealView == null || viewRealView.getParent() == null) {
            if (C16PJ.LIZ()) {
                baseDitoView.addView(iPoiLynxKitDelegate.realView());
            } else {
                TimonTransmit.android_view_View_post(baseDitoView, new Runnable() { // from class: X.08Yo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        baseDitoView.addView(iPoiLynxKitDelegate.realView());
                    }
                });
            }
            if ((baseDitoView instanceof C16V9) && (c16v9 = (C16V9) baseDitoView) != null && (interfaceC20823416Tt = this.LJIIIIZZ) != null) {
                interfaceC20823416Tt.LIZ(c16v9);
            }
        }
    }

    public static CubeInternalSchemaModel LJFF(DitoViewModel ditoViewModel, String str) {
        List<String> list = C028L.LIZ;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("force_full_screen", ditoViewModel.y.get("force_full_screen"));
        String str2 = ditoViewModel.y.get("dito_trace_session_id");
        if (str2 == null) {
            str2 = "";
        }
        pairArr[1] = TuplesKt.to("trace_session_id", str2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (C1534250pv2.LIZ()) {
            mapMutableMapOf.put("cube_data_direct_pass", ProfileManager.VERSION);
        }
        String strLIZ = C028L.LIZ(str, mapMutableMapOf, null, 12);
        if (strLIZ != null) {
            str = strLIZ;
        }
        C1GFB c1gfb = C1GFB.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1gfb.getClass();
        return C1GFB.LIZLLL(jCurrentTimeMillis, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, Object> LJ(LynxDitoModel lynxDitoModel, DitoViewModel ditoViewModel) {
        String str;
        Object objLIZJ;
        DitoNode ditoNode;
        Map<String, String> template;
        if (lynxDitoModel != null && (ditoNode = lynxDitoModel.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
            str = template.get("url");
        } else {
            str = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = ditoViewModel.y.get("dito_trace_session_id");
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("trace_session_id", str2);
        if (lynxDitoModel != null && (objLIZJ = lynxDitoModel.LIZJ()) != 0) {
            str3 = objLIZJ;
        }
        linkedHashMap.put("rawData", str3);
        linkedHashMap.put("did_send_pre_request", Integer.valueOf(this.LIZJ.LIZ(str) ? 1 : 0));
        GoodsLynxTimingApiManager.LIZ(linkedHashMap, GoodsLynxTimingApiManager.FLAG.COMMON);
        return linkedHashMap;
    }

    public final void LJI(Map<String, Object> map, DitoViewModel ditoViewModel, BaseDitoView<?> baseDitoView) {
        String str = ditoViewModel.y.get("dito_trace_session_id");
        if (str == null) {
            str = "";
        }
        map.put("trace_session_id", str);
        map.put("pageQueryItems", ditoViewModel.A);
        if (C20306114Qu.LIZ()) {
            map.put("imageSimpleCache", 1);
        }
        C1915610zq8 c1915610zq8LIZLLL = C1915260zpZ.LIZLLL(ditoViewModel.d);
        if ((c1915610zq8LIZLLL != null && c1915610zq8LIZLLL.LIZJ()) || GoodsDetailImagePreloader.Companion.LIZIZ(str)) {
            map.put("preloadImgToMem", 1);
        }
        map.put("goods_detail_container_inject_native_item", this.LJFF);
        map.putAll(C1914810zoq.LIZJ(baseDitoView));
    }

    @Override // X.C16TR
    public final void LIZ(DitoViewModel ditoViewModel, IPoiLynxKitDelegate iPoiLynxKitDelegate, LynxDitoModel lynxDitoModel, C16OK c16ok) {
        Object obj;
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        if (lynxDitoModel != null && lynxDitoModel.LIZIZ.LIZIZ != null) {
            TraceEvent.beginSection("updateDetailPreData");
            if (iPoiLynxKitDelegate != null) {
                Map<String, Object> mapLJ = LJ(lynxDitoModel, ditoViewModel);
                if (c16ok != null && (obj = c16ok.LIZ) != null) {
                    mapLJ.put("pre_request_data", obj);
                }
                mapLJ.put("did_end_pre_request", 1);
                IPoiLynxKitDelegate.DefaultImpls.updateData$default(iPoiLynxKitDelegate, null, mapLJ, null, 4, null);
            }
            TraceEvent.endSection("updateDetailPreData");
        }
    }

    public final void LJIIIIZZ(final IPoiLynxKitDelegate iPoiLynxKitDelegate, final BaseDitoView<?> baseDitoView, final LynxDitoModel lynxDitoModel, final DitoViewModel ditoViewModel, final boolean z, final long j) {
        DitoNode ditoNode;
        Map<String, String> template;
        String str;
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            TimonTransmit.android_view_View_post(baseDitoView, new Runnable() { // from class: X.16TQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIIIZZ(iPoiLynxKitDelegate, baseDitoView, lynxDitoModel, ditoViewModel, z, j);
                }
            });
            return;
        }
        if (lynxDitoModel != null && (ditoNode = lynxDitoModel.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null && (str = template.get("url")) != null) {
            CubeInternalSchemaModel cubeInternalSchemaModelLJFF = LJFF(ditoViewModel, str);
            String schema = cubeInternalSchemaModelLJFF.getSchema();
            Map<String, ? extends Object> mapLJ = LJ(lynxDitoModel, ditoViewModel);
            if (this.LIZLLL.LJJIJIIJI(schema)) {
                this.LIZLLL.LJJIZ(schema, mapLJ);
            }
            if (iPoiLynxKitDelegate != null) {
                C1915560zq3.LIZ(str, iPoiLynxKitDelegate);
                LIZJ(iPoiLynxKitDelegate, baseDitoView, lynxDitoModel, ditoViewModel, z, j, str, false);
                if (iPoiLynxKitDelegate.getDelegateStatus() != DelegateStatus.INIT) {
                    C1GFB c1gfb = C1GFB.LIZ;
                    LynxViewPriorityLoaderOld$loadInternal$1$newSchemaModel$1 lynxViewPriorityLoaderOld$loadInternal$1$newSchemaModel$1 = (LynxViewPriorityLoaderOld$loadInternal$1$newSchemaModel$1) new Function1<String, String>() { // from class: com.ss.android.ugc.aweme.trade.goods.view.LynxViewPriorityLoaderOld$loadInternal$1$newSchemaModel$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ String invoke(String str2) {
                            String schema2 = str2;
                            Intrinsics.checkNotNullParameter(schema2, "schema");
                            List<String> list = C028L.LIZ;
                            String strLIZ = C028L.LIZ(schema2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("preload", "0")), null, 12);
                            if (strLIZ != null) {
                                return strLIZ;
                            }
                            return schema2;
                        }
                    };
                    c1gfb.getClass();
                    CubeInternalSchemaModel cubeInternalSchemaModelLIZ = C1GFB.LIZ(cubeInternalSchemaModelLJFF, lynxViewPriorityLoaderOld$loadInternal$1$newSchemaModel$1);
                    boolean z2 = this.LJI;
                    mapLJ.put("preload", Boolean.FALSE);
                    GoodsLynxTimingApiManager.LIZ(mapLJ, GoodsLynxTimingApiManager.FLAG.PRELOAD);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LJI(linkedHashMap, ditoViewModel, baseDitoView);
                    C1918310zuU.LIZ(z2, iPoiLynxKitDelegate, cubeInternalSchemaModelLIZ, mapLJ, linkedHashMap);
                    if (this.LJII) {
                        LIZLLL(iPoiLynxKitDelegate, baseDitoView);
                    } else {
                        TimonTransmit.android_view_View_post(baseDitoView, new Runnable() { // from class: X.16TZ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.LIZLLL(iPoiLynxKitDelegate, baseDitoView);
                            }
                        });
                    }
                    if (this.LJIIL.get() >= LJIILL) {
                        LJII(z);
                        return;
                    }
                    return;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                LJI(linkedHashMap2, ditoViewModel, baseDitoView);
                iPoiLynxKitDelegate.updateGlobalProps(linkedHashMap2, cubeInternalSchemaModelLJFF);
                iPoiLynxKitDelegate.load(cubeInternalSchemaModelLJFF, new ALambdaS510S0200000_37((Map) mapLJ, (Map<String, Object>) ditoViewModel, (DitoViewModel) 97));
                LIZLLL(iPoiLynxKitDelegate, baseDitoView);
                C16TI c16ti = this.LJ;
                if (c16ti == null) {
                    return;
                }
                c16ti.LIZJ("onLoad", c16ti.LIZ(iPoiLynxKitDelegate.getCubeContext(), MapsKt__MapsKt.emptyMap()));
                return;
            }
            return;
        }
        LJII(z);
    }

    public static void LJIIIZ(LynxDitoModel lynxDitoModel, DitoViewModel ditoViewModel, BaseDitoView goodsDetailLynxView, boolean z, long j, String lynxUrl, long j2) throws JSONException {
        String str;
        String str2;
        int iLJIJ;
        C1910320zhb c1910320zhb;
        C1910320zhb c1910320zhb2;
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(goodsDetailLynxView, "goodsDetailLynxView");
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        MutableLiveData mutableLiveDataLJJJJZ = ditoViewModel.g.LJJJJZ(1, "lynx_fmp_live_data");
        JSONObject jSONObject = new JSONObject();
        if (lynxDitoModel == null || (c1910320zhb2 = lynxDitoModel.LIZIZ) == null || (str = c1910320zhb2.LIZIZ) == null) {
            str = "";
        }
        JSONObject jSONObjectPut = jSONObject.put("viewTag", str).put("duration", (SystemClock.elapsedRealtime() - goodsDetailLynxView.getMStartTimestamps()) - j);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("isSuccess", str2).put("bundle", AnonymousClass0221.LIZ(lynxUrl)).put("geckoId", j2);
        if (lynxDitoModel != null && (c1910320zhb = lynxDitoModel.LIZIZ) != null) {
            iLJIJ = c1910320zhb.LJIJ();
        } else {
            iLJIJ = 0;
        }
        mutableLiveDataLJJJJZ.setValue(jSONObjectPut2.put("position", iLJIJ));
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0137  */
    @Override // X.C16TR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r28, com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate r29, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView<?> r30, com.bytedance.ies.ugc.aweme.dito.model.LynxDitoModel r31, com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r32, boolean r33, boolean r34) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 684
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.view.LynxViewPriorityLoaderOld.LIZIZ(int, com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.model.LynxDitoModel, com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel, boolean, boolean):void");
    }

    public final void LIZJ(final IPoiLynxKitDelegate iPoiLynxKitDelegate, final BaseDitoView<?> baseDitoView, final LynxDitoModel lynxDitoModel, final DitoViewModel ditoViewModel, final boolean z, final long j, final String str, final boolean z2) {
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.setOnSizeChangedListener(new ALambdaS2S1500100_42(iPoiLynxKitDelegate, (IPoiLynxKitDelegate) this, (LynxViewPriorityLoaderOld) lynxDitoModel, (LynxDitoModel) ditoViewModel, (DitoViewModel) baseDitoView, (BaseDitoView<?>) j, (long) str, (String) 1));
            iPoiLynxKitDelegate.addCubeListener(new ICubeListener.Base() { // from class: X.16T6
                @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                public final void onFirstScreen(CubeContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    super.onFirstScreen(context);
                    iPoiLynxKitDelegate.syncFlush();
                }

                @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                public final void onRuntimeReady(CubeContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    super.onRuntimeReady(context);
                    this.a.LJII(z);
                    C16TI c16ti = this.a.LJ;
                    if (c16ti != null) {
                        c16ti.onRuntimeReady(context);
                    }
                }

                @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                public final void onLoadSuccess(CubeContext context) throws JSONException {
                    long version;
                    String statisticFrom;
                    Intrinsics.checkNotNullParameter(context, "context");
                    super.onLoadSuccess(context);
                    if (!z2) {
                        LynxViewPriorityLoaderOld lynxViewPriorityLoaderOld = this.a;
                        LynxDitoModel lynxDitoModel2 = lynxDitoModel;
                        DitoViewModel ditoViewModel2 = ditoViewModel;
                        BaseDitoView<?> baseDitoView2 = baseDitoView;
                        long j2 = j;
                        String str2 = str;
                        ResourceInfo resourceInfo = context.LJIILLIIL;
                        if (resourceInfo != null) {
                            version = resourceInfo.getVersion();
                        } else {
                            version = -1;
                        }
                        lynxViewPriorityLoaderOld.getClass();
                        LynxViewPriorityLoaderOld.LJIIIZ(lynxDitoModel2, ditoViewModel2, baseDitoView2, true, j2, str2, version);
                        this.a.LJIIJJI.incrementAndGet();
                        LynxViewPriorityLoaderOld lynxViewPriorityLoaderOld2 = this.a;
                        if (!lynxViewPriorityLoaderOld2.LJIILIIL) {
                            lynxViewPriorityLoaderOld2.LJIILIIL = true;
                            Function1<String, Unit> function1 = lynxViewPriorityLoaderOld2.LIZIZ;
                            if (function1 != null) {
                                ResourceInfo resourceInfo2 = context.LJIILLIIL;
                                if (resourceInfo2 != null) {
                                    statisticFrom = resourceInfo2.getStatisticFrom();
                                } else {
                                    statisticFrom = null;
                                }
                                function1.invoke(statisticFrom);
                            }
                        }
                        C16TI c16ti = this.a.LJ;
                        if (c16ti != null) {
                            c16ti.onLoadSuccess(context);
                        }
                    }
                }

                @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                public final void onTimingSetup(CubeContext context, Map<String, Object> map) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    super.onTimingSetup(context, map);
                    C16TI c16ti = this.a.LJ;
                    if (c16ti != null) {
                        c16ti.onTimingSetup(context, map);
                    }
                }

                @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                public final void onReceivedError(CubeContext context, CubeLynxError cubeLynxError) throws JSONException {
                    long version;
                    Intrinsics.checkNotNullParameter(context, "context");
                    super.onReceivedError(context, cubeLynxError);
                    if (cubeLynxError != null && (cubeLynxError.getErrorCode() == 100 || cubeLynxError.getErrorCode() == 103 || cubeLynxError.getErrorCode() == 102)) {
                        this.a.LJIIJJI.incrementAndGet();
                        LynxViewPriorityLoaderOld lynxViewPriorityLoaderOld = this.a;
                        LynxDitoModel lynxDitoModel2 = lynxDitoModel;
                        DitoViewModel ditoViewModel2 = ditoViewModel;
                        BaseDitoView<?> baseDitoView2 = baseDitoView;
                        long j2 = j;
                        String str2 = str;
                        ResourceInfo resourceInfo = context.LJIILLIIL;
                        if (resourceInfo != null) {
                            version = resourceInfo.getVersion();
                        } else {
                            version = -1;
                        }
                        lynxViewPriorityLoaderOld.getClass();
                        LynxViewPriorityLoaderOld.LJIIIZ(lynxDitoModel2, ditoViewModel2, baseDitoView2, false, j2, str2, version);
                        this.a.LJII(z);
                    }
                    C16TI c16ti = this.a.LJ;
                    if (c16ti != null) {
                        c16ti.onReceivedError(context, cubeLynxError);
                    }
                }
            });
        }
    }

    public LynxViewPriorityLoaderOld(DitoFragment ditoFragment, Function1 function1, C16QL preRequestJudger, InterfaceC19513911Gc preloadJudger, C16TI c16ti, ConcurrentHashMap preloadedNativeItem, boolean z, boolean z2, DefaultViewVisibilityDirector defaultViewVisibilityDirector) {
        Intrinsics.checkNotNullParameter(preRequestJudger, "preRequestJudger");
        Intrinsics.checkNotNullParameter(preloadJudger, "preloadJudger");
        Intrinsics.checkNotNullParameter(preloadedNativeItem, "preloadedNativeItem");
        this.LIZ = ditoFragment;
        this.LIZIZ = function1;
        this.LIZJ = preRequestJudger;
        this.LIZLLL = preloadJudger;
        this.LJ = c16ti;
        this.LJFF = preloadedNativeItem;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = defaultViewVisibilityDirector;
        this.LJIIIZ = new AtomicInteger();
        this.LJIIJ = Collections.synchronizedList(new ArrayList());
        this.LJIIJJI = new AtomicInteger();
        this.LJIIL = new AtomicInteger();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LynxViewPriorityLoaderOld_<init>_mainHandler");
        this.LJIILJJIL = transmitHandler;
    }
}
