package com.bytedance.dux.textswitcher;

import O.O;
import X.C0XNL;
import X.C859600Xh5;
import X.C859610Xh6;
import X.C859620Xh7;
import X.ViewOnAttachStateChangeListenerC859640Xh9;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.widget.TextSwitcher;
import android.widget.ViewSwitcher;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.textswitcher.DuxTextSwitcher;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DuxTextSwitcher extends TextSwitcher {
    public C859610Xh6 a;
    public boolean b;
    public final Lazy c;
    public PthreadTimer d;
    public int e;
    public int f;
    public final Lazy g;
    public final ViewOnAttachStateChangeListenerC859640Xh9 h;

    private final ViewSwitcher.ViewFactory getDefaultViewFactory() {
        return (ViewSwitcher.ViewFactory) this.g.getValue();
    }

    public final Handler getMUiHander() {
        return (Handler) this.c.getValue();
    }

    public final void LJ() {
        this.b = false;
        try {
            clearAnimation();
            PthreadTimer pthreadTimer = this.d;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
            }
            this.d = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.tex12.dux1", "stoani1", "java/lang/Exception", ProfileManager.VERSION);
            ToolsExtKt.LIZ(O.C("Try exception occur ", e.getMessage()));
        }
    }

    public final void LIZIZ() {
        C859620Xh7 c859620Xh7;
        final ArrayList<? extends CharSequence> arrayList;
        final int i;
        long j;
        long j2;
        C859600Xh5 c859600Xh5;
        C859600Xh5 c859600Xh52;
        C859610Xh6 c859610Xh6;
        C859600Xh5 c859600Xh53;
        Function0<Unit> function0;
        C859610Xh6 c859610Xh62 = this.a;
        if (c859610Xh62 != null && (c859620Xh7 = c859610Xh62.LJ) != null && (arrayList = c859620Xh7.LIZ) != null) {
            if (arrayList.size() == 1 && (c859610Xh6 = this.a) != null && (c859600Xh53 = c859610Xh6.LIZLLL) != null && !c859600Xh53.LIZJ) {
                if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
                    LIZJ(arrayList, this);
                } else {
                    getMUiHander().post(new Runnable() { // from class: X.0Xh8
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DuxTextSwitcher.LIZJ(arrayList, this);
                        }
                    });
                }
                C859610Xh6 c859610Xh63 = this.a;
                if (c859610Xh63 != null && (function0 = c859610Xh63.LJIIIIZZ) != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
            C859610Xh6 c859610Xh64 = this.a;
            if (c859610Xh64 != null) {
                i = c859610Xh64.LJII;
            } else {
                i = -1;
            }
            TransmitTimerTask transmitTimerTask = new TransmitTimerTask() { // from class: X.0Xgt
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        Handler mUiHander = this.getMUiHander();
                        final ArrayList<? extends CharSequence> arrayList2 = arrayList;
                        final DuxTextSwitcher duxTextSwitcher = this;
                        final int i2 = i;
                        mUiHander.post(new Runnable() { // from class: X.0Xgu
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Function0<Unit> function02;
                                Function0<Unit> function03;
                                ArrayList<? extends CharSequence> arrayList3 = arrayList2;
                                DuxTextSwitcher duxTextSwitcher2 = duxTextSwitcher;
                                int i3 = i2;
                                try {
                                    int size = arrayList3.size();
                                    if (size <= 0) {
                                        C859610Xh6 c859610Xh65 = duxTextSwitcher2.a;
                                        if (c859610Xh65 != null && (function03 = c859610Xh65.LJIIIIZZ) != null) {
                                            function03.invoke();
                                            return;
                                        }
                                        return;
                                    }
                                    int i4 = duxTextSwitcher2.e;
                                    if (i4 > size) {
                                        duxTextSwitcher2.e = i4 % size;
                                    }
                                    if (i3 != -1 && duxTextSwitcher2.e == 0) {
                                        int i5 = duxTextSwitcher2.f + 1;
                                        duxTextSwitcher2.f = i5;
                                        if (i5 > i3) {
                                            try {
                                                PthreadTimer pthreadTimer = duxTextSwitcher2.d;
                                                if (pthreadTimer != null) {
                                                    pthreadTimer.cancel();
                                                    duxTextSwitcher2.d = null;
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.du.tex12.DuxTextSwitcher$realStart$timerTask$1$run$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                                ToolsExtKt.LIZ(O.C("Try exception occur ", e.getMessage()));
                                            }
                                            C859610Xh6 c859610Xh66 = duxTextSwitcher2.a;
                                            if (c859610Xh66 != null && (function02 = c859610Xh66.LJIIIIZZ) != null) {
                                                function02.invoke();
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    CharSequence charSequence = arrayList3.get(duxTextSwitcher2.e);
                                    Intrinsics.checkNotNullExpressionValue(charSequence, "get(...)");
                                    duxTextSwitcher2.LIZLLL(charSequence);
                                    duxTextSwitcher2.e = (duxTextSwitcher2.e + 1) % size;
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.du.tex12.DuxTextSwitcher$realStart$timerTask$1$run$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    ToolsExtKt.LIZ(O.C("Try exception occur ", e2.getMessage()));
                                }
                            }
                        });
                    } finally {
                        StackCarrier.restore(this);
                    }
                }
            };
            C859610Xh6 c859610Xh65 = this.a;
            if (c859610Xh65 != null && (c859600Xh52 = c859610Xh65.LIZLLL) != null) {
                j = c859600Xh52.LIZ;
            } else {
                j = 0;
            }
            if (c859610Xh65 != null && (c859600Xh5 = c859610Xh65.LIZLLL) != null) {
                j2 = c859600Xh5.LIZIZ;
            } else {
                j2 = 1000;
            }
            try {
                PthreadTimer pthreadTimer = this.d;
                if (pthreadTimer != null) {
                    pthreadTimer.cancel();
                    this.d = null;
                }
                PthreadTimer pthreadTimer2 = new PthreadTimer("DuxTextSwitcher");
                this.d = pthreadTimer2;
                pthreadTimer2.schedule(transmitTimerTask, j, j2);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.du.tex12.dux1", "rea1st", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Try exception occur ");
                sb.append(e.getMessage());
                ToolsExtKt.LIZ(StringBuilderCache.release(sb));
                return;
            }
        }
        if (!DuxConfig.LIZ()) {
        } else {
            throw new IllegalArgumentException("must be set data");
        }
    }

    public final void setHistoryRepeatCount(int i) {
        this.f = i;
    }

    public final void setIndex(int i) {
        this.e = i;
    }

    public final void LIZLLL(CharSequence charSequence) {
        try {
            setText(charSequence);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.tex12.dux1", "safute", "java/lang/Exception", ProfileManager.VERSION);
            ToolsExtKt.LIZ(O.C("Try exception occur ", e.getMessage()));
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.tex12.dux1", "com_bytedance_dux_textswitcher_DuxTextSwitcher_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C859610Xh6 spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        this.a = spec;
        if (getChildCount() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        }
        C859610Xh6 c859610Xh6 = this.a;
        if (c859610Xh6 != null) {
            try {
                ViewSwitcher.ViewFactory viewFactory = c859610Xh6.LJFF;
                if (viewFactory != null) {
                    setFactory(viewFactory);
                } else {
                    setFactory(getDefaultViewFactory());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.du.tex12.dux1", "bu", "java/lang/Exception", ProfileManager.VERSION);
                ToolsExtKt.LIZ(O.C("Try exception occur ", e.getMessage()));
                ToolsExtKt.LIZ(O.C("viewFratory exception occur, error msg = ", e.getMessage()));
            }
            Animation inAnimation = getInAnimation();
            if (inAnimation != null) {
                setInAnimation(inAnimation);
            } else {
                setInAnimation(getContext(), R.anim.__res_0x7f010120);
            }
            Animation outAnimation = getOutAnimation();
            if (outAnimation != null) {
                setOutAnimation(outAnimation);
            } else {
                setOutAnimation(getContext(), R.anim.__res_0x7f010121);
            }
        }
        removeOnAttachStateChangeListener(this.h);
        addOnAttachStateChangeListener(this.h);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Xh9] */
    public DuxTextSwitcher(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy((DuxTextSwitcher$mUiHander$2) new Function0<Handler>() { // from class: com.bytedance.dux.textswitcher.DuxTextSwitcher$mUiHander$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "DuxTextSwitcher$mUiHander$2_invoke");
                return transmitHandler;
            }
        });
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS545S0200000_20(context, this, 17));
        this.h = new View.OnAttachStateChangeListener() { // from class: X.0Xh9
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                ToolsExtKt.LIZ("the dux textview switcher component had attach to window");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                ToolsExtKt.LIZ("the dux textview switcher component had detach to window");
                this.a.LJ();
            }
        };
    }

    public static final void LIZJ(ArrayList<? extends CharSequence> arrayList, DuxTextSwitcher duxTextSwitcher) {
        try {
            CharSequence charSequence = arrayList.get(0);
            Intrinsics.checkNotNullExpressionValue(charSequence, "get(...)");
            duxTextSwitcher.setCurrentText(charSequence);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.tex12.dux1", "rea1sta43sinte", "java/lang/Exception", ProfileManager.VERSION);
            ToolsExtKt.LIZ(O.C("Try exception occur ", e.getMessage()));
        }
    }
}
