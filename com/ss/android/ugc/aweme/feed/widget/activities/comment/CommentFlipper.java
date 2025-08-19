package com.ss.android.ugc.aweme.feed.widget.activities.comment;

import X.C0XNL;
import X.C915900Zph;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ViewAnimator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class CommentFlipper extends ViewAnimator {
    public final ArrayList<C915900Zph> a;

    public final C915900Zph getHideCommentView() {
        if (this.a.size() < 2) {
            return null;
        }
        return this.a.get(getDisplayedChild() ^ 1);
    }

    public final void LIZ(C915900Zph c915900Zph) {
        if (this.a.size() >= 2) {
            return;
        }
        addView(c915900Zph, this.a.size(), new FrameLayout.LayoutParams(-1, -2));
        this.a.add(c915900Zph);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.act18.com4.CommentFlipper", "com_ss_android_ugc_aweme_feed_widget_activities_comment_CommentFlipper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFlipper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
    }
}
