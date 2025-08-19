package com.ss.android.ugc.aweme.account.business.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AccountConstraintLayout extends ConstraintLayout {
    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.ui.AccountConstraintLayout", "com_ss_android_ugc_aweme_account_business_ui_AccountConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AccountConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040443, R.attr.__res_0x7f040444, R.attr.__res_0x7f040445, R.attr.__res_0x7f040446, R.attr.__res_0x7f0404a6, R.attr.roundedCornerRadius}, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimension = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(1, dimension);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(3, dimension);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(0, dimension);
        float dimension5 = typedArrayObtainStyledAttributes.getDimension(2, dimension);
        float[] fArr = {dimension2, dimension2, dimension3, dimension3, dimension5, dimension5, dimension4, dimension4};
        int color = typedArrayObtainStyledAttributes.getColor(4, 0);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{color, color});
        gradientDrawable.setCornerRadii(fArr);
        setBackground(gradientDrawable);
        typedArrayObtainStyledAttributes.recycle();
    }
}
