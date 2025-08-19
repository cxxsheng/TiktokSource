package com.ss.android.ugc.aweme.teen.commonfeed.flashmob;

import X.C1295300jhd;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.views.RoundedFrameLayout;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class FlashMobDetailItemHolder extends RecyclerView.ViewHolder {
    public final Context a;
    public boolean b;
    public final RoundedFrameLayout c;
    public final SmartImageView d;
    public final Lazy e;
    public final SmartImageView f;
    public final Lazy g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashMobDetailItemHolder(final Context context) {
        double d;
        double d2;
        double d3;
        super(new RoundedFrameLayout(context) { // from class: X.05LH
            @Override // com.ss.android.ugc.aweme.views.RoundedFrameLayout, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.fla1.FlashMobDetailItemHolder$1", "com_ss_android_ugc_aweme_teen_commonfeed_flashmob_FlashMobDetailItemHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.widget.FrameLayout, android.view.View
            public final void onMeasure(int i, int i2) {
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i) * 1.33d), 1073741824));
            }
        });
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.aweme.views.RoundedFrameLayout");
        RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) view;
        this.c = roundedFrameLayout;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 419));
        this.e = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 418));
        this.g = lazy2;
        if (C1295300jhd.LIZ()) {
            d = 44.0d;
        } else {
            d = 27.0d;
        }
        int iDp2px = UnitUtils.dp2px(d);
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(roundedFrameLayout.getContext(), R.color.__res_0x7f06016b));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        roundedFrameLayout.setForeground(new RippleDrawable(colorStateListValueOf, null, gradientDrawable));
        roundedFrameLayout.setClickable(true);
        SmartImageView smartImageView = new SmartImageView(roundedFrameLayout.getContext());
        smartImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        smartImageView.setPlaceholderImage((Drawable) lazy.getValue());
        this.d = smartImageView;
        roundedFrameLayout.addView(smartImageView);
        View view2 = new View(roundedFrameLayout.getContext());
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        gradientDrawable2.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view2.getContext(), R.color.__res_0x7f060261), 0});
        view2.setBackground(gradientDrawable2);
        if (C1295300jhd.LIZ()) {
            d2 = 70.0d;
        } else {
            d2 = 50.0d;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, UnitUtils.dp2px(d2));
        layoutParams.gravity = 80;
        roundedFrameLayout.addView(view2, layoutParams);
        SmartImageView smartImageView2 = new SmartImageView(roundedFrameLayout.getContext());
        smartImageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        smartImageView2.setPlaceholderImage((Drawable) lazy2.getValue());
        this.f = smartImageView2;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iDp2px, iDp2px);
        layoutParams2.gravity = 83;
        if (C1295300jhd.LIZ()) {
            d3 = 14.0d;
        } else {
            d3 = 6.5d;
        }
        layoutParams2.leftMargin = UnitUtils.dp2px(d3);
        layoutParams2.bottomMargin = UnitUtils.dp2px(C1295300jhd.LIZ() ? 14.0d : 6.5d);
        roundedFrameLayout.addView(smartImageView2, layoutParams2);
        if (!C1295300jhd.LIZ()) {
            roundedFrameLayout.setRadius((int) UIUtils.dip2Px(roundedFrameLayout.getContext(), 16.0f));
        }
    }
}
