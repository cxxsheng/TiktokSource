package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.utils;

import X.C1016103rQ;
import X.C1068390dne;
import X.C1072130dtg;
import X.C1200500hEj;
import X.C841900Wtd;
import X.C988203mv;
import X.RunnableC1015803rN;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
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
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.utils.SearchAiOriginalScaleAnimHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes12.dex */
public final class SearchAiOriginalScaleAnimHelper {
    public RunnableC1015803rN LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public Animator LJ;
    public DuxImageView LJFF;
    public View LJI;
    public Rect LJII;
    public Rect LJIIIIZZ;
    public FragmentActivity LJIIIZ;
    public String LJIIJ;
    public C1068390dne LJIIJJI;
    public Boolean LJIIL = Boolean.FALSE;

    public final void LIZIZ(int i) {
        int i2;
        int i3 = 0;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    i3 = R.anim.__res_0x7f010499;
                    i2 = R.anim.__res_0x7f01049a;
                } else {
                    i2 = 0;
                }
            } else {
                i2 = R.anim.__res_0x7f010464;
            }
        } else {
            i2 = R.anim.__res_0x7f01049b;
        }
        FragmentActivity fragmentActivity = this.LJIIIZ;
        FragmentActivity fragmentActivity2 = null;
        if (fragmentActivity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            fragmentActivity = null;
        }
        fragmentActivity.finish();
        FragmentActivity fragmentActivity3 = this.LJIIIZ;
        if (fragmentActivity3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
        } else {
            fragmentActivity2 = fragmentActivity3;
        }
        fragmentActivity2.overridePendingTransition(i3, i2);
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.03rN, java.lang.Runnable] */
    public final void LIZ(FragmentActivity fragmentActivity, String aid, Boolean bool) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            final Ref.IntRef intRef = new Ref.IntRef();
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0M3T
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
                        this.LIZIZ = true;
                    }
                }
            };
            DuxWindowAdaptManager.INSTANCE.getClass();
            DuxWindowAdaptManager.LIZJ(onBreakPointChangeListener);
        }
        this.LJIIIZ = fragmentActivity;
        this.LJIIJ = aid;
        this.LJIIL = Boolean.valueOf(Intrinsics.areEqual(bool, Boolean.TRUE));
        FragmentActivity fragmentActivity2 = this.LJIIIZ;
        FragmentActivity fragmentActivity3 = null;
        if (fragmentActivity2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
            fragmentActivity2 = null;
        }
        C1068390dne c1068390dneLIZ = C1016103rQ.LIZ(fragmentActivity2);
        if (c1068390dneLIZ == null) {
            return;
        }
        this.LJIIJJI = c1068390dneLIZ;
        C1072130dtg<String> c1072130dtg = c1068390dneLIZ.f;
        FragmentActivity fragmentActivity4 = this.LJIIIZ;
        if (fragmentActivity4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("activity");
        } else {
            fragmentActivity3 = fragmentActivity4;
        }
        c1072130dtg.LIZLLL(fragmentActivity3, new C988203mv(new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.utils.SearchAiOriginalScaleAnimHelper$bindAnim$1
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r10v0, types: [X.03rM] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                Rect rect;
                Rect rect2;
                int i;
                int i2;
                int iWidth;
                int iWidth2;
                int iHeight;
                int iHeight2;
                ViewGroup viewGroup;
                int iHeight3;
                String it = str;
                Intrinsics.checkNotNullParameter(it, "it");
                C1068390dne c1068390dne = this.this$0.LJIIJJI;
                Bitmap bitmap = null;
                FragmentActivity fragmentActivity5 = null;
                if (c1068390dne == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("basicVM");
                    c1068390dne = null;
                }
                c1068390dne.getClass();
                if (Intrinsics.areEqual(it, "delete")) {
                    this.this$0.LIZLLL = true;
                }
                if (!Intrinsics.areEqual(it, "drag")) {
                    final SearchAiOriginalScaleAnimHelper searchAiOriginalScaleAnimHelper = this.this$0;
                    if (Intrinsics.areEqual(searchAiOriginalScaleAnimHelper.LJIIL, Boolean.FALSE)) {
                        FragmentActivity fragmentActivity6 = searchAiOriginalScaleAnimHelper.LJIIIZ;
                        if (fragmentActivity6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("activity");
                        } else {
                            fragmentActivity5 = fragmentActivity6;
                        }
                        fragmentActivity5.finish();
                    } else if (searchAiOriginalScaleAnimHelper.LIZIZ) {
                        searchAiOriginalScaleAnimHelper.LIZIZ(0);
                    } else if (searchAiOriginalScaleAnimHelper.LIZLLL) {
                        searchAiOriginalScaleAnimHelper.LIZIZ(2);
                    } else {
                        RunnableC1015803rN runnableC1015803rN = searchAiOriginalScaleAnimHelper.LIZ;
                        if (runnableC1015803rN != null) {
                            ThreadUtils.LIZ(runnableC1015803rN);
                            searchAiOriginalScaleAnimHelper.LIZ = null;
                        }
                        FragmentActivity fragmentActivity7 = searchAiOriginalScaleAnimHelper.LJIIIZ;
                        if (fragmentActivity7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("activity");
                            fragmentActivity7 = null;
                        }
                        DuxImageView duxImageView = (DuxImageView) fragmentActivity7.findViewById(R.id.wuk);
                        FragmentActivity fragmentActivity8 = searchAiOriginalScaleAnimHelper.LJIIIZ;
                        if (fragmentActivity8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("activity");
                            fragmentActivity8 = null;
                        }
                        View viewFindViewById = fragmentActivity8.findViewById(R.id.hkp);
                        LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
                        String str2 = searchAiOriginalScaleAnimHelper.LJIIJ;
                        if (str2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("awemdId");
                            str2 = null;
                        }
                        C841900Wtd c841900WtdLIZIZ = SlidesStaggerScaleAnimStore.LIZIZ(str2);
                        searchAiOriginalScaleAnimHelper.LJFF = duxImageView;
                        searchAiOriginalScaleAnimHelper.LJI = viewFindViewById;
                        if (c841900WtdLIZIZ != null) {
                            rect = c841900WtdLIZIZ.LIZLLL;
                        } else {
                            rect = null;
                        }
                        searchAiOriginalScaleAnimHelper.LJIIIIZZ = rect;
                        if (c841900WtdLIZIZ != null) {
                            rect2 = c841900WtdLIZIZ.LIZJ;
                        } else {
                            rect2 = null;
                        }
                        searchAiOriginalScaleAnimHelper.LJII = rect2;
                        if (c841900WtdLIZIZ != null) {
                            bitmap = c841900WtdLIZIZ.LJ;
                        }
                        if (bitmap != null && duxImageView != null && viewFindViewById != null) {
                            searchAiOriginalScaleAnimHelper.LIZJ = true;
                            Bitmap bitmap2 = c841900WtdLIZIZ.LJ;
                            ViewGroup.LayoutParams layoutParams = duxImageView.getLayoutParams();
                            int iWidth3 = -2;
                            if (layoutParams != null) {
                                Rect rect3 = searchAiOriginalScaleAnimHelper.LJII;
                                if (rect3 != null) {
                                    iHeight3 = rect3.height();
                                } else {
                                    iHeight3 = -2;
                                }
                                layoutParams.height = iHeight3;
                                Rect rect4 = searchAiOriginalScaleAnimHelper.LJII;
                                if (rect4 != null) {
                                    iWidth3 = rect4.width();
                                }
                                layoutParams.width = iWidth3;
                            }
                            duxImageView.setPivotX(0.0f);
                            duxImageView.setPivotY(0.0f);
                            duxImageView.setVisibility(8);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
                            if (bitmap2 != null && !bitmap2.isRecycled()) {
                                duxImageView.setImageDrawable(new BitmapDrawable(bitmap2));
                            }
                            viewFindViewById.setScaleX(0.0f);
                            viewFindViewById.setScaleY(0.0f);
                        } else {
                            C1200500hEj.LIZIZ("SearchAiOriginalScaleAnimHelper", "缺少截图信息和相关容器, 不能展示动画");
                            searchAiOriginalScaleAnimHelper.LIZJ = false;
                        }
                        if (!searchAiOriginalScaleAnimHelper.LIZJ) {
                            searchAiOriginalScaleAnimHelper.LIZIZ(0);
                        }
                        final ?? r10 = new AnimatorListenerAdapter() { // from class: X.03rM
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                searchAiOriginalScaleAnimHelper.LIZIZ(3);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                searchAiOriginalScaleAnimHelper.LIZIZ(3);
                            }
                        };
                        View view = searchAiOriginalScaleAnimHelper.LJI;
                        if (view != null) {
                            view.setPivotX(0.0f);
                            view.setPivotY(0.0f);
                            view.setScaleX(1.0f);
                            view.setScaleY(1.0f);
                        }
                        Animator animator = searchAiOriginalScaleAnimHelper.LJ;
                        if (animator != null) {
                            animator.cancel();
                        }
                        AnimatorSet animatorSet = new AnimatorSet();
                        Animator[] animatorArr = new Animator[6];
                        Rect rect5 = searchAiOriginalScaleAnimHelper.LJII;
                        if (rect5 != null) {
                            i = rect5.left;
                        } else {
                            i = 0;
                        }
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, i);
                        valueAnimatorOfFloat.setDuration(250L);
                        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(searchAiOriginalScaleAnimHelper, 233));
                        Intrinsics.checkNotNull(valueAnimatorOfFloat);
                        animatorArr[0] = valueAnimatorOfFloat;
                        Float fValueOf = Float.valueOf(0.0f);
                        Rect rect6 = searchAiOriginalScaleAnimHelper.LJII;
                        if (rect6 != null) {
                            i2 = rect6.top;
                        } else {
                            i2 = 0;
                        }
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fValueOf.floatValue(), Integer.valueOf(i2).floatValue());
                        valueAnimatorOfFloat2.setDuration(250L);
                        valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
                        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS189S0100000_1(searchAiOriginalScaleAnimHelper, 234));
                        Intrinsics.checkNotNull(valueAnimatorOfFloat2);
                        animatorArr[1] = valueAnimatorOfFloat2;
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        Rect rect7 = searchAiOriginalScaleAnimHelper.LJIIIIZZ;
                        if (rect7 != null) {
                            iWidth = rect7.width();
                        } else {
                            iWidth = 0;
                        }
                        float f = iWidth;
                        Rect rect8 = searchAiOriginalScaleAnimHelper.LJII;
                        if (rect8 != null) {
                            iWidth2 = rect8.width();
                        } else {
                            iWidth2 = 0;
                        }
                        float f2 = iWidth2;
                        float f3 = f2 / f;
                        float f4 = f / f2;
                        if (!Float.isNaN(1.0f) && !Float.isNaN(f3) && !Float.isNaN(f4) && !Float.isNaN(1.0f)) {
                            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, f3);
                            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f4, 1.0f);
                            valueAnimatorOfFloat3.setDuration(250L);
                            valueAnimatorOfFloat4.setDuration(250L);
                            valueAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator());
                            valueAnimatorOfFloat4.setInterpolator(new DecelerateInterpolator());
                            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS189S0100000_1(searchAiOriginalScaleAnimHelper, 231));
                            valueAnimatorOfFloat4.addUpdateListener(new AUListenerS189S0100000_1(searchAiOriginalScaleAnimHelper, 232));
                            animatorSet2.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4);
                        }
                        animatorArr[2] = animatorSet2;
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        Rect rect9 = searchAiOriginalScaleAnimHelper.LJIIIIZZ;
                        if (rect9 != null) {
                            iHeight = rect9.height();
                        } else {
                            iHeight = 0;
                        }
                        float f5 = iHeight;
                        Rect rect10 = searchAiOriginalScaleAnimHelper.LJII;
                        if (rect10 != null) {
                            iHeight2 = rect10.height();
                        } else {
                            iHeight2 = 0;
                        }
                        float f6 = iHeight2;
                        float f7 = f6 / f5;
                        float f8 = f5 / f6;
                        if (!Float.isNaN(1.0f) && !Float.isNaN(f7) && !Float.isNaN(f8) && !Float.isNaN(1.0f)) {
                            ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(1.0f, f7);
                            ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(f8, 1.0f);
                            valueAnimatorOfFloat5.setDuration(250L);
                            valueAnimatorOfFloat6.setDuration(250L);
                            valueAnimatorOfFloat5.setInterpolator(new DecelerateInterpolator());
                            valueAnimatorOfFloat6.setInterpolator(new DecelerateInterpolator());
                            valueAnimatorOfFloat5.addUpdateListener(new AUListenerS189S0100000_1(searchAiOriginalScaleAnimHelper, 228));
                            valueAnimatorOfFloat6.addUpdateListener(new AUListenerS189S0100000_1(searchAiOriginalScaleAnimHelper, 229));
                            animatorSet3.playTogether(valueAnimatorOfFloat5, valueAnimatorOfFloat6);
                        }
                        animatorArr[3] = animatorSet3;
                        ValueAnimator valueAnimatorOfFloat7 = ValueAnimator.ofFloat(0.0f, 32.0f, 26.0f);
                        valueAnimatorOfFloat7.setDuration(250L);
                        valueAnimatorOfFloat7.setInterpolator(new DecelerateInterpolator());
                        valueAnimatorOfFloat7.addUpdateListener(new AUListenerS189S0100000_1(searchAiOriginalScaleAnimHelper, 230));
                        Intrinsics.checkNotNull(valueAnimatorOfFloat7);
                        animatorArr[4] = valueAnimatorOfFloat7;
                        ValueAnimator valueAnimatorOfFloat8 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat8.addUpdateListener(new AUListenerS189S0100000_1(searchAiOriginalScaleAnimHelper, 227));
                        valueAnimatorOfFloat8.setInterpolator(new LinearInterpolator());
                        valueAnimatorOfFloat8.setDuration(50L);
                        valueAnimatorOfFloat8.setStartDelay(20L);
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat8, new Animator.AnimatorListener() { // from class: X.03mw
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
                                DuxImageView duxImageView2 = searchAiOriginalScaleAnimHelper.LJFF;
                                if (duxImageView2 != null) {
                                    duxImageView2.setVisibility(0);
                                }
                            }
                        });
                        Intrinsics.checkNotNull(valueAnimatorOfFloat8);
                        animatorArr[5] = valueAnimatorOfFloat8;
                        animatorSet.playTogether(animatorArr);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.03rL
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                Animator.AnimatorListener animatorListener = r10;
                                if (animatorListener != null) {
                                    animatorListener.onAnimationRepeat(animation);
                                }
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                Animator.AnimatorListener animatorListener = r10;
                                if (animatorListener != null) {
                                    animatorListener.onAnimationStart(animation);
                                }
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                ViewGroup viewGroup2;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                View view2 = searchAiOriginalScaleAnimHelper.LJI;
                                if (view2 != null) {
                                    view2.setVisibility(8);
                                }
                                Animator.AnimatorListener animatorListener = r10;
                                if (animatorListener != null) {
                                    animatorListener.onAnimationEnd(animation);
                                }
                                View view3 = searchAiOriginalScaleAnimHelper.LJI;
                                if ((view3 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view3) != null && Build.VERSION.SDK_INT >= 29) {
                                    viewGroup2.suppressLayout(false);
                                }
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                ViewGroup viewGroup2;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                Animator.AnimatorListener animatorListener = r10;
                                if (animatorListener != null) {
                                    animatorListener.onAnimationCancel(animation);
                                }
                                View view2 = searchAiOriginalScaleAnimHelper.LJI;
                                if (view2 != null) {
                                    view2.setVisibility(8);
                                }
                                View view3 = searchAiOriginalScaleAnimHelper.LJI;
                                ViewGroup.LayoutParams layoutParams2 = null;
                                if (view3 instanceof ViewGroup) {
                                    viewGroup2 = (ViewGroup) view3;
                                } else {
                                    viewGroup2 = null;
                                }
                                if (viewGroup2 != null && Build.VERSION.SDK_INT >= 29) {
                                    viewGroup2.suppressLayout(false);
                                }
                                SearchAiOriginalScaleAnimHelper searchAiOriginalScaleAnimHelper2 = searchAiOriginalScaleAnimHelper;
                                View view4 = searchAiOriginalScaleAnimHelper2.LJI;
                                if (view4 != null) {
                                    view4.setScaleX(1.0f);
                                    view4.setScaleY(1.0f);
                                    view4.setAlpha(1.0f);
                                }
                                View view5 = searchAiOriginalScaleAnimHelper2.LJI;
                                if (view5 != null) {
                                    layoutParams2 = view5.getLayoutParams();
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
                        searchAiOriginalScaleAnimHelper.LJ = animatorSet;
                        View view2 = searchAiOriginalScaleAnimHelper.LJI;
                        if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null && Build.VERSION.SDK_INT >= 29) {
                            viewGroup.suppressLayout(true);
                        }
                        animatorSet.start();
                    }
                }
                return Unit.INSTANCE;
            }
        }));
        ?? r0 = new Runnable() { // from class: X.03rN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
                String str = this.a.LJIIJ;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("awemdId");
                    str = null;
                }
                SlidesStaggerScaleAnimStore.LJIIJ(str, false);
                SearchAiOriginalScaleAnimHelper searchAiOriginalScaleAnimHelper = this.a;
                RunnableC1015803rN runnableC1015803rN = searchAiOriginalScaleAnimHelper.LIZ;
                if (runnableC1015803rN != null) {
                    ThreadUtils.LIZ(runnableC1015803rN);
                    searchAiOriginalScaleAnimHelper.LIZ = null;
                }
            }
        };
        this.LIZ = r0;
        ThreadUtils.runOnUiThread(r0);
    }
}
