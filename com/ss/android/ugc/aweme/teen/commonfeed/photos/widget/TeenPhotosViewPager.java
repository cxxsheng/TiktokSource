package com.ss.android.ugc.aweme.teen.commonfeed.photos.widget;

import X.C0XNL;
import X.InterfaceC1311520k7n;
import X.InterfaceC1312030k8c;
import X.InterfaceC1312040k8d;
import X.RunnableC1312010k8a;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.teen.commonfeed.photos.widget.TeenPhotosViewPager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenPhotosViewPager extends ViewPager {
    public InterfaceC1312040k8d a;
    public int b;
    public float c;
    public float d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public InterfaceC1311520k7n i;
    public View.OnTouchListener j;
    public InterfaceC1312030k8c k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC1312010k8a f12931m;

    public final int getActivePointerId() {
        return this.f;
    }

    public final InterfaceC1312030k8c getLongPressAwemeListener() {
        return this.k;
    }

    public final long getMDownTime() {
        return this.l;
    }

    public final boolean getMInterceptSlideLeft() {
        return this.h;
    }

    public final boolean getMInterceptSlideRight() {
        return this.g;
    }

    public final int getMScrollState() {
        return this.e;
    }

    public final View.OnTouchListener getMTapListener() {
        return this.j;
    }

    public final InterfaceC1311520k7n getScrollListener() {
        return this.i;
    }

    public final void setActivePointerId(int i) {
        this.f = i;
    }

    public final void setISlidesPhotosViewPagerInterceptor(InterfaceC1312040k8d interfaceC1312040k8d) {
        this.a = interfaceC1312040k8d;
    }

    public final void setLongPressAwemeListener(InterfaceC1312030k8c interfaceC1312030k8c) {
        this.k = interfaceC1312030k8c;
    }

    public final void setMDownTime(long j) {
        this.l = j;
    }

    public final void setMInterceptSlideLeft(boolean z) {
        this.h = z;
    }

    public final void setMInterceptSlideRight(boolean z) {
        this.g = z;
    }

    public final void setMScrollState(int i) {
        this.e = i;
    }

    public final void setMTapListener(View.OnTouchListener onTouchListener) {
        this.j = onTouchListener;
    }

    public final void setScrollListener(InterfaceC1311520k7n interfaceC1311520k7n) {
        this.i = interfaceC1311520k7n;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean canScrollHorizontally(int i) {
        InterfaceC1312040k8d interfaceC1312040k8d;
        if (i > 0) {
            InterfaceC1312040k8d interfaceC1312040k8d2 = this.a;
            if (interfaceC1312040k8d2 != null && interfaceC1312040k8d2.LIZIZ()) {
                return false;
            }
        } else if (i < 0 && (interfaceC1312040k8d = this.a) != null && interfaceC1312040k8d.LIZ()) {
            return false;
        }
        return super.canScrollHorizontally(i);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        View.OnTouchListener onTouchListener;
        int iFindPointerIndex;
        InterfaceC1312040k8d interfaceC1312040k8d;
        InterfaceC1312040k8d interfaceC1312040k8d2;
        InterfaceC1311520k7n interfaceC1311520k7n;
        if (this.b < 0) {
            this.b = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        }
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getActionMasked());
        } else {
            numValueOf = null;
        }
        boolean zOnTouchEvent = true;
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                this.f = motionEvent.getPointerId(0);
                this.c = motionEvent.getX();
                this.d = motionEvent.getY();
                this.h = false;
                this.g = false;
                this.l = SystemClock.elapsedRealtime();
                Worker.postMain(this.f12931m, LivePhotoEditExperiments.DEFAULT);
                View.OnTouchListener onTouchListener2 = this.j;
                if (onTouchListener2 != null) {
                    onTouchListener2.onTouch(this, motionEvent);
                }
            } else if (numValueOf.intValue() == 5) {
                Worker.cancelMain(this.f12931m);
            } else if (numValueOf != null) {
                if (numValueOf.intValue() == 2) {
                    int i = this.f;
                    if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) != -1) {
                        float x = motionEvent.getX(iFindPointerIndex);
                        float y = motionEvent.getY(iFindPointerIndex);
                        float fAbs = Math.abs(this.c - x);
                        float fAbs2 = Math.abs(this.d - y);
                        float f = this.b;
                        if (fAbs > f) {
                            Worker.cancelMain(this.f12931m);
                            if (fAbs > fAbs2 && (interfaceC1311520k7n = this.i) != null) {
                                interfaceC1311520k7n.LIZ();
                            }
                        } else if (fAbs2 > f) {
                            Worker.cancelMain(this.f12931m);
                        }
                        if (x - this.c < -20.0f && (interfaceC1312040k8d2 = this.a) != null && interfaceC1312040k8d2.LIZIZ()) {
                            this.h = true;
                        }
                        if (x - this.c > 20.0f && (interfaceC1312040k8d = this.a) != null && interfaceC1312040k8d.LIZ()) {
                            this.g = true;
                        }
                    }
                    View.OnTouchListener onTouchListener3 = this.j;
                    if (onTouchListener3 != null) {
                        onTouchListener3.onTouch(this, motionEvent);
                    }
                } else if (numValueOf.intValue() == 3 || numValueOf.intValue() == 1) {
                    this.f = -1;
                    Worker.cancelMain(this.f12931m);
                    if (SystemClock.elapsedRealtime() - this.l < 500 && (onTouchListener = this.j) != null) {
                        Intrinsics.checkNotNull(onTouchListener);
                        onTouchListener.onTouch(this, motionEvent);
                    }
                }
            }
        }
        if (!this.h && !this.g) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            this.h = false;
            this.g = false;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ph.w.TeenPhotosViewPager", "com_ss_android_ugc_aweme_teen_commonfeed_photos_widget_TeenPhotosViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0k8a] */
    public TeenPhotosViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = -1;
        this.f = -1;
        this.f12931m = new Runnable() { // from class: X.0k8a
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getLongPressAwemeListener() != null) {
                    ViewParent parent = this.a.getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                    InterfaceC1312030k8c longPressAwemeListener = this.a.getLongPressAwemeListener();
                    if (longPressAwemeListener != null) {
                        TeenPhotosViewPager teenPhotosViewPager = this.a;
                        longPressAwemeListener.LIZ(teenPhotosViewPager.c, teenPhotosViewPager.d);
                    }
                }
            }
        };
        addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0k8b
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                this.a.setMScrollState(i);
            }
        });
    }
}
