package com.bytedance.minigame.merge.app.minigame.business.social.center.festival;

import X.C0XNL;
import Y.AUListenerS229S0100000_47;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public class LuckyBagFloatLayout extends RelativeLayout {
    public static final Long ANIMATION_DURATION = 250L;
    public int bottomMargin;
    public FestivalViewStatus curStatus;
    public int endMargin;
    public boolean hasDraw;
    public boolean hasRedDot;
    public int imgWidth;
    public ImageView mBagFloatView;
    public RelativeLayout.LayoutParams mBagLp;
    public ValueAnimator mLeftToMidAnimator;
    public ValueAnimator mRightToMidAnimator;
    public FestivalViewStatus preStatus;
    public int startMargin;
    public int topMargin;

    public boolean com_bytedance_minigame_merge_app_minigame_business_social_center_festival_LuckyBagFloatLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_minigame_merge_app_minigame_business_social_center_festival_LuckyBagFloatLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    /* renamed from: com.bytedance.minigame.merge.app.minigame.business.social.center.festival.LuckyBagFloatLayout$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {
        public static final /* synthetic */ int[] $SwitchMap$com$bytedance$minigame$merge$app$minigame$business$social$center$festival$FestivalViewStatus;

        static {
            int[] iArr = new int[FestivalViewStatus.values().length];
            $SwitchMap$com$bytedance$minigame$merge$app$minigame$business$social$center$festival$FestivalViewStatus = iArr;
            try {
                iArr[FestivalViewStatus.RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.cen.fes.LuckyBagFloatLayout$5", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$merge$app$minigame$business$social$center$festival$FestivalViewStatus[FestivalViewStatus.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.ap.mi.bu.so.cen.fes.LuckyBagFloatLayout$5", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$merge$app$minigame$business$social$center$festival$FestivalViewStatus[FestivalViewStatus.MIDDLE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.mi.me.ap.mi.bu.so.cen.fes.LuckyBagFloatLayout$5", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                $SwitchMap$com$bytedance$minigame$merge$app$minigame$business$social$center$festival$FestivalViewStatus[FestivalViewStatus.HIDE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.b.mi.me.ap.mi.bu.so.cen.fes.LuckyBagFloatLayout$5", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
        }
    }

    private void initAnimator() {
        ValueAnimator valueAnimator = new ValueAnimator();
        this.mLeftToMidAnimator = valueAnimator;
        Long l = ANIMATION_DURATION;
        valueAnimator.setDuration(l.longValue());
        this.mLeftToMidAnimator.setFloatValues(0.0f, 1.0f);
        this.mLeftToMidAnimator.addUpdateListener(new AUListenerS229S0100000_47(this, 2));
        TimonTransmit.android_animation_Animator_addListener(this.mLeftToMidAnimator, new Animator.AnimatorListener() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.center.festival.LuckyBagFloatLayout.3
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                LuckyBagFloatLayout luckyBagFloatLayout = LuckyBagFloatLayout.this;
                luckyBagFloatLayout.preStatus = luckyBagFloatLayout.curStatus;
            }
        });
        ValueAnimator valueAnimator2 = new ValueAnimator();
        this.mRightToMidAnimator = valueAnimator2;
        valueAnimator2.setDuration(l.longValue());
        this.mRightToMidAnimator.setFloatValues(0.0f, 1.0f);
        this.mRightToMidAnimator.addUpdateListener(new AUListenerS229S0100000_47(this, 3));
        TimonTransmit.android_animation_Animator_addListener(this.mRightToMidAnimator, new Animator.AnimatorListener() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.center.festival.LuckyBagFloatLayout.4
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                LuckyBagFloatLayout luckyBagFloatLayout = LuckyBagFloatLayout.this;
                luckyBagFloatLayout.preStatus = luckyBagFloatLayout.curStatus;
            }
        });
    }

    public LuckyBagFloatLayout(Context context) {
        super(context);
        this.imgWidth = -1;
        this.preStatus = FestivalViewStatus.RIGHT;
        this.curStatus = FestivalViewStatus.HIDE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initAnimator$2(ValueAnimator valueAnimator) {
        float fFloatValue;
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue instanceof Float) {
            fFloatValue = ((Float) animatedValue).floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        float fDip2Px = UIUtils.dip2Px(getContext(), 28.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 56.0f);
        gradientDrawable.setSize(iDip2Px, iDip2Px);
        gradientDrawable.setShape(0);
        float f = fFloatValue * fDip2Px;
        gradientDrawable.setCornerRadii(new float[]{f, f, fDip2Px, fDip2Px, fDip2Px, fDip2Px, f, f});
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57000000"));
        setBackground(gradientDrawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initAnimator$3(ValueAnimator valueAnimator) {
        float fFloatValue;
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue instanceof Float) {
            fFloatValue = ((Float) animatedValue).floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        float fDip2Px = UIUtils.dip2Px(getContext(), 28.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 56.0f);
        gradientDrawable.setSize(iDip2Px, iDip2Px);
        gradientDrawable.setShape(0);
        float f = fFloatValue * fDip2Px;
        gradientDrawable.setCornerRadii(new float[]{fDip2Px, fDip2Px, f, f, f, f, fDip2Px, fDip2Px});
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57000000"));
        setBackground(gradientDrawable);
    }

    public LuckyBagFloatLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.imgWidth = -1;
        this.preStatus = FestivalViewStatus.RIGHT;
        this.curStatus = FestivalViewStatus.HIDE;
    }

    public void afterInit(final FestivalViewStatus festivalViewStatus, final float f) {
        this.mBagFloatView.setVisibility(0);
        this.mBagLp = (RelativeLayout.LayoutParams) this.mBagFloatView.getLayoutParams();
        initAnimator();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.center.festival.LuckyBagFloatLayout.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(LuckyBagFloatLayout.this.getViewTreeObserver(), this);
                LuckyBagFloatLayout luckyBagFloatLayout = LuckyBagFloatLayout.this;
                luckyBagFloatLayout.hasDraw = true;
                luckyBagFloatLayout.startMargin = (int) UIUtils.dip2Px(luckyBagFloatLayout.getContext().getApplicationContext(), 7.0f);
                LuckyBagFloatLayout luckyBagFloatLayout2 = LuckyBagFloatLayout.this;
                luckyBagFloatLayout2.endMargin = (int) UIUtils.dip2Px(luckyBagFloatLayout2.getContext().getApplicationContext(), 2.0f);
                LuckyBagFloatLayout luckyBagFloatLayout3 = LuckyBagFloatLayout.this;
                luckyBagFloatLayout3.topMargin = (int) UIUtils.dip2Px(luckyBagFloatLayout3.getContext().getApplicationContext(), 7.0f);
                LuckyBagFloatLayout luckyBagFloatLayout4 = LuckyBagFloatLayout.this;
                luckyBagFloatLayout4.bottomMargin = (int) UIUtils.dip2Px(luckyBagFloatLayout4.getContext().getApplicationContext(), 7.0f);
                LuckyBagFloatLayout luckyBagFloatLayout5 = LuckyBagFloatLayout.this;
                int width = luckyBagFloatLayout5.mBagFloatView.getWidth();
                LuckyBagFloatLayout luckyBagFloatLayout6 = LuckyBagFloatLayout.this;
                luckyBagFloatLayout5.imgWidth = width + luckyBagFloatLayout6.startMargin + luckyBagFloatLayout6.endMargin;
                luckyBagFloatLayout6.changeLayout(festivalViewStatus, luckyBagFloatLayout6.hasRedDot, true);
                if (!(LuckyBagFloatLayout.this.getParent() instanceof View)) {
                    return;
                }
                int width2 = ((View) LuckyBagFloatLayout.this.getParent()).getWidth();
                LuckyBagFloatLayout.this.setY(((View) LuckyBagFloatLayout.this.getParent()).getHeight() * f);
                if (AnonymousClass5.$SwitchMap$com$bytedance$minigame$merge$app$minigame$business$social$center$festival$FestivalViewStatus[festivalViewStatus.ordinal()] != 1) {
                    LuckyBagFloatLayout.this.setX(0.0f);
                } else {
                    LuckyBagFloatLayout.this.setX(width2 - r1.imgWidth);
                }
            }
        });
    }

    public static boolean com_bytedance_minigame_merge_app_minigame_business_social_center_festival_LuckyBagFloatLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LuckyBagFloatLayout luckyBagFloatLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(luckyBagFloatLayout.com_bytedance_minigame_merge_app_minigame_business_social_center_festival_LuckyBagFloatLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, luckyBagFloatLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.bu.so.cen.fes.LuckyBagFloatLayout", "com_bytedance_minigame_merge_app_minigame_business_social_center_festival_LuckyBagFloatLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LuckyBagFloatLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.imgWidth = -1;
        this.preStatus = FestivalViewStatus.RIGHT;
        this.curStatus = FestivalViewStatus.HIDE;
    }

    public void changeLayout(FestivalViewStatus festivalViewStatus, boolean z, boolean z2) {
        if (!this.hasDraw) {
            this.hasRedDot = z;
            return;
        }
        if (z2 || this.preStatus != festivalViewStatus) {
            this.curStatus = festivalViewStatus;
            int i = AnonymousClass5.$SwitchMap$com$bytedance$minigame$merge$app$minigame$business$social$center$festival$FestivalViewStatus[festivalViewStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            this.mBagFloatView.setVisibility(4);
                            setBackground(null);
                        }
                    } else {
                        this.mBagLp.setMargins(this.startMargin, this.topMargin, this.endMargin, this.bottomMargin);
                        if (z2) {
                            setBackground(getContext().getApplicationContext().getDrawable(R.drawable.__res_0x7f0847bc));
                        } else if (this.preStatus == FestivalViewStatus.LEFT && !this.mLeftToMidAnimator.isRunning()) {
                            this.mLeftToMidAnimator.start();
                        } else if (this.preStatus == FestivalViewStatus.RIGHT && !this.mRightToMidAnimator.isRunning()) {
                            this.mRightToMidAnimator.start();
                        }
                    }
                } else {
                    this.mBagLp.setMargins(this.endMargin, this.topMargin, this.startMargin, this.bottomMargin);
                    if (z2) {
                        setBackground(getContext().getApplicationContext().getDrawable(R.drawable.__res_0x7f0847bb));
                    } else if (!this.mLeftToMidAnimator.isRunning()) {
                        this.mLeftToMidAnimator.reverse();
                    }
                }
            } else {
                this.mBagLp.setMargins(this.startMargin, this.topMargin, this.endMargin, this.bottomMargin);
                if (z2) {
                    setBackground(getContext().getApplicationContext().getDrawable(R.drawable.__res_0x7f0847bd));
                } else if (!this.mRightToMidAnimator.isRunning()) {
                    this.mRightToMidAnimator.reverse();
                }
            }
            updateViewLayout(this.mBagFloatView, this.mBagLp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$init$1(LottieAnimationView lottieAnimationView, FestivalViewStatus festivalViewStatus, float f, ShowFloatBallCallback showFloatBallCallback, LottieComposition lottieComposition) {
        lottieAnimationView.setComposition(lottieComposition);
        lottieAnimationView.setRepeatCount(-1);
        lottieAnimationView.playAnimation();
        afterInit(festivalViewStatus, f);
        showFloatBallCallback.onSuccess();
    }

    public void init(final FestivalViewStatus festivalViewStatus, final float f, String str, String str2, final ShowFloatBallCallback showFloatBallCallback) {
        if ("lottie".equals(str2)) {
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qy__res_0x7f0a704d);
            this.mBagFloatView = imageView;
            final LottieAnimationView lottieAnimationView = (LottieAnimationView) imageView;
            LottieTask<LottieComposition> lottieTaskFromUrl = LottieCompositionFactory.fromUrl(getContext(), str);
            lottieTaskFromUrl.addFailureListener(new LottieListener() { // from class: X.1C1P
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    showFloatBallCallback.onFail("load lottie animation failed");
                }
            });
            lottieTaskFromUrl.addListener(new LottieListener() { // from class: X.1C1O
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    this.LIZ.lambda$init$1(lottieAnimationView, festivalViewStatus, f, showFloatBallCallback, (LottieComposition) obj);
                }
            });
            return;
        }
        this.mBagFloatView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qy9);
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(str);
        bdpLoadImageOptions.into(this.mBagFloatView);
        bdpLoadImageOptions.bitmapLoadCallBack = new BdpBitmapLoadCallback() { // from class: com.bytedance.minigame.merge.app.minigame.business.social.center.festival.LuckyBagFloatLayout.1
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public void onSuccess() {
                LuckyBagFloatLayout.this.afterInit(festivalViewStatus, f);
                showFloatBallCallback.onSuccess();
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public void onFail(Exception exc) {
                showFloatBallCallback.onFail("load image failed");
            }
        };
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions);
    }
}
