package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.AbstractC1893110zFq;
import X.AbstractC2209791BTy;
import X.C039G;
import X.C0O4K;
import X.C1100704Cc;
import X.C1289380jY5;
import X.C14GN;
import X.C18DZ;
import X.C1BKF;
import X.C1BRE;
import X.C1BS2;
import X.C1BS9;
import X.C1BTA;
import X.C1BU4;
import X.C1BU5;
import X.C1BUD;
import X.C1FJ4;
import X.C2209781BTx;
import X.C2309041FJr;
import X.C2309051FJs;
import X.C2382191I7a;
import X.C2397141Ilx;
import X.C788130Up6;
import X.C854460XXd;
import X.InterfaceC1676750tcs;
import X.InterfaceC202384140t;
import X.InterfaceC205148159b;
import X.InterfaceC2206011BFk;
import X.InterfaceC2209201BRr;
import Y.AObjectS139S0300000_46;
import Y.AObjectS141S0100000_1;
import Y.AObjectS182S0100000_46;
import android.os.Bundle;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.constants.Constants;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.C2RefreshOptExp;
import com.ss.android.ugc.aweme.experiment.HpBugfixTabLoadingColdLaunchExp;
import com.ss.android.ugc.aweme.experiment.HpTabLoadingRefreshStyleExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.ui.titlebar.MainTitleBar;
import com.ss.android.ugc.aweme.homepage.ui.titlebar.MainTitleBarContainer;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.tetris.ViewBaseComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes42.dex */
public final class MFSwipeRefreshComponent extends ViewBaseComponent<ViewModel> implements InterfaceC2206011BFk {
    public static final /* synthetic */ Collection C;
    public SwipeRefreshLayout i;
    public View j;
    public MainTitleBarContainer k;
    public MainTitleBar l;

    /* renamed from: m, reason: collision with root package name */
    public DoubleColorBallAnimationView f10393m;
    public TextView n;
    public View o;
    public View p;
    public View q;
    public boolean r;
    public C1BRE s;

    /* renamed from: t, reason: collision with root package name */
    public C14GN f10394t;
    public C2209781BTx u;
    public C2382191I7a v;
    public C1BS9 w;
    public WeakReference<Fragment> x;
    public String y;
    public final int d = UnitUtils.dp2px(90.0d) + ScreenUtils.getStatusBarHeight();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(940));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 384));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 809));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 286));
    public final HashMap<String, WeakReference<AbstractC2209791BTy>> z = new HashMap<>();
    public final WeakHashMap<Fragment, WeakReference<AbstractC2209791BTy>> A = new WeakHashMap<>();
    public final HashMap<String, WeakReference<InterfaceC202384140t>> B = new HashMap<>();

    static {
        ArrayList arrayList = new ArrayList(4);
        C = arrayList;
        arrayList.add(new C0O4K(201, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, State.ON_VIEW_CREATED, false, "onViewCreate"));
        arrayList.add(new C0O4K(203, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(204, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return C1100704Cc.LIZ(super.getComponentMessages(), C);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MFSwipeRefreshComponent";
    }

    @Override // X.InterfaceC2206011BFk
    public final MainTitleBarContainer jh() {
        return this.k;
    }

    @Override // X.InterfaceC2206011BFk
    public final boolean Tn0() {
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        return C1FJ4.LIZ();
    }

    @Override // X.InterfaceC2206011BFk
    public final float s3() {
        return C1FJ4.LIZ.s3();
    }

    @Override // X.InterfaceC2206011BFk
    public final boolean T10() {
        C2397141Ilx c2397141Ilx = C2397141Ilx.LIZIZ;
        if (!c2397141Ilx.LJJIII().LJIIZILJ()) {
            InterfaceC205148159b interfaceC205148159bLJJIII = c2397141Ilx.LJJIII();
            if ((!interfaceC205148159bLJJIII.LJIILLIIL() || interfaceC205148159bLJJIII.LJIIJJI() != 0) && !(!c2397141Ilx.LJJIII().LJIILL().isEmpty())) {
                return false;
            }
        }
        return true;
    }

    @Subscribe
    public final void onSwipeRefreshInMainFragmentEvent(AbstractC1893110zFq event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SwipeRefreshLayout swipeRefreshLayout = this.i;
        if (swipeRefreshLayout != null) {
            ((C1BU4) event).accept(swipeRefreshLayout);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2206011BFk
    public final void yQ(int i) {
        Fragment fragment;
        T t2;
        C2209781BTx c2209781BTx;
        InterfaceC2209201BRr interfaceC2209201BRrUE;
        C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
        String tabId = null;
        if (iMFViewPagerAbility != null && (interfaceC2209201BRrUE = iMFViewPagerAbility.UE()) != null) {
            fragment = interfaceC2209201BRrUE.getFragment(i);
        } else {
            fragment = null;
        }
        if (HpTabLoadingRefreshStyleExperiment.LIZLLL()) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            WeakReference<Fragment> weakReference = this.x;
            if (weakReference != null) {
                t2 = weakReference.get();
            } else {
                t2 = 0;
            }
            objectRef.element = t2;
            if (t2 == 0 && ((Boolean) HpBugfixTabLoadingColdLaunchExp.LIZ.getValue()).booleanValue()) {
                ObjectExtKt.doIfNotNull(this.y, new ALambdaS908S0100000_24(objectRef, (Ref.ObjectRef<String>) 503));
                this.y = null;
            }
            T t3 = objectRef.element;
            if (t3 != 0 && Intrinsics.areEqual(fragment, t3)) {
                C1BU5.LIZIZ.LIZLLL("MFSwipeRefreshComponent", "onPageChange() abort, fragment not changed");
                return;
            }
            T t4 = objectRef.element;
            if (t4 != 0 && (c2209781BTx = this.u) != null) {
                c2209781BTx.LIZ((Fragment) t4);
            }
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                if (bottomTabAbility.Y10(false)) {
                    bottomTabAbility.p40("HOME", true);
                } else {
                    C1BU5.LIZIZ.LIZLLL("MFSwipeRefreshComponent", "isTabRefreshing() return false, don't call refreshTabEnd()");
                }
            }
        }
        if (fragment == null) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                tabId = topTabAbility.getTabId(i);
            }
            this.y = tabId;
        }
        C2209781BTx c2209781BTx2 = this.u;
        if (c2209781BTx2 != null) {
            c2209781BTx2.LIZ(fragment);
        }
        this.x = new WeakReference<>(fragment);
    }

    public final boolean LLIIIL(Fragment fragment, boolean z) {
        if (!z || !C2RefreshOptExp.LIZ() || fragment == null) {
            return false;
        }
        if ((!(fragment instanceof InterfaceC1676750tcs) && !(fragment instanceof C1BKF)) || this.v == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2206011BFk
    public final boolean lp(int i, String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
        if (iMFViewPagerAbility != null && iMFViewPagerAbility.I40() && iMFViewPagerAbility.ah1() && (1 == i || 2 == i)) {
            IMFPageAbility.Companion companion = IMFPageAbility.LLZ;
            int i2 = ((C18DZ) this.g.getValue()).a;
            companion.getClass();
            int iLIZJ = IMFPageAbility.Companion.LIZJ(i2);
            if (iLIZJ == 0) {
                C1289380jY5.LJIIJJI(0, 1, "feed", "hot");
            } else if (1 == iLIZJ) {
                C1289380jY5.LJIIJJI(0, 0, "feed", "follow");
            }
        }
        return eT(i, event, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
    @Override // X.InterfaceC2206011BFk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean eT(int r8, java.lang.String r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFSwipeRefreshComponent.eT(int, java.lang.String, boolean):boolean");
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [X.1BS9, X.1BUD] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        SwipeRefreshLayout swipeRefreshLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        MainTitleBarContainer mainTitleBarContainer;
        MainTitleBar mainTitleBar;
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Integer numValueOf;
        String str;
        MutableLiveData<SparseArray<Fragment>> mutableLiveDataBM0;
        Integer numLIZLLL;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        TextView textView2;
        super.run(i, state, bundle, c039g, z);
        if (i == 201) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreate MFSwipeRefreshComponent this: ");
            sb.append(this);
            sb.append(", fragment: ");
            sb.append(getFragment());
            ALog.d("MFSwipeRefreshComponent", StringBuilderCache.release(sb));
            EventBusWrapper.register(this);
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC2206011BFk.class, this, activity);
            return;
        }
        Integer numValueOf2 = null;
        if (i == 202) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onViewCreate, MFSwipeRefreshComponent this=");
            sb2.append(this);
            sb2.append(", fragment=");
            sb2.append(getFragment());
            ALog.i("MFSwipeRefreshComponent", StringBuilderCache.release(sb2));
            View view = ((Fragment) this.f.getValue()).getView();
            if (view != null) {
                swipeRefreshLayout = (SwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ywf);
            } else {
                swipeRefreshLayout = null;
            }
            this.i = swipeRefreshLayout;
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i1f);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (view != null) {
                mainTitleBarContainer = (MainTitleBarContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2au_res_0x7f0ab82b);
            } else {
                mainTitleBarContainer = null;
            }
            this.k = mainTitleBarContainer;
            if (view != null) {
                mainTitleBar = (MainTitleBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.etj);
            } else {
                mainTitleBar = null;
            }
            this.l = mainTitleBar;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0qb_res_0x7f0aadf7);
                doubleColorBallAnimationView = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pxs);
            } else {
                doubleColorBallAnimationView = null;
            }
            this.f10393m = doubleColorBallAnimationView;
            View view2 = this.j;
            if (view2 != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._22b_res_0x7f0abc83);
            } else {
                textView = null;
            }
            this.n = textView;
            C1FJ4 c1fj4 = C1FJ4.LIZ;
            if (C1FJ4.LIZ() && (textView2 = this.n) != null) {
                textView2.setTextSize(1, c1fj4.s3() * 16.0f);
            }
            MainTitleBar mainTitleBar2 = this.l;
            if (mainTitleBar2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainTitleBar2, R.id._0y6_res_0x7f0aaf6e);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            }
            this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            MainTitleBar mainTitleBar3 = this.l;
            if (mainTitleBar3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainTitleBar3, R.id._00d_res_0x7f0aafa1);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
            }
            this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            MainTitleBar mainTitleBar4 = this.l;
            if (mainTitleBar4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mainTitleBar4, R.id._008_res_0x7f0aafc0);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
            }
            this.q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            C2309051FJs c2309051FJsLIZJ = C2309041FJr.LIZJ();
            if (Intrinsics.areEqual(c2309051FJsLIZJ.LIZ(), Boolean.TRUE) && (numLIZLLL = c2309051FJsLIZJ.LIZLLL()) != null && numLIZLLL.intValue() > 0) {
                DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.f10393m;
                if (doubleColorBallAnimationView2 != null) {
                    layoutParams = doubleColorBallAnimationView2.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                } else {
                    marginLayoutParams = null;
                }
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, numLIZLLL.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (marginLayoutParams != null) {
                    marginLayoutParams.setMarginEnd(iRoundToInt);
                    marginLayoutParams.rightMargin = iRoundToInt;
                }
                DoubleColorBallAnimationView doubleColorBallAnimationView3 = this.f10393m;
                if (doubleColorBallAnimationView3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(doubleColorBallAnimationView3, marginLayoutParams);
                }
            }
            SwipeRefreshLayout swipeRefreshLayout2 = this.i;
            if (swipeRefreshLayout2 != null) {
                swipeRefreshLayout2.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.1BU3
                    @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                    public final void onRefresh() {
                        this.a.lp(7, "");
                    }
                });
            }
            SwipeRefreshLayout swipeRefreshLayout3 = this.i;
            if (swipeRefreshLayout3 != null) {
                swipeRefreshLayout3.setEnabled(false);
            }
            SwipeRefreshLayout swipeRefreshLayout4 = this.i;
            if (swipeRefreshLayout4 != null) {
                int i2 = this.d;
                int i3 = Constants.LIZ + i2;
                swipeRefreshLayout4.s = false;
                swipeRefreshLayout4.y = i2;
                swipeRefreshLayout4.z = i3;
                swipeRefreshLayout4.I = true;
                swipeRefreshLayout4.LJFF();
                swipeRefreshLayout4.c = false;
            }
            View view3 = this.o;
            if (view3 != null) {
                numValueOf = Integer.valueOf(view3.getVisibility());
            } else {
                numValueOf = null;
            }
            View view4 = this.p;
            if (view4 != null) {
                numValueOf2 = Integer.valueOf(view4.getVisibility());
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("sideIcon: ");
            String str2 = "T";
            if (this.o == null) {
                str = "T";
            } else {
                str = "F";
            }
            sb3.append(str);
            sb3.append("sideIcon2");
            if (this.p != null) {
                str2 = "F";
            }
            sb3.append(str2);
            sb3.append(" icon visible: ");
            sb3.append(numValueOf);
            sb3.append(" compliance_ic_system_time visible: ");
            sb3.append(numValueOf2);
            CrashlyticsWrapper.log(4, "MainLoadingAnimation", StringBuilderCache.release(sb3));
            if (HpTabLoadingRefreshStyleExperiment.LIZLLL()) {
                this.s = new C1BRE(getActivity());
                ?? r3 = new C1BUD() { // from class: X.1BS9
                    @Override // X.C1BUD
                    public final void LIZ(String str3, boolean z2) {
                        Object tag;
                        super.LIZ(str3, z2);
                        C788130Up6 c788130Up62 = C788130Up6.LIZ;
                        FragmentActivity activity2 = this.LJFF.getActivity();
                        c788130Up62.getClass();
                        InterfaceC2208901BQn interfaceC2208901BQn = (InterfaceC2208901BQn) C788130Up6.LJFF(InterfaceC2208901BQn.class, activity2);
                        if (interfaceC2208901BQn != null) {
                            interfaceC2208901BQn.hq0(this.LJFF.s, str3, false);
                        }
                        C1BRE c1bre = this.LJFF.s;
                        if (c1bre != null) {
                            tag = c1bre.getTag();
                        } else {
                            tag = null;
                        }
                        if (Intrinsics.areEqual(tag, str3)) {
                            if (interfaceC2208901BQn != null) {
                                interfaceC2208901BQn.vr0(true);
                            }
                            C1BRE c1bre2 = this.LJFF.s;
                            if (c1bre2 != null) {
                                c1bre2.a.stopAnimate();
                            }
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:33:0x0079  */
                    @Override // X.C1BUD
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZIZ(java.lang.String r6, boolean r7) {
                        /*
                            r5 = this;
                            super.LIZIZ(r6, r7)
                            X.0Up6 r2 = X.C788130Up6.LIZ
                            java.lang.Class<X.1BQn> r1 = X.InterfaceC2208901BQn.class
                            com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFSwipeRefreshComponent r0 = r5.LJFF
                            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
                            r2.getClass()
                            com.ss.android.ugc.aweme.ability.interf.IAbility r3 = X.C788130Up6.LJFF(r1, r0)
                            X.1BQn r3 = (X.InterfaceC2208901BQn) r3
                            com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFSwipeRefreshComponent r0 = r5.LJFF
                            X.1BRE r0 = r0.s
                            r4 = 0
                            if (r0 == 0) goto L7c
                            java.lang.Object r0 = r0.getTag()
                        L21:
                            r2 = 0
                            if (r0 == 0) goto L79
                            com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFSwipeRefreshComponent r0 = r5.LJFF
                            X.1BRE r0 = r0.s
                            if (r0 == 0) goto L77
                            java.lang.Object r0 = r0.getTag()
                        L2e:
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
                            if (r0 != 0) goto L79
                            com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFSwipeRefreshComponent r0 = r5.LJFF
                            X.1BRE r0 = r0.s
                            if (r0 == 0) goto L75
                            java.lang.Object r1 = r0.getTag()
                        L3e:
                            boolean r0 = r1 instanceof java.lang.String
                            if (r0 == 0) goto L45
                            r4 = r1
                            java.lang.String r4 = (java.lang.String) r4
                        L45:
                            if (r3 == 0) goto L51
                            com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFSwipeRefreshComponent r0 = r5.LJFF
                            X.1BRE r0 = r0.s
                            r3.hq0(r0, r4, r2)
                        L4e:
                            r3.vr0(r2)
                        L51:
                            r2 = 1
                            if (r3 == 0) goto L5b
                            com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFSwipeRefreshComponent r0 = r5.LJFF
                            X.1BRE r0 = r0.s
                            r3.hq0(r0, r6, r2)
                        L5b:
                            com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFSwipeRefreshComponent r0 = r5.LJFF
                            X.1BRE r0 = r0.s
                            if (r0 == 0) goto L64
                            r0.setTag(r6)
                        L64:
                            com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFSwipeRefreshComponent r0 = r5.LJFF
                            X.1BRE r1 = r0.s
                            if (r1 == 0) goto L74
                            com.bytedance.dux.drawable.DoubleColorBallAnimationView r0 = r1.a
                            r0.setCycleBias(r2)
                            com.bytedance.dux.drawable.DoubleColorBallAnimationView r0 = r1.a
                            r0.startAnimate()
                        L74:
                            return
                        L75:
                            r1 = r4
                            goto L3e
                        L77:
                            r0 = r4
                            goto L2e
                        L79:
                            if (r3 == 0) goto L51
                            goto L4e
                        L7c:
                            r0 = r4
                            goto L21
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1BS9.LIZIZ(java.lang.String, boolean):void");
                    }
                };
                this.w = r3;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("TabLoading-");
                sb4.append("Swipe");
                r3.LJ = StringBuilderCache.release(sb4);
            }
            C2209781BTx c2209781BTx = new C2209781BTx(this.f10393m, this.n, this.o, this.p, this.l, numValueOf, numValueOf2);
            this.u = c2209781BTx;
            WeakHashMap<Fragment, WeakReference<AbstractC2209791BTy>> helper = this.A;
            Intrinsics.checkNotNullParameter(helper, "helper");
            c2209781BTx.LJIIIIZZ = helper;
            C1BS2 iMFViewPagerAbility = EzHomePage.INSTANCE.getIMFViewPagerAbility();
            if (iMFViewPagerAbility != null && (mutableLiveDataBM0 = iMFViewPagerAbility.BM0()) != null) {
                mutableLiveDataBM0.observe(getActivity(), new AObjectS139S0300000_46(this, numValueOf2, numValueOf, 4));
            }
            C854460XXd.LIZIZ.LJII(getActivity(), new AObjectS182S0100000_46(this, 148));
            if (C2RefreshOptExp.LIZ()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((Fragment) this.f.getValue()).requireView(), R.id.pp9);
                getActivity();
                this.v = new C2382191I7a(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
            }
            C1BTA.LIZIZ.LJJ(getActivity(), new AObjectS141S0100000_1(this, 46));
            return;
        }
        if (i == 203) {
            this.f10394t = null;
            C2209781BTx c2209781BTx2 = this.u;
            if (c2209781BTx2 != null) {
                c2209781BTx2.LJII.clear();
            }
            this.z.clear();
            this.A.clear();
            this.u = null;
            this.v = null;
            this.x = null;
            C1BS9 c1bs9 = this.w;
            if (c1bs9 != null) {
                c1bs9.LIZLLL = true;
            }
            Set<Map.Entry<String, WeakReference<InterfaceC202384140t>>> setEntrySet = this.B.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                InterfaceC202384140t interfaceC202384140t = (InterfaceC202384140t) ((Reference) ((Map.Entry) it.next()).getValue()).get();
                if (interfaceC202384140t != null) {
                    interfaceC202384140t.Pf(null);
                }
            }
            this.B.clear();
            return;
        }
        if (i == 204) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("onDestroy: ");
            sb5.append(this);
            sb5.append(", fragment: ");
            sb5.append(getFragment());
            ALog.d("MFSwipeRefreshComponent", StringBuilderCache.release(sb5));
            EventBusWrapper.unregister(this);
        }
    }
}
