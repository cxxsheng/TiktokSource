package com.bytedance.ies.ugc.aweme.evil;

import X.C0XNL;
import X.C1511700pKf;
import X.C1758770vlA;
import X.C1868370ybw;
import X.C1868540ycD;
import X.C1868640ycN;
import X.C1868830ycg;
import X.C1868860ycj;
import X.C1868880ycl;
import X.C1868950ycs;
import X.InterfaceC1868850yci;
import X.InterfaceC1869030yd0;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import com.bytedance.ies.ugc.aweme.evil.debug.api.IModulesCollectorService;
import com.bytedance.ies.ugc.aweme.evil.debug.devtool.module.method.Type;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.evil.lifecycle.Lifecycle;
import com.bytedance.ies.ugc.aweme.evil.tree.EvilStretchTree;
import com.bytedance.ies.ugc.aweme.evil.view.EvilFrameLayout;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.yoga.YogaNode;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS102S1300000_37;
import kotlin.jvm.internal.ALambdaS148S1200000_19;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class EvilView extends EvilFrameLayout implements InterfaceC1869030yd0 {
    public boolean a;
    public String b;
    public EvilEngine c;
    public C1868370ybw d;
    public final ConcurrentHashMap<String, NodeHolder> e;
    public Card f;
    public C1758770vlA g;
    public final CopyOnWriteArrayList<InterfaceC1868850yci> h;
    public final CopyOnWriteArrayList<Function1<Boolean, Unit>> i;
    public final C1868860ycj j;
    public volatile EvilViewStatus k;
    public Lambda l;

    /* renamed from: m, reason: collision with root package name */
    public final ConcurrentLinkedQueue<Function0<Unit>> f7677m;
    public boolean n;

    public final Card getCard() {
        return this.f;
    }

    public final EvilEngine getEvilEngine() {
        return this.c;
    }

    public final boolean getLoadFromCache() {
        return this.a;
    }

    public final C1758770vlA getMeasureData() {
        return this.g;
    }

    public final ConcurrentHashMap<String, NodeHolder> getNodeHolderMap() {
        return this.e;
    }

    public final EvilViewStatus getStatus() {
        return this.k;
    }

    public final ConcurrentLinkedQueue<Function0<Unit>> getUpdateQueue() {
        return this.f7677m;
    }

    public final String getUrl() {
        return this.b;
    }

    public final C1868370ybw getViewLoadConfig$evil_core_release() {
        return this.d;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public final void LJIIJJI() {
        ?? r1 = this.l;
        this.l = null;
        if (r1 != 0) {
            r1.invoke();
        }
    }

    public final void LJIILIIL() {
        LJIIL("onOffload");
        LJII(new ALambdaS832S0100000_1(this, 76));
    }

    public final void setCard(Card card) {
        this.f = card;
    }

    public final void setEvilEngine(EvilEngine evilEngine) {
        this.c = evilEngine;
    }

    public final void setLoadFromCache(boolean z) {
        this.a = z;
    }

    public final void setStatus(EvilViewStatus evilViewStatus) {
        this.k = evilViewStatus;
    }

    public final void setUpdating(boolean z) {
        this.n = z;
    }

    public final void setViewLoadConfig$evil_core_release(C1868370ybw c1868370ybw) {
        this.d = c1868370ybw;
    }

    public final void setMeasureData(C1758770vlA c1758770vlA) {
        Intrinsics.checkNotNullParameter(c1758770vlA, "<set-?>");
        this.g = c1758770vlA;
    }

    public final void LJIIL(final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        LJII(new Function0<Unit>() { // from class: com.bytedance.ies.ugc.aweme.evil.EvilView$sendEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                EvilStretchTree evilStretchTreeLJ;
                String rootId;
                NodeHolder nodeHolder;
                Card card;
                EvilStretchTree evilStretchTreeLJ2;
                String rootId2;
                NodeHolder nodeHolder2;
                Card card2;
                EvilStretchTree evilStretchTreeLJ3;
                String rootId3;
                NodeHolder nodeHolder3;
                String str = name;
                switch (str.hashCode()) {
                    case -1013295167:
                        if (str.equals("onHide")) {
                            Card card3 = this.this$0.getCard();
                            if (card3 != null && card3.LJFF.LIZIZ != Lifecycle.State.UNLOADED) {
                                card3.LIZJ(Lifecycle.State.LOADED);
                            }
                            Card card4 = this.this$0.getCard();
                            if (card4 != null && (evilStretchTreeLJ3 = card4.LJ()) != null && (rootId3 = evilStretchTreeLJ3.getRootId()) != null && (nodeHolder3 = this.this$0.getNodeHolderMap().get(rootId3)) != null) {
                                nodeHolder3.LJIILLIIL();
                                break;
                            }
                        }
                        break;
                    case -1013170331:
                        if (str.equals("onLoad") && (card2 = this.this$0.getCard()) != null && card2.LJFF.LIZIZ != Lifecycle.State.UNLOADED) {
                            card2.LIZJ(Lifecycle.State.LOADED);
                            break;
                        }
                        break;
                    case -1012968068:
                        if (str.equals("onShow")) {
                            Card card5 = this.this$0.getCard();
                            if (card5 != null && card5.LJFF.LIZIZ != Lifecycle.State.UNLOADED) {
                                card5.LIZJ(Lifecycle.State.SHOWED);
                            }
                            Card card6 = this.this$0.getCard();
                            if (card6 != null && (evilStretchTreeLJ2 = card6.LJ()) != null && (rootId2 = evilStretchTreeLJ2.getRootId()) != null && (nodeHolder2 = this.this$0.getNodeHolderMap().get(rootId2)) != null) {
                                nodeHolder2.LJIIZILJ();
                                break;
                            }
                        }
                        break;
                    case -212327434:
                        if (str.equals("onOffload") && (card = this.this$0.getCard()) != null && card.LJFF.LIZIZ != Lifecycle.State.INITIALIZED) {
                            card.LIZJ(Lifecycle.State.UNLOADED);
                            break;
                        }
                        break;
                    case 1557251925:
                        if (str.equals("onCompleteShow")) {
                            Card card7 = this.this$0.getCard();
                            if (card7 != null) {
                                C1868640ycN c1868640ycN = card7.LJII;
                                c1868640ycN.LIZ = true;
                                card7.LJIIJJI(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("isFirstCompleteShow", Boolean.valueOf(c1868640ycN.LIZIZ))));
                                IModulesCollectorService iModulesCollectorService = card7.LJIIIIZZ;
                                if (iModulesCollectorService != null) {
                                    Type type = Type.Event;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    JSONObject jSONObject = new JSONObject();
                                    for (Map.Entry entry : ((LinkedHashMap) card7.LJ).entrySet()) {
                                        jSONObject.put((String) entry.getKey(), entry.getValue());
                                    }
                                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …             }.toString()");
                                    iModulesCollectorService.LIZIZ(new C1511700pKf(type, "onCompleteShow", jCurrentTimeMillis, "--", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, ""));
                                }
                            }
                            Card card8 = this.this$0.getCard();
                            if (card8 != null && (evilStretchTreeLJ = card8.LJ()) != null && (rootId = evilStretchTreeLJ.getRootId()) != null && (nodeHolder = this.this$0.getNodeHolderMap().get(rootId)) != null) {
                                nodeHolder.LJIILL();
                                break;
                            }
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void LJI(InterfaceC1868850yci listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.h.contains(listener)) {
            this.h.add(listener);
        }
    }

    public final void LJII(final Function0<Unit> function0) {
        if (this.k == EvilViewStatus.LOADED_SUCCESS) {
            function0.invoke();
        } else {
            LJI(new InterfaceC1868850yci() { // from class: X.0yck
                @Override // X.InterfaceC1868850yci
                public final void LIZIZ(C1017240cT9 loadResult) {
                    Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                    EvilView evilView = this.LIZ;
                    evilView.getClass();
                    evilView.h.remove(this);
                }

                @Override // X.InterfaceC1868850yci
                public final void LIZ(String str, C1017240cT9 loadResult, JSONObject metricsInfo) {
                    Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                    Intrinsics.checkNotNullParameter(metricsInfo, "metricsInfo");
                }

                @Override // X.InterfaceC1868850yci
                public final void LIZJ(String str, C1017240cT9 loadResult, JSONObject metricsInfo) {
                    Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                    Intrinsics.checkNotNullParameter(metricsInfo, "metricsInfo");
                    EvilView evilView = this.LIZ;
                    evilView.getClass();
                    evilView.h.remove(this);
                    function0.invoke();
                }
            });
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Function0<Unit> function0 = this.j.LJ;
        if (function0 != null) {
            function0.invoke();
        }
        this.j.LJ = null;
        super.dispatchDraw(canvas);
        Function0<Unit> function02 = this.j.LJFF;
        if (function02 != null) {
            function02.invoke();
        }
        this.j.LJFF = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EvilView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new ConcurrentHashMap<>();
        this.g = new C1758770vlA(0);
        this.h = new CopyOnWriteArrayList<>();
        this.i = new CopyOnWriteArrayList<>();
        this.j = new C1868860ycj(null);
        this.k = EvilViewStatus.INIT;
        this.f7677m = new ConcurrentLinkedQueue<>();
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.view.EvilFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.EvilView", "com_bytedance_ies_ugc_aweme_evil_EvilView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIJ(C1868880ycl metricsEvent) {
        Intrinsics.checkNotNullParameter(metricsEvent, "metricsEvent");
        this.j.LIZ = new ALambdaS868S0100000_37(metricsEvent, 113);
        this.j.LIZIZ = new ALambdaS868S0100000_37(metricsEvent, 114);
        this.j.LIZJ = new ALambdaS868S0100000_37(metricsEvent, 115);
        this.j.LIZLLL = new ALambdaS868S0100000_37(metricsEvent, 116);
        this.j.LJ = new ALambdaS868S0100000_37(metricsEvent, 117);
        this.j.LJFF = new ALambdaS868S0100000_37(metricsEvent, 118);
    }

    public final void LJIIIZ(String name, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        LJII(new ALambdaS148S1200000_19(this, name, params, 1));
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.view.EvilFrameLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        Double d;
        Double d2;
        C1868540ycD c1868540ycD;
        String rootId;
        YogaNode yogaNode;
        C1758770vlA c1758770vlA = this.g;
        c1758770vlA.LIZ = Integer.valueOf(i);
        c1758770vlA.LIZIZ = Integer.valueOf(i2);
        Function0<Unit> function0 = this.j.LIZ;
        if (function0 != null) {
            function0.invoke();
        }
        this.j.LIZ = null;
        Card card = this.f;
        if (card != null && (c1868540ycD = card.LJIIJ) != null && c1868540ycD.LIZLLL) {
            ConcurrentHashMap<String, NodeHolder> concurrentHashMap = this.e;
            EvilStretchTree evilStretchTreeLJ = card.LJ();
            if (evilStretchTreeLJ != null) {
                rootId = evilStretchTreeLJ.getRootId();
            } else {
                rootId = null;
            }
            NodeHolder nodeHolder = concurrentHashMap.get(rootId);
            if (nodeHolder != null) {
                yogaNode = nodeHolder.LIZJ;
            } else {
                yogaNode = null;
            }
            Card card2 = this.f;
            if (card2 != null) {
                card2.LJIIJ(i, i2, yogaNode);
            }
        }
        if (getChildCount() <= 0 && this.k != EvilViewStatus.LOADED_FAIL) {
            C1868370ybw c1868370ybw = this.d;
            if (c1868370ybw != null && (d2 = c1868370ybw.LJIIIIZZ) != null) {
                i = View.MeasureSpec.makeMeasureSpec(C1868950ycs.LIZ(d2), 1073741824);
            }
            C1868370ybw c1868370ybw2 = this.d;
            if (c1868370ybw2 != null && (d = c1868370ybw2.LJII) != null) {
                i2 = View.MeasureSpec.makeMeasureSpec(C1868950ycs.LIZ(d), 1073741824);
            }
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(i, i2);
        }
        Function0<Unit> function02 = this.j.LIZIZ;
        if (function02 != null) {
            function02.invoke();
        }
        this.j.LIZIZ = null;
    }

    @Override // X.InterfaceC1869030yd0
    public final void LIZIZ(String tag, String msg, C1868830ycg context) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJIIIIZZ(String uri, Map<String, ? extends Object> data, C1868370ybw viewLoadConfig) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewLoadConfig, "viewLoadConfig");
        this.l = new ALambdaS102S1300000_37(this, uri, viewLoadConfig, data, 0);
        if (this.k != EvilViewStatus.LOADING) {
            LJIIJJI();
        }
    }

    @Override // X.InterfaceC1869030yd0
    public final void LIZ(String tag, String msg, JSONObject params, C1868830ycg context) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1869030yd0
    public final void LIZJ(String tag, String msg, JSONObject params, C1868830ycg context) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1869030yd0
    public final void LIZLLL(String tag, String msg, JSONObject params, C1868830ycg context) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Function0<Unit> function0 = this.j.LIZJ;
        if (function0 != null) {
            function0.invoke();
        }
        this.j.LIZJ = null;
        super.onLayout(z, i, i2, i3, i4);
        Function0<Unit> function02 = this.j.LIZLLL;
        if (function02 != null) {
            function02.invoke();
        }
        this.j.LIZLLL = null;
    }
}
