package com.ss.android.ugc.aweme.profile.edit.fragment;

import X.C04E1;
import X.C1373770lkC;
import X.C192355107a;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ProgressBar;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tips.DuxTips;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.UserProfileTaskManager;
import com.ss.android.ugc.aweme.profile.edit.fragment.ProfileUserInfoProgressViewHelper;
import com.ss.android.ugc.aweme.profile.edit.fragment.view.ProfileMultiLineTextView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class ProfileUserInfoProgressViewHelper {
    public final ProfileEditFragmentV2 LIZ;
    public final DuxTips LIZIZ;
    public float LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final DuxImageView LJFF;
    public final ProfileMultiLineTextView LJI;
    public final DuxTextView LJII;
    public ValueAnimator LJIIIIZZ;
    public AnimatorSet LJIIIZ;
    public ValueAnimator LJIIJ;
    public final LottieAnimationView LJIIJJI;
    public ValueAnimator LJIIL;
    public int[] LJIILIIL;
    public final ProgressBar LJIILJJIL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [android.animation.ValueAnimator] */
    /* JADX WARN: Type inference failed for: r0v37, types: [android.animation.ValueAnimator] */
    public final void LIZJ() {
        DuxTips duxTips;
        User curUser = AccountProxyService.userService().getCurUser();
        if (UserProfileTaskManager.LIZ.LIZ() && UserProfileTaskManager.LJIIL() && !TextUtils.isEmpty(UserProfileTaskManager.LJIIJ()) && (duxTips = this.LIZIZ) != null) {
            duxTips.setTipsText(UserProfileTaskManager.LJIIJ());
            this.LIZIZ.setVisibility(0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("information_supplement_notice_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.profile.edit.fragment.ProfileUserInfoProgressViewHelper", "com.ss.android.ugc.aweme.profile.edit.fragment.ProfileUserInfoProgressViewHelper", "setupCompletionHint$profile_release", "()V", "0");
            return;
        }
        if (this.LIZJ != curUser.getProfileCompletion() && curUser.getProfileCompletion() >= 0.0f) {
            float f = 100;
            int i = (int) (this.LIZJ * f);
            int profileCompletion = (int) (curUser.getProfileCompletion() * f);
            if (i != profileCompletion && this.LIZ.isViewValid() && profileCompletion >= 0) {
                AnimatorSet animatorSet = new AnimatorSet();
                this.LJIIIZ = animatorSet;
                animatorSet.cancel();
                LIZIZ(Math.max(i, 0));
                if (i < 0 && profileCompletion == 100) {
                    this.LJ.setVisibility(8);
                    this.LIZLLL.setVisibility(0);
                } else {
                    AnimatorSet animatorSet2 = null;
                    if (profileCompletion < i) {
                        this.LJIIIZ = new AnimatorSet();
                        if (i == 100 && this.LJ.getVisibility() != 0) {
                            this.LJ.setAlpha(0.0f);
                            DuxTextView duxTextView = this.LJII;
                            if (duxTextView != null) {
                                duxTextView.setText(R.string.__res_0x7f116e7e);
                            }
                            AnimatorSet animatorSet3 = this.LJIIIZ;
                            if (animatorSet3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mNewProgressAnimSet");
                                animatorSet3 = null;
                            }
                            ValueAnimator valueAnimator = this.LJIIL;
                            if (valueAnimator == null) {
                                ValueAnimator duration = ValueAnimator.ofInt(0, 125).setDuration(125L);
                                Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                                this.LJIIL = duration;
                                TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0lVg
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        View view = this.a.LIZLLL;
                                        if (view != null) {
                                            view.setVisibility(8);
                                            this.a.LIZLLL.setTranslationX(0.0f);
                                            this.a.LIZLLL.setTranslationY(0.0f);
                                        }
                                        DuxImageView duxImageView = this.a.LJFF;
                                        if (duxImageView != null) {
                                            duxImageView.setScaleX(1.0f);
                                        }
                                        View view2 = this.a.LJ;
                                        if (view2 != null) {
                                            view2.setAlpha(1.0f);
                                        }
                                        DuxTextView duxTextView2 = this.a.LJII;
                                        if (duxTextView2 != null) {
                                            duxTextView2.setAlpha(1.0f);
                                        }
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        View view = this.a.LJ;
                                        if (view != null) {
                                            view.setAlpha(0.0f);
                                        }
                                        ProfileUserInfoProgressViewHelper profileUserInfoProgressViewHelper = this.a;
                                        DuxTextView duxTextView2 = profileUserInfoProgressViewHelper.LJII;
                                        if (duxTextView2 != null && profileUserInfoProgressViewHelper.LJI != null) {
                                            duxTextView2.setAlpha(0.0f);
                                            int[] iArr = new int[2];
                                            int[] iArr2 = new int[2];
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a.LJII, iArr);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a.LJI, iArr2);
                                            this.a.LJIILIIL = new int[]{iArr[0] - iArr2[0], iArr[1] - iArr2[1]};
                                        }
                                    }
                                });
                                ValueAnimator valueAnimator2 = this.LJIIL;
                                if (valueAnimator2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mNewCompletedProgressBackAnimator");
                                    valueAnimator2 = null;
                                }
                                valueAnimator2.addUpdateListener(new AUListenerS213S0100000_29(this, 95));
                            } else {
                                valueAnimator.cancel();
                            }
                            ?? r0 = this.LJIIL;
                            if (r0 == 0) {
                                Intrinsics.throwUninitializedPropertyAccessException("mNewCompletedProgressBackAnimator");
                            } else {
                                animatorSet2 = r0;
                            }
                            animatorSet3.play(animatorSet2).before(LIZ(i, profileCompletion));
                        } else {
                            AnimatorSet animatorSet4 = this.LJIIIZ;
                            if (animatorSet4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mNewProgressAnimSet");
                            } else {
                                animatorSet2 = animatorSet4;
                            }
                            animatorSet2.play(LIZ(i, profileCompletion));
                        }
                        this.LJ.setVisibility(0);
                    } else {
                        this.LJ.setVisibility(0);
                        this.LIZLLL.setVisibility(8);
                        AnimatorSet animatorSet5 = new AnimatorSet();
                        this.LJIIIZ = animatorSet5;
                        AnimatorSet.Builder builderPlay = animatorSet5.play(LIZ(Math.max(i, 0), profileCompletion));
                        Intrinsics.checkNotNullExpressionValue(builderPlay, "play(...)");
                        if (profileCompletion == 100) {
                            ValueAnimator valueAnimator3 = this.LJIIJ;
                            if (valueAnimator3 == null) {
                                ValueAnimator duration2 = ValueAnimator.ofInt(0, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL).setDuration(2000L);
                                Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
                                this.LJIIJ = duration2;
                                TimonTransmit.android_animation_Animator_addListener(duration2, new Animator.AnimatorListener() { // from class: X.0lLU
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        LottieAnimationView lottieAnimationView = this.a.LJIIJJI;
                                        if (lottieAnimationView != null) {
                                            lottieAnimationView.setVisibility(8);
                                        }
                                        DuxTextView duxTextView2 = this.a.LJII;
                                        if (duxTextView2 != null) {
                                            duxTextView2.setAlpha(1.0f);
                                            this.a.LJII.setText(R.string.__res_0x7f116e80);
                                        }
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animation) {
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        LottieAnimationView lottieAnimationView = this.a.LJIIJJI;
                                        if (lottieAnimationView != null) {
                                            lottieAnimationView.setVisibility(0);
                                            this.a.LJIIJJI.playAnimation();
                                        }
                                        DuxTextView duxTextView2 = this.a.LJII;
                                        if (duxTextView2 != null) {
                                            duxTextView2.setAlpha(1.0f);
                                        }
                                    }
                                });
                                ValueAnimator valueAnimator4 = this.LJIIJ;
                                if (valueAnimator4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mNewProgressCompletedAnimator");
                                    valueAnimator4 = null;
                                }
                                valueAnimator4.addUpdateListener(new AUListenerS213S0100000_29(this, 96));
                            } else {
                                valueAnimator3.cancel();
                            }
                            ?? r02 = this.LJIIJ;
                            if (r02 == 0) {
                                Intrinsics.throwUninitializedPropertyAccessException("mNewProgressCompletedAnimator");
                            } else {
                                animatorSet2 = r02;
                            }
                            builderPlay.before(animatorSet2);
                        }
                    }
                }
                if (this.LJIIIZ == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNewProgressAnimSet");
                }
                TimonTransmit.android_view_View_postDelayed(this.LJ, new Runnable() { // from class: X.0lmS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.LJIIIZ == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mNewProgressAnimSet");
                        }
                        AnimatorSet animatorSet6 = this.a.LJIIIZ;
                        if (animatorSet6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mNewProgressAnimSet");
                            animatorSet6 = null;
                        }
                        animatorSet6.start();
                    }
                }, 1000L);
            }
            if (curUser.getProfileCompletion() > 0.0f) {
                this.LIZJ = curUser.getProfileCompletion();
            }
        }
    }

    public final void LIZIZ(int i) {
        if (!this.LIZ.isViewValid()) {
            return;
        }
        String string = this.LIZ.getString(R.string.__res_0x7f116e7f);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        int length = string.length();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append(' ');
        sb.append(i);
        sb.append('%');
        String strRelease = StringBuilderCache.release(sb);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strRelease);
        FragmentActivity activity = this.LIZ.getActivity();
        if (activity == null) {
            return;
        }
        spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060280)), length, strRelease.length(), 33);
        this.LJII.setText(spannableStringBuilder);
    }

    public final ValueAnimator LIZ(int i, final int i2) {
        ValueAnimator valueAnimator = this.LJIIIIZZ;
        if (valueAnimator == null) {
            ValueAnimator duration = ValueAnimator.ofInt(i, i2).setDuration(1000L);
            Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
            this.LJIIIIZZ = duration;
            duration.addUpdateListener(new AUListenerS213S0100000_29(this, 94));
        } else {
            valueAnimator.cancel();
            ValueAnimator valueAnimator2 = this.LJIIIIZZ;
            if (valueAnimator2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNewProgressAnimator");
                valueAnimator2 = null;
            }
            valueAnimator2.setIntValues(i, i2);
        }
        ValueAnimator valueAnimator3 = this.LJIIIIZZ;
        if (valueAnimator3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNewProgressAnimator");
            valueAnimator3 = null;
        }
        valueAnimator3.removeAllListeners();
        ValueAnimator valueAnimator4 = this.LJIIIIZZ;
        if (valueAnimator4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNewProgressAnimator");
            valueAnimator4 = null;
        }
        TimonTransmit.android_animation_Animator_addListener(valueAnimator4, new Animator.AnimatorListener() { // from class: X.0lmR
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ProgressBar progressBar = this.a.LJIILJJIL;
                if (progressBar != null) {
                    progressBar.setProgress(i2);
                }
                this.a.LIZIZ(i2);
            }
        });
        ValueAnimator valueAnimator5 = this.LJIIIIZZ;
        if (valueAnimator5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNewProgressAnimator");
            return null;
        }
        return valueAnimator5;
    }

    public ProfileUserInfoProgressViewHelper(ProfileEditFragmentV2 fragment, C04E1 progressView, DuxTips mTipsBar) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(progressView, "progressView");
        Intrinsics.checkNotNullParameter(mTipsBar, "mTipsBar");
        this.LIZ = fragment;
        this.LIZIZ = mTipsBar;
        this.LIZJ = -1.0f;
        this.LIZLLL = progressView.getCompleteHintTextContainer();
        this.LJ = progressView.getProgressContainer();
        this.LJFF = progressView.getIconImageView();
        this.LJI = progressView.getCompleteHintTextView();
        this.LJII = progressView.getHintTextView();
        this.LJIIJJI = progressView.getCompletedAnimView();
        this.LJIILJJIL = progressView.getProgressView();
        C192355107a c192355107a = (C192355107a) ViewModelProviders.of(fragment.requireActivity()).get(C192355107a.class);
        c192355107a.i.observe(fragment.getViewLifecycleOwner(), new C1373770lkC(new ALambdaS913S0100000_29(this, 470)));
        LottieCompositionFactory.fromUrl(fragment.requireActivity(), "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/1325/gecko/resource/profile_and_account_res/profile_edit_completed_lottie_animation/profile_edit_page_completed_anim_short.json").addListener(new LottieListener() { // from class: X.0lmQ
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                LottieComposition lottieComposition = (LottieComposition) obj;
                LottieAnimationView lottieAnimationView = this.LIZ.LJIIJJI;
                Intrinsics.checkNotNull(lottieComposition);
                lottieAnimationView.setComposition(lottieComposition);
            }
        });
        c192355107a.j.observe(fragment, new C1373770lkC(new ALambdaS913S0100000_29(this, 471)));
    }
}
