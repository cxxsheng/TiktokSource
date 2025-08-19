package com.ss.android.ugc.aweme.feed.ui.seekbar;

import X.C0XNL;
import X.C285520B0x;
import X.InterfaceC285530B0y;
import X.InterfaceC285540B0z;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.highperformanceview.fps.FpsControlFrameLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.utils.ScrollDetector;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class SupportSeekBarFrameLayout extends FpsControlFrameLayout implements InterfaceC285530B0y {
    public static boolean i;
    public InterfaceC285540B0z f;
    public InterfaceC285540B0z g;
    public final ScrollDetector h;

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // X.InterfaceC285530B0y
    public InterfaceC285540B0z getSeekBarTouchDelegate() {
        return this.f;
    }

    @Override // X.InterfaceC285530B0y
    public InterfaceC285540B0z getViewPagerTouchDelegate() {
        return this.g;
    }

    @Override // X.InterfaceC285530B0y
    public void setSeekBarTouchDelegate(InterfaceC285540B0z interfaceC285540B0z) {
        this.f = interfaceC285540B0z;
    }

    @Override // X.InterfaceC285530B0y
    public void setViewPagerTouchDelegate(InterfaceC285540B0z interfaceC285540B0z) {
        this.g = interfaceC285540B0z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportSeekBarFrameLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = new ScrollDetector("SupportSeekBarLayout", getContext(), false, 44);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        SeekBarTouchDelegate seekBarTouchDelegate;
        Intrinsics.checkNotNullParameter(ev, "ev");
        this.h.onTouchEvent(ev);
        if (ev.getActionMasked() == 0) {
            i = false;
        } else if (this.h.LJIIIZ.isScroll()) {
            InterfaceC285540B0z seekBarTouchDelegate2 = getSeekBarTouchDelegate();
            if ((seekBarTouchDelegate2 instanceof SeekBarTouchDelegate) && (seekBarTouchDelegate = (SeekBarTouchDelegate) seekBarTouchDelegate2) != null) {
                seekBarTouchDelegate.LIZ();
            }
            i = true;
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean zOnInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (C285520B0x.LIZ(this, ev)) {
            zOnInterceptTouchEvent = true;
            requestDisallowInterceptTouchEvent(true);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.see.SupportSeekBarFrameLayout", "com_ss_android_ugc_aweme_feed_ui_seekbar_SupportSeekBarFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.highperformanceview.fps.FpsControlFrameLayout, com.bytedance.highperformanceview.hpview.HPFrameLayout, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C285520B0x.LIZIZ(this, event)) {
            zOnTouchEvent = true;
        } else {
            zOnTouchEvent = super.onTouchEvent(event);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.see.SupportSeekBarFrameLayout", "com_ss_android_ugc_aweme_feed_ui_seekbar_SupportSeekBarFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.highperformanceview.fps.FpsControlFrameLayout, android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View child, View target) {
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (target instanceof CustomizedUISeekBar) {
            super.onDescendantInvalidated(child, target);
        } else {
            LJIILJJIL(child, target);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportSeekBarFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = new ScrollDetector("SupportSeekBarLayout", getContext(), false, 44);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportSeekBarFrameLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = new ScrollDetector("SupportSeekBarLayout", getContext(), false, 44);
    }
}
