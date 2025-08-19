package com.ss.android.ugc.aweme.closefriends.moment.view;

import X.C0XNL;
import X.C10835045m;
import X.RunnableC10820044x;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class MomentRoundedFrameLayout extends FrameLayout {
    public int a;
    public boolean b;
    public final RunnableC10820044x c;

    public final float getRadius() {
        return this.a;
    }

    public final void setRadius(int i) {
        this.a = i;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        setClipToOutline(true);
        setOutlineProvider(new C10835045m(this.a, measuredWidth, measuredHeight));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.v.MomentRoundedFrameLayout", "com_ss_android_ugc_aweme_closefriends_moment_view_MomentRoundedFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r3 = r5.getAction()
            r2 = 0
            if (r3 == 0) goto L3f
            r1 = 1
            if (r3 == r1) goto L2c
            r0 = 2
            if (r3 == r0) goto L1a
            r0 = 3
            if (r3 == r0) goto L2c
        L15:
            boolean r0 = super.dispatchTouchEvent(r5)
            return r0
        L1a:
            r5.getRawX()
            r5.getRawY()
            boolean r0 = r4.b
            if (r0 == 0) goto L15
            android.view.ViewParent r0 = r4.getParent()
            r0.requestDisallowInterceptTouchEvent(r1)
            goto L15
        L2c:
            boolean r0 = r4.b
            if (r0 == 0) goto L32
            r4.b = r2
        L32:
            X.044x r0 = r4.c
            t.TimonTransmit.android_view_View_removeCallbacks(r4, r0)
            android.view.ViewParent r0 = r4.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            goto L15
        L3f:
            r5.getRawX()
            r5.getRawY()
            r4.b = r2
            X.044x r2 = r4.c
            int r0 = android.view.ViewConfiguration.getLongPressTimeout()
            long r0 = (long) r0
            t.TimonTransmit.android_view_View_postDelayed(r4, r2, r0)
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.moment.view.MomentRoundedFrameLayout.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.044x] */
    public MomentRoundedFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new Runnable() { // from class: X.044x
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
                this.a.b = true;
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040837, R.attr.rounded_radius}, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        setClipToOutline(true);
        setOutlineProvider(new C10835045m(this.a, i, i2));
    }
}
