package com.ss.android.ugc.aweme.profile.ui.widget;

import X.C0XNL;
import X.C10TZ;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNestedScrollOptExp;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class UnderCoverContainerDelegateView extends FrameLayout {
    public ViewGroup a;
    public boolean b;
    public C10TZ c;

    public final C10TZ getPandaZoo() {
        return this.c;
    }

    public final void setOnlyEnable(boolean z) {
        this.b = z;
    }

    public final void setPandaZoo(C10TZ c10tz) {
        this.c = c10tz;
    }

    public final void setDelegateView(ViewGroup view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
    }

    public final void setEnable(boolean z) {
        this.b = z;
        if (z) {
            ViewGroup viewGroup = this.a;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.a;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!this.b) {
            return super.dispatchTouchEvent(ev);
        }
        if (ev.getAction() == 2 && this.a != null && ProfileNestedScrollOptExp.LIZ()) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            return viewGroup.dispatchTouchEvent(ev);
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        ViewGroup viewGroup;
        boolean zOnInterceptTouchEvent;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInterceptTouchEventev ");
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" enable = ");
        sb.append(this.b);
        StringBuilderCache.release(sb);
        if (this.b && (viewGroup = this.a) != null) {
            zOnInterceptTouchEvent = viewGroup.onInterceptTouchEvent(motionEvent);
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.w.UnderCoverContainerDelegateView", "com_ss_android_ugc_aweme_profile_ui_widget_UnderCoverContainerDelegateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        ViewGroup viewGroup;
        boolean zOnTouchEvent;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTouchEventev ");
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" enable = ");
        sb.append(this.b);
        StringBuilderCache.release(sb);
        if (this.b && (viewGroup = this.a) != null) {
            zOnTouchEvent = viewGroup.onTouchEvent(motionEvent);
        } else {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.w.UnderCoverContainerDelegateView", "com_ss_android_ugc_aweme_profile_ui_widget_UnderCoverContainerDelegateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnderCoverContainerDelegateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = true;
    }
}
