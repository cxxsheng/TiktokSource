package com.bytedance.locallife.pdp.container.view;

import X.C028M;
import X.C0XNL;
import X.C1276160jCl;
import X.C1539820q41;
import X.C16GP;
import X.C16OJ;
import X.C16PC;
import X.C16PI;
import X.C16PK;
import X.C16QM;
import X.C16RG;
import X.C16RN;
import X.C16TE;
import X.C16TP;
import X.C16UM;
import X.C1906080zal;
import X.C1907990zdq;
import X.C1910160zhL;
import X.C1910330zhc;
import X.C207611165u;
import X.C20807116Nm;
import X.C20813716Qa;
import X.C20821416Sz;
import X.C20821716Tc;
import X.InterfaceC20811816Ph;
import X.InterfaceC20812516Po;
import X.InterfaceC20822716Tm;
import X.InterfaceC2177708Yi;
import Y.AObjectS93S0200000_42;
import Y.AObserverS125S1100000_42;
import Y.AObserverS271S0100000_42;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.ExtFunctionKt;
import com.bytedance.locallife.cube.api.config.CubeContext;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView;
import com.bytedance.locallife.dito.common.lynx.DitoCubeListener;
import com.bytedance.locallife.dito.common.model.LynxDitoModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.pdp.container.view.GoodsDetailBaseLynxView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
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
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class GoodsDetailBaseLynxView extends AbsDitoBaseLynxView<C20807116Nm> implements C16UM, C16QM, ByteXGenericLifecycleObserver {
    public final Lazy C1;
    public boolean C2;
    public C16OJ C3;
    public boolean G2;
    public final C20821416Sz G3;
    public final InterfaceC20811816Ph H0;
    public C16TP H1;
    public boolean H2;
    public final C16TE H3;
    public final C16PC L0;
    public C16TP L1;
    public final InterfaceC20812516Po P0;
    public String P1;
    public boolean P2;
    public long T1;
    public boolean T2;
    public final InterfaceC2177708Yi V0;
    public boolean V1;
    public boolean V2;
    public final C16RG W;
    public final C16RN b1;
    public boolean b2;
    public final InterfaceC20822716Tm g1;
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

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final boolean LJJJZ(View view) {
        return false;
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final boolean LJJL(View view) {
        return false;
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final boolean LJJLI(C1907990zdq message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return false;
    }

    public void LJLJJI() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final IPoiLynxKitDelegate LJJJLL() {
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

    public final C16RG getPage() {
        return this.W;
    }

    public final InterfaceC2177708Yi getRecoverProvider() {
        return this.V0;
    }

    public final String getTempRawData() {
        return this.x1;
    }

    public final InterfaceC20812516Po getTrackManagerProvider() {
        return this.P0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    private final String getNodeTag() {
        C1910330zhc c1910330zhc;
        ?? model = getModel();
        if (model != 0 && (c1910330zhc = model.LIZIZ) != null) {
            return c1910330zhc.LIZIZ;
        }
        return null;
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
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

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public View getRealView() {
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate != null) {
            return iPoiLynxKitDelegate.realView();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // X.C16UM
    public String getViewTag() {
        C1910330zhc c1910330zhc;
        ?? model = getModel();
        if (model != 0 && (c1910330zhc = model.LIZIZ) != null) {
            return c1910330zhc.LIZIZ;
        }
        return null;
    }

    @Override // X.C16UM
    public final void LJIIIIZZ() {
        setVisibility(0);
        new ALambdaS873S0100000_42(this, 107);
        HostServiceUtilsKt.LJIIZILJ().LIZLLL();
    }

    @Override // X.C16UM
    public final void LJIILLIIL() {
        setVisibility(4);
        new ALambdaS873S0100000_42(this, 106);
        HostServiceUtilsKt.LJIIZILJ().LIZLLL();
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJIJ() {
        super.LJJIJ();
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.sendEvent("poi_d_event_component_complete_show", new JSONObject());
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    private final String getNewUrl() {
        String str;
        DitoNode ditoNode;
        Map<String, String> template;
        List<String> list = C028M.LIZ;
        ?? model = getModel();
        if (model != 0 && (ditoNode = model.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
            str = template.get("url");
        } else {
            str = null;
        }
        String str2 = getDitoViewModel().z.get("dito_trace_session_id");
        if (str2 == null) {
            str2 = "";
        }
        return C028M.LIZ(str, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("trace_session_id", str2)));
    }

    @Override // X.C16UM
    public final boolean LJIIL() {
        View viewRealView;
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate != null && (viewRealView = iPoiLynxKitDelegate.realView()) != null) {
            new ALambdaS567S0200000_42(this, viewRealView, 12);
            HostServiceUtilsKt.LJIIZILJ().LIZLLL();
            if (viewRealView.getWidth() > 0 && viewRealView.getHeight() > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void LJLJJL() {
        C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
        Cube.LJIIJJI(this.v1);
        this.v1 = this.W.PO(AbsDitoBaseLynxView.LJJJJLL(this), new ALambdaS926S0100000_42(this, 133));
        this.H1 = this.W.E5();
        this.L1 = this.W.yd();
        this.C2 = false;
        this.G2 = false;
        this.H2 = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // X.C16UM
    public int getIndexInBody() {
        String strLJIIIIZZ;
        ?? model;
        C1910330zhc c1910330zhc;
        C1910330zhc c1910330zhc2;
        ?? model2 = getModel();
        if (model2 != 0 && (c1910330zhc2 = model2.LIZIZ) != null) {
            strLJIIIIZZ = C1910330zhc.LJIIIIZZ(c1910330zhc2);
        } else {
            strLJIIIIZZ = null;
        }
        if (Intrinsics.areEqual(strLJIIIIZZ, "body") && (model = getModel()) != 0 && (c1910330zhc = model.LIZIZ) != null) {
            return c1910330zhc.LJIILLIIL();
        }
        return -1;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJI() {
        String str;
        super.LJJJI();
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
            boolValueOf = Boolean.valueOf(C1910160zhL.LJ(model2));
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        getDataCenter().LJJJJLL().removeObserver(this.y2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    public final void LJLJJLL() {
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
            boolValueOf = Boolean.valueOf(C1910160zhL.LJ(model2));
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

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public void onCreate() {
        String str;
        DitoNode ditoNode;
        Map<String, String> template;
        DitoNode ditoNode2;
        Map<String, String> template2;
        super.onCreate();
        LJLJJL();
        this.g1.Ty(this);
        C207611165u.LIZIZ(this);
        C16PC c16pc = this.L0;
        ?? model = getModel();
        String str2 = null;
        if (model != 0 && (ditoNode2 = model.LIZIZ.LIZ) != null && (template2 = ditoNode2.getTemplate()) != null) {
            str = template2.get("url");
        } else {
            str = null;
        }
        if (c16pc.LIZ(str)) {
            ?? model2 = getModel();
            if (model2 != 0 && (ditoNode = model2.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
                str2 = template.get("url");
            }
            if (!C20821716Tc.LIZ(this.W.getFragment())) {
                this.L0.LIZIZ().observe(this, new AObserverS125S1100000_42(this, str2, 0));
            }
        }
        getDataCenter().LJJJJZI(1, "refreshGoodsDetail").observe(this, new AObserverS271S0100000_42(this, 13));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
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
            boolValueOf = Boolean.valueOf(C1910160zhL.LJ(model2));
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        this.g1.Xf(this);
        Iterator<Disposable> it = this.x2.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.destroy();
        }
        this.p1.clear();
        C207611165u.LIZJ(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v16, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v30, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onPause() throws JSONException {
        String str;
        C1910330zhc c1910330zhc;
        String strLJII;
        C1910330zhc c1910330zhc2;
        super.onPause();
        boolean z = false;
        this.p2 = false;
        ?? model = getModel();
        if (model != 0 && C1910160zhL.LJ(model)) {
            z = true;
        }
        String strLJII2 = null;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPause: ");
            ?? model2 = getModel();
            if (model2 != 0) {
                strLJII2 = model2.LIZIZ.LIZIZ;
            }
            sb.append(strLJII2);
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
            if (model4 != 0 && (c1910330zhc2 = model4.LIZIZ) != null) {
                strLJII = C1910330zhc.LJII(c1910330zhc2);
            } else {
                strLJII = null;
            }
            if (Intrinsics.areEqual("body", strLJII)) {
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
        if (model5 != 0 && (c1910330zhc = model5.LIZIZ) != null) {
            strLJII2 = C1910330zhc.LJII(c1910330zhc);
        }
        if (Intrinsics.areEqual("body", strLJII2)) {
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

    /* JADX WARN: Type inference failed for: r1v1, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v14, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v15, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v20, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v25, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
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
                    LJLJJLL();
                } else {
                    InterfaceC20811816Ph interfaceC20811816Ph = this.H0;
                    ?? model3 = getModel();
                    if (model3 != 0 && (ditoNode2 = model3.LIZIZ.LIZ) != null && (template2 = ditoNode2.getTemplate()) != null) {
                        str4 = template2.get("url");
                    }
                    if (interfaceC20811816Ph.LJJIJIIJI(str4) && getGlobalVisibleRect(this.u1)) {
                        this.u2 = System.currentTimeMillis();
                        LJLJJLL();
                    }
                }
            }
        } else {
            ?? model4 = getModel();
            if (model4 != 0 && C1910160zhL.LJ(model4)) {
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
                    LJLJJLL();
                } else {
                    InterfaceC20811816Ph interfaceC20811816Ph2 = this.H0;
                    ?? model7 = getModel();
                    if (model7 != 0 && (ditoNode = model7.LIZIZ.LIZ) != null && (template = ditoNode.getTemplate()) != null) {
                        str4 = template.get("url");
                    }
                    if (interfaceC20811816Ph2.LJJIJIIJI(str4) && getGlobalVisibleRect(this.u1)) {
                        this.u2 = System.currentTimeMillis();
                        LJLJJLL();
                    }
                }
            }
        }
        this.p2 = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c7  */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r2v131, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r2v138, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r2v21, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r2v26, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r2v31, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r2v34, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r2v35, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r2v56, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r2v63, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r2v64, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r2v73, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r2v86, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJIL() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 984
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.container.view.GoodsDetailBaseLynxView.LJJIL():void");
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

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final LynxBaseUI LJJJJJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate != null) {
            return iPoiLynxKitDelegate.findLynxUIById(id);
        }
        return null;
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final View LJJJJL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate != null) {
            return iPoiLynxKitDelegate.findViewByIdSelector(id);
        }
        return null;
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final void LJJJLIIL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.layoutLynxUI(id);
        }
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final void LJJJLZIJ(String id) {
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
            CatcherTrace.reportThrowable(th, "c.b.lo.pd.con.v.goo27", "ogoodetosme", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.con.v.goo27", "com_bytedance_locallife_pdp_container_view_GoodsDetailBaseLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C16QM
    public final void LIZIZ(int i) {
        if (i > 0) {
            double dLIZLLL = C1906080zal.LIZLLL(Integer.valueOf(i));
            DuxWindowAdaptManager.INSTANCE.getClass();
            int iRoundToInt = MathKt__MathJVMKt.roundToInt((dLIZLLL / DuxWindowAdaptManager.LJI(null).getWidth()) * 100);
            IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
            if (iPoiLynxKitDelegate != null) {
                IPoiLynxKitDelegate.DefaultImpls.updateGlobalProps$default(iPoiLynxKitDelegate, MapsKt__MapsKt.mapOf(TuplesKt.to("screenWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(i)))), TuplesKt.to("contentWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(i)))), TuplesKt.to("cubeScreenWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(i)))), TuplesKt.to("padAndFoldPercent", Integer.valueOf(iRoundToInt))), null, 2, null);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v18, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView, com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJIL(int i) throws JSONException {
        boolean z;
        super.LJJJIL(i);
        ?? model = getModel();
        if (model != 0 && C1910160zhL.LJ(model)) {
            z = true;
        } else {
            z = false;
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
            if (!this.g2 && i * 3 > C1539820q41.LIZ() && getMeasuredHeight() > 50) {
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

    @Override // com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView
    public final void LJJJJZ(String id, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(ev, "ev");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.hitTest(id, ev);
        }
    }

    @Override // X.InterfaceC1912960zlr
    public final void ah(String eventName, Map<String, ? extends Object> map) {
        JSONObject jSONObjectLIZLLL;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.v1;
        if (iPoiLynxKitDelegate != null) {
            if (map != null) {
                jSONObjectLIZLLL = ExtFunctionKt.LIZLLL(map);
            } else {
                jSONObjectLIZLLL = null;
            }
            iPoiLynxKitDelegate.sendEvent(eventName, jSONObjectLIZLLL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJI(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, boolean r14) {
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
            java.lang.String r1 = "c.b.lo.pd.con.v.goo27"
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
            X.C1015280cPz.LIZJ(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.pdp.container.view.GoodsDetailBaseLynxView.LJLJI(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.16Sz] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.16TE] */
    public GoodsDetailBaseLynxView(Context context, C16RG page, InterfaceC20811816Ph preloadManagerProvider, C16PC preBizApiRequestProvider, InterfaceC20812516Po trackManagerProvider, InterfaceC2177708Yi recoverProvider, C16RN renderStateManager, InterfaceC20822716Tm breakPointProvider) {
        Integer numLJJJJZI;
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
        this.C1 = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(252));
        this.v2 = Integer.MIN_VALUE;
        this.x2 = new LinkedHashSet();
        C16PI c16pi = C16PK.LIZ;
        boolean z = c16pi == null || (numLJJJJZI = c16pi.LJJJJZI()) == null || numLJJJJZI.intValue() == 1;
        this.y2 = new AObjectS93S0200000_42(this, context, 0);
        this.G3 = new DitoCubeListener() { // from class: X.16Sz
            {
                super(this.e, false, 6);
            }

            @Override // com.bytedance.locallife.dito.common.lynx.DitoCubeListener, com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void loadTemplateError(Throwable th) {
                super.loadTemplateError(th);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView = this.e;
                goodsDetailBaseLynxView.b1.LJ(false, goodsDetailBaseLynxView, th);
                this.e.LJJIIZ(true);
            }

            @Override // com.bytedance.locallife.dito.common.lynx.DitoCubeListener, com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void onFirstScreen(CubeContext context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                super.onFirstScreen(context2);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView = this.e;
                goodsDetailBaseLynxView.b1.LIZIZ(false, false, goodsDetailBaseLynxView);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView2 = this.e;
                if (!goodsDetailBaseLynxView2.V1) {
                    goodsDetailBaseLynxView2.V1 = true;
                    if (goodsDetailBaseLynxView2.p2) {
                        goodsDetailBaseLynxView2.u2 = System.currentTimeMillis();
                        this.e.LJLJJLL();
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.locallife.dito.common.lynx.DitoCubeListener, com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void onLoadSuccess(CubeContext context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                super.onLoadSuccess(context2);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView = this.e;
                goodsDetailBaseLynxView.o3 = true;
                if (goodsDetailBaseLynxView.C3 != null) {
                    C16TP c16tpE5 = goodsDetailBaseLynxView.getPage().E5();
                    if (c16tpE5 != null) {
                        c16tpE5.LIZIZ(this.e.getDitoViewModel(), this.e.getDelegate(), (LynxDitoModel) this.e.getModel(), this.e.C3);
                    }
                    this.e.C3 = null;
                }
            }

            @Override // com.bytedance.locallife.dito.common.lynx.DitoCubeListener, com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void beforeUpdateProps(Map<String, Object> globalProps) {
                Intrinsics.checkNotNullParameter(globalProps, "globalProps");
                int iA1 = this.e.g1.a1();
                if (iA1 > 0) {
                    globalProps.put("screenWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(iA1))));
                    globalProps.put("contentWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(iA1))));
                    globalProps.put("cubeScreenWidth", Integer.valueOf(C1906080zal.LIZLLL(Integer.valueOf(iA1))));
                    double dLIZLLL = C1906080zal.LIZLLL(Integer.valueOf(iA1));
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    globalProps.put("padAndFoldPercent", Integer.valueOf(MathKt__MathJVMKt.roundToInt((dLIZLLL / DuxWindowAdaptManager.LJI(null).getWidth()) * 100)));
                }
                C16R5.LIZ(globalProps);
                super.beforeUpdateProps(globalProps);
            }

            /* JADX WARN: Type inference failed for: r0v9, types: [com.bytedance.locallife.dito.model.BaseDitoModel] */
            @Override // com.bytedance.locallife.dito.common.lynx.DitoCubeListener, com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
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
                        this.e.LJLJJLL();
                        return;
                    }
                    return;
                }
                if (!goodsDetailBaseLynxView.V2 || goodsDetailBaseLynxView.b2) {
                    return;
                }
                goodsDetailBaseLynxView.b2 = true;
                goodsDetailBaseLynxView.b1.LIZIZ(true, false, goodsDetailBaseLynxView);
            }

            @Override // com.bytedance.locallife.dito.common.lynx.DitoCubeListener, com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void onLoadUriFailed(String uri, CubeContext context2, Throwable cause) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(cause, "cause");
                super.onLoadUriFailed(uri, context2, cause);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView = this.e;
                goodsDetailBaseLynxView.b1.LJ(false, goodsDetailBaseLynxView, cause);
                this.e.LJJIIZ(true);
            }
        };
        this.H3 = new DitoCubeListener() { // from class: X.16TE
            {
                super(this.e, false, 6);
            }

            @Override // com.bytedance.locallife.dito.common.lynx.DitoCubeListener, com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void loadTemplateError(Throwable th) {
                super.loadTemplateError(th);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView = this.e;
                goodsDetailBaseLynxView.b1.LJ(true, goodsDetailBaseLynxView, th);
            }

            @Override // com.bytedance.locallife.dito.common.lynx.DitoCubeListener, com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void onFirstScreen(CubeContext context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                super.onFirstScreen(context2);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView = this.e;
                goodsDetailBaseLynxView.b1.LIZIZ(false, true, goodsDetailBaseLynxView);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView2 = this.e;
                if (!goodsDetailBaseLynxView2.V1) {
                    goodsDetailBaseLynxView2.V1 = true;
                }
            }

            @Override // com.bytedance.locallife.dito.common.lynx.DitoCubeListener, com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void onPageUpdate(CubeContext context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                super.onPageUpdate(context2);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView = this.e;
                if (goodsDetailBaseLynxView.V2 && !goodsDetailBaseLynxView.b2) {
                    goodsDetailBaseLynxView.b2 = true;
                    goodsDetailBaseLynxView.b1.LIZIZ(true, true, goodsDetailBaseLynxView);
                }
            }

            @Override // com.bytedance.locallife.dito.common.lynx.DitoCubeListener, com.bytedance.locallife.cube.api.i.ICubeListener.Base, com.bytedance.locallife.cube.api.i.ICubeListener
            public final void onLoadUriFailed(String uri, CubeContext context2, Throwable cause) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(cause, "cause");
                super.onLoadUriFailed(uri, context2, cause);
                GoodsDetailBaseLynxView goodsDetailBaseLynxView = this.e;
                goodsDetailBaseLynxView.b1.LJ(true, goodsDetailBaseLynxView, cause);
            }
        };
        if (z || C16GP.LJ(this)) {
            setMinimumHeight(1);
        }
    }
}
