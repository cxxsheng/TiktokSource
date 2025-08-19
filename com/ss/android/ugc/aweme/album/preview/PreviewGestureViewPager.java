package com.ss.android.ugc.aweme.album.preview;

import X.C04AB;
import X.C04DX;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PreviewGestureViewPager extends ViewPager {
    public float a;
    public C04DX b;
    public final float c;
    public boolean d;

    public final boolean getCanScroll() {
        return this.d;
    }

    public final void setCanScroll(boolean z) {
        this.d = z;
    }

    public final void setGestureCallback(C04DX callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.b = callback;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        boolean zDispatchTouchEvent = false;
        if (ev.getAction() == 0) {
            this.a = ev.getX();
        }
        try {
            zDispatchTouchEvent = super.dispatchTouchEvent(ev);
            return zDispatchTouchEvent;
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.pre2.pre71", "dis2toe", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            return zDispatchTouchEvent;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.d && super.onInterceptTouchEvent(motionEvent)) {
            z = true;
        } else {
            z = false;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.pre2.pre71", "com_ss_android_ugc_aweme_album_preview_PreviewGestureViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x;
        Integer numValueOf;
        int count;
        C04DX c04dx;
        if (motionEvent != null) {
            x = motionEvent.getX();
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            x = 0.0f;
            numValueOf = null;
        }
        boolean zOnTouchEvent = false;
        if (numValueOf != null) {
            if (numValueOf.intValue() == 2) {
                if (this.a == -1.0f) {
                    this.a = x;
                }
            } else if (numValueOf.intValue() == 1) {
                PagerAdapter adapter = getAdapter();
                if (adapter != null) {
                    count = adapter.getCount();
                } else {
                    count = 0;
                }
                if (getCurrentItem() == 0 && x - this.a > this.c) {
                    C04DX c04dx2 = this.b;
                    if (c04dx2 != null) {
                        c04dx2.LIZ(true);
                    }
                } else if (getCurrentItem() == count - 1 && this.a - x > this.c && (c04dx = this.b) != null) {
                    c04dx.LIZ(false);
                }
            }
        }
        try {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.pre2.pre71", "com_ss_android_ugc_aweme_album_preview_PreviewGestureViewPager__onTouchEvent$___twin___", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.al.pre2.pre71", "com_ss_android_ugc_aweme_album_preview_PreviewGestureViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewGestureViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = -1.0f;
        this.d = true;
        this.c = C04AB.LIZ(context, 10.0f);
    }
}
