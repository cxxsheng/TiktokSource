package com.ss.android.ugc.aweme.feed.share.long_click;

import X.C0XNL;
import X.C1254720ieB;
import X.ViewOnTouchListenerC825390WJi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FrameLayoutHoldTouchListener extends FrameLayout {
    public View.OnTouchListener a;

    public final View.OnTouchListener getTouchListener() {
        return this.a;
    }

    public final void setTouchListener(View.OnTouchListener onTouchListener) {
        this.a = onTouchListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FrameLayoutHoldTouchListener(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        View.OnTouchListener viewOnTouchListenerC825390WJi;
        if (onTouchListener != null && C1254720ieB.LIZIZ) {
            viewOnTouchListenerC825390WJi = new ViewOnTouchListenerC825390WJi(onTouchListener);
        } else {
            viewOnTouchListenerC825390WJi = onTouchListener;
        }
        super.setOnTouchListener(viewOnTouchListenerC825390WJi);
        this.a = onTouchListener;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sha.long_click.FrameLayoutHoldTouchListener", "com_ss_android_ugc_aweme_feed_share_long_click_FrameLayoutHoldTouchListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameLayoutHoldTouchListener(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
