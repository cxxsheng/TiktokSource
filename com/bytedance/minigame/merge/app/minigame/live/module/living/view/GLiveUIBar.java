package com.bytedance.minigame.merge.app.minigame.live.module.living.view;

import X.C0XNL;
import X.C496360JRv;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.module.util.GLiveUIUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GLiveUIBar implements View.OnClickListener {
    public static final Companion Companion = new Companion();
    public final ImageView mAudienceIcon;
    public final TextView mAudienceNum;
    public final LinearLayout mBarLayout;
    public final GradientDrawable mBarRectBg;
    public final GradientDrawable mBarRoundedBg;
    public final GLiveUIContainer mContainer;
    public final Context mContext;
    public final int mFoldWidth;
    public final FrameLayout mLivingIcon;
    public final int mLivingIconSiz;
    public final TextView mLivingTxt;
    public final ImageView mMoreBtn;
    public final ImageView mPraiseIcon;
    public final TextView mPraiseNum;
    public final float mRoundedRadius;
    public final int mUnfoldWidth;
    public final GameLiveServiceImpl service;

    public static final class Companion {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIBar_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    private final void createFoldAnim() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(200L);
        ImageView imageView = this.mPraiseIcon;
        GLiveUIUtil gLiveUIUtil = GLiveUIUtil.INSTANCE;
        imageView.setTag(gLiveUIUtil.getFOLD_ANIM_TAG(), alphaAnimation);
        final ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(1.0f, 0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(450L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveUIBar.createFoldAnim.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                if (animatedValue instanceof Float) {
                    GLiveUIBar.this.mMoreBtn.setAlpha(((Number) animatedValue).floatValue());
                    if (Intrinsics.areEqual(Boolean.TRUE, GLiveUIBar.this.mMoreBtn.getTag()) && valueAnimatorOfFloat.getAnimatedFraction() > 0.5f) {
                        GLiveUIBar.this.mMoreBtn.setTag(Boolean.FALSE);
                        GLiveUIBar.this.mMoreBtn.setImageResource(R.drawable.__res_0x7f0847dc);
                    }
                }
            }
        });
        this.mMoreBtn.setTag(gLiveUIUtil.getFOLD_ANIM_TAG(), valueAnimatorOfFloat);
        ValueAnimator valueAnimatorOfInt = ObjectAnimator.ofInt(this.mUnfoldWidth, this.mFoldWidth);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveUIBar.createFoldAnim.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                if (animatedValue instanceof Integer) {
                    ViewGroup.LayoutParams layoutParams = GLiveUIBar.this.mBarLayout.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = ((Number) animatedValue).intValue();
                    }
                    GLiveUIBar.this.mBarLayout.requestLayout();
                    if (GLiveUIBar.this.mPraiseIcon.getVisibility() == 0) {
                        int iIntValue = ((Number) animatedValue).intValue();
                        GLiveUIBar gLiveUIBar = GLiveUIBar.this;
                        int i = gLiveUIBar.mUnfoldWidth;
                        int i2 = gLiveUIBar.mFoldWidth;
                        if (iIntValue <= ((i - i2) / 2) + i2) {
                            gLiveUIBar.mPraiseIcon.setVisibility(8);
                            GLiveUIBar.this.mPraiseNum.setVisibility(8);
                        }
                    }
                }
            }
        });
        this.mBarLayout.setTag(gLiveUIUtil.getFOLD_ANIM_TAG(), valueAnimatorOfInt);
    }

    private final void createUnfoldAnim() {
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setStartOffset(250L);
        alphaAnimation.setDuration(200L);
        ImageView imageView = this.mPraiseIcon;
        GLiveUIUtil gLiveUIUtil = GLiveUIUtil.INSTANCE;
        imageView.setTag(gLiveUIUtil.getUNFOLD_ANIM_TAG(), alphaAnimation);
        final ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(1.0f, 0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(450L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveUIBar.createUnfoldAnim.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                if (animatedValue instanceof Float) {
                    GLiveUIBar.this.mMoreBtn.setAlpha(((Number) animatedValue).floatValue());
                    Boolean bool = Boolean.TRUE;
                    if (!Intrinsics.areEqual(bool, GLiveUIBar.this.mMoreBtn.getTag()) && valueAnimatorOfFloat.getAnimatedFraction() > 0.5f) {
                        GLiveUIBar.this.mMoreBtn.setTag(bool);
                        GLiveUIBar.this.mMoreBtn.setImageResource(R.drawable.__res_0x7f0847da);
                    }
                }
            }
        });
        this.mMoreBtn.setTag(gLiveUIUtil.getUNFOLD_ANIM_TAG(), valueAnimatorOfFloat);
        ValueAnimator valueAnimatorOfInt = ObjectAnimator.ofInt(this.mFoldWidth, this.mUnfoldWidth);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.view.GLiveUIBar.createUnfoldAnim.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                if (animatedValue instanceof Integer) {
                    ViewGroup.LayoutParams layoutParams = GLiveUIBar.this.mBarLayout.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = ((Number) animatedValue).intValue();
                    }
                    GLiveUIBar.this.mBarLayout.requestLayout();
                    if (GLiveUIBar.this.mPraiseIcon.getVisibility() != 0) {
                        int iIntValue = ((Number) animatedValue).intValue();
                        GLiveUIBar gLiveUIBar = GLiveUIBar.this;
                        int i = gLiveUIBar.mUnfoldWidth;
                        int i2 = gLiveUIBar.mFoldWidth;
                        if (iIntValue >= ((i - i2) / 2) + i2) {
                            gLiveUIBar.mPraiseIcon.setVisibility(0);
                            GLiveUIBar.this.mPraiseNum.setVisibility(0);
                        }
                    }
                }
            }
        });
        this.mBarLayout.setTag(gLiveUIUtil.getUNFOLD_ANIM_TAG(), valueAnimatorOfInt);
    }

    public void com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIBar__onClick$___twin___(View view) {
        this.mContainer.updatePanelFoldState();
    }

    public final void setOnAudienceClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mAudienceIcon, listener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mAudienceNum, listener);
    }

    public final void updateAudienceNum(String n) {
        Intrinsics.checkNotNullParameter(n, "n");
        BdpPool.runOnMain(new ALambdaS187S1100000_11(this, n, 6));
    }

    public final void updatePraiseNum(String n) {
        Intrinsics.checkNotNullParameter(n, "n");
        BdpPool.runOnMain(new ALambdaS187S1100000_11(this, n, 7));
    }

    public static void com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIBar_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(GLiveUIBar gLiveUIBar, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(gLiveUIBar, view);
        } else {
            OperateMonitor.onClick(view, gLiveUIBar.getClass().getName());
            com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(gLiveUIBar, view);
        }
    }

    public static void com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(GLiveUIBar gLiveUIBar, View view) {
        String simpleName;
        gLiveUIBar.com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIBar__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(gLiveUIBar.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.mod.liv114.v.GLiveUIBar", "com_bytedance_minigame_merge_app_minigame_live_module_living_view_GLiveUIBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void onPanelWidthChanged(boolean z, int i) {
        if (z) {
            if (i > 0) {
                if (!Intrinsics.areEqual(this.mBarLayout.getBackground(), this.mBarRectBg)) {
                    this.mBarLayout.setBackground(this.mBarRectBg);
                    return;
                }
                return;
            } else {
                if (Intrinsics.areEqual(this.mBarLayout.getBackground(), this.mBarRoundedBg)) {
                    return;
                }
                this.mBarLayout.setBackground(this.mBarRoundedBg);
                return;
            }
        }
        if (i > 0 && !Intrinsics.areEqual(this.mBarLayout.getBackground(), this.mBarRectBg)) {
            this.mBarLayout.setBackground(this.mBarRectBg);
        }
    }

    public final long updateFoldState(boolean z, boolean z2) {
        int i;
        GradientDrawable gradientDrawable;
        int i2;
        int i3;
        if (!z2) {
            ImageView imageView = this.mPraiseIcon;
            int i4 = 8;
            if (z) {
                i = 8;
            } else {
                i = 0;
            }
            imageView.setVisibility(i);
            TextView textView = this.mPraiseNum;
            if (!z) {
                i4 = 0;
            }
            textView.setVisibility(i4);
            ViewGroup.LayoutParams layoutParams = this.mBarLayout.getLayoutParams();
            if (layoutParams != null) {
                if (z) {
                    i3 = this.mFoldWidth;
                } else {
                    i3 = this.mUnfoldWidth;
                }
                layoutParams.width = i3;
            }
            LinearLayout linearLayout = this.mBarLayout;
            if (z) {
                gradientDrawable = this.mBarRoundedBg;
            } else {
                gradientDrawable = this.mBarRectBg;
            }
            linearLayout.setBackground(gradientDrawable);
            ImageView imageView2 = this.mMoreBtn;
            if (z) {
                i2 = R.drawable.__res_0x7f0847dc;
            } else {
                i2 = R.drawable.__res_0x7f0847da;
            }
            imageView2.setImageResource(i2);
            this.mBarLayout.requestLayout();
            return 0L;
        }
        if (z) {
            ImageView imageView3 = this.mPraiseIcon;
            GLiveUIUtil gLiveUIUtil = GLiveUIUtil.INSTANCE;
            Object tag = imageView3.getTag(gLiveUIUtil.getFOLD_ANIM_TAG());
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type android.view.animation.Animation");
            Animation animation = (Animation) tag;
            this.mPraiseIcon.setAnimation(animation);
            this.mPraiseNum.setAnimation(animation);
            animation.start();
            long jMax = Math.max(0L, animation.computeDurationHint());
            Object tag2 = this.mMoreBtn.getTag(gLiveUIUtil.getFOLD_ANIM_TAG());
            Intrinsics.checkNotNull(tag2, "null cannot be cast to non-null type android.animation.Animator");
            Animator animator = (Animator) tag2;
            animator.start();
            long jMax2 = Math.max(jMax, animator.getDuration());
            Object tag3 = this.mBarLayout.getTag(gLiveUIUtil.getFOLD_ANIM_TAG());
            Intrinsics.checkNotNull(tag3, "null cannot be cast to non-null type android.animation.Animator");
            Animator animator2 = (Animator) tag3;
            animator2.start();
            return Math.max(jMax2, animator2.getDuration());
        }
        ImageView imageView4 = this.mPraiseIcon;
        GLiveUIUtil gLiveUIUtil2 = GLiveUIUtil.INSTANCE;
        Object tag4 = imageView4.getTag(gLiveUIUtil2.getUNFOLD_ANIM_TAG());
        Intrinsics.checkNotNull(tag4, "null cannot be cast to non-null type android.view.animation.Animation");
        Animation animation2 = (Animation) tag4;
        this.mPraiseIcon.setAnimation(animation2);
        this.mPraiseNum.setAnimation(animation2);
        animation2.start();
        long jMax3 = Math.max(0L, animation2.computeDurationHint());
        Object tag5 = this.mMoreBtn.getTag(gLiveUIUtil2.getUNFOLD_ANIM_TAG());
        Intrinsics.checkNotNull(tag5, "null cannot be cast to non-null type android.animation.Animator");
        Animator animator3 = (Animator) tag5;
        animator3.start();
        long jMax4 = Math.max(jMax3, animator3.getDuration());
        Object tag6 = this.mBarLayout.getTag(gLiveUIUtil2.getUNFOLD_ANIM_TAG());
        Intrinsics.checkNotNull(tag6, "null cannot be cast to non-null type android.animation.Animator");
        Animator animator4 = (Animator) tag6;
        animator4.start();
        return Math.max(jMax4, animator4.getDuration());
    }

    public GLiveUIBar(GameLiveServiceImpl service, GLiveUIContainer mContainer, LinearLayout mBarLayout) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(mContainer, "mContainer");
        Intrinsics.checkNotNullParameter(mBarLayout, "mBarLayout");
        this.service = service;
        this.mContainer = mContainer;
        this.mBarLayout = mBarLayout;
        Context context = mBarLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "mBarLayout.context");
        this.mContext = context;
        this.mLivingIconSiz = (int) C496360JRv.LIZIZ(16.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mBarLayout, R.id.q06);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "mBarLayout.findViewById(…_live_ui_bar_living_icon)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.mLivingIcon = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mBarLayout, R.id.q07);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "mBarLayout.findViewById(…g_live_ui_bar_living_tip)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.mLivingTxt = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mBarLayout, R.id.q04);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "mBarLayout.findViewById(…ive_ui_bar_audience_icon)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.mAudienceIcon = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mBarLayout, R.id.q05);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "mBarLayout.findViewById(…live_ui_bar_audience_num)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.mAudienceNum = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mBarLayout, R.id.q09);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "mBarLayout.findViewById(…_live_ui_bar_praise_icon)");
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.mPraiseIcon = imageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mBarLayout, R.id.q0__res_0x7f0a709d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "mBarLayout.findViewById(…g_live_ui_bar_praise_num)");
        TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.mPraiseNum = textView3;
        ImageView imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mBarLayout, R.id.q08);
        this.mMoreBtn = imageView3;
        float fLIZIZ = C496360JRv.LIZIZ(16.0f);
        this.mRoundedRadius = fLIZIZ;
        this.mFoldWidth = mContainer.getMBarFoldWidth$minigame_ext_live_stream_release();
        this.mUnfoldWidth = mContainer.getMBarUnfoldWidth$minigame_ext_live_stream_release();
        GLiveUIUtil gLiveUIUtil = GLiveUIUtil.INSTANCE;
        this.mBarRoundedBg = gLiveUIUtil.createRoundedBg(Integer.MIN_VALUE, new float[]{fLIZIZ});
        this.mBarRectBg = gLiveUIUtil.createRoundedBg(Integer.MIN_VALUE, new float[]{fLIZIZ, fLIZIZ, fLIZIZ, fLIZIZ, 0.0f, 0.0f, 0.0f, 0.0f});
        BdpPool.runOnAsyncIfMain(new ALambdaS842S0100000_11(this, 328));
        textView2.setText("0");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(frameLayout, mContainer);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView, mContainer);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(imageView, mContainer);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView2, mContainer);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(imageView2, mContainer);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView3, mContainer);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(imageView3, mContainer);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, this);
        createUnfoldAnim();
        createFoldAnim();
    }
}
