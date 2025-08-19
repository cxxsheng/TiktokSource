package com.bytedance.android.livesdk.widget;

import X.C04E4;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewConfigurationCompat;
import com.bytedance.android.live.uikit.refresh.I18nSwipeRefreshLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes14.dex */
public class LiveSwipeRefreshLayout extends I18nSwipeRefreshLayout implements C04E4 {
    public LiveVerticalViewPager E;
    public View F;
    public int G;
    public boolean H;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public float f6948J;
    public float K;
    public int L;
    public boolean M;

    @Override // X.C04E4
    public void setDisallowInterceptOnce(boolean z) {
        this.M = z;
    }

    public void setDisallowInterceptTouchEvent(boolean z) {
        this.M = z;
    }

    public LiveSwipeRefreshLayout(Context context) {
        super(context, null);
        this.G = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(context));
        this.H = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (action == 3 || action == 1 || action == 7) {
            this.M = false;
        }
        return zDispatchTouchEvent;
    }

    @Override // com.bytedance.android.live.uikit.refresh.I18nSwipeRefreshLayout, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        try {
            getParent().requestDisallowInterceptTouchEvent(z);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.w.liv73", "redis15inttoe", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.live.uikit.refresh.I18nSwipeRefreshLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.liv73", "com_bytedance_android_livesdk_widget_LiveSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.live.uikit.refresh.I18nSwipeRefreshLayout, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f;
        boolean zOnInterceptTouchEvent = false;
        if (!this.M) {
            try {
                if (this.E != null && this.F != null) {
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action == 2) {
                            if (!this.H) {
                                int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.L);
                                float x = MotionEventCompat.getX(motionEvent, iFindPointerIndex);
                                float fAbs = Math.abs(x - this.f6948J);
                                float y = MotionEventCompat.getY(motionEvent, iFindPointerIndex);
                                float fAbs2 = Math.abs(y - this.K);
                                LiveVerticalViewPager liveVerticalViewPager = this.E;
                                if (liveVerticalViewPager != null && this.F != null) {
                                    if ((x - this.f6948J > 0.0f && liveVerticalViewPager.getCurrentItem() == 0) || fAbs <= this.G || fAbs * 0.5f <= fAbs2 || this.F.getBottom() <= y) {
                                        int i = this.G;
                                        if (fAbs2 >= i + 100) {
                                            float f2 = this.I;
                                            if (x - f2 > 0.0f) {
                                                f = f2 + i;
                                            } else {
                                                f = f2 - i;
                                            }
                                            this.f6948J = f;
                                            this.K = y;
                                        }
                                    } else {
                                        this.H = true;
                                    }
                                }
                            }
                        }
                    } else {
                        float x2 = motionEvent.getX();
                        this.I = x2;
                        this.f6948J = x2;
                        this.K = motionEvent.getY();
                        this.H = false;
                        this.L = MotionEventCompat.getPointerId(motionEvent, 0);
                    }
                    zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
                } else {
                    zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
                }
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.liv73", "com_bytedance_android_livesdk_widget_LiveSwipeRefreshLayout__onInterceptTouchEvent$___twin___", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.w.liv73", "com_bytedance_android_livesdk_widget_LiveSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LiveSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.G = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(context));
        this.H = false;
    }
}
