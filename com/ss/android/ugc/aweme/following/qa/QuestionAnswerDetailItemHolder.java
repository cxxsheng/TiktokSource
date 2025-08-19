package com.ss.android.ugc.aweme.following.qa;

import X.C1425105bC;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class QuestionAnswerDetailItemHolder extends RecyclerView.ViewHolder {
    public final Context a;
    public final FrameLayout b;
    public final SmartImageView c;
    public final Lazy d;
    public final ImageView e;
    public final DmtTextView f;
    public final DmtTextView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuestionAnswerDetailItemHolder(final Context context) {
        super(new FrameLayout(context) { // from class: X.03vy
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.qa.QuestionAnswerDetailItemHolder$1", "com_ss_android_ugc_aweme_following_qa_QuestionAnswerDetailItemHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.widget.FrameLayout, android.view.View
            public final void onMeasure(int i, int i2) {
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i) * 1.4d), 1073741824));
            }
        });
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) view;
        this.b = frameLayout;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 266));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(frameLayout.getContext(), R.color.__res_0x7f06016b));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        frameLayout.setForeground(new RippleDrawable(colorStateListValueOf, null, gradientDrawable));
        frameLayout.setClickable(true);
        SmartImageView smartImageView = new SmartImageView(frameLayout.getContext());
        smartImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        this.c = smartImageView;
        frameLayout.addView(smartImageView);
        View view2 = new View(frameLayout.getContext());
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        gradientDrawable2.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view2.getContext(), R.color.__res_0x7f060261), 0});
        view2.setBackground(gradientDrawable2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, UnitUtils.dp2px(50.0d));
        layoutParams.gravity = 80;
        frameLayout.addView(view2, layoutParams);
        LinearLayout linearLayout = new LinearLayout(frameLayout.getContext());
        ImageView imageView = new ImageView(frameLayout.getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        this.e = imageView;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(UnitUtils.dp2px(11.0d), UnitUtils.dp2px(11.0d));
        layoutParams2.gravity = 16;
        linearLayout.addView(imageView, layoutParams2);
        DmtTextView dmtTextView = new DmtTextView(frameLayout.getContext());
        dmtTextView.setTextSize(12.0f);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getContext().getResources(), R.color.ConstTextInverse));
        dmtTextView.getPaint().setFakeBoldText(true);
        this.f = dmtTextView;
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 16;
        layoutParams3.leftMargin = UnitUtils.dp2px(3.0d);
        linearLayout.addView(dmtTextView, layoutParams3);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 83;
        layoutParams4.leftMargin = UnitUtils.dp2px(8.0d);
        layoutParams4.bottomMargin = UnitUtils.dp2px(7.5d);
        frameLayout.addView(linearLayout, layoutParams4);
        DmtTextView dmtTextView2 = new DmtTextView(frameLayout.getContext());
        dmtTextView2.setText(R.string.__res_0x7f113257);
        dmtTextView2.setTextSize(10.0f);
        dmtTextView2.getPaint().setFakeBoldText(true);
        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.TextReverse));
        float f = 3;
        dmtTextView2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setCornerRadius(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Context context2 = dmtTextView2.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        gradientDrawable3.setColor(C1425105bC.LIZ(R.color.Primary2, 2, context2));
        dmtTextView2.setBackground(gradientDrawable3);
        this.g = dmtTextView2;
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams5.gravity = 51;
        layoutParams5.leftMargin = UnitUtils.dp2px(8.0d);
        layoutParams5.topMargin = UnitUtils.dp2px(8.0d);
        frameLayout.addView(dmtTextView2, layoutParams5);
    }
}
