package com.ss.android.ugc.aweme.listen.v2.presenter.compilation;

import X.C0YTW;
import X.C20140813kZ;
import X.C2135908Ig;
import X.C836750WlK;
import X.InterfaceC20197313tg;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes36.dex */
public final class LACompilationScrollPresenter extends LACompilationBaseScrollPresenter {
    public final C2135908Ig A;
    public float x;
    public View y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationBaseScrollPresenter
    public final void d0() {
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationBaseScrollPresenter
    public final ViewPager2.PageTransformer k0() {
        return this.A;
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationBaseScrollPresenter
    public final float m0() {
        return this.x;
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationBaseScrollPresenter, com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        ListenAwemeFragmentVM listenAwemeFragmentVMU;
        MutableLiveData<Integer> mutableLiveData;
        super.onUnBind();
        if (getFragment() != null && (listenAwemeFragmentVMU = U()) != null && (mutableLiveData = listenAwemeFragmentVMU.o) != null) {
            mutableLiveData.removeObserver((Observer) this.z.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationBaseScrollPresenter
    public final void o0(float f) {
        this.x = f;
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationBaseScrollPresenter
    public final InterfaceC20197313tg i0(ViewPager2 vp) {
        Intrinsics.checkNotNullParameter(vp, "vp");
        return new InterfaceC20197313tg() { // from class: X.13ti
            @Override // X.InterfaceC20197313tg
            public final void LIZ() {
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.08Ig] */
    public LACompilationScrollPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.x = 0.24f;
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 326));
        this.A = new ViewPager2.PageTransformer() { // from class: X.08Ig
            /* JADX WARN: Removed duplicated region for block: B:21:0x00a0  */
            @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void transformPage(android.view.View r9, float r10) {
                /*
                    r8 = this;
                    java.lang.String r0 = "page"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    boolean r0 = r9 instanceof android.view.ViewGroup
                    if (r0 == 0) goto L9f
                    r0 = 2131385906(0x7f0a5e32, float:1.8392255E38)
                    android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
                    if (r1 == 0) goto L9f
                    r3 = 1065353216(0x3f800000, float:1.0)
                    int r0 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
                    r7 = -1082130432(0xffffffffbf800000, float:-1.0)
                    if (r0 > 0) goto La2
                    int r0 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
                    if (r0 < 0) goto La2
                    float r6 = java.lang.Math.abs(r10)
                L22:
                    int r0 = r9.getWidth()
                    float r2 = (float) r0
                    int r0 = r1.getWidth()
                    float r0 = (float) r0
                    r5 = 1060320051(0x3f333333, float:0.7)
                    float r0 = r0 * r5
                    float r2 = r2 - r0
                    r0 = 2
                    float r0 = (float) r0
                    float r2 = r2 / r0
                    r0 = 24
                    float r1 = (float) r0
                    android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
                    android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
                    r4 = 1
                    float r0 = android.util.TypedValue.applyDimension(r4, r1, r0)
                    int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
                    float r0 = (float) r0
                    float r2 = r2 - r0
                    java.lang.Float r1 = java.lang.Float.valueOf(r2)
                    float r0 = r1.floatValue()
                    r2 = 0
                    int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                    if (r0 <= 0) goto La0
                    float r1 = r1.floatValue()
                    int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
                    if (r0 <= 0) goto La0
                    float r1 = r1 * r6
                L60:
                    int r0 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
                    if (r0 > 0) goto L66
                    r7 = 1065353216(0x3f800000, float:1.0)
                L66:
                    float r1 = r1 * r7
                    r9.setTranslationX(r1)
                    int r0 = r9.getWidth()
                    float r0 = (float) r0
                    r1 = 1073741824(0x40000000, float:2.0)
                    float r0 = r0 / r1
                    r9.setPivotX(r0)
                    int r0 = r9.getHeight()
                    float r0 = (float) r0
                    float r0 = r0 / r1
                    r9.setPivotY(r0)
                    r1 = 1050253722(0x3e99999a, float:0.3)
                    float r0 = r3 - r6
                    float r0 = r0 * r1
                    float r0 = r0 + r5
                    r9.setScaleX(r0)
                    r9.setScaleY(r0)
                    com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationScrollPresenter r0 = r8.LIZ
                    float r2 = r0.x
                    float r1 = (float) r4
                    float r1 = r1 - r2
                    float r0 = java.lang.Math.abs(r10)
                    float r0 = java.lang.Math.min(r0, r3)
                    float r3 = r3 - r0
                    float r1 = r1 * r3
                    float r2 = r2 + r1
                    r9.setAlpha(r2)
                L9f:
                    return
                La0:
                    r1 = 0
                    goto L60
                La2:
                    r6 = 1065353216(0x3f800000, float:1.0)
                    goto L22
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2135908Ig.transformPage(android.view.View, float):void");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.compilation.LACompilationBaseScrollPresenter, com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void Z(C20140813kZ c20140813kZ) throws IllegalAccessException, IllegalArgumentException {
        ListenAwemeFragmentVM listenAwemeFragmentVMU;
        MutableLiveData<Integer> mutableLiveData;
        super.Z(c20140813kZ);
        this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._3_1_res_0x7f0ac430);
        ViewPager2 viewPager2 = (ViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n34);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n38);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n37);
        if (viewPager2 != null) {
            RecyclerView recyclerViewLIZJ = C0YTW.LIZJ(viewPager2);
            if (recyclerViewLIZJ != null) {
                viewPager2.setTouchDelegate(new C836750WlK(new Rect(0, 0, viewPager2.getWidth(), viewPager2.getHeight()), recyclerViewLIZJ));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.requestLayout();
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.requestLayout();
            }
            float f = 48;
            viewPager2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            viewPager2.requestLayout();
        }
        Fragment fragment = getFragment();
        if (fragment != null && (listenAwemeFragmentVMU = U()) != null && (mutableLiveData = listenAwemeFragmentVMU.o) != null) {
            mutableLiveData.observe(fragment, (Observer) this.z.getValue());
        }
    }
}
