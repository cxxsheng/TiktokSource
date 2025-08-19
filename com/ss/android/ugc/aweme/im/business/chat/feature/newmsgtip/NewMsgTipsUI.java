package com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip;

import X.C0MYV;
import X.C1707880uR5;
import X.C1716330uei;
import X.C1716390ueo;
import X.C1716420uer;
import X.C1720520ulT;
import X.C2286708qs;
import X.InterfaceC1728110uxi;
import X.InterpolatorC1383470lzq;
import Y.ACListenerS42S0100000_4;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS47S0001000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class NewMsgTipsUI extends RipsUI<NewMsgTipLogic, C1716390ueo> {
    public static final C1716420uer Companion = new Object() { // from class: X.0uer
    };
    public final C1716330uei actionParam;
    public C1716390ueo lastState;
    public LinearLayout mNewMessageBgView;
    public DmtTextView mNewMessageCount;
    public ImageView mNewMsgIcon;
    public View mNewReadMessageTips;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d1cda;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // 
    public C1716330uei getActionParam() {
        return this.actionParam;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1716390ueo initialState() {
        return new C1716390ueo(0, false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public NewMsgTipLogic provideLogic() {
        return new NewMsgTipLogic(getRipsContext().LJI(), getActionParam());
    }

    public final void initView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.r5r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mNewReadMessageTips = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.r5p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mNewMessageCount = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.r5q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mNewMsgIcon = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.r5s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.mNewMessageBgView = linearLayout;
        String str = C1720520ulT.LIZ;
        View view = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNewMessageBgView");
            linearLayout = null;
        }
        C1720520ulT.LIZLLL(0, linearLayout);
        View view2 = this.mNewReadMessageTips;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNewReadMessageTips");
        } else {
            view = view2;
        }
        view.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 319));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewMsgTipsUI(InterfaceC1728110uxi ripsContext) {
        this(ripsContext, null);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
    }

    private final int dpToPx(int i) {
        return ZoomUtils.LJI((Context) getInjectionAware().get(Context.class, null), i);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        initView();
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C2286708qs(new ALambdaS918S0100000_34(this, 376)));
    }

    public final void showMessageCount(C1716390ueo c1716390ueo) throws Resources.NotFoundException {
        String string;
        DmtTextView dmtTextView = this.mNewMessageCount;
        DmtTextView dmtTextView2 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNewMessageCount");
            dmtTextView = null;
        }
        C1707880uR5.LJFF(dmtTextView);
        DmtTextView dmtTextView3 = this.mNewMessageCount;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNewMessageCount");
        } else {
            dmtTextView2 = dmtTextView3;
        }
        Resources resources = getRootView().getContext().getResources();
        int i = c1716390ueo.a;
        if (i > 99) {
            string = resources.getString(R.string.__res_0x7f114c66, resources.getString(R.string.__res_0x7f114c62));
        } else {
            string = resources.getString(R.string.__res_0x7f114c66, String.valueOf(i));
        }
        dmtTextView2.setText(string);
    }

    public final void onNewMsgTipStataChange(final C1716390ueo toState) {
        C1716390ueo c1716390ueo = this.lastState;
        int iDpToPx = dpToPx(117);
        final int iDpToPx2 = dpToPx(12);
        final int iDpToPx3 = dpToPx(14);
        int iDpToPx4 = dpToPx(40);
        final int iDpToPx5 = dpToPx(16);
        final int iDpToPx6 = dpToPx(12);
        if (c1716390ueo != null) {
            LinearLayout linearLayout = this.mNewMessageBgView;
            DmtTextView dmtTextView = null;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNewMessageBgView");
                linearLayout = null;
            }
            C0MYV.LIZJ(linearLayout, new ALambdaS47S0001000_34(iDpToPx, 7));
            Intrinsics.checkNotNullParameter(toState, "toState");
            if (c1716390ueo.LIZIZ() && toState.a > 0 && toState.b) {
                InterpolatorC1383470lzq interpolatorC1383470lzq = new InterpolatorC1383470lzq() { // from class: X.0lzw
                    {
                        PointF pointF = this.LIZIZ;
                        pointF.x = 0.4f;
                        pointF.y = 0.0f;
                        PointF pointF2 = this.LIZJ;
                        pointF2.x = 0.2f;
                        pointF2.y = 1.0f;
                    }
                };
                DmtTextView dmtTextView2 = this.mNewMessageCount;
                if (dmtTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNewMessageCount");
                    dmtTextView2 = null;
                }
                dmtTextView2.setAlpha(0.0f);
                DmtTextView dmtTextView3 = this.mNewMessageCount;
                if (dmtTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNewMessageCount");
                } else {
                    dmtTextView = dmtTextView3;
                }
                final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(dmtTextView, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(150L);
                objectAnimatorOfFloat.setStartDelay((long) (150 * 0.4f));
                objectAnimatorOfFloat.setInterpolator(interpolatorC1383470lzq);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0lWM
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
                        IMLog2.LJIIJ(IMModuleTag.CHAT_ROOM, "textAlphaAnimator onAnimationStart ", null);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        DmtTextView dmtTextView4 = null;
                        IMLog2.LJIIJ(IMModuleTag.CHAT_ROOM, "textAlphaAnimator onAnimationEnd set alpha 1f", null);
                        DmtTextView dmtTextView5 = this.a.mNewMessageCount;
                        if (dmtTextView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mNewMessageCount");
                        } else {
                            dmtTextView4 = dmtTextView5;
                        }
                        dmtTextView4.setAlpha(1.0f);
                    }
                });
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iDpToPx4, iDpToPx);
                valueAnimatorOfInt.setDuration(150L);
                valueAnimatorOfInt.setInterpolator(interpolatorC1383470lzq);
                valueAnimatorOfInt.addUpdateListener(new AUListenerS213S0100000_29(this, 79));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0lWN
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
                        IMLog2.LJIIJ(IMModuleTag.CHAT_ROOM, "containerWidthAnimator onAnimationStart", null);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) throws Resources.NotFoundException {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        IMLog2.LJIIJ(IMModuleTag.CHAT_ROOM, "containerWidthAnimator onAnimationEnd ", null);
                        this.a.showMessageCount(toState);
                        objectAnimatorOfFloat.start();
                    }
                });
                ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(iDpToPx5, iDpToPx2);
                valueAnimatorOfInt2.setDuration(150L);
                valueAnimatorOfInt2.setInterpolator(interpolatorC1383470lzq);
                valueAnimatorOfInt2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipsUI$onNewMsgTipStataChange$iconSizeAnimator$1$1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue = ((Integer) animatedValue).intValue();
                        int i = iDpToPx5;
                        Intrinsics.checkNotNull(it.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Int");
                        final float fIntValue = (i - ((Integer) r0).intValue()) / (iDpToPx5 - iDpToPx2);
                        ImageView imageView = this.mNewMsgIcon;
                        ImageView imageView2 = null;
                        if (imageView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mNewMsgIcon");
                            imageView = null;
                        }
                        final int i2 = iDpToPx3;
                        final int i3 = iDpToPx6;
                        C0MYV.LIZJ(imageView, new Function1<ViewGroup.MarginLayoutParams, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.newmsgtip.NewMsgTipsUI$onNewMsgTipStataChange$iconSizeAnimator$1$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(ViewGroup.MarginLayoutParams marginLayoutParams) {
                                ViewGroup.MarginLayoutParams updateLayoutParams = marginLayoutParams;
                                Intrinsics.checkNotNullParameter(updateLayoutParams, "$this$updateLayoutParams");
                                int i4 = i2;
                                updateLayoutParams.setMarginStart(((int) ((i4 - r2) * fIntValue)) + i3);
                                return Unit.INSTANCE;
                            }
                        });
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ration ");
                        sb.append(fIntValue);
                        IMLog.LIZ(StringBuilderCache.release(sb));
                        ImageView imageView3 = this.mNewMsgIcon;
                        if (imageView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mNewMsgIcon");
                            imageView3 = null;
                        }
                        IndicatorExternalsKt.LIZ(imageView3, iIntValue);
                        ImageView imageView4 = this.mNewMsgIcon;
                        if (imageView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mNewMsgIcon");
                        } else {
                            imageView2 = imageView4;
                        }
                        IMViewExtKt.LIZIZ(imageView2, iIntValue);
                    }
                });
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(valueAnimatorOfInt, valueAnimatorOfInt2);
                animatorSet.start();
            } else {
                directShowNewState(toState, iDpToPx, iDpToPx3, iDpToPx2, iDpToPx6, iDpToPx4, iDpToPx5);
            }
        } else {
            directShowNewState(toState, iDpToPx, iDpToPx3, iDpToPx2, iDpToPx6, iDpToPx4, iDpToPx5);
        }
        this.lastState = toState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewMsgTipsUI(InterfaceC1728110uxi ripsContext, C1716330uei c1716330uei) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.actionParam = c1716330uei;
    }

    private final void directShowNewState(C1716390ueo c1716390ueo, int i, int i2, int i3, int i4, int i5, int i6) throws Resources.NotFoundException {
        IMLog.i(String.valueOf(c1716390ueo));
        View view = null;
        if (c1716390ueo.b) {
            View view2 = this.mNewReadMessageTips;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNewReadMessageTips");
                view2 = null;
            }
            C1707880uR5.LJFF(view2);
            if (c1716390ueo.a > 0) {
                LinearLayout linearLayout = this.mNewMessageBgView;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNewMessageBgView");
                    linearLayout = null;
                }
                IndicatorExternalsKt.LIZ(linearLayout, i);
                ImageView imageView = this.mNewMsgIcon;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNewMsgIcon");
                    imageView = null;
                }
                C0MYV.LIZJ(imageView, new ALambdaS47S0001000_34(i2, 4));
                DmtTextView dmtTextView = this.mNewMessageCount;
                if (dmtTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNewMessageCount");
                    dmtTextView = null;
                }
                dmtTextView.setAlpha(1.0f);
                showMessageCount(c1716390ueo);
                ImageView imageView2 = this.mNewMsgIcon;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNewMsgIcon");
                    imageView2 = null;
                }
                IndicatorExternalsKt.LIZ(imageView2, i3);
                ImageView imageView3 = this.mNewMsgIcon;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mNewMsgIcon");
                } else {
                    view = imageView3;
                }
                IMViewExtKt.LIZIZ(view, i3);
                return;
            }
            LinearLayout linearLayout2 = this.mNewMessageBgView;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNewMessageBgView");
                linearLayout2 = null;
            }
            IndicatorExternalsKt.LIZ(linearLayout2, i5);
            ImageView imageView4 = this.mNewMsgIcon;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNewMsgIcon");
                imageView4 = null;
            }
            C0MYV.LIZJ(imageView4, new ALambdaS47S0001000_34(i4, 5));
            DmtTextView dmtTextView2 = this.mNewMessageCount;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNewMessageCount");
                dmtTextView2 = null;
            }
            C1707880uR5.LIZLLL(dmtTextView2);
            ImageView imageView5 = this.mNewMsgIcon;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNewMsgIcon");
                imageView5 = null;
            }
            IndicatorExternalsKt.LIZ(imageView5, i6);
            ImageView imageView6 = this.mNewMsgIcon;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mNewMsgIcon");
            } else {
                view = imageView6;
            }
            IMViewExtKt.LIZIZ(view, i6);
            return;
        }
        LinearLayout linearLayout3 = this.mNewMessageBgView;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNewMessageBgView");
            linearLayout3 = null;
        }
        C0MYV.LIZJ(linearLayout3, new ALambdaS47S0001000_34(i5, 6));
        View view3 = this.mNewReadMessageTips;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mNewReadMessageTips");
        } else {
            view = view3;
        }
        C1707880uR5.LIZLLL(view);
    }
}
