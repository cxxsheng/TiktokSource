package com.ss.android.ugc.aweme.comment.widget;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AnimationViewWrapper {
    public final View view;

    public final View getView() {
        return this.view;
    }

    public final float getAlpha() {
        return this.view.getAlpha();
    }

    public final int getHeight() {
        return this.view.getHeight();
    }

    public final float getPivotX() {
        return this.view.getPivotX();
    }

    public final float getPivotY() {
        return this.view.getPivotY();
    }

    public final float getScaleX() {
        return this.view.getScaleX();
    }

    public final float getScaleY() {
        return this.view.getScaleY();
    }

    public final float getTranslationX() {
        return this.view.getTranslationX();
    }

    public final float getTranslationY() {
        return this.view.getTranslationY();
    }

    public final int getWidth() {
        return this.view.getWidth();
    }

    public final void setAlpha(float f) {
        this.view.setAlpha(f);
    }

    public final void setPivotX(float f) {
        this.view.setPivotX(f);
    }

    public final void setPivotY(float f) {
        this.view.setPivotY(f);
    }

    public final void setScaleX(float f) {
        this.view.setScaleX(f);
    }

    public final void setScaleY(float f) {
        this.view.setScaleY(f);
    }

    public final void setTranslationX(float f) {
        this.view.setTranslationX(f);
    }

    public final void setTranslationY(float f) {
        this.view.setTranslationY(f);
    }

    public AnimationViewWrapper(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
    }

    public final void setHeight(int i) {
        ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
        layoutParams.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.view, layoutParams);
    }

    public final void setWidth(int i) {
        ViewGroup.LayoutParams layoutParams = this.view.getLayoutParams();
        layoutParams.width = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.view, layoutParams);
    }
}
