package com.ss.android.ugc.aweme.flashmob;

import X.C1501905na;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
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
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FlashMobDetailAwemeItemHolder extends RecyclerView.ViewHolder {
    public final Context a;
    public final FrameLayout b;
    public final SmartImageView c;
    public final Lazy d;
    public final Lazy e;
    public final DmtTextView f;
    public final ImageView g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashMobDetailAwemeItemHolder(final Context context) {
        super(new FrameLayout(context) { // from class: X.03vw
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fla1.FlashMobDetailAwemeItemHolder$1", "com_ss_android_ugc_aweme_flashmob_FlashMobDetailAwemeItemHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        FrameLayout frameLayout = (FrameLayout) view;
        this.b = frameLayout;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 405));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 404));
        UnitUtils.dp2px(27.0d);
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(frameLayout.getContext(), R.color.__res_0x7f06016b));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(frameLayout.getContext(), R.color.TextPrimary));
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
        DmtTextView dmtTextView = new DmtTextView(frameLayout.getContext());
        dmtTextView.setTextSize(12.0f);
        dmtTextView.setGravity(17);
        dmtTextView.setTypeface(Typeface.DEFAULT_BOLD);
        dmtTextView.setVisibility(8);
        this.f = dmtTextView;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(C1501905na.LIZIZ(32), C1501905na.LIZIZ(20));
        layoutParams2.gravity = 3;
        layoutParams2.leftMargin = C1501905na.LIZIZ(8);
        layoutParams2.topMargin = C1501905na.LIZIZ(8);
        frameLayout.addView(dmtTextView, layoutParams2);
        ImageView imageView = new ImageView(frameLayout.getContext());
        imageView.setVisibility(8);
        PhotosService.LIZIZ.LJJIJL(imageView, null);
        this.g = imageView;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 8388661;
        layoutParams3.topMargin = (int) UtilsKt.LIZ(10.0f);
        layoutParams3.rightMargin = (int) UtilsKt.LIZ(10.0f);
        layoutParams3.setMarginEnd((int) UtilsKt.LIZ(10.0f));
        frameLayout.addView(imageView, layoutParams3);
    }
}
