package com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.gaokao;

import X.C0Z8X;
import X.C1200530hEm;
import X.C1202560hI3;
import X.C1205850hNM;
import X.C1209880hTr;
import X.C1209890hTs;
import X.C2289208rH;
import X.C517580KBl;
import X.C895680YyB;
import Y.ACListenerS57S0100000_20;
import Y.AUListenerS211S0200000_4;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Message;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class SearchAiGaokaoTips {
    public final ConstraintLayout LIZ;
    public final FragmentActivity LIZIZ;
    public final Fragment LIZJ;
    public final Lazy LIZLLL;
    public final Keva LJ;
    public final Lazy LJFF;
    public final LinearLayout LJI;
    public final RemoteImageView LJII;
    public final TextView LJIIIIZZ;
    public final ImageView LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public final TransmitHandler LJIILJJIL;
    public AnimatorSet LJIILL;
    public AnimatorSet LJIILLIIL;
    public final EnterMobParams LJIIZILJ;

    public final C1209880hTr LJI() {
        return (C1209880hTr) this.LIZLLL.getValue();
    }

    public final String LIZJ() {
        String str;
        C1209880hTr c1209880hTrLJI = LJI();
        if (c1209880hTrLJI == null || (str = c1209880hTrLJI.d) == null) {
            String string = this.LJ.getString("buttonText", null);
            if (string == null) {
                return "报考总结";
            }
            return string;
        }
        return str;
    }

    public final String LJ() {
        ImageView imageView = this.LJIIIZ;
        if (imageView != null && imageView.getVisibility() == 0) {
            return "long";
        }
        TextView textView = this.LJIIIIZZ;
        if (textView != null && textView.getVisibility() == 0) {
            return "short";
        }
        return "icon";
    }

    public final String LJFF() {
        String str;
        C1209880hTr c1209880hTrLJI = LJI();
        if (c1209880hTrLJI == null || (str = c1209880hTrLJI.a) == null) {
            return this.LJ.getString("style", null);
        }
        return str;
    }

    public final void LJII() {
        AnimatorSet animatorSet = this.LJIILL;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.LJIILLIIL;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        TransmitHandler transmitHandler = this.LJIILJJIL;
        TransmitHandler transmitHandler2 = null;
        if (transmitHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
            transmitHandler = null;
        }
        QmiHandler.removeMessages2(transmitHandler, 1);
        TransmitHandler transmitHandler3 = this.LJIILJJIL;
        if (transmitHandler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
        } else {
            transmitHandler2 = transmitHandler3;
        }
        QmiHandler.removeMessages2(transmitHandler2, 2);
    }

    public final void LJIIIIZZ() {
        AnimatorSet animatorSet = this.LJIILL;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.LJIILLIIL;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        TransmitHandler transmitHandler = this.LJIILJJIL;
        TransmitHandler transmitHandler2 = null;
        if (transmitHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
            transmitHandler = null;
        }
        QmiHandler.removeMessages2(transmitHandler, 1);
        TransmitHandler transmitHandler3 = this.LJIILJJIL;
        if (transmitHandler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
        } else {
            transmitHandler2 = transmitHandler3;
        }
        QmiHandler.removeMessages2(transmitHandler2, 2);
    }

    public final void LJIIIZ() {
        if (StringExtKt.isNotNullOrEmpty(LJFF())) {
            LJIIL("icon");
        }
        AnimatorSet animatorSet = this.LJIILL;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.LJIILLIIL;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        TransmitHandler transmitHandler = this.LJIILJJIL;
        TransmitHandler transmitHandler2 = null;
        if (transmitHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
            transmitHandler = null;
        }
        QmiHandler.removeMessages2(transmitHandler, 1);
        TransmitHandler transmitHandler3 = this.LJIILJJIL;
        if (transmitHandler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
        } else {
            transmitHandler2 = transmitHandler3;
        }
        QmiHandler.removeMessages2(transmitHandler2, 2);
    }

    public final int LIZLLL() {
        CharSequence text;
        Integer numValueOf;
        int iIntValue;
        TextView textView = this.LJIIIIZZ;
        Integer numValueOf2 = null;
        if (textView != null) {
            text = textView.getText();
        } else {
            text = null;
        }
        TextView textView2 = this.LJIIIIZZ;
        if (textView2 != null) {
            numValueOf = Integer.valueOf(textView2.getVisibility());
        } else {
            numValueOf = null;
        }
        ImageView imageView = this.LJIIIZ;
        if (imageView != null) {
            numValueOf2 = Integer.valueOf(imageView.getVisibility());
        }
        TextView textView3 = this.LJIIIIZZ;
        if (textView3 != null) {
            textView3.setText(LIZJ());
        }
        TextView textView4 = this.LJIIIIZZ;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        ImageView imageView2 = this.LJIIIZ;
        int iIntValue2 = 8;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        LinearLayout linearLayout = this.LJI;
        if (linearLayout != null) {
            linearLayout.measure(0, 0);
        }
        TextView textView5 = this.LJIIIIZZ;
        if (textView5 != null) {
            textView5.setText(text);
        }
        TextView textView6 = this.LJIIIIZZ;
        if (textView6 != null) {
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 8;
            }
            textView6.setVisibility(iIntValue);
        }
        ImageView imageView3 = this.LJIIIZ;
        if (imageView3 != null) {
            if (numValueOf2 != null) {
                iIntValue2 = numValueOf2.intValue();
            }
            imageView3.setVisibility(iIntValue2);
        }
        LinearLayout linearLayout2 = this.LJI;
        if (linearLayout2 == null) {
            return 0;
        }
        return linearLayout2.getMeasuredWidth();
    }

    public final void LJIIJ() {
        String enterFrom;
        String enterFromSecond;
        TextView textView = this.LJIIIIZZ;
        if (textView != null) {
            textView.setText(LIZJ());
        }
        RemoteImageView remoteImageView = this.LJII;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(0);
        }
        TextView textView2 = this.LJIIIIZZ;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        ImageView imageView = this.LJIIIZ;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        C1209880hTr c1209880hTrLJI = LJI();
        if (c1209880hTrLJI != null) {
            c1209880hTrLJI.a = "short";
        }
        Keva keva = this.LJ;
        if (keva != null) {
            keva.storeString("style", "short");
        }
        EnterMobParams enterMobParams = this.LJIIZILJ;
        ViewGroup.LayoutParams layoutParams = null;
        if (enterMobParams != null) {
            enterFrom = enterMobParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        EnterMobParams enterMobParams2 = this.LJIIZILJ;
        if (enterMobParams2 != null) {
            enterFromSecond = enterMobParams2.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        C1205850hNM.LIZIZ(enterFrom, enterFromSecond, "short");
        ConstraintLayout constraintLayout = this.LIZ;
        if (constraintLayout != null) {
            ViewGroup.LayoutParams layoutParams2 = constraintLayout.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = -2;
            } else {
                layoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, layoutParams2);
        }
        LinearLayout linearLayout = this.LJI;
        if (linearLayout != null) {
            ViewGroup.LayoutParams layoutParams3 = linearLayout.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.width = -2;
                layoutParams = layoutParams3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        }
    }

    public final void LJIIJJI() {
        String str;
        String str2;
        String str3 = null;
        if (C0Z8X.LIZ(this.LIZIZ)) {
            C1209880hTr c1209880hTrLJI = LJI();
            if (c1209880hTrLJI != null && (str2 = c1209880hTrLJI.g) != null && str2.length() > 0) {
                RemoteImageView remoteImageView = this.LJII;
                C1209880hTr c1209880hTrLJI2 = LJI();
                if (c1209880hTrLJI2 != null) {
                    str3 = c1209880hTrLJI2.g;
                }
                FrescoHelper.bindImage(remoteImageView, str3);
                return;
            }
            String string = this.LJ.getString("darkIcon", null);
            if (string == null || string.length() <= 0) {
                return;
            }
            FrescoHelper.bindImage(this.LJII, string);
            return;
        }
        C1209880hTr c1209880hTrLJI3 = LJI();
        if (c1209880hTrLJI3 != null && (str = c1209880hTrLJI3.f) != null && str.length() > 0) {
            RemoteImageView remoteImageView2 = this.LJII;
            C1209880hTr c1209880hTrLJI4 = LJI();
            if (c1209880hTrLJI4 != null) {
                str3 = c1209880hTrLJI4.f;
            }
            FrescoHelper.bindImage(remoteImageView2, str3);
            return;
        }
        String string2 = this.LJ.getString("normalIcon", null);
        if (string2 == null || string2.length() <= 0) {
            return;
        }
        FrescoHelper.bindImage(this.LJII, string2);
    }

    public final int LIZIZ() {
        CharSequence text;
        Integer numValueOf;
        Integer numValueOf2;
        int iIntValue;
        String string;
        TextView textView = this.LJIIIIZZ;
        if (textView != null) {
            text = textView.getText();
        } else {
            text = null;
        }
        TextView textView2 = this.LJIIIIZZ;
        if (textView2 != null) {
            numValueOf = Integer.valueOf(textView2.getVisibility());
        } else {
            numValueOf = null;
        }
        ImageView imageView = this.LJIIIZ;
        if (imageView != null) {
            numValueOf2 = Integer.valueOf(imageView.getVisibility());
        } else {
            numValueOf2 = null;
        }
        TextView textView3 = this.LJIIIIZZ;
        if (textView3 != null) {
            C1209880hTr c1209880hTrLJI = LJI();
            if ((c1209880hTrLJI == null || (string = c1209880hTrLJI.e) == null) && (string = this.LJ.getString("barText", null)) == null) {
                string = "点击生成你的高考报考总结";
            }
            textView3.setText(string);
        }
        TextView textView4 = this.LJIIIIZZ;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        ImageView imageView2 = this.LJIIIZ;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        LinearLayout linearLayout = this.LJI;
        if (linearLayout != null) {
            linearLayout.measure(0, 0);
        }
        TextView textView5 = this.LJIIIIZZ;
        if (textView5 != null) {
            textView5.setText(text);
        }
        TextView textView6 = this.LJIIIIZZ;
        int iIntValue2 = 8;
        if (textView6 != null) {
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = 8;
            }
            textView6.setVisibility(iIntValue);
        }
        ImageView imageView3 = this.LJIIIZ;
        if (imageView3 != null) {
            if (numValueOf2 != null) {
                iIntValue2 = numValueOf2.intValue();
            }
            imageView3.setVisibility(iIntValue2);
        }
        LinearLayout linearLayout2 = this.LJI;
        if (linearLayout2 == null) {
            return 0;
        }
        return linearLayout2.getMeasuredWidth();
    }

    public final String LIZ(String str) {
        String enterFrom;
        String enterFromSecond;
        String enterFrom2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gaokao:");
        sb.append(str);
        sb.append("&enter_from=");
        EnterMobParams enterMobParams = this.LJIIZILJ;
        String enterFromSecond2 = null;
        if (enterMobParams != null) {
            enterFrom = enterMobParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        sb.append(enterFrom);
        sb.append("&enter_from_second=");
        EnterMobParams enterMobParams2 = this.LJIIZILJ;
        if (enterMobParams2 != null) {
            enterFromSecond = enterMobParams2.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        sb.append(enterFromSecond);
        System.out.println((Object) StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("&enter_from=");
        EnterMobParams enterMobParams3 = this.LJIIZILJ;
        if (enterMobParams3 != null) {
            enterFrom2 = enterMobParams3.getEnterFrom();
        } else {
            enterFrom2 = null;
        }
        sb2.append(enterFrom2);
        sb2.append("&enter_from_second=");
        EnterMobParams enterMobParams4 = this.LJIIZILJ;
        if (enterMobParams4 != null) {
            enterFromSecond2 = enterMobParams4.getEnterFromSecond();
        }
        sb2.append(enterFromSecond2);
        return StringBuilderCache.release(sb2);
    }

    public final void LJIIL(String style) {
        String enterFrom;
        int iIntValue;
        Integer num;
        String string;
        String enterFrom2;
        String enterFromSecond;
        String enterFrom3;
        Intrinsics.checkNotNullParameter(style, "style");
        int iHashCode = style.hashCode();
        String enterFromSecond2 = null;
        String enterFromSecond3 = null;
        TransmitHandler transmitHandler = null;
        if (iHashCode != 3226745) {
            if (iHashCode != 3327612) {
                if (iHashCode == 109413500 && style.equals("short")) {
                    if (!Intrinsics.areEqual(LJ(), "short")) {
                        EnterMobParams enterMobParams = this.LJIIZILJ;
                        if (enterMobParams != null) {
                            enterFrom3 = enterMobParams.getEnterFrom();
                        } else {
                            enterFrom3 = null;
                        }
                        EnterMobParams enterMobParams2 = this.LJIIZILJ;
                        if (enterMobParams2 != null) {
                            enterFromSecond3 = enterMobParams2.getEnterFromSecond();
                        }
                        C1205850hNM.LIZIZ(enterFrom3, enterFromSecond3, "short");
                    }
                    LJIIJJI();
                    TextView textView = this.LJIIIIZZ;
                    if (textView != null) {
                        textView.setText(LIZJ());
                    }
                    ImageView imageView = this.LJIIIZ;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    TextView textView2 = this.LJIIIIZZ;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                    }
                    RemoteImageView remoteImageView = this.LJII;
                    if (remoteImageView != null) {
                        remoteImageView.setVisibility(0);
                    }
                    ConstraintLayout constraintLayout = this.LIZ;
                    if (constraintLayout != null) {
                        constraintLayout.setVisibility(0);
                    }
                    C1209880hTr c1209880hTrLJI = LJI();
                    if (c1209880hTrLJI != null) {
                        c1209880hTrLJI.a = "short";
                    }
                    this.LJ.storeString("style", "short");
                    return;
                }
                return;
            }
            if (!style.equals("long")) {
                return;
            }
            if (!Intrinsics.areEqual(LJ(), "long")) {
                EnterMobParams enterMobParams3 = this.LJIIZILJ;
                if (enterMobParams3 != null) {
                    enterFrom2 = enterMobParams3.getEnterFrom();
                } else {
                    enterFrom2 = null;
                }
                EnterMobParams enterMobParams4 = this.LJIIZILJ;
                if (enterMobParams4 != null) {
                    enterFromSecond = enterMobParams4.getEnterFromSecond();
                } else {
                    enterFromSecond = null;
                }
                C1205850hNM.LIZIZ(enterFrom2, enterFromSecond, "long");
            }
            LJIIJJI();
            RemoteImageView remoteImageView2 = this.LJII;
            if (remoteImageView2 != null) {
                remoteImageView2.setVisibility(0);
            }
            TextView textView3 = this.LJIIIIZZ;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            ImageView imageView2 = this.LJIIIZ;
            if (imageView2 != null) {
                imageView2.setVisibility(0);
            }
            TextView textView4 = this.LJIIIIZZ;
            if (textView4 != null) {
                C1209880hTr c1209880hTrLJI2 = LJI();
                if ((c1209880hTrLJI2 == null || (string = c1209880hTrLJI2.e) == null) && (string = this.LJ.getString("barText", null)) == null) {
                    string = "点击生成你的高考报考总结";
                }
                textView4.setText(string);
            }
            ConstraintLayout constraintLayout2 = this.LIZ;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(0);
            }
            C1209880hTr c1209880hTrLJI3 = LJI();
            if (c1209880hTrLJI3 != null) {
                c1209880hTrLJI3.a = "long";
            }
            this.LJ.storeString("style", "long");
            C1209880hTr c1209880hTrLJI4 = LJI();
            if (c1209880hTrLJI4 != null) {
                c1209880hTrLJI4.c = Long.valueOf(System.currentTimeMillis());
            }
            this.LJ.storeLong("lastBarTime", System.currentTimeMillis());
            TransmitHandler transmitHandler2 = this.LJIILJJIL;
            if (transmitHandler2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handler");
                transmitHandler2 = null;
            }
            QmiHandler.removeMessages2(transmitHandler2, 1);
            C1209880hTr c1209880hTrLJI5 = LJI();
            if (c1209880hTrLJI5 != null && (num = c1209880hTrLJI5.i) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = this.LJ.getInt("barStyleDisplayTimeGap", 3);
            }
            this.LJIIJ = iIntValue * 1000;
            this.LJIIL = LIZIZ();
            this.LJIILIIL = LIZLLL();
            AnimatorSet animatorSet = new AnimatorSet();
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.LJIIL, this.LJIILIIL);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS211S0200000_4(valueAnimatorOfInt, this, 23));
            animatorSet.play(valueAnimatorOfInt);
            animatorSet.setDuration(300L);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0hTw
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    this.a.LJIIJ();
                }
            });
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0hTx
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    this.a.LJIIJ();
                }
            });
            this.LJIILL = animatorSet;
            TransmitHandler transmitHandler3 = this.LJIILJJIL;
            if (transmitHandler3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handler");
            } else {
                transmitHandler = transmitHandler3;
            }
            transmitHandler.sendEmptyMessageDelayed(1, this.LJIIJ);
            return;
        }
        if (!style.equals("icon")) {
            return;
        }
        if (!Intrinsics.areEqual(LJ(), "icon")) {
            EnterMobParams enterMobParams5 = this.LJIIZILJ;
            if (enterMobParams5 != null) {
                enterFrom = enterMobParams5.getEnterFrom();
            } else {
                enterFrom = null;
            }
            EnterMobParams enterMobParams6 = this.LJIIZILJ;
            if (enterMobParams6 != null) {
                enterFromSecond2 = enterMobParams6.getEnterFromSecond();
            }
            C1205850hNM.LIZIZ(enterFrom, enterFromSecond2, "icon");
        }
        LJIIJJI();
        ImageView imageView3 = this.LJIIIZ;
        if (imageView3 != null) {
            imageView3.setVisibility(8);
        }
        TextView textView5 = this.LJIIIIZZ;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        RemoteImageView remoteImageView3 = this.LJII;
        if (remoteImageView3 != null) {
            remoteImageView3.setVisibility(0);
        }
        ConstraintLayout constraintLayout3 = this.LIZ;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(0);
        }
        C1209880hTr c1209880hTrLJI6 = LJI();
        if (c1209880hTrLJI6 != null) {
            c1209880hTrLJI6.a = "icon";
        }
        this.LJ.storeString("style", "icon");
    }

    public SearchAiGaokaoTips(ConstraintLayout constraintLayout, FragmentActivity activity, Fragment fragment) {
        LinearLayout linearLayout;
        RemoteImageView remoteImageView;
        TextView textView;
        ImageView imageView;
        EnterMobParams enterMobParams;
        NextLiveData<C1209890hTs> nextLiveData;
        NextLiveData<Integer> nextLiveData2;
        MutableLiveData<Boolean> mutableLiveData;
        NextLiveData<Boolean> nextLiveData3;
        String enterFrom;
        C1202560hI3 c1202560hI3Yk1;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = constraintLayout;
        this.LIZIZ = activity;
        this.LIZJ = fragment;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 710));
        String curUserId = AccountProxyService.get().userService().getCurUserId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(curUserId);
        sb.append("_repo_search_ai_gaokao_tips");
        this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 709));
        String enterFromSecond = null;
        if (constraintLayout != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.w2g);
        } else {
            linearLayout = null;
        }
        this.LJI = linearLayout;
        if (constraintLayout != null) {
            remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.w2h);
        } else {
            remoteImageView = null;
        }
        this.LJII = remoteImageView;
        if (constraintLayout != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.w2j);
        } else {
            textView = null;
        }
        this.LJIIIIZZ = textView;
        if (constraintLayout != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.w2f);
        } else {
            imageView = null;
        }
        this.LJIIIZ = imageView;
        this.LJIIJ = 3000;
        this.LJIIJJI = 24;
        C1200530hEm c1200530hEmLIZ = C895680YyB.LIZ(activity);
        if (c1200530hEmLIZ != null && (c1202560hI3Yk1 = c1200530hEmLIZ.Yk1()) != null) {
            enterMobParams = c1202560hI3Yk1.LIZ;
        } else {
            enterMobParams = null;
        }
        this.LJIIZILJ = enterMobParams;
        if (constraintLayout != null) {
            constraintLayout.setBackgroundResource(R.drawable.__res_0x7f08536f);
        }
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f0617fc));
        }
        if (constraintLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS57S0100000_20(this, 154));
        }
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS57S0100000_20(this, 155));
            imageView.setImageResource(R.drawable.__res_0x7f085370);
        }
        if (StringExtKt.isNotNullOrEmpty(LJFF())) {
            LJIIL("icon");
            if (enterMobParams != null) {
                enterFrom = enterMobParams.getEnterFrom();
                enterFromSecond = enterMobParams.getEnterFromSecond();
            } else {
                enterFrom = null;
            }
            C1205850hNM.LIZIZ(enterFrom, enterFromSecond, "icon");
        }
        C1209880hTr c1209880hTrLJI = LJI();
        if (c1209880hTrLJI != null && (nextLiveData3 = c1209880hTrLJI.k) != null) {
            nextLiveData3.observe(activity, new C2289208rH(new ALambdaS910S0100000_26(this, 358)));
        }
        SearchAiViewModel searchAiViewModelLIZ = C517580KBl.LIZ(activity);
        if (searchAiViewModelLIZ != null && (mutableLiveData = searchAiViewModelLIZ.j) != null) {
            mutableLiveData.observe(activity, new C2289208rH(new ALambdaS910S0100000_26(this, 359)));
        }
        C1209880hTr c1209880hTrLJI2 = LJI();
        if (c1209880hTrLJI2 != null && (nextLiveData2 = c1209880hTrLJI2.l) != null) {
            nextLiveData2.observe(activity, new C2289208rH(new ALambdaS910S0100000_26(this, 360)));
        }
        C1209880hTr c1209880hTrLJI3 = LJI();
        if (c1209880hTrLJI3 != null && (nextLiveData = c1209880hTrLJI3.b) != null) {
            nextLiveData.observe(activity, new C2289208rH(new ALambdaS910S0100000_26(this, 361)));
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.0hTt
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message msg) {
                AnimatorSet animatorSet;
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    int i = msg.what;
                    if (i != 1) {
                        if (i == 2 && (animatorSet = this.a.LJIILLIIL) != null) {
                            animatorSet.start();
                        }
                    } else {
                        AnimatorSet animatorSet2 = this.a.LJIILL;
                        if (animatorSet2 != null) {
                            animatorSet2.start();
                        }
                    }
                    StackCarrier.restore();
                    return false;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "SearchAiGaokaoTips_<init>_handler");
        this.LJIILJJIL = transmitHandler;
    }
}
