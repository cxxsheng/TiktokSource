package com.ss.android.ugc.aweme.im.widget;

import X.C0XNL;
import X.RunnableC1356005Ch;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.im.widget.InterceptLongClickRoundedFrameLayout;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class InterceptLongClickRoundedFrameLayout extends RoundedFrameLayout {
    public boolean c;
    public boolean d;
    public final RunnableC1356005Ch e;

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action != 0) {
            if (action == 1 || action == 3 || action == 4) {
                this.d = true;
                if (this.c) {
                    return true;
                }
            }
        } else {
            this.d = false;
            this.c = false;
            TimonTransmit.android_view_View_postDelayed(this, this.e, 600L);
        }
        return super.dispatchTouchEvent(event);
    }

    @Override // com.ss.android.ugc.aweme.views.RoundedFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.w.InterceptLongClickRoundedFrameLayout", "com_ss_android_ugc_aweme_im_widget_InterceptLongClickRoundedFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.05Ch] */
    public InterceptLongClickRoundedFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new Runnable() { // from class: X.05Ch
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterceptLongClickRoundedFrameLayout interceptLongClickRoundedFrameLayout = this.a;
                interceptLongClickRoundedFrameLayout.c = true;
                if (interceptLongClickRoundedFrameLayout.d) {
                    return;
                }
                Activity activity = ViewUtils.getActivity(interceptLongClickRoundedFrameLayout.getContext());
                final InterceptLongClickRoundedFrameLayout interceptLongClickRoundedFrameLayout2 = this.a;
                TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.05Ci
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        interceptLongClickRoundedFrameLayout2.performLongClick();
                    }
                });
            }
        };
    }
}
