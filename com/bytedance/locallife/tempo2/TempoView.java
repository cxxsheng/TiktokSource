package com.bytedance.locallife.tempo2;

import X.AnonymousClass0940;
import X.C0CVD;
import X.C0XNL;
import X.C1511660pKb;
import X.C1868900ycn;
import X.C1869230ydK;
import X.C1869250ydM;
import X.C1869300ydR;
import X.C1869370ydY;
import X.C1869390yda;
import X.C1869440ydf;
import X.C1869470ydi;
import X.C1869580ydt;
import X.C1869890yeO;
import X.C1870220yev;
import X.C1870280yf1;
import X.C1870400yfD;
import X.C1870500yfN;
import X.C1870960yg7;
import X.C318900CVh;
import X.C438730H2e;
import X.C639130OvM;
import X.C996070bv0;
import X.C996100bv3;
import X.InterfaceC1511650pKa;
import X.InterfaceC1511670pKc;
import X.InterfaceC1869210ydI;
import X.InterfaceC1869520ydn;
import X.InterfaceC1869540ydp;
import X.InterfaceC1869610ydw;
import X.InterfaceC1869650ye0;
import X.InterfaceC1871350ygk;
import X.InterfaceC996620bvt;
import X.RunnableC1869780yeD;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.locallife.tempo2.engine.TempoEngine;
import com.bytedance.locallife.tempo2.expose.ExposureManager;
import com.bytedance.locallife.tempo2.helper.YogaErrorRecorder;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.pipeline.DefaultPipeLineController;
import com.bytedance.locallife.tempo2.tree.StretchTree;
import com.bytedance.locallife.tempo2.view.TempoFrameLayout;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.yoga.YogaNode;
import com.facebook.yoga.YogaNodeFactory;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import defpackage.v2;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS1S1500100_37;
import kotlin.jvm.internal.ALambdaS613S0200000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class TempoView extends TempoFrameLayout implements InterfaceC1869210ydI, InterfaceC1511650pKa {
    public final AtomicBoolean A;
    public final YogaNode B;
    public volatile ViewLoadStatus C;
    public Function0<Unit> D;
    public final Lazy E;
    public final Lazy F;
    public volatile boolean G;
    public Integer H;
    public Integer I;
    public volatile boolean a;
    public boolean b;
    public String c;
    public volatile AtomicLong d;
    public final YogaErrorRecorder e;
    public TempoEngine f;
    public C996070bv0 g;
    public final ConcurrentHashMap<String, NodeHolder> h;
    public TempoTemplateCard i;
    public C318900CVh j;
    public volatile C318900CVh k;
    public final CopyOnWriteArrayList<InterfaceC996620bvt> l;

    /* renamed from: m, reason: collision with root package name */
    public final C1869580ydt f8066m;
    public ExposureManager n;
    public final ConcurrentLinkedQueue<C1869440ydf> o;
    public final AtomicBoolean p;
    public final AtomicBoolean q;
    public final Lazy r;
    public C1869440ydf s;

    /* renamed from: t, reason: collision with root package name */
    public String f8067t;
    public final List<InterfaceC1511670pKc> u;
    public C1869250ydM v;
    public final AnonymousClass0940 w;
    public final C1870280yf1 x;
    public ExecutorService y;
    public C1869470ydi z;

    public final void setUpdateDataCallback(InterfaceC1869650ye0 updateDataCallback) {
        Intrinsics.checkNotNullParameter(updateDataCallback, "updateDataCallback");
    }

    @Override // X.InterfaceC1511650pKa
    public C1869250ydM getCurrentDevTool() {
        return this.v;
    }

    public final ExposureManager getExposureManager() {
        return this.n;
    }

    public final boolean getLoadFromCache() {
        return this.b;
    }

    public final String getLoadTag() {
        return this.f8067t;
    }

    public final AtomicLong getLoadedCount() {
        return this.d;
    }

    public final C318900CVh getMeasureData() {
        return this.j;
    }

    public final AtomicBoolean getNeedYogaLayout$tempo2_core_release() {
        return this.A;
    }

    public final ConcurrentHashMap<String, NodeHolder> getNodeHolderMap() {
        return this.h;
    }

    public final C318900CVh getPresetMeasureData() {
        return this.k;
    }

    public final ViewLoadStatus getStatus() {
        return this.C;
    }

    public final ExecutorService getStretchTaskDispatcher() {
        return this.y;
    }

    public final InterfaceC1869610ydw getTaskDispatcher() {
        return this.w;
    }

    public final TempoEngine getTempoEngine() {
        return this.f;
    }

    public final TempoTemplateCard getTempoTemplateCard() {
        return this.i;
    }

    public final String getUrl() {
        return this.c;
    }

    public final C996070bv0 getViewLoadConfig$tempo2_core_release() {
        return this.g;
    }

    public final YogaNode getVirtualRootNode() {
        return this.B;
    }

    public final YogaErrorRecorder getYogaErrorRecorder() {
        return this.e;
    }

    public final String getContainerID() {
        return (String) this.r.getValue();
    }

    public final InterfaceC1871350ygk getEventCenter() {
        return (InterfaceC1871350ygk) this.F.getValue();
    }

    public final InterfaceC1869540ydp getVmRuntime() {
        return (InterfaceC1869540ydp) this.E.getValue();
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.a) {
            return;
        }
        super.invalidate();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.a) {
            return;
        }
        super.requestLayout();
    }

    public final void LJIILLIIL() {
        synchronized (this) {
            if (this.o.size() > 0) {
                C1869440ydf c1869440ydfPoll = this.o.poll();
                if (c1869440ydfPoll != null) {
                    LJIIIIZZ(c1869440ydfPoll);
                }
            } else {
                this.p.set(false);
            }
        }
    }

    public final void LJIJ() {
        synchronized (this) {
            this.q.set(false);
            Function0<Unit> function0 = this.D;
            this.D = null;
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                if (function0 != null) {
                    function0.invoke();
                }
            } else {
                C1870400yfD c1870400yfD = C1870400yfD.LIZ;
                C1870400yfD.LIZJ(new RunnableC1869780yeD(null, new ALambdaS896S0100000_12((Function0) function0, (Function0<Unit>) 86)), false);
            }
        }
    }

    public final void setLoadFromCache(boolean z) {
        this.b = z;
    }

    public final void setLoadTag(String str) {
        this.f8067t = str;
    }

    public final void setPresetMeasureData(C318900CVh c318900CVh) {
        this.k = c318900CVh;
    }

    public final void setStatus(ViewLoadStatus viewLoadStatus) {
        this.C = viewLoadStatus;
    }

    public final void setStretchTaskDispatcher(ExecutorService executorService) {
        this.y = executorService;
    }

    public final void setTempoTemplateCard(TempoTemplateCard tempoTemplateCard) {
        this.i = tempoTemplateCard;
    }

    public final void setViewLoadConfig$tempo2_core_release(C996070bv0 c996070bv0) {
        this.g = c996070bv0;
    }

    public final void setLoadedCount(AtomicLong atomicLong) {
        Intrinsics.checkNotNullParameter(atomicLong, "<set-?>");
        this.d = atomicLong;
    }

    public final void setMeasureData(C318900CVh c318900CVh) {
        Intrinsics.checkNotNullParameter(c318900CVh, "<set-?>");
        this.j = c318900CVh;
    }

    @Override // X.InterfaceC1511650pKa
    public final void LIZIZ(C1511660pKb devToolChangeCallback) {
        Intrinsics.checkNotNullParameter(devToolChangeCallback, "devToolChangeCallback");
        ((CopyOnWriteArrayList) this.u).add(devToolChangeCallback);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void focusableViewAvailable(View view) {
        if (this.a) {
            return;
        }
        super.focusableViewAvailable(view);
    }

    public final void setLayoutRequestInteceptor(boolean z) {
        this.a = z;
        if (!z) {
            this.H = null;
            this.I = null;
        }
    }

    public final void LJII(InterfaceC996620bvt listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.l.contains(listener)) {
            this.l.add(listener);
        }
    }

    public final void LJIILIIL(final C0CVD loadResult) {
        Intrinsics.checkNotNullParameter(loadResult, "loadResult");
        setStatus(ViewLoadStatus.LOADED_FAIL);
        Iterator<InterfaceC996620bvt> it = this.l.iterator();
        while (it.hasNext()) {
            final InterfaceC996620bvt next = it.next();
            TransmitHandler transmitHandler = C438730H2e.LIZ;
            C438730H2e.LIZ.post(new Runnable() { // from class: X.0bvu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    next.LIZIZ(loadResult);
                }
            });
        }
    }

    public final void LJIJI(final C639130OvM event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ViewLoadStatus viewLoadStatus = this.C;
        ViewLoadStatus viewLoadStatus2 = ViewLoadStatus.DESTROYED;
        if (viewLoadStatus == viewLoadStatus2) {
            return;
        }
        ALambdaS868S0100000_37 aLambdaS868S0100000_37 = new ALambdaS868S0100000_37(new Runnable() { // from class: X.0ydv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getEventCenter().LIZJ(event);
            }
        }, 218);
        if (this.C != viewLoadStatus2) {
            if (this.C == ViewLoadStatus.LOADED_SUCCESS) {
                aLambdaS868S0100000_37.invoke();
            } else {
                LJII(new C1869300ydR(this, aLambdaS868S0100000_37));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        try {
            Function0<Unit> function0 = this.f8066m.LJ;
            if (function0 != null) {
                function0.invoke();
            }
            this.f8066m.LJ = null;
            super.dispatchDraw(canvas);
            Function0<Unit> function02 = this.f8066m.LJFF;
            if (function02 != null) {
                function02.invoke();
            }
            this.f8066m.LJFF = null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.TempoView", "dis2dra", "java/lang/Throwable", ProfileManager.VERSION);
            if (this.a) {
                C1870220yev.LIZJ();
                Ensure.ensureNotReachHere(th);
                return;
            }
            throw th;
        }
    }

    @Override // com.bytedance.locallife.tempo2.view.TempoFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.TempoView", "com_bytedance_locallife_tempo2_TempoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTempoEngine(TempoEngine tempoEngine) {
        C1869890yeO c1869890yeO;
        if (tempoEngine != null && (c1869890yeO = tempoEngine.LJ) != null && c1869890yeO.LJ) {
            int i = TempoEngine.LJIILLIIL;
            this.y = new TransmitThreadPoolExecutor(i + 1, i + 1, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0Guj
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    TransmitThread transmitThread = new TransmitThread(runnable, "tempo_stretch_builder");
                    transmitThread.setDaemon(false);
                    ThreadMethodProxy.setPriority(transmitThread, 10);
                    return transmitThread;
                }
            });
        }
        this.f = tempoEngine;
    }

    public final void LJIIIIZZ(C1869440ydf c1869440ydf) {
        C1869440ydf c1869440ydf2 = this.s;
        if (c1869440ydf2 != null && Intrinsics.areEqual(c1869440ydf.LIZ, c1869440ydf2.LIZ) && Intrinsics.areEqual(c1869440ydf.LIZIZ, c1869440ydf2.LIZIZ) && Intrinsics.areEqual(c1869440ydf.LIZJ, c1869440ydf2.LIZJ)) {
            C1869390yda.LIZ("TempoViewTAG", new ALambdaS868S0100000_37(c1869440ydf, 217));
            InterfaceC1869520ydn interfaceC1869520ydn = c1869440ydf.LJFF;
            if (interfaceC1869520ydn != null) {
                interfaceC1869520ydn.LIZ(null);
            }
            InterfaceC1869520ydn interfaceC1869520ydn2 = c1869440ydf.LJ;
            if (interfaceC1869520ydn2 != null) {
                interfaceC1869520ydn2.LIZ(null);
            }
            LJIILLIIL();
            return;
        }
        DefaultPipeLineController.LJFF(this, c1869440ydf, new ALambdaS613S0200000_37(this, c1869440ydf, 3));
    }

    public final NodeHolder LJIIIZ(String id) {
        StretchTree stretchTree;
        Map<String, StretchNode> nodeMap;
        Collection<StretchNode> collectionValues;
        String str;
        Intrinsics.checkNotNullParameter(id, "id");
        TempoTemplateCard tempoTemplateCard = this.i;
        if (tempoTemplateCard != null && (stretchTree = tempoTemplateCard.LJIIIIZZ) != null && (nodeMap = stretchTree.getNodeMap()) != null && (collectionValues = nodeMap.values()) != null) {
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                NodeHolder nodeHolder = this.h.get(((StretchNode) it.next()).getId());
                if (nodeHolder != null) {
                    str = nodeHolder.LIZLLL;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, id)) {
                    return nodeHolder;
                }
            }
        }
        return null;
    }

    public final void LJIIZILJ(C1868900ycn metricsEvent) {
        Intrinsics.checkNotNullParameter(metricsEvent, "metricsEvent");
        this.f8066m.LIZ = new ALambdaS868S0100000_37(metricsEvent, 220);
        this.f8066m.LIZIZ = new ALambdaS868S0100000_37(metricsEvent, 221);
        this.f8066m.LIZJ = new ALambdaS868S0100000_37(metricsEvent, 222);
        this.f8066m.LIZLLL = new ALambdaS868S0100000_37(metricsEvent, 223);
        this.f8066m.LJ = new ALambdaS868S0100000_37(metricsEvent, 224);
        this.f8066m.LJFF = new ALambdaS868S0100000_37(metricsEvent, 225);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempoView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = new AtomicLong(0L);
        this.e = new YogaErrorRecorder();
        this.h = new ConcurrentHashMap<>();
        this.j = new C318900CVh(null, null);
        this.l = new CopyOnWriteArrayList<>();
        new CopyOnWriteArrayList();
        this.f8066m = new C1869580ydt(null);
        this.o = new ConcurrentLinkedQueue<>();
        this.p = new AtomicBoolean(false);
        this.q = new AtomicBoolean(false);
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(37));
        this.u = new CopyOnWriteArrayList();
        InterfaceC1869610ydw.LIZ.getClass();
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "newSingleThreadExecutor()");
        this.w = new AnonymousClass0940(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor);
        this.x = new C1870280yf1();
        this.A = new AtomicBoolean(true);
        this.B = YogaNodeFactory.create();
        this.C = ViewLoadStatus.INIT;
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 230));
        this.F = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(220));
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e6, code lost:
    
        if (r10.getAnnotation(com.bytedance.locallife.tempo2.annotation.CallFromDsl.class) == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e8, code lost:
    
        if (r5 == null) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ec, code lost:
    
        if ((r5 instanceof java.util.Map) == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ee, code lost:
    
        r0 = (java.util.Map) r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f1, code lost:
    
        if (r0 == null) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f7, code lost:
    
        if (r0.isEmpty() != true) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ff, code lost:
    
        return com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r10, r7, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0108, code lost:
    
        return com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r10, r7, new java.lang.Object[]{r5});
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0110, code lost:
    
        throw new java.lang.IllegalAccessException("Can't invoke method without CallFromDSL annotation");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJ(java.util.Map<?, ?> r12) throws java.lang.IllegalAccessException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.TempoView.LJIIJ(java.util.Map):java.lang.Object");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View child, View target) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.a) {
            return;
        }
        super.onDescendantInvalidated(child, target);
    }

    @Override // com.bytedance.locallife.tempo2.view.TempoFrameLayout, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        Double d;
        Double d2;
        YogaNode yogaNode;
        StretchTree stretchTree;
        String rootId;
        NodeHolder nodeHolder;
        Integer num;
        this.G = true;
        try {
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.TempoView", "omea", "java/lang/Throwable", ProfileManager.VERSION);
                if (this.a) {
                    C1870220yev.LIZJ();
                    Ensure.ensureNotReachHere(th);
                    super.onMeasure(i, i2);
                } else {
                    throw th;
                }
            } finally {
                this.G = false;
            }
        }
        if (this.a && (num = this.H) != null && this.I != null) {
            Intrinsics.checkNotNull(num);
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(num.intValue(), 1073741824);
            Integer num2 = this.I;
            Intrinsics.checkNotNull(num2);
            setMeasuredDimension(iMakeMeasureSpec3, View.MeasureSpec.makeMeasureSpec(num2.intValue(), 1073741824));
            return;
        }
        C318900CVh c318900CVh = this.j;
        c318900CVh.LIZ = Integer.valueOf(i);
        c318900CVh.LIZIZ = Integer.valueOf(i2);
        Function0<Unit> function0 = this.f8066m.LIZ;
        if (function0 != null) {
            function0.invoke();
        }
        this.f8066m.LIZ = null;
        if (!this.a) {
            TempoTemplateCard tempoTemplateCard = this.i;
            if (tempoTemplateCard != null && (stretchTree = tempoTemplateCard.LJIIIIZZ) != null && (rootId = stretchTree.getRootId()) != null && (nodeHolder = this.h.get(rootId)) != null) {
                yogaNode = nodeHolder.LJI;
                if (yogaNode != null) {
                    C318900CVh c318900CVh2 = this.k;
                    this.k = null;
                    if (c318900CVh2 != null) {
                        C318900CVh c318900CVh3 = this.j;
                        if (!Intrinsics.areEqual(c318900CVh2.LIZ, c318900CVh3.LIZ) || !Intrinsics.areEqual(c318900CVh2.LIZIZ, c318900CVh3.LIZIZ)) {
                            this.A.set(true);
                        }
                    }
                }
            } else {
                yogaNode = null;
            }
            if (C1870500yfN.LIZIZ(this, i, i2, yogaNode, new ALambdaS868S0100000_37(this, 219))) {
                this.e.LIZIZ();
            }
        }
        if (getChildCount() <= 0 && this.C != ViewLoadStatus.LOADED_FAIL) {
            C996070bv0 c996070bv0 = this.g;
            if (c996070bv0 != null && (d2 = c996070bv0.LJIIIZ) != null) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(C1870960yg7.LIZIZ(d2), 1073741824);
            } else {
                iMakeMeasureSpec = i;
            }
            C996070bv0 c996070bv02 = this.g;
            if (c996070bv02 != null && (d = c996070bv02.LJIIIIZZ) != null) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(C1870960yg7.LIZIZ(d), 1073741824);
            } else {
                iMakeMeasureSpec2 = i2;
            }
            super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
        } else {
            super.onMeasure(i, i2);
        }
        Function0<Unit> function02 = this.f8066m.LIZIZ;
        if (function02 != null) {
            function02.invoke();
        }
        this.f8066m.LIZIZ = null;
    }

    @Override // X.InterfaceC1869210ydI
    public final void LIZ(String tag, String msg, C1869230ydK tempoLogContext) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(tempoLogContext, "tempoLogContext");
    }

    @Override // X.InterfaceC1869210ydI
    public final void LIZJ(String tag, String msg, JSONObject params, C1869230ydK tempoLogContext) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(tempoLogContext, "tempoLogContext");
    }

    @Override // X.InterfaceC1869210ydI
    public final void LIZLLL(String tag, String msg, JSONObject params, C1869230ydK tempoLogContext) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(tempoLogContext, "tempoLogContext");
    }

    @Override // X.InterfaceC1869210ydI
    public final void LJ(String tag, String msg, JSONObject params, C1869230ydK tempoLogContext) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(tempoLogContext, "tempoLogContext");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        try {
            Function0<Unit> function0 = this.f8066m.LIZJ;
            if (function0 != null) {
                function0.invoke();
            }
            this.f8066m.LIZJ = null;
            super.onLayout(z, i, i2, i3, i4);
            Function0<Unit> function02 = this.f8066m.LIZLLL;
            if (function02 != null) {
                function02.invoke();
            }
            this.f8066m.LIZLLL = null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.TempoView", "olay", "java/lang/Throwable", ProfileManager.VERSION);
            if (this.a) {
                C1870220yev.LIZJ();
                Ensure.ensureNotReachHere(th);
                return;
            }
            throw th;
        }
    }

    public final void LJIIJJI(String uri, Map<String, ? extends Object> data, Map<String, ? extends Object> globalProps, C996070bv0 viewLoadConfig, C996100bv3 c996100bv3) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        Intrinsics.checkNotNullParameter(viewLoadConfig, "viewLoadConfig");
        if (this.C == ViewLoadStatus.DESTROYED) {
            LJIILIIL(new C0CVD(null, "has destroyed before"));
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this) {
            this.D = new ALambdaS1S1500100_37(this, (TempoView) viewLoadConfig, (C996070bv0) uri, (String) jCurrentTimeMillis, (long) data, globalProps, (Map<String, ? extends Object>) c996100bv3, (C996100bv3) 1);
            if (C1870220yev.LIZLLL().LIZJ().LIZIZ.LIZJ()) {
                if (!this.q.get()) {
                    LJIJ();
                    C1870280yf1 c1870280yf1 = this.x;
                    TempoEngine tempoEngine = this.f;
                    c1870280yf1.getClass();
                    C1870280yf1.LIZ(c996100bv3, tempoEngine);
                } else {
                    C1869470ydi c1869470ydi = this.z;
                    if (c1869470ydi != null) {
                        C1869390yda.LIZ("TempoViewTAG", AFLambdaS335S0000000_37.get$arr$(269));
                        c1869470ydi.LIZIZ = true;
                    }
                }
            } else if (this.C != ViewLoadStatus.LOADING) {
                LJIJ();
                C1870280yf1 c1870280yf12 = this.x;
                TempoEngine tempoEngine2 = this.f;
                c1870280yf12.getClass();
                C1870280yf1.LIZ(c996100bv3, tempoEngine2);
            } else {
                C1869470ydi c1869470ydi2 = this.z;
                if (c1869470ydi2 != null) {
                    C1869390yda.LIZ("TempoViewTAG", AFLambdaS335S0000000_37.get$arr$(270));
                    c1869470ydi2.LIZIZ = true;
                }
            }
        }
    }

    public final void LJIJJ(String str, Map map, Map map2, final Function1 function1, final Function1 function12, boolean z) {
        String str2 = str;
        if (this.g == null) {
            if (function1 != null) {
                function1.invoke(new IllegalStateException("no load before"));
                return;
            }
            return;
        }
        if (str2 == null) {
            str2 = "main";
        }
        C1869440ydf c1869440ydf = new C1869440ydf(str2, map, map2, z, new InterfaceC1869520ydn(function1) { // from class: X.0ydu
            public final Function1<Throwable, Unit> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZ = function1;
            }

            @Override // X.InterfaceC1869520ydn
            public final void LIZ(Throwable th) {
                Function1<Throwable, Unit> function13 = this.LIZ;
                if (function13 != null) {
                    function13.invoke(th);
                }
            }
        }, new InterfaceC1869520ydn(function12) { // from class: X.0ydu
            public final Function1<Throwable, Unit> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZ = function12;
            }

            @Override // X.InterfaceC1869520ydn
            public final void LIZ(Throwable th) {
                Function1<Throwable, Unit> function13 = this.LIZ;
                if (function13 != null) {
                    function13.invoke(th);
                }
            }
        }, SystemClock.elapsedRealtime());
        synchronized (this) {
            if (this.p.compareAndSet(false, true)) {
                C1869390yda.LIZ("TempoViewTAG", new ALambdaS868S0100000_37(c1869440ydf, 226));
                LJIIIIZZ(c1869440ydf);
            } else {
                C1869440ydf c1869440ydfPoll = this.o.poll();
                if (c1869440ydfPoll == null) {
                    C1869390yda.LIZ("TempoViewTAG", new ALambdaS868S0100000_37(c1869440ydf, 227));
                    this.o.add(c1869440ydf);
                } else {
                    C1869440ydf c1869440ydfLIZIZ = c1869440ydfPoll.LIZIZ(c1869440ydf);
                    if (c1869440ydfLIZIZ != null) {
                        C1869390yda.LIZ("TempoViewTAG", new ALambdaS868S0100000_37(c1869440ydfLIZIZ, 228));
                        this.o.add(c1869440ydfLIZIZ);
                    } else {
                        C1869390yda.LIZ("TempoViewTAG", new ALambdaS868S0100000_37(c1869440ydf, 229));
                        this.o.add(c1869440ydfPoll);
                        this.o.add(c1869440ydf);
                    }
                }
            }
        }
    }

    public static void LJIJJLI(final TempoView tempoView, Map map, Map map2, Function1 function1, Function1 function12, boolean z, String str, int i) {
        final String str2 = str;
        final boolean z2 = z;
        final Function1 function13 = function12;
        final Function1 function14 = function1;
        final Map map3 = map2;
        final Map map4 = map;
        if ((i & 1) != 0) {
            map4 = null;
        }
        if ((i & 2) != 0) {
            map3 = null;
        }
        if ((i & 4) != 0) {
            function14 = null;
        }
        if ((i & 8) != 0) {
            function13 = null;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        if ((i & 32) != 0) {
            str2 = null;
        }
        if (map4 == null && map3 == null) {
            if (function14 != null) {
                function14.invoke(null);
            }
            if (function13 != null) {
                function13.invoke(null);
                return;
            }
            return;
        }
        int i2 = C1869370ydY.LIZ[tempoView.C.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                        final TempoTemplateCard tempoTemplateCard = tempoView.i;
                        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.locallife.tempo2.TempoView$update$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                if (!Intrinsics.areEqual(tempoTemplateCard, this.this$0.getTempoTemplateCard())) {
                                    Function1<Throwable, Unit> function15 = function13;
                                    if (function15 != null) {
                                        function15.invoke(new IllegalStateException("in load status"));
                                    }
                                } else {
                                    TempoView tempoView2 = this.this$0;
                                    Function1<Throwable, Unit> function16 = function13;
                                    boolean z3 = z2;
                                    tempoView2.LJIJJ(str2, map4, map3, function16, function14, z3);
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        if (tempoView.C == ViewLoadStatus.DESTROYED) {
                            return;
                        }
                        if (tempoView.C == ViewLoadStatus.LOADED_SUCCESS) {
                            function0.invoke();
                            return;
                        } else {
                            tempoView.LJII(new C1869300ydR(tempoView, function0));
                            return;
                        }
                    }
                    if (function13 == null) {
                        return;
                    }
                    function13.invoke(new IllegalStateException("has load failed before"));
                    return;
                }
                tempoView.LJIJJ(str2, map4, map3, function13, function14, z2);
                return;
            }
            if (function13 == null) {
                return;
            }
            function13.invoke(new IllegalStateException("no load before"));
            return;
        }
        if (function13 == null) {
            return;
        }
        function13.invoke(new IllegalStateException("vm has been destroyed"));
    }
}
