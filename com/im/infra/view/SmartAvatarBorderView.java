package com.im.infra.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.facebook.drawee.components.DeferredReleaser;
import com.facebook.drawee.drawable.ScalingUtils;
import com.im.infra.view.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* loaded from: classes45.dex */
public class SmartAvatarBorderView extends SmartCircleImageView {
    public static final /* synthetic */ int a = 0;

    public static void setAsyncOpt(boolean z) {
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        DeferredReleaser.getInstance().scheduleDeferredRelease(new DeferredReleaser.Releasable() { // from class: X.08cX
            @Override // com.facebook.drawee.components.DeferredReleaser.Releasable
            public final void release() {
                SmartAvatarBorderView smartAvatarBorderView = this.a;
                int i = SmartAvatarBorderView.a;
                if (!smartAvatarBorderView.isAttachedToWindow()) {
                    smartAvatarBorderView.setController(null);
                }
            }
        });
        ImageStopLossLanect.clearImage(this);
    }

    @Override // com.bytedance.lighten.loader.SmartCircleImageView, com.bytedance.lighten.loader.SmartImageView
    public final void init() {
        super.init();
        getHierarchy().setPlaceholderImage(R.drawable.ic_img_signin_defaultavatar, ScalingUtils.ScaleType.FIT_XY);
        if (getHierarchy().getRoundingParams() != null) {
            getHierarchy().getRoundingParams().setBorderWidth(UIUtils.dip2Px(getContext(), 2.0f));
            getHierarchy().getRoundingParams().setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0603c5));
            getHierarchy().getRoundingParams().setPadding(UIUtils.dip2Px(getContext(), 1.0f));
        }
    }

    public void setBorderWidthPx(int i) {
        if (getHierarchy().getRoundingParams() != null) {
            getHierarchy().getRoundingParams().setBorderWidth(i);
        }
    }

    public void setRoundingParamsPadding(float f) {
        if (getHierarchy().getRoundingParams() != null) {
            getHierarchy().getRoundingParams().setPadding(f);
        }
    }

    @Override // com.bytedance.lighten.loader.SmartCircleImageView, com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setBorderColor(int i) {
        if (getHierarchy().getRoundingParams() != null) {
            getHierarchy().getRoundingParams().setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
        }
    }

    public void setBorderWidth(int i) {
        if (getHierarchy().getRoundingParams() != null) {
            getHierarchy().getRoundingParams().setBorderWidth(UIUtils.dip2Px(getContext(), i));
        }
    }

    public SmartAvatarBorderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
