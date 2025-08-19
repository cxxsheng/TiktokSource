package com.relax.relaxui;

import X.C0E4J;
import X.C0XNL;
import X.C1254720ieB;
import X.C1261570ipE;
import X.C2292041Egp;
import X.C2292471EhW;
import X.C2292511Eha;
import X.C947650aeu;
import X.ViewOnClickListenerC303160Bnj;
import android.content.Context;
import android.graphics.Canvas;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.LynxContextInitiator;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxTemplateRender;
import com.lynx.tasm.LynxViewClientGroup;
import com.lynx.tasm.PageConfig;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.BehaviorRegistry;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxUIOwner;
import com.lynx.tasm.behavior.ShadowNodeOwner;
import com.lynx.tasm.behavior.TouchEventDispatcher;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.shadow.ViewLayoutTick;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIBody;
import com.lynx.tasm.behavior.ui.UIExposure;
import com.lynx.tasm.core.VSyncMonitor;
import com.lynx.tasm.event.LynxCustomEvent;
import com.lynx.tasm.event.LynxEvent;
import com.lynx.tasm.event.LynxTouchEvent;
import com.lynx.tasm.performance.TimingCollector;
import com.lynx.tasm.utils.DisplayMetricsHolder;
import com.relax.relaxui.LayoutProxy;
import com.relax.relaxui.RelaxLayoutNodeManager;
import com.relax.relaxui.RelaxUIBody;
import com.relax.relaxui.events.EventProxy;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class RelaxUIBody extends UIBody.UIBodyView {
    public long a;
    public long b;
    public long c;
    public final LynxViewClientGroup d;
    public LynxUIOwner e;
    public PageConfig f;
    public C2292471EhW g;
    public BehaviorRegistry h;
    public TouchEventDispatcher i;
    public TimingCollector j;
    public C2292041Egp k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public UIProxy f8324m;
    public LayoutProxy n;
    public boolean o;
    public long p;
    public EventProxy q;
    public boolean r;

    private native void nativeBindRelaxEngine(long j, long j2, long j3, long j4);

    private native long nativeCreateRelaxUIBody(Object obj);

    private native void nativeDestroyRelaxUIBody(long j);

    private native void nativeOnFirstDrawEnd(long j);

    public void setRenderRelaxUI(C2292511Eha c2292511Eha) {
    }

    public final void finalize() throws Throwable {
        LJIIIIZZ();
        super.finalize();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        UIBody rootUI = this.e.getRootUI();
        if (rootUI != null) {
            rootUI.onAttach();
        }
        C2292471EhW c2292471EhW = this.g;
        if (c2292471EhW != null) {
            c2292471EhW.onAttachedToWindow();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        UIBody rootUI;
        super.onDetachedFromWindow();
        LynxUIOwner lynxUIOwner = this.e;
        if (lynxUIOwner != null && (rootUI = lynxUIOwner.getRootUI()) != null) {
            rootUI.onDetach();
        }
    }

    public final void LJIIIIZZ() {
        UIBody rootUI;
        if (this.r) {
            return;
        }
        LynxUIOwner lynxUIOwner = this.e;
        if (lynxUIOwner != null && (rootUI = lynxUIOwner.getRootUI()) != null) {
            rootUI.onDetach();
        }
        C2292471EhW c2292471EhW = this.g;
        if (c2292471EhW != null) {
            c2292471EhW.clearExposure();
        }
        TimingCollector timingCollector = this.j;
        if (timingCollector != null) {
            timingCollector.destroy();
            this.j = null;
        }
        C2292041Egp c2292041Egp = this.k;
        if (c2292041Egp != null) {
            c2292041Egp.destroy();
            this.k = null;
        }
        this.d.onReportComponentInfo(new HashSet());
        C2292471EhW c2292471EhW2 = this.g;
        if (c2292471EhW2 != null && c2292471EhW2.getProviderRegistry() != null) {
            getProviderRegistry().clear();
        }
        this.g = null;
        LynxUIOwner lynxUIOwner2 = this.e;
        if (lynxUIOwner2 != null) {
            if (lynxUIOwner2.getRootUI() != null && this.e.getRootUI().getLynxAccessibilityWrapper() != null) {
                this.e.getRootUI().getLynxAccessibilityWrapper().onDestroy();
            }
            this.e.destroy();
        }
        TouchEventDispatcher touchEventDispatcher = this.i;
        if (touchEventDispatcher != null) {
            touchEventDispatcher.destroy();
        }
        EventProxy eventProxy = this.q;
        if (eventProxy != null) {
            eventProxy.LIZ();
        }
        long j = this.l;
        if (j != 0) {
            nativeDestroyRelaxUIBody(j);
            this.l = 0L;
        }
        this.r = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // com.lynx.tasm.behavior.ui.UIBody.UIBodyView, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        C2292471EhW c2292471EhW = this.g;
        if (c2292471EhW != null) {
            c2292471EhW.onRootViewDraw(canvas);
        }
        if (this.p != getMeaningfulPaintTiming()) {
            this.p = getMeaningfulPaintTiming();
            nativeOnFirstDrawEnd(this.l);
        }
    }

    public final void LJII(long j) {
        final EventProxy eventProxy = new EventProxy(j);
        this.q = eventProxy;
        UIProxy uIProxy = this.f8324m;
        if (uIProxy != null) {
            uIProxy.LIZIZ = eventProxy;
        }
        setEventEmitter(new EventEmitter(eventProxy) { // from class: X.1EhY
            public final EventProxy LIZ;

            @Override // com.lynx.tasm.EventEmitter
            public final void addObserver(EventEmitter.LynxEventObserver lynxEventObserver) {
            }

            @Override // com.lynx.tasm.EventEmitter
            public final boolean onLynxEvent(LynxEvent lynxEvent) {
                return true;
            }

            @Override // com.lynx.tasm.EventEmitter
            public final void onPseudoStatusChanged(int i, int i2, int i3) {
            }

            @Override // com.lynx.tasm.EventEmitter
            public final void registerEventReporter(EventEmitter.LynxEventReporter lynxEventReporter) {
            }

            @Override // com.lynx.tasm.EventEmitter
            public final void removeObserver(EventEmitter.LynxEventObserver lynxEventObserver) {
            }

            @Override // com.lynx.tasm.EventEmitter
            public final void sendGestureEvent(int i, LynxCustomEvent lynxCustomEvent) {
            }

            @Override // com.lynx.tasm.EventEmitter
            public final void sendLayoutEvent() {
            }

            @Override // com.lynx.tasm.EventEmitter
            public final void sendMultiTouchEvent(LynxTouchEvent lynxTouchEvent) {
            }

            @Override // com.lynx.tasm.EventEmitter
            public final void setInPreLoad(boolean z) {
            }

            @Override // com.lynx.tasm.EventEmitter
            public final void setTestTapTracker(EventEmitter.ITestTapTrack iTestTapTrack) {
            }

            {
                this.LIZ = eventProxy;
            }

            @Override // com.lynx.tasm.EventEmitter
            public final void sendCustomEvent(LynxCustomEvent lynxCustomEvent) {
                this.LIZ.LIZIZ(lynxCustomEvent);
            }

            @Override // com.lynx.tasm.EventEmitter
            public final void sendTouchEvent(LynxTouchEvent lynxTouchEvent) {
                this.LIZ.LIZLLL(lynxTouchEvent);
            }
        });
        nativeBindRelaxEngine(this.l, j, this.f8324m.LIZ, this.n.LIZ);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVisibility:");
        sb.append(hashCode());
        sb.append(" ");
        sb.append(i);
        LLog.i("Lynx", StringBuilderCache.release(sb));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        TouchEventDispatcher touchEventDispatcher;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LynxView dispatchTouchEvent, this: ");
            sb.append(hashCode());
            LLog.i("RelaxUIBody", StringBuilderCache.release(sb));
            int action = motionEvent.getAction();
            if (action == 0) {
                this.o = true;
            }
            if (this.o && (touchEventDispatcher = this.i) != null) {
                zOnTouchEvent = touchEventDispatcher.onTouchEvent(motionEvent, null);
                if (zOnTouchEvent && this.i.blockNativeEvent(motionEvent) && getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            } else {
                zOnTouchEvent = false;
            }
            if (action == 1 || action == 3) {
                this.o = false;
            }
            if (zOnTouchEvent) {
                TouchEventDispatcher touchEventDispatcher2 = this.i;
                if (touchEventDispatcher2 != null && touchEventDispatcher2.consumeSlideEvent(motionEvent)) {
                    return true;
                }
                return super.dispatchTouchEvent(motionEvent);
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("relaxuibody onInterceptTouchEvent, this: ");
            sb.append(hashCode());
            LLog.i("RelaxUIBody", StringBuilderCache.release(sb));
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } catch (Throwable unused) {
            zOnInterceptTouchEvent = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused2) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.lynx.tasm.behavior.ui.UIBody.UIBodyView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LynxView onTouchEvent, this: ");
            sb.append(hashCode());
            LLog.i("Lynx", StringBuilderCache.release(sb));
            TouchEventDispatcher touchEventDispatcher = this.i;
            if (touchEventDispatcher != null && (!touchEventDispatcher.blockNativeEvent(motionEvent) || getParent() == null)) {
                super.onTouchEvent(motionEvent);
            }
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused2) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        boolean z;
        if (onClickListener == null) {
            z = true;
        } else {
            z = false;
        }
        setFocusableInTouchMode(z);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            onClickListener = new C0E4J(this, onClickListener);
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            onClickListener = new OnClickListenerDelegate(this, onClickListener);
        }
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            onClickListener = new AdViewOnClickDelegate(onClickListener);
        } else {
            if (onClickListener != null) {
            }
            super.setOnClickListener(onClickListener);
        }
        if (C1254720ieB.LIZIZ) {
            onClickListener = new ViewOnClickListenerC303160Bnj(onClickListener);
        }
        super.setOnClickListener(onClickListener);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        long jCurrentTimeMillis;
        int rootWidth;
        int rootHeight;
        if (this.a == -1) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        LynxUIOwner lynxUIOwner = this.e;
        if (lynxUIOwner == null) {
            return;
        }
        lynxUIOwner.performMeasure();
        int mode = View.MeasureSpec.getMode(i);
        if (mode != Integer.MIN_VALUE && mode != 0) {
            rootWidth = View.MeasureSpec.getSize(i);
        } else {
            rootWidth = this.e.getRootWidth();
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 != Integer.MIN_VALUE && mode2 != 0) {
            rootHeight = View.MeasureSpec.getSize(i2);
        } else {
            rootHeight = this.e.getRootHeight();
        }
        if (this.a == -1) {
            this.a = System.currentTimeMillis() - jCurrentTimeMillis;
        }
        setMeasuredDimension(rootWidth, rootHeight);
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [X.1EhW] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.1Egp] */
    public RelaxUIBody(final Context context, C947650aeu c947650aeu) {
        super(context);
        this.a = -1L;
        LynxContextInitiator lynxContextInitiator = new LynxContextInitiator();
        LynxViewClientGroup lynxViewClientGroup = new LynxViewClientGroup();
        this.d = lynxViewClientGroup;
        this.j = new TimingCollector();
        this.l = 0L;
        this.o = false;
        this.p = 0L;
        this.r = false;
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Boolean bool = Boolean.TRUE;
        javaOnlyMap.put("enableA11y", bool);
        javaOnlyMap.put("enableAccessibilityElement", bool);
        javaOnlyMap.put("syncImageAttach", bool);
        javaOnlyMap.put("enableCreateViewAsync", bool);
        javaOnlyMap.put("defaultOverflowVisible", bool);
        javaOnlyMap.put("enableTextRefactor", bool);
        javaOnlyMap.put("enableTextOverflow", bool);
        javaOnlyMap.put("enableNewClipMode", bool);
        javaOnlyMap.put("enableDisexposureWhenLynxHidden", bool);
        this.f = new PageConfig(javaOnlyMap);
        this.l = nativeCreateRelaxUIBody(this);
        this.n = new LayoutProxy();
        setFocusableInTouchMode(true);
        VSyncMonitor.setCurrentWindowManager((WindowManager) context.getSystemService("window"));
        VSyncMonitor.initUIThreadChoreographer();
        setTimingCollector(this.j);
        this.b = System.currentTimeMillis();
        this.h = c947650aeu.LIZ;
        DisplayMetricsHolder.updateOrInitDisplayMetrics(context, null);
        final DisplayMetrics screenDisplayMetrics = DisplayMetricsHolder.getScreenDisplayMetrics();
        this.g = new LynxContext(context, screenDisplayMetrics) { // from class: X.1EhW
            @Override // com.lynx.tasm.behavior.LynxContext
            public final void runOnTasmThread(Runnable runnable) {
                runnable.run();
            }

            @Override // com.lynx.tasm.behavior.LynxContext, com.lynx.tasm.behavior.ExceptionHandler
            public final void handleException(Exception exc) {
                this.a.getClass();
                if (exc == null) {
                    LLog.e("RelaxUIBody", "receive null exception");
                }
            }

            @Override // com.lynx.tasm.behavior.LynxContext
            public final void onPageConfigDecoded(PageConfig pageConfig) {
                super.onPageConfigDecoded(pageConfig);
                RelaxUIBody relaxUIBody = this.a;
                LynxUIOwner lynxUIOwner = relaxUIBody.e;
                if (lynxUIOwner != null && relaxUIBody.f != null) {
                    lynxUIOwner.getRootUI().onPageConfigDecoded(this.a.f);
                }
            }

            @Override // com.lynx.tasm.behavior.LynxContext
            public final void sendGlobalEvent(String str, JavaOnlyArray javaOnlyArray) {
                EventProxy eventProxy = this.a.q;
                if (eventProxy != null) {
                    eventProxy.LIZJ(str, javaOnlyArray);
                }
            }
        };
        this.e = new LynxUIOwner(this.g, this.h, this);
        setLynxUIOwner(this.e);
        TouchEventDispatcher touchEventDispatcher = new TouchEventDispatcher(this.e);
        this.i = touchEventDispatcher;
        setTouchEventDispatcher(touchEventDispatcher);
        new WeakReference(this.g);
        setBaseContext(context);
        setLynxViewClient(lynxViewClientGroup);
        setImageInterceptor(lynxViewClientGroup);
        this.i.attachContext(this.g);
        this.e.attachUIBodyView(this);
        final ViewLayoutTick viewLayoutTick = new ViewLayoutTick(this);
        final C2292471EhW c2292471EhW = this.g;
        final BehaviorRegistry behaviorRegistry = this.h;
        final LayoutProxy layoutProxy = this.n;
        ?? r6 = new ShadowNodeOwner(c2292471EhW, behaviorRegistry, layoutProxy, viewLayoutTick) { // from class: X.1Egp
            public final LayoutProxy LIZ;

            @Override // com.lynx.tasm.behavior.LayoutContext
            public final void createNativeLayoutContext(Object obj) {
            }

            @Override // com.lynx.tasm.behavior.ShadowNodeOwner, com.lynx.tasm.behavior.LayoutContext
            public final void scheduleLayout() {
                super.scheduleLayout();
            }

            @Override // com.lynx.tasm.behavior.LayoutContext
            public final void triggerLayout() {
                this.LIZ.LIZ();
            }

            @Override // com.lynx.tasm.behavior.LayoutContext
            public final void destroy() {
                super.destroy();
                RelaxLayoutNodeManager relaxLayoutNodeManager = (RelaxLayoutNodeManager) this.mLayoutNodeManager;
                relaxLayoutNodeManager.LIZJ = true;
                relaxLayoutNodeManager.LIZ = 0L;
            }

            @Override // com.lynx.tasm.behavior.ShadowNodeOwner, com.lynx.tasm.behavior.LayoutContext
            public final void removeNode(int i, int i2, int i3) {
                if (i3 > 0) {
                    super.removeNode(i, i2, i3);
                } else {
                    ShadowNode shadowNode = getShadowNode(i);
                    shadowNode.removeChildAt(shadowNode.indexOf(getShadowNode(i2)));
                }
            }

            {
                this.LIZ = layoutProxy;
                this.mLayoutNodeManager = new RelaxLayoutNodeManager(this);
            }
        };
        this.k = r6;
        LayoutProxy layoutProxy2 = this.n;
        if (layoutProxy2 != null) {
            LynxUIOwner lynxUIOwner = this.e;
            layoutProxy2.LIZJ = r6;
            layoutProxy2.LIZLLL = lynxUIOwner;
        }
        setShadowNodeOwner(this.k);
        initUIExposure();
        getExposure().setCallback(new UIExposure.ICallBack() { // from class: X.1EhX
            @Override // com.lynx.tasm.behavior.ui.UIExposure.ICallBack
            public final boolean canSendGlobalEvent() {
                return true;
            }

            @Override // com.lynx.tasm.behavior.ui.UIExposure.ICallBack
            public final LynxBaseUI findNode(int i) {
                LynxUIOwner lynxUIOwner2 = this.LIZ.e;
                if (lynxUIOwner2 != null) {
                    return lynxUIOwner2.getNode(i);
                }
                return null;
            }

            @Override // com.lynx.tasm.behavior.ui.UIExposure.ICallBack
            public final void sendGlobalEvent(String str, JavaOnlyArray javaOnlyArray) {
                EventProxy eventProxy = this.LIZ.q;
                if (eventProxy != null) {
                    eventProxy.LIZJ(str, javaOnlyArray);
                }
            }
        });
        LynxUIOwner lynxUIOwner2 = this.e;
        if (lynxUIOwner2 != null) {
            lynxUIOwner2.getRootUI().onPageConfigDecoded(this.f);
            onPageConfigDecoded(this.f);
        }
        this.f8324m = new UIProxy(this.e, this.g);
        lynxContextInitiator.initLynxContext(this.g, c947650aeu);
        lynxViewClientGroup.addClient(LynxEnv.inst().getLynxViewClient());
        lynxViewClientGroup.addClient(new LynxTemplateRender.LogLynxViewClient());
        this.c = System.currentTimeMillis();
        this.j.setMsTiming("createLynxStart", this.b, null);
        this.j.setMsTiming("createLynxEnd", this.c, null);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        LynxUIOwner lynxUIOwner = this.e;
        if (lynxUIOwner == null) {
            return;
        }
        lynxUIOwner.performLayout();
    }
}
