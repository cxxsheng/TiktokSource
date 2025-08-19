package com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene;

import X.AbstractC21352718aY;
import X.C01AM;
import X.C21376518eO;
import X.C2233408iH;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashMask;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewSdkStyleWrapper;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ad.splash.button.ripple.RippleView;
import com.ss.android.ad.splash.button.ripple.SplashRippleButton;
import com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton;
import com.ss.android.ad.splash.goods.card.SplashGoodsCardsContainerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.animatorkit.animator.RangeFloatAnimator;
import com.ss.android.ugc.aweme.ad.base.animatorkit.animator.RangeIntAnimator;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.uikit.animator.CubicBezierInterpolator;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS267S0300000_44;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public abstract class TopViewSdkTransitAnimeRegistry {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TopViewSdkTransitAnimeRegistry[] $VALUES;
    public static final TopViewSdkTransitAnimeRegistry BUTTON_ICON;
    public static final TopViewSdkTransitAnimeRegistry DEFAULT;
    public static final TopViewSdkTransitAnimeRegistry ECOMMERCE_CIRCLE;
    public static final TopViewSdkTransitAnimeRegistry EC_GOODS_CARD;
    public static final TopViewSdkTransitAnimeRegistry GOODS_DISPLAY;
    public static final TopViewSdkTransitAnimeRegistry NORMAL_SLIDE;
    public static final TopViewSdkTransitAnimeRegistry SLIDE;
    public static final TopViewSdkTransitAnimeRegistry TOP_LIVE_DIRECT;

    public TopViewSdkTransitAnimeRegistry() {
        throw null;
    }

    public static EnumEntries<TopViewSdkTransitAnimeRegistry> getEntries() {
        return $ENTRIES;
    }

    public abstract AbstractC21352718aY createTransitAnime(TopViewSdkStyleWrapper topViewSdkStyleWrapper);

    public abstract boolean isAvailable(Aweme aweme);

    public static TopViewSdkTransitAnimeRegistry[] values() {
        return (TopViewSdkTransitAnimeRegistry[]) $VALUES.clone();
    }

    static {
        TopViewSdkTransitAnimeRegistry topViewSdkTransitAnimeRegistry = new TopViewSdkTransitAnimeRegistry("ECOMMERCE_CIRCLE", 0) { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry.ECOMMERCE_CIRCLE
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry
            public AbstractC21352718aY createTransitAnime(final TopViewSdkStyleWrapper wrapper) {
                Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                return new AbstractC21352718aY(wrapper) { // from class: X.08iE
                    public final TopViewSdkStyleWrapper LIZLLL;

                    @Override // X.AbstractC21352718aY
                    public final long LIZIZ() {
                        return 680L;
                    }

                    @Override // X.AbstractC21352718aY
                    public final long LIZJ() {
                        return 430L;
                    }

                    @Override // X.AbstractC21352718aY
                    public final String LJ() {
                        return "EcommerceCircleTransitAnime";
                    }

                    {
                        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                        this.LIZLLL = wrapper;
                    }

                    @Override // X.AbstractC21352718aY
                    public final boolean LJFF(C18Y5 styleContext) {
                        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
                        C18ZZ c18zzLIZJ = this.LIZLLL.LIZJ();
                        View viewLIZ = null;
                        if (c18zzLIZJ != null) {
                            viewLIZ = c18zzLIZJ.LIZ();
                        }
                        if ((viewLIZ instanceof SplashRippleButton) && viewLIZ != null) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.AbstractC21352718aY
                    public final boolean LJIIIIZZ(C18Y5 styleContext) {
                        View viewLIZ;
                        SplashRippleButton splashRippleButton;
                        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
                        C18ZZ c18zzLIZJ = this.LIZLLL.LIZJ();
                        if (c18zzLIZJ != null) {
                            viewLIZ = c18zzLIZJ.LIZ();
                        } else {
                            viewLIZ = null;
                        }
                        if (viewLIZ instanceof SplashRippleButton) {
                            splashRippleButton = (SplashRippleButton) viewLIZ;
                        } else {
                            splashRippleButton = null;
                        }
                        if (splashRippleButton == null) {
                            LIZ(styleContext, 21502, "button null", true);
                            return false;
                        }
                        InterfaceC21376618eP interfaceC21376618ePLJIILL = SplashAdServices.getSplashServiceV2().LJIILL();
                        if (interfaceC21376618ePLJIILL == null) {
                            LIZ(styleContext, 21505, "animComponent null", true);
                            return false;
                        }
                        final Rect rectLJIJ = interfaceC21376618ePLJIILL.LJIJ(new C2234208iP(false, false));
                        if (CommonAdDataBaseUtils.LJJLIIIJLLLLLLLZ(styleContext.LIZIZ)) {
                            Context context = styleContext.LIZ.getContext();
                            rectLJIJ.right = (int) (rectLJIJ.right - UIUtils.dip2Px(context, 8.0f));
                            rectLJIJ.top = (int) (rectLJIJ.top + UIUtils.dip2Px(context, 12.0f));
                            rectLJIJ.left = (int) (rectLJIJ.right - UIUtils.dip2Px(context, 86.0f));
                            rectLJIJ.bottom = (int) (rectLJIJ.bottom - UIUtils.dip2Px(context, 12.0f));
                        }
                        AwemeSplashMask awemeSplashMask = styleContext.LIZ;
                        C08M2 transitionRingView = splashRippleButton.getTransitionRingView();
                        SplashAdLogger splashAdLogger = SplashAdLogger.TRANSIT;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(transitionRingView.getWidth());
                        sb.append(' ');
                        sb.append(transitionRingView.getHeight());
                        sb.append(' ');
                        sb.append(transitionRingView.getMeasuredWidth());
                        sb.append(' ');
                        sb.append(transitionRingView.getMeasuredHeight());
                        splashAdLogger.d("EcommerceCircleTransitAnime", StringBuilderCache.release(sb));
                        final int radius = (int) ((transitionRingView.getRadius() * 2) + transitionRingView.getStrokeWidth());
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(radius, radius);
                        layoutParams.leftMargin = (awemeSplashMask.getWidth() - radius) / 2;
                        layoutParams.topMargin = awemeSplashMask.getHeight() - (radius - ((int) UIUtils.dip2Px(awemeSplashMask.getContext(), 86.0f)));
                        ViewParent parent = transitionRingView.getParent();
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, transitionRingView);
                        Context context2 = awemeSplashMask.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        final C08M2 c08m2 = new C08M2(context2, transitionRingView.getRadius(), "");
                        C08M2.LIZIZ(c08m2, transitionRingView.getRadius(), 1.0f, transitionRingView.getStrokeWidth(), false, 8);
                        awemeSplashMask.addView(c08m2, layoutParams);
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                        valueAnimatorOfFloat.setDuration(190L);
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(splashRippleButton, 22));
                        final SplashRippleButton splashRippleButton2 = splashRippleButton;
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.08GH
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                SplashRippleButton splashRippleButton3 = splashRippleButton2;
                                splashRippleButton3.stop();
                                splashRippleButton3.setBackground(null);
                                LinearLayout linearLayout = splashRippleButton3.q;
                                if (linearLayout != null) {
                                    linearLayout.setVisibility(8);
                                }
                                RippleView rippleView = splashRippleButton3.p;
                                if (rippleView != null) {
                                    rippleView.stop();
                                    rippleView.setVisibility(8);
                                }
                                final C2233108iE c2233108iE = this;
                                Rect rect = rectLJIJ;
                                final C08M2 c08m22 = c08m2;
                                final int i = radius;
                                c2233108iE.getClass();
                                AnimatorSet animatorSet = new AnimatorSet();
                                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                                valueAnimatorOfFloat2.setDuration(370L);
                                ViewGroup.LayoutParams layoutParams2 = c08m22.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                final int i2 = ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
                                ViewGroup.LayoutParams layoutParams3 = c08m22.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                final int i3 = ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin;
                                final int iHeight = rect.height() - i;
                                final int iWidth = rect.width() - i;
                                final int left = rect.left - c08m22.getLeft();
                                final int top = rect.top - c08m22.getTop();
                                C08M2.LIZIZ(c08m22, 0.0f, 0.0f, 0.0f, true, 7);
                                valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.07y6
                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator it) {
                                        ViewGroup.MarginLayoutParams marginLayoutParams;
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        Object animatedValue = it.getAnimatedValue();
                                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                        float fFloatValue = ((Float) animatedValue).floatValue();
                                        float f = i + (iHeight * fFloatValue);
                                        float f2 = i + (iWidth * fFloatValue);
                                        float f3 = i2 + (left * fFloatValue);
                                        float f4 = i3 + (top * fFloatValue);
                                        ViewGroup.LayoutParams layoutParams4 = c08m22.getLayoutParams();
                                        if (layoutParams4 != null) {
                                            layoutParams4.height = (int) f;
                                            layoutParams4.width = (int) f2;
                                        }
                                        boolean z = layoutParams4 instanceof ViewGroup.MarginLayoutParams;
                                        if (z) {
                                            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4;
                                            if (marginLayoutParams2 != null) {
                                                marginLayoutParams2.leftMargin = (int) f3;
                                            }
                                            if (z && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                                                marginLayoutParams.topMargin = (int) f4;
                                            }
                                        }
                                        c08m22.requestLayout();
                                        SplashAdLogger splashAdLogger2 = SplashAdLogger.SHOW;
                                        getClass();
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("height is ");
                                        sb2.append((int) f);
                                        sb2.append(" av ");
                                        sb2.append(fFloatValue);
                                        sb2.append(", translationX ");
                                        sb2.append(c08m22);
                                        sb2.append(".translationX, translationY ");
                                        sb2.append(c08m22);
                                        sb2.append(".translationY");
                                        splashAdLogger2.d("EcommerceCircleTransitAnime", StringBuilderCache.release(sb2));
                                    }
                                });
                                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(c08m22.getRadius(), C2198208cb.LIZIZ(c08m22.getContext(), 5.0f));
                                valueAnimatorOfFloat3.setDuration(120L);
                                valueAnimatorOfFloat3.addUpdateListener(new AUListenerS192S0100000_4(c08m22, 23));
                                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(c08m22.getOpacity(), 0.0f);
                                valueAnimatorOfFloat4.setDuration(200L);
                                valueAnimatorOfFloat4.addUpdateListener(new AUListenerS192S0100000_4(c08m22, 24));
                                animatorSet.playSequentially(valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                                animatorSet.start();
                            }
                        });
                        valueAnimatorOfFloat.start();
                        return true;
                    }
                };
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry
            public boolean isAvailable(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return CommonAdDataBaseUtils.LJJJJZI(aweme);
            }
        };
        ECOMMERCE_CIRCLE = topViewSdkTransitAnimeRegistry;
        TopViewSdkTransitAnimeRegistry topViewSdkTransitAnimeRegistry2 = new TopViewSdkTransitAnimeRegistry("GOODS_DISPLAY", 1) { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry.GOODS_DISPLAY
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry
            public AbstractC21352718aY createTransitAnime(TopViewSdkStyleWrapper wrapper) {
                Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                return new GoodsDisplayTransitAnime(wrapper);
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry
            public boolean isAvailable(Aweme aweme) {
                AwemeSplashInfo.TransitInfo transitInfo;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme);
                if (awemeSplashInfoLJIILLIIL != null && (transitInfo = awemeSplashInfoLJIILLIIL.getTransitInfo()) != null && transitInfo.isGoodsDisplay()) {
                    return true;
                }
                return false;
            }
        };
        GOODS_DISPLAY = topViewSdkTransitAnimeRegistry2;
        TopViewSdkTransitAnimeRegistry topViewSdkTransitAnimeRegistry3 = new TopViewSdkTransitAnimeRegistry("BUTTON_ICON", 2) { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry.BUTTON_ICON
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry
            public AbstractC21352718aY createTransitAnime(TopViewSdkStyleWrapper wrapper) {
                Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                return new ButtonIconTransitAnime(wrapper);
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry
            public boolean isAvailable(Aweme aweme) {
                AwemeSplashInfo.TransitInfo transitInfo;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme);
                if (awemeSplashInfoLJIILLIIL != null && (transitInfo = awemeSplashInfoLJIILLIIL.getTransitInfo()) != null && transitInfo.isButtonIcon()) {
                    return true;
                }
                return false;
            }
        };
        BUTTON_ICON = topViewSdkTransitAnimeRegistry3;
        TopViewSdkTransitAnimeRegistry topViewSdkTransitAnimeRegistry4 = new TopViewSdkTransitAnimeRegistry("SLIDE", 3) { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry.SLIDE
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry
            public AbstractC21352718aY createTransitAnime(final TopViewSdkStyleWrapper wrapper) {
                Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                return new AbstractC21352718aY(wrapper) { // from class: X.14BW
                    public final TopViewSdkStyleWrapper LIZLLL;

                    @Override // X.AbstractC21352718aY
                    public final String LJ() {
                        return "NewSlideStyleTransitAnime";
                    }

                    @Override // X.AbstractC21352718aY
                    public final boolean LJFF(C18Y5 styleContext) {
                        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
                        return true;
                    }

                    @Override // X.AbstractC21352718aY
                    public final boolean LJIIIIZZ(C18Y5 styleContext) {
                        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
                        return true;
                    }

                    {
                        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                        this.LIZLLL = wrapper;
                    }

                    @Override // X.AbstractC21352718aY
                    public final boolean LJIIIZ(C18Y5 styleContext) {
                        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
                        C18ZZ c18zzLIZJ = this.LIZLLL.LIZJ();
                        if (c18zzLIZJ != null && c18zzLIZJ.LIZIZ != -1) {
                            return new C2233408iH().LJIIIZ(styleContext);
                        }
                        return new C20263014Af().LJIIIZ(styleContext);
                    }
                };
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry
            public boolean isAvailable(Aweme aweme) {
                AwemeSplashInfo.NewStyleInfo newStyleInfo;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme);
                if (awemeSplashInfoLJIILLIIL == null || (newStyleInfo = awemeSplashInfoLJIILLIIL.getNewStyleInfo()) == null) {
                    return false;
                }
                return newStyleInfo.isNewSlideStyle();
            }
        };
        SLIDE = topViewSdkTransitAnimeRegistry4;
        TopViewSdkTransitAnimeRegistry topViewSdkTransitAnimeRegistry5 = new TopViewSdkTransitAnimeRegistry("NORMAL_SLIDE", 4) { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry.NORMAL_SLIDE
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry
            public AbstractC21352718aY createTransitAnime(TopViewSdkStyleWrapper wrapper) {
                Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                return new C2233408iH();
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry
            public boolean isAvailable(Aweme aweme) {
                AwemeSplashInfo.NewStyleInfo newStyleInfo;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme);
                if (awemeSplashInfoLJIILLIIL == null || (newStyleInfo = awemeSplashInfoLJIILLIIL.getNewStyleInfo()) == null) {
                    return false;
                }
                return newStyleInfo.isNormalSlideStyle();
            }
        };
        NORMAL_SLIDE = topViewSdkTransitAnimeRegistry5;
        TopViewSdkTransitAnimeRegistry topViewSdkTransitAnimeRegistry6 = new TopViewSdkTransitAnimeRegistry("EC_GOODS_CARD", 5) { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry.EC_GOODS_CARD
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry
            public AbstractC21352718aY createTransitAnime(final TopViewSdkStyleWrapper wrapper) {
                Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                return new AbstractC21352718aY(wrapper) { // from class: X.08iF
                    public final TopViewSdkStyleWrapper LIZLLL;

                    @Override // X.AbstractC21352718aY
                    public final String LJ() {
                        return "EcGoodsCardsTransitAnime";
                    }

                    {
                        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                        this.LIZLLL = wrapper;
                    }

                    @Override // X.AbstractC21352718aY
                    public final boolean LJFF(C18Y5 styleContext) {
                        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
                        C18ZZ c18zzLIZJ = this.LIZLLL.LIZJ();
                        ViewGroup viewGroupLIZIZ = null;
                        if (c18zzLIZJ != null) {
                            viewGroupLIZIZ = c18zzLIZJ.LIZIZ();
                        }
                        if ((viewGroupLIZIZ instanceof SplashGoodsCardsContainerView) && viewGroupLIZIZ != null) {
                            return true;
                        }
                        return false;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:42:0x00b8  */
                    /* JADX WARN: Removed duplicated region for block: B:48:0x00c9 A[PHI: r6
                      0x00c9: PHI (r6v3 int) = (r6v2 int), (r6v5 int) binds: [B:46:0x00c6, B:38:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // X.AbstractC21352718aY
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean LJIIIIZZ(final X.C18Y5 r14) {
                        /*
                            r13 = this;
                            java.lang.String r0 = "styleContext"
                            r9 = r14
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                            r5 = r13
                            com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.helper.TopViewSdkStyleWrapper r0 = r5.LIZLLL
                            X.18ZZ r0 = r0.LIZJ()
                            r4 = 0
                            if (r0 == 0) goto L20
                            android.view.ViewGroup r12 = r0.LIZIZ()
                        L14:
                            boolean r0 = r12 instanceof com.ss.android.ad.splash.goods.card.SplashGoodsCardsContainerView
                            if (r0 == 0) goto L1e
                            com.ss.android.ad.splash.goods.card.SplashGoodsCardsContainerView r12 = (com.ss.android.ad.splash.goods.card.SplashGoodsCardsContainerView) r12
                        L1a:
                            r8 = 0
                            if (r12 != 0) goto L22
                            return r8
                        L1e:
                            r12 = r4
                            goto L1a
                        L20:
                            r12 = r4
                            goto L14
                        L22:
                            java.util.HashMap r10 = r12.getThreeGoodsCardsViewList()
                            boolean r0 = r10.isEmpty()
                            r2 = 1
                            if (r0 == 0) goto L35
                            r1 = 21502(0x53fe, float:3.0131E-41)
                            java.lang.String r0 = "goods cards container null"
                            r5.LIZ(r9, r1, r0, r2)
                            return r8
                        L35:
                            java.util.Map<java.lang.String, android.graphics.Rect> r11 = X.C2233308iG.LIZ
                            int r1 = r11.size()
                            int r0 = r10.size()
                            if (r1 == r0) goto L5b
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "params illegal: "
                            r1.append(r0)
                            int r0 = r11.size()
                            r1.append(r0)
                            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            r0 = 21507(0x5403, float:3.0138E-41)
                            r5.LIZ(r9, r0, r1, r2)
                            return r8
                        L5b:
                            androidx.fragment.app.Fragment r3 = r9.LJ
                            r1 = 0
                            r0 = 1
                            androidx.lifecycle.ViewModelProvider r1 = X.C951690alQ.LIZ(r3, r1, r0)
                            if (r1 == 0) goto L78
                            java.lang.Class<X.0qvO> r0 = X.C1572910qvO.class
                            androidx.lifecycle.ViewModel r0 = r1.get(r0)
                            X.0qvO r0 = (X.C1572910qvO) r0
                            if (r0 == 0) goto L78
                            com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData<java.lang.Boolean> r1 = r0.B
                            if (r1 == 0) goto L78
                            java.lang.Boolean r0 = java.lang.Boolean.TRUE
                            r1.setValue(r0)
                        L78:
                            android.view.ViewGroup r1 = r9.LIZLLL
                            r0 = 2131399017(0x7f0a9169, float:1.8418848E38)
                            android.view.View r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
                            com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashServiceV2 r0 = com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices.getSplashServiceV2()
                            X.18eP r1 = r0.LJIILL()
                            if (r3 != 0) goto L95
                            if (r1 != 0) goto La2
                            r1 = 21504(0x5400, float:3.0134E-41)
                            java.lang.String r0 = "rifle container null"
                            r5.LIZ(r9, r1, r0, r2)
                            return r8
                        L95:
                            int r6 = r3.getLeft()
                            int r7 = r3.getTop()
                            int r8 = r3.getRight()
                            goto Lba
                        La2:
                            android.graphics.Rect r0 = r1.LJIJ(r4)
                            if (r0 == 0) goto Lc5
                            int r6 = r0.left
                        Laa:
                            android.graphics.Rect r0 = r1.LJIJ(r4)
                            if (r0 == 0) goto Lc9
                            int r7 = r0.top
                        Lb2:
                            android.graphics.Rect r0 = r1.LJIJ(r4)
                            if (r0 == 0) goto Lba
                            int r8 = r0.right
                        Lba:
                            X.08iC r4 = new X.08iC
                            r4.<init>()
                            r0 = 0
                            com.ss.android.ugc.aweme.base.utils.ThreadUtils.LIZJ(r0, r4)
                            return r2
                        Lc5:
                            r6 = 0
                            if (r1 == 0) goto Lc9
                            goto Laa
                        Lc9:
                            r7 = 0
                            if (r1 == 0) goto Lba
                            goto Lb2
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2233208iF.LJIIIIZZ(X.18Y5):boolean");
                    }

                    @Override // X.AbstractC21352718aY
                    public final void LIZ(C18Y5 styleContext, int i, String str, boolean z) {
                        C1572910qvO c1572910qvO;
                        QArchLiveData<Boolean> qArchLiveData;
                        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
                        super.LIZ(styleContext, i, str, z);
                        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(styleContext.LJ, null, true);
                        if (viewModelProviderLIZ != null && (c1572910qvO = (C1572910qvO) viewModelProviderLIZ.get(C1572910qvO.class)) != null && (qArchLiveData = c1572910qvO.B) != null) {
                            qArchLiveData.setValue(Boolean.FALSE);
                        }
                    }
                };
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry
            public boolean isAvailable(Aweme aweme) {
                AwemeSplashInfo.NewStyleInfo newStyleInfo;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme);
                if (awemeSplashInfoLJIILLIIL == null || (newStyleInfo = awemeSplashInfoLJIILLIIL.getNewStyleInfo()) == null) {
                    return false;
                }
                return newStyleInfo.isGoodsCardStyle();
            }
        };
        EC_GOODS_CARD = topViewSdkTransitAnimeRegistry6;
        TopViewSdkTransitAnimeRegistry topViewSdkTransitAnimeRegistry7 = new TopViewSdkTransitAnimeRegistry("TOP_LIVE_DIRECT", 6) { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry.TOP_LIVE_DIRECT
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry
            public AbstractC21352718aY createTransitAnime(final TopViewSdkStyleWrapper helper) {
                Intrinsics.checkNotNullParameter(helper, "helper");
                return new AbstractC21352718aY(helper) { // from class: X.08iJ
                    public final TopViewSdkStyleWrapper LIZLLL;

                    @Override // X.AbstractC21352718aY
                    public final long LIZJ() {
                        return 1000L;
                    }

                    @Override // X.AbstractC21352718aY
                    public final String LJ() {
                        return "TopLiveDirectOptTransitAnime";
                    }

                    @Override // X.AbstractC21352718aY
                    public final boolean LJFF(C18Y5 styleContext) {
                        Intrinsics.checkNotNullParameter(styleContext, "styleContext");
                        return true;
                    }

                    {
                        Intrinsics.checkNotNullParameter(helper, "helper");
                        this.LIZLLL = helper;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
                    @Override // X.AbstractC21352718aY
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean LJIIIIZZ(X.C18Y5 r11) {
                        /*
                            Method dump skipped, instructions count: 272
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2233608iJ.LJIIIIZZ(X.18Y5):boolean");
                    }
                };
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry
            public boolean isAvailable(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return CommonAdDataBaseUtils.LJJLIIIJLJLI(aweme);
            }
        };
        TOP_LIVE_DIRECT = topViewSdkTransitAnimeRegistry7;
        TopViewSdkTransitAnimeRegistry topViewSdkTransitAnimeRegistry8 = new TopViewSdkTransitAnimeRegistry("DEFAULT", 7) { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry.DEFAULT
            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry
            public boolean isAvailable(Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                return true;
            }

            @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewSdkTransitAnimeRegistry
            public AbstractC21352718aY createTransitAnime(final TopViewSdkStyleWrapper wrapper) {
                Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                boolean z = C01AM.LIZ;
                if (C01AM.LIZ) {
                    return new AbstractC21352718aY(wrapper) { // from class: X.18eN
                        public final TopViewSdkStyleWrapper LIZLLL;

                        @Override // X.AbstractC21352718aY
                        public final String LJ() {
                            return "ButtonTransitAnime";
                        }

                        {
                            Intrinsics.checkNotNullParameter(wrapper, "helper");
                            this.LIZLLL = wrapper;
                        }

                        @Override // X.AbstractC21352718aY
                        public final boolean LJFF(C18Y5 styleContext) {
                            AwemeSplashInfo.ClickArea clickArea;
                            View viewLIZ;
                            AwemeRawAd awemeRawAdLIZIZ;
                            AwemeSplashInfo splashInfo;
                            Intrinsics.checkNotNullParameter(styleContext, "styleContext");
                            Context context = styleContext.LIZ.getContext();
                            View view = null;
                            if (!(context instanceof Activity)) {
                                context = null;
                            }
                            Aweme aweme = styleContext.LIZIZ;
                            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null) {
                                clickArea = splashInfo.getClickArea();
                            } else {
                                clickArea = null;
                            }
                            C18ZZ c18zzLIZJ = this.LIZLLL.LIZJ();
                            if (c18zzLIZJ != null) {
                                viewLIZ = c18zzLIZJ.LIZ();
                            } else {
                                viewLIZ = null;
                            }
                            if (viewLIZ instanceof NormalAdButton) {
                                view = viewLIZ;
                            }
                            InterfaceC21376618eP interfaceC21376618ePLJIILL = SplashAdServices.getSplashServiceV2().LJIILL();
                            if (context != null && clickArea != null && clickArea.getStyleEdition() != 0 && view != null && interfaceC21376618ePLJIILL != null) {
                                return true;
                            }
                            return false;
                        }

                        @Override // X.AbstractC21352718aY
                        public final boolean LJIIIIZZ(C18Y5 styleContext) {
                            AwemeSplashInfo.ClickArea clickArea;
                            InterfaceC21376618eP interfaceC21376618ePLJIILL;
                            NormalAdButton normalAdButton;
                            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                            ValueAnimator valueAnimator;
                            AwemeSplashInfo splashInfo;
                            AwemeSplashInfo.ClickArea clickArea2;
                            C18ZZ c18zzLIZJ;
                            AwemeRawAd awemeRawAdLIZIZ;
                            AwemeSplashInfo splashInfo2;
                            Intrinsics.checkNotNullParameter(styleContext, "styleContext");
                            Aweme aweme = styleContext.LIZIZ;
                            View viewLIZ = null;
                            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (splashInfo2 = awemeRawAdLIZIZ.getSplashInfo()) != null) {
                                clickArea = splashInfo2.getClickArea();
                            } else {
                                clickArea = null;
                            }
                            if (clickArea == null || (interfaceC21376618ePLJIILL = SplashAdServices.getSplashServiceV2().LJIILL()) == null) {
                                return false;
                            }
                            Rect rectLJIJ = interfaceC21376618ePLJIILL.LJIJ(new C2234208iP(false, false));
                            if (rectLJIJ.width() <= 0 || rectLJIJ.height() <= 0) {
                                return false;
                            }
                            if (CommonAdDataBaseUtils.LJJLIIIJLLLLLLLZ(aweme)) {
                                int iHeight = (rectLJIJ.height() - UnitUtils.dp2px(28.0d)) / 2;
                                int iDp2px = UnitUtils.dp2px(8.0d);
                                Rect rect = new Rect();
                                rect.right = rectLJIJ.right - iDp2px;
                                rect.left = (rectLJIJ.right - UnitUtils.dp2px(78.0d)) - iDp2px;
                                rect.top = rectLJIJ.top + iHeight;
                                rect.bottom = rectLJIJ.bottom - iHeight;
                                rectLJIJ = rect;
                            }
                            TopViewSdkStyleWrapper topViewSdkStyleWrapper = this.LIZLLL;
                            if (topViewSdkStyleWrapper != null && (c18zzLIZJ = topViewSdkStyleWrapper.LIZJ()) != null) {
                                viewLIZ = c18zzLIZJ.LIZ();
                            }
                            if (!(viewLIZ instanceof NormalAdButton) || (normalAdButton = (NormalAdButton) viewLIZ) == null) {
                                return false;
                            }
                            AwemeSplashMask awemeSplashMask = styleContext.LIZ;
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(C1365060lW9.LIZJ(rectLJIJ, normalAdButton, awemeSplashMask));
                            if (CommonAdDataBaseUtils.LJJZZI(aweme) && CommonAdDataBaseUtils.LJLJJLL(aweme)) {
                                normalAdButton.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(CommonAdDataBaseUtils.LJIIJ(aweme)));
                            } else {
                                int[] iArr = new int[2];
                                iArr[0] = C21342318Xi.LJIIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(awemeSplashMask.getContext(), R.color.__res_0x7f060572), clickArea.getBackgroundColor());
                                Context context = awemeSplashMask.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                if (SplashAdServices.LIZIZ().LIZ(aweme)) {
                                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = SplashAdServices.LIZIZ().LJ(aweme);
                                } else if (CommonAdDataBaseUtils.LJJLJ(aweme)) {
                                    if (CommonAdDataBaseUtils.LJJZ(aweme)) {
                                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06056f);
                                    } else {
                                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060570);
                                    }
                                } else {
                                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060571);
                                }
                                iArr[1] = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                                RangeIntAnimator rangeIntAnimator = new RangeIntAnimator(iArr, new ALambdaS904S0100000_20(normalAdButton, 82));
                                ArgbEvaluator argbEvaluator = new ArgbEvaluator();
                                Animator animator = rangeIntAnimator.LIZIZ;
                                if ((animator instanceof ValueAnimator) && (valueAnimator = (ValueAnimator) animator) != null) {
                                    valueAnimator.setEvaluator(argbEvaluator);
                                }
                                arrayList.add(rangeIntAnimator);
                            }
                            float[] fArr = new float[2];
                            int measuredHeight = normalAdButton.getMeasuredHeight();
                            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                            if (awemeRawAdLIZIZ2 != null && (splashInfo = awemeRawAdLIZIZ2.getSplashInfo()) != null && (clickArea2 = splashInfo.getClickArea()) != null) {
                                measuredHeight = Math.max(measuredHeight, (int) C2198208cb.LIZIZ(normalAdButton.getContext(), clickArea2.getButtonHeight()));
                            }
                            fArr[0] = measuredHeight / 2.0f;
                            fArr[1] = UnitUtils.dp2px(2.0d);
                            RangeFloatAnimator rangeFloatAnimator = new RangeFloatAnimator(fArr, new ALambdaS904S0100000_20(normalAdButton, 83));
                            rangeFloatAnimator.LIZIZ.setInterpolator(new CubicBezierInterpolator());
                            arrayList.add(rangeFloatAnimator);
                            if (clickArea.getBorderWidth() > 0.0f && !TextUtils.isEmpty(clickArea.getBorderColor())) {
                                arrayList.add(new RangeFloatAnimator(new float[]{UnitUtils.dp2px(clickArea.getBorderWidth()), 0.0f}, new ALambdaS267S0300000_44(normalAdButton, clickArea, awemeSplashMask, 0)));
                            }
                            C1358420lLR c1358420lLRLIZ = C1358410lLQ.LIZ();
                            c1358420lLRLIZ.getClass();
                            C1358360lLL c1358360lLL = new C1358360lLL(c1358420lLRLIZ.LIZLLL, arrayList, c1358420lLRLIZ.LJ);
                            c1358360lLL.LIZ(430L);
                            c1358360lLL.LJFF = new ALambdaS928S0100000_44(interfaceC21376618ePLJIILL, 7);
                            c1358360lLL.LJII = new ALambdaS928S0100000_44(interfaceC21376618ePLJIILL, 8);
                            Animator animatorLIZJ = c1358360lLL.LIZJ();
                            if (animatorLIZJ != null) {
                                animatorLIZJ.start();
                            }
                            return true;
                        }
                    };
                }
                return new C21376518eO();
            }
        };
        DEFAULT = topViewSdkTransitAnimeRegistry8;
        TopViewSdkTransitAnimeRegistry[] topViewSdkTransitAnimeRegistryArr = {topViewSdkTransitAnimeRegistry, topViewSdkTransitAnimeRegistry2, topViewSdkTransitAnimeRegistry3, topViewSdkTransitAnimeRegistry4, topViewSdkTransitAnimeRegistry5, topViewSdkTransitAnimeRegistry6, topViewSdkTransitAnimeRegistry7, topViewSdkTransitAnimeRegistry8};
        $VALUES = topViewSdkTransitAnimeRegistryArr;
        $ENTRIES = EnumEntriesKt.enumEntries(topViewSdkTransitAnimeRegistryArr);
    }

    public static TopViewSdkTransitAnimeRegistry valueOf(String str) {
        return (TopViewSdkTransitAnimeRegistry) Enum.valueOf(TopViewSdkTransitAnimeRegistry.class, str);
    }

    public TopViewSdkTransitAnimeRegistry(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }
}
