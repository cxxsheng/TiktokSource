package com.bytedance.caijing.sdk.infra.base.api.lottie;

import X.C0XNL;
import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class LottieAnimationViewStub extends FrameLayout implements ILottieAnimationView {
    public ILottieAnimationView lottieAnimationView;

    public boolean com_bytedance_caijing_sdk_infra_base_api_lottie_LottieAnimationViewStub__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_caijing_sdk_infra_base_api_lottie_LottieAnimationViewStub_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public void cancelAnimation() {
        ILottieAnimationView iLottieAnimationView = this.lottieAnimationView;
        if (iLottieAnimationView != null) {
            iLottieAnimationView.cancelAnimation();
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public void pauseAnimation() {
        ILottieAnimationView iLottieAnimationView = this.lottieAnimationView;
        if (iLottieAnimationView != null) {
            iLottieAnimationView.pauseAnimation();
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public void playAnimation() {
        ILottieAnimationView iLottieAnimationView = this.lottieAnimationView;
        if (iLottieAnimationView != null) {
            iLottieAnimationView.playAnimation();
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public void resumeAnimation() {
        ILottieAnimationView iLottieAnimationView = this.lottieAnimationView;
        if (iLottieAnimationView != null) {
            iLottieAnimationView.resumeAnimation();
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public long getDuration() {
        ILottieAnimationView iLottieAnimationView = this.lottieAnimationView;
        if (iLottieAnimationView != null) {
            return iLottieAnimationView.getDuration();
        }
        return 0L;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public ImageView getLottieAnimationView() {
        ILottieAnimationView iLottieAnimationView = this.lottieAnimationView;
        if (iLottieAnimationView != null) {
            return iLottieAnimationView.getLottieAnimationView();
        }
        return null;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public boolean isAnimating() {
        ILottieAnimationView iLottieAnimationView = this.lottieAnimationView;
        if (iLottieAnimationView != null) {
            return iLottieAnimationView.isAnimating();
        }
        return false;
    }

    public final void inflateLottieView() {
        ImageView lottieAnimationView;
        CJLottieService cJLottieService = (CJLottieService) CJServiceManager.INSTANCE.getService(CJLottieService.class);
        if (cJLottieService == null) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ILottieAnimationView iLottieAnimationViewCreateLottieView = cJLottieService.createLottieView(context);
        if (iLottieAnimationViewCreateLottieView != null && (lottieAnimationView = iLottieAnimationViewCreateLottieView.getLottieAnimationView()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            addView(lottieAnimationView, new FrameLayout.LayoutParams(-1, -1));
            this.lottieAnimationView = iLottieAnimationViewCreateLottieView;
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public void loop(boolean z) {
        ILottieAnimationView iLottieAnimationView = this.lottieAnimationView;
        if (iLottieAnimationView != null) {
            iLottieAnimationView.loop(z);
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public void setProgress(float f) {
        ILottieAnimationView iLottieAnimationView = this.lottieAnimationView;
        if (iLottieAnimationView != null) {
            iLottieAnimationView.setProgress(f);
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public void setRepeatCount(int i) {
        ILottieAnimationView iLottieAnimationView = this.lottieAnimationView;
        if (iLottieAnimationView != null) {
            iLottieAnimationView.setRepeatCount(i);
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public void setRepeatMode(int i) {
        ILottieAnimationView iLottieAnimationView = this.lottieAnimationView;
        if (iLottieAnimationView != null) {
            iLottieAnimationView.setRepeatMode(i);
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public void setScale(float f) {
        ILottieAnimationView iLottieAnimationView = this.lottieAnimationView;
        if (iLottieAnimationView != null) {
            iLottieAnimationView.setScale(f);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LottieAnimationViewStub(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public void addAnimatorListener(Animator.AnimatorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ILottieAnimationView iLottieAnimationView = this.lottieAnimationView;
        if (iLottieAnimationView != null) {
            iLottieAnimationView.addAnimatorListener(listener);
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public void removeAnimatorListener(Animator.AnimatorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ILottieAnimationView iLottieAnimationView = this.lottieAnimationView;
        if (iLottieAnimationView != null) {
            iLottieAnimationView.removeAnimatorListener(listener);
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public void setAnimation(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        ILottieAnimationView iLottieAnimationView = this.lottieAnimationView;
        if (iLottieAnimationView != null) {
            iLottieAnimationView.setAnimation(json);
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public void setAnimationFromUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        ILottieAnimationView iLottieAnimationView = this.lottieAnimationView;
        if (iLottieAnimationView != null) {
            iLottieAnimationView.setAnimationFromUrl(url);
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public void setImageAssetsFolder(String imageAssetsFolder) {
        Intrinsics.checkNotNullParameter(imageAssetsFolder, "imageAssetsFolder");
        ILottieAnimationView iLottieAnimationView = this.lottieAnimationView;
        if (iLottieAnimationView != null) {
            iLottieAnimationView.setImageAssetsFolder(imageAssetsFolder);
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public void setAnimation(String assetName) {
        Intrinsics.checkNotNullParameter(assetName, "assetName");
        ILottieAnimationView iLottieAnimationView = this.lottieAnimationView;
        if (iLottieAnimationView != null) {
            iLottieAnimationView.setAnimation(assetName);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LottieAnimationViewStub(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public void setAnimationFromJson(String jsonString, String cacheKey) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        ILottieAnimationView iLottieAnimationView = this.lottieAnimationView;
        if (iLottieAnimationView != null) {
            iLottieAnimationView.setAnimationFromJson(jsonString, cacheKey);
        }
    }

    public static boolean com_bytedance_caijing_sdk_infra_base_api_lottie_LottieAnimationViewStub_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LottieAnimationViewStub lottieAnimationViewStub, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(lottieAnimationViewStub.com_bytedance_caijing_sdk_infra_base_api_lottie_LottieAnimationViewStub__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, lottieAnimationViewStub);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.api.lot.LottieAnimationViewStub", "com_bytedance_caijing_sdk_infra_base_api_lottie_LottieAnimationViewStub_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottieAnimationViewStub(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
