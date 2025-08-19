package kotlin.jvm.internal;

import X.C0VGH;
import X.C0VGI;
import X.C1EHZ;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.AccountEmailPasswordContainerFragment;
import com.ss.android.ugc.aweme.account.business.ui.AccountEmailInputComponent;
import com.ss.android.ugc.aweme.account.business.ui.AccountPasswordInputView;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.setting.ui.SettingChatProtocolActivity;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceViewBlock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes13.dex */
public class ALambdaS18S0120000_19 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS18S0120000_19 aLambdaS18S0120000_19) {
        CommonItemView commonItemView;
        View view_$_findCachedViewById = ((SettingChatProtocolActivity) aLambdaS18S0120000_19.l0)._$_findCachedViewById(R.id.zq_);
        if (view_$_findCachedViewById != null) {
            commonItemView = (CommonItemView) view_$_findCachedViewById;
        } else {
            commonItemView = null;
        }
        if (aLambdaS18S0120000_19.z2 && !IMProxy.get().isImReduction()) {
            if (commonItemView != null) {
                commonItemView.setVisibility(0);
                commonItemView.setChecked(aLambdaS18S0120000_19.z1);
            }
        } else if (commonItemView != null) {
            commonItemView.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS18S0120000_19 aLambdaS18S0120000_19) {
        AccountPasswordInputView accountPasswordInputViewUW;
        C1EHZ<C0VGI> uiStateDiffer;
        C1EHZ<C0VGH> uiStateDiffer2;
        if (((AccountEmailPasswordContainerFragment) aLambdaS18S0120000_19.l0).MV()) {
            if (aLambdaS18S0120000_19.z1) {
                AccountEmailInputComponent accountEmailInputComponentRW = ((AccountEmailPasswordContainerFragment) aLambdaS18S0120000_19.l0).rW();
                if (accountEmailInputComponentRW != null && (uiStateDiffer2 = accountEmailInputComponentRW.getUiStateDiffer()) != null) {
                    uiStateDiffer2.LIZLLL(AFLambdaS377S0000000_19.get$arr$(183));
                }
            } else if (aLambdaS18S0120000_19.z2 && (accountPasswordInputViewUW = ((AccountEmailPasswordContainerFragment) aLambdaS18S0120000_19.l0).uW()) != null && (uiStateDiffer = accountPasswordInputViewUW.getUiStateDiffer()) != null) {
                uiStateDiffer.LIZLLL(AFLambdaS377S0000000_19.get$arr$(184));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS18S0120000_19 aLambdaS18S0120000_19) {
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        LottieAnimationView lottieAnimationView3;
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS18S0120000_19.l0).c, R.id.p9e);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof LottieAnimationView) {
            lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            lottieAnimationView = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS18S0120000_19.l0).c, R.id.p9f);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof LottieAnimationView) {
            lottieAnimationView2 = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        } else {
            lottieAnimationView2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS18S0120000_19.l0).c, R.id.p9d);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof LottieAnimationView) {
            lottieAnimationView3 = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        } else {
            lottieAnimationView3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS18S0120000_19.l0).c, R.id.nal);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 instanceof ImageView) {
            imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        } else {
            imageView = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS18S0120000_19.l0).c, R.id.mxy);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 instanceof ImageView) {
            imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        } else {
            imageView2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS18S0120000_19.l0).c, R.id.mxx);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 instanceof ImageView) {
            imageView3 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        } else {
            imageView3 = null;
        }
        if (aLambdaS18S0120000_19.z2) {
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setVisibility(0);
            }
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setVisibility(0);
            }
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.playAnimation();
            }
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.playAnimation();
            }
            EnhanceViewBlock enhanceViewBlock = (EnhanceViewBlock) aLambdaS18S0120000_19.l0;
            if (imageView2 == null) {
                enhanceViewBlock.getClass();
            } else {
                if (enhanceViewBlock.g == null) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView2, "rotation", 0.0f, 360.0f);
                    enhanceViewBlock.g = objectAnimatorOfFloat;
                    if (objectAnimatorOfFloat != null) {
                        objectAnimatorOfFloat.setDuration(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                    }
                    ObjectAnimator objectAnimator = enhanceViewBlock.g;
                    if (objectAnimator != null) {
                        objectAnimator.setRepeatCount(-1);
                    }
                    ObjectAnimator objectAnimator2 = enhanceViewBlock.g;
                    if (objectAnimator2 != null) {
                        objectAnimator2.setRepeatMode(1);
                    }
                }
                ObjectAnimator objectAnimator3 = enhanceViewBlock.g;
                if (objectAnimator3 != null) {
                    objectAnimator3.start();
                }
            }
            EnhanceViewBlock enhanceViewBlock2 = (EnhanceViewBlock) aLambdaS18S0120000_19.l0;
            if (imageView3 == null) {
                enhanceViewBlock2.getClass();
            } else {
                if (enhanceViewBlock2.h == null) {
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView3, "rotation", 0.0f, 360.0f);
                    enhanceViewBlock2.h = objectAnimatorOfFloat2;
                    if (objectAnimatorOfFloat2 != null) {
                        objectAnimatorOfFloat2.setDuration(2500L);
                    }
                    ObjectAnimator objectAnimator4 = enhanceViewBlock2.h;
                    if (objectAnimator4 != null) {
                        objectAnimator4.setRepeatCount(-1);
                    }
                    ObjectAnimator objectAnimator5 = enhanceViewBlock2.h;
                    if (objectAnimator5 != null) {
                        objectAnimator5.setRepeatMode(1);
                    }
                    ObjectAnimator objectAnimator6 = enhanceViewBlock2.h;
                    if (objectAnimator6 != null) {
                        objectAnimator6.setInterpolator(new LinearInterpolator());
                    }
                }
                ObjectAnimator objectAnimator7 = enhanceViewBlock2.h;
                if (objectAnimator7 != null) {
                    objectAnimator7.start();
                }
            }
        } else {
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setVisibility(8);
            }
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setVisibility(8);
            }
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            if (lottieAnimationView != null) {
                lottieAnimationView.pauseAnimation();
            }
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.pauseAnimation();
            }
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.pauseAnimation();
            }
            EnhanceViewBlock enhanceViewBlock3 = (EnhanceViewBlock) aLambdaS18S0120000_19.l0;
            if (imageView2 == null) {
                enhanceViewBlock3.getClass();
            } else {
                ObjectAnimator objectAnimator8 = enhanceViewBlock3.g;
                if (objectAnimator8 != null) {
                    objectAnimator8.cancel();
                }
            }
            EnhanceViewBlock enhanceViewBlock4 = (EnhanceViewBlock) aLambdaS18S0120000_19.l0;
            if (imageView3 == null) {
                enhanceViewBlock4.getClass();
            } else {
                ObjectAnimator objectAnimator9 = enhanceViewBlock4.h;
                if (objectAnimator9 != null) {
                    objectAnimator9.cancel();
                }
            }
            if (aLambdaS18S0120000_19.z1) {
                EnhanceViewBlock enhanceViewBlock5 = (EnhanceViewBlock) aLambdaS18S0120000_19.l0;
                ViewGroup viewGroup = enhanceViewBlock5.c;
                enhanceViewBlock5.getClass();
                GoldBoosterKtxKt.LIZ(new ALambdaS847S0100000_16(viewGroup, 1294));
            }
            AnimatorSet animatorSet = ((EnhanceViewBlock) aLambdaS18S0120000_19.l0).i;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            ((EnhanceViewBlock) aLambdaS18S0120000_19.l0).i = null;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S0120000_19(SettingChatProtocolActivity settingChatProtocolActivity, boolean z, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.l0 = settingChatProtocolActivity;
        this.z2 = z;
        this.z1 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S0120000_19(AccountEmailPasswordContainerFragment accountEmailPasswordContainerFragment, boolean z, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.l0 = accountEmailPasswordContainerFragment;
        this.z1 = z;
        this.z2 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS18S0120000_19(EnhanceViewBlock enhanceViewBlock, boolean z, boolean z2, int i) {
        super(0);
        this.$t = i;
        this.l0 = enhanceViewBlock;
        this.z2 = z;
        this.z1 = z2;
    }
}
