package com.ss.android.ugc.pendant_base.enhance_pendant;

import X.AbstractC1130440fPj;
import X.C1130160fPH;
import X.C1134510fWI;
import X.C1135420fXl;
import X.C1138570fcq;
import X.InterfaceC1136760fZv;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceViewBlock;
import com.ss.android.ugc.pendant_base.view.base.SimpleRoundProgress;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS13S0202000_1;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class EnhanceViewBlock extends AbstractC1130440fPj {
    public final ViewGroup c;
    public final TransmitHandler d;
    public RemoteImageView e;
    public RemoteImageView f;
    public ObjectAnimator g;
    public ObjectAnimator h;
    public AnimatorSet i;
    public Typeface j;
    public C1130160fPH k;
    public C1130160fPH l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f14057m;
    public float n;
    public VideoPendantCircleStyle o;
    public VideoPendantReceiveStyle p;

    @Override // X.AbstractC1130440fPj
    public final View LIZLLL(ViewGroup parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.e = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.pxz);
        this.f = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.pyl);
        DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
        Context context = this.c.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        duxFontHelper.getFont(context, "DouyinSansBold.otf", new DuxFontHelper.Callback() { // from class: X.0fZK
            @Override // com.bytedance.dux.font.DuxFontHelper.Callback
            public final void onSuccess(Typeface result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.j = result;
            }

            @Override // com.bytedance.dux.font.DuxFontHelper.Callback
            public final void onFailed(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getFont onFailed, ");
                sb.append(e.getMessage());
                C1135420fXl.LIZ(StringBuilderCache.release(sb));
            }
        }, "dux_typeface", 6000L);
        return null;
    }

    public final void LJLIIL(VideoPendantReceiveStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("block updatePendantReceiveStyle, style=");
        sb.append(style);
        sb.append(", ");
        sb.append(this.c);
        C1135420fXl.LIZ(StringBuilderCache.release(sb));
        GoldBoosterKtxKt.LIZ(new ALambdaS550S0200000_25(this, style, 88));
    }

    public final void LLJZ(VideoPendantCircleStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePendantEnhanceVisibleStatus, ");
        sb.append(style);
        C1135420fXl.LIZ(StringBuilderCache.release(sb));
        GoldBoosterKtxKt.LIZ(new ALambdaS544S0200000_19(style, this, 96));
    }

    public final void LLLFF(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePlayetInsidePendant, getStrengthenStatus");
        boolean z2 = C1134510fWI.LIZ;
        sb.append(C1134510fWI.LIZ);
        sb.append(", isEnhanceView=");
        sb.append(z);
        C1135420fXl.LIZ(StringBuilderCache.release(sb));
        if (!z) {
            return;
        }
        GoldBoosterKtxKt.LIZ(new ALambdaS856S0100000_25(this, 456));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnhanceViewBlock(ViewGroup container, InterfaceC1136760fZv bCtx) {
        super(container, bCtx);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(bCtx, "bCtx");
        this.c = container;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "EnhanceViewBlock_<init>_handler");
        this.d = transmitHandler;
        this.j = Typeface.DEFAULT_BOLD;
        this.o = VideoPendantCircleStyle.NORMAL;
        this.p = VideoPendantReceiveStyle.NORMAL;
    }

    public final void LJJLJ(int i, int i2, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        GoldBoosterKtxKt.LIZ(new ALambdaS13S0202000_1(view, i, this, i2, 2));
    }

    public static void LLIFFJFJJ(final EnhanceViewBlock enhanceViewBlock, final boolean z, final boolean z2, final boolean z3) {
        final View view = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePendantInsideSize isEnhanceView=");
        sb.append(z);
        sb.append(", isEnhanceManual=");
        sb.append(z2);
        C1135420fXl.LIZ(StringBuilderCache.release(sb));
        enhanceViewBlock.d.post(new Runnable() { // from class: X.04FQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GenericDraweeHierarchy hierarchy;
                GenericDraweeHierarchy hierarchy2;
                int i;
                GenericDraweeHierarchy hierarchy3;
                GenericDraweeHierarchy hierarchy4;
                GenericDraweeHierarchy hierarchy5;
                GenericDraweeHierarchy hierarchy6;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = view;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(enhanceViewBlock.c, R.id.k2f)) == null) {
                    return;
                }
                if (z) {
                    if (z2) {
                        RemoteImageView remoteImageView = enhanceViewBlock.f;
                        if (remoteImageView != null && (hierarchy6 = remoteImageView.getHierarchy()) != null) {
                            hierarchy6.setFailureImage(R.drawable.__res_0x7f081c5e);
                        }
                        RemoteImageView remoteImageView2 = enhanceViewBlock.f;
                        if (remoteImageView2 != null && (hierarchy5 = remoteImageView2.getHierarchy()) != null) {
                            hierarchy5.setPlaceholderImage(R.drawable.__res_0x7f081c5e);
                        }
                    } else {
                        RemoteImageView remoteImageView3 = enhanceViewBlock.f;
                        if (remoteImageView3 != null && (hierarchy4 = remoteImageView3.getHierarchy()) != null) {
                            hierarchy4.setFailureImage(R.drawable.__res_0x7f081c5d);
                        }
                        RemoteImageView remoteImageView4 = enhanceViewBlock.f;
                        if (remoteImageView4 != null && (hierarchy3 = remoteImageView4.getHierarchy()) != null) {
                            hierarchy3.setPlaceholderImage(R.drawable.__res_0x7f081c5d);
                        }
                    }
                    if (z3) {
                        enhanceViewBlock.c.setClipToPadding(false);
                        enhanceViewBlock.c.setClipChildren(false);
                    }
                } else {
                    RemoteImageView remoteImageView5 = enhanceViewBlock.f;
                    if (remoteImageView5 != null && (hierarchy2 = remoteImageView5.getHierarchy()) != null) {
                        hierarchy2.setFailureImage(R.drawable.__res_0x7f084e2c);
                    }
                    RemoteImageView remoteImageView6 = enhanceViewBlock.f;
                    if (remoteImageView6 != null && (hierarchy = remoteImageView6.getHierarchy()) != null) {
                        hierarchy.setPlaceholderImage(R.drawable.__res_0x7f084e2c);
                    }
                    if (z3) {
                        enhanceViewBlock.c.setClipToPadding(true);
                        enhanceViewBlock.c.setClipChildren(true);
                    }
                }
                if (z) {
                    i = 56;
                } else {
                    i = 48;
                }
                final SimpleRoundProgress simpleRoundProgress = (SimpleRoundProgress) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.progress);
                if (simpleRoundProgress != null) {
                    EnhanceViewBlock enhanceViewBlock2 = enhanceViewBlock;
                    boolean z4 = z;
                    ViewGroup.LayoutParams layoutParams = simpleRoundProgress.getLayoutParams();
                    float f = i;
                    layoutParams.width = (int) UIUtils.dip2Px(enhanceViewBlock2.c.getContext(), f);
                    layoutParams.height = (int) UIUtils.dip2Px(enhanceViewBlock2.c.getContext(), f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleRoundProgress, layoutParams);
                    if (z4) {
                        simpleRoundProgress.setRoundWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 2.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    } else {
                        simpleRoundProgress.setRoundWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    TimonTransmit.android_view_View_post(simpleRoundProgress, new Runnable() { // from class: X.049N
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            SimpleRoundProgress simpleRoundProgress2 = simpleRoundProgress;
                            simpleRoundProgress2.k = null;
                            simpleRoundProgress2.requestLayout();
                            simpleRoundProgress2.invalidate();
                        }
                    });
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.k2b);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    enhanceViewBlock.LJJLJ(0, i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.lsg);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    enhanceViewBlock.LJJLJ(0, i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.k2c);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    enhanceViewBlock.LJJLJ(0, i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.k2k);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                    enhanceViewBlock.LJJLJ(0, i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.k2j);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                    enhanceViewBlock.LJJLJ(0, i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.i3z);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
                    enhanceViewBlock.LJJLJ(i, i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.k1_);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                    enhanceViewBlock.LJJLJ(i, i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.k23);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 != null) {
                    enhanceViewBlock.LJJLJ(i, i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.s_d_res_0x7f0a7e94);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 != null) {
                    enhanceViewBlock.LJJLJ(i, i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.wu9);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 != null) {
                    enhanceViewBlock.LJJLJ(i, i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.oft);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 != null) {
                    enhanceViewBlock.LJJLJ(i, i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.k2e);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 != null) {
                    enhanceViewBlock.LJJLJ(i, 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13);
                }
            }
        });
    }

    public final void LJJLIIJ(final VideoPendantCircleStyle style, final float f, final float f2, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(style, "style");
        GoldBoosterKtxKt.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceViewBlock$updateFullEnhanceAwardUI$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x00b4  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x015c  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x01c3  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x01f8  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    Method dump skipped, instructions count: 578
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceViewBlock$updateFullEnhanceAwardUI$1.invoke():java.lang.Object");
            }
        });
    }

    public final void LJJIJL(final View view, C1138570fcq interpolator, long j, long j2, long j3, long j4, final Animator.AnimatorListener animatorListener) {
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        if (view == null) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(j2);
        view.setScaleX(0.0f);
        view.setScaleY(0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleX", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(j);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleY", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(j);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(interpolator);
        animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 1.0f);
        objectAnimatorOfFloat4.setDuration(j3);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat5.setDuration(j4);
        objectAnimatorOfFloat5.setInterpolator(new LinearInterpolator());
        AnimatorSet animatorSet2 = this.i;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet3 = this.i;
        if (animatorSet3 != null) {
            animatorSet3.removeAllListeners();
        }
        this.i = null;
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.i = animatorSet4;
        animatorSet4.playSequentially(objectAnimatorOfFloat, animatorSet, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
        AnimatorSet animatorSet5 = this.i;
        if (animatorSet5 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet5, new AnimatorListenerAdapter() { // from class: X.03rJ
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    view.setVisibility(8);
                    Animator.AnimatorListener animatorListener2 = animatorListener;
                    if (animatorListener2 != null) {
                        animatorListener2.onAnimationCancel(animation);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    view.setVisibility(0);
                    Animator.AnimatorListener animatorListener2 = animatorListener;
                    if (animatorListener2 != null) {
                        animatorListener2.onAnimationStart(animation);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation, z);
                    view.setVisibility(8);
                    Animator.AnimatorListener animatorListener2 = animatorListener;
                    if (animatorListener2 != null) {
                        animatorListener2.onAnimationEnd(animation);
                    }
                }
            });
        }
        AnimatorSet animatorSet6 = this.i;
        if (animatorSet6 != null) {
            animatorSet6.start();
        }
    }
}
