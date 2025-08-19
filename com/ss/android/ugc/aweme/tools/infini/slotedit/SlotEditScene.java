package com.ss.android.ugc.aweme.tools.infini.slotedit;

import X.AbstractC677700QbN;
import X.C0QSW;
import X.C0QZS;
import X.C0QZT;
import X.C0QZU;
import X.C0QZV;
import X.C0QZW;
import X.C0QZX;
import X.C1373440ljf;
import X.C1373670lk2;
import X.C1390910mBq;
import X.C2250108ky;
import X.C706770RhA;
import X.InterfaceC1373450ljg;
import Y.AUListenerS23S0101000_16;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.tools.seekbar.CustomEventConstraintLayout;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsCustomizedUISeekBar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class SlotEditScene extends UIScene<C0QZV, C0QZU> {
    public ViewGroup a;
    public ViewGroup b;
    public RecyclerView c;
    public ViewGroup d;
    public LinearLayout e;
    public FrameLayout f;
    public FrameLayout g;
    public View h;
    public TextView i;
    public TextView j;
    public ImageView k;
    public ToolsCustomizedUISeekBar l;

    /* renamed from: m, reason: collision with root package name */
    public Animator f13463m;
    public C0QZW n;
    public C0QZX o;
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1060));

    public final C0QSW LLJJIJIIJIL() {
        return (C0QSW) this.p.getValue();
    }

    @Override // com.bytedance.als.ui.UIScene, com.bytedance.scene.Scene
    public final void onResume() {
        List<C0QZS> list;
        super.onResume();
        C0QZW c0qzw = this.n;
        if (c0qzw != null && (list = c0qzw.LIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((C0QZS) it.next()).onPageResume();
            }
        }
    }

    @Override // com.bytedance.als.ui.UIScene
    public final void onHide() {
        Object systemService;
        C0QZT c0qzt;
        List<C0QZS> list;
        AccessibilityManager accessibilityManager;
        ViewGroup viewGroup;
        super.onHide();
        LLJJIJIIJIL().LLLLJI();
        Activity activity = getActivity();
        if (activity != null) {
            systemService = activity.getSystemService("accessibility");
        } else {
            systemService = null;
        }
        if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null && accessibilityManager.isEnabled() && (viewGroup = this.b) != null) {
            viewGroup.clearFocus();
        }
        C0QZW c0qzw = this.n;
        if (c0qzw != null && (list = c0qzw.LIZ) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((C0QZS) it.next()).onDestroy();
            }
        }
        C0QZX c0qzx = this.o;
        if (c0qzx != null && (c0qzt = c0qzx.LIZ) != null) {
            c0qzt.onDestroy();
        }
        this.n = null;
    }

    public final void LLJJIJIL(boolean z) {
        LinearLayout linearLayout = this.e;
        if (linearLayout != null && linearLayout.getLayoutParams() != null) {
            LinearLayout linearLayout2 = this.e;
            if (linearLayout2 != null) {
                linearLayout2.clearAnimation();
            }
            Animator animator = this.f13463m;
            if (animator != null) {
                animator.cancel();
            }
            if (z) {
                LinearLayout linearLayout3 = this.e;
                int height = 1;
                if (linearLayout3 != null && linearLayout3.getVisibility() == 0) {
                    return;
                }
                View view = this.h;
                if (view != null) {
                    height = view.getHeight();
                }
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 1);
                valueAnimatorOfInt.setDuration(200L);
                valueAnimatorOfInt.setInterpolator(new C1390910mBq());
                valueAnimatorOfInt.addUpdateListener(new AUListenerS23S0101000_16(this, height, 4));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0QSN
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
                        LinearLayout linearLayout4 = this.a.e;
                        if (linearLayout4 != null) {
                            linearLayout4.setVisibility(0);
                        }
                        ViewGroup viewGroup = this.a.d;
                        if (viewGroup != null) {
                            viewGroup.setVisibility(8);
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        LinearLayout linearLayout4 = this.a.e;
                        if (linearLayout4 != null) {
                            linearLayout4.setVisibility(0);
                        }
                        ViewGroup viewGroup = this.a.d;
                        if (viewGroup != null) {
                            viewGroup.setVisibility(8);
                        }
                    }
                });
                valueAnimatorOfInt.start();
                this.f13463m = valueAnimatorOfInt;
                return;
            }
            LinearLayout linearLayout4 = this.e;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
            ViewGroup viewGroup = this.d;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
        }
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditScene$initObserver$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QZV) obj).LIZ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1120), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditScene$initObserver$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C0QZV) obj).LJII);
            }
        }, null, new ALambdaS900S0100000_16(this, 1121), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditScene$initObserver$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QZV) obj).LIZIZ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1122), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditScene$initObserver$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QZV) obj).LIZJ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1123), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditScene$initObserver$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QZV) obj).LIZLLL;
            }
        }, null, new ALambdaS900S0100000_16(this, 1118), 2, null);
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditScene$initObserver$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QZV) obj).LJI;
            }
        }, null, new ALambdaS900S0100000_16(this, 1119), 2, null);
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.l;
        if (toolsCustomizedUISeekBar != null) {
            toolsCustomizedUISeekBar.setOnSeekBarChangeListener(new AbstractC677700QbN() { // from class: X.0QZQ
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar) {
                    this.a.getUiActions().LIZLLL.invoke(Boolean.TRUE);
                }

                @Override // X.AbstractC677700QbN
                public final void LIZ(float f) {
                    this.a.getUiActions().LJ.invoke(Integer.valueOf((int) (f * this.a.getUiStates().getState().LJIIIZ)));
                }

                @Override // X.AbstractC677700QbN
                public final void LIZIZ(SeekBar seekBar, boolean z) {
                    this.a.getUiActions().LIZLLL.invoke(Boolean.FALSE);
                }
            });
        }
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        CustomEventConstraintLayout customEventConstraintLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.a = (ViewGroup) requireViewById(R.id.ylf);
        this.b = (ViewGroup) requireViewById(R.id.ql__res_0x7f0a6e47);
        this.c = (RecyclerView) requireViewById(R.id.ql__res_0x7f0a6e46);
        this.d = (ViewGroup) requireViewById(R.id.ql__res_0x7f0a6e44);
        this.e = (LinearLayout) requireViewById(R.id.ql9);
        this.f = (FrameLayout) requireViewById(R.id.yle);
        this.g = (FrameLayout) requireViewById(R.id.iu9);
        this.i = (TextView) requireViewById(R.id._2n4_res_0x7f0aba44);
        this.j = (TextView) requireViewById(R.id._2n5_res_0x7f0aba45);
        this.k = (ImageView) requireViewById(R.id.ndv);
        this.l = (ToolsCustomizedUISeekBar) requireViewById(R.id.tay);
        this.h = requireViewById(R.id.tii);
        ViewGroup viewGroup = this.a;
        ViewGroup.LayoutParams layoutParams = null;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = C706770RhA.LJIILIIL(requireSceneContext());
            ViewGroup viewGroup2 = this.a;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, marginLayoutParams);
            }
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar = this.l;
        if (toolsCustomizedUISeekBar != null) {
            toolsCustomizedUISeekBar.setRestrictDyWhenDrag(false);
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar2 = this.l;
        if (toolsCustomizedUISeekBar2 != null) {
            toolsCustomizedUISeekBar2.setRestrictSlop(false);
        }
        if ((this.l instanceof InterfaceC1373450ljg) && getActivity() != null) {
            ToolsCustomizedUISeekBar toolsCustomizedUISeekBar3 = this.l;
            if (toolsCustomizedUISeekBar3 != null) {
                float f = 7;
                toolsCustomizedUISeekBar3.setExpandBounding(new Rect(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }
            Activity activity = getActivity();
            if (activity != null && (customEventConstraintLayout = (CustomEventConstraintLayout) activity.findViewById(R.id.hgs)) != null) {
                Activity activity2 = getActivity();
                Intrinsics.checkNotNull(activity2);
                ToolsCustomizedUISeekBar toolsCustomizedUISeekBar4 = this.l;
                Intrinsics.checkNotNull(toolsCustomizedUISeekBar4);
                customEventConstraintLayout.setTouchDelegate(new C1373440ljf(activity2, toolsCustomizedUISeekBar4));
            }
        }
        FrameLayout frameLayout = this.g;
        if (frameLayout != null) {
            C1373670lk2.LIZLLL(frameLayout, new ALambdaS847S0100000_16(this, 1062));
        }
        ToolsCustomizedUISeekBar toolsCustomizedUISeekBar5 = this.l;
        if (toolsCustomizedUISeekBar5 != null) {
            toolsCustomizedUISeekBar5.setOnSeekBarChangeListener(new AbstractC677700QbN() { // from class: X.0QZR
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar) {
                    C1G59.LJIILIIL(ToolsLogBusiness.InfiniFramework.LIZIZ, "tlogi UnifyEditorCropPreviewScene-onStartTrackingTouch: ");
                    this.a.getUiActions().LIZLLL.invoke(Boolean.TRUE);
                }

                @Override // X.AbstractC677700QbN
                public final void LIZ(float f2) {
                    this.a.getUiActions().LJ.invoke(Integer.valueOf((int) (f2 * this.a.getUiStates().getState().LJIIIZ)));
                }

                @Override // X.AbstractC677700QbN
                public final void LIZIZ(SeekBar seekBar, boolean z) {
                    this.a.getUiActions().LIZLLL.invoke(Boolean.FALSE);
                }
            });
        }
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditScene$initView$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QZV) obj).LJ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1126), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditScene$initView$6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QZV) obj).LJFF;
            }
        }, null, new ALambdaS900S0100000_16(this, 1127), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditScene$initView$8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C0QZV) obj).LJIIIZ);
            }
        }, null, new ALambdaS900S0100000_16(this, 1128), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditScene$initView$10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C0QZV) obj).LJIIIIZZ);
            }
        }, null, new ALambdaS900S0100000_16(this, 1124), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.slotedit.SlotEditScene$initView$12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0QZV) obj).LJIIJ;
            }
        }, null, new ALambdaS900S0100000_16(this, 1125), 2, null);
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            recyclerView.setAdapter(LLJJIJIIJIL());
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iDip2Px = (int) UIUtils.dip2Px(context, 12.0f);
            recyclerView.addItemDecoration(new C2250108ky(iDip2Px / 6, iDip2Px));
        }
        ImageView imageView = this.k;
        if (imageView != null) {
            C1373670lk2.LIZLLL(imageView, new ALambdaS847S0100000_16(this, 1061));
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e3e, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
