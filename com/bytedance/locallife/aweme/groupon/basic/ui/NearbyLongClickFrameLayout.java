package com.bytedance.locallife.aweme.groupon.basic.ui;

import X.C0XNL;
import X.C2368691HhA;
import X.InterfaceC2368711HhC;
import X.RunnableC1007570cDY;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponFeedbackExperiment;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponFeedbackPressTimeExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class NearbyLongClickFrameLayout extends FrameLayout implements InterfaceC2368711HhC {
    public Function4<? super Float, ? super Float, ? super Float, ? super Float, Unit> a;
    public long b;
    public boolean c;
    public final int d;
    public final int e;
    public final RunnableC1007570cDY f;
    public float g;
    public float h;
    public float i;
    public float j;
    public final C2368691HhA k;
    public boolean l;

    @Override // X.InterfaceC2368711HhC
    public final void LJFF() {
        invalidate();
    }

    public final long getActionDownTime() {
        return this.b;
    }

    public final Function4<Float, Float, Float, Float, Unit> getOnLongClickListener() {
        return this.a;
    }

    public final void setActionDownTime(long j) {
        this.b = j;
    }

    public final void setLongPressPerformed(boolean z) {
        this.c = z;
    }

    public final void setOnLongClickListener(Function4<? super Float, ? super Float, ? super Float, ? super Float, Unit> function4) {
        this.a = function4;
    }

    @Override // X.InterfaceC2368711HhC
    public final void LIZLLL(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.k.LIZ(canvas);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.ui.NearbyLongClickFrameLayout", "com_bytedance_locallife_aweme_groupon_basic_ui_NearbyLongClickFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean zOnInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.a != null && GrouponFeedbackExperiment.LIZIZ) {
            int action = ev.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action != 3) {
                            zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
                        } else {
                            QmiHandler.removeCallbacks2(getHandler(), this.f);
                            this.c = false;
                            zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
                        }
                    } else {
                        float x = ev.getX();
                        float y = ev.getY();
                        if (this.c && this.l) {
                            QmiHandler.removeCallbacks2(getHandler(), this.f);
                            this.l = false;
                        } else {
                            float f = x - this.g;
                            float f2 = this.d;
                            if ((f > f2 || y - this.h > f2) && this.l) {
                                QmiHandler.removeCallbacks2(getHandler(), this.f);
                                this.l = false;
                            }
                        }
                        zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
                    }
                } else if (!this.c) {
                    QmiHandler.removeCallbacks2(getHandler(), this.f);
                    zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
                } else {
                    QmiHandler.removeCallbacks2(getHandler(), this.f);
                    int action2 = ev.getAction();
                    ev.setAction(3);
                    zOnInterceptTouchEvent = super.dispatchTouchEvent(ev);
                    ev.setAction(action2);
                }
            } else {
                this.g = ev.getX();
                this.h = ev.getY();
                this.i = ev.getRawX();
                this.j = ev.getRawY();
                this.c = false;
                getHandler().postDelayed(this.f, this.e);
                this.l = true;
                zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
            }
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.ui.NearbyLongClickFrameLayout", "com_bytedance_locallife_aweme_groupon_basic_ui_NearbyLongClickFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NearbyLongClickFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0cDY] */
    public NearbyLongClickFrameLayout(Context context, AttributeSet attributeSet, int i) {
        int iIntValue;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = ViewConfiguration.get(context).getScaledTouchSlop();
        Lazy lazy = GrouponFeedbackPressTimeExperiment.LIZ;
        if (((Number) lazy.getValue()).intValue() > 0) {
            iIntValue = ((Number) lazy.getValue()).intValue();
        } else {
            iIntValue = 300;
        }
        this.e = iIntValue;
        this.f = new Runnable() { // from class: X.0cDY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setLongPressPerformed(true);
                Function4<Float, Float, Float, Float, Unit> onLongClickListener = this.a.getOnLongClickListener();
                if (onLongClickListener != null) {
                    onLongClickListener.invoke(Float.valueOf(this.a.g), Float.valueOf(this.a.h), Float.valueOf(this.a.i), Float.valueOf(this.a.j));
                }
            }
        };
        C2368691HhA c2368691HhA = new C2368691HhA(this);
        this.k = c2368691HhA;
        c2368691HhA.LIZIZ(context, attributeSet, i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.k.LIZJ(getWidth(), getHeight());
    }
}
