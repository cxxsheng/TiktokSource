package com.ss.android.ugc.aweme.shortvideo.ratio.ratiofunction;

import X.C0RA2;
import X.C0RAG;
import X.C0RAH;
import X.C0RAI;
import X.C0RAN;
import X.C0RAP;
import X.C0RAQ;
import X.C1339120kqJ;
import X.C1G59;
import X.C547901y6;
import X.C695360R9f;
import X.C695490R9s;
import X.C695520R9v;
import X.HandlerC285110Azi;
import X.InterfaceC695430R9m;
import X.InterfaceC705130ReW;
import X.InterpolatorC699070RNm;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.ToolsRecordFixSocialCameraChangePreview;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ratio.RecordRatioComponentV2;
import com.ss.android.ugc.aweme.shortvideo.ratio.ratiofunction.RecordRatioImplV2;
import com.ss.android.ugc.aweme.shortvideo.record.AnimType;
import com.ss.android.ugc.aweme.shortvideo.record.PhotoSessionCompanions$showExpandAnim$3;
import com.ss.android.ugc.aweme.shortvideo.record.PhotoSessionCompanions$showExpandAnim$6;
import com.ss.android.ugc.aweme.shortvideo.record.PhotoSessionCompanions$showShrinkAnim$3;
import com.ss.android.ugc.aweme.shortvideo.record.PhotoSessionCompanions$showShrinkAnim$6;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.view.RoundedCornerMaskView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.ALambdaS24S0600000_16;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS9S0600000_16;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class RecordRatioImplV2 implements InterfaceC705130ReW<InterfaceC695430R9m>, InterfaceC695430R9m {
    public final C0RAP a;
    public final ShortVideoContext b;
    public final LifecycleOwner c;
    public final List<Function6<C695360R9f, C695360R9f, Float, Integer, Integer, Float, Unit>> d;
    public Animator e;
    public int f;
    public RoundedCornerMaskView g;
    public ImageView h;
    public boolean i;
    public long j;
    public final HandlerC285110Azi k;
    public Function0<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public C0RAI f12512m;
    public final Lazy n;
    public final List<C0RAH> o;
    public View p;

    @Override // X.InterfaceC695430R9m
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIJJ() {
    }

    @Override // X.InterfaceC705130ReW
    public final C0RA2 getApi() {
        return this;
    }

    @Override // X.InterfaceC695430R9m
    public final boolean LIZ() {
        int i = this.f;
        if (i == 2 || i == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC695430R9m
    public final void hide() {
        View view = this.p;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordRatio");
            view = null;
        }
        view.setVisibility(8);
    }

    @Override // X.InterfaceC705130ReW
    public final void onDestroy() {
        Animator animator;
        ((ArrayList) this.d).clear();
        Animator animator2 = this.e;
        if (((animator2 != null && animator2.isRunning()) || !ToolsRecordFixSocialCameraChangePreview.LIZ()) && (animator = this.e) != null) {
            animator.end();
        }
        this.l = null;
    }

    @Override // X.InterfaceC695430R9m
    public final void remove() {
        C0RAN c0ran = (C0RAN) this.n.getValue();
        View child = this.p;
        if (child == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordRatio");
            child = null;
        }
        C0RAQ layer = C0RAQ.LIZ;
        Intrinsics.checkNotNullParameter(c0ran, "<this>");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(layer, "layer");
        c0ran.getCkCameraViewLikeFunction().LIZIZ(child, layer);
    }

    @Override // X.InterfaceC695430R9m
    public final void show() {
        boolean z;
        Iterator<C0RAH> it = this.o.iterator();
        loop0: while (true) {
            z = false;
            while (it.hasNext()) {
                boolean zLIZ = it.next().LIZ();
                if (z || zLIZ) {
                    z = true;
                }
            }
        }
        if (z) {
            C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "RecordRatioImplV2 intercept show");
            hide();
            return;
        }
        View view = this.p;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordRatio");
            view = null;
        }
        view.setVisibility(0);
    }

    @Override // X.InterfaceC705130ReW
    public final void init() throws Throwable {
        View view;
        View child = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.getActivity()), R.layout.__res_0x7f0d2e91, null, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordRatio");
            view = null;
        } else {
            view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        view.setVisibility(8);
        C0RAN c0ran = (C0RAN) this.n.getValue();
        View view2 = this.p;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recordRatio");
        } else {
            child = view2;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        C0RAQ layer = C0RAQ.LIZ;
        Intrinsics.checkNotNullParameter(c0ran, "<this>");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(layer, "layer");
        c0ran.getCkCameraViewLikeFunction().LJ(child, layoutParams, layer);
        this.g = (RoundedCornerMaskView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vog);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ne__res_0x7f0a5a4e);
    }

    @Override // X.InterfaceC695430R9m
    public final void LJI(C695520R9v listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIIJJI(C695490R9s listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIILIIL(Function0<Unit> onHideBlur) {
        Intrinsics.checkNotNullParameter(onHideBlur, "onHideBlur");
        this.l = onHideBlur;
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIIIIZZ(Function6<? super C695360R9f, ? super C695360R9f, ? super Float, ? super Integer, ? super Integer, ? super Float, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.d).add(listener);
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIILL(C0RAG interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ((ArrayList) this.o).add(interceptor);
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIJ(AnimType animType) {
        String str;
        Intrinsics.checkNotNullParameter(animType, "animType");
        if (animType == AnimType.SHRINK) {
            str = "ratio_in";
        } else {
            str = "ratio_out";
        }
        C547901y6.LIZ(System.currentTimeMillis() - this.j, str);
    }

    @Override // X.InterfaceC695430R9m
    public final void LJ(C695360R9f maskViewData) {
        Intrinsics.checkNotNullParameter(maskViewData, "maskViewData");
        RoundedCornerMaskView roundedCornerMaskView = this.g;
        if (roundedCornerMaskView != null) {
            roundedCornerMaskView.LIZ(maskViewData.LIZJ, maskViewData.LIZ - maskViewData.LJ, maskViewData.LIZIZ);
        }
        LJIL(null, maskViewData, 1.0f, maskViewData.LIZ - maskViewData.LJ, maskViewData.LIZIZ, maskViewData.LIZJ);
    }

    @Override // X.InterfaceC695430R9m
    public final void LJFF(int i, int i2) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDisplayViewRelayout [maskLeftWidth, maskDisplayWidth] | [");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(']');
        C1G59.LJIILJJIL(c1339120kqJ, "RecordRatioImplV2 Photo 3:4", StringBuilderCache.release(sb));
        RoundedCornerMaskView roundedCornerMaskView = this.g;
        if (roundedCornerMaskView != null) {
            roundedCornerMaskView.h = false;
            roundedCornerMaskView.c = i;
            roundedCornerMaskView.d = i2;
            roundedCornerMaskView.invalidate();
        }
    }

    @Override // X.InterfaceC695430R9m
    public final void LIZIZ(PhotoSessionCompanions$showExpandAnim$6 getBitmap, Function1 onStart, Function1 onEnd) {
        Intrinsics.checkNotNullParameter(getBitmap, "getBitmap");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
    }

    @Override // X.InterfaceC695430R9m
    public final void LJII(PhotoSessionCompanions$showShrinkAnim$3 onVEBlurReady, ALambdaS489S0200000_16 onStart, Function1 onEnd) {
        Intrinsics.checkNotNullParameter(onVEBlurReady, "onVEBlurReady");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIIJ(PhotoSessionCompanions$showShrinkAnim$6 getBitmap, Function1 onStart, Function1 onEnd) {
        Intrinsics.checkNotNullParameter(getBitmap, "getBitmap");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIJI(PhotoSessionCompanions$showExpandAnim$3 onVEBlurReady, ALambdaS489S0200000_16 onStart, Function1 onEnd) {
        Intrinsics.checkNotNullParameter(onVEBlurReady, "onVEBlurReady");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
    }

    public RecordRatioImplV2(RecordRatioComponentV2 lifeCycleOwner, C0RAP ckCameraViewContext, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(ckCameraViewContext, "ckCameraViewContext");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        this.a = ckCameraViewContext;
        this.b = shortVideoContext;
        this.c = lifeCycleOwner;
        this.d = new ArrayList();
        this.i = true;
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(lifeCycleOwner);
        QmiHandler.setName2(handlerC285110Azi, "RecordRatioImplV2_<init>_safeHandler");
        this.k = handlerC285110Azi;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 533));
        this.o = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0RAI, java.lang.Runnable] */
    @Override // X.InterfaceC695430R9m
    public final void LJIIIZ(final AnimType type, final long j, final boolean z, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(type, "type");
        ?? r3 = new Runnable() { // from class: X.0RAI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecordRatioImplV2 recordRatioImplV2 = this.a;
                if (recordRatioImplV2.f == 2) {
                    recordRatioImplV2.f = 0;
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("hide blur ");
                    sb.append(type.name());
                    sb.append(" delay: ");
                    sb.append(j);
                    ToolsLogUtil.i(c1339120kqJ, "Photo 3:4", StringBuilderCache.release(sb));
                    if (z) {
                        final ImageView imageView = this.a.h;
                        if (imageView != null) {
                            if (imageView.getVisibility() == 4) {
                                imageView.setAlpha(1.0f);
                            } else if (imageView.getTag(R.id.aks) == null) {
                                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                                imageView.setTag(R.id.aks, valueAnimatorOfFloat);
                                valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((View) imageView, 255));
                                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                                final Function0 function02 = null;
                                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.03bp
                                    public DelegateAnimatorListener _d_p;

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationCancel(Animator animator) {
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationRepeat(Animator animator) {
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationStart(Animator animator) {
                                    }

                                    @Override // android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animator) {
                                        imageView.setTag(R.id.aks, null);
                                        imageView.setVisibility(4);
                                        imageView.setAlpha(1.0f);
                                        Function0 function03 = function02;
                                        if (function03 != null) {
                                            function03.invoke();
                                        }
                                    }
                                });
                                valueAnimatorOfFloat.setDuration(80L);
                                valueAnimatorOfFloat.start();
                            }
                        }
                    } else {
                        ImageView imageView2 = this.a.h;
                        if (imageView2 != null) {
                            imageView2.setVisibility(8);
                        }
                    }
                    Function0<Unit> function03 = function0;
                    if (function03 != null) {
                        function03.invoke();
                    }
                    Function0<Unit> function04 = this.a.l;
                    if (function04 != null) {
                        function04.invoke();
                    }
                }
            }
        };
        C0RAI c0rai = this.f12512m;
        if (c0rai != null) {
            QmiHandler.removeCallbacks2(this.k, c0rai);
            this.f12512m = null;
        }
        if (j > 0) {
            this.f12512m = r3;
            this.k.postDelayed(r3, j);
        } else {
            r3.run();
        }
    }

    public final void LJIJJLI(final RoundedCornerMaskView topMaskView, final C695360R9f from, final C695360R9f to, final Function1<? super Animator, Unit> function1, final Function1<? super Animator, Unit> function12) {
        final RecordRatioImplV2$createAndStartAnimation$1 recordRatioImplV2$createAndStartAnimation$1 = new RecordRatioImplV2$createAndStartAnimation$1(this);
        Intrinsics.checkNotNullParameter(topMaskView, "topMaskView");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        final float f = from.LIZJ;
        final float f2 = to.LIZJ;
        final int i = from.LIZIZ;
        final int i2 = to.LIZIZ;
        final int i3 = from.LIZ - from.LJ;
        final int i4 = to.LIZ - to.LJ;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 100.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0R9j
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator an) {
                Intrinsics.checkNotNullParameter(an, "an");
                Object animatedValue = an.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                float f3 = fFloatValue / 100.0f;
                int i5 = (int) (i3 + ((i4 - r2) * f3));
                int i6 = (int) (i + ((i2 - r2) * f3));
                float f4 = f;
                float f5 = f4 + ((f2 - f4) * f3);
                topMaskView.LIZ(f5, i5, i6);
                recordRatioImplV2$createAndStartAnimation$1.invoke(from, to, Float.valueOf(fFloatValue), Integer.valueOf(i5), Integer.valueOf(i6), Float.valueOf(f5));
            }
        });
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC699070RNm(0.25d, 0.1d, 0.1d));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        this.e = valueAnimatorOfFloat;
        valueAnimatorOfFloat.removeAllListeners();
        Animator animator = this.e;
        if (animator != null) {
            TimonTransmit.android_animation_Animator_addListener(animator, new Animator.AnimatorListener() { // from class: X.0RAL
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator2) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator2) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    function12.invoke(animator2);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator2) {
                    function1.invoke(animator2);
                    RecordRatioImplV2 recordRatioImplV2 = this;
                    if (recordRatioImplV2.f == 1) {
                        recordRatioImplV2.f = 2;
                    }
                }
            });
        }
        Animator animator2 = this.e;
        if (animator2 != null) {
            animator2.start();
        }
    }

    public final void LJIL(C695360R9f c695360R9f, C695360R9f c695360R9f2, float f, int i, int i2, float f2) {
        Iterator<Function6<C695360R9f, C695360R9f, Float, Integer, Integer, Float, Unit>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().invoke(c695360R9f, c695360R9f2, Float.valueOf(f), Integer.valueOf(i), Integer.valueOf(i2), Float.valueOf(f2));
        }
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIIL(boolean z, Function3<? super Integer, ? super Integer, ? super Function0<Unit>, Unit> onVEBlurReady, C695360R9f from, C695360R9f to, Function1<? super Animator, Unit> onStart, Function1<? super Animator, Unit> onEnd) {
        Intrinsics.checkNotNullParameter(onVEBlurReady, "onVEBlurReady");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        Animator animator = this.e;
        if (animator != null && animator.isRunning()) {
            Animator animator2 = this.e;
            if (animator2 != null) {
                animator2.end();
            }
        } else {
            Animator animator3 = this.e;
            if (animator3 != null) {
                animator3.cancel();
            }
        }
        RoundedCornerMaskView roundedCornerMaskView = this.g;
        if (roundedCornerMaskView != null) {
            this.j = System.currentTimeMillis();
            this.f = 1;
            if (z) {
                onVEBlurReady.invoke(360, 640, new ALambdaS9S0600000_16(this, (RecordRatioImplV2) roundedCornerMaskView, (RoundedCornerMaskView) from, to, (C695360R9f) onStart, onEnd, (Function1<? super Animator, Unit>) 0));
            } else {
                LJIJJLI(roundedCornerMaskView, from, to, onStart, onEnd);
            }
        }
    }

    @Override // X.InterfaceC695430R9m
    public final void LJIILLIIL(boolean z, Function3<? super Integer, ? super Integer, ? super Function1<? super Bitmap, Unit>, Unit> getBitmap, C695360R9f from, C695360R9f to, Function1<? super Animator, Unit> onStart, Function1<? super Animator, Unit> onEnd) {
        Intrinsics.checkNotNullParameter(getBitmap, "getBitmap");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        Animator animator = this.e;
        if (animator != null && animator.isRunning()) {
            Animator animator2 = this.e;
            if (animator2 != null) {
                animator2.end();
            }
        } else {
            Animator animator3 = this.e;
            if (animator3 != null) {
                animator3.cancel();
            }
        }
        RoundedCornerMaskView roundedCornerMaskView = this.g;
        if (roundedCornerMaskView != null) {
            this.j = System.currentTimeMillis();
            this.f = 1;
            if (z) {
                getBitmap.invoke(360, 640, new ALambdaS24S0600000_16(this, (RecordRatioImplV2) roundedCornerMaskView, (RoundedCornerMaskView) from, to, (C695360R9f) onStart, onEnd, (Function1<? super Animator, Unit>) 0));
            } else {
                LJIJJLI(roundedCornerMaskView, from, to, onStart, new ALambdaS489S0200000_16((Function1) onEnd, (Function1<? super Animator, Unit>) this, (RecordRatioImplV2) 206));
            }
        }
    }
}
