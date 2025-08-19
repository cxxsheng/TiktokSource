package com.ss.android.ugc.pendant_base.new_user;

import X.C1126410fJE;
import X.C1126900fK1;
import X.C1126910fK2;
import X.C1130120fPD;
import X.C1130130fPE;
import X.C1132480fT1;
import X.C1132930fTk;
import X.C1132970fTo;
import X.C1132990fTq;
import X.C1133010fTs;
import X.C1133020fTt;
import X.C1141290fhE;
import X.C779860Ubl;
import X.C964490b64;
import X.InterfaceC1130140fPF;
import X.InterfaceC1132500fT3;
import X.InterfaceC1132550fT8;
import Y.AUListenerS204S0100000_19;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.UgLargeFontServiceDefaultImpl;
import com.ss.android.ugc.aweme.model.pendant_template.DylitePendantIcon;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.vibrator.ITaskPageVibratorService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.new_user.NewUserBlock;
import java.text.Format;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS195S1100000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class NewUserBlock implements InterfaceC1132500fT3 {
    public final View a;
    public final C1126410fJE b;
    public final Lazy c;
    public final Lazy d;

    @Override // X.InterfaceC1132500fT3
    public final void LJII(Long l) {
        if (l != null && l.longValue() >= 0) {
            float fLongValue = (l.longValue() * 1.0f) / 100;
            if (fLongValue >= 999.99d) {
                ALog.i("NewUserBlock", "formatRewardAmount is gt 999.99.");
                fLongValue = 999.99f;
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k3e)).setText(((Format) this.c.getValue()).format(Float.valueOf(fLongValue)));
            C1130130fPE.LIZ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k3e), UIUtils.sp2px(this.a.getContext(), C1126910fK2.LIZ(fLongValue)));
            return;
        }
        ALog.i("NewUserBlock", "rewardAmount is null.");
    }

    @Override // X.InterfaceC1132500fT3
    public final void LJJJIL(boolean z) {
        float fPendantScale;
        float fPendantScale2;
        ALog.i("VideoCountPendant", "restoreNormalPendent is called.");
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k2b).getVisibility() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hideWalletRewardCashInOpenState is called. withAnimation=");
            sb.append(z);
            ALog.i("VideoCountPendant", StringBuilderCache.release(sb));
            if (z) {
                int[] iArr = new int[2];
                Context context = this.a.getContext();
                float f = 122;
                C1126900fK1 c1126900fK1 = IUgLargeFontService.LIZ;
                c1126900fK1.getClass();
                IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
                if (iUgLargeFontServiceLIZ != null) {
                    fPendantScale = iUgLargeFontServiceLIZ.pendantScale();
                } else {
                    fPendantScale = 1.0f;
                }
                iArr[0] = (int) (UIUtils.dip2Px(context, MathKt__MathJVMKt.roundToInt(f * fPendantScale)) / 1.0f);
                Context context2 = this.a.getContext();
                float f2 = 48;
                c1126900fK1.getClass();
                IUgLargeFontService iUgLargeFontServiceLIZ2 = UgLargeFontServiceDefaultImpl.LIZ();
                if (iUgLargeFontServiceLIZ2 != null) {
                    fPendantScale2 = iUgLargeFontServiceLIZ2.pendantScale();
                } else {
                    fPendantScale2 = 1.0f;
                }
                iArr[1] = (int) (UIUtils.dip2Px(context2, MathKt__MathJVMKt.roundToInt(f2 * fPendantScale2)) / 1.0f);
                ValueAnimator duration = ValueAnimator.ofInt(iArr).setDuration(400L);
                Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                duration.addUpdateListener(new AUListenerS204S0100000_19(this, 8));
                TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0fP6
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
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.k2b).setVisibility(8);
                        InterfaceC1132550fT8 interfaceC1132550fT8 = (InterfaceC1132550fT8) this.a.b.query(InterfaceC1132550fT8.class);
                        if (interfaceC1132550fT8 != null) {
                            interfaceC1132550fT8.LLLILZLLLI(false);
                        }
                    }
                });
                duration.start();
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k2b).setVisibility(8);
            InterfaceC1132550fT8 interfaceC1132550fT8 = (InterfaceC1132550fT8) this.b.query(InterfaceC1132550fT8.class);
            if (interfaceC1132550fT8 == null) {
                return;
            }
            interfaceC1132550fT8.LLLILZLLLI(false);
        }
    }

    @Override // X.InterfaceC1132500fT3
    public final void LLLFFI(final Function0<Unit> function0) {
        float fPendantScale;
        float fPendantScale2;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k2b).getVisibility() == 0) {
            function0.invoke();
            ALog.i("NewUserBlock", "id_cl_extend_open is visible.");
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k2c), "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setStartDelay(400L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0VXb
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.k2c).setVisibility(0);
            }
        });
        int[] iArr = new int[2];
        Context context = this.a.getContext();
        float f = 48;
        C1126900fK1 c1126900fK1 = IUgLargeFontService.LIZ;
        c1126900fK1.getClass();
        IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
        if (iUgLargeFontServiceLIZ != null) {
            fPendantScale = iUgLargeFontServiceLIZ.pendantScale();
        } else {
            fPendantScale = 1.0f;
        }
        iArr[0] = (int) (UIUtils.dip2Px(context, MathKt__MathJVMKt.roundToInt(f * fPendantScale)) / 1.0f);
        Context context2 = this.a.getContext();
        float f2 = 122;
        c1126900fK1.getClass();
        IUgLargeFontService iUgLargeFontServiceLIZ2 = UgLargeFontServiceDefaultImpl.LIZ();
        if (iUgLargeFontServiceLIZ2 != null) {
            fPendantScale2 = iUgLargeFontServiceLIZ2.pendantScale();
        } else {
            fPendantScale2 = 1.0f;
        }
        iArr[1] = (int) (UIUtils.dip2Px(context2, MathKt__MathJVMKt.roundToInt(f2 * fPendantScale2)) / 1.0f);
        ValueAnimator duration = ValueAnimator.ofInt(iArr).setDuration(400L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        duration.addUpdateListener(new AUListenerS204S0100000_19(this, 7));
        TimonTransmit.android_animation_Animator_addListener(duration, new Animator.AnimatorListener() { // from class: X.0VXc
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.k2b).setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a, R.id.k2c).setVisibility(8);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(duration, objectAnimatorOfFloat);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(animatorSet);
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0VXT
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
                final NewUserBlock newUserBlock = this.a;
                TimonTransmit.android_view_View_post(newUserBlock.a, new Runnable() { // from class: X.0fOy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1132550fT8 interfaceC1132550fT8 = (InterfaceC1132550fT8) newUserBlock.b.query(InterfaceC1132550fT8.class);
                        if (interfaceC1132550fT8 != null) {
                            interfaceC1132550fT8.LLLILZLLLI(false);
                        }
                    }
                });
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        animatorSet2.start();
    }

    @Override // X.InterfaceC1132500fT3
    public final void LLIIZ(C1130120fPD rewardInfo) {
        C1132990fTq c1132990fTqLJJJLL;
        String strLIZ;
        String strLIZ2;
        String str;
        C1132970fTo c1132970fToLJFF;
        C1133010fTs c1133010fTsLJI;
        C1132930fTk c1132930fTkLJFF;
        C1132970fTo c1132970fToLJFF2;
        C1133010fTs c1133010fTsLJI2;
        C1132930fTk c1132930fTkLJII;
        C1132970fTo c1132970fToLJFF3;
        C1133010fTs c1133010fTsLJI3;
        C1132930fTk c1132930fTkLJII2;
        DylitePendantIcon dylitePendantIconLJFF;
        Intrinsics.checkNotNullParameter(rewardInfo, "rewardInfo");
        InterfaceC1130140fPF interfaceC1130140fPF = (InterfaceC1130140fPF) GoldPendantService.INSTANCE.query(InterfaceC1130140fPF.class);
        String strLJFF = null;
        if (interfaceC1130140fPF != null) {
            c1132990fTqLJJJLL = interfaceC1130140fPF.LJJJLL();
        } else {
            c1132990fTqLJJJLL = null;
        }
        ALog.i("NewUserBlock", "updateRewardCash is called.");
        String strLIZLLL = rewardInfo.LIZLLL();
        String strLIZIZ = rewardInfo.LIZIZ();
        Integer numLIZJ = rewardInfo.LIZJ();
        Long lLIZ = rewardInfo.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("walletIcon=");
        sb.append(strLIZLLL);
        sb.append(", rewardDesc=");
        sb.append(strLIZIZ);
        sb.append(", rewardType=");
        sb.append(numLIZJ);
        sb.append(", rewardAmount=");
        sb.append(lLIZ);
        ALog.i("NewUserBlock", StringBuilderCache.release(sb));
        if (lLIZ != null && lLIZ.longValue() >= 0) {
            float fLongValue = (lLIZ.longValue() * 1.0f) / 100;
            if (fLongValue >= 999.99d) {
                ALog.i("NewUserBlock", "formatRewardAmount is gt 999.99.");
                fLongValue = 999.99f;
            }
            if (c1132990fTqLJJJLL != null && (c1132970fToLJFF3 = c1132990fTqLJJJLL.LJFF()) != null && (c1133010fTsLJI3 = c1132970fToLJFF3.LJI()) != null && (c1132930fTkLJII2 = c1133010fTsLJI3.LJII()) != null && (dylitePendantIconLJFF = c1132930fTkLJII2.LJFF()) != null) {
                strLJFF = dylitePendantIconLJFF.LJFF();
            }
            ALambdaS195S1100000_19 aLambdaS195S1100000_19 = new ALambdaS195S1100000_19(this, strLIZLLL, 15);
            if (StringUtilsKt.isNonNullOrEmpty(strLJFF)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("load new user landing icon start url=");
                sb2.append(strLJFF);
                C779860Ubl.LIZJ("NewUserBlock", StringBuilderCache.release(sb2));
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k2z)).setVisibility(0);
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k2y)).setVisibility(8);
                C1141290fhE.LIZ("pendant_template", (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k2z), strLJFF, new ALambdaS492S0200000_19(this, (NewUserBlock) aLambdaS195S1100000_19, (Function0<Unit>) 122));
            } else {
                aLambdaS195S1100000_19.invoke();
            }
            String str2 = "#FFFFFF";
            if (c1132990fTqLJJJLL == null || (c1132970fToLJFF2 = c1132990fTqLJJJLL.LJFF()) == null || (c1133010fTsLJI2 = c1132970fToLJFF2.LJI()) == null || (c1132930fTkLJII = c1133010fTsLJI2.LJII()) == null || (strLIZ = c1132930fTkLJII.LIZ()) == null) {
                strLIZ = "#FFFFFF";
            }
            if (strLIZ.length() == 0) {
                strLIZ = "#FFFFFF";
            }
            Integer numLJI = UIExtKt.LJI(strLIZ);
            if (numLJI != null) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k3b)).setTextColor(numLJI.intValue());
            }
            if (c1132990fTqLJJJLL == null || (c1132970fToLJFF = c1132990fTqLJJJLL.LJFF()) == null || (c1133010fTsLJI = c1132970fToLJFF.LJI()) == null || (c1132930fTkLJFF = c1133010fTsLJI.LJFF()) == null || (strLIZ2 = c1132930fTkLJFF.LIZ()) == null) {
                strLIZ2 = "#FFFFFF";
            }
            if (strLIZ2.length() != 0) {
                str2 = strLIZ2;
            }
            Integer numLJI2 = UIExtKt.LJI(str2);
            if (numLJI2 != null) {
                int iIntValue = numLJI2.intValue();
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k3e)).setTextColor(iIntValue);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k3f)).setTextColor(iIntValue);
            }
            String str3 = ((Format) this.c.getValue()).format(Float.valueOf(fLongValue));
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k3e);
            str3.toString();
            textView.setText(str3);
            C1130130fPE.LIZ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k3e), UIUtils.sp2px(this.a.getContext(), C1126910fK2.LIZ(fLongValue)));
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k3f);
            if (numLIZJ != null) {
                if (numLIZJ.intValue() == 0) {
                    str = "金币";
                } else {
                    numLIZJ.intValue();
                    str = "元";
                }
            } else {
                str = "元";
            }
            textView2.setText(str);
            C1130130fPE.LIZ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k3f), UIUtils.sp2px(this.a.getContext(), 12.0f));
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k3b);
            if (strLIZIZ == null || strLIZIZ.length() == 0) {
                strLIZIZ = "我的现金";
            }
            textView3.setText(strLIZIZ);
            C1130130fPE.LIZ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k3b), UIUtils.sp2px(this.a.getContext(), 11.0f));
            return;
        }
        ALog.i("NewUserBlock", "rewardAmount is null.");
    }

    public NewUserBlock(View pendantView, C1126410fJE bContext) {
        Intrinsics.checkNotNullParameter(pendantView, "pendantView");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        this.a = pendantView;
        this.b = bContext;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(605));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(678));
    }

    @Override // X.InterfaceC1132500fT3
    public final void LLLLII(int i, Integer num, final C964490b64 c964490b64, final Function1 function1, final C1132480fT1 c1132480fT1) {
        C1132990fTq c1132990fTqLJJJLL;
        String strLIZ;
        String str;
        C1132970fTo c1132970fToLJFF;
        C1133010fTs c1133010fTsLJI;
        C1133020fTt c1133020fTtLJ;
        C1132930fTk c1132930fTkLJIIIIZZ;
        ALog.i("NewUserBlock", "playRewardCashAnimation is called.");
        final ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k2i);
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k2b).getVisibility() != 0) {
            ALog.i("NewUserBlock", "id_cl_extend_open visibility is not visible.");
            function1.invoke(Boolean.FALSE);
            return;
        }
        float f = (i * 1.0f) / 100;
        InterfaceC1130140fPF interfaceC1130140fPF = (InterfaceC1130140fPF) GoldPendantService.INSTANCE.query(InterfaceC1130140fPF.class);
        if (interfaceC1130140fPF != null) {
            c1132990fTqLJJJLL = interfaceC1130140fPF.LJJJLL();
        } else {
            c1132990fTqLJJJLL = null;
        }
        String str2 = "#FFDD85";
        if (c1132990fTqLJJJLL == null || (c1132970fToLJFF = c1132990fTqLJJJLL.LJFF()) == null || (c1133010fTsLJI = c1132970fToLJFF.LJI()) == null || (c1133020fTtLJ = c1133010fTsLJI.LJ()) == null || (c1132930fTkLJIIIIZZ = c1133020fTtLJ.LJIIIIZZ()) == null || (strLIZ = c1132930fTkLJIIIIZZ.LIZ()) == null) {
            strLIZ = "#FFDD85";
        }
        if (strLIZ.length() != 0) {
            str2 = strLIZ;
        }
        Integer numLJI = UIExtKt.LJI(str2);
        if (numLJI != null) {
            int iIntValue = numLJI.intValue();
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k3c)).setTextColor(iIntValue);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k3d)).setTextColor(iIntValue);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k3c);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('+');
        sb.append(((Format) this.c.getValue()).format(Float.valueOf(f)));
        textView.setText(StringBuilderCache.release(sb));
        C1130130fPE.LIZ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k3c), UIUtils.sp2px(this.a.getContext(), 18.0f));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k3d);
        if (num != null) {
            if (num.intValue() == 0) {
                str = "金币";
            } else {
                num.intValue();
                str = "元";
            }
        } else {
            str = "元";
        }
        textView2.setText(str);
        C1130130fPE.LIZ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.k3d), UIUtils.sp2px(this.a.getContext(), 11.0f));
        if (i <= 0) {
            ALog.i("NewUserBlock", "The CashCount is lt zero, So it cannot play reward cash animation.");
            function1.invoke(Boolean.FALSE);
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(constraintLayout, "translationY", 0.0f, -UIUtils.dip2Px(this.a.getContext(), 12.0f));
        objectAnimatorOfFloat.setDuration(700L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(constraintLayout, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(700L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(constraintLayout, "alpha", 1.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(400L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(constraintLayout, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat4.setDuration(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(animatorSet, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0Wte
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.FALSE);
                }
                Animator.AnimatorListener animatorListener = c1132480fT1;
                if (animatorListener != null) {
                    animatorListener.onAnimationCancel(animation);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                constraintLayout.setVisibility(8);
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.TRUE);
                }
                Animator.AnimatorListener animatorListener = c1132480fT1;
                if (animatorListener != null) {
                    animatorListener.onAnimationEnd(animation);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Animator.AnimatorListener animatorListener = c1132480fT1;
                if (animatorListener != null) {
                    animatorListener.onAnimationStart(animation);
                }
                constraintLayout.setVisibility(0);
                ((ITaskPageVibratorService) this.d.getValue()).tryPlayContinuousWithDuration("new_video_finish", c964490b64);
            }
        });
        animatorSet2.start();
    }
}
