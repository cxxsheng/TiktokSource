package com.ss.android.ugc.pendant_base.normalize.block;

import X.AbstractC1130440fPj;
import X.C1064603zF;
import X.C10K4;
import X.C1127030fKE;
import X.C1132930fTk;
import X.C1133020fTt;
import X.C1133030fTu;
import X.C1133210fUC;
import X.C1133220fUD;
import X.C1138540fcn;
import X.InterfaceC1136760fZv;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.ug_common.lottie.RemoteLottieView;
import com.ss.android.ugc.aweme.view.StrokeTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant_base.normalize.block.LongVideoLottieGuideBlock;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class LongVideoLottieGuideBlock extends AbstractC1130440fPj {
    public View c;
    public RemoteLottieView d;
    public RemoteLottieView e;
    public RemoteLottieView f;
    public DuxImageView g;
    public float h;

    public final void LJJLIIJ() {
        ViewGroup.LayoutParams layoutParams;
        View view = this.c;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, MathKt__MathJVMKt.roundToInt(this.h * 48.0d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, MathKt__MathJVMKt.roundToInt(this.h * 48.0d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            View view2 = this.c;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
        }
    }

    public static void LJJIJL(View view) {
        ViewParent parent;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        View view2 = null;
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof ViewGroup) {
            ViewParent parent2 = view.getParent();
            if (parent2 instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent2;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.setClipToPadding(false);
            }
            ViewParent parent3 = view.getParent();
            if ((parent3 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent3) != null) {
                viewGroup2.setClipChildren(false);
            }
            Object parent4 = view.getParent();
            if (parent4 instanceof View) {
                view2 = (View) parent4;
            }
            LJJIJL(view2);
        }
    }

    @Override // X.AbstractC1130440fPj
    public final View LIZLLL(ViewGroup parentView) throws Throwable {
        RemoteLottieView remoteLottieView;
        RemoteLottieView remoteLottieView2;
        RemoteLottieView remoteLottieView3;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parentView.getContext()), R.layout.__res_0x7f0d27af, parentView, false);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        DuxImageView duxImageView = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            remoteLottieView = (RemoteLottieView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sam);
        } else {
            remoteLottieView = null;
        }
        this.d = remoteLottieView;
        View view = this.c;
        if (view != null) {
            remoteLottieView2 = (RemoteLottieView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p9p);
        } else {
            remoteLottieView2 = null;
        }
        this.e = remoteLottieView2;
        View view2 = this.c;
        if (view2 != null) {
            remoteLottieView3 = (RemoteLottieView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.p8w);
        } else {
            remoteLottieView3 = null;
        }
        this.f = remoteLottieView3;
        View view3 = this.c;
        if (view3 != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.sal);
        }
        this.g = duxImageView;
        LJJLIIJ();
        return this.c;
    }

    public final void LJIJJ(C1133220fUD lottieGuideData) {
        Intrinsics.checkNotNullParameter(lottieGuideData, "lottieGuideData");
        DuxImageView duxImageView = this.g;
        if (duxImageView != null) {
            duxImageView.setVisibility(0);
        }
        RemoteLottieView remoteLottieView = this.d;
        if (remoteLottieView != null) {
            remoteLottieView.setVisibility(8);
        }
        View view = this.c;
        if (view != null) {
            view.setVisibility(0);
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) lottieGuideData.LIZJ);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
        lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(101));
        lightenImageRequestBuilderLoad.intoImageView(this.g);
        lightenImageRequestBuilderLoad.display();
        RemoteLottieView remoteLottieView2 = this.d;
        if (remoteLottieView2 != null) {
            RemoteLottieView.LIZJ(remoteLottieView2, "normalized_guide_lottie", lottieGuideData.LIZ, new ALambdaS909S0100000_25(this, 300));
        }
    }

    public final void LJJJZ(C1133020fTt c1133020fTt) {
        String strLIZLLL;
        String strLJI = null;
        if (c1133020fTt != null && c1133020fTt.LJFF() != null) {
            LJJIJL(this.c);
            RemoteLottieView remoteLottieView = this.e;
            if (remoteLottieView != null) {
                C1133030fTu c1133030fTuLJFF = c1133020fTt.LJFF();
                if (c1133030fTuLJFF != null) {
                    strLIZLLL = c1133030fTuLJFF.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                C1133030fTu c1133030fTuLJFF2 = c1133020fTt.LJFF();
                if (c1133030fTuLJFF2 != null) {
                    strLJI = c1133030fTuLJFF2.LJI();
                }
                RemoteLottieView.LIZJ(remoteLottieView, "top_extend_animation", new C1133210fUC(strLIZLLL, strLJI), new ALambdaS909S0100000_25(this, 299));
                return;
            }
            return;
        }
        RemoteLottieView remoteLottieView2 = this.e;
        if (remoteLottieView2 != null) {
            remoteLottieView2.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LongVideoLottieGuideBlock(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        super(pendant, bContext);
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        this.h = 1.0f;
    }

    public final void LJIILLIIL(boolean z, C1132930fTk c1132930fTk, final C1133020fTt c1133020fTt) {
        StrokeTextView strokeTextView;
        float fIntValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("123playCenterTextAnimation ");
        sb.append(z);
        sb.append(", title");
        sb.append(c1132930fTk);
        ALog.i("NormalizedLottieGuideBlock", StringBuilderCache.release(sb));
        View view = this.c;
        if (view != null && (strokeTextView = (StrokeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2m9_res_0x7f0aba20)) != null) {
            if (z) {
                if (c1132930fTk == null) {
                    return;
                }
                View view2 = this.c;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                RemoteLottieView remoteLottieView = this.f;
                if (remoteLottieView != null) {
                    remoteLottieView.setVisibility(0);
                }
                RemoteLottieView remoteLottieView2 = this.f;
                if (remoteLottieView2 != null) {
                    remoteLottieView2.playAnimation();
                }
                ALog.i("NormalizedLottieGuideBlock", "1play center title bg animation lottie");
                UIUtils.setViewVisibility(strokeTextView, 0);
                strokeTextView.setTypeface(C1064603zF.LIZ(strokeTextView.getContext()));
                strokeTextView.setText(c1132930fTk.LJII());
                String strLIZ = c1132930fTk.LIZ();
                if (strLIZ == null) {
                    strLIZ = "#FF2D60";
                }
                strokeTextView.setTextColor(C1127030fKE.LIZ(strLIZ));
                Integer numLIZLLL = c1132930fTk.LIZLLL();
                if (numLIZLLL != null) {
                    fIntValue = numLIZLLL.intValue();
                } else {
                    fIntValue = 15.0f;
                }
                strokeTextView.setTextSize(1, fIntValue);
                strokeTextView.j = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                strokeTextView.k = -1;
                strokeTextView.init();
                AnimatorSet animatorSet = new AnimatorSet();
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(ObjectAnimator.ofFloat(strokeTextView, "scaleX", 0.0f, 1.05f).setDuration(170L), ObjectAnimator.ofFloat(strokeTextView, "scaleY", 0.0f, 1.05f).setDuration(170L));
                animatorSet2.setInterpolator(new C1138540fcn());
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playTogether(ObjectAnimator.ofFloat(strokeTextView, "scaleX", 1.05f, 1.0f).setDuration(80L), ObjectAnimator.ofFloat(strokeTextView, "scaleY", 1.05f, 1.0f).setDuration(80L));
                animatorSet3.setInterpolator(new C1138540fcn());
                animatorSet.playSequentially(animatorSet2, animatorSet3);
                animatorSet.start();
                View view3 = this.c;
                if (view3 != null) {
                    TimonTransmit.android_view_View_postDelayed(view3, new Runnable() { // from class: X.0fVH
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJIILLIIL(false, null, c1133020fTt);
                            final LongVideoLottieGuideBlock longVideoLottieGuideBlock = this.a;
                            View view4 = longVideoLottieGuideBlock.c;
                            if (view4 != null) {
                                final C1133020fTt c1133020fTt2 = c1133020fTt;
                                TimonTransmit.android_view_View_postDelayed(view4, new Runnable() { // from class: X.0fVR
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        longVideoLottieGuideBlock.LJJJZ(c1133020fTt2);
                                    }
                                }, 200L);
                            }
                            this.a.LJJJZ(c1133020fTt);
                        }
                    }, PageSessionHandleDelay.DEFAULT);
                    return;
                }
                return;
            }
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.playTogether(ObjectAnimator.ofFloat(strokeTextView, "scaleX", 1.0f, 0.0f).setDuration(167L), ObjectAnimator.ofFloat(strokeTextView, "scaleY", 1.0f, 0.0f).setDuration(167L));
            RemoteLottieView remoteLottieView3 = this.f;
            if (remoteLottieView3 != null) {
                remoteLottieView3.setVisibility(8);
            }
            animatorSet4.setInterpolator(new C1138540fcn());
            animatorSet4.start();
        }
    }
}
