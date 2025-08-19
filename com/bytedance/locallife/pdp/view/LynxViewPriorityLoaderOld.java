package com.bytedance.locallife.pdp.view;

import X.AnonymousClass0220;
import X.C028M;
import X.C1534040puh;
import X.C16OJ;
import X.C16PK;
import X.C16QK;
import X.C16TH;
import X.C16TM;
import X.C16TP;
import X.C16UA;
import X.C16UM;
import X.C1909630zgU;
import X.C1910330zhc;
import X.C1915230zpW;
import X.C1915270zpa;
import X.C1915600zq7;
import X.C1915720zqJ;
import X.C1917390zt0;
import X.C1GFA;
import X.C20821716Tc;
import X.C20822516Tk;
import X.InterfaceC1912620zlJ;
import X.InterfaceC19513711Ga;
import X.InterfaceC20823316Ts;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.api.config.CubeContext;
import com.bytedance.locallife.cube.api.i.ICubeListener;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.cube.api.model.CubeLynxError;
import com.bytedance.locallife.cube.api.model.DelegateStatus;
import com.bytedance.locallife.dito.common.model.LynxDitoModel;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.pdp.container.view.DefaultViewVisibilityDirector;
import com.bytedance.locallife.pdp.opt.GoodsLynxTimingApiManager;
import com.bytedance.locallife.pdp.view.LynxViewPriorityLoaderOld;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.tasm.base.TraceEvent;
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
public final class LynxViewPriorityLoaderOld implements C16TP {
    public static final int LJIILL = C16PK.LJ();
    public static final int LJIILLIIL = 1000;
    public DitoFragment LIZ;
    public final Function1<String, Unit> LIZIZ;
    public final C16UA LIZJ;
    public final InterfaceC19513711Ga LIZLLL;
    public final C16TH LJ;
    public final ConcurrentHashMap<String, Object> LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final InterfaceC20823316Ts LJIIIIZZ;
    public final AtomicInteger LJIIIZ;
    public final List<C20822516Tk> LJIIJ;
    public final AtomicInteger LJIIJJI;
    public final AtomicInteger LJIIL;
    public boolean LJIILIIL;
    public final TransmitHandler LJIILJJIL;

    @Override // X.C16TP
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
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper()) && C20821716Tc.LIZ(this.LIZ)) {
            return;
        }
        this.LJIIIZ.decrementAndGet();
        if (this.LJIIIZ.get() <= 0) {
            QmiHandler.removeCallbacksAndMessages2(this.LJIILJJIL, null);
            List<C20822516Tk> mLowPriorityUnloadList = this.LJIIJ;
            Intrinsics.checkNotNullExpressionValue(mLowPriorityUnloadList, "mLowPriorityUnloadList");
            for (C20822516Tk c20822516Tk : mLowPriorityUnloadList) {
                InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                if (interfaceC1912620zlJLJIIIIZZ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadIfNeed: ");
                    sb.append(ThreadMethodProxy.currentThread());
                    sb.append(" - ");
                    LynxDitoModel lynxDitoModel = c20822516Tk.LIZ.LIZJ;
                    if (lynxDitoModel != null) {
                        str = lynxDitoModel.LIZIZ.LIZIZ;
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    interfaceC1912620zlJLJIIIIZZ.i("LynxViewPriorityLoader", StringBuilderCache.release(sb));
                }
                C16TM c16tm = c20822516Tk.LIZ;
                LJIIIIZZ(c16tm.LIZ, c16tm.LIZIZ, c16tm.LIZJ, c16tm.LIZLLL, false, SystemClock.elapsedRealtime() - c20822516Tk.LIZ.LJ);
            }
            this.LJIIJ.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(final IPoiLynxKitDelegate iPoiLynxKitDelegate, final BaseDitoView<?> baseDitoView) {
        C16UM c16um;
        InterfaceC20823316Ts interfaceC20823316Ts;
        View viewRealView = iPoiLynxKitDelegate.realView();
        if (viewRealView == null || viewRealView.getParent() == null) {
            if (C16PK.LIZ()) {
                baseDitoView.addView(iPoiLynxKitDelegate.realView());
            } else {
                TimonTransmit.android_view_View_post(baseDitoView, new Runnable() { // from class: X.16Ta
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        baseDitoView.addView(iPoiLynxKitDelegate.realView());
                    }
                });
            }
            if ((baseDitoView instanceof C16UM) && (c16um = (C16UM) baseDitoView) != null && (interfaceC20823316Ts = this.LJIIIIZZ) != null) {
                interfaceC20823316Ts.LIZ(c16um);
            }
        }
    }

    public static CubeInternalSchemaModel LJFF(DitoViewModel ditoViewModel, String str) {
        List<String> list = C028M.LIZ;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("force_full_screen", ditoViewModel.z.get("force_full_screen"));
        String str2 = ditoViewModel.z.get("dito_trace_session_id");
        if (str2 == null) {
            str2 = "";
        }
        pairArr[1] = TuplesKt.to("trace_session_id", str2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (C1534040puh.LIZ()) {
            mapMutableMapOf.put("cube_data_direct_pass", ProfileManager.VERSION);
        }
        String strLIZ = C028M.LIZ(str, mapMutableMapOf);
        if (strLIZ != null) {
            str = strLIZ;
        }
        C1GFA c1gfa = C1GFA.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1gfa.getClass();
        return C1GFA.LIZLLL(jCurrentTimeMillis, str);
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
        String str2 = ditoViewModel.z.get("dito_trace_session_id");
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
        String str = ditoViewModel.z.get("dito_trace_session_id");
        if (str == null) {
            str = "";
        }
        map.put("trace_session_id", str);
        map.put("pageQueryItems", ditoViewModel.B);
        map.put("imageSimpleCache", 1);
        map.put("goods_detail_container_inject_native_item", this.LJFF);
        C1915600zq7 c1915600zq7LIZLLL = C1915230zpW.LIZLLL(ditoViewModel.d);
        if ((c1915600zq7LIZLLL != null && c1915600zq7LIZLLL.LIZJ()) || C1915720zqJ.LIZ(str)) {
            map.put("preloadImgToMem", 1);
        }
        map.putAll(C1909630zgU.LIZJ(baseDitoView));
    }

    @Override // X.C16TP
    public final void LIZIZ(DitoViewModel ditoViewModel, IPoiLynxKitDelegate iPoiLynxKitDelegate, LynxDitoModel lynxDitoModel, C16OJ c16oj) {
        Object obj;
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        if (lynxDitoModel != null && lynxDitoModel.LIZIZ.LIZIZ != null) {
            TraceEvent.beginSection("updateDetailPreData");
            if (iPoiLynxKitDelegate != null) {
                Map<String, Object> mapLJ = LJ(lynxDitoModel, ditoViewModel);
                if (c16oj != null && (obj = c16oj.LIZ) != null) {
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
            TimonTransmit.android_view_View_post(baseDitoView, new Runnable() { // from class: X.16TO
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
                C1915270zpa.LIZ(str, iPoiLynxKitDelegate);
                LIZJ(iPoiLynxKitDelegate, baseDitoView, lynxDitoModel, ditoViewModel, z, j, str, false);
                if (iPoiLynxKitDelegate.getDelegateStatus() != DelegateStatus.INIT) {
                    HostServiceUtilsKt.LJIIZILJ().LIZJ();
                    C1GFA c1gfa = C1GFA.LIZ;
                    LynxViewPriorityLoaderOld$loadInternal$1$newSchemaModel$1 lynxViewPriorityLoaderOld$loadInternal$1$newSchemaModel$1 = (LynxViewPriorityLoaderOld$loadInternal$1$newSchemaModel$1) new Function1<String, String>() { // from class: com.bytedance.locallife.pdp.view.LynxViewPriorityLoaderOld$loadInternal$1$newSchemaModel$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ String invoke(String str2) {
                            String schema2 = str2;
                            Intrinsics.checkNotNullParameter(schema2, "schema");
                            List<String> list = C028M.LIZ;
                            String strLIZ = C028M.LIZ(schema2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("preload", "0")));
                            if (strLIZ != null) {
                                return strLIZ;
                            }
                            return schema2;
                        }
                    };
                    c1gfa.getClass();
                    CubeInternalSchemaModel cubeInternalSchemaModelLIZ = C1GFA.LIZ(cubeInternalSchemaModelLJFF, lynxViewPriorityLoaderOld$loadInternal$1$newSchemaModel$1);
                    boolean z2 = this.LJI;
                    mapLJ.put("preload", Boolean.FALSE);
                    GoodsLynxTimingApiManager.LIZ(mapLJ, GoodsLynxTimingApiManager.FLAG.PRELOAD);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LJI(linkedHashMap, ditoViewModel, baseDitoView);
                    C1917390zt0.LIZ(z2, iPoiLynxKitDelegate, cubeInternalSchemaModelLIZ, mapLJ, linkedHashMap);
                    if (this.LJII) {
                        LIZLLL(iPoiLynxKitDelegate, baseDitoView);
                    } else {
                        TimonTransmit.android_view_View_post(baseDitoView, new Runnable() { // from class: X.16TX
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
                iPoiLynxKitDelegate.load(cubeInternalSchemaModelLJFF, new ALambdaS510S0200000_37((Map) mapLJ, (Map<String, Object>) ditoViewModel, (DitoViewModel) 43));
                LIZLLL(iPoiLynxKitDelegate, baseDitoView);
                C16TH c16th = this.LJ;
                if (c16th == null) {
                    return;
                }
                c16th.LIZJ("onLoad", c16th.LIZ(iPoiLynxKitDelegate.getCubeContext(), MapsKt__MapsKt.emptyMap()));
                return;
            }
            return;
        }
        LJII(z);
    }

    public static void LJIIIZ(LynxDitoModel lynxDitoModel, DitoViewModel ditoViewModel, BaseDitoView goodsDetailLynxView, boolean z, long j, String lynxUrl, long j2) throws JSONException {
        String str;
        String str2;
        int iLJIILLIIL;
        C1910330zhc c1910330zhc;
        C1910330zhc c1910330zhc2;
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        Intrinsics.checkNotNullParameter(goodsDetailLynxView, "goodsDetailLynxView");
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        MutableLiveData mutableLiveDataLJJJJZI = ditoViewModel.g.LJJJJZI(1, "lynx_fmp_live_data");
        JSONObject jSONObject = new JSONObject();
        if (lynxDitoModel == null || (c1910330zhc2 = lynxDitoModel.LIZIZ) == null || (str = c1910330zhc2.LIZIZ) == null) {
            str = "";
        }
        JSONObject jSONObjectPut = jSONObject.put("viewTag", str).put("duration", (SystemClock.elapsedRealtime() - goodsDetailLynxView.getMStartTimestamps()) - j);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("isSuccess", str2).put("bundle", AnonymousClass0220.LIZ(lynxUrl)).put("geckoId", j2);
        if (lynxDitoModel != null && (c1910330zhc = lynxDitoModel.LIZIZ) != null) {
            iLJIILLIIL = c1910330zhc.LJIILLIIL();
        } else {
            iLJIILLIIL = 0;
        }
        mutableLiveDataLJJJJZI.setValue(jSONObjectPut2.put("position", iLJIILLIIL));
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x013a  */
    @Override // X.C16TP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r28, com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate r29, com.bytedance.locallife.dito.core.BaseDitoView<?> r30, com.bytedance.locallife.dito.common.model.LynxDitoModel r31, com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r32, boolean r33, boolean r34) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.view.LynxViewPriorityLoaderOld.LIZ(int, com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate, com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.common.model.LynxDitoModel, com.bytedance.locallife.dito.core.viewmodel.DitoViewModel, boolean, boolean):void");
    }

    public final void LIZJ(final IPoiLynxKitDelegate iPoiLynxKitDelegate, final BaseDitoView<?> baseDitoView, final LynxDitoModel lynxDitoModel, final DitoViewModel ditoViewModel, final boolean z, final long j, final String str, final boolean z2) {
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.setOnSizeChangedListener(new ALambdaS2S1500100_42(iPoiLynxKitDelegate, (IPoiLynxKitDelegate) this, (LynxViewPriorityLoaderOld) lynxDitoModel, (LynxDitoModel) ditoViewModel, (DitoViewModel) baseDitoView, (BaseDitoView<?>) j, (long) str, (String) 0));
            iPoiLynxKitDelegate.addCubeListener(new ICubeListener.Base() { // from class: X.16T7
                @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
                public final void onFirstScreen(CubeContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    super.onFirstScreen(context);
                    iPoiLynxKitDelegate.syncFlush();
                }

                @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
                public final void onRuntimeReady(CubeContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    super.onRuntimeReady(context);
                    this.a.LJII(z);
                    C16TH c16th = this.a.LJ;
                    if (c16th != null) {
                        c16th.onRuntimeReady(context);
                    }
                }

                @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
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
                        C16TH c16th = this.a.LJ;
                        if (c16th != null) {
                            c16th.onLoadSuccess(context);
                        }
                    }
                }

                @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
                public final void onTimingSetup(CubeContext context, Map<String, Object> map) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    super.onTimingSetup(context, map);
                    C16TH c16th = this.a.LJ;
                    if (c16th != null) {
                        c16th.onTimingSetup(context, map);
                    }
                }

                @Override // com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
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
                    C16TH c16th = this.a.LJ;
                    if (c16th != null) {
                        c16th.onReceivedError(context, cubeLynxError);
                    }
                }
            });
        }
    }

    public LynxViewPriorityLoaderOld(DitoFragment ditoFragment, Function1 function1, C16QK preRequestJudger, InterfaceC19513711Ga preloadJudger, C16TH c16th, ConcurrentHashMap preloadedNativeItem, boolean z, boolean z2, DefaultViewVisibilityDirector defaultViewVisibilityDirector) {
        Intrinsics.checkNotNullParameter(preRequestJudger, "preRequestJudger");
        Intrinsics.checkNotNullParameter(preloadJudger, "preloadJudger");
        Intrinsics.checkNotNullParameter(preloadedNativeItem, "preloadedNativeItem");
        this.LIZ = ditoFragment;
        this.LIZIZ = function1;
        this.LIZJ = preRequestJudger;
        this.LIZLLL = preloadJudger;
        this.LJ = c16th;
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
