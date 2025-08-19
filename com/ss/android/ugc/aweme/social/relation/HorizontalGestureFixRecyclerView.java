package com.ss.android.ugc.aweme.social.relation;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class HorizontalGestureFixRecyclerView extends RecyclerView {
    public final FixHorizontalTouchDelegate a;

    public /* synthetic */ HorizontalGestureFixRecyclerView(Context context) {
        this(context, null, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.rel1.HorizontalGestureFixRecyclerView", "com_ss_android_ugc_aweme_social_relation_HorizontalGestureFixRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        if (r0 != 3) goto L14;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r11) {
        /*
            r10 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.ss.android.ugc.aweme.social.relation.FixHorizontalTouchDelegate r5 = r10.a
            kotlin.jvm.internal.ALambdaS531S0200000_6 r1 = new kotlin.jvm.internal.ALambdaS531S0200000_6
            r0 = 62
            r1.<init>(r10, r11, r0)
            r5.getClass()
            android.view.View r0 = r5.LIZ
            r4 = 0
            if (r0 == 0) goto L42
            int r0 = r11.getAction()
            r2 = 3
            r3 = 2
            if (r0 != r3) goto La3
            int r0 = r5.LIZLLL
            if (r0 != r2) goto La3
            r9 = 0
        L23:
            float r7 = r11.getRawX()
            float r6 = r11.getRawY()
            int r0 = r11.getAction()
            r8 = 1
            if (r0 == 0) goto L99
            if (r0 == r8) goto L83
            if (r0 == r3) goto L43
            if (r0 == r2) goto L83
        L38:
            r1 = 0
        L39:
            int r0 = r5.LIZLLL
            if (r0 == r3) goto L41
            if (r1 != 0) goto L41
            if (r9 == 0) goto L42
        L41:
            r4 = 1
        L42:
            return r4
        L43:
            android.graphics.PointF r1 = r5.LJ
            float r0 = r1.x
            float r7 = r7 - r0
            float r0 = r1.y
            float r6 = r6 - r0
            int r0 = r5.LIZLLL
            if (r0 != r8) goto L38
            float r1 = java.lang.Math.abs(r7)
            int r0 = r5.LIZIZ
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L65
            float r1 = java.lang.Math.abs(r6)
            int r0 = r5.LIZIZ
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L38
        L65:
            float r1 = java.lang.Math.abs(r7)
            float r0 = r5.LIZJ
            float r1 = r1 * r0
            float r0 = java.lang.Math.abs(r6)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L80
            r5.LIZLLL = r3
            kotlin.jvm.functions.Function2<? super android.view.View, ? super java.lang.Boolean, kotlin.Unit> r2 = r5.LJFF
            android.view.View r1 = r5.LIZ
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.invoke(r1, r0)
            goto L38
        L80:
            r5.LIZLLL = r2
            goto L38
        L83:
            android.graphics.PointF r1 = r5.LJ
            r0 = 0
            r1.set(r0, r0)
            int r0 = r5.LIZLLL
            if (r0 != r3) goto L96
            kotlin.jvm.functions.Function2<? super android.view.View, ? super java.lang.Boolean, kotlin.Unit> r2 = r5.LJFF
            android.view.View r1 = r5.LIZ
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.invoke(r1, r0)
        L96:
            r5.LIZLLL = r4
            goto La1
        L99:
            android.graphics.PointF r0 = r5.LJ
            r0.x = r7
            r0.y = r6
            r5.LIZLLL = r8
        La1:
            r1 = 1
            goto L39
        La3:
            java.lang.Object r0 = r1.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r9 = r0.booleanValue()
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.relation.HorizontalGestureFixRecyclerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalGestureFixRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new FixHorizontalTouchDelegate(this);
    }
}
