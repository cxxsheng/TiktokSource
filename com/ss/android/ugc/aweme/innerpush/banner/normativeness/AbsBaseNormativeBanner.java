package com.ss.android.ugc.aweme.innerpush.banner.normativeness;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushOptExp;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushViewBigFontOpt;
import com.ss.android.ugc.aweme.innerpush.api.banner.AvatarResType;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerImgRes;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseNormativeBanner;
import com.ss.android.ugc.aweme.innerpush.tools.FrescoLoadParamsBuilder;
import com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class AbsBaseNormativeBanner extends BaseNormativeBanner {
    public static final Companion Companion = new Companion();
    public static final Lazy<Float> scaleRatio$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(636));
    public static final boolean bigFontOptOpen = InnerPushViewBigFontOpt.isOpen();
    public static final Lazy<Integer> fontSizeAddition$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(360));
    public static final Lazy<Integer> tailFontSizeAddition$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(361));
    public static final Lazy<Integer> tailImgAddition$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(362));

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AvatarResType.values().length];
            try {
                iArr[AvatarResType.STATIC.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.nor1.AbsBaseNormativeBanner$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AvatarResType.GIF.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.inn.ban.nor1.AbsBaseNormativeBanner$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AvatarResType.LOTTIE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.inn.ban.nor1.AbsBaseNormativeBanner$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final class Companion {
        public final boolean getBigFontOptOpen() {
            return AbsBaseNormativeBanner.bigFontOptOpen;
        }

        public final int getFontSizeAddition() {
            return AbsBaseNormativeBanner.fontSizeAddition$delegate.getValue().intValue();
        }

        public final float getScaleRatio() {
            return AbsBaseNormativeBanner.scaleRatio$delegate.getValue().floatValue();
        }

        public final int getTailFontSizeAddition() {
            return AbsBaseNormativeBanner.tailFontSizeAddition$delegate.getValue().intValue();
        }

        public final int getTailImgAddition() {
            return AbsBaseNormativeBanner.tailImgAddition$delegate.getValue().intValue();
        }
    }

    public final float calculateTailImgScaleRatio(int i) {
        return (Companion.getTailImgAddition() + i) / i;
    }

    public final void removeSelf(View view) {
        ViewGroup viewGroup;
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
    }

    public final void scaleView(View view, float f) {
        ViewGroup.LayoutParams layoutParams;
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        if ((!Intrinsics.areEqual(view.getTag(), "push_scaled") || !InnerPushOptExp.INSTANCE.optContentView()) && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.width = (int) (layoutParams.width * f);
            layoutParams.height = (int) (layoutParams.height * f);
            view.setTag("push_scaled");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public final void resizeView(SimpleDraweeView simpleDraweeView, double d, double d2, double d3) {
        if (simpleDraweeView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = simpleDraweeView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        layoutParams.width = UnitUtils.dp2px(d);
        layoutParams.height = UnitUtils.dp2px(d2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams);
        if (d3 > 0.0d) {
            ViewGroup.LayoutParams layoutParams2 = simpleDraweeView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.setMargins(UnitUtils.dp2px(d3), marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, marginLayoutParams);
        }
    }

    public final void resizeView(LottieAnimationView lottieAnimationView, double d, double d2, double d3) {
        if (lottieAnimationView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = lottieAnimationView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        layoutParams.width = UnitUtils.dp2px(d);
        layoutParams.height = UnitUtils.dp2px(d2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottieAnimationView, layoutParams);
        if (d3 > 0.0d) {
            ViewGroup.LayoutParams layoutParams2 = lottieAnimationView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.setMargins(UnitUtils.dp2px(d3), marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottieAnimationView, marginLayoutParams);
        }
    }

    public final boolean bindAvatarView(BannerImgRes imgRes, SimpleDraweeView simpleDraweeView, LottieAnimationView lottieAnimationView, boolean z) {
        Intrinsics.checkNotNullParameter(imgRes, "imgRes");
        if (!TextUtils.isEmpty(imgRes.getUrl())) {
            if (simpleDraweeView != null) {
                simpleDraweeView.setVisibility(8);
            }
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            int i = WhenMappings.$EnumSwitchMapping$0[imgRes.getType().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (simpleDraweeView != null) {
                            simpleDraweeView.setVisibility(8);
                        }
                        if (lottieAnimationView != null) {
                            lottieAnimationView.setVisibility(8);
                        }
                        return false;
                    }
                    if (lottieAnimationView != null) {
                        lottieAnimationView.setVisibility(0);
                        lottieAnimationView.setAnimationFromUrl(imgRes.getUrl());
                        lottieAnimationView.setRepeatCount(-1);
                        lottieAnimationView.playAnimation();
                    }
                } else {
                    if (simpleDraweeView != null) {
                        simpleDraweeView.setVisibility(0);
                    }
                    if (z) {
                        ImFrescoHelper.bindAvatar(simpleDraweeView, imgRes.getUrl(), true, imgRes.getCallerId());
                        return true;
                    }
                    FrescoLoadParamsBuilder frescoLoadParamsBuilder = new FrescoLoadParamsBuilder(simpleDraweeView);
                    frescoLoadParamsBuilder.setUrl(imgRes.getUrl());
                    frescoLoadParamsBuilder.setAutoPlay(true);
                    ImFrescoHelper.loadFresco(frescoLoadParamsBuilder.build());
                    return true;
                }
            } else {
                if (simpleDraweeView != null) {
                    simpleDraweeView.setVisibility(0);
                }
                if (z) {
                    ImFrescoHelper.bindAvatar(simpleDraweeView, imgRes.getUrl(), false, imgRes.getCallerId());
                    return true;
                }
                FrescoLoadParamsBuilder frescoLoadParamsBuilder2 = new FrescoLoadParamsBuilder(simpleDraweeView);
                frescoLoadParamsBuilder2.setUrl(imgRes.getUrl());
                ImFrescoHelper.loadFresco(frescoLoadParamsBuilder2.build());
                return true;
            }
        } else {
            if (imgRes.getUrlModel() != null) {
                if (simpleDraweeView != null) {
                    simpleDraweeView.setVisibility(0);
                }
                if (z) {
                    ImFrescoHelper.bindAvatar(simpleDraweeView, imgRes.getUrlModel(), imgRes.getCallerId());
                    return true;
                }
                FrescoLoadParamsBuilder frescoLoadParamsBuilder3 = new FrescoLoadParamsBuilder(simpleDraweeView);
                frescoLoadParamsBuilder3.setUrlModel(imgRes.getUrlModel());
                ImFrescoHelper.loadFresco(frescoLoadParamsBuilder3.build());
                return true;
            }
            if (imgRes.getResID() != -1) {
                if (simpleDraweeView != null) {
                    simpleDraweeView.setVisibility(8);
                }
                if (lottieAnimationView != null) {
                    lottieAnimationView.setVisibility(8);
                }
                int i2 = WhenMappings.$EnumSwitchMapping$0[imgRes.getType().ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (simpleDraweeView != null) {
                                simpleDraweeView.setVisibility(8);
                            }
                            if (lottieAnimationView != null) {
                                lottieAnimationView.setVisibility(8);
                            }
                            return false;
                        }
                        if (lottieAnimationView != null) {
                            lottieAnimationView.setVisibility(0);
                            lottieAnimationView.setAnimation(imgRes.getResID());
                            lottieAnimationView.setRepeatCount(-1);
                            lottieAnimationView.playAnimation();
                            return true;
                        }
                    } else {
                        if (simpleDraweeView != null) {
                            simpleDraweeView.setVisibility(0);
                        }
                        FrescoLoadParamsBuilder frescoLoadParamsBuilder4 = new FrescoLoadParamsBuilder(simpleDraweeView);
                        frescoLoadParamsBuilder4.setResId(imgRes.getResID());
                        frescoLoadParamsBuilder4.setAutoPlay(true);
                        ImFrescoHelper.loadFresco(frescoLoadParamsBuilder4.build());
                        return true;
                    }
                } else {
                    if (simpleDraweeView != null) {
                        simpleDraweeView.setVisibility(0);
                    }
                    FrescoLoadParamsBuilder frescoLoadParamsBuilder5 = new FrescoLoadParamsBuilder(simpleDraweeView);
                    frescoLoadParamsBuilder5.setResId(imgRes.getResID());
                    ImFrescoHelper.loadFresco(frescoLoadParamsBuilder5.build());
                    return true;
                }
            } else {
                if (simpleDraweeView != null) {
                    simpleDraweeView.setVisibility(8);
                }
                if (lottieAnimationView != null) {
                    lottieAnimationView.setVisibility(8);
                }
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean bindAvatarView$default(AbsBaseNormativeBanner absBaseNormativeBanner, BannerImgRes bannerImgRes, SimpleDraweeView simpleDraweeView, LottieAnimationView lottieAnimationView, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 8) != 0) {
                z = false;
            }
            return absBaseNormativeBanner.bindAvatarView(bannerImgRes, simpleDraweeView, lottieAnimationView, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bindAvatarView");
    }
}
