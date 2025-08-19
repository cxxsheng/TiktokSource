package com.ss.android.ugc.aweme.teen.commonfeed.ui.widget;

import X.AnimationAnimationListenerC1328170kYe;
import X.C0XNL;
import Y.AObjectS319S0100000_28;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import defpackage.v2;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

/* loaded from: classes22.dex */
public class LikeLayout extends FrameLayout {
    public static Drawable g;
    public final Queue<ImageView> a;
    public Context b;
    public int c;
    public int d;
    public Random e;
    public int f;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ui.w.LikeLayout", "com_ss_android_ugc_aweme_teen_commonfeed_ui_widget_LikeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LikeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = new LinkedList();
        this.c = -1;
        this.d = -1;
        this.b = context;
        this.e = new Random();
        this.d = (int) UIUtils.dip2Px(context, 72.0f);
        this.c = (int) UIUtils.dip2Px(context, 79.0f);
        this.f = ScreenUtils.getScreenWidth(context);
    }

    public final void LIZ(float f, float f2) {
        ImageView imageView;
        float f3;
        if (this.a.isEmpty()) {
            imageView = new ImageView(this.b);
            if (g == null) {
                g = (Drawable) AwemePaasTargetUtilsKt.call(new AObjectS319S0100000_28(this, 0));
            }
        } else {
            imageView = (ImageView) ((LinkedList) this.a).poll();
        }
        imageView.setImageDrawable(g);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.d, this.c);
        layoutParams.topMargin = (int) (f2 - (this.c / 2));
        if (ViewCompat.getLayoutDirection(this) == 1) {
            f3 = this.f - f;
        } else {
            f3 = f;
        }
        layoutParams.setMarginStart((int) (f3 - (this.d / 2)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        if (imageView.getParent() == null) {
            addView(imageView);
        }
        float fNextInt = this.e.nextInt(40) - 20;
        imageView.setRotation(fNextInt);
        AnimationSet animationSet = new AnimationSet(false);
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.6f, 1.0f, 1.6f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setInterpolator(new OvershootInterpolator());
        scaleAnimation.setFillBefore(true);
        scaleAnimation.setDuration(300L);
        AnimationSet animationSet2 = new AnimationSet(true);
        animationSet2.setDuration(500L);
        animationSet2.setStartOffset(500L);
        animationSet2.setFillAfter(true);
        animationSet2.setInterpolator(new DecelerateInterpolator());
        float fNextInt2 = (this.e.nextInt(10) + 20.0f) / 10.0f;
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.6f, fNextInt2, 1.6f, fNextInt2, 1, 0.5f, 1, 1.0f);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        int iDip2Px = (int) UIUtils.dip2Px(this.b, 50.0f);
        float f4 = -(this.e.nextInt(iDip2Px) + iDip2Px);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, (float) (f4 * Math.tan((fNextInt * 3.141592653589793d) / 360.0d)), 0.0f, f4);
        animationSet2.addAnimation(scaleAnimation2);
        animationSet2.addAnimation(alphaAnimation);
        animationSet2.addAnimation(translateAnimation);
        animationSet.addAnimation(scaleAnimation);
        animationSet.addAnimation(animationSet2);
        imageView.startAnimation(animationSet);
        animationSet.setAnimationListener(new AnimationAnimationListenerC1328170kYe(this, imageView));
    }
}
