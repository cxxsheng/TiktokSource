package com.ss.android.ugc.aweme.feed.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.components.DeferredReleaser;
import com.ss.android.ugc.aweme.ab.image.FrescoFeedAttachOpt;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.ui.AutoRecycleFeedRemoteImageView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* loaded from: classes45.dex */
public class AutoRecycleFeedRemoteImageView extends RemoteImageView {
    public static final /* synthetic */ int a = 0;

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (FrescoFeedAttachOpt.LIZ()) {
            DeferredReleaser.getInstance().scheduleDeferredRelease(new DeferredReleaser.Releasable() { // from class: X.08dv
                @Override // com.facebook.drawee.components.DeferredReleaser.Releasable
                public final void release() {
                    AutoRecycleFeedRemoteImageView autoRecycleFeedRemoteImageView = this.a;
                    int i = AutoRecycleFeedRemoteImageView.a;
                    if (!autoRecycleFeedRemoteImageView.isAttachedToWindow()) {
                        autoRecycleFeedRemoteImageView.setController(null);
                    }
                }
            });
        }
        ImageStopLossLanect.clearImage(this);
    }

    public AutoRecycleFeedRemoteImageView(Context context) {
        super(context);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.AutoRecycleFeedRemoteImageView", "com_ss_android_ugc_aweme_feed_ui_AutoRecycleFeedRemoteImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public AutoRecycleFeedRemoteImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
