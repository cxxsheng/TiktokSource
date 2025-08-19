package com.ss.android.ugc.aweme.bigcard.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class RecommendUserLargeCardAvatarImageWithVerify extends AvatarImageWithVerify {
    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify
    public int getVerifyIconSize() {
        return (int) UIUtils.dip2Px(getContext(), 24.0f);
    }

    public final void LJIIIIZZ() {
        GenericDraweeHierarchy hierarchy = this.a.getHierarchy();
        ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.CENTER_CROP;
        hierarchy.setFailureImage(R.drawable.__res_0x7f085208, scaleType);
        this.a.getHierarchy().setPlaceholderImage(R.drawable.__res_0x7f085208, scaleType);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify
    public final FrameLayout.LayoutParams LIZIZ(int i) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
        layoutParams.gravity = 8388693;
        layoutParams.rightMargin = (int) UIUtils.dip2Px(getContext(), 6.0f);
        layoutParams.bottomMargin = (int) UIUtils.dip2Px(getContext(), 6.0f);
        return layoutParams;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.big.w.RecommendUserLargeCardAvatarImageWithVerify", "com_ss_android_ugc_aweme_bigcard_widget_RecommendUserLargeCardAvatarImageWithVerify_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJII(boolean z) {
        float fDip2Px;
        float f;
        if (!z) {
            fDip2Px = UIUtils.dip2Px(getContext(), 36.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(getContext(), 24.0f);
        }
        setVerifyIconSize((int) fDip2Px);
        Context context = getContext();
        if (!z) {
            f = 9.0f;
        } else {
            f = 6.0f;
        }
        int iDip2Px = (int) UIUtils.dip2Px(context, f);
        ImageView imageView = this.f;
        if (imageView != null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = iDip2Px;
            ViewGroup.LayoutParams layoutParams2 = this.f.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = iDip2Px;
            this.f.requestLayout();
        }
        ImageView imageView2 = this.e;
        if (imageView2 != null) {
            ViewGroup.LayoutParams layoutParams3 = imageView2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams3).bottomMargin = iDip2Px;
            ViewGroup.LayoutParams layoutParams4 = this.e.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin = iDip2Px;
            this.e.requestLayout();
        }
        ImageView imageView3 = this.d;
        if (imageView3 != null) {
            ViewGroup.LayoutParams layoutParams5 = imageView3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = iDip2Px;
            ViewGroup.LayoutParams layoutParams6 = this.d.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams6, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams6).rightMargin = iDip2Px;
            this.d.requestLayout();
        }
        ImageView imageView4 = this.c;
        if (imageView4 != null) {
            ViewGroup.LayoutParams layoutParams7 = imageView4.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams7, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams7).bottomMargin = iDip2Px;
            ViewGroup.LayoutParams layoutParams8 = this.c.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams8, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams8).rightMargin = iDip2Px;
            this.c.requestLayout();
        }
        ImageView imageView5 = this.b;
        if (imageView5 != null) {
            ViewGroup.LayoutParams layoutParams9 = imageView5.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams9, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams9).bottomMargin = iDip2Px;
            ViewGroup.LayoutParams layoutParams10 = this.b.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams10, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams10).rightMargin = iDip2Px;
            this.b.requestLayout();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendUserLargeCardAvatarImageWithVerify(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
