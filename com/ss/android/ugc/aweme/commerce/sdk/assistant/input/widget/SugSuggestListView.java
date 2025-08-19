package com.ss.android.ugc.aweme.commerce.sdk.assistant.input.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class SugSuggestListView extends ViewGroup {
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    public final int getVisibleViewCount() {
        int childCount = getChildCount();
        int i = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.inp.w.SugSuggestListView", "com_ss_android_ugc_aweme_commerce_sdk_assistant_input_widget_SugSuggestListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SugSuggestListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r14, int r15) {
        /*
            r13 = this;
            r8 = 0
            int r7 = android.view.ViewGroup.getDefaultSize(r8, r14)
            int r6 = android.view.ViewGroup.getDefaultSize(r8, r15)
            r0 = 6
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = X.C047S.LIZ(r0)
            int r5 = r6 - r0
            int r4 = r13.getChildCount()
            r3 = 0
            r2 = 0
            r12 = 1
        L1b:
            if (r3 >= r4) goto L78
            android.view.View r10 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r13, r3)
            if (r10 == 0) goto L57
            boolean r0 = r10 instanceof X.C0BJY
            r9 = 8
            if (r0 == 0) goto L6e
            r1 = r10
            X.0BJY r1 = (X.C0BJY) r1
            X.1Dq9 r0 = r1.c
            if (r0 == 0) goto L6e
            if (r12 == 0) goto L64
            r13.measureChild(r10, r14, r15)
            android.view.ViewGroup$LayoutParams r11 = r1.getLayoutParams()
            java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11, r0)
            android.view.ViewGroup$MarginLayoutParams r11 = (android.view.ViewGroup.MarginLayoutParams) r11
            int r10 = r1.getMeasuredHeight()
            int r0 = r11.topMargin
            int r10 = r10 + r0
            int r0 = r11.bottomMargin
            int r10 = r10 + r0
            int r2 = r2 + r10
            if (r2 <= r5) goto L5a
            int r0 = r1.getVisibility()
            if (r0 != 0) goto L56
            r1.setVisibility(r9)
        L56:
            r12 = 0
        L57:
            int r3 = r3 + 1
            goto L1b
        L5a:
            int r0 = r1.getVisibility()
            if (r0 == 0) goto L57
            r1.setVisibility(r8)
            goto L57
        L64:
            int r0 = r1.getVisibility()
            if (r0 != 0) goto L57
            r1.setVisibility(r9)
            goto L57
        L6e:
            int r0 = r10.getVisibility()
            if (r0 != 0) goto L57
            r10.setVisibility(r9)
            goto L57
        L78:
            r13.setMeasuredDimension(r7, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.assistant.input.widget.SugSuggestListView.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight = getMeasuredHeight();
        int childCount = getChildCount();
        int measuredHeight2 = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i5);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 0) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int i6 = measuredHeight - measuredHeight2;
                measuredHeight2 += viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(getPaddingStart(), (measuredHeight - measuredHeight2) + marginLayoutParams.topMargin, getPaddingStart() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth(), i6 - marginLayoutParams.bottomMargin);
            }
        }
    }
}
