package com.ss.android.ugc.aweme.tools.infini.moment.component;

import X.C1374980lm9;
import X.C1375010lmC;
import X.C679490QeG;
import X.C695920RBj;
import X.C736770SoS;
import X.C759160TjT;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.FloatEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editframe.InfiniRecordPreloadEditPageViews;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class InfiniMomentImportGuideScene extends UIScene<C1374980lm9, C1375010lmC> {
    public View a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1006));
    public ValueAnimator c;

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        UIScene.observe$default(this, getUiStates(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.moment.component.InfiniMomentImportGuideScene.onViewCreated.1
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1374980lm9) obj).LIZIZ;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C1374980lm9) obj).LIZIZ = (C736770SoS) obj2;
            }
        }, null, new ALambdaS913S0100000_29(this, 934), 2, null);
        this.a = findViewById(R.id.pe6);
        UIScene.observe$default(this, getUiStates(), new MutablePropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.moment.component.InfiniMomentImportGuideScene.onViewCreated.3
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1374980lm9) obj).LIZ);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((C1374980lm9) obj).LIZ = ((Boolean) obj2).booleanValue();
            }
        }, null, new ALambdaS913S0100000_29(this, 935), 2, null);
    }

    public final void LLJJIJIIJIL(final boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = 1.0f;
        if (!z2) {
            View view = this.a;
            if (view != null) {
                if (!z) {
                    f = 0.0f;
                }
                view.setAlpha(f);
            }
            View view2 = this.a;
            if (view2 != null) {
                if (z) {
                    C759160TjT.LJ(view2);
                    return;
                } else {
                    C759160TjT.LIZ(view2);
                    return;
                }
            }
            return;
        }
        Float fValueOf = null;
        if (z) {
            View view3 = this.a;
            if (view3 != null && view3.getVisibility() == 0) {
                View view4 = this.a;
                if (view4 != null) {
                    fValueOf = Float.valueOf(view4.getAlpha());
                }
                if (Intrinsics.areEqual(fValueOf, 1.0f)) {
                    return;
                }
            }
        } else {
            View view5 = this.a;
            if (view5 != null && view5.getVisibility() == 8) {
                View view6 = this.a;
                if (view6 != null) {
                    fValueOf = Float.valueOf(view6.getAlpha());
                }
                if (Intrinsics.areEqual(fValueOf, 0.0f)) {
                    return;
                }
            }
        }
        View view7 = this.a;
        if (view7 != null) {
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new FloatEvaluator(), Float.valueOf(view7.getAlpha()), Integer.valueOf(z ? 1 : 0));
            this.c = valueAnimatorOfObject;
            if (valueAnimatorOfObject != null) {
                valueAnimatorOfObject.setDuration(250L);
            }
            ValueAnimator valueAnimator2 = this.c;
            if (valueAnimator2 != null) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimator2, new Animator.AnimatorListener() { // from class: X.0lkV
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        View view8;
                        if (z && (view8 = this.a) != null) {
                            C759160TjT.LJ(view8);
                        }
                    }
                });
            }
            ValueAnimator valueAnimator3 = this.c;
            if (valueAnimator3 != null) {
                valueAnimator3.addUpdateListener(new AUListenerS213S0100000_29(this, 114));
            }
            ValueAnimator valueAnimator4 = this.c;
            if (valueAnimator4 != null) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimator4, new Animator.AnimatorListener() { // from class: X.0lkU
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
                        View view8;
                        if (!z && (view8 = this.a) != null) {
                            C759160TjT.LIZ(view8);
                        }
                    }
                });
            }
            ValueAnimator valueAnimator5 = this.c;
            if (valueAnimator5 != null) {
                valueAnimator5.start();
            }
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Object reuseViewWithActvity$default;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        if (InfiniRecordPreloadEditPageViews.LIZ() && getActivity() != null && C679490QeG.LIZ(this)) {
            Nita nita = Nita.INSTANCE;
            String string = C695920RBj.class.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            AbsGlobalNitaView absGlobalNitaView = (AbsGlobalNitaView) nita.getNitaView(string);
            Activity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            reuseViewWithActvity$default = AbsGlobalNitaView.getReuseViewWithActvity$default(absGlobalNitaView, R.layout.__res_0x7f0d2e2b, activity, false, 4, null);
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e2b, container, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
            reuseViewWithActvity$default = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        Intrinsics.checkNotNull(reuseViewWithActvity$default, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) reuseViewWithActvity$default;
    }
}
