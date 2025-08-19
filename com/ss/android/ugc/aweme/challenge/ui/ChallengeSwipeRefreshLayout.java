package com.ss.android.ugc.aweme.challenge.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import defpackage.v2;

/* loaded from: classes14.dex */
public class ChallengeSwipeRefreshLayout extends SwipeRefreshLayout {
    public int P;
    public boolean Q;

    public void setChildScrollY(int i) {
        this.P = i;
    }

    public void setDisableRefresh(boolean z) {
        this.Q = z;
    }

    @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (this.P <= 0 && !this.Q) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } else {
            zOnInterceptTouchEvent = false;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.ChallengeSwipeRefreshLayout", "com_ss_android_ugc_aweme_challenge_ui_ChallengeSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.ChallengeSwipeRefreshLayout", "com_ss_android_ugc_aweme_challenge_ui_ChallengeSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ChallengeSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout, android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        if (this.P <= 0 && !this.Q) {
            super.onNestedScroll(view, i, i2, i3, i4);
        }
    }
}
