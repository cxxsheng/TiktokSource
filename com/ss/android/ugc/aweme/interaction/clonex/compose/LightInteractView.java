package com.ss.android.ugc.aweme.interaction.clonex.compose;

import X.C05G7;
import X.C0XNL;
import X.C1783520wP5;
import X.C1ARU;
import X.C1ARV;
import X.C1ARW;
import X.C1ARY;
import X.C1ARZ;
import X.C21412118k8;
import X.C2183631ARi;
import X.InterfaceC1774560wAd;
import X.InterfaceC2181411AIu;
import X.InterfaceC2183591ARe;
import X.RunnableC1837470xo6;
import X.RunnableC21566419Ln;
import X.RunnableC21566519Lo;
import X.RunnableC2183551ARa;
import Y.ACListenerS82S0100000_46;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS190S0100000_2;
import Y.AUListenerS62S0400000_44;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.SystemClock;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.interaction.clonex.compose.LightInteractView;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class LightInteractView extends FrameLayout implements View.OnTouchListener, InterfaceC1774560wAd {
    public static final int M;
    public static final int N;

    /* renamed from: O, reason: collision with root package name */
    public static final int f10938O;
    public final RunnableC1837470xo6 A;
    public boolean B;
    public final C1ARY C;
    public float D;
    public float E;
    public View F;
    public C1ARU G;
    public final int[] H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f10939J;
    public boolean K;
    public final RunnableC2183551ARa L;
    public int a;
    public final int b;
    public final LinearLayout c;
    public final InteractHorizontalScrollView d;
    public final TextView e;
    public final TextView f;
    public final View g;
    public final View h;
    public final ViewGroup i;
    public final C05G7 j;
    public final View k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final View f10940m;
    public final Point n;
    public boolean o;
    public boolean p;
    public boolean q;
    public C2183631ARi r;
    public InterfaceC2181411AIu s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC2183591ARe f10941t;
    public final C1ARZ u;
    public int v;
    public long w;
    public boolean x;
    public final RunnableC21566519Lo y;
    public final RunnableC21566419Ln z;

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    public final InterfaceC2181411AIu getOnBtnClickListener() {
        return this.s;
    }

    public final InterfaceC2183591ARe getOnInteractListener() {
        return this.f10941t;
    }

    static {
        int iLIZJ = (int) FunctoolsKt.LIZJ(58);
        M = iLIZJ;
        FunctoolsKt.LIZJ(54);
        N = (int) FunctoolsKt.LIZJ(8);
        f10938O = iLIZJ;
    }

    private final GradientDrawable getRedPointDrawable() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        return gradientDrawable;
    }

    public final void LIZJ() {
        if (this.a != 0) {
            this.l = this.c.getChildCount() / 2;
            LJ();
            LJI(this);
            setState(0);
        }
    }

    public final void LJ() {
        Iterator<Integer> it = RangesKt___RangesKt.until(0, this.c.getChildCount()).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            if (this.l != iNextInt) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.c, iNextInt).setVisibility(4);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.c, iNextInt).setVisibility(0);
            }
        }
    }

    public final void LJII() {
        C1ARU c1aru;
        String strLIZ;
        boolean z;
        ComposeUserModel composeUserModel;
        boolean z2;
        boolean z3;
        View view = this.F;
        if (view == null || (c1aru = this.G) == null) {
            return;
        }
        int[] iArr = this.H;
        if (iArr[0] == 0) {
            iArr[0] = view.getLeft() - this.d.getScrollX();
            this.H[1] = view.getTop() + this.f10940m.getTop();
        }
        final SimpleDraweeView simpleDraweeView = new SimpleDraweeView(getContext());
        if (c1aru instanceof C1ARW) {
            simpleDraweeView.setActualImageResource(((C1ARW) c1aru).LIZIZ);
        } else if ((c1aru instanceof C1ARV) && (strLIZ = ((C1ARV) c1aru).LIZIZ.LIZ()) != null) {
            int i = M;
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
            imageDecodeOptionsBuilder.setForceStaticImage(true);
            ImageDecodeOptions imageDecodeOptionsBuild = imageDecodeOptionsBuilder.build();
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(strLIZ));
            imageRequestBuilderNewBuilderWithSource.setRequestListener(new BaseRequestListener() { // from class: X.0xiT
                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestFailure(ImageRequest request, String requestId, Throwable throwable, boolean z4) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(requestId, "requestId");
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    super.onRequestFailure(request, requestId, throwable, z4);
                }
            });
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(i, i));
            imageRequestBuilderNewBuilderWithSource.setCacheChoice(ImageRequest.CacheChoice.SMALL);
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuild);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuilderNewBuilderWithSource.build());
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
            simpleDraweeView.setController(abstractDraweeControllerBuild);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(view.getWidth(), view.getHeight());
        layoutParams.gravity = 51;
        int[] iArr2 = this.H;
        layoutParams.leftMargin = iArr2[0];
        layoutParams.topMargin = iArr2[1];
        addView(simpleDraweeView, layoutParams);
        simpleDraweeView.setPivotX(view.getWidth() / 2);
        simpleDraweeView.setPivotY(view.getHeight() / 2);
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.62068963f, 1.137931f, 1.3793104f, 2.3448277f, 1.3793104f, 1.137931f, 0.62068963f);
        valueAnimatorOfFloat.setDuration(655L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((Object) simpleDraweeView, 188));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        Point point = new Point(this.H[0] + (view.getWidth() / 2), this.H[1] + (view.getHeight() / 2));
        Point point2 = this.n;
        Point point3 = new Point(point2.x, point2.y);
        valueAnimatorOfFloat2.setDuration(655L);
        int i2 = point.x;
        int i3 = i2 + ((point3.x - i2) / 4);
        int i4 = point.y;
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS62S0400000_44(new C21412118k8(new Point(i3, i4 + (((point3.y - i4) / 4) * 3))), point, point3, simpleDraweeView, 2));
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener(simpleDraweeView) { // from class: X.03nT
            public DelegateAnimatorListener _d_p;
            public final SimpleDraweeView a;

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

            {
                Intrinsics.checkNotNullParameter(simpleDraweeView, "view");
                this.a = simpleDraweeView;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ViewParent parent = this.a.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, this.a);
            }
        });
        animatorSet.playTogether(valueAnimatorOfFloat2, valueAnimatorOfFloat);
        animatorSet.start();
        int i5 = this.v + 1;
        this.v = i5;
        if (!this.K && !this.x && i5 <= 1) {
            z = false;
        } else {
            z = true;
        }
        C2183631ARi c2183631ARi = this.r;
        if (c2183631ARi != null && (composeUserModel = c2183631ARi.LIZ) != null) {
            if (z) {
                final C05G7 c05g7 = this.j;
                if (this.a == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (c05g7.getAlpha() < 1.0f) {
                    c05g7.animate().cancel();
                    c05g7.animate().alpha(1.0f).setDuration(80L).start();
                }
                int childCount = c05g7.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c05g7, i6).setVisibility(8);
                }
                c05g7.LIZ();
                if (i5 >= 999999) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    c05g7.LIZ();
                    if (c05g7.getChildCount() >= 2) {
                        int childCount2 = c05g7.getChildCount();
                        for (int i7 = 1; i7 < childCount2; i7++) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c05g7, i7).setVisibility(0);
                            if (i7 == 1) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c05g7, 1);
                                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type android.widget.ImageView");
                                ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                                imageView.setVisibility(0);
                                imageView.setImageResource(R.drawable.__res_0x7f081d5f);
                            }
                        }
                    } else if (c05g7.getChildCount() == 1) {
                        ImageView imageView2 = new ImageView(c05g7.getContext());
                        imageView2.setImageResource(R.drawable.__res_0x7f081d5f);
                        c05g7.addView(imageView2, 1);
                    }
                } else {
                    c05g7.getChildCount();
                    int childCount3 = c05g7.getChildCount() - 1;
                    do {
                        int i8 = i5 % 10;
                        if (childCount3 <= 0) {
                            ImageView imageView3 = new ImageView(c05g7.getContext());
                            imageView3.setImageResource(c05g7.a[i8].intValue());
                            c05g7.addView(imageView3, 1);
                        } else {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c05g7, childCount3);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, "null cannot be cast to non-null type android.widget.ImageView");
                            ImageView imageView4 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
                            imageView4.setImageResource(c05g7.a[i8].intValue());
                            imageView4.setVisibility(0);
                        }
                        childCount3--;
                        i5 /= 10;
                    } while (i5 > 0);
                }
                TimonTransmit.android_view_View_post(c05g7, new Runnable() { // from class: X.05WZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ValueAnimator valueAnimator;
                        c05g7.setPivotX(r1.getWidth() / 2);
                        c05g7.setPivotY(r1.getHeight() / 2);
                        ValueAnimator valueAnimator2 = c05g7.c;
                        if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = c05g7.c) != null) {
                            valueAnimator.cancel();
                        }
                        c05g7.c = ValueAnimator.ofFloat(1.0f, 0.8f, 1.0f);
                        ValueAnimator valueAnimator3 = c05g7.c;
                        if (valueAnimator3 != null) {
                            valueAnimator3.setDuration(120L);
                        }
                        C05G7 c05g72 = c05g7;
                        ValueAnimator valueAnimator4 = c05g72.c;
                        if (valueAnimator4 != null) {
                            valueAnimator4.addUpdateListener(new AUListenerS190S0100000_2(c05g72, 27));
                        }
                        ValueAnimator valueAnimator5 = c05g7.c;
                        if (valueAnimator5 != null) {
                            valueAnimator5.start();
                        }
                    }
                });
                if (z2) {
                    TimonTransmit.android_view_View_postDelayed(c05g7, c05g7.b, 1000L);
                }
            }
            InterfaceC2183591ARe interfaceC2183591ARe = this.f10941t;
            if (interfaceC2183591ARe != null) {
                interfaceC2183591ARe.LIZ(composeUserModel, c1aru);
            }
        }
    }

    public final void setOnBtnClickListener(InterfaceC2181411AIu interfaceC2181411AIu) {
        this.s = interfaceC2181411AIu;
    }

    public final void setOnInteractListener(InterfaceC2183591ARe interfaceC2183591ARe) {
        this.f10941t = interfaceC2183591ARe;
    }

    @Override // X.InterfaceC1774560wAd
    public final void LIZ(boolean z) {
        this.o = z;
        if (!z) {
            TimonTransmit.android_view_View_removeCallbacks(this, this.u);
            TimonTransmit.android_view_View_postDelayed(this, this.u, 1000L);
        }
    }

    public static final void LJI(LightInteractView lightInteractView) {
        int screenWidth = UIUtils.getScreenWidth(lightInteractView.getContext());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(lightInteractView.c, lightInteractView.l);
        lightInteractView.d.scrollTo(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() - ((screenWidth / 2) - (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() / 2)), 0);
    }

    public final void LIZLLL(boolean z) {
        View view;
        if (z && (view = this.F) != null) {
            view.animate().cancel();
            view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
        }
        ArraysKt___ArraysJvmKt.fill$default(this.H, 0, 0, 0, 6, (Object) null);
        this.F = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.clo4.com28.LightInteractView", "com_ss_android_ugc_aweme_interaction_clonex_compose_LightInteractView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setInteractPoint(Point point) {
        Intrinsics.checkNotNullParameter(point, "point");
        this.n.set(point.x, point.y);
        this.j.setTranslationX(point.x + FunctoolsKt.LIZJ(30));
        this.j.setTranslationY(point.y - FunctoolsKt.LIZJ(20));
    }

    private final void setState(int i) {
        this.a = i;
        if (i == 0) {
            this.i.animate().alpha(1.0f).setDuration(100L).withStartAction(new Runnable() { // from class: X.1ARb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJ();
                }
            }).withEndAction(new Runnable() { // from class: X.1ARc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.setFeatureContainerEnable(true);
                }
            }).start();
            this.d.setEnableScroll(false);
            C05G7 c05g7 = this.j;
            c05g7.setAlpha(0.0f);
            int childCount = c05g7.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c05g7, i2).setVisibility(8);
            }
            return;
        }
        this.i.animate().alpha(0.0f).setDuration(100L).withEndAction(new Runnable() { // from class: X.03nz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LightInteractView lightInteractView = this.a;
                Iterator<Integer> it = RangesKt___RangesKt.until(0, lightInteractView.c.getChildCount()).iterator();
                while (it.hasNext()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(lightInteractView.c, ((IntIterator) it).nextInt()).setVisibility(0);
                }
            }
        }).withStartAction(new Runnable() { // from class: X.1ARd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setFeatureContainerEnable(false);
            }
        }).start();
        TimonTransmit.android_view_View_removeCallbacks(this, this.u);
    }

    public final void setFeatureContainerEnable(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setFeatureContainerEnable isEnable = ");
        sb.append(z);
        C1783520wP5.LIZ("LightInteractView", StringBuilderCache.release(sb));
        int childCount = this.i.getChildCount();
        for (int i = 0; i < childCount; i++) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.i, i).setEnabled(z);
            if (z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.i, i).setVisibility(0);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.i, i).setVisibility(8);
            }
        }
    }

    public final void LIZIZ(int i, int i2) {
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, 1);
        if (i >= this.c.getChildCount()) {
            this.c.addView(view, layoutParams);
        } else {
            this.c.addView(view, i, layoutParams);
        }
    }

    public final void LJFF(MotionEvent motionEvent, boolean z) {
        float rawY;
        if (motionEvent != null) {
            motionEvent.getX();
            motionEvent.getY();
            motionEvent.getRawX();
            motionEvent.getRawY();
        }
        if (z) {
            float rawX = 0.0f;
            if (motionEvent != null) {
                rawY = motionEvent.getRawY();
            } else {
                rawY = 0.0f;
            }
            this.E = rawY;
            if (motionEvent != null) {
                rawX = motionEvent.getRawX();
            }
            this.D = rawX;
        }
    }

    public final void LJIIIIZZ(boolean z, boolean z2) {
        View view;
        final ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        if (z) {
            if (!this.K || z2) {
                this.K = true;
                LJII();
                View view2 = this.F;
                if (view2 != null && (viewPropertyAnimatorAnimate2 = view2.animate()) != null) {
                    viewPropertyAnimatorAnimate2.cancel();
                    viewPropertyAnimatorAnimate2.scaleX(0.6f).scaleY(0.6f).setDuration(100L).start();
                }
                TimonTransmit.android_view_View_removeCallbacks(this, this.C);
                TimonTransmit.android_view_View_postDelayed(this, this.C, 120L);
                ThreadPoolHelper.getSerialExecutor().execute(this.z);
                return;
            }
            return;
        }
        LJII();
        ThreadPoolHelper.getSerialExecutor().execute(this.y);
        if (this.B || (view = this.F) == null || (viewPropertyAnimatorAnimate = view.animate()) == null) {
            return;
        }
        viewPropertyAnimatorAnimate.scaleX(0.6f).scaleY(0.6f).setDuration(50L).withStartAction(new Runnable() { // from class: X.1ARf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.B = true;
            }
        }).withEndAction(new Runnable() { // from class: X.1ARX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                viewPropertyAnimatorAnimate.cancel();
                ViewPropertyAnimator duration = viewPropertyAnimatorAnimate.scaleX(1.0f).scaleY(1.0f).setDuration(50L);
                final LightInteractView lightInteractView = this;
                duration.withEndAction(new Runnable() { // from class: X.1ARg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        lightInteractView.B = false;
                    }
                }).start();
            }
        }).start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.1ARY] */
    /* JADX WARN: Type inference failed for: r0v33, types: [X.1ARa] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1ARZ] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.19Lo] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.19Ln] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0xo6] */
    public LightInteractView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = ViewConfiguration.get(context).getScaledTouchSlop();
        C05G7 c05g7 = new C05G7(context);
        this.j = c05g7;
        this.n = new Point();
        this.u = new Runnable() { // from class: X.1ARZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LightInteractView lightInteractView = this.a;
                if (!lightInteractView.o) {
                    lightInteractView.LIZJ();
                }
            }
        };
        this.w = -1L;
        this.y = new Runnable() { // from class: X.19Lo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C21566319Lm.LIZ(context, false);
            }
        };
        this.z = new Runnable() { // from class: X.19Ln
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C21566319Lm.LIZ(context, true);
            }
        };
        this.A = new Runnable() { // from class: X.0xo6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Context context2 = context;
                Intrinsics.checkNotNullParameter(context2, "context");
                Object systemService = context2.getSystemService("vibrator");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                Vibrator vibrator = (Vibrator) systemService;
                if (vibrator.hasVibrator()) {
                    vibrator.cancel();
                }
            }
        };
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0fee, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wg4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f10940m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ore);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kqh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        InteractHorizontalScrollView interactHorizontalScrollView = (InteractHorizontalScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.d = interactHorizontalScrollView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.om1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.e = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v96);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.f = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.om4);
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v9_);
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setBackground(getRedPointDrawable());
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setBackground(getRedPointDrawable());
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dl3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ib8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.i = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        interactHorizontalScrollView.setEnableScroll(false);
        interactHorizontalScrollView.setOnScrollListener(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 51;
        addView(c05g7, layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS82S0100000_46(this, 38));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS82S0100000_46(this, 39));
        this.C = new Runnable() { // from class: X.1ARY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJII();
                TimonTransmit.android_view_View_postDelayed(this.a, this, 120L);
            }
        };
        this.H = new int[2];
        this.L = new Runnable() { // from class: X.1ARa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LightInteractView lightInteractView = this.a;
                lightInteractView.f10939J = true;
                lightInteractView.LJIIIIZZ(true, false);
            }
        };
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        boolean z;
        View view;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        v.setPivotY(v.getWidth() / 2);
        v.setPivotY(v.getWidth() / 2);
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        LIZLLL(true);
                        TimonTransmit.android_view_View_removeCallbacks(this, this.C);
                        TimonTransmit.android_view_View_postDelayed(this, this.u, 1000L);
                        TimonTransmit.android_view_View_removeCallbacks(this, this.L);
                        this.f10939J = false;
                        v.getParent().requestDisallowInterceptTouchEvent(false);
                        this.I = 0L;
                        this.v = 0;
                        this.K = false;
                        this.d.setEnableScroll(true);
                        ThreadPoolHelper.getSerialExecutor().execute(this.A);
                    }
                } else {
                    if (SystemClock.uptimeMillis() - this.I > 200 || event.getRawX() - this.D >= this.b || event.getRawY() - this.E >= this.b) {
                        TimonTransmit.android_view_View_removeCallbacks(this, this.L);
                        v.getParent().requestDisallowInterceptTouchEvent(true);
                        this.f10939J = true;
                    }
                    LJFF(event, false);
                    if (this.f10939J) {
                        v.getParent().requestDisallowInterceptTouchEvent(true);
                        LJIIIIZZ(true, false);
                        if (event.getY() > 0.0f && event.getY() < ((int) FunctoolsKt.LIZJ(74))) {
                            view = this.F;
                            if (view == null) {
                                view = null;
                            } else if (event.getRawX() < view.getLeft() - this.d.getScrollX()) {
                                int iIndexOfChild = this.c.indexOfChild(view);
                                if (iIndexOfChild != 0) {
                                    while (true) {
                                        iIndexOfChild--;
                                        if (iIndexOfChild <= 0) {
                                            break;
                                        }
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.c, iIndexOfChild);
                                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() <= event.getRawX() + this.d.getScrollX() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() >= event.getRawX() + this.d.getScrollX()) {
                                            view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                                            break;
                                        }
                                    }
                                }
                            } else {
                                int iIndexOfChild2 = this.c.indexOfChild(view);
                                int childCount = this.c.getChildCount() - 1;
                                while (true) {
                                    if (iIndexOfChild2 >= childCount) {
                                        break;
                                    }
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.c, iIndexOfChild2);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLeft() <= event.getRawX() + this.d.getScrollX() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getRight() >= event.getRawX() + this.d.getScrollX()) {
                                        view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
                                        break;
                                    }
                                    iIndexOfChild2++;
                                }
                            }
                        } else {
                            view = this.F;
                        }
                        if (!Intrinsics.areEqual(view, this.F) && view != null) {
                            View view2 = this.F;
                            this.F = view;
                            Object tag = view.getTag(R.id.h7t);
                            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.ss.android.ugc.aweme.interaction.clonex.compose.BaseLightInteractModel");
                            this.G = (C1ARU) tag;
                            ArraysKt___ArraysJvmKt.fill$default(this.H, 0, 0, 0, 6, (Object) null);
                            if (view2 != null && (viewPropertyAnimatorAnimate2 = view2.animate()) != null) {
                                viewPropertyAnimatorAnimate2.cancel();
                                viewPropertyAnimatorAnimate2.scaleX(1.0f).scaleY(1.0f).setDuration(50L).start();
                            }
                            View view3 = this.F;
                            if (view3 != null && (viewPropertyAnimatorAnimate = view3.animate()) != null) {
                                viewPropertyAnimatorAnimate.cancel();
                                viewPropertyAnimatorAnimate.scaleX(0.6f).scaleY(0.6f).setDuration(50L).start();
                            }
                            this.v = 0;
                            LJIIIIZZ(true, true);
                            return true;
                        }
                    }
                }
                return true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTouch ACTION_UP, longTouch=");
            sb.append(this.f10939J);
            StringBuilderCache.release(sb);
            if (!this.f10939J) {
                performClick();
                LJIIIIZZ(false, false);
            } else {
                ThreadPoolHelper.getSerialExecutor().execute(this.A);
                this.v = 0;
            }
            v.getParent().requestDisallowInterceptTouchEvent(false);
            LIZLLL(this.f10939J);
            TimonTransmit.android_view_View_removeCallbacks(this, this.C);
            TimonTransmit.android_view_View_postDelayed(this, this.u, 1000L);
            TimonTransmit.android_view_View_removeCallbacks(this, this.L);
            this.d.setEnableScroll(true);
            this.I = 0L;
            this.f10939J = false;
            this.K = false;
            return true;
        }
        this.f10939J = false;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ACTION_DOWN ");
        sb2.append(this.d.getEnableScroll());
        StringBuilderCache.release(sb2);
        this.I = SystemClock.uptimeMillis();
        LJFF(event, true);
        this.F = v;
        C1ARU c1aru = this.G;
        Object tag2 = v.getTag(R.id.h7t);
        Intrinsics.checkNotNull(tag2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.interaction.clonex.compose.BaseLightInteractModel");
        this.G = (C1ARU) tag2;
        if (System.currentTimeMillis() - this.w < 655) {
            z = true;
        } else {
            z = false;
        }
        this.x = z;
        if (!Intrinsics.areEqual(c1aru, this.G) || !this.x) {
            this.v = 0;
            if (!Intrinsics.areEqual(c1aru, this.G)) {
                this.x = false;
            }
        }
        this.w = System.currentTimeMillis();
        View view4 = this.F;
        if (view4 != null) {
            view4.setPivotX(view4.getWidth() / 2);
            view4.setPivotY(view4.getHeight() / 2);
        }
        setState(1);
        TimonTransmit.android_view_View_postDelayed(this, this.L, 200L);
        return true;
    }
}
