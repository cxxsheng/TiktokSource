package com.ss.android.ugc.aweme.familiar.innerview;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StackLayout extends ViewGroup {
    public final float a;
    public final int b;
    public final int c;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.inn4.StackLayout", "com_ss_android_ugc_aweme_familiar_innerview_StackLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = 1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04061e, R.attr.__res_0x7f040977, R.attr.__res_0x7f040cdd});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            float f = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
            this.a = f;
            this.a = Math.min(Math.max(0.0f, f), 1.0f);
            this.b = typedArrayObtainStyledAttributes.getInt(0, 1);
            this.c = typedArrayObtainStyledAttributes.getInt(1, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        measureChildren(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        int childCount = getChildCount();
        int i3 = 0;
        int i4 = 0;
        int iMax = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i5);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                int measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                i3 += measuredWidth - ((int) (this.a * i4));
                iMax = Math.max(iMax, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight());
                i4 = measuredWidth;
            }
        }
        if (mode == Integer.MIN_VALUE) {
            size = getPaddingRight() + i3 + getPaddingLeft();
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = getPaddingBottom() + iMax + getPaddingTop();
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft;
        int paddingTop;
        int measuredHeight;
        int paddingTop2;
        int i5 = this.c;
        if (i5 == 0 || i5 != 1) {
            paddingLeft = getPaddingLeft();
        } else {
            paddingLeft = getMeasuredWidth() - getPaddingRight();
        }
        int measuredHeight2 = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i6);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                int i7 = this.b;
                if (i7 != 0) {
                    if (i7 != 1) {
                        if (i7 != 2) {
                            paddingTop = getPaddingTop();
                        } else {
                            measuredHeight = measuredHeight2 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                            paddingTop2 = getPaddingTop();
                        }
                    } else {
                        measuredHeight = (measuredHeight2 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight()) / 2;
                        paddingTop2 = getPaddingTop();
                    }
                    paddingTop = measuredHeight + paddingTop2;
                } else {
                    paddingTop = getPaddingTop();
                }
                int measuredHeight3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() + paddingTop;
                int i8 = this.c;
                if (i8 != 0) {
                    if (i8 != 1) {
                        paddingLeft = 0;
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(paddingLeft - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth(), paddingTop, paddingLeft, measuredHeight3);
                        paddingLeft -= (int) (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() * (1 - this.a));
                    }
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(paddingLeft, paddingTop, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + paddingLeft, measuredHeight3);
                    paddingLeft += (int) (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() * (1 - this.a));
                }
            }
        }
    }
}
