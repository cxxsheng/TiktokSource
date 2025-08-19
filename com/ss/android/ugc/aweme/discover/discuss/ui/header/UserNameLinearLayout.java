package com.ss.android.ugc.aweme.discover.discuss.ui.header;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class UserNameLinearLayout extends LinearLayout {
    public View a;
    public View b;
    public View c;

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_user_name);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1_j_res_0x7f0ab7f7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zbp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    public static int LIZ(View view) {
        int i;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int measuredWidth = view.getMeasuredWidth();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            i = marginLayoutParams.rightMargin + marginLayoutParams.leftMargin;
        } else {
            i = 0;
        }
        return measuredWidth + i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.dis5.ui.he.UserNameLinearLayout", "com_ss_android_ugc_aweme_discover_discuss_ui_header_UserNameLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public UserNameLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) != 0) {
            View view = this.c;
            View view2 = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stubView");
                view = null;
            }
            if (view.getMeasuredWidth() == 0) {
                View view3 = this.b;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flagMeView");
                    view3 = null;
                }
                if (view3.getVisibility() == 0) {
                    View view4 = this.b;
                    if (view4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("flagMeView");
                        view4 = null;
                    }
                    view4.measure(0, 0);
                }
                int size = View.MeasureSpec.getSize(i);
                View view5 = this.a;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userNameView");
                    view5 = null;
                }
                int measuredWidth = view5.getMeasuredWidth();
                int paddingLeft = getPaddingLeft() + getPaddingRight();
                View view6 = this.a;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userNameView");
                    view6 = null;
                }
                int iLIZ = paddingLeft + LIZ(view6);
                View view7 = this.b;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flagMeView");
                    view7 = null;
                }
                int iLIZ2 = iLIZ + LIZ(view7);
                View view8 = this.c;
                if (view8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stubView");
                    view8 = null;
                }
                int iLIZ3 = iLIZ2 + LIZ(view8);
                if (iLIZ3 > size) {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth - (iLIZ3 - size), Integer.MIN_VALUE);
                    View view9 = this.a;
                    if (view9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("userNameView");
                        view9 = null;
                    }
                    int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(view9.getMeasuredHeight(), 1073741824);
                    View view10 = this.a;
                    if (view10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("userNameView");
                    } else {
                        view2 = view10;
                    }
                    view2.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
            }
        }
    }
}
