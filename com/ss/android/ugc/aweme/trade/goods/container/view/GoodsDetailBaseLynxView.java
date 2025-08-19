package com.ss.android.ugc.aweme.trade.goods.container.view;

import X.C028L;
import X.C0XNL;
import X.C16GN;
import X.C16OK;
import X.C16PJ;
import X.C16QN;
import X.C16RH;
import X.C16RO;
import X.C16TF;
import X.C16TR;
import X.C16V9;
import X.C1909810zgm;
import X.C1909840zgp;
import X.C1910320zhb;
import X.C20806916Nk;
import X.C20813716Qa;
import X.C20821216Sx;
import X.C20821816Td;
import X.C513220Jxl;
import X.InterfaceC20811916Pi;
import X.InterfaceC20812616Pp;
import X.InterfaceC20813116Pu;
import X.InterfaceC20822816Tn;
import X.InterfaceC2178208Yn;
import Y.AObjectS93S0200000_42;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView;
import com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener;
import com.bytedance.ies.ugc.aweme.dito.model.LynxDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailBaseLynxView;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS167S1100000_42;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class GoodsDetailBaseLynxView extends AbsDitoBaseLynxView<C20806916Nk> implements C16V9, C16QN, ByteXGenericLifecycleObserver {
    public final Lazy C1;
    public boolean C2;
    public C16OK C3;
    public boolean G2;
    public final C20821216Sx G3;
    public final InterfaceC20811916Pi H0;
    public C16TR H1;
    public boolean H2;
    public final C16TF H3;
    public final InterfaceC20813116Pu L0;
    public C16TR L1;
    public final InterfaceC20812616Pp P0;
    public String P1;
    public boolean P2;
    public long T1;
    public boolean T2;
    public final InterfaceC2178208Yn V0;
    public boolean V1;
    public boolean V2;
    public final C16RH W;
    public final C16RO b1;
    public boolean b2;
    public final InterfaceC20822816Tn g1;
    public boolean g2;
    public boolean o3;
    public final CompositeDisposable p1;
    public boolean p2;
    public final Rect u1;
    public long u2;
    public IPoiLynxKitDelegate v1;
    public int v2;
    public String x1;
    public final Set<Disposable> x2;
    public Object y1;
    public final AObjectS93S0200000_42 y2;

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final boolean LJJLIIIJJI(View view) {
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final boolean LJJLIIIJJIZ(View view) {
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final boolean LJJLIIIJLJLI(C1909810zgm message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return false;
    }

    public void LJLJL() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final IPoiLynxKitDelegate LJJLIIIJ() {
        return this.v1;
    }

    public final CompositeDisposable getCompositeDisposable() {
        return this.p1;
    }

    public final IPoiLynxKitDelegate getDelegate() {
        return this.v1;
    }

    public final Object getLastData() {
        return this.y1;
    }

    public final C16RH getPage() {
        return this.W;
    }

    public final InterfaceC2178208Yn getRecoverProvider() {
        return this.V0;
    }

    public final String getTempRawData() {
        return this.x1;
    }

    public final InterfaceC20812616Pp getTrackManagerProvider() {
        return this.P0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    private final String getNodeTag() {
        C1910320zhb c1910320zhb;
        ?? model = getModel();
        if (model != 0 && (c1910320zhb = model.LIZIZ) != null) {
            return c1910320zhb.LIZIZ;
        }
        return null;
    }

    @Override // X.C16V9
    public final void LJIIIIZZ() {
        setVisibility(0);
        new ALambdaS873S0100000_42(this, 602);
    }

    @Override // X.C16V9
    public final void LJIILLIIL() {
        setVisibility(4);
        new ALambdaS873S0100000_42(this, 601);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public String getContainerID() {
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate != null) {
            return iPoiLynxKitDelegate.getContainerID();
        }
        return null;
    }

    public final boolean getDitoLynxDataDeserializationOptimizeOpen() {
        return ((Boolean) this.C1.getValue()).booleanValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public View getRealView() {
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate != null) {
            return iPoiLynxKitDelegate.realView();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // X.C16V9
    public String getViewTag() {
        C1910320zhb c1910320zhb;
        ?? model = getModel();
        if (model != 0 && (c1910320zhb = model.LIZIZ) != null) {
            return c1910320zhb.LIZIZ;
        }
        return null;
    }

    @Override // X.C16V9
    public final boolean LJIIL() {
        View viewRealView;
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate == null || (viewRealView = iPoiLynxKitDelegate.realView()) == null) {
            return false;
        }
        new ALambdaS567S0200000_42(this, viewRealView, 55);
        if (viewRealView.getWidth() <= 0 || viewRealView.getHeight() <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJIL() {
        super.LJJIL();
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.sendEvent("poi_d_event_component_complete_show", new JSONObject());
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    private final String getNewUrl() {
        String str;
        DitoNode ditoNode;
        Map<String, String> template;
        List<String> list = C028L.LIZ;
        ?? model = getModel();
        if (model != 0 && (ditoNode = model.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
            str = template.get("url");
        } else {
            str = null;
        }
        String str2 = getDitoViewModel().y.get("dito_trace_session_id");
        if (str2 == null) {
            str2 = "";
        }
        return C028L.LIZ(str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("trace_session_id", str2)), null, 12);
    }

    public void LJLJLLL() {
        ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
        Cube.LJIIL(this.v1);
        this.v1 = this.W.R40(AbsDitoBaseLynxView.LJJL(this), new ALambdaS926S0100000_42(this, 517));
        this.H1 = this.W.E5();
        this.L1 = this.W.yd();
        this.C2 = false;
        this.G2 = false;
        this.H2 = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // X.C16V9
    public int getIndexInBody() {
        String strLJIIJ;
        ?? model;
        C1910320zhb c1910320zhb;
        C1910320zhb c1910320zhb2;
        ?? model2 = getModel();
        if (model2 != 0 && (c1910320zhb2 = model2.LIZIZ) != null) {
            strLJIIJ = C1910320zhb.LJIIJ(c1910320zhb2);
        } else {
            strLJIIJ = null;
        }
        if (Intrinsics.areEqual(strLJIIJ, "body") && (model = getModel()) != 0 && (c1910320zhb = model.LIZIZ) != null) {
            return c1910320zhb.LJIJ();
        }
        return -1;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJJL() {
        String str;
        super.LJJJJJL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnBindData: ");
        ?? model = getModel();
        Boolean boolValueOf = null;
        if (model != 0) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(": createFromDefaultView = ");
        ?? model2 = getModel();
        if (model2 != 0) {
            boolValueOf = Boolean.valueOf(C1909840zgp.LJ(model2));
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        getDataCenter().LJJJJLI().removeObserver(this.y2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    public final void LJLL() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendLynxViewShow: ");
        ?? model = getModel();
        Boolean boolValueOf = null;
        if (model != 0) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(" : hasPreload = ");
        sb.append(this.V2);
        sb.append(", createFromDefaultView = ");
        ?? model2 = getModel();
        if (model2 != 0) {
            boolValueOf = Boolean.valueOf(C1909840zgp.LJ(model2));
        }
        sb.append(boolValueOf);
        sb.append(", isViewReuseFromDefaultView = ");
        sb.append(this.G2);
        sb.append("isDelegateReuseFromDefaultView = ");
        sb.append(this.H2);
        StringBuilderCache.release(sb);
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.sendEvent("poi_d_event_component_show", new JSONObject());
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public void onDestroy() {
        String str;
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy: ");
        ?? model = getModel();
        Boolean boolValueOf = null;
        if (model != 0) {
            str = model.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(": createFromDefaultView = ");
        ?? model2 = getModel();
        if (model2 != 0) {
            boolValueOf = Boolean.valueOf(C1909840zgp.LJ(model2));
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        this.g1.GT(this);
        Iterator<Disposable> it = this.x2.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.destroy();
        }
        this.p1.clear();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public void onCreate() {
        String str;
        DitoNode ditoNode;
        Map<String, String> template;
        DitoNode ditoNode2;
        Map<String, String> template2;
        super.onCreate();
        LJLJLLL();
        this.g1.dz(this);
        EventBusWrapper.register(this);
        InterfaceC20813116Pu interfaceC20813116Pu = this.L0;
        ?? model = getModel();
        String str2 = null;
        if (model != 0 && (ditoNode2 = model.LIZIZ.LIZ) != null && (template2 = ditoNode2.getTemplate()) != null) {
            str = template2.get("url");
        } else {
            str = null;
        }
        if (interfaceC20813116Pu.LIZ(str)) {
            ?? model2 = getModel();
            if (model2 != 0 && (ditoNode = model2.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
                str2 = template.get("url");
            }
            if (!C20821816Td.LIZ(this.W.getFragment())) {
                this.L0.LIZIZ().observe(this, new C513220Jxl(new ALambdaS167S1100000_42(this, str2, 25)));
            }
        }
        getDataCenter().LJJJJZ(1, "refreshGoodsDetail").observe(this, new C513220Jxl(new ALambdaS926S0100000_42(this, 516)));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v16, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v30, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onPause() throws JSONException {
        String str;
        C1910320zhb c1910320zhb;
        String strLJIIIZ;
        C1910320zhb c1910320zhb2;
        super.onPause();
        boolean z = false;
        this.p2 = false;
        ?? model = getModel();
        if (model != 0 && C1909840zgp.LJ(model)) {
            z = true;
        }
        String strLJIIIZ2 = null;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPause: ");
            ?? model2 = getModel();
            if (model2 != 0) {
                strLJIIIZ2 = model2.LIZIZ.LIZIZ;
            }
            sb.append(strLJIIIZ2);
            sb.append(": create from default view");
            StringBuilderCache.release(sb);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onPause: ");
        ?? model3 = getModel();
        if (model3 != 0) {
            str = model3.LIZIZ.LIZIZ;
        } else {
            str = null;
        }
        sb2.append(str);
        sb2.append(": normal");
        StringBuilderCache.release(sb2);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.u2;
        if (jCurrentTimeMillis > 150 && this.v2 > 20) {
            ?? model4 = getModel();
            if (model4 != 0 && (c1910320zhb2 = model4.LIZIZ) != null) {
                strLJIIIZ = C1910320zhb.LJIIIZ(c1910320zhb2);
            } else {
                strLJIIIZ = null;
            }
            if (Intrinsics.areEqual("body", strLJIIIZ)) {
                this.u2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("stayDurationTime", jCurrentTimeMillis);
                jSONObject.put("currentHeight", this.v2);
                jSONObject.put("component", getMeasuredHeight());
                jSONObject.put("actionType", "click");
                jSONObject.put("nodeTag", getNodeTag());
                IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
                if (iPoiLynxKitDelegate != null) {
                    iPoiLynxKitDelegate.sendEvent("poi_d_event_component_hide", jSONObject);
                }
            }
        }
        ?? model5 = getModel();
        if (model5 != 0 && (c1910320zhb = model5.LIZIZ) != null) {
            strLJIIIZ2 = C1910320zhb.LJIIIZ(c1910320zhb);
        }
        if (Intrinsics.areEqual("body", strLJIIIZ2)) {
            return;
        }
        this.u2 = System.currentTimeMillis();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("stayDurationTime", jCurrentTimeMillis);
        jSONObject2.put("component", getMeasuredHeight());
        jSONObject2.put("nodeTag", getNodeTag());
        IPoiLynxKitDelegate iPoiLynxKitDelegate2 = this.v1;
        if (iPoiLynxKitDelegate2 == null) {
            return;
        }
        iPoiLynxKitDelegate2.sendEvent("poi_d_event_component_hide", jSONObject2);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v14, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v15, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v20, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v25, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public void onResume() {
        String str;
        DitoNode ditoNode;
        Map<String, String> template;
        String str2;
        String str3;
        DitoNode ditoNode2;
        Map<String, String> template2;
        super.onResume();
        String str4 = null;
        if (this.H2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onResume: ");
            ?? model = getModel();
            if (model != 0) {
                str2 = model.LIZIZ.LIZIZ;
            } else {
                str2 = null;
            }
            sb.append(str2);
            sb.append(": reuse from default view");
            StringBuilderCache.release(sb);
            if (this.T2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onResume: ");
                ?? model2 = getModel();
                if (model2 != 0) {
                    str3 = model2.LIZIZ.LIZIZ;
                } else {
                    str3 = null;
                }
                sb2.append(str3);
                sb2.append(": try sendLynxViewShow when reuse ");
                StringBuilderCache.release(sb2);
                this.T2 = false;
                if (this.V1) {
                    this.u2 = System.currentTimeMillis();
                    LJLL();
                } else {
                    InterfaceC20811916Pi interfaceC20811916Pi = this.H0;
                    ?? model3 = getModel();
                    if (model3 != 0 && (ditoNode2 = model3.LIZIZ.LIZ) != null && (template2 = ditoNode2.getTemplate()) != null) {
                        str4 = template2.get("url");
                    }
                    if (interfaceC20811916Pi.LJJIJIIJI(str4) && getGlobalVisibleRect(this.u1)) {
                        this.u2 = System.currentTimeMillis();
                        LJLL();
                    }
                }
            }
        } else {
            ?? model4 = getModel();
            if (model4 != 0 && C1909840zgp.LJ(model4)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onResume: ");
                ?? model5 = getModel();
                if (model5 != 0) {
                    str4 = model5.LIZIZ.LIZIZ;
                }
                sb3.append(str4);
                sb3.append(": create from default view");
                StringBuilderCache.release(sb3);
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onResume: ");
                ?? model6 = getModel();
                if (model6 != 0) {
                    str = model6.LIZIZ.LIZIZ;
                } else {
                    str = null;
                }
                sb4.append(str);
                sb4.append(": normal");
                StringBuilderCache.release(sb4);
                if (this.V1) {
                    this.u2 = System.currentTimeMillis();
                    LJLL();
                } else {
                    InterfaceC20811916Pi interfaceC20811916Pi2 = this.H0;
                    ?? model7 = getModel();
                    if (model7 != 0 && (ditoNode = model7.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
                        str4 = template.get("url");
                    }
                    if (interfaceC20811916Pi2.LJJIJIIJI(str4) && getGlobalVisibleRect(this.u1)) {
                        this.u2 = System.currentTimeMillis();
                        LJLL();
                    }
                }
            }
        }
        this.p2 = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c6  */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v132, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v139, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v28, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v33, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v36, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v37, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v58, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v64, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v74, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v75, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v88, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJJJI() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 978
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailBaseLynxView.LJJJJI():void");
    }

    public final void setDelegate(IPoiLynxKitDelegate iPoiLynxKitDelegate) {
        this.v1 = iPoiLynxKitDelegate;
    }

    public final void setDelegateReuseFromDefaultView(boolean z) {
        this.H2 = z;
    }

    public final void setLastData(Object obj) {
        this.y1 = obj;
    }

    public final void setTempRawData(String str) {
        this.x1 = str;
    }

    public final void setViewReuseFromDefaultView(boolean z) {
        this.G2 = z;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final LynxBaseUI LJJJLIIL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate != null) {
            return iPoiLynxKitDelegate.findLynxUIById(id);
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final View LJJJLZIJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate != null) {
            return iPoiLynxKitDelegate.findViewByIdSelector(id);
        }
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final void LJJLIIIIJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.layoutLynxUI(id);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final void LJJLIIIJILLIZJL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.measureLynxUI(id);
        }
    }

    @Subscribe
    public final void onGoodsDetailOnShowMobEvent(C20813716Qa event) {
        Unit unit;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("trace_session_id", event.LIZ);
            IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
            if (iPoiLynxKitDelegate != null) {
                iPoiLynxKitDelegate.sendEvent("gd_project_detail_show_occasion", jSONObject);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.con.v.goo27", "ogoodetosme", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.con.v.goo27", "com_ss_android_ugc_aweme_trade_goods_container_view_GoodsDetailBaseLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C16QN
    public final void LIZIZ(int i) {
        if (i > 0) {
            double px2Dp = DimensUtilKt.getPx2Dp(Integer.valueOf(i));
            DuxWindowAdaptManager.INSTANCE.getClass();
            int iRoundToInt = MathKt__MathJVMKt.roundToInt((px2Dp / DuxWindowAdaptManager.LJI(null).getWidth()) * 100);
            IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
            if (iPoiLynxKitDelegate != null) {
                IPoiLynxKitDelegate.DefaultImpls.updateGlobalProps$default(iPoiLynxKitDelegate, MapsKt__MapsKt.mapOf(TuplesKt.to("screenWidth", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(i)))), TuplesKt.to("contentWidth", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(i)))), TuplesKt.to("cubeScreenWidth", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(i)))), TuplesKt.to("padAndFoldPercent", Integer.valueOf(iRoundToInt))), null, 2, null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v19, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJL(int i) throws JSONException {
        super.LJJJJL(i);
        ?? model = getModel();
        boolean z = false;
        if (model != 0 && C1909840zgp.LJ(model)) {
            z = true;
        }
        String str = null;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewShow: ");
            ?? model2 = getModel();
            if (model2 != 0) {
                str = model2.LIZIZ.LIZIZ;
            }
            sb.append(str);
            sb.append(": create from default view");
            StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onViewShow: ");
            ?? model3 = getModel();
            if (model3 != 0) {
                str = model3.LIZIZ.LIZIZ;
            }
            sb2.append(str);
            sb2.append(": normal");
            StringBuilderCache.release(sb2);
            if (!this.g2 && i * 3 > ScreenUtil.INSTANCE.getScreenHeight() && getMeasuredHeight() > 50) {
                IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
                if (iPoiLynxKitDelegate != null) {
                    iPoiLynxKitDelegate.sendEvent("poi_d_event_component_precise_show", new JSONObject());
                }
                this.g2 = true;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - this.u2;
            if (this.v2 > i && i <= 10 && jCurrentTimeMillis > 150) {
                this.u2 = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("stayDurationTime", jCurrentTimeMillis);
                jSONObject.put("nodeTag", getNodeTag());
                jSONObject.put("actionType", "scroll");
                IPoiLynxKitDelegate iPoiLynxKitDelegate2 = this.v1;
                if (iPoiLynxKitDelegate2 != null) {
                    iPoiLynxKitDelegate2.sendEvent("poi_d_event_component_hide", jSONObject);
                }
            }
        }
        this.v2 = i;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView
    public final void LJJLI(String id, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ev, "ev");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.hitTest(id, ev);
        }
    }

    @Override // X.InterfaceC1912950zlq
    public final void ah(String eventName, Map<String, ? extends Object> map) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate != null) {
            if (map != null) {
                jSONObject = FormatExtensionKtKt.toJSONObject(map);
            } else {
                jSONObject = null;
            }
            iPoiLynxKitDelegate.sendEvent(eventName, jSONObject);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJJLL(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, boolean r14) {
        /*
            r9 = this;
            java.lang.String r6 = "channel"
            java.lang.String r5 = "bundle"
            java.lang.String r7 = "1"
            r8 = 0
            if (r12 == 0) goto L23
            int r0 = r12.length()     // Catch: java.lang.Throwable -> L20
            if (r0 <= 0) goto L23
            android.net.Uri r0 = android.net.Uri.parse(r12)     // Catch: java.lang.Throwable -> L20
            java.lang.String r4 = r0.getQueryParameter(r5)     // Catch: java.lang.Throwable -> L20
            java.lang.String r8 = r0.getQueryParameter(r6)     // Catch: java.lang.Throwable -> L2b
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2b
            r2 = r8
            r8 = r0
            goto L25
        L20:
            r3 = move-exception
            r4 = r8
            goto L2e
        L23:
            r2 = r8
            r4 = r8
        L25:
            kotlin.Result.m1866constructorimpl(r8)     // Catch: java.lang.Throwable -> L29
            goto L3f
        L29:
            r3 = move-exception
            goto L2d
        L2b:
            r3 = move-exception
            r2 = r8
        L2d:
            r8 = r2
        L2e:
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "c.s.a.u.aw.tra16.goo.con.v.goo27"
            java.lang.String r0 = "mdefvreumo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r7)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r0)
            r2 = r8
        L3f:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            if (r14 != 0) goto L48
            java.lang.String r7 = "0"
        L48:
            java.lang.String r0 = "result"
            r1.put(r0, r7)
            java.lang.String r0 = "node_tag"
            r1.put(r0, r11)
            r1.put(r5, r4)
            r1.put(r6, r2)
            java.lang.String r0 = "err_msg"
            r1.put(r0, r13)
            java.lang.String r0 = "biz_code"
            r1.put(r0, r10)
            java.lang.String r0 = "goods_detail_default_view_use_monitor"
            X.C1002310c54.LIZJ(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.trade.goods.container.view.GoodsDetailBaseLynxView.LJLJJLL(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.16Sx] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.16TF] */
    public GoodsDetailBaseLynxView(Context context, C16RH page, InterfaceC20811916Pi preloadManagerProvider, InterfaceC20813116Pu preBizApiRequestProvider, InterfaceC20812616Pp trackManagerProvider, InterfaceC2178208Yn recoverProvider, C16RO renderStateManager, InterfaceC20822816Tn breakPointProvider) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(preloadManagerProvider, "preloadManagerProvider");
        Intrinsics.checkNotNullParameter(preBizApiRequestProvider, "preBizApiRequestProvider");
        Intrinsics.checkNotNullParameter(trackManagerProvider, "trackManagerProvider");
        Intrinsics.checkNotNullParameter(recoverProvider, "recoverProvider");
        Intrinsics.checkNotNullParameter(renderStateManager, "renderStateManager");
        Intrinsics.checkNotNullParameter(breakPointProvider, "breakPointProvider");
        this.W = page;
        this.H0 = preloadManagerProvider;
        this.L0 = preBizApiRequestProvider;
        this.P0 = trackManagerProvider;
        this.V0 = recoverProvider;
        this.b1 = renderStateManager;
        this.g1 = breakPointProvider;
        this.p1 = new CompositeDisposable();
        this.u1 = new Rect();
        this.C1 = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(724));
        this.v2 = Integer.MIN_VALUE;
        this.x2 = new LinkedHashSet();
        boolean zLJIIJ = C16PJ.LJIIJ();
        this.y2 = new AObjectS93S0200000_42(this, context, 19);
        this.G3 = new DitoCubeListener() { // from class: X.16Sx
            {
                super(this.e, false, 6);
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void loadTemplateError(Throwable th) {
                super.loadTemplateError(th);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView = this.e;
                goodsDetailBaseLynxView.b1.LIZJ(false, goodsDetailBaseLynxView, th);
                this.e.LJJIJL(true);
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void onFirstScreen(CubeContext context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                super.onFirstScreen(context2);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView = this.e;
                goodsDetailBaseLynxView.b1.LJ(false, false, goodsDetailBaseLynxView);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView2 = this.e;
                if (!goodsDetailBaseLynxView2.V1) {
                    goodsDetailBaseLynxView2.V1 = true;
                    if (goodsDetailBaseLynxView2.p2) {
                        goodsDetailBaseLynxView2.u2 = System.currentTimeMillis();
                        this.e.LJLL();
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void onLoadSuccess(CubeContext context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                super.onLoadSuccess(context2);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView = this.e;
                goodsDetailBaseLynxView.o3 = true;
                if (goodsDetailBaseLynxView.C3 != null) {
                    C16TR c16trE5 = goodsDetailBaseLynxView.getPage().E5();
                    if (c16trE5 != null) {
                        c16trE5.LIZ(this.e.getDitoViewModel(), this.e.getDelegate(), (LynxDitoModel) this.e.getModel(), this.e.C3);
                    }
                    this.e.C3 = null;
                }
            }

            /* JADX WARN: Type inference failed for: r0v9, types: [com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel] */
            @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void onPageUpdate(CubeContext context2) {
                String str;
                Intrinsics.checkNotNullParameter(context2, "context");
                super.onPageUpdate(context2);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView = this.e;
                if (goodsDetailBaseLynxView.H2) {
                    if (goodsDetailBaseLynxView.p2 && goodsDetailBaseLynxView.T2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onPageUpdate: ");
                        ?? model = this.e.getModel();
                        if (model != 0) {
                            str = model.LIZIZ.LIZIZ;
                        } else {
                            str = null;
                        }
                        sb.append(str);
                        sb.append(": sendLynxViewShow when reuse ");
                        StringBuilderCache.release(sb);
                        GoodsDetailBaseLynxView goodsDetailBaseLynxView2 = this.e;
                        goodsDetailBaseLynxView2.T2 = false;
                        goodsDetailBaseLynxView2.u2 = System.currentTimeMillis();
                        this.e.LJLL();
                        return;
                    }
                    return;
                }
                if (!goodsDetailBaseLynxView.V2 || goodsDetailBaseLynxView.b2) {
                    return;
                }
                goodsDetailBaseLynxView.b2 = true;
                goodsDetailBaseLynxView.b1.LJ(true, false, goodsDetailBaseLynxView);
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void beforeUpdateProps(Map<String, Object> globalProps) {
                Intrinsics.checkNotNullParameter(globalProps, "globalProps");
                int iA1 = this.e.g1.a1();
                if (iA1 > 0) {
                    globalProps.put("screenWidth", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(iA1))));
                    globalProps.put("contentWidth", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(iA1))));
                    globalProps.put("cubeScreenWidth", Integer.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(iA1))));
                    double px2Dp = DimensUtilKt.getPx2Dp(Integer.valueOf(iA1));
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    globalProps.put("padAndFoldPercent", Integer.valueOf(MathKt__MathJVMKt.roundToInt((px2Dp / DuxWindowAdaptManager.LJI(null).getWidth()) * 100)));
                }
                if (ABManager.getInstance().getIntValue(true, "trade_mobile_adapter_enable", 31744, 0) == 1 && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() && !IPadCommonServiceDelegate.INSTANCE.isPad()) {
                    globalProps.put("mobileAdapterScaleEnable", Boolean.TRUE);
                    globalProps.put("mobileAdapterScale", Float.valueOf(DimensUtilKt.getPx2Dp(Double.valueOf(ScreenUtil.INSTANCE.getScreenWidth())) / 375.0f));
                }
                super.beforeUpdateProps(globalProps);
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void onLoadUriFailed(String uri, CubeContext context2, Throwable cause) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(cause, "cause");
                super.onLoadUriFailed(uri, context2, cause);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView = this.e;
                goodsDetailBaseLynxView.b1.LIZJ(false, goodsDetailBaseLynxView, cause);
                this.e.LJJIJL(true);
            }
        };
        this.H3 = new DitoCubeListener() { // from class: X.16TF
            {
                super(this.e, false, 6);
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void loadTemplateError(Throwable th) {
                super.loadTemplateError(th);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView = this.e;
                goodsDetailBaseLynxView.b1.LIZJ(true, goodsDetailBaseLynxView, th);
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void onFirstScreen(CubeContext context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                super.onFirstScreen(context2);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView = this.e;
                goodsDetailBaseLynxView.b1.LJ(false, true, goodsDetailBaseLynxView);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView2 = this.e;
                if (!goodsDetailBaseLynxView2.V1) {
                    goodsDetailBaseLynxView2.V1 = true;
                }
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void onPageUpdate(CubeContext context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                super.onPageUpdate(context2);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView = this.e;
                if (goodsDetailBaseLynxView.V2 && !goodsDetailBaseLynxView.b2) {
                    goodsDetailBaseLynxView.b2 = true;
                    goodsDetailBaseLynxView.b1.LJ(true, true, goodsDetailBaseLynxView);
                }
            }

            @Override // com.bytedance.ies.ugc.aweme.dito.lynx.DitoCubeListener, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
            public final void onLoadUriFailed(String uri, CubeContext context2, Throwable cause) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(cause, "cause");
                super.onLoadUriFailed(uri, context2, cause);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView = this.e;
                goodsDetailBaseLynxView.b1.LIZJ(true, goodsDetailBaseLynxView, cause);
            }
        };
        if (zLJIIJ || C16GN.LJ(this)) {
            setMinimumHeight(1);
        }
    }
}
