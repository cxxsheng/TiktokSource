package com.ss.android.ugc.aweme.discover.widget;

import X.C0XNL;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LongPressLayoutForSlidesPhotos extends LongPressLayout {
    public View A;
    public boolean B;

    public final boolean getDispatchTouchEventToTargetView() {
        return this.B;
    }

    public final void LIZIZ() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        View view = this.A;
        if (view != null) {
            view.dispatchTouchEvent(motionEventObtain);
        }
    }

    public final void setDispatchTouchEventToTargetView(boolean z) {
        this.B = z;
    }

    public final void setTouchPassThroughTargetView(View view) {
        this.A = view;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.LongPressLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        View view;
        boolean zPush = SceneContextTracker.push(this, "onTouchEvent", "view");
        if (!isEnabled()) {
            zOnTouchEvent = false;
        } else {
            if (this.B && (view = this.A) != null) {
                view.dispatchTouchEvent(motionEvent);
            }
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.LongPressLayoutForSlidesPhotos", "com_ss_android_ugc_aweme_discover_widget_LongPressLayoutForSlidesPhotos_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            SceneContextTracker.pop(zPush);
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongPressLayoutForSlidesPhotos(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.B = true;
    }
}
