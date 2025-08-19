package com.bytedance.caijing.sdk.infra.base.impl.lottie;

import android.animation.Animator;
import android.content.Context;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class LottieAnimationViewProxy implements ILottieAnimationView {
    public final LottieAnimationView a;

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public final ImageView getLottieAnimationView() {
        return this.a;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public final void cancelAnimation() {
        this.a.cancelAnimation();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public final long getDuration() {
        return this.a.getDuration();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public final boolean isAnimating() {
        return this.a.isAnimating();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public final void pauseAnimation() {
        this.a.pauseAnimation();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public final void playAnimation() {
        this.a.playAnimation();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public final void resumeAnimation() {
        this.a.resumeAnimation();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public final void loop(boolean z) {
        this.a.loop(z);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public final void setProgress(float f) {
        this.a.setProgress(f);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public final void setRepeatCount(int i) {
        this.a.setRepeatCount(i);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public final void setRepeatMode(int i) {
        this.a.setRepeatMode(i);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public final void setScale(float f) {
        this.a.setScale(f);
    }

    public LottieAnimationViewProxy(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LottieAnimationView(context);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public final void addAnimatorListener(Animator.AnimatorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.addAnimatorListener(listener);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public final void removeAnimatorListener(Animator.AnimatorListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.removeAnimatorListener(listener);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public final void setAnimation(String assetName) {
        Intrinsics.checkNotNullParameter(assetName, "assetName");
        this.a.setAnimation(assetName);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public final void setAnimationFromUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.a.setAnimationFromUrl(url);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public final void setImageAssetsFolder(String imageAssetsFolder) {
        Intrinsics.checkNotNullParameter(imageAssetsFolder, "imageAssetsFolder");
        this.a.setImageAssetsFolder(imageAssetsFolder);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public final void setAnimation(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.a.setAnimation(json);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.lottie.ILottieAnimationView
    public final void setAnimationFromJson(String jsonString, String cacheKey) {
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        this.a.setAnimationFromJson(jsonString, cacheKey);
    }
}
