package com.ss.android.ugc.aweme.im.widget;

import X.C0XNL;
import X.RunnableC829860WaD;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.im.widget.EnterpriseRoundFrameLayout;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class EnterpriseRoundFrameLayout extends RoundedFrameLayout {
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final RunnableC829860WaD g;

    public final boolean getEnableLongClickCheck() {
        return this.d;
    }

    public final void setEnableLongClickCheck(boolean z) {
        this.d = z;
    }

    public final void setInterceptTouch(boolean z) {
        this.c = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.d) {
            int action = event.getAction();
            if (action != 0) {
                if (action == 1 || action == 3 || action == 4) {
                    this.f = true;
                    if (this.e) {
                        return true;
                    }
                }
            } else {
                this.f = false;
                this.e = false;
                TimonTransmit.android_view_View_postDelayed(this, this.g, 600L);
            }
        }
        return super.dispatchTouchEvent(event);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(this.c);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.w.EnterpriseRoundFrameLayout", "com_ss_android_ugc_aweme_im_widget_EnterpriseRoundFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.w.EnterpriseRoundFrameLayout", "com_ss_android_ugc_aweme_im_widget_EnterpriseRoundFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0WaD] */
    public EnterpriseRoundFrameLayout(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = new Runnable() { // from class: X.0WaD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EnterpriseRoundFrameLayout enterpriseRoundFrameLayout = this.a;
                enterpriseRoundFrameLayout.e = true;
                if (enterpriseRoundFrameLayout.f) {
                    return;
                }
                Activity activity = ViewUtils.getActivity(context);
                final EnterpriseRoundFrameLayout enterpriseRoundFrameLayout2 = this.a;
                TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0WaE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        enterpriseRoundFrameLayout2.performLongClick();
                    }
                });
            }
        };
    }
}
