package com.ss.android.ugc.aweme.feed.ui;

import X.C0XNL;
import X.C173800er;
import X.ChoreographerFrameCallbackC1323090kQS;
import android.content.Context;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.ui.LayoutCheckRefreshLayout;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import defpackage.v2;

/* loaded from: classes22.dex */
public final class LayoutCheckRefreshLayout extends FeedSwipeRefreshLayout {
    public boolean b1;
    public boolean g1;
    public final ChoreographerFrameCallbackC1323090kQS p1;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z = C173800er.LIZ;
        if (C173800er.LIZ) {
            Choreographer.getInstance().postFrameCallback(this.p1);
        }
    }

    @Override // com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        boolean z = C173800er.LIZ;
        if (C173800er.LIZ) {
            Choreographer.getInstance().removeFrameCallback(this.p1);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0kQS] */
    public LayoutCheckRefreshLayout(Context context) {
        super(context, null);
        this.p1 = new Choreographer.FrameCallback() { // from class: X.0kQS
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                LayoutCheckRefreshLayout layoutCheckRefreshLayout = this.a;
                if (layoutCheckRefreshLayout.b1 && !layoutCheckRefreshLayout.g1) {
                    C2234671CRq.LIZ(layoutCheckRefreshLayout);
                }
                LayoutCheckRefreshLayout layoutCheckRefreshLayout2 = this.a;
                layoutCheckRefreshLayout2.b1 = layoutCheckRefreshLayout2.isLayoutRequested();
                this.a.g1 = false;
                Choreographer.getInstance().postFrameCallback(this);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout, com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.LayoutCheckRefreshLayout", "com_ss_android_ugc_aweme_feed_ui_LayoutCheckRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.g1 = true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0kQS] */
    public LayoutCheckRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p1 = new Choreographer.FrameCallback() { // from class: X.0kQS
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                LayoutCheckRefreshLayout layoutCheckRefreshLayout = this.a;
                if (layoutCheckRefreshLayout.b1 && !layoutCheckRefreshLayout.g1) {
                    C2234671CRq.LIZ(layoutCheckRefreshLayout);
                }
                LayoutCheckRefreshLayout layoutCheckRefreshLayout2 = this.a;
                layoutCheckRefreshLayout2.b1 = layoutCheckRefreshLayout2.isLayoutRequested();
                this.a.g1 = false;
                Choreographer.getInstance().postFrameCallback(this);
            }
        };
    }
}
