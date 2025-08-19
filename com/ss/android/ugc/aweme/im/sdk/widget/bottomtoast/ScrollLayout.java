package com.ss.android.ugc.aweme.im.sdk.widget.bottomtoast;

import X.C0XNL;
import X.InterfaceC840350Wr8;
import X.InterfaceC840360Wr9;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes14.dex */
public class ScrollLayout extends FrameLayout {
    public int a;
    public final boolean b;
    public InterfaceC840350Wr8 c;
    public int d;
    public VelocityTracker e;
    public int f;
    public int g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f10880m;
    public boolean n;
    public float o;
    public float p;

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
    }

    public void setCanTouch(boolean z) {
    }

    public void setTouchListener(InterfaceC840360Wr9 interfaceC840360Wr9) {
    }

    public void setOnScrollListener(InterfaceC840350Wr8 interfaceC840350Wr8) {
        this.c = interfaceC840350Wr8;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        super.dispatchTouchEvent(motionEvent);
        motionEvent.getAction();
        return true;
    }

    public final void LIZIZ(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public final void LIZ(MotionEvent motionEvent) {
        int i = this.l;
        int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, i);
        if (iFindPointerIndex == -1) {
            this.l = -1;
        }
        if (i != -1 && iFindPointerIndex != -1) {
            float rawX = motionEvent.getRawX();
            float fAbs = Math.abs(rawX - this.k);
            float rawY = motionEvent.getRawY();
            float fAbs2 = Math.abs(rawY - this.j);
            float f = this.d;
            if (fAbs > f && fAbs > fAbs2) {
                if (!this.b) {
                    LIZIZ(false);
                    return;
                }
                this.h = rawX;
                this.i = rawY;
                this.a = 0;
                this.n = true;
                LIZIZ(true);
                return;
            }
            if (fAbs2 > f && fAbs2 > fAbs) {
                this.n = true;
                this.h = rawX;
                this.i = rawY;
                this.a = 1;
                LIZIZ(true);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z = false;
        if (action != 3 && action != 1) {
            int i = action & 255;
            if (i != 0) {
                if (i != 2) {
                    LIZIZ(false);
                } else if (this.l != -1) {
                    LIZ(motionEvent);
                }
            } else {
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                this.l = pointerId;
                if (pointerId != -1) {
                    float rawX = motionEvent.getRawX();
                    this.h = rawX;
                    this.k = rawX;
                    float rawY = motionEvent.getRawY();
                    this.i = rawY;
                    this.j = rawY;
                    this.n = false;
                    LIZIZ(true);
                }
            }
            if (!this.n) {
                if (this.e == null) {
                    this.e = VelocityTracker.obtain();
                }
                this.e.addMovement(motionEvent);
            }
            z = this.n;
        } else {
            this.n = false;
            this.l = -1;
            VelocityTracker velocityTracker = this.e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.e = null;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.w.bot8.ScrollLayout", "com_ss_android_ugc_aweme_im_sdk_widget_bottomtoast_ScrollLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.widget.bottomtoast.ScrollLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public ScrollLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = true;
        this.l = -1;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.d = viewConfiguration.getScaledTouchSlop();
        this.f = viewConfiguration.getScaledMinimumFlingVelocity();
        this.g = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f10880m = (int) (getContext().getResources().getDisplayMetrics().density * 25.0f);
    }
}
