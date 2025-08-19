package com.ss.android.ugc.aweme.feed.ui;

import X.C0XNL;
import X.C14HE;
import X.HandlerC2255308lo;
import X.RunnableC2255208ln;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.CustomInterceptTouchEventFrameLayout;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LiveSkyLightTouchEventFrameLayout extends FrameLayout {
    public boolean a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public RunnableC2255208ln f;
    public final HandlerC2255308lo g;
    public Function2<? super Float, ? super Float, Unit> h;
    public Function2<? super Float, ? super Float, Unit> i;
    public Function2<? super Float, ? super Float, Boolean> j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public float f10097m;
    public boolean n;

    public final Function2<Float, Float, Unit> getCallBack() {
        return this.h;
    }

    public final boolean getCallbackWhenDown() {
        return this.n;
    }

    public final int getIgnoredTopRegionHeight() {
        return this.l;
    }

    public final float getMagicDy() {
        return this.f10097m;
    }

    public final boolean getNeedIntercept() {
        return this.k;
    }

    public final Function2<Float, Float, Boolean> getScrollPredicate() {
        return this.j;
    }

    public final Function2<Float, Float, Unit> getTouchDownCallback() {
        return this.i;
    }

    public final void setCallbackWhenDown(boolean z) {
        this.n = z;
    }

    public final void setIgnoredTopRegionHeight(int i) {
        this.l = i;
    }

    public final void setMagicDy(float f) {
        this.f10097m = f;
    }

    public final void setNeedIntercept(boolean z) {
        this.k = z;
    }

    public final void setSkyLightAnimating(boolean z) {
        this.e = z;
    }

    public final void setCallBack(Function2<? super Float, ? super Float, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.h = function2;
    }

    public final void setScrollPredicate(Function2<? super Float, ? super Float, Boolean> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.j = function2;
    }

    public final void setTouchDownCallback(Function2<? super Float, ? super Float, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.i = function2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        float f = this.f10097m;
        if (f != 0.0f) {
            ev.offsetLocation(0.0f, f);
        }
        return super.dispatchTouchEvent(ev);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.LiveSkyLightTouchEventFrameLayout", "com_ss_android_ugc_aweme_feed_ui_LiveSkyLightTouchEventFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        super.onInterceptTouchEvent(ev);
        if (ev.getY() < this.l) {
            this.a = false;
        } else {
            this.a = false;
            int action = ev.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3 && QmiHandler.hasMessages2(this.g, 1) && this.f != null) {
                            QmiHandler.removeMessages2(this.g, 1);
                        }
                    } else if (!this.n && (this.k || this.e)) {
                        float x = ev.getX() - this.b;
                        float y = ev.getY() - this.c;
                        if (this.e) {
                            this.a = true;
                        } else {
                            float fAbs = Math.abs(x);
                            float f = CustomInterceptTouchEventFrameLayout.a;
                            if (fAbs <= f && Math.abs(y) <= f) {
                                if (System.currentTimeMillis() - this.d > ViewConfiguration.getDoubleTapTimeout()) {
                                    this.h.invoke(Float.valueOf(x), Float.valueOf(y));
                                    this.a = true;
                                    if (this.f != null) {
                                        QmiHandler.removeMessages2(this.g, 1);
                                    }
                                }
                            } else {
                                if (this.j.invoke(Float.valueOf(x), Float.valueOf(y)).booleanValue()) {
                                    this.h.invoke(Float.valueOf(x), Float.valueOf(y));
                                    this.a = true;
                                }
                                if (this.f != null) {
                                    QmiHandler.removeMessages2(this.g, 1);
                                }
                            }
                        }
                    }
                } else if (!this.n) {
                    if (this.k) {
                        float x2 = ev.getX() - this.b;
                        float y2 = ev.getY() - this.c;
                        float fAbs2 = Math.abs(x2);
                        float f2 = CustomInterceptTouchEventFrameLayout.a;
                        if (fAbs2 < f2 && Math.abs(y2) < f2) {
                            this.h.invoke(Float.valueOf(x2), Float.valueOf(y2));
                            this.a = true;
                        }
                    }
                    if (QmiHandler.hasMessages2(this.g, 1) && this.f != null) {
                        QmiHandler.removeMessages2(this.g, 1);
                    }
                }
            } else if (this.k) {
                if (this.e) {
                    this.a = true;
                }
                this.b = ev.getX();
                this.c = ev.getY();
                this.d = System.currentTimeMillis();
                if (this.f == null) {
                    this.f = new RunnableC2255208ln(this);
                }
                if (this.n && !this.e) {
                    this.h.invoke(Float.valueOf(ev.getX()), Float.valueOf(ev.getY()));
                    this.k = false;
                    this.a = false;
                }
                if (!QmiHandler.hasMessages2(this.g, 1)) {
                    Message messageObtainMessage = obtainMessage(1, this.f);
                    Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                    sendMessageDelayed(messageObtainMessage, ViewConfiguration.getDoubleTapTimeout());
                }
            }
        }
        if (ev.getActionMasked() == 0) {
            this.i.invoke(Float.valueOf(ev.getX()), Float.valueOf(ev.getY()));
        }
        Boolean boolValueOf = Boolean.valueOf(this.a);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.LiveSkyLightTouchEventFrameLayout", "com_ss_android_ugc_aweme_feed_ui_LiveSkyLightTouchEventFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveSkyLightTouchEventFrameLayout(Context context, AttributeSet attr) {
        super(context, attr);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.08lo
            /* JADX WARN: Removed duplicated region for block: B:7:0x001e A[Catch: all -> 0x0025, TRY_LEAVE, TryCatch #0 {all -> 0x0025, blocks: (B:2:0x0000, B:4:0x000d, B:6:0x0013, B:7:0x001e), top: B:13:0x0000 }] */
            @Override // android.os.Handler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handleMessage(android.os.Message r3) {
                /*
                    r2 = this;
                    com.ss.android.ugc.bytex.async.stack.StackCarrier.replay(r3)     // Catch: java.lang.Throwable -> L25
                    java.lang.String r0 = "msg"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)     // Catch: java.lang.Throwable -> L25
                    int r1 = r3.what     // Catch: java.lang.Throwable -> L25
                    r0 = 1
                    if (r1 != r0) goto L1e
                    java.lang.Object r1 = r3.obj     // Catch: java.lang.Throwable -> L25
                    boolean r0 = r1 instanceof X.RunnableC2255208ln     // Catch: java.lang.Throwable -> L25
                    if (r0 == 0) goto L1e
                    java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.ui.LiveSkyLightTouchEventFrameLayout.CheckForLongPress"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Throwable -> L25
                    X.08ln r1 = (X.RunnableC2255208ln) r1     // Catch: java.lang.Throwable -> L25
                    r1.run()     // Catch: java.lang.Throwable -> L25
                    goto L21
                L1e:
                    super.handleMessage(r3)     // Catch: java.lang.Throwable -> L25
                L21:
                    com.ss.android.ugc.bytex.async.stack.StackCarrier.restore()
                    return
                L25:
                    r0 = move-exception
                    com.ss.android.ugc.bytex.async.stack.StackCarrier.restore()
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.HandlerC2255308lo.handleMessage(android.os.Message):void");
            }
        };
        QmiHandler.setName2(transmitHandler, "LiveSkyLightTouchEventFrameLayout_<init>_longPressHandler");
        this.g = (HandlerC2255308lo) transmitHandler;
        this.h = (LiveSkyLightTouchEventFrameLayout$callBack$1) new Function2<Float, Float, Unit>() { // from class: com.ss.android.ugc.aweme.feed.ui.LiveSkyLightTouchEventFrameLayout$callBack$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Float f, Float f2) {
                f.floatValue();
                f2.floatValue();
                return Unit.INSTANCE;
            }
        };
        this.i = AFLambdaS417S0000000_4.get$arr$(56);
        this.j = (LiveSkyLightTouchEventFrameLayout$scrollPredicate$1) new Function2<Float, Float, Boolean>() { // from class: com.ss.android.ugc.aweme.feed.ui.LiveSkyLightTouchEventFrameLayout$scrollPredicate$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Boolean invoke(Float f, Float f2) {
                f.floatValue();
                f2.floatValue();
                return Boolean.FALSE;
            }
        };
        this.l = C14HE.LJIIJJI();
    }
}
