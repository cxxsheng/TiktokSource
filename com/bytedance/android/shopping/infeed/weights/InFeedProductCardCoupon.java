package com.bytedance.android.shopping.infeed.weights;

import X.C0BPH;
import X.C0XNL;
import X.C1896680zLb;
import X.C2235808if;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class InFeedProductCardCoupon extends LinearLayout {
    public C0BPH<C2235808if> a;
    public C1896680zLb b;
    public final Lazy c;
    public boolean d;

    public final C0BPH<C2235808if> getCouponRecycler() {
        return this.a;
    }

    private final Gson getGson() {
        return (Gson) this.c.getValue();
    }

    public final void setCouponRecycler(C0BPH<C2235808if> c0bph) {
        this.a = c0bph;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf8.wei.inf73", "com_bytedance_android_shopping_infeed_weights_InFeedProductCardCoupon_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InFeedProductCardCoupon(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(80));
        setOrientation(0);
        setGravity(16);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0071 A[PHI: r1
      0x0071: PHI (r1v3 int) = (r1v2 int), (r1v7 int) binds: [B:31:0x006a, B:19:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r13, int r14) {
        /*
            r12 = this;
            super.onMeasure(r13, r14)
            int r6 = android.view.View.MeasureSpec.getSize(r13)
            int r7 = android.view.View.MeasureSpec.getSize(r14)
            java.util.List r0 = com.bytedance.commerce.base.view.ViewKt.getChildren(r12)
            java.util.Iterator r11 = r0.iterator()
            r5 = 0
            r4 = 0
            r10 = 0
            r3 = 0
        L17:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L86
            java.lang.Object r2 = r11.next()
            int r9 = r10 + 1
            if (r10 >= 0) goto L28
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L28:
            android.view.View r2 = (android.view.View) r2
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r5)
            boolean r0 = r12.d
            if (r0 == 0) goto L75
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
        L36:
            r2.measure(r8, r0)
            android.view.ViewGroup$LayoutParams r8 = r2.getLayoutParams()
            boolean r0 = r8 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto L73
            android.view.ViewGroup$MarginLayoutParams r8 = (android.view.ViewGroup.MarginLayoutParams) r8
        L43:
            if (r10 != 0) goto L61
            int r1 = r2.getMeasuredWidth()
            if (r8 == 0) goto L5f
            int r0 = r8.leftMargin
        L4d:
            int r1 = r1 + r0
            if (r8 == 0) goto L71
            int r0 = r8.rightMargin
        L52:
            int r1 = r1 + r0
            int r3 = r3 + r1
            if (r3 <= r6) goto L5d
            r0 = 8
            r2.setVisibility(r0)
        L5b:
            r10 = r9
            goto L17
        L5d:
            r4 = r3
            goto L5b
        L5f:
            r0 = 0
            goto L4d
        L61:
            int r1 = r2.getMeasuredWidth()
            if (r8 == 0) goto L6f
            int r0 = r8.leftMargin
        L69:
            int r1 = r1 + r0
            if (r8 == 0) goto L71
            int r0 = r8.rightMargin
            goto L52
        L6f:
            r0 = 0
            goto L69
        L71:
            r0 = 0
            goto L52
        L73:
            r8 = 0
            goto L43
        L75:
            r0 = 16
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = X.C357840Dtj.LIZIZ(r0)
            r0 = 1073741824(0x40000000, float:2.0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            goto L36
        L86:
            int r0 = r12.getMeasuredHeight()
            r12.setMeasuredDimension(r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.infeed.weights.InFeedProductCardCoupon.onMeasure(int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(androidx.lifecycle.LifecycleOwner r21, java.util.List<X.C2237308iu> r22) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.infeed.weights.InFeedProductCardCoupon.LIZ(androidx.lifecycle.LifecycleOwner, java.util.List):void");
    }
}
