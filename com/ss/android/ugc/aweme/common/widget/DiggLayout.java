package com.ss.android.ugc.aweme.common.widget;

import X.AnimationAnimationListenerC1328190kYg;
import X.C0XNL;
import Y.ARunnableS161S0200000_28;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.service.CommonFeedService;
import defpackage.v2;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class DiggLayout extends FrameLayout {
    public static final HashMap<String, Drawable> i = new HashMap<>();
    public final Queue<ImageView> a;
    public Context b;
    public int c;
    public int d;
    public Random e;
    public int f;
    public String g;
    public final List<WeakReference<LottieAnimationView>> h;

    public String getEventType() {
        return this.g;
    }

    private Drawable getCommonDrawableAndCache() {
        Drawable commonDrawable = getCommonDrawable();
        i.put("common", commonDrawable);
        return commonDrawable;
    }

    private Drawable getCommonDrawable() {
        Drawable drawable = i.get("common");
        if (drawable != null) {
            return drawable;
        }
        return ContextCompat.getDrawable(this.b, R.drawable.__res_0x7f080ebf);
    }

    public final void LIZ() {
        ALog.d("DoubleClickDigg", "clearLottieView");
        Iterator it = ((ArrayList) this.h).iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            if (reference.get() != null) {
                ((View) reference.get()).clearAnimation();
                ((ImageView) reference.get()).setVisibility(8);
            }
        }
        ((ArrayList) this.h).clear();
    }

    public void setEventType(String str) {
        this.g = str;
    }

    public DiggLayout(Context context) {
        this(context, null, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.dig17", "com_ss_android_ugc_aweme_common_widget_DiggLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public DiggLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void LIZIZ(float f, float f2) {
        ImageView imageView;
        if (this.a.isEmpty()) {
            imageView = new ImageView(this.b);
        } else {
            imageView = (ImageView) ((LinkedList) this.a).poll();
        }
        Drawable commonDrawableAndCache = i.get("common");
        if (commonDrawableAndCache == null) {
            commonDrawableAndCache = getCommonDrawableAndCache();
        }
        imageView.setImageDrawable(commonDrawableAndCache);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.d, this.c);
        layoutParams.setMargins((int) (f - (this.d / 2)), (int) (f2 - this.c), 0, 0);
        imageView.setPadding(0, 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        if (imageView.getParent() == null) {
            addView(imageView);
        }
        if (CommonFeedService.LIZ().LJIILL(getEventType())) {
            imageView.setRotation(this.e.nextInt(40) - 20);
            imageView.setScaleX(1.6f);
            imageView.setScaleY(1.6f);
            imageView.setAlpha(1.0f);
            imageView.setTranslationX(0.0f);
            imageView.setTranslationY(0.0f);
            TimonTransmit.android_view_View_post(imageView, new ARunnableS161S0200000_28(imageView, this, 7));
            return;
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
        float f3 = -(this.e.nextInt(iDip2Px) + iDip2Px);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, (float) (f3 * Math.tan((fNextInt * 3.141592653589793d) / 360.0d)), 0.0f, f3);
        animationSet2.addAnimation(scaleAnimation2);
        animationSet2.addAnimation(alphaAnimation);
        animationSet2.addAnimation(translateAnimation);
        animationSet.addAnimation(scaleAnimation);
        animationSet.addAnimation(animationSet2);
        imageView.startAnimation(animationSet);
        animationSet.setAnimationListener(new AnimationAnimationListenerC1328190kYg(this, imageView));
    }

    public DiggLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = new LinkedList();
        this.c = -1;
        this.d = -1;
        this.f = 0;
        this.h = new ArrayList();
        this.b = context;
        this.e = new Random();
        this.d = (int) UIUtils.dip2Px(context, 72.0f);
        this.c = (int) UIUtils.dip2Px(context, 79.0f);
        UIUtils.dip2Px(context, 150.0f);
        this.f = (int) UIUtils.dip2Px(getContext(), 300.0f);
    }
}
