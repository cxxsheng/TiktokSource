package com.ss.android.ugc.aweme.homepage.tab.bottom;

import X.C039G;
import X.C0O4K;
import X.C1016303rS;
import X.C1016503rU;
import X.C2248081Cs7;
import X.C788130Up6;
import X.InterfaceC1016903rY;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Trace;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TabHost;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.HomeTopTabFragLoadDelay;
import com.ss.android.ugc.aweme.experiment.HpBottomTabChangeDelayAddListener;
import com.ss.android.ugc.aweme.experiment.HpBottomTabSwitchDispatchTabChangedBefore;
import com.ss.android.ugc.aweme.experiment.HpLoadingPlaceHolderAddText;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFTabSwitchLoadingComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class MPFTabSwitchLoadingComponent extends BaseComponent<ViewModel> implements InterfaceC1016903rY {
    public static final /* synthetic */ Collection p;
    public FragmentTabHost e;
    public FrameLayout f;
    public FrameLayout g;
    public LinearLayout h;
    public DuxImageView i;
    public DuxTextView j;
    public Integer k;
    public Integer l;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 266));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 264));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 267));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 265));

    /* renamed from: m, reason: collision with root package name */
    public final List<TabHost.OnTabChangeListener> f10372m = new ArrayList();
    public final C1016303rS n = new FragmentTabHost.OnTabSwitchInterceptListener() { // from class: X.03rS
        @Override // com.bytedance.ies.uikit.tabhost.FragmentTabHost.OnTabSwitchInterceptListener
        public final boolean dispatchTabChangedBefore() {
            Lazy lazy = HpBottomTabSwitchDispatchTabChangedBefore.LIZ;
            return ((Boolean) HpBottomTabSwitchDispatchTabChangedBefore.LIZ.getValue()).booleanValue();
        }

        @Override // com.bytedance.ies.uikit.tabhost.FragmentTabHost.OnTabSwitchInterceptListener
        public final boolean interceptLoading(String str, Fragment fragment, Fragment fragment2) {
            IHomeBottomTabAbility bottomTabAbility;
            Drawable drawable;
            Drawable drawable2;
            Integer num;
            Fragment fragment3;
            Context context;
            if (!C0M1D.LIZ(this.LIZ.getActivity()).Yk1().xO()) {
                C2207811BMi.LIZIZ.LIZLLL("MPFTabSwitchLoading", "not tab change, return false");
                return false;
            }
            final String strLIZIZ = C2208711BPu.LIZIZ(str);
            if (strLIZIZ == null || (bottomTabAbility = EzHomePage.getBottomTabAbility()) == null) {
                return false;
            }
            boolean zUx = bottomTabAbility.ux(strLIZIZ);
            boolean zLIZIZ = HomeTopTabFragLoadDelay.LIZIZ(strLIZIZ);
            C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("interceptLoading ");
            sb.append(str);
            sb.append(", ");
            sb.append(strLIZIZ);
            sb.append(", darkmode: ");
            sb.append(zUx);
            sb.append(", needInterceptLoading: ");
            sb.append(zLIZIZ);
            c2207811BMi.LIZLLL("MPFTabSwitchLoading", StringBuilderCache.release(sb));
            if (zLIZIZ) {
                MPFTabSwitchLoadingComponent mPFTabSwitchLoadingComponent = this.LIZ;
                if (mPFTabSwitchLoadingComponent.g == null && (fragment3 = mPFTabSwitchLoadingComponent.getFragment()) != null && (context = fragment3.getContext()) != null) {
                    FrameLayout frameLayout = new FrameLayout(context);
                    frameLayout.setId(R.id.kp3);
                    SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.homepage.tab.bottom.MPFTabSwitchLoadingComponent.initDefaultBgView()");
                    frameLayout.setTag("hp_mpf_background_view");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                    mPFTabSwitchLoadingComponent.g = frameLayout;
                    boolean zBooleanValue = ((Boolean) HpLoadingPlaceHolderAddText.LIZ.getValue()).booleanValue();
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 17;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
                    linearLayout.setGravity(17);
                    mPFTabSwitchLoadingComponent.h = linearLayout;
                    DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
                    float f = 48;
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    layoutParams2.gravity = 17;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams2);
                    mPFTabSwitchLoadingComponent.i = duxImageView;
                    if (zBooleanValue) {
                        DuxTextView duxTextView = new DuxTextView(context, null, 0);
                        duxTextView.setText("正在加载");
                        duxTextView.setTextSize(1, 14.0f);
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams3.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams3);
                        mPFTabSwitchLoadingComponent.j = duxTextView;
                    }
                    LinearLayout linearLayout2 = mPFTabSwitchLoadingComponent.h;
                    Intrinsics.checkNotNull(linearLayout2);
                    linearLayout2.addView(mPFTabSwitchLoadingComponent.i);
                    if (mPFTabSwitchLoadingComponent.j != null) {
                        LinearLayout linearLayout3 = mPFTabSwitchLoadingComponent.h;
                        Intrinsics.checkNotNull(linearLayout3);
                        linearLayout3.addView(mPFTabSwitchLoadingComponent.j);
                    }
                    FrameLayout frameLayout2 = mPFTabSwitchLoadingComponent.g;
                    Intrinsics.checkNotNull(frameLayout2);
                    frameLayout2.addView(mPFTabSwitchLoadingComponent.h);
                    FrameLayout frameLayout3 = mPFTabSwitchLoadingComponent.f;
                    if (frameLayout3 != null) {
                        FrameLayout frameLayout4 = mPFTabSwitchLoadingComponent.g;
                        Intrinsics.checkNotNull(frameLayout4);
                        frameLayout3.addView(frameLayout4);
                    }
                    mPFTabSwitchLoadingComponent.k = Integer.valueOf(C847820X7p.LIZJ(R.color.__res_0x7f060187, context));
                    mPFTabSwitchLoadingComponent.l = Integer.valueOf(C847820X7p.LIZ(R.color.__res_0x7f060187, context));
                }
                if (this.LIZ.g == null) {
                    return false;
                }
                Trace.beginSection("bottom tab cover show");
                FrameLayout frameLayout5 = this.LIZ.g;
                Intrinsics.checkNotNull(frameLayout5);
                frameLayout5.setVisibility(0);
                Trace.endSection();
                FrameLayout frameLayout6 = this.LIZ.g;
                Intrinsics.checkNotNull(frameLayout6);
                MPFTabSwitchLoadingComponent mPFTabSwitchLoadingComponent2 = this.LIZ;
                if (zUx) {
                    drawable = (Drawable) mPFTabSwitchLoadingComponent2.b.getValue();
                } else {
                    drawable = (Drawable) mPFTabSwitchLoadingComponent2.a.getValue();
                }
                frameLayout6.setBackground(drawable);
                DuxImageView duxImageView2 = this.LIZ.i;
                Intrinsics.checkNotNull(duxImageView2);
                MPFTabSwitchLoadingComponent mPFTabSwitchLoadingComponent3 = this.LIZ;
                if (zUx) {
                    drawable2 = (Drawable) mPFTabSwitchLoadingComponent3.d.getValue();
                } else {
                    drawable2 = (Drawable) mPFTabSwitchLoadingComponent3.c.getValue();
                }
                duxImageView2.setImageDrawable(drawable2);
                MPFTabSwitchLoadingComponent mPFTabSwitchLoadingComponent4 = this.LIZ;
                DuxTextView duxTextView2 = mPFTabSwitchLoadingComponent4.j;
                if (duxTextView2 != null) {
                    if (zUx) {
                        num = mPFTabSwitchLoadingComponent4.k;
                    } else {
                        num = mPFTabSwitchLoadingComponent4.l;
                    }
                    Intrinsics.checkNotNull(num);
                    duxTextView2.setTextColor(num.intValue());
                }
                FrameLayout frameLayout7 = this.LIZ.g;
                Intrinsics.checkNotNull(frameLayout7);
                frameLayout7.bringToFront();
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                FragmentActivity activity = this.LIZ.getActivity();
                c788130Up6.getClass();
                InterfaceC1016603rV interfaceC1016603rV = (InterfaceC1016603rV) C788130Up6.LJFF(InterfaceC1016603rV.class, activity);
                if (interfaceC1016603rV != null) {
                    interfaceC1016603rV.lK0(strLIZIZ);
                }
                final MPFTabSwitchLoadingComponent mPFTabSwitchLoadingComponent5 = this.LIZ;
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.03rT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strLIZIZ);
                        sb2.append(", hide default loading view");
                        c2207811BMi2.LIZLLL("MPFTabSwitchLoading", StringBuilderCache.release(sb2));
                        Trace.beginSection("bottom tab cover hide");
                        FrameLayout frameLayout8 = mPFTabSwitchLoadingComponent5.g;
                        if (frameLayout8 != null) {
                            frameLayout8.setVisibility(8);
                        }
                        Trace.endSection();
                    }
                });
            }
            return zLIZIZ;
        }
    };
    public final C1016503rU o = new TabHost.OnTabChangeListener() { // from class: X.03rU
        @Override // android.widget.TabHost.OnTabChangeListener
        public final void onTabChanged(String str) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.a.f10372m);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((TabHost.OnTabChangeListener) it.next()).onTabChanged(str);
            }
        }
    };

    static {
        ArrayList arrayList = new ArrayList(2);
        p = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return p;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFTabSwitchLoadingComponent";
    }

    @Override // X.InterfaceC1016903rY
    public final void Do(C2248081Cs7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.f10372m).remove(listener);
    }

    @Override // X.InterfaceC1016903rY
    public final void Qx(C2248081Cs7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((ArrayList) this.f10372m).contains(listener)) {
            return;
        }
        ((ArrayList) this.f10372m).add(listener);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        if (HpBottomTabChangeDelayAddListener.LIZ()) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC1016903rY.class, this, activity);
        }
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        FragmentTabHost fragmentTabHost;
        FragmentTabHost fragmentTabHost2;
        FragmentTabHost fragmentTabHost3;
        View view;
        super.run(i, state, bundle, c039g, z);
        FrameLayout frameLayout = null;
        if (i == 101) {
            Fragment fragment = getFragment();
            if (fragment != null && (view = fragment.getView()) != null) {
                fragmentTabHost2 = (FragmentTabHost) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qff);
            } else {
                fragmentTabHost2 = null;
            }
            this.e = fragmentTabHost2;
            if (fragmentTabHost2 != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(fragmentTabHost2, R.id.ztr);
            }
            this.f = frameLayout;
            FragmentTabHost fragmentTabHost4 = this.e;
            if (fragmentTabHost4 != null) {
                fragmentTabHost4.setTabSwitchInterceptListener(this.n);
            }
            if (HpBottomTabChangeDelayAddListener.LIZ() && (fragmentTabHost3 = this.e) != null) {
                fragmentTabHost3.setOnTabChangedListener(this.o);
                return;
            }
            return;
        }
        if (i == 102) {
            FragmentTabHost fragmentTabHost5 = this.e;
            if (fragmentTabHost5 != null) {
                fragmentTabHost5.setTabSwitchInterceptListener(null);
            }
            if (HpBottomTabChangeDelayAddListener.LIZ() && (fragmentTabHost = this.e) != null) {
                fragmentTabHost.setOnTabChangedListener(null);
            }
            ((ArrayList) this.f10372m).clear();
        }
    }
}
