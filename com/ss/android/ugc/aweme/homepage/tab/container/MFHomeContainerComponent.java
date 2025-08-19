package com.ss.android.ugc.aweme.homepage.tab.container;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0O4K;
import X.C1014403r9;
import X.C1100704Cc;
import X.C1BNP;
import X.C1BRK;
import X.C565630M0g;
import X.C788130Up6;
import X.C847820X7p;
import X.InterfaceC1015203rH;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Trace;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.experiment.HpLoadingPlaceHolderAddText;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.ui.titlebar.MainTitleBar;
import com.ss.android.ugc.aweme.homepage.ui.titlebar.MainTitleBarContainer;
import com.ss.android.ugc.aweme.homepage.ui.view.MainFlippableViewPager;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.ViewBaseComponent;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class MFHomeContainerComponent extends ViewBaseComponent<ViewModel> implements C1BRK, InterfaceC1015203rH {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ Collection f10376t;
    public MainTitleBar d;
    public MainTitleBarContainer e;
    public FrameLayout f;
    public DuxImageView g;
    public DuxTextView h;
    public MainFlippableViewPager i;
    public Drawable j;
    public C1014403r9 o;
    public AbstractC21647719h2 p;
    public AnimatorSet r;
    public AnimatorSet s;
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 271));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 269));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10377m = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 272));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 270));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS832S0100000_1(this, 273));

    static {
        ArrayList arrayList = new ArrayList(9);
        f10376t = arrayList;
        arrayList.add(new C0O4K(201, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, State.ON_CREATE_VIEW, false, "onCreateView"));
        arrayList.add(new C0O4K(203, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(204, 0, State.ON_START, false, "onStart"));
        arrayList.add(new C0O4K(205, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(206, 0, State.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(207, 0, State.ON_STOP, false, "onStop"));
        arrayList.add(new C0O4K(208, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(209, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return C1100704Cc.LIZ(super.getComponentMessages(), f10376t);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFHomeContainerComponent";
    }

    @Override // X.InterfaceC1015203rH
    public final MainTitleBar LJJIIJ() {
        return this.d;
    }

    @Override // X.C1BRK
    public final MainTitleBarContainer he1() {
        return this.e;
    }

    @Override // X.C1BRK
    public final boolean up0() {
        FrameLayout frameLayout = this.f;
        if (frameLayout == null) {
            return false;
        }
        Intrinsics.checkNotNull(frameLayout);
        if (!frameLayout.isAttachedToWindow()) {
            return false;
        }
        FrameLayout frameLayout2 = this.f;
        Intrinsics.checkNotNull(frameLayout2);
        if (frameLayout2.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.C1BRK
    public final void ca0() {
        Fragment fragment;
        MainFlippableViewPager mainFlippableViewPager;
        if (this.f != null && (fragment = getFragment()) != null && fragment.getContext() != null) {
            Trace.beginSection("top tab cover hide");
            Drawable drawable = this.j;
            if (drawable != null && (mainFlippableViewPager = this.i) != null) {
                mainFlippableViewPager.setBackground(drawable);
            }
            FrameLayout frameLayout = this.f;
            if (frameLayout != null) {
                frameLayout.setVisibility(4);
            }
            Trace.endSection();
        }
    }

    @Override // X.C1BRK
    public final int Cn(C1014403r9 task) {
        boolean z;
        Intrinsics.checkNotNullParameter(task, "task");
        if (this.o != null) {
            return -1;
        }
        this.o = task;
        C1BNP c1bnp = C1BNP.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("submitTask: ");
        sb.append(task.LIZ);
        sb.append(", ");
        boolean z2 = true;
        if (task.LIZJ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", ");
        if (task.LIZLLL == null) {
            z2 = false;
        }
        sb.append(z2);
        c1bnp.LIZLLL("MFHomepageContainer", StringBuilderCache.release(sb));
        LLIIIL(task, false);
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(C1BRK.class, this, activity);
        C1BNP c1bnp = C1BNP.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init.IHomepageContainerAbility: ");
        sb.append(C788130Up6.LJFF(C1BRK.class, getActivity()));
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c1bnp.getClass();
            PLog.LJFF("MFHomepageContainer", strRelease);
        }
    }

    @Override // X.C1BRK
    public final void MD(int i) {
        Context context;
        Drawable background;
        int iLIZ;
        Drawable drawable;
        Drawable drawable2;
        Fragment fragment;
        Context context2;
        View view;
        ViewGroup viewGroup;
        Fragment fragment2 = getFragment();
        if (fragment2 != null && (context = fragment2.getContext()) != null) {
            MainFlippableViewPager mainFlippableViewPager = this.i;
            if (mainFlippableViewPager != null) {
                background = mainFlippableViewPager.getBackground();
            } else {
                background = null;
            }
            this.j = background;
            Trace.beginSection("top tab cover show");
            boolean zBooleanValue = ((Boolean) HpLoadingPlaceHolderAddText.LIZ.getValue()).booleanValue();
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                boolean zIsBottomDarkMode = topTabAbility.isBottomDarkMode(i);
                if (this.f == null && (fragment = getFragment()) != null && (context2 = fragment.getContext()) != null) {
                    FrameLayout frameLayout = new FrameLayout(context2);
                    frameLayout.setId(R.id.kp2);
                    SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.homepage.tab.container.MFHomeContainerComponent.switchMFBg()");
                    frameLayout.setTag("hp_mf_background_view");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                    this.f = frameLayout;
                    DuxImageView duxImageView = new DuxImageView(context2, null, 6, 0);
                    float f = 48;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                    this.g = duxImageView;
                    if (zBooleanValue) {
                        DuxTextView duxTextView = new DuxTextView(context2, null, 0);
                        duxTextView.setText("正在加载");
                        duxTextView.setTextSize(1, 14.0f);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
                        this.h = duxTextView;
                    }
                    LinearLayout linearLayout = new LinearLayout(context2);
                    linearLayout.setOrientation(1);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 17;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
                    linearLayout.setGravity(17);
                    linearLayout.addView(this.g);
                    DuxTextView duxTextView2 = this.h;
                    if (duxTextView2 != null) {
                        linearLayout.addView(duxTextView2);
                    }
                    FrameLayout frameLayout2 = this.f;
                    if (frameLayout2 != null) {
                        frameLayout2.addView(linearLayout);
                        Fragment fragment3 = getFragment();
                        if (fragment3 != null && (view = fragment3.getView()) != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ixq)) != null) {
                            viewGroup.addView(frameLayout2, 0);
                        }
                    }
                }
                FrameLayout frameLayout3 = this.f;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(0);
                    MainFlippableViewPager mainFlippableViewPager2 = this.i;
                    if (mainFlippableViewPager2 != null) {
                        mainFlippableViewPager2.setBackground(null);
                    }
                    if (zIsBottomDarkMode) {
                        drawable = (Drawable) this.l.getValue();
                    } else {
                        drawable = (Drawable) this.k.getValue();
                    }
                    frameLayout3.setBackground(drawable);
                    DuxImageView duxImageView2 = this.g;
                    if (duxImageView2 != null) {
                        if (zIsBottomDarkMode) {
                            drawable2 = (Drawable) this.n.getValue();
                        } else {
                            drawable2 = (Drawable) this.f10377m.getValue();
                        }
                        duxImageView2.setImageDrawable(drawable2);
                    }
                }
                DuxTextView duxTextView3 = this.h;
                if (duxTextView3 != null) {
                    duxTextView3.setVisibility(0);
                    if (zIsBottomDarkMode) {
                        iLIZ = C847820X7p.LIZJ(R.color.__res_0x7f060187, context);
                    } else {
                        iLIZ = C847820X7p.LIZ(R.color.__res_0x7f060187, context);
                    }
                    duxTextView3.setTextColor(iLIZ);
                }
            }
            Trace.endSection();
        }
    }

    @Override // X.C1BRK
    public final int YC0(String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        C1BNP c1bnp = C1BNP.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("submitTask: ");
        sb.append(tag);
        sb.append(", ");
        sb.append(str);
        c1bnp.LIZLLL("MFHomepageContainer", StringBuilderCache.release(sb));
        C1014403r9 c1014403r9 = this.o;
        if (c1014403r9 == null || !Intrinsics.areEqual(tag, c1014403r9.LIZ)) {
            return -1;
        }
        LLIIIL(c1014403r9, true);
        this.o = null;
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIIIL(final X.C1014403r9 r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 1116
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.container.MFHomeContainerComponent.LLIIIL(X.03r9, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        MainTitleBar mainTitleBar;
        MainTitleBarContainer mainTitleBarContainer;
        View view;
        View view2;
        View view3;
        super.run(i, state, bundle, c039g, z);
        if (i == 201 || i == 202) {
            return;
        }
        MainFlippableViewPager mainFlippableViewPager = null;
        if (i == 203) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity = getActivity();
            c565630M0g.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
            this.p = abstractC21647719h2LIZ;
            if (abstractC21647719h2LIZ != null) {
                abstractC21647719h2LIZ.Cl1(getActivity(), (Observer) this.q.getValue());
            }
            C1BNP.LIZIZ.LIZLLL("MFHomepageContainer", "onViewCreate");
            Fragment fragment = getFragment();
            if (fragment != null && (view3 = fragment.getView()) != null) {
                mainTitleBar = (MainTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.etj);
            } else {
                mainTitleBar = null;
            }
            this.d = mainTitleBar;
            Fragment fragment2 = getFragment();
            if (fragment2 != null && (view2 = fragment2.getView()) != null) {
                mainTitleBarContainer = (MainTitleBarContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._2au_res_0x7f0ab82b);
            } else {
                mainTitleBarContainer = null;
            }
            this.e = mainTitleBarContainer;
            Fragment fragment3 = getFragment();
            if (fragment3 != null && (view = fragment3.getView()) != null) {
                mainFlippableViewPager = (MainFlippableViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.viewpager);
            }
            this.i = mainFlippableViewPager;
            return;
        }
        if (i == 204) {
            C1BNP.LIZIZ.LIZLLL("MFHomepageContainer", "onStart");
            C1014403r9 c1014403r9 = this.o;
            if (c1014403r9 != null && Intrinsics.areEqual(c1014403r9.LIZIZ, Boolean.TRUE)) {
                YC0(c1014403r9.LIZ, "auto_resume_on_page_start");
                return;
            }
            return;
        }
        if (i == 205) {
            C1BNP.LIZIZ.LIZLLL("MFHomepageContainer", "onResume");
            C1014403r9 c1014403r92 = this.o;
            if (c1014403r92 != null && Intrinsics.areEqual(c1014403r92.LIZIZ, Boolean.TRUE)) {
                YC0(c1014403r92.LIZ, "auto_resume_on_page_resume");
                return;
            }
            return;
        }
        if (i == 206) {
            C1BNP.LIZIZ.LIZLLL("MFHomepageContainer", "onPause");
            return;
        }
        if (i == 207) {
            C1BNP.LIZIZ.LIZLLL("MFHomepageContainer", "onStop");
            return;
        }
        if (i == 208) {
            C1BNP.LIZIZ.LIZLLL("MFHomepageContainer", "onDestroyView");
            AbstractC21647719h2 abstractC21647719h2 = this.p;
            if (abstractC21647719h2 != null) {
                abstractC21647719h2.Fl1((Observer) this.q.getValue());
            }
            C1014403r9 c1014403r93 = this.o;
            if (c1014403r93 != null) {
                YC0(c1014403r93.LIZ, null);
            }
            this.o = null;
            this.d = null;
            this.i = null;
            this.j = null;
            this.f = null;
            this.g = null;
            this.h = null;
            return;
        }
        if (i == 209) {
            C1BNP.LIZIZ.LIZLLL("MFHomepageContainer", "onDestroy");
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(C1BRK.class, this);
        }
    }
}
