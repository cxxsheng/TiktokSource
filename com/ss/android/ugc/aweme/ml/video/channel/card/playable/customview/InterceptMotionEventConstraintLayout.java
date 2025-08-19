package com.ss.android.ugc.aweme.ml.video.channel.card.playable.customview;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewGroupKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class InterceptMotionEventConstraintLayout extends ConstraintLayout {
    public Function1<? super MotionEvent, Unit> a;
    public Function0<Unit> b;
    public MotionEvent c;
    public long d;
    public boolean e;

    public InterceptMotionEventConstraintLayout() {
        throw null;
    }

    public final boolean getInterceptEvent() {
        return this.e;
    }

    public final void setInterceptEvent(boolean z) {
        this.e = z;
    }

    public final void setContainerClickListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
    }

    public final void setMotionEventAwareListener(Function1<? super MotionEvent, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Function1<? super MotionEvent, Unit> function1 = this.a;
        if (function1 != null) {
            function1.invoke(ev);
        }
        if (ev.getAction() == 0) {
            this.e = false;
        }
        if (this.e) {
            for (View view : ViewGroupKt.getChildren(this)) {
                MotionEvent motionEventObtain = MotionEvent.obtain(ev);
                motionEventObtain.setAction(3);
                view.dispatchTouchEvent(motionEventObtain);
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (this.e) {
            zOnInterceptTouchEvent = true;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.car.pla5.cus12.InterceptMotionEventConstraintLayout", "com_ss_android_ugc_aweme_ml_video_channel_card_playable_customview_InterceptMotionEventConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            r5 = 1
            if (r7 == 0) goto L78
            android.view.TouchDelegate r0 = r6.getTouchDelegate()
            if (r0 == 0) goto L1a
            boolean r0 = r0.onTouchEvent(r7)
            if (r0 != r5) goto L1a
        Lf:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            if (r0 == 0) goto La6
            boolean r5 = r0.booleanValue()
            goto L82
        L1a:
            int r0 = r7.getAction()
            if (r0 != 0) goto L2e
            android.view.MotionEvent r0 = android.view.MotionEvent.obtain(r7)
            r6.c = r0
            long r0 = java.lang.System.currentTimeMillis()
            r6.d = r0
            if (r7 == 0) goto L78
        L2e:
            int r0 = r7.getAction()
            if (r0 != r5) goto L78
            android.view.MotionEvent r0 = r6.c
            r2 = 0
            if (r0 == 0) goto L80
            float r0 = r0.getRawX()
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
        L41:
            float r0 = r7.getRawX()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L78
            android.view.MotionEvent r0 = r6.c
            if (r0 == 0) goto L57
            float r0 = r0.getRawY()
            java.lang.Float r2 = java.lang.Float.valueOf(r0)
        L57:
            float r0 = r7.getRawY()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L78
            long r3 = java.lang.System.currentTimeMillis()
            long r0 = r6.d
            long r3 = r3 - r0
            int r0 = android.view.ViewConfiguration.getLongPressTimeout()
            long r1 = (long) r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L78
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r6.b
            if (r0 == 0) goto L78
            r0.invoke()
        L78:
            boolean r0 = com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelGestureOpt.LIZ()
            if (r0 == 0) goto Lf
            r5 = 0
            goto Lf
        L80:
            r1 = r2
            goto L41
        L82:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L99
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L99
            if (r0 == 0) goto La5
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L99
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L99
            if (r0 == 0) goto La5
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L99
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L99
            return r5
        L99:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ml.vi.cha1.car.pla5.cus12.InterceptMotionEventConstraintLayout"
            java.lang.String r0 = "com_ss_android_ugc_aweme_ml_video_channel_card_playable_customview_InterceptMotionEventConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        La5:
            return r5
        La6:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.card.playable.customview.InterceptMotionEventConstraintLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InterceptMotionEventConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
