package com.ss.android.ugc.aweme.dislike.ui;

import X.C0XNL;
import X.C1898540zOb;
import X.C1898550zOc;
import X.C818160VwR;
import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DislikeLottieAnimationView extends LottieAnimationView {
    public final void setIconEnable(Boolean bool) {
    }

    @Override // com.airbnb.lottie.LottieAnimationView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // com.airbnb.lottie.LottieAnimationView
    public final void cancelAnimation() {
        super.cancelAnimation();
        setProgress(1.0f);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (Looper.getMainLooper() != Looper.myLooper() && (this instanceof ViewGroup)) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(layoutParams);
            }
            return;
        }
        super.setLayoutParams(layoutParams);
    }

    @Override // com.airbnb.lottie.LottieAnimationView, androidx.appcompat.widget.AppCompatImageView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dis1.ui.DislikeLottieAnimationView", "com_ss_android_ugc_aweme_dislike_ui_DislikeLottieAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DislikeLottieAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZJ(Boolean bool, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        LJ(bool, from);
        setProgress(0.0f);
    }

    public final void LJ(Boolean bool, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DislikeLottie(");
        sb.append(hashCode());
        sb.append(")|setAnimation start: has_dislike = ");
        sb.append(bool);
        sb.append(", from = ");
        sb.append(from);
        CrashlyticsWrapper.log(4, "DislikeLottieAnimationView", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            C1898550zOc c1898550zOc = C1898540zOb.LIZ;
            if (c1898550zOc.LIZJ() && c1898550zOc.LIZ() == 1) {
                setAnimation("common_feed_dislike_right_thumb_revocable/data.json");
                setImageAssetsFolder("common_feed_dislike_right_thumb_revocable/images");
            } else {
                setAnimation("common_feed_dislike_right_opt2/data.json");
                setImageAssetsFolder("common_feed_dislike_right_opt2/images");
            }
        } else {
            C1898550zOc c1898550zOc2 = C1898540zOb.LIZ;
            if (c1898550zOc2.LIZJ() && c1898550zOc2.LIZ() == 1) {
                setAnimation("common_feed_dislike_right_thumb/data.json");
                setImageAssetsFolder("common_feed_dislike_right_thumb/images");
            } else {
                setAnimation("common_feed_dislike_right_opt02/data.json");
                setImageAssetsFolder("common_feed_dislike_right_opt02/images");
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DislikeLottie(");
        sb2.append(hashCode());
        sb2.append(")|setAnimation end: asset_name = ");
        sb2.append(getAnimationName());
        sb2.append(", assets_folder = ");
        sb2.append(getImageAssetsFolder());
        CrashlyticsWrapper.log(4, "DislikeLottieAnimationView", StringBuilderCache.release(sb2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DislikeLottieAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LJ(Boolean.FALSE, "init");
    }
}
