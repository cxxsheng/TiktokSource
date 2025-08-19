package com.ss.android.ugc.aweme.profile.ui.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.ui.inflate.ProfileMyViewPreloadExp;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class ProfileCommonTitleBarButton extends ConstraintLayout {
    public final LinearLayout a;
    public final ImageView b;
    public final TextView c;

    public final ImageView getIconView() {
        return this.b;
    }

    public final void D1() {
        LinearLayout linearLayout = this.a;
        if (linearLayout != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            linearLayout.setPadding(ProfileLargeFontModeUtil.LJIJJLI(6), linearLayout.getPaddingTop(), ProfileLargeFontModeUtil.LJIJJLI(6), linearLayout.getPaddingBottom());
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public final void setBtnLayoutBackgroundResource(int i) {
        LinearLayout linearLayout = this.a;
        if (linearLayout != null) {
            linearLayout.setBackgroundResource(i);
        }
    }

    public final void E1(int i) {
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
        if (ProfileLargeFontRefineExp.LIZ()) {
            ProfileLargeFontModeUtil.LIZ.LJI(20, 2, 4, this.b);
        } else {
            ProfileLargeFontModeUtil.LIZ.LIZLLL(20, this.b);
        }
    }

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.v.ProfileCommonTitleBarButton", "com_ss_android_ugc_aweme_profile_ui_view_ProfileCommonTitleBarButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileCommonTitleBarButton(Context context, AttributeSet attributeSet) {
        int iLJIIZILJ;
        View viewLJII;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        if (ProfileMyViewPreloadExp.LIZ() && (context instanceof FragmentActivity) && (viewLJII = PandaViewUtils.LJII((FragmentActivity) context, R.layout.__res_0x7f0d2b54, true)) != null) {
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -1);
            layoutParams.topToTop = 0;
            layoutParams.bottomToBottom = 0;
            layoutParams.startToStart = 0;
            layoutParams.endToEnd = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJII, layoutParams);
            addView(viewLJII);
        } else {
            LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2b54, this);
        }
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pd8);
        this.a = linearLayout;
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_icon);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.alg);
        if (linearLayout != null) {
            if (ProfileLargeFontRefineExp.LIZ()) {
                iLJIIZILJ = ProfileLargeFontModeUtil.LIZ.LIZIZ(32, 2, 4);
            } else {
                ProfileLargeFontModeUtil.LIZ.getClass();
                iLJIIZILJ = ProfileLargeFontModeUtil.LJIIZILJ(32);
            }
            LayoutParamExtensionsKt.LIZLLL(linearLayout, iLJIIZILJ);
        }
    }

    public static void H1(ProfileCommonTitleBarButton profileCommonTitleBarButton, String str) {
        int iLJIIZILJ;
        LinearLayout linearLayout = profileCommonTitleBarButton.a;
        if (linearLayout != null) {
            float f = 10;
            linearLayout.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), linearLayout.getPaddingTop(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), linearLayout.getPaddingBottom());
        }
        TextView textView = profileCommonTitleBarButton.c;
        if (textView != null) {
            textView.setVisibility(0);
        }
        if (UIUtils.px2dip(profileCommonTitleBarButton.getContext(), UIUtils.getScreenWidth(profileCommonTitleBarButton.getContext())) < 360.0f) {
            TextView textView2 = profileCommonTitleBarButton.c;
            if (textView2 != null) {
                textView2.setText(str);
                return;
            }
            return;
        }
        if (ProfileLargeFontRefineExp.LIZ()) {
            iLJIIZILJ = ProfileLargeFontModeUtil.LIZ.LIZIZ(13, 2, 3);
        } else {
            ProfileLargeFontModeUtil.LIZ.getClass();
            iLJIIZILJ = ProfileLargeFontModeUtil.LJIIZILJ(14);
        }
        TextView textView3 = profileCommonTitleBarButton.c;
        if (textView3 != null) {
            textView3.setTextSize(0, iLJIIZILJ);
        }
        TextView textView4 = profileCommonTitleBarButton.c;
        if (textView4 == null) {
            return;
        }
        textView4.setText(str);
    }
}
