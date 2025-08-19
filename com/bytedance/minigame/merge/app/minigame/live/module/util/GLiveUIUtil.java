package com.bytedance.minigame.merge.app.minigame.live.module.util;

import android.animation.Animator;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.module.living.img.GLiveImageGetter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GLiveUIUtil {
    public static final GLiveUIUtil INSTANCE = new GLiveUIUtil();
    public static final int FOLD_ANIM_TAG = R.drawable.__res_0x7f0847da;
    public static final int UNFOLD_ANIM_TAG = R.drawable.__res_0x7f0847dc;
    public static final int IMG_GETTER_TAG = R.layout.__res_0x7f0d256e;

    public final int getFOLD_ANIM_TAG() {
        return FOLD_ANIM_TAG;
    }

    public final int getUNFOLD_ANIM_TAG() {
        return UNFOLD_ANIM_TAG;
    }

    public static class AnimatorListener implements Animator.AnimatorListener {
        public DelegateAnimatorListener _d_p;

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.checkNotNullParameter(animation, "animation");
            onAnimationEnd(animation);
        }
    }

    public final String toHtml(Spanned spanned) {
        if (spanned == null) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 24) {
            String html = Html.toHtml(spanned, 0);
            Intrinsics.checkNotNullExpressionValue(html, "{\n            Html.toHtm…ES_CONSECUTIVE)\n        }");
            return html;
        }
        String html2 = Html.toHtml(spanned);
        Intrinsics.checkNotNullExpressionValue(html2, "{\n            Html.toHtml(spannable)\n        }");
        return html2;
    }

    public final CharSequence trimTrailingWhitespace(CharSequence charSequence) {
        if (charSequence == null) {
            return "";
        }
        int length = charSequence.length() - 1;
        while (length >= 0 && Character.isWhitespace(charSequence.charAt(length))) {
            length--;
        }
        return charSequence.subSequence(0, length + 1);
    }

    public final void setMarginTop(View view, float f) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = (int) f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
    }

    public final GradientDrawable createRoundedBg(int i, float[] radii) {
        Intrinsics.checkNotNullParameter(radii, "radii");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i);
        if (radii.length == 1) {
            gradientDrawable.setCornerRadius(radii[0]);
            return gradientDrawable;
        }
        gradientDrawable.setCornerRadii(radii);
        return gradientDrawable;
    }

    public final GradientDrawable createRoundedBg(int i, float[] radii, int i2) {
        Intrinsics.checkNotNullParameter(radii, "radii");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(i2, i);
        if (radii.length == 1) {
            gradientDrawable.setCornerRadius(radii[0]);
            return gradientDrawable;
        }
        gradientDrawable.setCornerRadii(radii);
        return gradientDrawable;
    }

    public final void setMarginVertical(View view, float f, float f2) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = (int) f;
        marginLayoutParams.bottomMargin = (int) f2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
    }

    public final CharSequence fromHtml(GameLiveServiceImpl gameLiveServiceImpl, TextView textView, String str) {
        GLiveImageGetter gLiveImageGetter;
        Spanned spannedFromHtml;
        Intrinsics.checkNotNullParameter(str, "str");
        if (textView == null) {
            gLiveImageGetter = null;
        } else {
            int i = IMG_GETTER_TAG;
            Object tag = textView.getTag(i);
            if (tag instanceof GLiveImageGetter) {
                gLiveImageGetter = (GLiveImageGetter) tag;
            } else {
                gLiveImageGetter = new GLiveImageGetter(gameLiveServiceImpl, textView);
                textView.setTag(i, gLiveImageGetter);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            spannedFromHtml = Html.fromHtml(str, 63, gLiveImageGetter, null);
        } else {
            spannedFromHtml = Html.fromHtml(str, gLiveImageGetter, null);
        }
        return trimTrailingWhitespace(spannedFromHtml);
    }

    public final GradientDrawable createRoundedBg(int i, float[] radii, int i2, int i3) {
        Intrinsics.checkNotNullParameter(radii, "radii");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(i);
        gradientDrawable.setStroke(i3, i2);
        if (radii.length == 1) {
            gradientDrawable.setCornerRadius(radii[0]);
            return gradientDrawable;
        }
        gradientDrawable.setCornerRadii(radii);
        return gradientDrawable;
    }
}
