package com.bytedance.locallife.host.tempo2.view;

import X.C0XNL;
import X.C1279420jI1;
import X.C1869380ydZ;
import X.C1871120ygN;
import X.C1878530ysK;
import X.C1905550zZu;
import X.C1905560zZv;
import X.C1905570zZw;
import X.C1905580zZx;
import X.C1905690za8;
import X.C1909630zgU;
import X.C1912680zlP;
import X.C1913010zlw;
import X.C2272091Dpk;
import X.C965940b8P;
import X.C996070bv0;
import X.C996100bv3;
import X.C997220bwr;
import X.InterfaceC1905620za1;
import X.InterfaceC1906030zag;
import X.InterfaceC1911690zjo;
import X.InterfaceC996620bvt;
import X.ViewOnAttachStateChangeListenerC1905530zZs;
import X.ViewTreeObserverOnGlobalLayoutListenerC1905540zZt;
import android.content.Context;
import android.graphics.Canvas;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.cube.api.model.DelegateStatus;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.host.perf.PerfStandard;
import com.bytedance.locallife.host.tempo2.plugin.DitoTempo2Plugin;
import com.bytedance.locallife.host.tempo2.view.DitoTempo2View;
import com.bytedance.locallife.poi.experiment.PoiTempo2JsonConfig;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.ViewLoadStatus;
import com.bytedance.locallife.tempo2.expose.ExposureManager;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TimerTask;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlinx.coroutines.Job;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class DitoTempo2View extends BaseDitoView<C1905690za8> implements InterfaceC1911690zjo {
    public static int N = -1;
    public int A;
    public final ViewOnAttachStateChangeListenerC1905530zZs B;
    public final ViewTreeObserverOnGlobalLayoutListenerC1905540zZt C;
    public boolean D;
    public C1913010zlw E;
    public final AtomicInteger F;
    public PthreadTimer G;
    public C1905560zZv H;
    public Function0<Unit> I;

    /* renamed from: J, reason: collision with root package name */
    public int f7999J;
    public int K;
    public final boolean L;
    public String M;
    public TempoView v;
    public C1871120ygN w;
    public String x;
    public String y;
    public WeakReference<Object> z;

    public void LJJJJIZL(String originLynxUrl) {
        Intrinsics.checkNotNullParameter(originLynxUrl, "originLynxUrl");
    }

    public final C1871120ygN getEngine() {
        return this.w;
    }

    public final TempoView getTempo2View() {
        return this.v;
    }

    public Map<String, Object> LJJJJLI() {
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, Object> getTempoGlobalProps() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIL() throws JSONException {
        super.LJJIL();
        if (this.D) {
            this.D = false;
        } else {
            LJJJJLL();
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIZ() throws JSONException {
        super.LJJIZ();
        LJJJJLL();
        this.D = true;
    }

    private final void LJJJJJL() {
        DitoNode ditoNode;
        Map<String, String> template;
        String str;
        String queryParameter;
        C1905690za8 model = getModel();
        if (model != null && (ditoNode = model.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null && (str = template.get("url")) != null && (queryParameter = Uri.parse(str).getQueryParameter("presetHeight")) != null) {
            StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(queryParameter);
        }
    }

    private final void LJJJJJ() {
        InterfaceC1906030zag interfaceC1906030zag;
        if (this.F.compareAndSet(1, 2)) {
            C1913010zlw c1913010zlw = this.E;
            if (c1913010zlw != null) {
                c1913010zlw.LJIIIZ = false;
                if (c1913010zlw.LIZJ > 0 && (interfaceC1906030zag = c1913010zlw.LJIIJ) != null) {
                    interfaceC1906030zag.LIZ((int) (System.currentTimeMillis() - c1913010zlw.LIZJ));
                }
            }
            postInvalidate();
            this.E = null;
            PthreadTimer pthreadTimer = this.G;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
            }
            PthreadTimer pthreadTimer2 = this.G;
            if (pthreadTimer2 != null) {
                pthreadTimer2.purge();
            }
            this.G = null;
            C1905560zZv c1905560zZv = this.H;
            if (c1905560zZv != null) {
                c1905560zZv.cancel();
            }
            this.H = null;
        }
    }

    public final String getBundle() {
        String str;
        Object objCreateFailure;
        DitoNode ditoNode;
        Map<String, String> template;
        C1905690za8 model = getModel();
        Object obj = null;
        if (model != null && (ditoNode = model.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
            str = template.get("url");
        } else {
            str = null;
        }
        try {
            objCreateFailure = Uri.parse(str).getQueryParameter("bundle");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.tempo2.v.DitoTempo2View", "gbun", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public void onCreate() {
        TempoView ditoTempo2View;
        super.onCreate();
        LJJJJJL();
        this.w = (C1871120ygN) getDitoViewModel().A.get(DitoTempo2Plugin.f);
        String bundle = getBundle();
        if (bundle == null) {
            bundle = "";
        }
        this.M = bundle;
        if (!getDitoViewModel().A.containsKey(this.M)) {
            MutableLiveData mutableLiveDataLJJJJZI = getDataCenter().LJJJJZI(1, "dito_fps_update_property");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", getBundle());
            jSONObject.put("value", true);
            mutableLiveDataLJJJJZI.setValue(jSONObject);
            getDitoViewModel().A.put(this.M, Boolean.TRUE);
        }
        if (this.v == null) {
            C1871120ygN c1871120ygN = this.w;
            if (c1871120ygN != null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ditoTempo2View = c1871120ygN.LIZIZ(context);
                Intrinsics.checkNotNullParameter(ditoTempo2View, "ditoTempo2View");
                ((ArrayList) c1871120ygN.LJIJI).add(new WeakReference(ditoTempo2View));
            } else {
                ditoTempo2View = null;
            }
            this.v = ditoTempo2View;
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.C);
            }
            addOnAttachStateChangeListener(this.B);
            setOnSizeChangedListener(new ALambdaS868S0100000_37(this, 193));
            TempoView tempoView = this.v;
            if (tempoView != null) {
                tempoView.LJII(new InterfaceC996620bvt() { // from class: X.0zZq
                    @Override // X.InterfaceC996620bvt
                    public final void LIZIZ(C0CVD loadResult) throws JSONException {
                        String str;
                        boolean z;
                        C1910330zhc c1910330zhc;
                        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                        DitoTempo2View ditoTempo2View2 = this.LIZ;
                        ViewGroup.LayoutParams layoutParams = ditoTempo2View2.getLayoutParams();
                        if (layoutParams == null || layoutParams.height != -2) {
                            ViewGroup.LayoutParams layoutParams2 = ditoTempo2View2.getLayoutParams();
                            if (layoutParams2 != null) {
                                layoutParams2.height = -2;
                            }
                            ditoTempo2View2.requestLayout();
                        }
                        MutableLiveData mutableLiveDataLJJJJZI2 = this.LIZ.getDataCenter().LJJJJZI(1, "lynx_fmp_live_data");
                        JSONObject jSONObject2 = new JSONObject();
                        C1905690za8 model = this.LIZ.getModel();
                        if (model == null || (c1910330zhc = model.LIZIZ) == null || (str = c1910330zhc.LIZIZ) == null) {
                            str = "";
                        }
                        JSONObject jSONObjectPut = jSONObject2.put("viewTag", str).put("isSuccess", "0").put("bundleName", this.LIZ.M).put("height", this.LIZ.getHeight()).put("geckoId", -1).put("fmpInvalid", this.LIZ.L).put("lynxLoadState", DelegateStatus.FAIL);
                        TempoView tempo2View = this.LIZ.getTempo2View();
                        if (tempo2View != null && tempo2View.getVisibility() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        mutableLiveDataLJJJJZI2.setValue(jSONObjectPut.put("lynxVisible", z).put("lynxPreload", false));
                        this.LIZ.LJJIIZ(true);
                        DitoTempo2View ditoTempo2View3 = this.LIZ;
                        ditoTempo2View3.getClass();
                        ThreadPoolHelper.getIOExecutor().submit(new RunnableC1905630za2(ditoTempo2View3, "tempo load fail", "tempo_load_fail"));
                    }

                    @Override // X.InterfaceC996620bvt
                    public final void LIZ(String str, C0CVD loadResult, JSONObject metricsInfo) {
                        String str2;
                        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                        Intrinsics.checkNotNullParameter(metricsInfo, "metricsInfo");
                        MutableLiveData mutableLiveDataLJJJJZI2 = this.LIZ.getDataCenter().LJJJJZI(1, "poi_all_card_perf_info_detail_data");
                        C1905690za8 model = this.LIZ.getModel();
                        if (model != null) {
                            str2 = model.LIZIZ.LIZIZ;
                        } else {
                            str2 = null;
                        }
                        mutableLiveDataLJJJJZI2.setValue(metricsInfo.put("node_tag", str2));
                    }

                    @Override // X.InterfaceC996620bvt
                    public final void LIZJ(String str, C0CVD loadResult, JSONObject metricsInfo) throws JSONException {
                        String str2;
                        Map<String, Object> mapLJIIJ;
                        C1910330zhc c1910330zhc;
                        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                        Intrinsics.checkNotNullParameter(metricsInfo, "metricsInfo");
                        boolean z = true;
                        MutableLiveData mutableLiveDataLJJJJZI2 = this.LIZ.getDataCenter().LJJJJZI(1, "lynx_fmp_live_data");
                        JSONObject jSONObject2 = new JSONObject();
                        C1905690za8 model = this.LIZ.getModel();
                        if (model == null || (c1910330zhc = model.LIZIZ) == null || (str2 = c1910330zhc.LIZIZ) == null) {
                            str2 = "";
                        }
                        JSONObject jSONObjectPut = jSONObject2.put("viewTag", str2).put("isSuccess", ProfileManager.VERSION).put("bundleName", this.LIZ.M).put("height", this.LIZ.getHeight()).put("geckoId", -1).put("fmpInvalid", this.LIZ.L).put("lynxLoadState", DelegateStatus.SUCCESS);
                        TempoView tempo2View = this.LIZ.getTempo2View();
                        if (tempo2View == null || tempo2View.getVisibility() != 0) {
                            z = false;
                        }
                        JSONObject jSONObjectPut2 = jSONObjectPut.put("lynxVisible", z).put("lynxPreload", false);
                        C1905690za8 model2 = this.LIZ.getModel();
                        if (model2 != null) {
                            mapLJIIJ = model2.LJIIJ();
                        } else {
                            mapLJIIJ = null;
                        }
                        mutableLiveDataLJJJJZI2.setValue(jSONObjectPut2.put("dataSize", mapLJIIJ));
                        DitoTempo2View ditoTempo2View2 = this.LIZ;
                        ditoTempo2View2.getClass();
                        ThreadPoolHelper.getIOExecutor().submit(new RunnableC1905630za2(ditoTempo2View2, null, null));
                    }
                });
            }
        }
        if (this.v != null) {
            LJJJJJL();
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public void onDestroy() {
        super.onDestroy();
        LJJJJJ();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.C);
        }
        removeOnAttachStateChangeListener(this.B);
        TempoView tempoView = this.v;
        if (tempoView != null) {
            tempoView.C = ViewLoadStatus.DESTROYED;
            tempoView.getVmRuntime().destroy();
            tempoView.getEventCenter().LIZLLL();
            Collection<NodeHolder> collectionValues = tempoView.h.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "nodeHolderMap.values");
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                ((NodeHolder) it.next()).LJIIIIZZ();
            }
            ExposureManager exposureManager = tempoView.n;
            if (exposureManager != null) {
                QmiHandler.removeCallbacksAndMessages2(exposureManager.LIZLLL, null);
                tempoView.removeOnAttachStateChangeListener(exposureManager.LJIIIIZZ);
                exposureManager.LIZIZ.clear();
                exposureManager.LIZ();
            }
            tempoView.h.clear();
            ((CopyOnWriteArrayList) tempoView.u).clear();
            tempoView.l.clear();
            tempoView.o.clear();
            tempoView.D = null;
            tempoView.v = null;
            Job.DefaultImpls.cancel$default((Job) tempoView.w.LIZIZ, (CancellationException) null, 1, (Object) null);
        }
        N = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.host.tempo2.view.DitoTempo2View.LJJJJLL():void");
    }

    private final void setOnSizeChangedListener(Function0<Unit> function0) {
        this.I = function0;
    }

    public final void setEngine(C1871120ygN c1871120ygN) {
        this.w = c1871120ygN;
    }

    public final void setTempo2View(TempoView tempoView) {
        this.v = tempoView;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIIZ(boolean z) {
        super.LJJIIZ(z);
        LJJJJJ();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
        C1913010zlw c1913010zlw = this.E;
        if (c1913010zlw != null) {
            c1913010zlw.LJ(canvas);
        }
    }

    public static DelegateStatus LJJJJL(ViewLoadStatus viewLoadStatus) {
        if (viewLoadStatus != null) {
            int i = C1869380ydZ.LIZ[viewLoadStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return DelegateStatus.DESTROYED;
                            }
                        } else {
                            return DelegateStatus.FAIL;
                        }
                    } else {
                        return DelegateStatus.SUCCESS;
                    }
                } else {
                    return DelegateStatus.LOADING;
                }
            } else {
                return DelegateStatus.INIT;
            }
        }
        return DelegateStatus.INIT;
    }

    @Override // X.InterfaceC1911690zjo
    public final View LJ(String id) {
        boolean z;
        TempoView tempoView;
        NodeHolder nodeHolderLJIIIZ;
        Intrinsics.checkNotNullParameter(id, "id");
        if (id.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || (tempoView = this.v) == null || (nodeHolderLJIIIZ = tempoView.LJIIIZ(id)) == null) {
            return null;
        }
        return nodeHolderLJIIIZ.LJIILL();
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.hos.tempo2.v.DitoTempo2View", "com_bytedance_locallife_host_tempo2_view_DitoTempo2View_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0zZv, java.util.TimerTask] */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJ(int i, int i2) {
        String asString;
        DitoNode ditoNode;
        C1279420jI1 data;
        JsonObject jsonObject;
        JsonPrimitive asJsonPrimitive;
        super.LJJJ(i, i2);
        C1905690za8 model = getModel();
        if (model != null && (ditoNode = model.LIZIZ.LIZ) != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null && (asJsonPrimitive = jsonObject.getAsJsonPrimitive("skeleton_data")) != null) {
            asString = asJsonPrimitive.getAsString();
        } else {
            asString = null;
        }
        int iLIZIZ = 0;
        if (this.F.compareAndSet(0, 1)) {
            this.G = new PthreadTimer("itoTempo2View");
            ?? r3 = new TransmitTimerTask() { // from class: X.0zZv
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        this.b.LJJIIZ(true);
                    } finally {
                        StackCarrier.restore(this);
                    }
                }
            };
            this.H = r3;
            PthreadTimer pthreadTimer = this.G;
            if (pthreadTimer != 0) {
                pthreadTimer.schedule((TimerTask) r3, PageSessionHandleDelay.DEFAULT);
            }
            Dito dito = Dito.LIZ;
            InterfaceC1905620za1 interfaceC1905620za1LJIIIIZZ = C1912680zlP.LJIIIIZZ();
            if (interfaceC1905620za1LJIIIIZZ != null) {
                iLIZIZ = ((C1905570zZw) interfaceC1905620za1LJIIIIZZ).LIZIZ(PerfStandard.MEDIUM);
            }
            int i3 = C1905550zZu.LIZ;
            int iLIZ = C1905550zZu.LIZ(getContext());
            if (iLIZIZ > 0 && iLIZ >= iLIZIZ && !TextUtils.isEmpty(asString)) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                Intrinsics.checkNotNull(asString);
                this.E = new C1913010zlw(context, asString);
                invalidate();
            }
        }
    }

    public final void LJJJJZ(final String str, Map<String, ? extends Object> map) {
        Object objCreateFailure;
        String str2;
        String str3;
        String string;
        boolean z;
        boolean zLIZIZ;
        Integer numLIZJ;
        Long lLIZ;
        String queryParameter;
        boolean z2;
        boolean z3;
        Integer value;
        final C1871120ygN c1871120ygN;
        Set<String> queryParameterNames;
        Map<String, ? extends Object> mapEmptyMap = map;
        HostServiceUtilsKt.LJIIZILJ().LJIIJJI();
        try {
            objCreateFailure = Uri.parse(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.hos.tempo2.v.DitoTempo2View", "loadCard", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        C997220bwr c997220bwr = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Uri uri = (Uri) objCreateFailure;
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(LJJJJLI());
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Pair[] pairArr = new Pair[2];
        String str4 = getDitoViewModel().z.get("dito_trace_session_id");
        if (str4 == null) {
            str4 = "";
        }
        boolean z4 = false;
        pairArr[0] = TuplesKt.to("trace_session_id", str4);
        pairArr[1] = TuplesKt.to("font_scale", String.valueOf(HostServiceUtilsKt.LJIL().getCurrentFontScale()));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (uri != null && (queryParameterNames = uri.getQueryParameterNames()) != null) {
            for (String str5 : queryParameterNames) {
                String queryParameter2 = uri.getQueryParameter(str5);
                if (queryParameter2 == null) {
                    queryParameter2 = "";
                }
                mapMutableMapOf.put(str5, queryParameter2);
            }
        }
        linkedHashMap2.put("queryItems", mapMutableMapOf);
        linkedHashMap2.putAll(C1909630zgU.LIZJ(this));
        linkedHashMap2.putAll(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("appTheme", "light")));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("pageQueryItems", getDitoViewModel().B);
        linkedHashMap3.put("imageSimpleCache", 1);
        linkedHashMap2.putAll(linkedHashMap3);
        linkedHashMap.put("__extraProps", linkedHashMap2);
        Integer numLIZ = PoiTempo2JsonConfig.LIZIZ().LIZ();
        if (numLIZ != null && numLIZ.intValue() == 1 && (c1871120ygN = this.w) != null) {
            Choreographer choreographer = Choreographer.getInstance();
            Intrinsics.checkNotNullExpressionValue(choreographer, "getInstance(...)");
            C2272091Dpk.LIZJ(choreographer, new Runnable() { // from class: X.0cED
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1871120ygN.getClass();
                    C1870400yfD.LIZ.LIZIZ("cur_frame_commit");
                }
            }, 0L);
        }
        TempoView tempoView = this.v;
        if (tempoView != null) {
            Map<String, ? extends Object> tempoGlobalProps = getTempoGlobalProps();
            C1905690za8 model = getModel();
            if (model != null) {
                str2 = model.LIZIZ.LIZIZ;
            } else {
                str2 = null;
            }
            C1905690za8 model2 = getModel();
            if (model2 != null) {
                str3 = model2.LIZIZ.LIZIZ;
            } else {
                str3 = null;
            }
            C1905690za8 model3 = getModel();
            if (model3 != null) {
                string = Integer.valueOf(model3.hashCode()).toString();
            } else {
                string = null;
            }
            float fLIZJ = HostServiceUtilsKt.LJIL().LIZJ();
            if (PoiTempo2JsonConfig.LIZIZ().LIZLLL() != 1 && (PoiTempo2JsonConfig.LIZIZ().LJ() == 1 || getDataCenter().LJJJJZ().getValue() == null || ((value = getDataCenter().LJJJJZ().getValue()) != null && value.intValue() == 0))) {
                z = true;
            } else {
                z = false;
            }
            C996070bv0 c996070bv0 = new C996070bv0(str2, str3, fLIZJ, string, z, null, 2016);
            C1905580zZx c1905580zZxLJIILIIL = PoiTempo2JsonConfig.LIZIZ().LJIILIIL();
            if (c1905580zZxLJIILIIL != null) {
                zLIZIZ = c1905580zZxLJIILIIL.LIZIZ();
            } else {
                zLIZIZ = false;
            }
            C1905580zZx c1905580zZxLJIILIIL2 = PoiTempo2JsonConfig.LIZIZ().LJIILIIL();
            if (c1905580zZxLJIILIIL2 != null) {
                numLIZJ = c1905580zZxLJIILIIL2.LIZJ();
            } else {
                numLIZJ = null;
            }
            C1905580zZx c1905580zZxLJIILIIL3 = PoiTempo2JsonConfig.LIZIZ().LJIILIIL();
            if (c1905580zZxLJIILIIL3 != null) {
                lLIZ = c1905580zZxLJIILIIL3.LIZ();
            } else {
                lLIZ = null;
            }
            C965940b8P c965940b8P = new C965940b8P(zLIZIZ, numLIZJ, lLIZ);
            if (uri == null) {
                queryParameter = null;
            } else {
                try {
                    queryParameter = uri.getQueryParameter("preMeasureSpec");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.hos.tempo2.v.DitoTempo2View", "createPreMeasureSpec", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (Intrinsics.areEqual(queryParameter, ProfileManager.VERSION)) {
                int i = C1878530ysK.LIZIZ;
                if (i <= 0) {
                    C1878530ysK.LIZ();
                    i = C1878530ysK.LIZIZ;
                    if (i <= 0) {
                        i = 0;
                    }
                }
                c997220bwr = new C997220bwr(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            }
            Integer numLJIIJ = PoiTempo2JsonConfig.LIZIZ().LJIIJ();
            if (numLJIIJ != null && numLJIIJ.intValue() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (PoiTempo2JsonConfig.LIZIZ().LJIIJJI() == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            Integer numLJIILJJIL = PoiTempo2JsonConfig.LIZIZ().LJIILJJIL();
            if (numLJIILJJIL != null && numLJIILJJIL.intValue() == 1) {
                z4 = true;
            }
            tempoView.LJIIJJI(str, linkedHashMap, tempoGlobalProps, c996070bv0, new C996100bv3(c965940b8P, Boolean.valueOf(z3), Boolean.valueOf(z2), c997220bwr, Boolean.valueOf(z4), false, 480));
        }
        ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: X.0zZr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
                String str6 = null;
                Cube.LIZ(str, linkedHashMap, 0, 20);
                MutableLiveData mutableLiveDataLJJJJZI = this.getDataCenter().LJJJJZI(1, "poi_all_card_perf_info_detail_data");
                JSONObject jSONObject = new JSONObject();
                C1905690za8 model4 = this.getModel();
                if (model4 != null) {
                    str6 = model4.LIZIZ.LIZIZ;
                }
                mutableLiveDataLJJJJZI.setValue(jSONObject.put("node_tag", str6).put("life_local_card_data_length", C02A8.LIZJ(linkedHashMap).length()));
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0zZs] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0zZt] */
    public DitoTempo2View(Context context, AttributeSet attributeSet, int i) {
        Boolean bool;
        Map<String, Object> map;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        final PoiTempo2View poiTempo2View = (PoiTempo2View) this;
        this.B = new View.OnAttachStateChangeListener() { // from class: X.0zZs
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                ViewTreeObserver viewTreeObserver = v.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, poiTempo2View.C);
                }
            }
        };
        this.C = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0zZt
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int width;
                DitoTempo2View ditoTempo2View = poiTempo2View;
                Function0<Unit> function0 = ditoTempo2View.I;
                if (function0 != null) {
                    TempoView tempoView = ditoTempo2View.v;
                    int height = 0;
                    if (tempoView != null) {
                        width = tempoView.getWidth();
                    } else {
                        width = 0;
                    }
                    TempoView tempoView2 = ditoTempo2View.v;
                    if (tempoView2 != null) {
                        height = tempoView2.getHeight();
                    }
                    if (width != ditoTempo2View.f7999J || height != ditoTempo2View.K) {
                        function0.invoke();
                        ditoTempo2View.f7999J = width;
                        ditoTempo2View.K = height;
                    }
                }
            }
        };
        boolean zBooleanValue = false;
        this.F = new AtomicInteger(0);
        this.f7999J = Integer.MIN_VALUE;
        this.K = Integer.MIN_VALUE;
        C1905690za8 model = getModel();
        Object obj = null;
        if (model != null && (map = model.LJ) != null) {
            obj = ((LinkedHashMap) map).get("fmp_invalid_tag");
        }
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            zBooleanValue = bool.booleanValue();
        }
        this.L = zBooleanValue;
        this.M = "";
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        C1913010zlw c1913010zlw = this.E;
        if (c1913010zlw != null) {
            c1913010zlw.LJFF(i, i2);
        }
    }
}
