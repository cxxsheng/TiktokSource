package com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view;

import X.C0XZ2;
import X.C109X;
import X.C1681970tlI;
import X.C1899850zQi;
import X.C20317114Va;
import X.C21649019hF;
import X.C21649319hI;
import X.C21649419hJ;
import X.C2249351CuA;
import X.C2265891Dfk;
import X.C2265911Dfm;
import X.C2265941Dfp;
import X.C2266051Dg0;
import X.C2266081Dg3;
import X.C2266231DgI;
import X.InterfaceC19384410lr;
import X.InterfaceC2265901Dfl;
import X.InterfaceC2266021Dfx;
import X.InterfaceC2266061Dg1;
import X.InterfaceC2266101Dg5;
import X.InterfaceC2385491IJs;
import X.RunnableC1068820doL;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.homepage.caption.CaptionBusiness;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.model.PadMultiScreenState;
import com.ss.android.ugc.aweme.pad_impl.experiment.MultiScreenUIComOptExperiment;
import com.ss.android.ugc.aweme.pad_impl.fold.utils.FoldUtils;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.MultiScreenHelperManager;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.MultiScreenTabHelper;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.MultiScreenContainerRefactorFragment;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.comment.CommentContainerCallback;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.experiment.ProfileSplitVisibleFix;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.split_config.UserProfileContainerCallback;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class MultiScreenContainerRefactorFragment extends AbsFragment implements InterfaceC2265901Dfl {
    public InterfaceC2266021Dfx c;
    public InterfaceC2266061Dg1 d;
    public InterfaceC2266061Dg1 e;
    public MultiScreenHelperManager f;
    public String j;
    public int k;
    public Boolean r;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 378));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 433));
    public final List<Function0<Unit>> l = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11506m = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 377));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 376));
    public final HashMap<String, InterfaceC2266061Dg1> o = new HashMap<>();
    public final C1899850zQi<String, InterfaceC2266061Dg1> p = new C1899850zQi<>();
    public final boolean q = StringsKt__StringsJVMKt.equals(Build.BRAND, "xiaomi", true);

    @Override // X.InterfaceC2265901Dfl
    public final void MS() {
    }

    @Override // X.InterfaceC2265901Dfl
    public final void Rd() {
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/pad_impl/multi_screen/multi_screen/base/view/MultiScreenContainerRefactorFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MultiScreenContainerRefactorFragment";
    }

    @Override // X.InterfaceC2265901Dfl
    public final boolean Uf() {
        InterfaceC2266061Dg1 interfaceC2266061Dg1 = this.d;
        if (interfaceC2266061Dg1 != null) {
            interfaceC2266061Dg1.e0();
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC2265901Dfl
    public final Fragment X() {
        InterfaceC2266061Dg1 interfaceC2266061Dg1 = this.d;
        if (interfaceC2266061Dg1 != null) {
            return interfaceC2266061Dg1.X();
        }
        return null;
    }

    @Override // X.InterfaceC2265901Dfl
    public final boolean XJ() {
        InterfaceC2266061Dg1 interfaceC2266061Dg1 = this.d;
        if (interfaceC2266061Dg1 != null) {
            return interfaceC2266061Dg1.j0();
        }
        return false;
    }

    @Override // X.InterfaceC2265901Dfl
    public final MutableLiveData<Boolean> mr() {
        InterfaceC2266021Dfx interfaceC2266021Dfx = this.c;
        if (interfaceC2266021Dfx != null) {
            return interfaceC2266021Dfx.getVideoCancelScalingLiveData();
        }
        return null;
    }

    @Override // X.InterfaceC2265901Dfl
    public final String pO() {
        InterfaceC2266061Dg1 interfaceC2266061Dg1 = this.d;
        if (interfaceC2266061Dg1 != null) {
            return interfaceC2266061Dg1.p0();
        }
        return null;
    }

    @Override // X.InterfaceC2265901Dfl
    public final MutableLiveData<Integer> tI() {
        InterfaceC2266021Dfx interfaceC2266021Dfx = this.c;
        if (interfaceC2266021Dfx != null) {
            return interfaceC2266021Dfx.getDrawerOrientationLiveData();
        }
        return null;
    }

    @Override // X.InterfaceC2265901Dfl
    public final MutableLiveData<C0XZ2> uL() {
        InterfaceC2266021Dfx interfaceC2266021Dfx = this.c;
        if (interfaceC2266021Dfx != null) {
            return interfaceC2266021Dfx.getMultiScreenSizeLiveData();
        }
        return null;
    }

    public final InterfaceC2266061Dg1 wV() {
        return (InterfaceC2266061Dg1) this.p.LIZIZ(this.d);
    }

    public final C2265891Dfk xV() {
        return (C2265891Dfk) this.f11506m.getValue();
    }

    public final boolean AV() {
        InterfaceC2266021Dfx interfaceC2266021Dfx = this.c;
        if (interfaceC2266021Dfx != null && interfaceC2266021Dfx.getOpenState() == 1) {
            return true;
        }
        InterfaceC2266021Dfx interfaceC2266021Dfx2 = this.c;
        if (interfaceC2266021Dfx2 != null && interfaceC2266021Dfx2.getOpenState() == 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2265901Dfl
    public final boolean LLLLJ() {
        InterfaceC2266021Dfx interfaceC2266021Dfx;
        InterfaceC2266021Dfx interfaceC2266021Dfx2 = this.c;
        if (interfaceC2266021Dfx2 != null && interfaceC2266021Dfx2.getOpenState() == 1 && (interfaceC2266021Dfx = this.c) != null && interfaceC2266021Dfx.LLLLJ()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        MultiScreenHelperManager multiScreenHelperManager = this.f;
        if (multiScreenHelperManager != null) {
            Iterator it = ((ArrayList) multiScreenHelperManager.LJFF).iterator();
            while (it.hasNext()) {
                ((InterfaceC2266101Dg5) it.next()).onDestory();
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        MultiScreenHelperManager multiScreenHelperManager = this.f;
        if (multiScreenHelperManager != null) {
            Iterator it = ((ArrayList) multiScreenHelperManager.LJFF).iterator();
            while (it.hasNext()) {
                ((InterfaceC2266101Dg5) it.next()).onDestroyView();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        this.d = null;
        this.o.clear();
        C1899850zQi<String, InterfaceC2266061Dg1> c1899850zQi = this.p;
        ((ArrayList) c1899850zQi.LIZ).clear();
        c1899850zQi.LIZIZ.clear();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        MultiScreenHelperManager multiScreenHelperManager = this.f;
        if (multiScreenHelperManager != null) {
            Iterator it = ((ArrayList) multiScreenHelperManager.LJFF).iterator();
            while (it.hasNext()) {
                ((InterfaceC2266101Dg5) it.next()).onPause();
            }
        }
    }

    @Override // X.InterfaceC2265901Dfl
    public final void LJJLIIIJ() {
        Boolean boolValueOf;
        Fragment fragmentX;
        InterfaceC2266021Dfx interfaceC2266021Dfx = this.c;
        if (interfaceC2266021Dfx != null) {
            boolValueOf = Boolean.valueOf(interfaceC2266021Dfx.LJJLIIIJ());
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            C2265941Dfp.LIZJ("click_full_screen");
            FragmentActivity activity = getActivity();
            InterfaceC2266061Dg1 interfaceC2266061Dg1 = this.d;
            InterfaceC2266021Dfx interfaceC2266021Dfx2 = this.c;
            if (interfaceC2266061Dg1 != null) {
                fragmentX = interfaceC2266061Dg1.X();
            } else {
                fragmentX = null;
            }
            C21649319hI.LIZ(activity, fragmentX, interfaceC2266021Dfx2, null);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C2265911Dfm c2265911Dfm = (C2265911Dfm) this.g.getValue();
        if (c2265911Dfm != null) {
            c2265911Dfm.onActivityResume();
        }
        MultiScreenHelperManager multiScreenHelperManager = this.f;
        if (multiScreenHelperManager != null) {
            Iterator it = ((ArrayList) multiScreenHelperManager.LJFF).iterator();
            while (it.hasNext()) {
                ((InterfaceC2266101Dg5) it.next()).onResume();
            }
        }
    }

    @Override // X.InterfaceC2265901Dfl
    public final boolean zL() {
        InterfaceC2266061Dg1 interfaceC2266061Dg1 = this.d;
        if (interfaceC2266061Dg1 == null || !interfaceC2266061Dg1.m0()) {
            return false;
        }
        InterfaceC2266061Dg1 interfaceC2266061Dg1WV = wV();
        InterfaceC2266061Dg1 interfaceC2266061Dg12 = (InterfaceC2266061Dg1) this.p.LIZIZ(this.d);
        while (true) {
            if (interfaceC2266061Dg12 != null) {
                if (interfaceC2266061Dg12.n0()) {
                    interfaceC2266061Dg1WV = interfaceC2266061Dg12;
                    break;
                }
                interfaceC2266061Dg12 = (InterfaceC2266061Dg1) this.p.LIZIZ(interfaceC2266061Dg12);
            } else if (interfaceC2266061Dg1WV == null) {
                return false;
            }
        }
        if (interfaceC2266061Dg1WV.n0()) {
            return true;
        }
        return false;
    }

    public final void CV() {
        String strP0;
        Fragment fragment;
        InterfaceC2266061Dg1 interfaceC2266061Dg1 = this.d;
        if (interfaceC2266061Dg1 != null && (fragment = interfaceC2266061Dg1.getFragment()) != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        MultiScreenHelperManager multiScreenHelperManager = this.f;
        if (multiScreenHelperManager != null) {
            InterfaceC2266061Dg1 interfaceC2266061Dg12 = this.d;
            if (interfaceC2266061Dg12 == null || (strP0 = interfaceC2266061Dg12.p0()) == null) {
                strP0 = "default";
            }
            List<InterfaceC2266101Dg5> list = multiScreenHelperManager.LJFF;
            if (list != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    ((InterfaceC2266101Dg5) it.next()).LJFF(strP0);
                }
            }
        }
        InterfaceC2266061Dg1 interfaceC2266061Dg13 = this.d;
        if (interfaceC2266061Dg13 != null) {
            interfaceC2266061Dg13.setFragment(null);
        }
    }

    @Override // X.InterfaceC2265901Dfl
    public final void bU() {
        InterfaceC2266021Dfx interfaceC2266021Dfx;
        View realView;
        CommentContainerCallback commentContainerCallback;
        RunnableC1068820doL runnableC1068820doL;
        List<InterfaceC2266101Dg5> list;
        View realView2;
        InterfaceC2266021Dfx interfaceC2266021Dfx2 = this.c;
        if ((interfaceC2266021Dfx2 == null || (realView2 = interfaceC2266021Dfx2.getRealView()) == null || realView2.getVisibility() != 0) && (interfaceC2266021Dfx = this.c) != null && (realView = interfaceC2266021Dfx.getRealView()) != null) {
            ViewExtensionsKt.LJIIIIZZ(realView);
        }
        MultiScreenHelperManager multiScreenHelperManager = this.f;
        if (multiScreenHelperManager != null && (list = multiScreenHelperManager.LJFF) != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((InterfaceC2266101Dg5) it.next()).LJ();
            }
        }
        InterfaceC2266061Dg1 interfaceC2266061Dg1 = this.d;
        if ((interfaceC2266061Dg1 instanceof C21649019hF) || (interfaceC2266061Dg1 instanceof UserProfileContainerCallback) || (interfaceC2266061Dg1 instanceof C21649419hJ)) {
            CommentService.LIZ.getClass();
            if (CommentServiceImpl.LLLL().LLJZ(getActivity())) {
                CommentServiceImpl.LLLL().LJIIJJI(getActivity());
            }
        }
        InterfaceC2266021Dfx interfaceC2266021Dfx3 = this.c;
        if (interfaceC2266021Dfx3 != null) {
            interfaceC2266021Dfx3.LLLLLLJ();
        }
        if (this.d instanceof CommentContainerCallback) {
            C2266231DgI.LIZ = System.currentTimeMillis();
            InterfaceC2266061Dg1 interfaceC2266061Dg12 = this.d;
            if ((interfaceC2266061Dg12 instanceof CommentContainerCallback) && (commentContainerCallback = (CommentContainerCallback) interfaceC2266061Dg12) != null && (runnableC1068820doL = commentContainerCallback.LJIILIIL) != null) {
                QmiHandler.removeCallbacks2(CommentContainerCallback.LJIILLIIL, runnableC1068820doL);
            }
        }
    }

    public final boolean vV() {
        InterfaceC2266021Dfx interfaceC2266021Dfx;
        MutableLiveData<Integer> drawerWidthLiveData;
        Fragment fragmentX;
        Fragment fragmentX2;
        InterfaceC2266021Dfx interfaceC2266021Dfx2;
        InterfaceC2266061Dg1 interfaceC2266061Dg1WV = wV();
        InterfaceC2266061Dg1 interfaceC2266061Dg1 = this.d;
        boolean zA0 = false;
        if (interfaceC2266061Dg1 != null && interfaceC2266061Dg1.m0()) {
            String strP0 = null;
            if (1 != 0) {
                while (true) {
                    if (interfaceC2266061Dg1WV == null) {
                        break;
                    }
                    if (interfaceC2266061Dg1WV.n0()) {
                        if (interfaceC2266061Dg1WV.n0() && (interfaceC2266021Dfx = this.c) != null && (drawerWidthLiveData = interfaceC2266021Dfx.getDrawerWidthLiveData()) != null) {
                            Integer value = drawerWidthLiveData.getValue();
                            int iLIZIZ = C2249351CuA.LIZIZ(null);
                            if (value != null && value.intValue() == iLIZIZ) {
                                if (interfaceC2266061Dg1WV != null) {
                                    fragmentX = interfaceC2266061Dg1WV.X();
                                } else {
                                    fragmentX = null;
                                }
                                HV(fragmentX);
                                FragmentActivity activity = getActivity();
                                InterfaceC2266061Dg1 interfaceC2266061Dg12 = this.d;
                                InterfaceC2266021Dfx interfaceC2266021Dfx3 = this.c;
                                if (interfaceC2266061Dg12 != null) {
                                    fragmentX2 = interfaceC2266061Dg12.X();
                                } else {
                                    fragmentX2 = null;
                                }
                                C21649319hI.LIZ(activity, fragmentX2, interfaceC2266021Dfx3, null);
                                CV();
                                C1899850zQi<String, InterfaceC2266061Dg1> c1899850zQi = this.p;
                                InterfaceC2266061Dg1 interfaceC2266061Dg13 = this.d;
                                if (interfaceC2266061Dg13 != null) {
                                    strP0 = interfaceC2266061Dg13.p0();
                                }
                                c1899850zQi.LIZJ(strP0);
                                this.d = interfaceC2266061Dg1WV;
                                if (interfaceC2266061Dg1WV != null && (interfaceC2266021Dfx2 = this.c) != null) {
                                    interfaceC2266021Dfx2.LLLLLLIL(interfaceC2266061Dg1WV);
                                }
                                InterfaceC2266021Dfx interfaceC2266021Dfx4 = this.c;
                                if (interfaceC2266021Dfx4 != null) {
                                    InterfaceC2266061Dg1 interfaceC2266061Dg14 = this.d;
                                    if (interfaceC2266061Dg14 != null) {
                                        zA0 = interfaceC2266061Dg14.a0();
                                    }
                                    interfaceC2266021Dfx4.setSupportHorizontalHalfToFull(zA0);
                                }
                                return true;
                            }
                        }
                    } else {
                        interfaceC2266061Dg1WV = (InterfaceC2266061Dg1) this.p.LIZIZ(interfaceC2266061Dg1WV);
                    }
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC2265901Dfl
    public final boolean Sr(BasePandaFragment basePandaFragment) {
        Fragment fragment;
        InterfaceC2266061Dg1 interfaceC2266061Dg1 = this.d;
        if (interfaceC2266061Dg1 != null) {
            fragment = interfaceC2266061Dg1.getFragment();
        } else {
            fragment = null;
        }
        return zV(fragment, basePandaFragment);
    }

    public final void uV(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IR(1, "profile_split_container", new ALambdaS875S0100000_44(activity, 431));
    }

    @Override // X.InterfaceC2265901Dfl
    public final void Ox(boolean z) {
        Window window;
        Window window2;
        if (z) {
            FragmentActivity activity = getActivity();
            if (activity != null && (window2 = activity.getWindow()) != null) {
                window2.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
                return;
            }
            return;
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || (window = activity2.getWindow()) == null) {
            return;
        }
        window.setStatusBarColor(0);
    }

    public final void setStatusBarColor(int i) {
        Window window;
        if ((!this.q || !(getActivity() instanceof IMainActivity)) && this.k != i) {
            InterfaceC2266061Dg1 interfaceC2266061Dg1 = this.d;
            if (interfaceC2266061Dg1 != null && interfaceC2266061Dg1.h0() && i != 0) {
                return;
            }
            this.k = i;
            FragmentActivity activity = getActivity();
            if (activity != null && (window = activity.getWindow()) != null) {
                window.setStatusBarColor(i);
            }
        }
    }

    public final void FV(boolean z) {
        int iIntValue;
        MutableLiveData<Integer> contentWidthLiveData;
        Integer value;
        MutableLiveData<Integer> drawerWidthLiveData;
        Integer value2;
        InterfaceC2266021Dfx interfaceC2266021Dfx = this.c;
        int iIntValue2 = 0;
        if (interfaceC2266021Dfx != null && (drawerWidthLiveData = interfaceC2266021Dfx.getDrawerWidthLiveData()) != null && (value2 = drawerWidthLiveData.getValue()) != null) {
            iIntValue = value2.intValue();
        } else {
            iIntValue = 0;
        }
        InterfaceC2266021Dfx interfaceC2266021Dfx2 = this.c;
        if (interfaceC2266021Dfx2 != null && (contentWidthLiveData = interfaceC2266021Dfx2.getContentWidthLiveData()) != null && (value = contentWidthLiveData.getValue()) != null) {
            iIntValue2 = value.intValue();
        }
        C2265911Dfm c2265911Dfm = (C2265911Dfm) this.g.getValue();
        if (c2265911Dfm != null) {
            c2265911Dfm.Zp0(new C1681970tlI(PadMultiScreenState.PAD_MULTI_STATE_OPENED, iIntValue2, iIntValue, true, z));
        }
    }

    public final void HV(Fragment fragment) {
        Object next;
        if (fragment != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.show(fragment);
            List<Fragment> fragments = getChildFragmentManager().getFragments();
            for (int size = fragments.size() - 1; -1 < size; size--) {
                Fragment fragment2 = fragments.get(size);
                if (fragment2 != null) {
                    if (Intrinsics.areEqual(fragment2, fragment)) {
                        break;
                    }
                    if (!fragment2.isHidden()) {
                        Collection<InterfaceC2266061Dg1> collectionValues = this.p.LIZIZ.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        Iterator<T> it = collectionValues.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((InterfaceC2266061Dg1) next).getFragment(), fragment2)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        InterfaceC2266061Dg1 interfaceC2266061Dg1 = (InterfaceC2266061Dg1) next;
                        if (interfaceC2266061Dg1 != null && !interfaceC2266061Dg1.Z()) {
                            fragmentTransactionBeginTransaction.hide(fragment2);
                        } else {
                            fragmentTransactionBeginTransaction.remove(fragment2);
                        }
                        BV(fragment2, false);
                    }
                }
            }
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        BV(fragment, true);
    }

    @Override // X.InterfaceC2265901Dfl
    public final boolean nE(boolean z) {
        MutableLiveData<C0XZ2> multiScreenSizeLiveData;
        C0XZ2 value;
        InterfaceC2266061Dg1 interfaceC2266061Dg1 = this.d;
        if (interfaceC2266061Dg1 == null || !interfaceC2266061Dg1.h0()) {
            return false;
        }
        InterfaceC2266021Dfx interfaceC2266021Dfx = this.c;
        if (interfaceC2266021Dfx != null && interfaceC2266021Dfx.getOpenState() == 0) {
            return false;
        }
        InterfaceC2266021Dfx interfaceC2266021Dfx2 = this.c;
        if (interfaceC2266021Dfx2 != null && (multiScreenSizeLiveData = interfaceC2266021Dfx2.getMultiScreenSizeLiveData()) != null && (value = multiScreenSizeLiveData.getValue()) != null && value.LIZ == value.LIZIZ) {
            this.r = Boolean.valueOf(z);
            return false;
        }
        if (z) {
            InterfaceC2266021Dfx interfaceC2266021Dfx3 = this.c;
            if (interfaceC2266021Dfx3 != null) {
                interfaceC2266021Dfx3.LLLLLJIL();
            }
        } else {
            InterfaceC2266021Dfx interfaceC2266021Dfx4 = this.c;
            if (interfaceC2266021Dfx4 != null) {
                interfaceC2266021Dfx4.LLLLLJLJLL();
                return true;
            }
        }
        return true;
    }

    public static boolean zV(Fragment fragment, Fragment fragment2) {
        if (fragment != null && fragment2 != null) {
            if (Intrinsics.areEqual(fragment, fragment2)) {
                return true;
            }
            return zV(fragment, fragment2.getParentFragment());
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void BV(Fragment fragment, boolean z) {
        InterfaceC2266021Dfx interfaceC2266021Dfx;
        List<InterfaceC2266101Dg5> list;
        if (fragment != 0 && (interfaceC2266021Dfx = this.c) != null && interfaceC2266021Dfx.getOpenState() == 1) {
            MultiScreenHelperManager multiScreenHelperManager = this.f;
            if (multiScreenHelperManager != null && (list = multiScreenHelperManager.LJFF) != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    ((InterfaceC2266101Dg5) it.next()).LJI(z);
                }
            }
            if (z) {
                FV(true);
                if (fragment instanceof InterfaceC19384410lr) {
                    ((InterfaceC19384410lr) fragment).l6();
                }
                C21649319hI.LIZIZ(getActivity(), this.d);
                return;
            }
            if (!(fragment instanceof InterfaceC19384410lr)) {
                return;
            }
            C21649319hI.LIZIZ = "change_split_screen";
            C21649319hI.LIZ(getActivity(), fragment, this.c, null);
            ((InterfaceC19384410lr) fragment).hj();
        }
    }

    public final void GV(int i, View view) {
        String str;
        InterfaceC2266021Dfx interfaceC2266021Dfx = this.c;
        if (interfaceC2266021Dfx != null) {
            InterfaceC2266061Dg1 interfaceC2266061Dg1 = this.d;
            if (interfaceC2266061Dg1 != null && interfaceC2266061Dg1.d0()) {
                str = this.j;
            } else {
                str = null;
            }
            C2265911Dfm c2265911Dfm = (C2265911Dfm) this.g.getValue();
            if (c2265911Dfm != null) {
                c2265911Dfm.H71(view, i, interfaceC2266021Dfx.getOnScreenOffset(), interfaceC2266021Dfx.getRealView().getMeasuredWidth(), interfaceC2266021Dfx.getRealView().getMeasuredHeight(), interfaceC2266021Dfx.getDrawerView().getMeasuredWidth(), str);
            }
            if (interfaceC2266021Dfx.getOnScreenOffset() == 0.0f && (!((ArrayList) this.l).isEmpty())) {
                Iterator it = ((ArrayList) this.l).iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                ((ArrayList) this.l).clear();
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ViewParent viewParent;
        ViewGroup viewGroup;
        View realView;
        List<InterfaceC2266101Dg5> list;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (getActivity() instanceof IMainActivity) {
            IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
            if (iPadMultiScreenDelegate.LIZ() && iPadMultiScreenDelegate.LJIIJ(getActivity()) && (activity = getActivity()) != null) {
                C109X.LIZLLL("profile_split_screen", "addProfileContainerCallBack, onViewCreated");
                uV(activity);
            }
        }
        InterfaceC2266021Dfx interfaceC2266021Dfx = this.c;
        View realView2 = null;
        if (interfaceC2266021Dfx != null) {
            viewParent = interfaceC2266021Dfx.getViewParent();
        } else {
            viewParent = null;
        }
        if ((viewParent instanceof ViewGroup) && (viewGroup = (ViewGroup) viewParent) != null) {
            InterfaceC2266021Dfx interfaceC2266021Dfx2 = this.c;
            if (interfaceC2266021Dfx2 != null) {
                realView = interfaceC2266021Dfx2.getRealView();
            } else {
                realView = null;
            }
            int iIndexOfChild = viewGroup.indexOfChild(realView);
            int iIndexOfChild2 = viewGroup.indexOfChild((View) this.h.getValue());
            int i = iIndexOfChild2 + 1;
            if (iIndexOfChild != i && iIndexOfChild >= 0 && iIndexOfChild2 >= 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup, iIndexOfChild);
                InterfaceC2266021Dfx interfaceC2266021Dfx3 = this.c;
                if (interfaceC2266021Dfx3 != null) {
                    realView2 = interfaceC2266021Dfx3.getRealView();
                }
                viewGroup.addView(realView2, i);
            }
            MultiScreenHelperManager multiScreenHelperManager = this.f;
            if (multiScreenHelperManager != null && (list = multiScreenHelperManager.LJFF) != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    ((InterfaceC2266101Dg5) it.next()).onViewCreated();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void EV(InterfaceC2266061Dg1 interfaceC2266061Dg1, final String str) {
        Object objCreateFailure;
        Fragment fragmentX;
        Fragment fragmentX2;
        InterfaceC2266021Dfx interfaceC2266021Dfx;
        View realView;
        boolean zA0;
        String aid;
        Aweme aweme;
        Fragment fragment;
        View view;
        InterfaceC2266021Dfx interfaceC2266021Dfx2;
        Fragment fragment2;
        InterfaceC2266021Dfx interfaceC2266021Dfx3;
        View drawerView;
        if (Intrinsics.areEqual(str, "debug") && (interfaceC2266021Dfx3 = this.c) != null && (drawerView = interfaceC2266021Dfx3.getDrawerView()) != null) {
            drawerView.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        }
        Fragment fragmentX3 = null;
        if (Intrinsics.areEqual(interfaceC2266061Dg1, this.d)) {
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pad.mul2.mul2.ba.v.mul71", "repcon4cal1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (getChildFragmentManager().findFragmentByTag(str) == null) {
                this.d = null;
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    return;
                }
            } else {
                return;
            }
        }
        Fragment fragment3 = interfaceC2266061Dg1.getFragment();
        if (fragment3 != null && (fragment3 instanceof InterfaceC19384410lr)) {
            InterfaceC2266061Dg1 interfaceC2266061Dg12 = this.d;
            if (interfaceC2266061Dg12 != null) {
                fragment2 = interfaceC2266061Dg12.getFragment();
            } else {
                fragment2 = null;
            }
            if (Intrinsics.areEqual(fragment3, fragment2)) {
                this.d = interfaceC2266061Dg1;
                BV(interfaceC2266061Dg1.getFragment(), false);
                InterfaceC2266061Dg1 interfaceC2266061Dg13 = this.d;
                if (interfaceC2266061Dg13 != null) {
                    fragmentX3 = interfaceC2266061Dg13.getFragment();
                }
                BV(fragmentX3, true);
                return;
            }
        }
        if (Intrinsics.areEqual(interfaceC2266061Dg1, wV()) && vV()) {
            return;
        }
        InterfaceC2266061Dg1 interfaceC2266061Dg14 = this.d;
        if (interfaceC2266061Dg14 != null && (fragment = interfaceC2266061Dg14.getFragment()) != 0 && (fragment instanceof InterfaceC19384410lr) && (view = fragment.getView()) != null && view.getVisibility() == 0 && (interfaceC2266021Dfx2 = this.c) != null && interfaceC2266021Dfx2.getOpenState() == 1) {
            C21649319hI.LIZIZ = "change_split_screen";
            C21649319hI.LIZ(getActivity(), fragment, this.c, null);
            ((InterfaceC19384410lr) fragment).hj();
        }
        InterfaceC2266061Dg1 interfaceC2266061Dg15 = this.d;
        if (interfaceC2266061Dg15 != null && interfaceC2266061Dg15.Z()) {
            CV();
        } else {
            InterfaceC2266061Dg1 interfaceC2266061Dg16 = this.d;
            if (interfaceC2266061Dg16 != null && (fragmentX = interfaceC2266061Dg16.X()) != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.hide(fragmentX);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
        this.d = interfaceC2266061Dg1;
        InterfaceC2266021Dfx interfaceC2266021Dfx4 = this.c;
        if (interfaceC2266021Dfx4 != null) {
            interfaceC2266021Dfx4.LLLLLLIL(interfaceC2266061Dg1);
        }
        InterfaceC2266061Dg1 interfaceC2266061Dg17 = this.d;
        if (interfaceC2266061Dg17 != null && interfaceC2266061Dg17.d0()) {
            C20317114Va c20317114Va = (C20317114Va) this.n.getValue();
            if (c20317114Va != null && (aweme = c20317114Va.a) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            this.j = aid;
        }
        InterfaceC2266021Dfx interfaceC2266021Dfx5 = this.c;
        if (interfaceC2266021Dfx5 != null) {
            InterfaceC2266061Dg1 interfaceC2266061Dg18 = this.d;
            if (interfaceC2266061Dg18 != null) {
                zA0 = interfaceC2266061Dg18.a0();
            } else {
                zA0 = false;
            }
            interfaceC2266021Dfx5.setSupportHorizontalHalfToFull(zA0);
        }
        if (getChildFragmentManager().findFragmentByTag(str) != null) {
            InterfaceC2266061Dg1 interfaceC2266061Dg19 = this.d;
            if (interfaceC2266061Dg19 != null) {
                fragmentX3 = interfaceC2266061Dg19.X();
            }
            HV(fragmentX3);
        } else {
            InterfaceC2266061Dg1 interfaceC2266061Dg110 = this.d;
            if (interfaceC2266061Dg110 != null && (fragmentX2 = interfaceC2266061Dg110.X()) != null && !fragmentX2.isAdded() && getChildFragmentManager().findFragmentByTag(str) == null) {
                FragmentTransaction fragmentTransactionBeginTransaction2 = getChildFragmentManager().beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction2, "beginTransaction(...)");
                fragmentTransactionBeginTransaction2.remove(fragmentX2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addSlideFragment, tag=");
                sb.append(str);
                sb.append(", ProfileFragmentCreateExperiment.enable=true");
                C109X.LIZLLL("profile_split_screen", StringBuilderCache.release(sb));
                fragmentTransactionBeginTransaction2.add(R.id.yjj, fragmentX2, str);
                fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            }
            InterfaceC2266021Dfx interfaceC2266021Dfx6 = this.c;
            if (interfaceC2266021Dfx6 != null && interfaceC2266021Dfx6.getOpenState() == 1) {
                C21649319hI.LIZIZ(getActivity(), this.d);
            }
        }
        if (interfaceC2266061Dg1.l0() && (interfaceC2266021Dfx = this.c) != null && (realView = interfaceC2266021Dfx.getRealView()) != null) {
            TimonTransmit.android_view_View_post(realView, new Runnable() { // from class: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.MultiScreenContainerRefactorFragment$replaceContainerCallback$5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    final FragmentActivity activity = this.a.getActivity();
                    String str2 = str;
                    final ALambdaS875S0100000_44 aLambdaS875S0100000_44 = new ALambdaS875S0100000_44(this.a, 432);
                    if (activity != null && str2 != null && str2.length() != 0) {
                        DuxWindowAdaptManager.INSTANCE.getClass();
                        AvailableWindowSize availableWindowSizeLJII = DuxWindowAdaptManager.LJII(activity);
                        int i = C2249351CuA.LIZ;
                        if (C2249351CuA.LIZ(availableWindowSizeLJII.LIZJ, availableWindowSizeLJII.LIZLLL)) {
                            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("repo_split_compilation_guide", 1);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("gesture_guide");
                            sb2.append(str2);
                            sb2.append(AccountProxyService.userService().getCurUserId());
                            if (!kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean(StringBuilderCache.release(sb2), false)) {
                                ViewGroup viewGroup = (ViewGroup) activity.findViewById(android.R.id.content);
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), R.layout.__res_0x7f0d2780, viewGroup, false);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                                    viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setVisibility(0);
                                    LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sx__res_0x7f0a7cc5);
                                    if (lottieAnimationView != null) {
                                        lottieAnimationView.playAnimation();
                                        lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.03p7
                                            public DelegateAnimatorListener _d_p;

                                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                            public final void onAnimationEnd(Animator animation) {
                                                Intrinsics.checkNotNullParameter(animation, "animation");
                                                C1001703p6.LIZ(activity);
                                            }
                                        });
                                    }
                                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                                    final Ref.FloatRef floatRef2 = new Ref.FloatRef();
                                    final int scaledTouchSlop = ViewConfiguration.get(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext()).getScaledTouchSlop();
                                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new View.OnTouchListener() { // from class: X.19df
                                        @Override // android.view.View.OnTouchListener
                                        public final boolean onTouch(View view2, MotionEvent motionEvent) {
                                            int action = motionEvent.getAction();
                                            if (action != 0) {
                                                if (action == 2) {
                                                    float x = motionEvent.getX() - floatRef.element;
                                                    float y = motionEvent.getY() - floatRef2.element;
                                                    if (x > scaledTouchSlop && Math.abs(x) > Math.abs(y)) {
                                                        C2265941Dfp.LIZJ("slide_right");
                                                        Function0<Unit> function0 = aLambdaS875S0100000_44;
                                                        if (function0 != null) {
                                                            function0.invoke();
                                                        }
                                                        C1001703p6.LIZ(activity);
                                                        return true;
                                                    }
                                                    return true;
                                                }
                                                return true;
                                            }
                                            floatRef.element = motionEvent.getX();
                                            floatRef2.element = motionEvent.getY();
                                            return true;
                                        }
                                    });
                                }
                                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("repo_split_compilation_guide", 1);
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("gesture_guide");
                                sb3.append(str2);
                                sb3.append(AccountProxyService.userService().getCurUserId());
                                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.storeBoolean(StringBuilderCache.release(sb3), true);
                            }
                        }
                    }
                }
            });
        }
        InterfaceC2266061Dg1 interfaceC2266061Dg111 = this.d;
        if (interfaceC2266061Dg111 != null && interfaceC2266061Dg111.h0()) {
            setStatusBarColor(0);
        }
    }

    @Override // X.InterfaceC2265901Dfl
    public final boolean qo(String str, Function0 function0, boolean z) {
        InterfaceC2266021Dfx interfaceC2266021Dfx;
        if (!AV()) {
            return false;
        }
        if (str != null) {
            C2265941Dfp.LIZJ(str);
        }
        if (function0 != null) {
            ((ArrayList) this.l).add(function0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try close drawer from out because ");
        sb.append(str);
        C109X.LIZ("MultiScreenContainerFragment", StringBuilderCache.release(sb));
        if ((!Intrinsics.areEqual(str, "click_return") || !vV()) && (interfaceC2266021Dfx = this.c) != null) {
            interfaceC2266021Dfx.LLLLL(z, false);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.1Dfw] */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (((Number) MultiScreenUIComOptExperiment.LIZ.getValue()).intValue() == 1) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2074, viewGroup, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2075, viewGroup, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.IPadMultiScreenDrawerLayout");
        this.c = (InterfaceC2266021Dfx) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        final MultiScreenHelperManager multiScreenHelperManager = new MultiScreenHelperManager(getActivity(), this, this.c);
        this.f = multiScreenHelperManager;
        if (!multiScreenHelperManager.LJ) {
            ArrayList arrayList = (ArrayList) multiScreenHelperManager.LJFF;
            arrayList.add(new AbsMultiScreenHelper(multiScreenHelperManager) { // from class: X.1Dg2
                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void LIZ() {
                    InterfaceC2137908Ja interfaceC2137908Ja = new InterfaceC2137908Ja() { // from class: X.1Dfv
                        /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
                        @Override // X.InterfaceC2137908Ja
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void Uj(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
                            /*
                                Method dump skipped, instructions count: 365
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C2266001Dfv.Uj(com.ss.android.ugc.aweme.feed.model.Aweme):void");
                        }
                    };
                    MultiScreenHelperManager multiScreenHelperManager2 = this.LIZ;
                    FragmentActivity fragmentActivity = multiScreenHelperManager2.LIZ;
                    if (fragmentActivity != null) {
                        C2002107m4.Yk1(fragmentActivity, multiScreenHelperManager2.LIZIZ.getViewLifecycleOwner(), interfaceC2137908Ja);
                    }
                }

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void LJ() {
                    C20317114Va c20317114VaLJIIIZ = LJIIIZ();
                    Aweme currentAweme = null;
                    if (c20317114VaLJIIIZ == null || c20317114VaLJIIIZ.a == null) {
                        BaseListFragmentPanel baseListFragmentPanelLIZJ = C21600419Yp.LIZJ(this.LIZ.LIZ);
                        C20317114Va c20317114VaLJIIIZ2 = LJIIIZ();
                        if (c20317114VaLJIIIZ2 != null) {
                            if (baseListFragmentPanelLIZJ != null) {
                                currentAweme = baseListFragmentPanelLIZJ.getCurrentAweme();
                            }
                            c20317114VaLJIIIZ2.a = currentAweme;
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(multiScreenHelperManager);
                    Intrinsics.checkNotNullParameter(multiScreenHelperManager, "manager");
                }
            });
            arrayList.add(new MultiScreenTabHelper(multiScreenHelperManager));
            arrayList.add(new C2266051Dg0(multiScreenHelperManager));
            arrayList.add(new C2266081Dg3(multiScreenHelperManager));
            arrayList.add(new AbsMultiScreenHelper(multiScreenHelperManager) { // from class: X.1Dfr
                public Observer<C1I11> LJFF;

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void onDestroyView() {
                    Observer<C1I11> observer = this.LJFF;
                    if (observer != null) {
                        DuxWindowAdaptManager.INSTANCE.getClass();
                        DuxWindowAdaptManager.LJIJJ(observer);
                    }
                }

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void LIZ() {
                    final FragmentActivity fragmentActivity = this.LIZ.LIZ;
                    if (fragmentActivity != null) {
                        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                        C1227850hwq c1227850hwq = new C1227850hwq(fragmentActivity);
                        InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.1Dfs
                            @Override // X.InterfaceC1297170jke
                            public final void onChange(C1I11 windowSizeUpdate) {
                                boolean z;
                                View realView;
                                InterfaceC2266021Dfx interfaceC2266021Dfx;
                                Float fValueOf;
                                InterfaceC2266021Dfx interfaceC2266021Dfx2;
                                View realView2;
                                View realView3;
                                Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                                InterfaceC2266021Dfx interfaceC2266021Dfx3 = this.LIZ.LIZ.LIZJ;
                                if (interfaceC2266021Dfx3 != null && (realView3 = interfaceC2266021Dfx3.getRealView()) != null && ViewExtensionsKt.isVisibile(realView3)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                Float fValueOf2 = null;
                                if (z && (((interfaceC2266021Dfx = this.LIZ.LIZ.LIZJ) == null || !interfaceC2266021Dfx.LLLLJ()) && !IPadMultiScreenDelegate.INSTANCE.LJIIJ(fragmentActivity))) {
                                    InterfaceC2266021Dfx interfaceC2266021Dfx4 = this.LIZ.LIZ.LIZJ;
                                    if (interfaceC2266021Dfx4 != null) {
                                        fValueOf = Float.valueOf(interfaceC2266021Dfx4.getOnScreenOffset());
                                    } else {
                                        fValueOf = null;
                                    }
                                    if (Intrinsics.areEqual(fValueOf, 0.0f) && (interfaceC2266021Dfx2 = this.LIZ.LIZ.LIZJ) != null && interfaceC2266021Dfx2.getOpenState() == 0) {
                                        InterfaceC2266021Dfx interfaceC2266021Dfx5 = this.LIZ.LIZ.LIZJ;
                                        if (interfaceC2266021Dfx5 == null || (realView2 = interfaceC2266021Dfx5.getRealView()) == null) {
                                            return;
                                        }
                                        ViewExtensionsKt.makeGone(realView2);
                                        return;
                                    }
                                }
                                IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
                                if (iPadMultiScreenDelegate.LJIIJ(fragmentActivity)) {
                                    InterfaceC2266021Dfx interfaceC2266021Dfx6 = this.LIZ.LIZ.LIZJ;
                                    if (interfaceC2266021Dfx6 != null) {
                                        fValueOf2 = Float.valueOf(interfaceC2266021Dfx6.getOnScreenOffset());
                                    }
                                    if (Intrinsics.areEqual(fValueOf2, 0.0f)) {
                                        if ((this.LIZ.LIZ.LIZ instanceof IMainActivity) && iPadMultiScreenDelegate.LIZ()) {
                                            C109X.LIZLLL("profile_split_screen", "addProfileContainerCallBack, windowSizeChange");
                                            this.LIZ.LIZ.LIZIZ.uV(fragmentActivity);
                                        }
                                        InterfaceC2266021Dfx interfaceC2266021Dfx7 = this.LIZ.LIZ.LIZJ;
                                        if (interfaceC2266021Dfx7 != null && (realView = interfaceC2266021Dfx7.getRealView()) != null) {
                                            ViewExtensionsKt.LJIIIIZZ(realView);
                                        }
                                    }
                                }
                            }
                        };
                        duxWindowAdaptManager.getClass();
                        this.LJFF = DuxWindowAdaptManager.LJ(c1227850hwq, false, interfaceC1297170jke);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(multiScreenHelperManager);
                    Intrinsics.checkNotNullParameter(multiScreenHelperManager, "manager");
                }
            });
            arrayList.add(new AbsMultiScreenHelper(multiScreenHelperManager) { // from class: X.1Dft
                public final void LJIIL() {
                    this.LIZ.LIZIZ.Uf();
                }

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void onDestory() {
                    LJIIL();
                    MultiScreenHelperManager multiScreenHelperManager2 = this.LIZ;
                    if (multiScreenHelperManager2.LIZJ != null) {
                        multiScreenHelperManager2.LIZIZ.GV(-1, LJIIJJI());
                    }
                }

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void LIZ() {
                    View realView;
                    if (this.LIZ.LIZ instanceof IMainActivity) {
                        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
                        if (iPadMultiScreenDelegate.LIZ() && iPadMultiScreenDelegate.LJIIJ(this.LIZ.LIZ)) {
                            return;
                        }
                    }
                    InterfaceC2266021Dfx interfaceC2266021Dfx = this.LIZ.LIZJ;
                    if (interfaceC2266021Dfx != null && (realView = interfaceC2266021Dfx.getRealView()) != null) {
                        ViewExtensionsKt.makeGone(realView);
                    }
                }

                public final boolean LJIILIIL() {
                    String strP0;
                    String strP02;
                    InterfaceC2266021Dfx interfaceC2266021Dfx;
                    InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ = LJIIIIZZ();
                    String strP03 = null;
                    if (interfaceC2266061Dg1LJIIIIZZ != null) {
                        strP0 = interfaceC2266061Dg1LJIIIIZZ.p0();
                    } else {
                        strP0 = null;
                    }
                    if (!Intrinsics.areEqual(strP0, "shop_container")) {
                        InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ2 = LJIIIIZZ();
                        if (interfaceC2266061Dg1LJIIIIZZ2 != null) {
                            strP02 = interfaceC2266061Dg1LJIIIIZZ2.p0();
                        } else {
                            strP02 = null;
                        }
                        if (!Intrinsics.areEqual(strP02, "shop_store_container")) {
                            InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ3 = LJIIIIZZ();
                            if (interfaceC2266061Dg1LJIIIIZZ3 != null) {
                                strP03 = interfaceC2266061Dg1LJIIIIZZ3.p0();
                            }
                            if (!Intrinsics.areEqual(strP03, "shop_member") && (!Intrinsics.areEqual(this.LIZ.LIZIZ.r, Boolean.TRUE) || (interfaceC2266021Dfx = this.LIZ.LIZJ) == null || !interfaceC2266021Dfx.LLLLLL())) {
                                return false;
                            }
                        }
                    }
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void LJ() {
                    String strP0;
                    Fragment fragment;
                    View view;
                    InterfaceC2266061Dg1 interfaceC2266061Dg1;
                    Fragment fragment2;
                    View view2;
                    if (((Boolean) ProfileSplitVisibleFix.LIZ.getValue()).booleanValue()) {
                        InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ = LJIIIIZZ();
                        InterfaceC2266061Dg1 interfaceC2266061Dg12 = null;
                        if (interfaceC2266061Dg1LJIIIIZZ != null) {
                            strP0 = interfaceC2266061Dg1LJIIIIZZ.p0();
                        } else {
                            strP0 = null;
                        }
                        if (Intrinsics.areEqual(strP0, "profile_split_container")) {
                            InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ2 = LJIIIIZZ();
                            if (interfaceC2266061Dg1LJIIIIZZ2 != null && (fragment2 = interfaceC2266061Dg1LJIIIIZZ2.getFragment()) != null && (view2 = fragment2.getView()) != null) {
                                view2.setVisibility(0);
                            }
                        } else {
                            InterfaceC2266021Dfx interfaceC2266021Dfx = this.LIZ.LIZJ;
                            if (interfaceC2266021Dfx != null && interfaceC2266021Dfx.getOpenState() == 0) {
                                C1899850zQi<String, InterfaceC2266061Dg1> c1899850zQi = this.LIZ.LIZIZ.p;
                                if (((ArrayList) c1899850zQi.LIZ).contains("profile_split_container") && (interfaceC2266061Dg1 = c1899850zQi.LIZIZ.get("profile_split_container")) != null) {
                                    interfaceC2266061Dg12 = interfaceC2266061Dg1;
                                }
                                InterfaceC2266061Dg1 interfaceC2266061Dg13 = interfaceC2266061Dg12;
                                if (interfaceC2266061Dg13 != null && (fragment = interfaceC2266061Dg13.getFragment()) != null && (view = fragment.getView()) != null) {
                                    view.setVisibility(4);
                                }
                            }
                        }
                    }
                    if (LJIILIIL()) {
                        InterfaceC2266021Dfx interfaceC2266021Dfx2 = this.LIZ.LIZJ;
                        if (interfaceC2266021Dfx2 != null) {
                            interfaceC2266021Dfx2.LLLLLJIL();
                            return;
                        }
                        return;
                    }
                    InterfaceC2266021Dfx interfaceC2266021Dfx3 = this.LIZ.LIZJ;
                    if (interfaceC2266021Dfx3 == null) {
                        return;
                    }
                    interfaceC2266021Dfx3.LLLLLJLJLL();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(multiScreenHelperManager);
                    Intrinsics.checkNotNullParameter(multiScreenHelperManager, "manager");
                }

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void LJI(boolean z) {
                    if (LJIILIIL()) {
                        InterfaceC2266021Dfx interfaceC2266021Dfx = this.LIZ.LIZJ;
                        if (interfaceC2266021Dfx != null) {
                            interfaceC2266021Dfx.LLLLLJIL();
                            return;
                        }
                        return;
                    }
                    InterfaceC2266021Dfx interfaceC2266021Dfx2 = this.LIZ.LIZJ;
                    if (interfaceC2266021Dfx2 != null) {
                        interfaceC2266021Dfx2.LLLLLJLJLL();
                    }
                    if (!z) {
                        return;
                    }
                    this.LIZ.LIZIZ.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
                }

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void onDrawerOpened(View drawerView) {
                    Fragment fragmentX;
                    Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                    InterfaceC2266021Dfx interfaceC2266021Dfx = this.LIZ.LIZJ;
                    if (interfaceC2266021Dfx != null && interfaceC2266021Dfx.LLLLJ()) {
                        this.LIZ.LIZIZ.GV(-1, LJIIJJI());
                    }
                    this.LIZ.LIZIZ.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
                    InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ = LJIIIIZZ();
                    if (interfaceC2266061Dg1LJIIIIZZ != null && (fragmentX = interfaceC2266061Dg1LJIIIIZZ.X()) != null) {
                        fragmentX.setUserVisibleHint(true);
                    }
                }

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void onDrawerStateChanged(int i) {
                    String strP0;
                    InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ;
                    Fragment fragment;
                    View view;
                    if (((Boolean) ProfileSplitVisibleFix.LIZ.getValue()).booleanValue() && i == 1) {
                        InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ2 = LJIIIIZZ();
                        if (interfaceC2266061Dg1LJIIIIZZ2 != null) {
                            strP0 = interfaceC2266061Dg1LJIIIIZZ2.p0();
                        } else {
                            strP0 = null;
                        }
                        if (Intrinsics.areEqual(strP0, "profile_split_container") && (interfaceC2266061Dg1LJIIIIZZ = LJIIIIZZ()) != null && (fragment = interfaceC2266061Dg1LJIIIIZZ.getFragment()) != null && (view = fragment.getView()) != null) {
                            view.setVisibility(0);
                        }
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZJ(android.view.View r5, boolean r6) {
                    /*
                        r4 = this;
                        java.lang.String r0 = "drawerView"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                        com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.MultiScreenHelperManager r0 = r4.LIZ
                        com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.MultiScreenContainerRefactorFragment r0 = r0.LIZIZ
                        r3 = 0
                        r0.setStatusBarColor(r3)
                        r4.LJIIL()
                        com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.MultiScreenHelperManager r1 = r4.LIZ
                        X.1Dfx r0 = r1.LIZJ
                        if (r0 == 0) goto L20
                        com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.MultiScreenContainerRefactorFragment r2 = r1.LIZIZ
                        android.view.View r1 = r4.LJIIJJI()
                        r0 = -1
                        r2.GV(r0, r1)
                    L20:
                        X.1Dg1 r0 = r4.LJIIIIZZ()
                        if (r0 == 0) goto L2f
                        androidx.fragment.app.Fragment r0 = r0.X()
                        if (r0 == 0) goto L2f
                        r0.setUserVisibleHint(r3)
                    L2f:
                        com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.MultiScreenHelperManager r0 = r4.LIZ
                        androidx.fragment.app.FragmentActivity r0 = r0.LIZ
                        boolean r0 = r0 instanceof com.ss.android.ugc.aweme.main.IMainActivity
                        if (r0 == 0) goto L49
                        com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate r1 = com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate.INSTANCE
                        boolean r0 = r1.LIZ()
                        if (r0 == 0) goto L49
                        com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.MultiScreenHelperManager r0 = r4.LIZ
                        androidx.fragment.app.FragmentActivity r0 = r0.LIZ
                        boolean r0 = r1.LJIIJ(r0)
                        if (r0 != 0) goto L4c
                    L49:
                        com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r5)
                    L4c:
                        boolean r0 = com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.genre.user_profile.experiment.DrawerViewMakeGoneExperiment.LIZ()
                        if (r0 == 0) goto L55
                        com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r5)
                    L55:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2265981Dft.LIZJ(android.view.View, boolean):void");
                }

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void onDrawerSlide(View drawerView, float f) {
                    boolean z;
                    InterfaceC2266021Dfx interfaceC2266021Dfx;
                    IMFPageAbility iMFPageAbility;
                    Window window;
                    NextLiveData<Float> currentOffset;
                    InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ;
                    Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                    InterfaceC2266021Dfx interfaceC2266021Dfx2 = this.LIZ.LIZJ;
                    if (interfaceC2266021Dfx2 != null && (interfaceC2266061Dg1LJIIIIZZ = LJIIIIZZ()) != null) {
                        interfaceC2266021Dfx2.getOpenState();
                        interfaceC2266061Dg1LJIIIIZZ.i0(drawerView);
                    }
                    C2265911Dfm c2265911Dfm = (C2265911Dfm) this.LIZIZ.getValue();
                    if (c2265911Dfm != null && (currentOffset = c2265911Dfm.getCurrentOffset()) != null) {
                        currentOffset.setValue(Float.valueOf(f));
                    }
                    if (f == 1.0f) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        if (LJIILIIL()) {
                            InterfaceC2266021Dfx interfaceC2266021Dfx3 = this.LIZ.LIZJ;
                            if (interfaceC2266021Dfx3 != null) {
                                interfaceC2266021Dfx3.LLLLLJIL();
                            }
                        } else {
                            this.LIZ.LIZIZ.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
                        }
                    } else {
                        this.LIZ.LIZIZ.setStatusBarColor(0);
                        if (f == 0.0f && (this.LIZ.LIZ instanceof IMainActivity) && (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) != null) {
                            boolean zLIZIZ = C21637619fP.LIZ.LIZIZ(iMFPageAbility.Pc1());
                            FragmentActivity fragmentActivity = this.LIZ.LIZ;
                            if (fragmentActivity != null) {
                                window = fragmentActivity.getWindow();
                            } else {
                                window = null;
                            }
                            C853490XTk.LIZIZ(fragmentActivity, window, !zLIZIZ);
                        }
                        if (LJIILIIL() && (interfaceC2266021Dfx = this.LIZ.LIZJ) != null) {
                            interfaceC2266021Dfx.LLLLLJIL();
                        }
                    }
                    this.LIZ.LIZIZ.r = null;
                }

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void LIZLLL(float f, int i, boolean z, boolean z2) {
                    boolean z3;
                    PadMultiScreenState padMultiScreenStateState;
                    View viewLJIIJJI = LJIIJJI();
                    if (viewLJIIJJI != null) {
                        InterfaceC2266021Dfx interfaceC2266021Dfx = this.LIZ.LIZJ;
                        int iHashCode = 0;
                        if (interfaceC2266021Dfx != null && interfaceC2266021Dfx.getOpenState() == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            if (this.LIZ.LIZ != null) {
                                C2265911Dfm c2265911Dfm = (C2265911Dfm) this.LIZIZ.getValue();
                                if (c2265911Dfm != null) {
                                    padMultiScreenStateState = c2265911Dfm.state();
                                } else {
                                    padMultiScreenStateState = null;
                                }
                                if (padMultiScreenStateState == PadMultiScreenState.PAD_MULTI_STATE_CLOSED) {
                                    C1068910doU c1068910doU = C1068910doU.LIZIZ;
                                    FragmentActivity fragmentActivity = this.LIZ.LIZ;
                                    if (fragmentActivity != null) {
                                        iHashCode = fragmentActivity.hashCode();
                                    }
                                    if (!c1068910doU.LJIIJ(iHashCode)) {
                                        viewLJIIJJI.setTranslationX(0.0f);
                                        LJIIL();
                                        this.LIZ.LIZIZ.GV(-1, LJIIJJI());
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (z) {
                            if (!z2) {
                                viewLJIIJJI.setTranslationX(0.0f);
                                LJIIL();
                                this.LIZ.LIZIZ.GV(i, LJIIJJI());
                                return;
                            }
                            viewLJIIJJI.setTranslationX(f);
                            return;
                        }
                        this.LIZ.LIZIZ.GV(-1, LJIIJJI());
                        LJIIL();
                        viewLJIIJJI.setTranslationX(f);
                    }
                }
            });
            arrayList.add(new AbsMultiScreenHelper(multiScreenHelperManager) { // from class: X.1Dfu
                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void LJ() {
                    InterfaceC853700XUf mPFHomeCaptionAbility;
                    InterfaceC853700XUf mPFHomeCaptionAbility2 = EzHomePage.getMPFHomeCaptionAbility();
                    if (mPFHomeCaptionAbility2 != null && mPFHomeCaptionAbility2.tZ() && (mPFHomeCaptionAbility = EzHomePage.getMPFHomeCaptionAbility()) != null) {
                        mPFHomeCaptionAbility.hideCaption("homepage_search_caption", CaptionBusiness.SEARCH_ENTRANCE_CAPTION.getId());
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(multiScreenHelperManager);
                    Intrinsics.checkNotNullParameter(multiScreenHelperManager, "manager");
                }

                public static void LJIIL(C140Z c140z) {
                    Aweme aweme;
                    BaseListFragmentPanel baseListFragmentPanelHV;
                    IFeedViewHolder curFeedViewHolder;
                    VideoItemParams videoItemParams;
                    if (c140z != null && (baseListFragmentPanelHV = c140z.HV()) != null && (curFeedViewHolder = baseListFragmentPanelHV.getCurFeedViewHolder()) != null && (videoItemParams = curFeedViewHolder.getVideoItemParams()) != null) {
                        aweme = videoItemParams.getAweme();
                    } else {
                        aweme = null;
                    }
                    if (C21629519e6.LJJJIL(aweme)) {
                        if (c140z != null) {
                            c140z.handlePageResume(false);
                        }
                    } else {
                        if (c140z == null) {
                            return;
                        }
                        c140z.handlePageResume(true);
                    }
                }

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void LJFF(String splitType) {
                    InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ;
                    String strP0;
                    Intrinsics.checkNotNullParameter(splitType, "splitType");
                    C1899850zQi<String, InterfaceC2266061Dg1> c1899850zQi = this.LIZ.LIZIZ.p;
                    if (c1899850zQi != null) {
                        InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ2 = LJIIIIZZ();
                        if (interfaceC2266061Dg1LJIIIIZZ2 != null) {
                            strP0 = interfaceC2266061Dg1LJIIIIZZ2.p0();
                        } else {
                            strP0 = null;
                        }
                        c1899850zQi.LIZJ(strP0);
                    }
                    InterfaceC2266021Dfx interfaceC2266021Dfx = this.LIZ.LIZJ;
                    if (interfaceC2266021Dfx != null && (interfaceC2266061Dg1LJIIIIZZ = LJIIIIZZ()) != null) {
                        interfaceC2266061Dg1LJIIIIZZ.f0(interfaceC2266021Dfx.getDrawerView(), false, C2265941Dfp.LIZIZ());
                    }
                }

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void onDrawerOpened(View drawerView) {
                    ITopTabAbility topTabAbility;
                    C140Z c140zLIZIZ;
                    Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                    InterfaceC2266021Dfx interfaceC2266021Dfx = this.LIZ.LIZJ;
                    if (interfaceC2266021Dfx != null && interfaceC2266021Dfx.LLLLJ() && (c140zLIZIZ = C21600419Yp.LIZIZ(this.LIZ.LIZ)) != null) {
                        c140zLIZIZ.handlePageStop(true);
                    }
                    InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ = LJIIIIZZ();
                    if (interfaceC2266061Dg1LJIIIIZZ != null) {
                        interfaceC2266061Dg1LJIIIIZZ.onDrawerOpened(drawerView);
                    }
                    this.LIZ.LIZIZ.FV(false);
                    if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() && (topTabAbility = EzHomePage.getTopTabAbility()) != null) {
                        topTabAbility.enableViewPagerPaging(false);
                    }
                    FragmentActivity fragmentActivity = this.LIZ.LIZ;
                    if (fragmentActivity != null) {
                        AbstractC21647719h2.w.getClass();
                        C565630M0g.LIZ(fragmentActivity).Ol1("MultiScreenContainerFragment#onDrawerClosed", false);
                    }
                }

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void onOrientationChange(int i) {
                    InterfaceC2266021Dfx interfaceC2266021Dfx;
                    InterfaceC2266021Dfx interfaceC2266021Dfx2;
                    C140Z c140zLIZIZ = C21600419Yp.LIZIZ(this.LIZ.LIZ);
                    if (i == 1 || (i == 2 && (interfaceC2266021Dfx = this.LIZ.LIZJ) != null && interfaceC2266021Dfx.getOpenState() == 1 && (interfaceC2266021Dfx2 = this.LIZ.LIZJ) != null && interfaceC2266021Dfx2.LLLLJ())) {
                        if (c140zLIZIZ != null) {
                            c140zLIZIZ.handlePageStop(true);
                        }
                    } else {
                        LJIIL(c140zLIZIZ);
                        View viewLJIIJJI = LJIIJJI();
                        if (viewLJIIJJI != null) {
                            viewLJIIJJI.setTranslationX(0.0f);
                        }
                    }
                    this.LIZ.LIZIZ.Uf();
                    this.LIZ.LIZIZ.FV(false);
                }

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void onDrawerStateChanged(int i) {
                    InterfaceC2266021Dfx interfaceC2266021Dfx;
                    MutableLiveData<Integer> drawerWidthLiveData;
                    Integer value;
                    int iIntValue;
                    int width;
                    int width2;
                    View realView;
                    C2265911Dfm c2265911Dfm;
                    View realView2;
                    if (i != 1 && i != 2) {
                        return;
                    }
                    InterfaceC2266021Dfx interfaceC2266021Dfx2 = this.LIZ.LIZJ;
                    if ((interfaceC2266021Dfx2 != null && !interfaceC2266021Dfx2.LLLLLL()) || (interfaceC2266021Dfx = this.LIZ.LIZJ) == null || (drawerWidthLiveData = interfaceC2266021Dfx.getDrawerWidthLiveData()) == null || (value = drawerWidthLiveData.getValue()) == null) {
                        iIntValue = 0;
                    } else {
                        iIntValue = value.intValue();
                    }
                    InterfaceC2266021Dfx interfaceC2266021Dfx3 = this.LIZ.LIZJ;
                    if (interfaceC2266021Dfx3 != null && !interfaceC2266021Dfx3.LLLLLL()) {
                        InterfaceC2266021Dfx interfaceC2266021Dfx4 = this.LIZ.LIZJ;
                        if (interfaceC2266021Dfx4 != null && (realView2 = interfaceC2266021Dfx4.getRealView()) != null) {
                            width2 = realView2.getWidth();
                        } else {
                            width2 = 0;
                        }
                    } else {
                        InterfaceC2266021Dfx interfaceC2266021Dfx5 = this.LIZ.LIZJ;
                        if (interfaceC2266021Dfx5 != null && (realView = interfaceC2266021Dfx5.getRealView()) != null) {
                            width = realView.getWidth();
                        } else {
                            width = 0;
                        }
                        width2 = width - iIntValue;
                    }
                    InterfaceC2266021Dfx interfaceC2266021Dfx6 = this.LIZ.LIZJ;
                    if (interfaceC2266021Dfx6 != null && interfaceC2266021Dfx6.getOpenState() == 2) {
                        C2265911Dfm c2265911Dfm2 = (C2265911Dfm) this.LIZIZ.getValue();
                        if (c2265911Dfm2 == null) {
                            return;
                        }
                        c2265911Dfm2.Zp0(new C1681970tlI(PadMultiScreenState.PAD_MULTI_STATE_OPENING, width2, iIntValue, true, 16));
                        return;
                    }
                    InterfaceC2266021Dfx interfaceC2266021Dfx7 = this.LIZ.LIZJ;
                    if (interfaceC2266021Dfx7 == null || interfaceC2266021Dfx7.getOpenState() != 3 || (c2265911Dfm = (C2265911Dfm) this.LIZIZ.getValue()) == null) {
                        return;
                    }
                    c2265911Dfm.Zp0(new C1681970tlI(PadMultiScreenState.PAD_MULTI_STATE_CLOSING, width2, iIntValue, true, 16));
                }

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void LIZJ(View drawerView, boolean z) {
                    String strP0;
                    ITopTabAbility topTabAbility;
                    String strP02;
                    String strP03;
                    FragmentActivity fragmentActivity;
                    C1899850zQi<String, InterfaceC2266061Dg1> c1899850zQi;
                    String strP04;
                    String strP05;
                    Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                    MultiScreenHelperManager multiScreenHelperManager2 = this.LIZ;
                    InterfaceC2266021Dfx interfaceC2266021Dfx = multiScreenHelperManager2.LIZJ;
                    ArrayList arrayList2 = null;
                    if (interfaceC2266021Dfx != null && (c1899850zQi = multiScreenHelperManager2.LIZIZ.p) != null) {
                        Collection<InterfaceC2266061Dg1> collectionValues = c1899850zQi.LIZIZ.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        for (InterfaceC2266061Dg1 interfaceC2266061Dg1 : collectionValues) {
                            if (interfaceC2266061Dg1 != null) {
                                strP04 = interfaceC2266061Dg1.p0();
                            } else {
                                strP04 = null;
                            }
                            InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ = LJIIIIZZ();
                            if (interfaceC2266061Dg1LJIIIIZZ != null) {
                                strP05 = interfaceC2266061Dg1LJIIIIZZ.p0();
                            } else {
                                strP05 = null;
                            }
                            if (!Intrinsics.areEqual(strP04, strP05)) {
                                if (interfaceC2266061Dg1 != null) {
                                    interfaceC2266061Dg1.f0(drawerView, true, true);
                                }
                            } else if (interfaceC2266061Dg1 != null) {
                                interfaceC2266061Dg1.f0(drawerView, interfaceC2266021Dfx.getCloseByInner(), C2265941Dfp.LIZIZ());
                            }
                        }
                    }
                    if (z) {
                        LJIIL(C21600419Yp.LIZIZ(this.LIZ.LIZ));
                    }
                    InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ2 = LJIIIIZZ();
                    boolean zA0 = false;
                    if (interfaceC2266061Dg1LJIIIIZZ2 != null && interfaceC2266061Dg1LJIIIIZZ2.l0() && (fragmentActivity = this.LIZ.LIZ) != null) {
                        C1001703p6.LIZ(fragmentActivity);
                    }
                    MultiScreenHelperManager multiScreenHelperManager3 = this.LIZ;
                    MultiScreenContainerRefactorFragment multiScreenContainerRefactorFragment = multiScreenHelperManager3.LIZIZ;
                    FragmentActivity fragmentActivity2 = multiScreenHelperManager3.LIZ;
                    multiScreenContainerRefactorFragment.getClass();
                    if (fragmentActivity2 != null && (fragmentActivity2 instanceof IMainActivity)) {
                        InterfaceC2266061Dg1 interfaceC2266061Dg12 = multiScreenContainerRefactorFragment.d;
                        if (interfaceC2266061Dg12 != null && interfaceC2266061Dg12.m0()) {
                            multiScreenContainerRefactorFragment.CV();
                            InterfaceC2266061Dg1 interfaceC2266061Dg1WV = multiScreenContainerRefactorFragment.wV();
                            C1899850zQi<String, InterfaceC2266061Dg1> c1899850zQi2 = multiScreenContainerRefactorFragment.p;
                            InterfaceC2266061Dg1 interfaceC2266061Dg13 = multiScreenContainerRefactorFragment.d;
                            if (interfaceC2266061Dg13 != null) {
                                strP03 = interfaceC2266061Dg13.p0();
                            } else {
                                strP03 = null;
                            }
                            c1899850zQi2.LIZJ(strP03);
                            if (interfaceC2266061Dg1WV != null) {
                                multiScreenContainerRefactorFragment.d = interfaceC2266061Dg1WV;
                                InterfaceC2266021Dfx interfaceC2266021Dfx2 = multiScreenContainerRefactorFragment.c;
                                if (interfaceC2266021Dfx2 != null) {
                                    interfaceC2266021Dfx2.LLLLLLIL(interfaceC2266061Dg1WV);
                                }
                                InterfaceC2266021Dfx interfaceC2266021Dfx3 = multiScreenContainerRefactorFragment.c;
                                if (interfaceC2266021Dfx3 != null) {
                                    InterfaceC2266061Dg1 interfaceC2266061Dg14 = multiScreenContainerRefactorFragment.d;
                                    if (interfaceC2266061Dg14 != null) {
                                        zA0 = interfaceC2266061Dg14.a0();
                                    }
                                    interfaceC2266021Dfx3.setSupportHorizontalHalfToFull(zA0);
                                }
                            }
                        }
                        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
                        if (iPadMultiScreenDelegate.LIZ() && iPadMultiScreenDelegate.LJIIJ(fragmentActivity2)) {
                            C109X.LIZLLL("profile_split_screen", "addProfileContainerCallBack, recoverProfileContainerCallbackIfNeed");
                            multiScreenContainerRefactorFragment.uV(fragmentActivity2);
                        }
                    }
                    InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ3 = LJIIIIZZ();
                    if (interfaceC2266061Dg1LJIIIIZZ3 != null) {
                        strP0 = interfaceC2266061Dg1LJIIIIZZ3.p0();
                    } else {
                        strP0 = null;
                    }
                    if (!Intrinsics.areEqual(strP0, "profile_split_container")) {
                        this.LIZ.LIZIZ.d = null;
                    }
                    C1899850zQi<String, InterfaceC2266061Dg1> c1899850zQi3 = this.LIZ.LIZIZ.p;
                    if (c1899850zQi3 != null) {
                        Collection<InterfaceC2266061Dg1> collectionValues2 = c1899850zQi3.LIZIZ.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : collectionValues2) {
                            InterfaceC2266061Dg1 interfaceC2266061Dg15 = (InterfaceC2266061Dg1) obj;
                            if (interfaceC2266061Dg15 != null) {
                                strP02 = interfaceC2266061Dg15.p0();
                            } else {
                                strP02 = null;
                            }
                            if (Intrinsics.areEqual(strP02, "profile_split_container")) {
                                arrayList3.add(obj);
                            }
                        }
                        arrayList2 = arrayList3;
                    }
                    C1899850zQi<String, InterfaceC2266061Dg1> c1899850zQi4 = this.LIZ.LIZIZ.p;
                    if (c1899850zQi4 != null) {
                        ((ArrayList) c1899850zQi4.LIZ).clear();
                        c1899850zQi4.LIZIZ.clear();
                    }
                    if (arrayList2 != null) {
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            InterfaceC2266061Dg1 interfaceC2266061Dg16 = (InterfaceC2266061Dg1) it.next();
                            C1899850zQi<String, InterfaceC2266061Dg1> c1899850zQi5 = this.LIZ.LIZIZ.p;
                            if (c1899850zQi5 != null) {
                                c1899850zQi5.LIZ(interfaceC2266061Dg16.p0(), interfaceC2266061Dg16);
                            }
                        }
                    }
                    C2265911Dfm c2265911Dfm = (C2265911Dfm) this.LIZIZ.getValue();
                    if (c2265911Dfm != null) {
                        c2265911Dfm.Zp0(new C1681970tlI(PadMultiScreenState.PAD_MULTI_STATE_CLOSED, 0, 0, true, 22));
                    }
                    if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() && (topTabAbility = EzHomePage.getTopTabAbility()) != null) {
                        topTabAbility.enableViewPagerPaging(true);
                    }
                    FragmentActivity fragmentActivity3 = this.LIZ.LIZ;
                    if (fragmentActivity3 != null) {
                        AbstractC21647719h2.w.getClass();
                        C565630M0g.LIZ(fragmentActivity3).Ol1("MultiScreenContainerFragment#onDrawerOpened", true);
                    }
                }
            });
            arrayList.add(new AbsMultiScreenHelper(multiScreenHelperManager) { // from class: X.1Dfq
                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void onPause() {
                    C2265891Dfk c2265891DfkLJIIJ = LJIIJ();
                    if (c2265891DfkLJIIJ != null) {
                        c2265891DfkLJIIJ.fl1();
                    }
                }

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void onResume() {
                    C2265891Dfk c2265891DfkLJIIJ = LJIIJ();
                    if (c2265891DfkLJIIJ != null) {
                        c2265891DfkLJIIJ.f4745t = SystemClock.elapsedRealtime();
                    }
                }

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void LJ() {
                    C2265891Dfk c2265891DfkLJIIJ = LJIIJ();
                    if (c2265891DfkLJIIJ != null) {
                        c2265891DfkLJIIJ.u = false;
                    }
                    C2265891Dfk c2265891DfkLJIIJ2 = LJIIJ();
                    if (c2265891DfkLJIIJ2 != null) {
                        c2265891DfkLJIIJ2.v = true;
                    }
                    C2265891Dfk c2265891DfkLJIIJ3 = LJIIJ();
                    if (c2265891DfkLJIIJ3 != null) {
                        c2265891DfkLJIIJ3.fl1();
                        c2265891DfkLJIIJ3.s = 0L;
                    }
                    C2265891Dfk c2265891DfkLJIIJ4 = LJIIJ();
                    if (c2265891DfkLJIIJ4 != null) {
                        c2265891DfkLJIIJ4.f4745t = SystemClock.elapsedRealtime();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(multiScreenHelperManager);
                    Intrinsics.checkNotNullParameter(multiScreenHelperManager, "manager");
                }

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void LIZIZ(int i) {
                    boolean z;
                    Float fValueOf;
                    String strP0;
                    C2265891Dfk c2265891DfkLJIIJ = LJIIJ();
                    if (c2265891DfkLJIIJ != null && c2265891DfkLJIIJ.c == -1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Float fValueOf2 = null;
                    if (z && i == 0) {
                        InterfaceC2266021Dfx interfaceC2266021Dfx = this.LIZ.LIZJ;
                        if (interfaceC2266021Dfx != null) {
                            fValueOf = Float.valueOf(interfaceC2266021Dfx.getOnScreenOffset());
                        } else {
                            fValueOf = null;
                        }
                        if (Intrinsics.areEqual(fValueOf, 0.0f)) {
                            C2265891Dfk c2265891DfkLJIIJ2 = LJIIJ();
                            if (c2265891DfkLJIIJ2 != null) {
                                c2265891DfkLJIIJ2.c = 1;
                            }
                            C2265891Dfk c2265891DfkLJIIJ3 = LJIIJ();
                            if (c2265891DfkLJIIJ3 != null) {
                                InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ = LJIIIIZZ();
                                if (interfaceC2266061Dg1LJIIIIZZ == null || (strP0 = interfaceC2266061Dg1LJIIIIZZ.p0()) == null) {
                                    strP0 = "default";
                                }
                                c2265891DfkLJIIJ3.el1(strP0, "slide");
                                return;
                            }
                            return;
                        }
                    }
                    C2265891Dfk c2265891DfkLJIIJ4 = LJIIJ();
                    if (c2265891DfkLJIIJ4 == null || c2265891DfkLJIIJ4.c != -1 || i != 1) {
                        return;
                    }
                    InterfaceC2266021Dfx interfaceC2266021Dfx2 = this.LIZ.LIZJ;
                    if (interfaceC2266021Dfx2 != null) {
                        fValueOf2 = Float.valueOf(interfaceC2266021Dfx2.getOnScreenOffset());
                    }
                    if (!Intrinsics.areEqual(fValueOf2, 1.0f)) {
                        return;
                    }
                    C2265891Dfk c2265891DfkLJIIJ5 = LJIIJ();
                    if (c2265891DfkLJIIJ5 != null) {
                        c2265891DfkLJIIJ5.c = 0;
                    }
                    C2265891Dfk c2265891DfkLJIIJ6 = LJIIJ();
                    if (c2265891DfkLJIIJ6 == null) {
                        return;
                    }
                    c2265891DfkLJIIJ6.dl1();
                }

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void onDrawerOpened(View drawerView) {
                    String strP0;
                    boolean z;
                    C2265891Dfk c2265891DfkLJIIJ;
                    String strP02;
                    String strP03;
                    long j;
                    InterfaceC2266021Dfx interfaceC2266021Dfx;
                    InterfaceC2266021Dfx interfaceC2266021Dfx2;
                    Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                    String[] strArr = {"profile_split_container", "profile_split_container_comment", "profile_split_container_desc"};
                    InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ = LJIIIIZZ();
                    if (interfaceC2266061Dg1LJIIIIZZ != null) {
                        strP0 = interfaceC2266061Dg1LJIIIIZZ.p0();
                    } else {
                        strP0 = null;
                    }
                    if (ArraysKt___ArraysKt.contains(strArr, strP0) && (interfaceC2266021Dfx = this.LIZ.LIZJ) != null && interfaceC2266021Dfx.LLLLLL() && (interfaceC2266021Dfx2 = this.LIZ.LIZJ) != null && !interfaceC2266021Dfx2.LLLLJ()) {
                        C21649319hI.LIZIZ(this.LIZ.LIZ, LJIIIIZZ());
                    }
                    C2265891Dfk c2265891DfkLJIIJ2 = LJIIJ();
                    if (c2265891DfkLJIIJ2 != null && c2265891DfkLJIIJ2.b) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = 0;
                    String str = "defalut";
                    if (z) {
                        C2265891Dfk c2265891DfkLJIIJ3 = LJIIJ();
                        if (c2265891DfkLJIIJ3 != null) {
                            c2265891DfkLJIIJ3.b = false;
                        }
                        C2265891Dfk c2265891DfkLJIIJ4 = LJIIJ();
                        if (c2265891DfkLJIIJ4 != null) {
                            InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ2 = LJIIIIZZ();
                            if (interfaceC2266061Dg1LJIIIIZZ2 == null || (strP03 = interfaceC2266061Dg1LJIIIIZZ2.p0()) == null) {
                                strP03 = "defalut";
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            C2265891Dfk c2265891DfkLJIIJ5 = LJIIJ();
                            if (c2265891DfkLJIIJ5 != null) {
                                j = c2265891DfkLJIIJ5.h;
                            } else {
                                j = 0;
                            }
                            c2265891DfkLJIIJ4.bl1(jCurrentTimeMillis - j, strP03, "open");
                        }
                    }
                    C2265891Dfk c2265891DfkLJIIJ6 = LJIIJ();
                    if (c2265891DfkLJIIJ6 != null && c2265891DfkLJIIJ6.c == 1 && (c2265891DfkLJIIJ = LJIIJ()) != null) {
                        InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ3 = LJIIIIZZ();
                        if (interfaceC2266061Dg1LJIIIIZZ3 != null && (strP02 = interfaceC2266061Dg1LJIIIIZZ3.p0()) != null) {
                            str = strP02;
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        C2265891Dfk c2265891DfkLJIIJ7 = LJIIJ();
                        if (c2265891DfkLJIIJ7 != null) {
                            j2 = c2265891DfkLJIIJ7.h;
                        }
                        c2265891DfkLJIIJ.bl1(jCurrentTimeMillis2 - j2, str, "slide");
                    }
                    C2265891Dfk c2265891DfkLJIIJ8 = LJIIJ();
                    if (c2265891DfkLJIIJ8 != null) {
                        c2265891DfkLJIIJ8.c = -1;
                    }
                }

                @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
                public final void LIZJ(View drawerView, boolean z) {
                    String strP0;
                    boolean z2;
                    String strP02;
                    String strP03;
                    long j;
                    Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                    String[] strArr = {"profile_split_container", "profile_split_container_comment", "profile_split_container_desc"};
                    InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ = LJIIIIZZ();
                    Fragment fragmentX = null;
                    if (interfaceC2266061Dg1LJIIIIZZ != null) {
                        strP0 = interfaceC2266061Dg1LJIIIIZZ.p0();
                    } else {
                        strP0 = null;
                    }
                    if (ArraysKt___ArraysKt.contains(strArr, strP0)) {
                        FragmentActivity fragmentActivity = this.LIZ.LIZ;
                        InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ2 = LJIIIIZZ();
                        InterfaceC2266021Dfx interfaceC2266021Dfx = this.LIZ.LIZJ;
                        Boolean boolValueOf = Boolean.valueOf(z);
                        if (interfaceC2266061Dg1LJIIIIZZ2 != null) {
                            fragmentX = interfaceC2266061Dg1LJIIIIZZ2.X();
                        }
                        C21649319hI.LIZ(fragmentActivity, fragmentX, interfaceC2266021Dfx, boolValueOf);
                    }
                    C2265891Dfk c2265891DfkLJIIJ = LJIIJ();
                    if (c2265891DfkLJIIJ != null && c2265891DfkLJIIJ.i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    long j2 = 0;
                    String str = "default";
                    if (z2) {
                        C2265891Dfk c2265891DfkLJIIJ2 = LJIIJ();
                        if (c2265891DfkLJIIJ2 != null) {
                            c2265891DfkLJIIJ2.i = false;
                        }
                        C2265891Dfk c2265891DfkLJIIJ3 = LJIIJ();
                        if (c2265891DfkLJIIJ3 != null) {
                            c2265891DfkLJIIJ3.c = -1;
                        }
                        C2265891Dfk c2265891DfkLJIIJ4 = LJIIJ();
                        if (c2265891DfkLJIIJ4 != null) {
                            InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ3 = LJIIIIZZ();
                            if (interfaceC2266061Dg1LJIIIIZZ3 == null || (strP03 = interfaceC2266061Dg1LJIIIIZZ3.p0()) == null) {
                                strP03 = "default";
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            C2265891Dfk c2265891DfkLJIIJ5 = LJIIJ();
                            if (c2265891DfkLJIIJ5 != null) {
                                j = c2265891DfkLJIIJ5.j;
                            } else {
                                j = 0;
                            }
                            c2265891DfkLJIIJ4.al1(jCurrentTimeMillis - j, strP03);
                        }
                    }
                    C2265891Dfk c2265891DfkLJIIJ6 = LJIIJ();
                    if (c2265891DfkLJIIJ6 != null && c2265891DfkLJIIJ6.c == 0) {
                        C2265891Dfk c2265891DfkLJIIJ7 = LJIIJ();
                        if (c2265891DfkLJIIJ7 != null) {
                            c2265891DfkLJIIJ7.k = "slide";
                        }
                        C2265891Dfk c2265891DfkLJIIJ8 = LJIIJ();
                        if (c2265891DfkLJIIJ8 != null) {
                            InterfaceC2266061Dg1 interfaceC2266061Dg1LJIIIIZZ4 = LJIIIIZZ();
                            if (interfaceC2266061Dg1LJIIIIZZ4 != null && (strP02 = interfaceC2266061Dg1LJIIIIZZ4.p0()) != null) {
                                str = strP02;
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            C2265891Dfk c2265891DfkLJIIJ9 = LJIIJ();
                            if (c2265891DfkLJIIJ9 != null) {
                                j2 = c2265891DfkLJIIJ9.j;
                            }
                            c2265891DfkLJIIJ8.al1(jCurrentTimeMillis2 - j2, str);
                        }
                    }
                    C2265891Dfk c2265891DfkLJIIJ10 = LJIIJ();
                    if (c2265891DfkLJIIJ10 != null) {
                        c2265891DfkLJIIJ10.c = -1;
                    }
                }
            });
            multiScreenHelperManager.LJ = true;
        }
        final MultiScreenHelperManager multiScreenHelperManager2 = this.f;
        if (multiScreenHelperManager2 != null) {
            InterfaceC2266021Dfx interfaceC2266021Dfx = multiScreenHelperManager2.LIZJ;
            if (interfaceC2266021Dfx != null) {
                interfaceC2266021Dfx.setMobVM((C2265891Dfk) multiScreenHelperManager2.LJI.getValue());
                interfaceC2266021Dfx.setDataVM((C20317114Va) multiScreenHelperManager2.LJII.getValue());
            }
            InterfaceC2266021Dfx interfaceC2266021Dfx2 = multiScreenHelperManager2.LIZJ;
            if (interfaceC2266021Dfx2 != 0) {
                interfaceC2266021Dfx2.LLLLLIL(new InterfaceC2385491IJs() { // from class: X.1Dfw
                    @Override // X.InterfaceC2385491IJs
                    public final void LJFF(View drawerView) {
                        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                    }

                    @Override // X.InterfaceC2385491IJs
                    public final void LIZ() {
                        InterfaceC2266061Dg1 interfaceC2266061Dg1 = multiScreenHelperManager2.LIZIZ.d;
                        if (interfaceC2266061Dg1 != null) {
                            interfaceC2266061Dg1.LIZ();
                        }
                    }

                    @Override // X.InterfaceC2385491IJs
                    public final boolean LJ() {
                        Fragment fragment;
                        if (FoldUtils.LJI()) {
                            InterfaceC2266061Dg1 interfaceC2266061Dg1 = multiScreenHelperManager2.LIZIZ.d;
                            if (interfaceC2266061Dg1 != null) {
                                fragment = interfaceC2266061Dg1.getFragment();
                            } else {
                                fragment = null;
                            }
                            if (fragment instanceof InterfaceC19384410lr) {
                                return false;
                            }
                            return true;
                        }
                        return true;
                    }

                    @Override // X.InterfaceC2385491IJs
                    public final boolean Y() {
                        InterfaceC2266061Dg1 interfaceC2266061Dg1 = multiScreenHelperManager2.LIZIZ.d;
                        if (interfaceC2266061Dg1 == null || !interfaceC2266061Dg1.Y()) {
                            return false;
                        }
                        return true;
                    }

                    @Override // X.InterfaceC2385491IJs
                    public final boolean LJII() {
                        IMFPageAbility iMFPageAbility;
                        InterfaceC2266061Dg1 interfaceC2266061Dg1 = multiScreenHelperManager2.LIZIZ.d;
                        if (interfaceC2266061Dg1 == null || !Intrinsics.areEqual(interfaceC2266061Dg1.p0(), "profile_split_container") || ((iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) != null && !iMFPageAbility.onFeedPage())) {
                            return false;
                        }
                        return true;
                    }

                    @Override // X.InterfaceC2385491IJs
                    public final void LIZIZ(int i) {
                        List<InterfaceC2266101Dg5> list = multiScreenHelperManager2.LJFF;
                        if (list != null) {
                            Iterator it = ((ArrayList) list).iterator();
                            while (it.hasNext()) {
                                ((InterfaceC2266101Dg5) it.next()).LIZIZ(i);
                            }
                        }
                    }

                    @Override // X.InterfaceC2385491IJs
                    public final boolean dispatchTouchEvent(MotionEvent ev) {
                        Intrinsics.checkNotNullParameter(ev, "ev");
                        View view = (View) multiScreenHelperManager2.LIZLLL.getValue();
                        if (view != null) {
                            return view.dispatchTouchEvent(ev);
                        }
                        return false;
                    }

                    @Override // X.InterfaceC2385491IJs
                    public final void onDrawerOpened(View drawerView) {
                        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                        List<InterfaceC2266101Dg5> list = multiScreenHelperManager2.LJFF;
                        if (list != null) {
                            Iterator<InterfaceC2266101Dg5> it = list.iterator();
                            while (it.hasNext()) {
                                it.next().onDrawerOpened(drawerView);
                            }
                        }
                    }

                    @Override // X.InterfaceC2385491IJs
                    public final void onDrawerStateChanged(int i) {
                        List<InterfaceC2266101Dg5> list = multiScreenHelperManager2.LJFF;
                        if (list != null) {
                            Iterator<InterfaceC2266101Dg5> it = list.iterator();
                            while (it.hasNext()) {
                                it.next().onDrawerStateChanged(i);
                            }
                        }
                    }

                    @Override // X.InterfaceC2385491IJs
                    public final void onOrientationChange(int i) {
                        List<InterfaceC2266101Dg5> list;
                        C2265891Dfk c2265891Dfk = (C2265891Dfk) multiScreenHelperManager2.LJI.getValue();
                        if (c2265891Dfk != null) {
                            c2265891Dfk.u = true;
                        }
                        InterfaceC2266021Dfx interfaceC2266021Dfx3 = multiScreenHelperManager2.LIZJ;
                        if (interfaceC2266021Dfx3 != null && interfaceC2266021Dfx3.getOpenState() == 1 && (list = multiScreenHelperManager2.LJFF) != null) {
                            Iterator it = ((ArrayList) list).iterator();
                            while (it.hasNext()) {
                                ((InterfaceC2266101Dg5) it.next()).onOrientationChange(i);
                            }
                        }
                    }

                    @Override // X.InterfaceC2385491IJs
                    public final void LIZJ(View drawerView, boolean z) {
                        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                        List<InterfaceC2266101Dg5> list = multiScreenHelperManager2.LJFF;
                        if (list != null) {
                            Iterator<InterfaceC2266101Dg5> it = list.iterator();
                            while (it.hasNext()) {
                                it.next().LIZJ(drawerView, z);
                            }
                        }
                    }

                    @Override // X.InterfaceC2385491IJs
                    public final void onDrawerSlide(View drawerView, float f) {
                        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                        List<InterfaceC2266101Dg5> list = multiScreenHelperManager2.LJFF;
                        if (list != null) {
                            Iterator<InterfaceC2266101Dg5> it = list.iterator();
                            while (it.hasNext()) {
                                it.next().onDrawerSlide(drawerView, f);
                            }
                        }
                    }

                    @Override // X.InterfaceC2385491IJs
                    public final void LIZLLL(float f, int i, boolean z, boolean z2) {
                        List<InterfaceC2266101Dg5> list = multiScreenHelperManager2.LJFF;
                        if (list != null) {
                            Iterator it = ((ArrayList) list).iterator();
                            while (it.hasNext()) {
                                ((InterfaceC2266101Dg5) it.next()).LIZLLL(f, i, z, z2);
                            }
                        }
                    }

                    @Override // X.InterfaceC2385491IJs
                    public final boolean LJI(MotionEvent event, float f, float f2, float f3, float f4) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        InterfaceC2266061Dg1 interfaceC2266061Dg1 = multiScreenHelperManager2.LIZIZ.d;
                        if (interfaceC2266061Dg1 != null) {
                            return interfaceC2266061Dg1.c0(event, f, f3, f4);
                        }
                        return true;
                    }
                });
            }
            List<InterfaceC2266101Dg5> list = multiScreenHelperManager2.LJFF;
            if (list != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    ((InterfaceC2266101Dg5) it.next()).LIZ();
                }
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018d  */
    @Override // X.InterfaceC2265901Dfl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void IR(int r12, java.lang.String r13, kotlin.jvm.functions.Function0 r14) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.view.MultiScreenContainerRefactorFragment.IR(int, java.lang.String, kotlin.jvm.functions.Function0):void");
    }
}
