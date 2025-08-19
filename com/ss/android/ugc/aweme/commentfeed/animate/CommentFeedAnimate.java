package com.ss.android.ugc.aweme.commentfeed.animate;

import X.C0BE3;
import X.C1036530cyG;
import X.C1065530dj2;
import X.C151300bE;
import X.C151900bK;
import X.C2226908hE;
import X.C508630JqM;
import X.InterpolatorC2386421INh;
import X.InterpolatorC836940Wld;
import X.RunnableC1052910dOg;
import Y.AUListenerS209S0100000_24;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.settings.CommentImageLagBugFixSettings;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.commentfeed.animate.CommentFeedAnimate;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentFeedAnimate {
    public final CommentFeedFragment LIZ;
    public final UrlModel LIZIZ;
    public SmartImageView LIZJ;
    public SmartImageView LIZLLL;
    public View LJ;
    public View LJFF;
    public Rect LJI;
    public Rect LJII;
    public final InterpolatorC836940Wld LJIIIIZZ;
    public final InterpolatorC836940Wld LJIIIZ;
    public Animator LJIIJ;
    public boolean LJIIJJI;
    public final TransmitHandler LJIIL;
    public final InterpolatorC2386421INh LJIILIIL;
    public Function0<Unit> LJIILJJIL;
    public final RunnableC1052910dOg LJIILL;

    public final C1036530cyG LJ() {
        return C0BE3.LIZ(this.LIZ);
    }

    public final void LIZ() {
        int width;
        int[] iArr = new int[2];
        SmartImageView smartImageView = this.LIZLLL;
        if (smartImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(smartImageView, iArr);
        }
        int height = 0;
        int i = iArr[0];
        int i2 = iArr[1];
        SmartImageView smartImageView2 = this.LIZLLL;
        if (smartImageView2 != null) {
            width = smartImageView2.getWidth();
        } else {
            width = 0;
        }
        int i3 = width + i;
        int i4 = iArr[1];
        SmartImageView smartImageView3 = this.LIZLLL;
        if (smartImageView3 != null) {
            height = smartImageView3.getHeight();
        }
        this.LJII = new Rect(i, i2, i3, i4 + height);
    }

    public final void LJIIIIZZ() {
        TimeInterpolator timeInterpolator;
        Animator animator = this.LJIIJ;
        if (animator != null) {
            animator.cancel();
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(LJI(false), LJII(false), LJFF(false), LIZLLL(false), LIZJ(false));
        animatorSet.setDuration(120L);
        if (C1065530dj2.LIZ()) {
            timeInterpolator = this.LJIILIIL;
        } else {
            timeInterpolator = this.LJIIIIZZ;
        }
        animatorSet.setInterpolator(timeInterpolator);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: com.ss.android.ugc.aweme.commentfeed.animate.CommentFeedAnimate$realEnterAnimate$1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                MapModeKtxKt.runOnUiThread(this, 25L, new ALambdaS855S0100000_24(this.a, 407));
                SmartImageView smartImageView = this.a.LIZJ;
                if (smartImageView != null) {
                    smartImageView.setVisibility(0);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                MutableLiveData<Integer> mutableLiveData;
                Intrinsics.checkNotNullParameter(animation, "animation");
                SmartImageView smartImageView = this.a.LIZJ;
                if (smartImageView != null) {
                    smartImageView.setVisibility(8);
                }
                View view = this.a.LJ;
                if (view != null) {
                    view.setAlpha(1.0f);
                }
                if (C1065530dj2.LIZ()) {
                    C1036530cyG c1036530cyGLJ = this.a.LJ();
                    if (c1036530cyGLJ != null && (mutableLiveData = c1036530cyGLJ.f2826t) != null) {
                        mutableLiveData.setValue(1);
                        return;
                    }
                    return;
                }
                View view2 = this.a.LJFF;
                if (view2 == null) {
                    return;
                }
                view2.setAlpha(1.0f);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                MutableLiveData<Integer> mutableLiveData;
                MutableLiveData<Boolean> mutableLiveData2;
                SmartImageView smartImageView;
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1036530cyG c1036530cyGLJ = this.a.LJ();
                if (c1036530cyGLJ != null && (mutableLiveData2 = c1036530cyGLJ.s) != null && Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.TRUE) && (smartImageView = this.a.LIZJ) != null) {
                    smartImageView.setVisibility(8);
                }
                Function0<Unit> function0 = this.a.LJIILJJIL;
                if (function0 != null) {
                    function0.invoke();
                }
                View view = this.a.LJ;
                if (view != null) {
                    view.setAlpha(1.0f);
                }
                if (C1065530dj2.LIZ()) {
                    C1036530cyG c1036530cyGLJ2 = this.a.LJ();
                    if (c1036530cyGLJ2 != null && (mutableLiveData = c1036530cyGLJ2.f2826t) != null) {
                        mutableLiveData.setValue(1);
                    }
                } else {
                    View view2 = this.a.LJFF;
                    if (view2 != null) {
                        view2.setAlpha(1.0f);
                    }
                }
                this.a.LJIIJJI = true;
            }
        });
        this.LJIIJ = animatorSet;
        animatorSet.start();
    }

    public final void LIZIZ() {
        String uri;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        int iHeight;
        UrlModel urlModel = this.LIZIZ;
        List<String> urlList = null;
        if (urlModel != null) {
            uri = urlModel.getUri();
            urlList = urlModel.getUrlList();
        } else {
            uri = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(uri, urlList));
        CommentFeedFragment commentFeedFragment = this.LIZ;
        lightenImageRequestBuilderLoad.getClass();
        lightenImageRequestBuilderLoad.LIZLLL = commentFeedFragment.getActivity();
        lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.0dOe
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCanceled() {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                CommentFeedAnimate commentFeedAnimate = this.a;
                QmiHandler.removeCallbacks2(commentFeedAnimate.LJIIL, commentFeedAnimate.LJIILL);
                this.a.LJIIIIZZ();
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                ViewTreeObserver viewTreeObserver;
                C1275970jCS.LIZ(bitmap);
                CommentFeedAnimate commentFeedAnimate = this.a;
                QmiHandler.removeCallbacks2(commentFeedAnimate.LJIIL, commentFeedAnimate.LJIILL);
                SmartImageView smartImageView = this.a.LIZJ;
                if (smartImageView != null) {
                    smartImageView.setImageDrawable(new BitmapDrawable(bitmap));
                }
                final CommentFeedAnimate commentFeedAnimate2 = this.a;
                commentFeedAnimate2.getClass();
                if (C1065530dj2.LIZ()) {
                    commentFeedAnimate2.LIZ();
                    SmartImageView smartImageView2 = commentFeedAnimate2.LIZJ;
                    if (smartImageView2 != null) {
                        TimonTransmit.android_view_View_post(smartImageView2, new Runnable() { // from class: X.0dOh
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                commentFeedAnimate2.LJIIIIZZ();
                            }
                        });
                        return;
                    }
                    return;
                }
                SmartImageView smartImageView3 = commentFeedAnimate2.LIZLLL;
                if (smartImageView3 != null) {
                    smartImageView3.setImageDrawable(new BitmapDrawable(bitmap));
                }
                SmartImageView smartImageView4 = commentFeedAnimate2.LIZLLL;
                if (smartImageView4 == null || (viewTreeObserver = smartImageView4.getViewTreeObserver()) == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0dOf
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        ViewTreeObserver viewTreeObserver2;
                        SmartImageView smartImageView5 = commentFeedAnimate2.LIZLLL;
                        if (smartImageView5 != null && (viewTreeObserver2 = smartImageView5.getViewTreeObserver()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                        }
                        commentFeedAnimate2.LIZ();
                        commentFeedAnimate2.LJIIIIZZ();
                    }
                });
            }
        });
        SmartImageView smartImageView = this.LIZJ;
        if (smartImageView != null) {
            ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
            int iWidth = -2;
            if (layoutParams != null) {
                Rect rect = this.LJI;
                if (rect != null) {
                    iHeight = rect.height();
                } else {
                    iHeight = -2;
                }
                layoutParams.height = iHeight;
                Rect rect2 = this.LJI;
                if (rect2 != null) {
                    iWidth = rect2.width();
                }
                layoutParams.width = iWidth;
            }
            smartImageView.setPivotX(0.0f);
            smartImageView.setPivotY(0.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
            smartImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        View view = this.LJ;
        if (view != null) {
            view.setAlpha(0.0f);
        }
        if (C1065530dj2.LIZ()) {
            C1036530cyG c1036530cyGLJ = LJ();
            if (c1036530cyGLJ != null && (mutableLiveData2 = c1036530cyGLJ.f2826t) != null) {
                mutableLiveData2.setValue(0);
            }
        } else {
            View view2 = this.LJFF;
            if (view2 != null) {
                view2.setAlpha(0.0f);
            }
        }
        C1036530cyG c1036530cyGLJ2 = LJ();
        if (c1036530cyGLJ2 != null && (mutableLiveData = c1036530cyGLJ2.s) != null) {
            mutableLiveData.observe(this.LIZ, new C508630JqM(new ALambdaS908S0100000_24(this, 314)));
        }
        if (((Number) CommentImageLagBugFixSettings.LIZ.getValue()).intValue() != 0) {
            this.LJIIL.postDelayed(this.LJIILL, ((Number) r1.getValue()).intValue());
        }
    }

    public final ValueAnimator LIZJ(final boolean z) {
        ValueAnimator valueAnimatorOfFloat;
        if (z) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        }
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0dOd
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                SmartImageView smartImageView;
                Intrinsics.checkNotNullParameter(it, "it");
                View view = this.a.LJ;
                if (view != null) {
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    view.setAlpha(((Float) animatedValue).floatValue());
                }
                if (C1065530dj2.LIZ() && z && (smartImageView = this.a.LIZJ) != null) {
                    Object animatedValue2 = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                    smartImageView.setAlpha(((Float) animatedValue2).floatValue());
                }
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator LJI(boolean z) {
        int i;
        ValueAnimator valueAnimatorOfFloat;
        Rect rect = this.LJI;
        if (rect != null) {
            i = rect.left;
        } else {
            i = 0;
        }
        float f = i;
        if (z) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, f);
            valueAnimatorOfFloat.setDuration(120L);
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(f, 0.0f);
        }
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS209S0100000_24(this, 19));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator LIZLLL(boolean z) {
        int iHeight;
        int iHeight2;
        ValueAnimator valueAnimatorOfFloat;
        long j;
        Rect rect = this.LJI;
        if (rect != null) {
            iHeight = rect.height();
        } else {
            iHeight = 0;
        }
        float f = iHeight;
        Rect rect2 = this.LJII;
        if (rect2 != null) {
            iHeight2 = rect2.height();
        } else {
            iHeight2 = 0;
        }
        float f2 = iHeight2;
        if (z) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f);
            int i = C151300bE.LIZ;
            int i2 = C151300bE.LIZ;
            if (120 - i2 > 0) {
                j = 120 - i2;
            } else {
                j = 100;
            }
            valueAnimatorOfFloat.setDuration(j);
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        }
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS209S0100000_24(this, 17));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    public final ValueAnimator LJFF(boolean z) {
        int iWidth;
        int iWidth2;
        ValueAnimator valueAnimatorOfFloat;
        long j;
        Rect rect = this.LJI;
        if (rect != null) {
            iWidth = rect.width();
        } else {
            iWidth = 0;
        }
        float f = iWidth;
        Rect rect2 = this.LJII;
        if (rect2 != null) {
            iWidth2 = rect2.width();
        } else {
            iWidth2 = 0;
        }
        float f2 = iWidth2;
        if (z) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f);
            int i = C151900bK.LIZ;
            int i2 = C151900bK.LIZ;
            if (120 - i2 > 0) {
                j = 120 - i2;
            } else {
                j = 110;
            }
            valueAnimatorOfFloat.setDuration(j);
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        }
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS209S0100000_24(this, 18));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.ValueAnimator LJII(boolean r6) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment r0 = r5.LIZ
            android.content.Context r2 = r0.getContext()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.CommentFeedPadBugFixSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L6e
            com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate r1 = com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate.INSTANCE
            boolean r0 = r1.isInPadLandscapeMode()
            if (r0 == 0) goto L6e
            if (r2 == 0) goto L75
            int r1 = r1.LJIJI(r2)
        L22:
            android.graphics.Rect r0 = r5.LJI
            r4 = 0
            if (r0 == 0) goto L6c
            int r0 = r0.top
            int r0 = r0 - r1
        L2a:
            float r3 = (float) r0
            android.graphics.Rect r0 = r5.LJII
            if (r0 == 0) goto L66
            int r0 = r0.top
            int r0 = r0 - r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L36:
            float r2 = r0.floatValue()
            r1 = 1
            r0 = 2
            if (r6 == 0) goto L5b
            float[] r0 = new float[r0]
            r0[r4] = r2
            r0[r1] = r3
            android.animation.ValueAnimator r2 = android.animation.ValueAnimator.ofFloat(r0)
            r0 = 120(0x78, double:5.93E-322)
            r2.setDuration(r0)
        L4d:
            Y.AUListenerS209S0100000_24 r1 = new Y.AUListenerS209S0100000_24
            r0 = 20
            r1.<init>(r5, r0)
            r2.addUpdateListener(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            return r2
        L5b:
            float[] r0 = new float[r0]
            r0[r4] = r3
            r0[r1] = r2
            android.animation.ValueAnimator r2 = android.animation.ValueAnimator.ofFloat(r0)
            goto L4d
        L66:
            r0 = 0
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            goto L36
        L6c:
            r0 = 0
            goto L2a
        L6e:
            if (r2 == 0) goto L75
            int r1 = com.bytedance.bdp.bdpbase.util.UIUtils.getStatusBarHeight(r2)
            goto L22
        L75:
            int r1 = com.ss.android.ugc.aweme.utils.StatusBarUtil.getStatusBarHeight()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commentfeed.animate.CommentFeedAnimate.LJII(boolean):android.animation.ValueAnimator");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0dOg] */
    public CommentFeedAnimate(CommentFeedFragment fragment, UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
        this.LIZIZ = urlModel;
        this.LJIIIIZZ = new InterpolatorC836940Wld(0.65f, 0.0f, 0.35f, 1.0f);
        InterpolatorC836940Wld interpolatorC836940Wld = new InterpolatorC836940Wld(0.0f, 0.0f, 1.0f, 1.0f);
        this.LJIIIZ = interpolatorC836940Wld;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "CommentFeedAnimate_<init>_handler");
        this.LJIIL = transmitHandler;
        this.LJIILIIL = new InterpolatorC2386421INh(interpolatorC836940Wld);
        this.LJIILL = new Runnable() { // from class: X.0dOg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIIIZZ();
            }
        };
    }
}
