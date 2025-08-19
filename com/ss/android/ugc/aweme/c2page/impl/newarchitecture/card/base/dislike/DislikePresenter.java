package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.dislike;

import X.AbstractC2204171B8i;
import X.C1BBM;
import X.InterpolatorC836940Wld;
import Y.ACListenerS50S0100000_13;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public final class DislikePresenter extends AbstractC2204171B8i {
    public View a;
    public ObjectAnimator c;
    public ObjectAnimator d;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS877S0100000_46(this, 191));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, BuildConfig.VERSION_CODE));

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
    }

    public final void LIZ(boolean z) throws Throwable {
        getCardContext().M70(new C1BBM(z), IDispatcher.EventType.NONE);
        if (getCardContext().LJ().LJII.LIZLLL) {
            return;
        }
        LIZIZ(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0059  */
    @Override // X.AbstractC2204171B8i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindData(com.ss.android.ugc.aweme.feed.model.Aweme r5) throws java.lang.Throwable {
        /*
            r4 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            super.onBindData(r5)
            kotlin.Lazy r0 = r4.e
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.c2page.impl.viewmodel.DislikeVM r0 = (com.ss.android.ugc.aweme.c2page.impl.viewmodel.DislikeVM) r0
            r3 = 0
            r2 = 1
            if (r0 == 0) goto L59
            java.util.HashMap<java.lang.String, com.ss.android.ugc.aweme.c2page.common.model.FeedDislikeParam> r0 = r0.c
            if (r0 == 0) goto L59
            java.util.Set r1 = r0.keySet()
            if (r1 == 0) goto L59
            java.lang.String r0 = r5.getAid()
            if (r0 != 0) goto L26
            java.lang.String r0 = "undefine"
        L26:
            boolean r0 = r1.contains(r0)
            if (r0 != r2) goto L59
            r4.LIZIZ(r2)
        L2f:
            kotlin.Lazy r0 = r4.b
            java.lang.Object r1 = r0.getValue()
            X.0lMZ r1 = (X.AbstractC1359120lMZ) r1
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext r0 = r4.getCardContext()
            r0.LJFF()
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext r0 = r4.getCardContext()
            int r0 = r0.LIZ()
            int r0 = r0 + 1
            r1.LIZ(r0, r5)
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext r1 = r4.getCardContext()
            kotlin.Lazy r0 = r4.b
            java.lang.Object r0 = r0.getValue()
            r1.LIZLLL(r0)
            return
        L59:
            r4.LIZIZ(r3)
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.base.dislike.DislikePresenter.onBindData(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final void LIZIZ(boolean z) throws Throwable {
        int height;
        ViewGroup viewGroup;
        if (z) {
            final View viewFindViewById = findViewById(R.id.cxd);
            if (viewFindViewById == null) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(getPageContext().getContext());
                View rootView = getRootView();
                Intrinsics.checkNotNull(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                viewFindViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d1117, (ViewGroup) rootView, false);
                View rootView2 = getRootView();
                if ((rootView2 instanceof ViewGroup) && (viewGroup = (ViewGroup) rootView2) != null) {
                    viewGroup.addView(viewFindViewById);
                }
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewFindViewById, "alpha", 0.0f, 1.0f);
            this.c = objectAnimatorOfFloat;
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.46f, 0.0f, 0.18f, 1.0f));
            }
            ObjectAnimator objectAnimator = this.c;
            if (objectAnimator != null) {
                objectAnimator.setDuration(200L);
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewFindViewById, "alpha", 1.0f, 0.0f);
            this.d = objectAnimatorOfFloat2;
            if (objectAnimatorOfFloat2 != null) {
                objectAnimatorOfFloat2.setInterpolator(new InterpolatorC836940Wld(0.3f, 0.0f, 0.9f, 0.6f));
            }
            ObjectAnimator objectAnimator2 = this.d;
            if (objectAnimator2 != null) {
                objectAnimator2.setDuration(120L);
            }
            ObjectAnimator objectAnimator3 = this.d;
            if (objectAnimator3 != null) {
                TimonTransmit.android_animation_Animator_addListener(objectAnimator3, new Animator.AnimatorListener() { // from class: X.07up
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
                        View view = viewFindViewById;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                    }
                });
            }
            ObjectAnimator objectAnimator4 = this.d;
            if (objectAnimator4 != null) {
                TimonTransmit.android_animation_Animator_addListener(objectAnimator4, new Animator.AnimatorListener() { // from class: X.07uo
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
                        View view = viewFindViewById;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                    }
                });
            }
            View viewFindViewById2 = findViewById(R.id.vya);
            if (viewFindViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS50S0100000_13(this, 48));
            }
            View viewFindViewById3 = findViewById(R.id.cxd);
            if (viewFindViewById3 != null) {
                if (viewFindViewById3.getHeight() == 0) {
                    View rootView3 = getRootView();
                    if (rootView3 != null) {
                        height = rootView3.getHeight();
                    } else {
                        height = -1;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById3, new RelativeLayout.LayoutParams(-1, height));
                }
                viewFindViewById3.setVisibility(0);
            }
            ObjectAnimator objectAnimator5 = this.d;
            if (objectAnimator5 != null) {
                objectAnimator5.cancel();
            }
            ObjectAnimator objectAnimator6 = this.c;
            if (objectAnimator6 != null) {
                objectAnimator6.start();
                return;
            }
            return;
        }
        ObjectAnimator objectAnimator7 = this.c;
        if (objectAnimator7 != null) {
            objectAnimator7.cancel();
        }
        ObjectAnimator objectAnimator8 = this.d;
        if (objectAnimator8 == null) {
            return;
        }
        objectAnimator8.start();
    }
}
