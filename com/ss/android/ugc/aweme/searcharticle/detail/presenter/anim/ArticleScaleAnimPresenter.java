package com.ss.android.ugc.aweme.searcharticle.detail.presenter.anim;

import X.C2177108Yc;
import X.C841900Wtd;
import X.C841930Wtg;
import X.C841960Wtj;
import X.InterfaceC2354961H0h;
import X.RunnableC841940Wth;
import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.util.LruCache;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.article.ArticleDetailParams;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.searcharticle.detail.presenter.anim.ArticleScaleAnimPresenter;
import com.ss.android.ugc.aweme.view.swipe.SwipeDismissFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class ArticleScaleAnimPresenter extends BaseArticleAnimPresenter {
    public C841960Wtj d;
    public boolean e;
    public RunnableC841940Wth f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(562));

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Wtj, com.bytedance.dux.window.interfaces.OnBreakPointChangeListener] */
    @Override // com.ss.android.ugc.aweme.searcharticle.detail.presenter.anim.BaseArticleAnimPresenter, X.AbstractC2377409Dd
    public final void V() {
        super.V();
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            final Ref.IntRef intRef = new Ref.IntRef();
            ?? r1 = new OnBreakPointChangeListener() { // from class: X.0Wtj
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate breakPointUpdate) {
                    Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                    Ref.IntRef intRef2 = intRef;
                    int i = intRef2.element;
                    if (i == 0) {
                        intRef2.element = breakPointUpdate.getHorizontalBreakPoint().LIZ;
                    } else {
                        if (i == breakPointUpdate.getHorizontalBreakPoint().LIZ) {
                            return;
                        }
                        this.e = true;
                    }
                }
            };
            DuxWindowAdaptManager.INSTANCE.getClass();
            DuxWindowAdaptManager.LIZJ(r1);
            this.d = r1;
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Wth, java.lang.Runnable] */
    @Override // com.ss.android.ugc.aweme.searcharticle.detail.presenter.anim.BaseArticleAnimPresenter
    public final void X() {
        a0().f2887m.setValue(Boolean.TRUE);
        ?? r0 = new Runnable() { // from class: X.0Wth
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String awemeId;
                ArticleDetailParams articleDetailParams;
                LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
                C2177108Yc c2177108Yc = this.a.a;
                if (c2177108Yc != null && (articleDetailParams = c2177108Yc.a) != null) {
                    awemeId = articleDetailParams.getAwemeId();
                } else {
                    awemeId = null;
                }
                SlidesStaggerScaleAnimStore.LJIIJ(awemeId, false);
                ArticleScaleAnimPresenter articleScaleAnimPresenter = this.a;
                RunnableC841940Wth runnableC841940Wth = articleScaleAnimPresenter.f;
                if (runnableC841940Wth != null) {
                    ThreadUtils.LIZ(runnableC841940Wth);
                    articleScaleAnimPresenter.f = null;
                }
            }
        };
        this.f = r0;
        ThreadUtils.runOnUiThread(r0);
    }

    @Override // X.AbstractC2377409Dd, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C841930Wtg c841930Wtg = (C841930Wtg) this.g.getValue();
        Animator animator = c841930Wtg.LJI;
        if (animator != null) {
            animator.cancel();
        }
        LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
        SlidesStaggerScaleAnimStore.LIZ(c841930Wtg.LJII);
        C841960Wtj c841960Wtj = this.d;
        if (c841960Wtj != null) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            DuxWindowAdaptManager.LJIJI(c841960Wtj);
            this.d = null;
        }
        RunnableC841940Wth runnableC841940Wth = this.f;
        if (runnableC841940Wth != null) {
            ThreadUtils.LIZ(runnableC841940Wth);
            this.f = null;
        }
    }

    @Override // X.AbstractC2377409Dd
    public final void U() {
        String awemeId;
        ArticleDetailParams articleDetailParams;
        LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
        C2177108Yc c2177108Yc = this.a;
        if (c2177108Yc != null && (articleDetailParams = c2177108Yc.a) != null) {
            awemeId = articleDetailParams.getAwemeId();
        } else {
            awemeId = null;
        }
        C841900Wtd c841900WtdLIZIZ = SlidesStaggerScaleAnimStore.LIZIZ(awemeId);
        if (c841900WtdLIZIZ != null) {
            FragmentActivity fragmentActivityActivity = getQContext().activity();
            final SwipeDismissFrameLayout swipeDismissFrameLayout = (SwipeDismissFrameLayout) fragmentActivityActivity.findViewById(R.id.drag_layout);
            swipeDismissFrameLayout.setEnableSwipeDismiss(true);
            swipeDismissFrameLayout.setEnableDragDown(true);
            swipeDismissFrameLayout.setDismissMinDragWidthRatio(0.25f);
            fragmentActivityActivity.findViewById(R.id.wul);
            final DuxImageView duxImageView = (DuxImageView) fragmentActivityActivity.findViewById(R.id.wuk);
            final View viewFindViewById = fragmentActivityActivity.findViewById(R.id.giw);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
            if (duxImageView != null) {
                duxImageView.setVisibility(8);
            }
            swipeDismissFrameLayout.LIZIZ(fragmentActivityActivity, c841900WtdLIZIZ);
            Bitmap bitmap = c841900WtdLIZIZ.LJ;
            if (bitmap != null && !bitmap.isRecycled()) {
                duxImageView.setImageDrawable(new BitmapDrawable(c841900WtdLIZIZ.LJ));
            }
            swipeDismissFrameLayout.LIZ(new InterfaceC2354961H0h() { // from class: X.0Wtk
                @Override // X.InterfaceC2354961H0h
                public final void LIZIZ(SwipeDismissFrameLayout layout) {
                    Intrinsics.checkNotNullParameter(layout, "layout");
                    viewFindViewById.setAlpha(0.0f);
                }

                @Override // X.InterfaceC2354961H0h
                public final void LIZ(SwipeDismissFrameLayout layout) {
                    String awemeId2;
                    ArticleDetailParams articleDetailParams2;
                    Intrinsics.checkNotNullParameter(layout, "layout");
                    SwipeDismissFrameLayout swipeDismissFrameLayout2 = swipeDismissFrameLayout;
                    C2177108Yc c2177108Yc2 = this.a;
                    if (c2177108Yc2 == null || (articleDetailParams2 = c2177108Yc2.a) == null || (awemeId2 = articleDetailParams2.getAwemeId()) == null) {
                        awemeId2 = "";
                    }
                    swipeDismissFrameLayout2.setCurAid(awemeId2);
                    layout.getIsDragDown();
                }

                @Override // X.InterfaceC2354961H0h
                public final boolean LIZLLL(MotionEvent ev) {
                    ArticleDetailParams articleDetailParams2;
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    C2177108Yc c2177108Yc2 = this.a;
                    boolean z = false;
                    if (c2177108Yc2 != null && (articleDetailParams2 = c2177108Yc2.a) != null && articleDetailParams2.getFromDual()) {
                        z = true;
                    }
                    return !z;
                }

                @Override // X.InterfaceC2354961H0h
                public final void LIZJ(SwipeDismissFrameLayout layout, float f) {
                    Intrinsics.checkNotNullParameter(layout, "layout");
                    viewFindViewById.setAlpha(1.0f - f);
                }

                @Override // X.InterfaceC2354961H0h
                public final void LJ(SwipeDismissFrameLayout layout, boolean z) {
                    Intrinsics.checkNotNullParameter(layout, "layout");
                    if (!z) {
                        duxImageView.setScaleType(ImageView.ScaleType.FIT_XY);
                        ViewGroup.LayoutParams layoutParams = duxImageView.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = -1;
                            layoutParams.height = -1;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
                        }
                        duxImageView.setAlpha(1.0f);
                        duxImageView.setScaleX(1.0f);
                        duxImageView.setScaleY(1.0f);
                        duxImageView.setVisibility(0);
                        C1068460dnl c1068460dnlA0 = this.a0();
                        c1068460dnlA0.getClass();
                        c1068460dnlA0.n.setValue("drag");
                        return;
                    }
                    this.Z(2);
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r9v2, types: [X.0Wti] */
    @Override // com.ss.android.ugc.aweme.searcharticle.detail.presenter.anim.BaseArticleAnimPresenter
    public final void Y(String method) {
        String awemeId;
        Bitmap bitmap;
        int i;
        int i2;
        int iWidth;
        int iWidth2;
        int iHeight;
        int iHeight2;
        ViewGroup viewGroup;
        Rect rect;
        Rect rect2;
        int iHeight3;
        Bitmap bitmap2;
        ImageView imageView;
        Bitmap bitmap3;
        ArticleDetailParams articleDetailParams;
        Intrinsics.checkNotNullParameter(method, "method");
        if (!Intrinsics.areEqual(method, "drag")) {
            if (this.e) {
                Z(0);
                return;
            }
            ImageView imageView2 = (ImageView) getQContext().activity().findViewById(R.id.wuk);
            View viewFindViewById = getQContext().activity().findViewById(R.id.hkp);
            C841930Wtg c841930Wtg = (C841930Wtg) this.g.getValue();
            C2177108Yc c2177108Yc = this.a;
            Bitmap bitmap4 = null;
            if (c2177108Yc != null && (articleDetailParams = c2177108Yc.a) != null) {
                awemeId = articleDetailParams.getAwemeId();
            } else {
                awemeId = null;
            }
            c841930Wtg.getClass();
            LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
            C841900Wtd c841900WtdLIZIZ = SlidesStaggerScaleAnimStore.LIZIZ(awemeId);
            c841930Wtg.LJIIIIZZ = c841900WtdLIZIZ;
            if (c841900WtdLIZIZ != null) {
                bitmap = c841900WtdLIZIZ.LJ;
            } else {
                bitmap = null;
            }
            if (bitmap != null && imageView2 != null && viewFindViewById != null) {
                c841930Wtg.LIZLLL = true;
                c841930Wtg.LJII = awemeId;
                c841930Wtg.LIZ = imageView2;
                c841930Wtg.LIZIZ = viewFindViewById;
                c841930Wtg.LIZJ = null;
                if (c841900WtdLIZIZ != null) {
                    rect = c841900WtdLIZIZ.LIZJ;
                } else {
                    rect = null;
                }
                c841930Wtg.LJ = rect;
                if (c841900WtdLIZIZ != null) {
                    rect2 = c841900WtdLIZIZ.LIZLLL;
                } else {
                    rect2 = null;
                }
                c841930Wtg.LJFF = rect2;
                if (c841900WtdLIZIZ != null && (bitmap2 = c841900WtdLIZIZ.LJFF) != null && !bitmap2.isRecycled() && (imageView = c841930Wtg.LIZJ) != null) {
                    C841900Wtd c841900Wtd = c841930Wtg.LJIIIIZZ;
                    if (c841900Wtd != null) {
                        bitmap3 = c841900Wtd.LJFF;
                    } else {
                        bitmap3 = null;
                    }
                    imageView.setImageDrawable(new BitmapDrawable(bitmap3));
                }
                ImageView imageView3 = c841930Wtg.LIZ;
                if (imageView3 != null) {
                    C841900Wtd c841900Wtd2 = c841930Wtg.LJIIIIZZ;
                    if (c841900Wtd2 != null) {
                        bitmap4 = c841900Wtd2.LJ;
                    }
                    ViewGroup.LayoutParams layoutParams = imageView3.getLayoutParams();
                    int iWidth3 = -2;
                    if (layoutParams != null) {
                        Rect rect3 = c841930Wtg.LJ;
                        if (rect3 != null) {
                            iHeight3 = rect3.height();
                        } else {
                            iHeight3 = -2;
                        }
                        layoutParams.height = iHeight3;
                        Rect rect4 = c841930Wtg.LJ;
                        if (rect4 != null) {
                            iWidth3 = rect4.width();
                        }
                        layoutParams.width = iWidth3;
                    }
                    imageView3.setPivotX(0.0f);
                    imageView3.setPivotY(0.0f);
                    imageView3.setVisibility(8);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams);
                    if (bitmap4 != null && !bitmap4.isRecycled()) {
                        imageView3.setImageDrawable(new BitmapDrawable(bitmap4));
                    }
                }
                View view = c841930Wtg.LIZIZ;
                if (view != null) {
                    view.setScaleX(0.0f);
                    view.setScaleY(0.0f);
                }
            } else {
                c841930Wtg.LIZLLL = false;
            }
            if (!((C841930Wtg) this.g.getValue()).LIZLLL) {
                Z(0);
                return;
            }
            final C841930Wtg c841930Wtg2 = (C841930Wtg) this.g.getValue();
            final ?? r9 = new AnimatorListenerAdapter() { // from class: X.0Wti
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.Z(2);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.Z(2);
                }
            };
            View view2 = c841930Wtg2.LIZIZ;
            if (view2 != null) {
                view2.setPivotX(0.0f);
                view2.setPivotY(0.0f);
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
            }
            Animator animator = c841930Wtg2.LJI;
            if (animator != null) {
                animator.cancel();
            }
            AnimatorSet animatorSet = new AnimatorSet();
            Animator[] animatorArr = new Animator[6];
            Rect rect5 = c841930Wtg2.LJ;
            if (rect5 != null) {
                i = rect5.left;
            } else {
                i = 0;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, i);
            valueAnimatorOfFloat.setDuration(c841930Wtg2.LJIIIZ);
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(c841930Wtg2, 93));
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            animatorArr[0] = valueAnimatorOfFloat;
            Rect rect6 = c841930Wtg2.LJ;
            if (rect6 != null) {
                i2 = rect6.top;
            } else {
                i2 = 0;
            }
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, i2 - 0.0f);
            valueAnimatorOfFloat2.setDuration(c841930Wtg2.LJIIIZ);
            valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS205S0100000_20(c841930Wtg2, 94));
            Intrinsics.checkNotNull(valueAnimatorOfFloat2);
            animatorArr[1] = valueAnimatorOfFloat2;
            AnimatorSet animatorSet2 = new AnimatorSet();
            Rect rect7 = c841930Wtg2.LJFF;
            if (rect7 != null) {
                iWidth = rect7.width();
            } else {
                iWidth = 0;
            }
            float f = iWidth;
            Rect rect8 = c841930Wtg2.LJ;
            if (rect8 != null) {
                iWidth2 = rect8.width();
            } else {
                iWidth2 = 0;
            }
            float f2 = iWidth2;
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, f2 / f);
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f / f2, 1.0f);
            valueAnimatorOfFloat3.setDuration(c841930Wtg2.LJIIIZ);
            valueAnimatorOfFloat4.setDuration(c841930Wtg2.LJIIIZ);
            valueAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfFloat4.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS205S0100000_20(c841930Wtg2, 91));
            valueAnimatorOfFloat4.addUpdateListener(new AUListenerS205S0100000_20(c841930Wtg2, 92));
            animatorSet2.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4);
            animatorArr[2] = animatorSet2;
            AnimatorSet animatorSet3 = new AnimatorSet();
            Rect rect9 = c841930Wtg2.LJFF;
            if (rect9 != null) {
                iHeight = rect9.height();
            } else {
                iHeight = 0;
            }
            float f3 = iHeight - 0.0f;
            Rect rect10 = c841930Wtg2.LJ;
            if (rect10 != null) {
                iHeight2 = rect10.height();
            } else {
                iHeight2 = 0;
            }
            float f4 = iHeight2;
            ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(1.0f, f4 / f3);
            ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(f3 / f4, 1.0f);
            valueAnimatorOfFloat5.setDuration(c841930Wtg2.LJIIIZ);
            valueAnimatorOfFloat6.setDuration(c841930Wtg2.LJIIIZ);
            valueAnimatorOfFloat5.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfFloat6.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfFloat5.addUpdateListener(new AUListenerS205S0100000_20(c841930Wtg2, 88));
            valueAnimatorOfFloat6.addUpdateListener(new AUListenerS205S0100000_20(c841930Wtg2, 89));
            animatorSet3.playTogether(valueAnimatorOfFloat5, valueAnimatorOfFloat6);
            animatorArr[3] = animatorSet3;
            ValueAnimator valueAnimatorOfFloat7 = ValueAnimator.ofFloat(0.0f, 32.0f, 26.0f);
            valueAnimatorOfFloat7.setDuration(c841930Wtg2.LJIIIZ);
            valueAnimatorOfFloat7.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfFloat7.addUpdateListener(new AUListenerS205S0100000_20(c841930Wtg2, 90));
            Intrinsics.checkNotNull(valueAnimatorOfFloat7);
            animatorArr[4] = valueAnimatorOfFloat7;
            ValueAnimator valueAnimatorOfFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat8.addUpdateListener(new AUListenerS205S0100000_20(c841930Wtg2, 87));
            valueAnimatorOfFloat8.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat8.setDuration(50L);
            valueAnimatorOfFloat8.setStartDelay(20L);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat8, new Animator.AnimatorListener() { // from class: X.0Wtf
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
                public final void onAnimationStart(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    ImageView imageView4 = c841930Wtg2.LIZ;
                    if (imageView4 != null) {
                        imageView4.setVisibility(0);
                    }
                }
            });
            Intrinsics.checkNotNull(valueAnimatorOfFloat8);
            animatorArr[5] = valueAnimatorOfFloat8;
            animatorSet.playTogether(animatorArr);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0Wtc
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    Animator.AnimatorListener animatorListener = r9;
                    if (animatorListener != null) {
                        animatorListener.onAnimationRepeat(p0);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    Animator.AnimatorListener animatorListener = r9;
                    if (animatorListener != null) {
                        animatorListener.onAnimationStart(p0);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator p0) {
                    ViewGroup viewGroup2;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    View view3 = c841930Wtg2.LIZIZ;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    Animator.AnimatorListener animatorListener = r9;
                    if (animatorListener != null) {
                        animatorListener.onAnimationEnd(p0);
                    }
                    View view4 = c841930Wtg2.LIZIZ;
                    if ((view4 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view4) != null && Build.VERSION.SDK_INT >= 29) {
                        viewGroup2.suppressLayout(false);
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator p0) {
                    ViewGroup viewGroup2;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    Animator.AnimatorListener animatorListener = r9;
                    if (animatorListener != null) {
                        animatorListener.onAnimationCancel(p0);
                    }
                    View view3 = c841930Wtg2.LIZIZ;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    View view4 = c841930Wtg2.LIZIZ;
                    ViewGroup.LayoutParams layoutParams2 = null;
                    if (view4 instanceof ViewGroup) {
                        viewGroup2 = (ViewGroup) view4;
                    } else {
                        viewGroup2 = null;
                    }
                    if (viewGroup2 != null && Build.VERSION.SDK_INT >= 29) {
                        viewGroup2.suppressLayout(false);
                    }
                    C841930Wtg c841930Wtg3 = c841930Wtg2;
                    View view5 = c841930Wtg3.LIZIZ;
                    if (view5 != null) {
                        view5.setScaleX(1.0f);
                        view5.setScaleY(1.0f);
                        view5.setAlpha(1.0f);
                    }
                    View view6 = c841930Wtg3.LIZIZ;
                    if (view6 != null) {
                        layoutParams2 = view6.getLayoutParams();
                    }
                    if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                        marginLayoutParams.setMarginStart(0);
                        marginLayoutParams.setMarginEnd(0);
                    } else if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        marginLayoutParams2.setMarginStart(0);
                        marginLayoutParams2.setMarginEnd(0);
                    } else {
                        if (!(layoutParams2 instanceof RelativeLayout.LayoutParams)) {
                            return;
                        }
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        marginLayoutParams3.setMarginStart(0);
                        marginLayoutParams3.setMarginEnd(0);
                    }
                }
            });
            c841930Wtg2.LJI = animatorSet;
            View view3 = c841930Wtg2.LIZIZ;
            if ((view3 instanceof ViewGroup) && (viewGroup = (ViewGroup) view3) != null && Build.VERSION.SDK_INT >= 29) {
                viewGroup.suppressLayout(true);
            }
            animatorSet.start();
        }
    }
}
