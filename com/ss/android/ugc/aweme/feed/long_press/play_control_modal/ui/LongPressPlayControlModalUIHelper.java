package com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ui;

import X.C1090930eO0;
import X.C14HE;
import X.C1672580tW9;
import X.C2253641D2p;
import X.C920003bv;
import Y.AUListenerS189S0100000_1;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.Guideline;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lottie.LottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ab.LongPressPlayControlModalBottomTipsExp;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ab.LongPressPlayControlModalItemsExp;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ui.LongPressPlayControlModalUIHelper;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.recommend.IRenameManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class LongPressPlayControlModalUIHelper {
    public static long LJ;
    public static final int LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF");
    public static final int LIZJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final AccelerateDecelerateInterpolator LIZLLL = new AccelerateDecelerateInterpolator();
    public static final Lazy LJFF = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(288));
    public static final Lazy LJI = FeedDescExternalKt.LIZLLL(AFLambdaS331S0000000_33.get$arr$(289));

    public static Integer LIZ(View view) {
        ColorDrawable colorDrawable;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Drawable background = view.getBackground();
        if (!(background instanceof ColorDrawable) || (colorDrawable = (ColorDrawable) background) == null) {
            return null;
        }
        return Integer.valueOf(colorDrawable.getColor());
    }

    public static View LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    public static void LJIIJJI(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJ > 16) {
            LJ = jCurrentTimeMillis;
            if (view != null) {
                view.performHapticFeedback(0, 1);
            }
        }
    }

    public static void LIZJ(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.p4r);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C1090930eO0.LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, AFLambdaS353S0000000_1.get$arr$(242));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.p34);
        if (textView != null) {
            textView.setText(BrandService.INSTANCE.getString("转发到{social_brand}"));
        }
        Guideline guideline = (Guideline) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.p30);
        if (guideline != null) {
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            Context context = rootView.getContext();
            c14he.getClass();
            guideline.setGuidelineEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C14HE.LJIIJ(context), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + LIZJ);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.p4e);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: X.04j4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1219104j4.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1219104j4 viewOnClickListenerC1219104j4, View view) {
                    String simpleName;
                    viewOnClickListenerC1219104j4.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1219104j4.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.long_press.play_control_modal.ui.LongPressPlayControlModalUIHelper$initViewPropsOnInflate$4$1", "com_ss_android_ugc_aweme_feed_long_press_play_control_modal_ui_LongPressPlayControlModalUIHelper$initViewPropsOnInflate$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public static void LIZLLL(LottieAnimationView lottieAnimationView, boolean z) {
        if (lottieAnimationView == null) {
            return;
        }
        Object tag = lottieAnimationView.getTag(R.id.epd);
        if (!(tag instanceof Boolean)) {
            tag = null;
        }
        if (z) {
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(tag, bool)) {
                lottieAnimationView.setMinProgress(0.0f);
                lottieAnimationView.setMaxProgress(0.5f);
                lottieAnimationView.setTag(R.id.epd, bool);
                lottieAnimationView.playAnimation();
                return;
            }
            return;
        }
        Boolean bool2 = Boolean.FALSE;
        if (Intrinsics.areEqual(tag, bool2)) {
            return;
        }
        lottieAnimationView.setMinProgress(0.5f);
        lottieAnimationView.setMaxProgress(1.0f);
        lottieAnimationView.setTag(R.id.epd, bool2);
        lottieAnimationView.playAnimation();
    }

    public static final void LJI(DynamicArcRectangleDrawable dynamicArcRectangleDrawable, boolean z) {
        if (z) {
            float f = dynamicArcRectangleDrawable.LIZJ;
            float f2 = dynamicArcRectangleDrawable.LIZLLL;
            if (f != f2 && dynamicArcRectangleDrawable.LJI != 1) {
                dynamicArcRectangleDrawable.LJI = 1;
                dynamicArcRectangleDrawable.LIZIZ(f, f2);
                return;
            }
            return;
        }
        float f3 = dynamicArcRectangleDrawable.LIZJ;
        if (f3 == 0.0f || dynamicArcRectangleDrawable.LJI == 2) {
            return;
        }
        dynamicArcRectangleDrawable.LJI = 2;
        dynamicArcRectangleDrawable.LIZIZ(f3, 0.0f);
    }

    public static void LJIIIZ(LottieAnimationView lottieAnimationView, String str) {
        if (lottieAnimationView == null) {
            return;
        }
        if (lottieAnimationView.getVisibility() == 0 && lottieAnimationView.isAnimating()) {
            return;
        }
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.setRepeatCount(-1);
        if (str != null) {
            Object tag = lottieAnimationView.getTag(R.id.em8);
            if (!(tag instanceof String)) {
                tag = null;
            }
            if (lottieAnimationView.getComposition() == null || !Intrinsics.areEqual(tag, str)) {
                lottieAnimationView.setAnimation(str);
                lottieAnimationView.setTag(R.id.em8, str);
            }
        }
        lottieAnimationView.playAnimation();
    }

    public static void LJFF(final View view, final boolean z) {
        if (view == null) {
            return;
        }
        Drawable background = view.getBackground();
        if (!(background instanceof DynamicArcRectangleDrawable)) {
            if (view.getMeasuredHeight() == 0) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0tWE
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i = LongPressPlayControlModalUIHelper.LIZ;
                        LongPressPlayControlModalUIHelper.LJFF(view, z);
                    }
                });
                return;
            }
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            Context context = view.getContext();
            c14he.getClass();
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C14HE.LJIIJ(context), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + LIZJ;
            float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C14HE.LJIIJ(view.getContext()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            final DynamicArcRectangleDrawable dynamicArcRectangleDrawable = new DynamicArcRectangleDrawable();
            dynamicArcRectangleDrawable.LJ = RangesKt___RangesKt.coerceAtLeast(r4 - iRoundToInt, 0) + fRoundToInt;
            dynamicArcRectangleDrawable.LIZLLL = fRoundToInt * 0.8f;
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0tWD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LongPressPlayControlModalUIHelper.LJI(dynamicArcRectangleDrawable, z);
                }
            });
            view.setBackground(dynamicArcRectangleDrawable);
            return;
        }
        LJI((DynamicArcRectangleDrawable) background, z);
    }

    public static void LJIIJ(VideoItemParams videoItemParams, TextView textView, boolean z) {
        String strRelease;
        boolean z2;
        Integer num;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        String strLIZ = LongPressPlayControlModalItemsExp.LIZ(z);
        if (textView != null) {
            if (Intrinsics.areEqual(strLIZ, LPPConfigModuleId.DISLIKE.getId())) {
                strRelease = "松手 不感兴趣";
            } else if (Intrinsics.areEqual(strLIZ, LPPConfigModuleId.TO_STORY.getId())) {
                strRelease = BrandService.INSTANCE.getString("松手 转发到{social_brand}");
            } else if (Intrinsics.areEqual(strLIZ, LPPConfigModuleId.FAMILIAR_RECOMMEND.getId())) {
                Aweme aweme = videoItemParams.getAweme();
                if (aweme != null && (num = aweme.userRecommendStatus) != null && num.intValue() == 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("松手 ");
                    sb.append(C2253641D2p.LIZIZ.LJJIJIIJI().LIZJ());
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("松手 ");
                    sb2.append(C2253641D2p.LIZIZ.LJJIJIIJI().LIZ(IRenameManager.RecommendEntranceScene.LONG_PRESS_PANEL));
                    strRelease = StringBuilderCache.release(sb2);
                }
            } else {
                strRelease = "";
            }
            textView.setText(strRelease);
        }
    }

    public static final void LJ(VideoItemParams videoItemParams, ImageView imageView, String str, C1672580tW9 c1672580tW9) {
        Integer num;
        if (Intrinsics.areEqual(str, LPPConfigModuleId.DISLIKE.getId())) {
            if (imageView != null) {
                imageView.setImageResource(c1672580tW9.LIZ);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(str, LPPConfigModuleId.TO_STORY.getId())) {
            if (imageView == null) {
                return;
            }
            imageView.setImageResource(c1672580tW9.LIZ);
        } else {
            if (!Intrinsics.areEqual(str, LPPConfigModuleId.FAMILIAR_RECOMMEND.getId())) {
                return;
            }
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null && (num = aweme.userRecommendStatus) != null && num.intValue() == 2) {
                if (imageView == null) {
                    return;
                }
                imageView.setImageResource(c1672580tW9.LIZIZ);
            } else {
                if (imageView == null) {
                    return;
                }
                imageView.setImageResource(c1672580tW9.LIZ);
            }
        }
    }

    public static void LJIIIIZZ(VideoItemParams videoItemParams, View view, boolean z, boolean z2) {
        int i;
        ImageView imageView;
        float f;
        int iIntValue;
        String strLIZJ;
        Aweme aweme;
        Integer num;
        int i2;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        C1672580tW9 c1672580tW9LIZIZ = LongPressPlayControlModalItemsExp.LIZIZ(z);
        if (c1672580tW9LIZIZ == null) {
            return;
        }
        if (z2) {
            i = c1672580tW9LIZIZ.LIZLLL;
        } else {
            i = c1672580tW9LIZIZ.LIZJ;
        }
        if (view != null && (numLIZ = LIZ(view)) != null && numLIZ.intValue() == i) {
            return;
        }
        TextView textView = null;
        if (z) {
            if (view != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p4m);
            } else {
                return;
            }
        } else if (view == null) {
            return;
        } else {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p4i);
        }
        if (imageView != null) {
            if (z2) {
                i2 = c1672580tW9LIZIZ.LJFF;
            } else {
                i2 = c1672580tW9LIZIZ.LJ;
            }
            imageView.setColorFilter(i2);
        }
        if (z) {
            if (view != null) {
                View viewLIZIZ = LIZIZ(view);
                if (viewLIZIZ != null) {
                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.p4n);
                }
            } else {
                return;
            }
        } else {
            if (view == null) {
                return;
            }
            View viewLIZIZ2 = LIZIZ(view);
            if (viewLIZIZ2 != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.p4j);
            }
        }
        if (textView != null) {
            if (!z2) {
                strLIZJ = "";
            } else {
                strLIZJ = c1672580tW9LIZIZ.LJI;
                C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
                if (Intrinsics.areEqual(strLIZJ, c2253641D2p.LJJIJIIJI().LIZ(IRenameManager.RecommendEntranceScene.LONG_PRESS_PANEL)) && (aweme = videoItemParams.getAweme()) != null && (num = aweme.userRecommendStatus) != null && num.intValue() == 2) {
                    strLIZJ = c2253641D2p.LJJIJIIJI().LIZJ();
                }
            }
            textView.setText(strLIZJ);
        }
        float f2 = 1.0f;
        if (view != null) {
            View viewLIZIZ3 = LIZIZ(view);
            if (viewLIZIZ3 != null) {
                viewLIZIZ3.setAlpha(1.0f);
            }
            View viewLIZIZ4 = LIZIZ(view);
            if (viewLIZIZ4 != null) {
                viewLIZIZ4.setTag(Boolean.TRUE);
            }
            if (z2) {
                f = 1.0f;
                f2 = 1.2f;
            } else {
                f = 1.2f;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, f, f2);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, f, f2);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, 0.0f, 1.0f);
            Integer numLIZ2 = LIZ(view);
            if (numLIZ2 != null) {
                iIntValue = numLIZ2.intValue();
            } else {
                iIntValue = i;
            }
            ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(iIntValue, i);
            valueAnimatorOfArgb.addUpdateListener(new AUListenerS189S0100000_1(view, 384));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(200L);
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, valueAnimatorOfArgb, objectAnimatorOfFloat3);
            animatorSet.setInterpolator(LIZLLL);
            animatorSet.start();
            if (z2) {
                LJIIJJI(view);
            }
        }
    }

    public static void LJII(View view, View view2, LottieAnimationView lottieAnimationView, View view3, View view4, boolean z) {
        View viewLIZIZ;
        View viewLIZIZ2;
        float fApplyDimension;
        float f;
        float fApplyDimension2;
        float fApplyDimension3;
        float f2;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(200L);
        animatorSet.setInterpolator(LIZLLL);
        float f3 = 1.0f;
        if (lottieAnimationView != null) {
            if (z) {
                fApplyDimension3 = 0.0f;
                f2 = 1.0f;
            } else {
                fApplyDimension3 = TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                if (((Boolean) LongPressPlayControlModalBottomTipsExp.LIZ.getValue()).booleanValue()) {
                    f2 = 0.0f;
                } else {
                    f2 = 0.15f;
                }
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(lottieAnimationView, (Property<LottieAnimationView, Float>) View.TRANSLATION_Y, lottieAnimationView.getTranslationY(), fApplyDimension3));
            animatorSet.playTogether(ObjectAnimator.ofFloat(lottieAnimationView, (Property<LottieAnimationView, Float>) View.ALPHA, lottieAnimationView.getAlpha(), f2));
        }
        if (view != null) {
            if (z) {
                fApplyDimension2 = 0.0f;
            } else {
                fApplyDimension2 = TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, view.getTranslationY(), fApplyDimension2));
        }
        if (view2 != null) {
            if (z) {
                fApplyDimension = 0.0f;
                f = 1.0f;
            } else {
                fApplyDimension = TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                f = 0.3f;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, view2.getTranslationY(), fApplyDimension));
            animatorSet.playTogether(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.ALPHA, view2.getAlpha(), f));
        }
        if (!z) {
            f3 = 0.0f;
        }
        if (view3 != null && (viewLIZIZ2 = LIZIZ(view3)) != null) {
            viewLIZIZ2.setTag(null);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(viewLIZIZ2.getAlpha(), f3);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(viewLIZIZ2, 382));
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
        if (view4 != null && (viewLIZIZ = LIZIZ(view4)) != null) {
            viewLIZIZ.setTag(null);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(viewLIZIZ.getAlpha(), f3);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1(viewLIZIZ, 383));
            animatorSet.playTogether(valueAnimatorOfFloat2);
        }
        animatorSet.start();
    }
}
