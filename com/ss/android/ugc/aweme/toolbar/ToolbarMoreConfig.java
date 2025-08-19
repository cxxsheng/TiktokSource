package com.ss.android.ugc.aweme.toolbar;

import X.C0RDW;
import X.C1366530lYW;
import X.C1395100mIb;
import X.C1473905j4;
import X.C1773990w9i;
import X.C3162014j;
import X.C680160QfL;
import X.C680170QfM;
import Y.AObjectS166S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.toolbar.ToolbarSection;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.ALambdaS98S0110000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class ToolbarMoreConfig extends AbsToolbarItemConfiguration {
    public static final C1366530lYW v;
    public static final /* synthetic */ KProperty<Object>[] w;
    public static final C1395100mIb x;

    /* renamed from: m, reason: collision with root package name */
    public final LifecycleOwner f13028m;
    public final ObjectContainer n;
    public final C1773990w9i o;
    public final C680160QfL p;
    public boolean q;
    public View r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS166S0100000_29 f13029t;
    public final AObjectS166S0100000_29 u;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIILLIIL(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIII() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f0826a5;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return x;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        return this.q;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        LJIIJ().no().observe(this.f13028m, this.f13029t);
        LJIIJ().K40().observe(this.f13028m, this.u);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        if (this.s) {
            return R.string.__res_0x7f1107db;
        }
        if (C3162014j.LIZ() == 2) {
            return R.string.__res_0x7f1107da;
        }
        return R.string.__res_0x7f1107d9;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        if (this.s) {
            return R.string.__res_0x7f1107db;
        }
        if (C3162014j.LIZ() == 2) {
            return R.string.__res_0x7f1107da;
        }
        return R.string.__res_0x7f1107d9;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0lYW] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0mIb] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ToolbarMoreConfig.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        w = new KProperty[]{propertyReference1Impl};
        v = new Object() { // from class: X.0lYW
        };
        x = new C0RDW() { // from class: X.0mIb
            public final ToolbarSection a = ToolbarSection.SECTION_MORE;
            public final C1395110mIc b = C1395110mIc.LIZ;

            @Override // X.C0RDW
            public final String getConfName() {
                return "more";
            }

            @Override // X.C0RDW
            public final int getOrdinal() {
                return 9999;
            }

            @Override // X.C0RDW
            public final InterfaceC696350RDa getExperiment() {
                return this.b;
            }

            @Override // X.C0RDW
            public final ToolbarSection getSection() {
                return this.a;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIJJLI(final View view) {
        final float f;
        if (view != null) {
            if (this.s) {
                f = 180.0f;
            } else {
                f = 0.0f;
            }
            view.animate().cancel();
            ViewPropertyAnimator viewPropertyAnimatorRotation = view.animate().rotation(f);
            viewPropertyAnimatorRotation.setDuration(200L);
            viewPropertyAnimatorRotation.setInterpolator(this.o);
            viewPropertyAnimatorRotation.setListener(new AnimatorListenerAdapter() { // from class: X.0lYT
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.getClass();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    this.a.getClass();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    view.setRotation(f);
                    this.a.getClass();
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        AccessibilityManager accessibilityManager;
        int i;
        super.onClick(view);
        boolean z = !this.s;
        LJIIJ().Cd0(0, z);
        CreativeMonitorExperiment.LJII("click_more_icon", new ALambdaS98S0110000_29(this, z, 1));
        Object systemService = LJI().getSystemService("accessibility");
        if ((systemService instanceof AccessibilityManager) && (accessibilityManager = (AccessibilityManager) systemService) != null && accessibilityManager.isEnabled() && view != null) {
            FragmentActivity fragmentActivityLJI = LJI();
            if (z) {
                i = R.string.__res_0x7f1107dd;
            } else {
                i = R.string.__res_0x7f1107dc;
            }
            C1473905j4.LIZ(view, fragmentActivityLJI.getString(i));
        }
    }

    public ToolbarMoreConfig(LifecycleOwner parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.f13028m = parentScene;
        this.n = diContainer;
        this.o = new C1773990w9i();
        this.p = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
        this.q = true;
        this.f13029t = new AObjectS166S0100000_29(this, 212);
        this.u = new AObjectS166S0100000_29(this, 213);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJJJIL(SmartImageView smartImageView, View view, View view2, View view3) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        float f = 0.0f;
        if (!Intrinsics.areEqual(this.r, smartImageView)) {
            View view4 = this.r;
            if (view4 != null && (viewPropertyAnimatorAnimate = view4.animate()) != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            View view5 = this.r;
            if (view5 != null) {
                view5.setRotation(0.0f);
            }
        }
        if (smartImageView != null) {
            if (Intrinsics.areEqual(LJIIJ().K40().getValue(), Boolean.TRUE)) {
                f = 180.0f;
            }
            smartImageView.setRotation(f);
        }
        this.r = smartImageView;
        boolean z = view instanceof TextView;
    }
}
