package com.ss.android.ugc.aweme.sharer.panelmodel.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class WrapSizeLinearLayout extends LinearLayout {
    public int a;
    public int b;
    public int c;
    public int d;

    public final int getMaxHeight() {
        return this.d;
    }

    public final int getMaxWidth() {
        return this.b;
    }

    public final int getMinHeight() {
        return this.c;
    }

    public final int getMinWidth() {
        return this.a;
    }

    public final void setMaxHeight(int i) {
        this.d = i;
        requestLayout();
        invalidate();
    }

    public final void setMaxWidth(int i) {
        this.b = i;
        requestLayout();
        invalidate();
    }

    public final void setMinHeight(int i) {
        this.c = i;
        requestLayout();
        invalidate();
    }

    public final void setMinWidth(int i) {
        this.a = i;
        requestLayout();
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha10.panelmodel.v.WrapSizeLinearLayout", "com_ss_android_ugc_aweme_sharer_panelmodel_view_WrapSizeLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrapSizeLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0408e7, R.attr.__res_0x7f0408f4, R.attr.__res_0x7f040914, R.attr.__res_0x7f040916});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setMinWidth((int) typedArrayObtainStyledAttributes.getDimension(3, 0.0f));
        setMaxWidth((int) typedArrayObtainStyledAttributes.getDimension(1, 0.0f));
        setMinHeight((int) typedArrayObtainStyledAttributes.getDimension(2, 0.0f));
        setMaxHeight((int) typedArrayObtainStyledAttributes.getDimension(0, 0.0f));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r5, int r6) {
        /*
            r4 = this;
            int r1 = r4.b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            if (r1 <= 0) goto L18
            int r0 = android.view.View.MeasureSpec.getSize(r5)
            if (r0 <= r1) goto L18
            int r0 = android.view.View.MeasureSpec.getMode(r5)
            if (r0 != r2) goto L64
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r2)
        L18:
            int r1 = r4.d
            if (r1 <= 0) goto L2c
            int r0 = android.view.View.MeasureSpec.getSize(r6)
            if (r0 <= r1) goto L2c
            int r0 = android.view.View.MeasureSpec.getMode(r6)
            if (r0 != r2) goto L5f
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r2)
        L2c:
            super.onMeasure(r5, r6)
            int r0 = android.view.View.MeasureSpec.getMode(r5)
            if (r0 == r3) goto L5d
            int r1 = r4.getMeasuredWidth()
            int r0 = r4.a
            if (r1 >= r0) goto L5d
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
        L41:
            int r0 = android.view.View.MeasureSpec.getMode(r6)
            if (r0 == r3) goto L5b
            int r1 = r4.getMeasuredHeight()
            int r0 = r4.c
            if (r1 >= r0) goto L5b
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
        L53:
            if (r5 != r2) goto L57
            if (r6 == r0) goto L5a
        L57:
            super.onMeasure(r2, r0)
        L5a:
            return
        L5b:
            r0 = r6
            goto L53
        L5d:
            r2 = r5
            goto L41
        L5f:
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r3)
            goto L2c
        L64:
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r3)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sharer.panelmodel.view.WrapSizeLinearLayout.onMeasure(int, int):void");
    }
}
