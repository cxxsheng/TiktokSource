package com.ss.android.ugc.aweme.refactor.douyin.share.invitefriends.imagecode;

import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class WorkaroundRemoteImageView extends RemoteImageView {
    public WorkaroundRemoteImageView() {
        throw null;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        maybeOverrideVisibilityHandling();
        super.onAttachedToWindow();
    }

    @Override // com.facebook.drawee.view.DraweeView, android.view.View
    public final void onFinishTemporaryDetach() {
        maybeOverrideVisibilityHandling();
        super.onFinishTemporaryDetach();
    }

    @Override // com.facebook.drawee.view.DraweeView, android.view.View
    public final void onStartTemporaryDetach() {
        maybeOverrideVisibilityHandling();
        super.onStartTemporaryDetach();
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        maybeOverrideVisibilityHandling();
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void maybeOverrideVisibilityHandling() {
        boolean z;
        Drawable drawable = getDrawable();
        if (drawable != null) {
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            drawable.setVisible(z, false);
        }
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView, android.widget.ImageView, android.view.View
    public final void onVisibilityAggregated(boolean z) throws IllegalAccessException, IllegalArgumentException {
        super.onVisibilityAggregated(z);
        maybeOverrideVisibilityHandling();
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        maybeOverrideVisibilityHandling();
        super.setVisibility(i);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.RemoteImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.sha.inv2.imagecode.WorkaroundRemoteImageView", "com_ss_android_ugc_aweme_refactor_douyin_share_invitefriends_imagecode_WorkaroundRemoteImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkaroundRemoteImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
