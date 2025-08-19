package com.ss.android.ugc.aweme.feedoverscroll;

import O.O;
import X.C0XNL;
import X.C157900cI;
import X.C1IHO;
import X.C1IHS;
import X.C1IHU;
import X.C1IHV;
import X.C940530aTQ;
import X.InterfaceC940520aTP;
import Y.ARunnableS358S0100000_22;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import defpackage.v2;

/* loaded from: classes16.dex */
public class OverScrollLayout extends FrameLayout {
    public float downX;
    public float downY;
    public boolean mEnable;
    public long mEnableTime;
    public Handler mHandler;
    public InterfaceC940520aTP mIOverScrollDecor;
    public Runnable timeoutRunnable;
    public final int touchSlop;

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_feedoverscroll_OverScrollLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_feedoverscroll_OverScrollLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", SystemClock.elapsedRealtime() - this.mEnableTime);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, "timeout");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anti_addiction_over_scroll", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedoverscroll.OverScrollLayout", "com.ss.android.ugc.aweme.feedoverscroll.OverScrollLayout", "lambda$new$0", "()V", "0");
    }

    public void disableOverScroll() {
        boolean z = true;
        if (C157900cI.LIZ != 1) {
            z = false;
        }
        if (z) {
            CrashlyticsWrapper.log("OverScrollLayout", O.C("disable over scroll return due settings , ", Log.getStackTraceString(new Throwable())));
            return;
        }
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            return;
        }
        if (!this.mEnable) {
            CrashlyticsWrapper.log("OverScrollLayout", O.C("disable over scroll return due already disable , ", Log.getStackTraceString(new Throwable())));
            return;
        }
        CrashlyticsWrapper.log("OverScrollLayout", O.C("disable over scroll, ", Log.getStackTraceString(new Throwable())));
        this.mEnable = false;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", SystemClock.elapsedRealtime() - this.mEnableTime);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anti_addiction_over_scroll", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedoverscroll.OverScrollLayout", "com.ss.android.ugc.aweme.feedoverscroll.OverScrollLayout", "disableOverScroll", "()V", "0");
        QmiHandler.removeCallbacks2(this.mHandler, this.timeoutRunnable);
        InterfaceC940520aTP interfaceC940520aTP = this.mIOverScrollDecor;
        if (interfaceC940520aTP != null) {
            interfaceC940520aTP.detach();
        }
        this.mIOverScrollDecor = null;
    }

    public boolean com_ss_android_ugc_aweme_feedoverscroll_OverScrollLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        if (!this.mEnable) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            return false;
        }
        return true;
    }

    public OverScrollLayout(Context context) {
        super(context);
        this.touchSlop = (int) (ViewConfiguration.get(getContext()).getScaledTouchSlop() * 0.75d);
        this.mEnableTime = -1L;
        this.timeoutRunnable = new ARunnableS358S0100000_22(this, 11);
        TransmitHandler transmitHandler = new TransmitHandler(Looper.myLooper());
        QmiHandler.setName2(transmitHandler, "OverScrollLayout_<init>_mHandler");
        this.mHandler = transmitHandler;
    }

    public boolean com_ss_android_ugc_aweme_feedoverscroll_OverScrollLayout__onInterceptTouchEvent$___twin___(MotionEvent motionEvent) {
        boolean z;
        if (!this.mEnable) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.downX = motionEvent.getX();
            this.downY = motionEvent.getY();
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 2) {
            float fAbs = Math.abs(motionEvent.getX() - this.downX);
            float fAbs2 = Math.abs(motionEvent.getY() - this.downY);
            if (motionEvent.getY() < this.downY) {
                z = true;
            } else {
                z = false;
            }
            if (fAbs2 <= fAbs || fAbs2 <= this.touchSlop || !z) {
                return false;
            }
            requestDisallowInterceptTouchEvent(true);
            return true;
        }
        if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
            return true;
        }
        requestDisallowInterceptTouchEvent(false);
        return super.onInterceptTouchEvent(motionEvent);
    }

    public OverScrollLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.touchSlop = (int) (ViewConfiguration.get(getContext()).getScaledTouchSlop() * 0.75d);
        this.mEnableTime = -1L;
        this.timeoutRunnable = new ARunnableS358S0100000_22(this, 11);
        TransmitHandler transmitHandler = new TransmitHandler(Looper.myLooper());
        QmiHandler.setName2(transmitHandler, "OverScrollLayout_<init>_mHandler");
        this.mHandler = transmitHandler;
    }

    public static boolean com_ss_android_ugc_aweme_feedoverscroll_OverScrollLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(OverScrollLayout overScrollLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(overScrollLayout.com_ss_android_ugc_aweme_feedoverscroll_OverScrollLayout__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, overScrollLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.feedoverscroll.OverScrollLayout", "com_ss_android_ugc_aweme_feedoverscroll_OverScrollLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_ss_android_ugc_aweme_feedoverscroll_OverScrollLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(OverScrollLayout overScrollLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(overScrollLayout.com_ss_android_ugc_aweme_feedoverscroll_OverScrollLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, overScrollLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.feedoverscroll.OverScrollLayout", "com_ss_android_ugc_aweme_feedoverscroll_OverScrollLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0aTR] */
    public void enableOverScroll(C1IHV c1ihv, C1IHU c1ihu) {
        boolean z;
        if (C157900cI.LIZ == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enable over scroll return due settings , ");
            sb.append(Log.getStackTraceString(new Throwable()));
            CrashlyticsWrapper.log("OverScrollLayout", StringBuilderCache.release(sb));
            return;
        }
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            return;
        }
        if (this.mEnable) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enable over scroll return due already enable , ");
            sb2.append(Log.getStackTraceString(new Throwable()));
            CrashlyticsWrapper.log("OverScrollLayout", StringBuilderCache.release(sb2));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("enable over scroll, ");
        sb3.append(Log.getStackTraceString(new Throwable()));
        CrashlyticsWrapper.log("OverScrollLayout", StringBuilderCache.release(sb3));
        this.mEnable = true;
        this.mEnableTime = SystemClock.elapsedRealtime();
        this.mHandler.postDelayed(this.timeoutRunnable, 30000L);
        final ?? r0 = new C1IHS(this) { // from class: X.0aTR
            public final View LIZ;

            @Override // X.C1IHS
            public final boolean LIZ() {
                return true;
            }

            @Override // X.C1IHS
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.C1IHS
            public final View getView() {
                return this.LIZ;
            }

            {
                this.LIZ = this;
            }
        };
        C1IHO c1iho = new C1IHO(r0) { // from class: X.1IHI
            @Override // X.C1IHO
            public final C1IHL LIZIZ() {
                return new C1IHL() { // from class: X.1IHK
                    {
                        this.LIZ = View.TRANSLATION_Y;
                    }

                    @Override // X.C1IHL
                    public final void LIZ(View view) {
                        this.LIZIZ = view.getTranslationY();
                        this.LIZJ = view.getHeight();
                    }
                };
            }

            @Override // X.C1IHO
            public final C1IHG LIZJ() {
                return new C1IHG() { // from class: X.1IHF
                    @Override // X.C1IHG
                    public final boolean LIZ(MotionEvent motionEvent, View view) {
                        boolean z2 = false;
                        if (motionEvent.getHistorySize() == 0) {
                            return false;
                        }
                        float y = motionEvent.getY(0) - motionEvent.getHistoricalY(0, 0);
                        if (Math.abs(motionEvent.getX(0) - motionEvent.getHistoricalX(0, 0)) > Math.abs(y)) {
                            return false;
                        }
                        this.LIZ = view.getTranslationY();
                        this.LIZIZ = y;
                        if (y > 0.0f) {
                            z2 = true;
                        }
                        this.LIZJ = z2;
                        return true;
                    }
                };
            }

            @Override // X.C1IHO
            public final void LIZLLL(float f, View view) {
                view.setTranslationY(f);
            }

            @Override // X.C1IHO
            public final void LJ(View view, float f, MotionEvent motionEvent) {
                view.setTranslationY(f);
                motionEvent.offsetLocation(f - motionEvent.getY(0), 0.0f);
            }
        };
        this.mIOverScrollDecor = c1iho;
        if (c1ihv == null) {
            c1ihv = new C940530aTQ();
        }
        c1iho.g = c1ihv;
        c1iho.LIZ(c1ihu);
    }

    public OverScrollLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.touchSlop = (int) (ViewConfiguration.get(getContext()).getScaledTouchSlop() * 0.75d);
        this.mEnableTime = -1L;
        this.timeoutRunnable = new ARunnableS358S0100000_22(this, 11);
        TransmitHandler transmitHandler = new TransmitHandler(Looper.myLooper());
        QmiHandler.setName2(transmitHandler, "OverScrollLayout_<init>_mHandler");
        this.mHandler = transmitHandler;
    }

    public OverScrollLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.touchSlop = (int) (ViewConfiguration.get(getContext()).getScaledTouchSlop() * 0.75d);
        this.mEnableTime = -1L;
        this.timeoutRunnable = new ARunnableS358S0100000_22(this, 11);
        TransmitHandler transmitHandler = new TransmitHandler(Looper.myLooper());
        QmiHandler.setName2(transmitHandler, "OverScrollLayout_<init>_mHandler");
        this.mHandler = transmitHandler;
    }
}
