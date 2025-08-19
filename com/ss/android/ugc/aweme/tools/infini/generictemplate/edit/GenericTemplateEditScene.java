package com.ss.android.ugc.aweme.tools.infini.generictemplate.edit;

import X.C0QWV;
import X.C0QZN;
import X.C0QZO;
import X.C1373670lk2;
import X.C1390910mBq;
import X.C2250108ky;
import Y.AUListenerS23S0101000_16;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.template.EnableGenericTemplateMaterialReorder;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditAdapter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class GenericTemplateEditScene extends UIScene<C0QZO, C0QZN> {
    public ViewGroup a;
    public ImageView b;
    public ImageView c;
    public RecyclerView d;
    public ViewGroup e;
    public ViewGroup f;
    public ViewGroup g;
    public ViewGroup h;
    public View i;
    public Animator j;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1028));

    public final GenericTemplateEditAdapter LLJJIJIIJIL() {
        return (GenericTemplateEditAdapter) this.k.getValue();
    }

    @Override // com.bytedance.als.ui.UIScene
    public final void onHide() {
        AccessibilityManager accessibilityManager;
        ViewGroup viewGroup;
        super.onHide();
        LLJJIJIIJIL().LLLLJI();
        Activity activity = getActivity();
        Object systemService = null;
        if (activity != null) {
            systemService = activity.getSystemService("accessibility");
        }
        if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null && accessibilityManager.isEnabled() && (viewGroup = this.a) != null) {
            viewGroup.clearFocus();
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QZO) obj).LIZ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1048), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QZO) obj).LIZIZ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1049), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QZO) obj).LIZJ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1050), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QZO) obj).LIZLLL;
            }
        }, null, new ALambdaS900S0100000_16(this, 1051), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QZO) obj).LJ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1047), 2, null);
    }

    public final void LLJJIJIL(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        int iRoundToInt;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup viewGroup = this.h;
        if (viewGroup != null && (layoutParams = viewGroup.getLayoutParams()) != null) {
            ViewGroup viewGroup2 = this.h;
            if (viewGroup2 != null) {
                viewGroup2.clearAnimation();
            }
            Animator animator = this.j;
            if (animator != null) {
                animator.cancel();
            }
            if (z) {
                ViewGroup viewGroup3 = this.h;
                if (viewGroup3 != null && viewGroup3.getVisibility() == 0) {
                    return;
                }
                int i = layoutParams.height;
                View view = this.i;
                if (view != null && (layoutParams2 = view.getLayoutParams()) != null) {
                    iRoundToInt = layoutParams2.height;
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 35, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1);
                valueAnimatorOfInt.setDuration(200L);
                valueAnimatorOfInt.setInterpolator(new C1390910mBq());
                valueAnimatorOfInt.addUpdateListener(new AUListenerS23S0101000_16(this, i + iRoundToInt, 3));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0QZM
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
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ViewGroup viewGroup4 = this.a.h;
                        if (viewGroup4 != null) {
                            viewGroup4.setVisibility(0);
                        }
                        ViewGroup viewGroup5 = this.a.e;
                        if (viewGroup5 != null) {
                            viewGroup5.setVisibility(8);
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ViewGroup viewGroup4 = this.a.h;
                        if (viewGroup4 != null) {
                            viewGroup4.setVisibility(0);
                        }
                        ViewGroup viewGroup5 = this.a.e;
                        if (viewGroup5 != null) {
                            viewGroup5.setVisibility(8);
                        }
                    }
                });
                valueAnimatorOfInt.start();
                this.j = valueAnimatorOfInt;
                return;
            }
            ViewGroup viewGroup4 = this.h;
            if (viewGroup4 != null) {
                viewGroup4.setVisibility(8);
            }
            ViewGroup viewGroup5 = this.e;
            if (viewGroup5 != null) {
                viewGroup5.setVisibility(0);
            }
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.a = (ViewGroup) requireViewById(R.id.ql__res_0x7f0a6e47);
        this.d = (RecyclerView) requireViewById(R.id.ql__res_0x7f0a6e46);
        this.e = (ViewGroup) requireViewById(R.id.ql__res_0x7f0a6e44);
        this.h = (ViewGroup) requireViewById(R.id.ql9);
        this.f = (ViewGroup) requireViewById(R.id.qma);
        this.g = (ViewGroup) requireViewById(R.id.ql7);
        this.c = (ImageView) requireViewById(R.id.u_6_res_0x7f0a8bd1);
        this.b = (ImageView) requireViewById(R.id.b5b);
        this.i = requireViewById(R.id.tii);
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            recyclerView.setAdapter(LLJJIJIIJIL());
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iDip2Px = (int) UIUtils.dip2Px(context, 12.0f);
            recyclerView.addItemDecoration(new C2250108ky(iDip2Px / 6, iDip2Px));
            if (((Boolean) EnableGenericTemplateMaterialReorder.LIZ.getValue()).booleanValue()) {
                C0QWV.LIZ(this, recyclerView, new GenericTemplateEditAdapter.TemplateEditDragHandler(LLJJIJIIJIL(), getUiActions().LJFF, new ALambdaS953S0100000_16(this, 79), this));
            }
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            C1373670lk2.LIZLLL(imageView, new ALambdaS847S0100000_16(this, 1029));
        }
        ImageView imageView2 = this.b;
        if (imageView2 != null) {
            C1373670lk2.LIZLLL(imageView2, new ALambdaS847S0100000_16(this, 1030));
        }
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            C1373670lk2.LIZLLL(viewGroup, new ALambdaS847S0100000_16(this, 1031));
        }
        ViewGroup viewGroup2 = this.g;
        if (viewGroup2 != null) {
            C1373670lk2.LIZLLL(viewGroup2, new ALambdaS847S0100000_16(this, 1032));
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e24, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
