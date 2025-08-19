package com.ss.android.ugc.aweme.commentfeed;

import X.C0BE3;
import X.C0O9C;
import X.C0XNL;
import X.C1036530cyG;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class GestureListenerFrameLayout extends FrameLayout implements C0O9C {
    public float a;
    public CommentFeedFragment b;

    @Override // X.C0O9C
    public final boolean LJIILIIL(int i) {
        return true;
    }

    public final void setCommentFeedFragemnt(CommentFeedFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = fragment;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com49.GestureListenerFrameLayout", "com_ss_android_ugc_aweme_commentfeed_GestureListenerFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        C1036530cyG c1036530cyGLIZ;
        C1036530cyG c1036530cyGLIZ2;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                this.a = motionEvent.getY();
            } else if (numValueOf.intValue() == 1) {
                if (this.a - motionEvent.getY() > ViewConfiguration.get(getContext()).getScaledTouchSlop() && (c1036530cyGLIZ2 = C0BE3.LIZ(this.b)) != null) {
                    c1036530cyGLIZ2.i = true;
                }
            } else if (numValueOf.intValue() == 3 && (c1036530cyGLIZ = C0BE3.LIZ(this.b)) != null) {
                c1036530cyGLIZ.i = false;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com49.GestureListenerFrameLayout", "com_ss_android_ugc_aweme_commentfeed_GestureListenerFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureListenerFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
