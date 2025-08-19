package com.ss.android.ugc.aweme.im.service.notification;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.views.RoundShadowLayout;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS432S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PushWithGestureDetectorLayout extends RoundShadowLayout {
    public Function1<? super MotionEvent, Unit> i;
    public Function2<? super MotionEvent, ? super MotionEvent, Boolean> j;
    public final GestureDetector k;

    public final Function2<MotionEvent, MotionEvent, Boolean> getOnFlingCallback() {
        return this.j;
    }

    public final Function1<MotionEvent, Unit> getOnSingleTapUpCallback() {
        return this.i;
    }

    public final void setOnFlingCallback(Function2<? super MotionEvent, ? super MotionEvent, Boolean> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.j = function2;
    }

    public final void setOnSingleTapUpCallback(Function1<? super MotionEvent, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.i = function1;
    }

    @Override // com.ss.android.ugc.aweme.views.RoundShadowLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zPush = SceneContextTracker.push(this, "onTouchEvent", "view");
        GestureDetector gestureDetector = this.k;
        Intrinsics.checkNotNull(motionEvent);
        gestureDetector.onTouchEvent(motionEvent);
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.no.PushWithGestureDetectorLayout", "com_ss_android_ugc_aweme_im_service_notification_PushWithGestureDetectorLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            SceneContextTracker.pop(zPush);
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushWithGestureDetectorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = AFLambdaS377S0000000_19.get$arr$(386);
        this.j = AFLambdaS432S0000000_19.get$arr$(16);
        this.k = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0Vj5
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.getOnSingleTapUpCallback().invoke(e);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null) {
                    return super.onFling(motionEvent, e2, f, f2);
                }
                if (this.a.getOnFlingCallback().invoke(motionEvent, e2).booleanValue()) {
                    return true;
                }
                return super.onFling(motionEvent, e2, f, f2);
            }
        });
    }
}
