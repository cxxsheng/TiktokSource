package com.ss.android.ugc.aweme.familiar.multitab.ui;

import X.AbstractC21647719h2;
import X.C0M4G;
import X.C1021910cag;
import X.C1024710cfC;
import X.C1025110cfq;
import X.C1025610cge;
import X.C1025620cgf;
import X.C1109900esb;
import X.C112J;
import X.C112K;
import X.C1225180hsX;
import X.C1365220lWP;
import X.C1690660tzJ;
import X.C16ES;
import X.C1BXO;
import X.C1D3Y;
import X.C20638515ie;
import X.C20639115ik;
import X.C21626919dg;
import X.C21635019ez;
import X.C2209831BUc;
import X.C2253821D3h;
import X.C2253891D3o;
import X.C442201h3;
import X.C565630M0g;
import X.C700290RSe;
import X.C788130Up6;
import X.C789840Urr;
import X.C790870UtW;
import X.C972803kR;
import X.C986103ma;
import X.InterfaceC1025670cgk;
import X.InterfaceC1340580ksf;
import X.InterfaceC1658930tA8;
import X.InterfaceC19333810dh;
import X.InterfaceC20637815iX;
import X.InterfaceC2253781D3d;
import X.InterfaceC398340Fcr;
import X.InterfaceC994480bsR;
import android.content.Context;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.api.proxy.IXrtcProxyService;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;
import com.ss.android.ugc.aweme.familiar.friends_story.ui.StoryFlowFragment;
import com.ss.android.ugc.aweme.familiar.multitab.component.FFObdComponent;
import com.ss.android.ugc.aweme.familiar.multitab.component.FFPageReportComponent;
import com.ss.android.ugc.aweme.familiar.multitab.ui.FamiliarFragment;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarCachePreloadService;
import com.ss.android.ugc.aweme.familiar.ui.popview.FamiliarFriendTabTrigger;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.helper.FeedCreateStatisticsHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment;
import com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledFrameLayout;
import com.ss.android.ugc.aweme.feed.widget.CollectionSuccessSnackBarManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class FamiliarFragment extends CommonPageFragment implements InterfaceC1025670cgk, InterfaceC994480bsR, ViewPager.OnPageChangeListener, InterfaceC19333810dh, InterfaceC1658930tA8 {
    public C16ES d;
    public InterfaceC20637815iX e;
    public InterfaceC398340Fcr h;
    public C20638515ie j;
    public boolean k;
    public Job l;
    public C21635019ez n;
    public Map<Integer, View> c = new LinkedHashMap();
    public int f = -1;
    public String g = "click";

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9748m = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 179));
    public final C2253821D3h o = new DataSetObserver() { // from class: X.1D3h
        @Override // android.database.DataSetObserver
        public final void onChanged() {
            this.LIZ.AV();
            FlippableViewPager flippableViewPagerXV = this.LIZ.xV();
            if (flippableViewPagerXV != null) {
                final FamiliarFragment familiarFragment = this.LIZ;
                TimonTransmit.android_view_View_post(flippableViewPagerXV, new Runnable() { // from class: X.1D3i
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C20638515ie c20638515ie = familiarFragment.j;
                        if (c20638515ie != null) {
                            c20638515ie.LIZJ();
                        }
                    }
                });
            }
        }
    };

    @Override // X.InterfaceC1025670cgk
    public final void Nv(String latestTab) {
        Intrinsics.checkNotNullParameter(latestTab, "latestTab");
    }

    @Override // X.C1BXO
    public final void TB() {
    }

    @Override // X.InterfaceC994480bsR
    public final String f1() {
        return "FeedFamiliarFragment";
    }

    @Override // X.C1BXO
    public final String g() {
        return "homepage_familiar_container";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/familiar/multitab/ui/FamiliarFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FamiliarFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC1025670cgk
    public final void setEnterMethod(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
    }

    @Override // X.C1BXO
    public final void Gs() {
        boolean z = vV() instanceof StoryFlowFragment;
    }

    @Override // X.C1BXO
    public final Fragment LLILII() {
        return vV();
    }

    @Override // X.C1BXO
    public final View d() {
        InterfaceC20637815iX interfaceC20637815iX = this.e;
        if (interfaceC20637815iX != null) {
            return interfaceC20637815iX.d();
        }
        return null;
    }

    @Override // X.C1BXO
    public final boolean f() {
        if (TiktokSkinHelper.isNightMode()) {
            return false;
        }
        return e();
    }

    @Override // X.C1BXO
    public final String Gv() {
        FlippableViewPager flippableViewPagerXV;
        String strLJJ;
        if (isViewValid() && (flippableViewPagerXV = xV()) != null) {
            int currentItem = flippableViewPagerXV.getCurrentItem();
            C16ES c16es = this.d;
            if (c16es != null && (strLJJ = c16es.LJJ(currentItem)) != null) {
                return strLJJ;
            }
        }
        return "friend_moment";
    }

    @Override // X.InterfaceC1658930tA8
    public final boolean PA0() {
        C1BXO c1bxo;
        ActivityResultCaller activityResultCallerVV = vV();
        if ((activityResultCallerVV instanceof C1BXO) && (c1bxo = (C1BXO) activityResultCallerVV) != null) {
            return c1bxo.e();
        }
        return true;
    }

    @Override // X.C1BXO
    public final Aweme getCurrentAweme() {
        C1BXO c1bxo;
        ActivityResultCaller activityResultCallerVV = vV();
        if (!(activityResultCallerVV instanceof InterfaceC1025670cgk) || (c1bxo = (C1BXO) activityResultCallerVV) == null) {
            return null;
        }
        return c1bxo.getCurrentAweme();
    }

    @Override // X.C1BXO
    public final String getEnterFrom() {
        C1BXO c1bxo;
        String enterFrom;
        ActivityResultCaller activityResultCallerVV = vV();
        if (!(activityResultCallerVV instanceof C1BXO) || (c1bxo = (C1BXO) activityResultCallerVV) == null || (enterFrom = c1bxo.getEnterFrom()) == null) {
            return "homepage_familiar";
        }
        return enterFrom;
    }

    @Override // X.InterfaceC1025670cgk
    public final IFeedViewHolder getViewHolder() {
        InterfaceC1025670cgk interfaceC1025670cgk;
        ActivityResultCaller activityResultCallerVV = vV();
        if (!(activityResultCallerVV instanceof InterfaceC1025670cgk) || (interfaceC1025670cgk = (InterfaceC1025670cgk) activityResultCallerVV) == null) {
            return null;
        }
        return interfaceC1025670cgk.getViewHolder();
    }

    @Override // X.InterfaceC2253781D3d
    public final boolean jD() {
        InterfaceC2253781D3d interfaceC2253781D3d;
        if (!isViewValid()) {
            return false;
        }
        ActivityResultCaller activityResultCallerVV = vV();
        if (!(activityResultCallerVV instanceof InterfaceC2253781D3d) || (interfaceC2253781D3d = (InterfaceC2253781D3d) activityResultCallerVV) == null || !interfaceC2253781D3d.jD()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1658930tA8
    public final boolean kA() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i11)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final Fragment vV() {
        FlippableViewPager flippableViewPagerXV;
        if (!isViewValid() || (flippableViewPagerXV = xV()) == null) {
            return null;
        }
        int currentItem = flippableViewPagerXV.getCurrentItem();
        C16ES c16es = this.d;
        if (c16es == null) {
            return null;
        }
        return c16es.getFragment(currentItem);
    }

    public final FlippableViewPager xV() {
        View view = getView();
        if (view != null) {
            return (FlippableViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.viewpager);
        }
        return null;
    }

    @Override // X.C1BXO
    public final boolean e() {
        FlippableViewPager flippableViewPagerXV;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (!isViewValid() || ((flippableViewPagerXV = xV()) != null && flippableViewPagerXV.getChildCount() == 0)) {
            return false;
        }
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i11)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
            return true;
        }
        return PA0();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearMultiTabLifecycleOwner: ");
        sb.append(this);
        StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(C1025110cfq.LIZ, this)) {
            C1025110cfq.LIZ = null;
        }
        C788130Up6.LIZ.getClass();
        C788130Up6.LJIIJJI(this);
        C21635019ez c21635019ez = this.n;
        if (c21635019ez != null) {
            c21635019ez.LJI(State.ON_DESTROY, null, null);
        }
        this.n = null;
    }

    @Override // X.InterfaceC1658930tA8
    public final void rw0() {
        if (!isViewValid()) {
            return;
        }
        InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            bottomTabAbility.e31();
        }
        if (!TiktokSkinHelper.isNightMode()) {
            if (f()) {
                ViewUtils.LJIIIZ(getActivity());
            } else {
                C1225180hsX.LIZ(getActivity());
            }
        }
    }

    public final void AV() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        InterfaceC20637815iX interfaceC20637815iX;
        View view = getView();
        if (view == null) {
            return;
        }
        C16ES c16es = this.d;
        if (c16es != null && (interfaceC20637815iX = this.e) != null) {
            FlippableViewPager flippableViewPagerXV = xV();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ztr);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            interfaceC20637815iX.B0(flippableViewPagerXV, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, c16es);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h7b);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.zus);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(4);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, R.id.zut);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        C16ES c16es2 = this.d;
        if (c16es2 != null && c16es2.getCount() == 1 && C442201h3.LIZ()) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        } else {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                return;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC19333810dh
    public final void LLJL() {
        if (!FamiliarTabService.INSTANCE.baseService().LLIILZL()) {
            return;
        }
        CrashlyticsWrapper.log(4, "FamiliarSearchMode", "FamiliarFragment exitSearchMode");
        this.k = false;
        wV("FamiliarFragment#exitSearchMode", true);
        InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            bottomTabAbility.i81("FamiliarFragment", true);
        }
        InterfaceC20637815iX interfaceC20637815iX = this.e;
        if (interfaceC20637815iX != null) {
            interfaceC20637815iX.LLJL();
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // X.InterfaceC1658930tA8
    public final void Z1() {
        IPinchViewModel pinchViewModel;
        boolean z = false;
        if (!this.k) {
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            if (!feedPinchService.isPinchStableView(getContext(), getEnterFrom()) && !FamiliarFeedService.INSTANCE.isSlidesGalleryMode(getActivity(), getEnterFrom()) && !feedPinchService.getSpeedService().LIZ() && ((pinchViewModel = feedPinchService.getPinchViewModel(getActivity(), getEnterFrom())) == null || !pinchViewModel.XA0())) {
                z = true;
            }
        }
        FlippableViewPager flippableViewPagerXV = xV();
        if (flippableViewPagerXV != null) {
            flippableViewPagerXV.LJJJJI(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        List<ViewPager.OnPageChangeListener> list;
        C986103ma.LIZ("FamiliarFragment", "onDestroyView");
        super.onDestroyView();
        Job job = this.l;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.l = null;
        FlippableViewPager flippableViewPagerXV = xV();
        if (flippableViewPagerXV != null && (list = flippableViewPagerXV.V1) != null) {
            ((ArrayList) list).clear();
        }
        C16ES c16es = this.d;
        if (c16es != null) {
            c16es.unregisterDataSetObserver(this.o);
        }
        this.j = null;
        this.d = null;
        InterfaceC20637815iX interfaceC20637815iX = this.e;
        if (interfaceC20637815iX != null) {
            interfaceC20637815iX.onDestroyView();
        }
        this.e = null;
        ((LinkedHashMap) this.c).clear();
        C21635019ez c21635019ez = this.n;
        if (c21635019ez != null) {
            c21635019ez.LJI(State.ON_DESTROY_VIEW, null, null);
        }
    }

    public final void uV() {
        Object next;
        String str;
        C16ES c16es = this.d;
        if (c16es != null) {
            Iterator<T> it = c16es.a.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C1365220lWP) next).LIZIZ, "friend_list")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1365220lWP c1365220lWP = (C1365220lWP) next;
            if (c1365220lWP != null) {
                C1025610cge c1025610cge = C1025610cge.LIZ;
                c1025610cge.getClass();
                if (Intrinsics.areEqual(C1025610cge.LJFF.LIZ(c1025610cge, C1025610cge.LIZIZ[0]), "0")) {
                    str = "找朋友";
                } else {
                    str = "朋友";
                }
                if (!Intrinsics.areEqual(c1365220lWP.LIZ, str)) {
                    c1365220lWP.LIZ = str;
                    View view = getView();
                    if (view != null) {
                        InterfaceC20637815iX interfaceC20637815iX = this.e;
                        if (interfaceC20637815iX != null) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ztr);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                            interfaceC20637815iX.A0((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h7b), R.id.zus).setVisibility(4);
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC19333810dh
    public final void w0() {
        if (!FamiliarTabService.INSTANCE.baseService().LLIILZL()) {
            return;
        }
        CrashlyticsWrapper.log(4, "FamiliarSearchMode", "FamiliarFragment enterSearchMode");
        this.k = true;
        wV("FamiliarFragment#enterSearchMode", false);
        InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            bottomTabAbility.i81("FamiliarFragment", false);
        }
        InterfaceC20637815iX interfaceC20637815iX = this.e;
        if (interfaceC20637815iX != null) {
            interfaceC20637815iX.w0();
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // X.InterfaceC2253781D3d
    public final void Qt(int i) {
        InterfaceC2253781D3d interfaceC2253781D3d;
        if (!isViewValid()) {
            return;
        }
        ActivityResultCaller activityResultCallerVV = vV();
        if ((activityResultCallerVV instanceof InterfaceC2253781D3d) && (interfaceC2253781D3d = (InterfaceC2253781D3d) activityResultCallerVV) != null) {
            interfaceC2253781D3d.Qt(i);
        }
    }

    @Override // X.C1BXO
    public final void handlePageStop(boolean z) {
        C1BXO c1bxo;
        if (!isViewValid()) {
            return;
        }
        ActivityResultCaller activityResultCallerVV = vV();
        if ((activityResultCallerVV instanceof C1BXO) && (c1bxo = (C1BXO) activityResultCallerVV) != null) {
            c1bxo.handlePageStop(false);
        }
    }

    @Override // X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ params) {
        InterfaceC1025670cgk interfaceC1025670cgk;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!isViewValid()) {
            return;
        }
        ActivityResultCaller activityResultCallerVV = vV();
        if ((activityResultCallerVV instanceof InterfaceC1025670cgk) && (interfaceC1025670cgk = (InterfaceC1025670cgk) activityResultCallerVV) != null) {
            interfaceC1025670cgk.handlePauseP(params);
        }
    }

    @Override // X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ params) {
        InterfaceC1025670cgk interfaceC1025670cgk;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!isViewValid()) {
            return;
        }
        ActivityResultCaller activityResultCallerVV = vV();
        if ((activityResultCallerVV instanceof InterfaceC1025670cgk) && (interfaceC1025670cgk = (InterfaceC1025670cgk) activityResultCallerVV) != null) {
            interfaceC1025670cgk.handleResumeP(params);
        }
    }

    @Override // X.InterfaceC2253781D3d
    public final boolean nf(boolean z) {
        InterfaceC2253781D3d interfaceC2253781D3d;
        if (!isViewValid()) {
            return false;
        }
        ActivityResultCaller activityResultCallerVV = vV();
        if (!(activityResultCallerVV instanceof InterfaceC2253781D3d) || (interfaceC2253781D3d = (InterfaceC2253781D3d) activityResultCallerVV) == null) {
            return false;
        }
        return interfaceC2253781D3d.nf(false);
    }

    @Override // X.InterfaceC1658930tA8
    public final void oa0(String uids) {
        Intrinsics.checkNotNullParameter(uids, "uids");
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putString("top_user_ids", uids);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FeedCreateStatisticsHelper.LJ(this, "onAttach");
        super.onAttach(context);
        FeedCreateStatisticsHelper.LIZLLL(this, "onAttach");
    }

    public final void CV(int i) {
        String strLJJ;
        IXrtcProxyService iXrtcProxyServiceLJJIJ = XrtcProxyServiceImpl.LJJIJ();
        if (iXrtcProxyServiceLJJIJ.LIZ()) {
            C16ES c16es = this.d;
            if (c16es != null) {
                strLJJ = c16es.LJJ(i);
            } else {
                strLJJ = null;
            }
            iXrtcProxyServiceLJJIJ.LJJI(getCurrentAweme(), Intrinsics.areEqual(strLJJ, "friend_moment"));
        }
    }

    public final void EV(int i) {
        String strLJJ;
        C16ES c16es = this.d;
        Fragment fragment = null;
        if (c16es != null) {
            strLJJ = c16es.LJJ(i);
        } else {
            strLJJ = null;
        }
        if (Intrinsics.areEqual(strLJJ, "friend_list")) {
            C16ES c16es2 = this.d;
            if (c16es2 != null) {
                fragment = c16es2.getFragment(i);
            }
            FragmentActivity activity = getActivity();
            if (activity != null && (fragment instanceof LifecycleOwner)) {
                PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, activity, fragment), FamiliarFriendTabTrigger.LIZ);
            }
        }
        CV(i);
    }

    @Override // X.C1BXO
    public final void hV(String tabName) {
        C16ES c16es;
        int iLJJI;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        if (isViewValid() && (c16es = this.d) != null && (iLJJI = c16es.LJJI(tabName)) >= 0) {
            this.g = "change_tab";
            FV(this, iLJJI, false, false, 14);
        }
    }

    @Override // X.C1BXO
    public final void handlePageResume(boolean z) {
        C1BXO c1bxo;
        if (!isViewValid()) {
            return;
        }
        ActivityResultCaller activityResultCallerVV = vV();
        if ((activityResultCallerVV instanceof C1BXO) && (c1bxo = (C1BXO) activityResultCallerVV) != null) {
            c1bxo.handlePageResume(z);
        }
        C21635019ez c21635019ez = this.n;
        if (c21635019ez != null) {
            c21635019ez.LJI(State.ON_HANDLE_PAGE_RESUME, null, null);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        FeedFamiliarFragment feedFamiliarFragment;
        if (i == 1) {
            this.g = "slide";
            Fragment fragmentVV = vV();
            if ((fragmentVV instanceof FeedFamiliarFragment) && (feedFamiliarFragment = (FeedFamiliarFragment) fragmentVV) != null && feedFamiliarFragment.isViewValid()) {
                feedFamiliarFragment.TV().tryDismissViewHolderGuide();
            }
        }
        C1025620cgf.LIZIZ.setValue(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        C986103ma.LIZ("FamiliarFragment", "onCreate");
        FeedCreateStatisticsHelper.LJ(this, "onCreate");
        super.onCreate(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMultiTabLifecycleOwner: ");
        sb.append(this);
        StringBuilderCache.release(sb);
        C1025110cfq.LIZ = this;
        FeedCreateStatisticsHelper.LIZLLL(this, "onCreate");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BaseComponentGroup<ViewModel>() { // from class: X.03kP
            {
                LIZ(new FFPageReportComponent());
                if (C19362310iI.LIZIZ.LJIILIIL()) {
                    LIZ(new FFObdComponent());
                }
            }
        });
        C789840Urr.LIZ(arrayList);
        C21635019ez c21635019ez = new C21635019ez(arrayList);
        this.n = c21635019ez;
        c21635019ez.LIZJ(this, "FamiliarFragment");
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC1658930tA8.class, this, fragmentActivityRequireActivity);
        C21635019ez c21635019ez2 = this.n;
        if (c21635019ez2 != null) {
            c21635019ez2.LJI(State.ON_CREATE, null, null);
        }
    }

    @Subscribe
    public final void onFamiliarTabDestroy(C2253891D3o c2253891D3o) {
        FlippableViewPager flippableViewPagerXV;
        int iLJJI;
        C700290RSe.LIZIZ("on familiarTabDestroy Event! prepare remove all children fragment");
        C16ES c16es = this.d;
        if (c16es != null && (flippableViewPagerXV = xV()) != null) {
            if (StoryExpManager.LIZ()) {
                iLJJI = c16es.LJJI("friends_story");
            } else {
                iLJJI = c16es.LJJI("friend_moment");
            }
            Fragment fragment = c16es.getFragment(iLJJI);
            if (fragment != null) {
                c16es.destroyItem((ViewGroup) flippableViewPagerXV, iLJJI, (Object) fragment);
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.remove(fragment);
                fragmentTransactionBeginTransaction.commit();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on familiarTabDestroy Event! delete pos = ");
                sb.append(iLJJI);
                C700290RSe.LIZIZ(StringBuilderCache.release(sb));
            }
        }
        C700290RSe.LIZIZ("on familiarTabDestroy Event! already remove all children fragment");
    }

    @Subscribe
    public final void onFollowPublishVideoEvent(C1024710cfC c1024710cfC) {
        AbsFragment absFragment;
        FragmentActivity activity;
        C21626919dg c21626919dgLIZ;
        C1021910cag c1021910cag;
        int iLJJI;
        if (c1024710cfC == null || !getUserVisibleHint() || c1024710cfC.LIZ == null || (vV() instanceof FeedFamiliarFragment)) {
            return;
        }
        Fragment fragmentVV = vV();
        if (fragmentVV instanceof FeedFamiliarFragment) {
            absFragment = (AbsFragment) fragmentVV;
        } else {
            absFragment = null;
        }
        if ((absFragment == null || !absFragment.isViewValid()) && (activity = getActivity()) != null && (c21626919dgLIZ = C0M4G.LIZ(activity)) != null && (c1021910cag = c21626919dgLIZ.b) != null) {
            c1021910cag.LIZ = c1024710cfC.LIZ;
        }
        C16ES c16es = this.d;
        if (c16es != null) {
            iLJJI = c16es.LJJI("friend_moment");
        } else {
            iLJJI = -1;
        }
        FV(this, iLJJI, false, false, 14);
    }

    public final void zV(final int i) {
        ActivityResultCaller fragment;
        C16ES c16es = this.d;
        String strLJJ = null;
        if (c16es != null && (fragment = c16es.getFragment(i)) != null) {
            if (fragment instanceof InterfaceC1025670cgk) {
                ((C1BXO) fragment).handlePageResume(false);
                InterfaceC1025670cgk interfaceC1025670cgk = (InterfaceC1025670cgk) fragment;
                C16ES c16es2 = this.d;
                if (c16es2 != null) {
                    strLJJ = c16es2.LJJ(this.f);
                }
                interfaceC1025670cgk.Nv(C1109900esb.LIZIZ(strLJJ));
                interfaceC1025670cgk.setEnterMethod(this.g);
                interfaceC1025670cgk.handleResumeP(new C1690660tzJ(3, 2, 0));
                return;
            }
            return;
        }
        FlippableViewPager flippableViewPagerXV = xV();
        if (flippableViewPagerXV == null) {
            return;
        }
        TimonTransmit.android_view_View_post(flippableViewPagerXV, new Runnable() { // from class: X.1D3l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.zV(i);
            }
        });
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        String strLJJ;
        String strLJJ2;
        FeedFamiliarFragment feedFamiliarFragment;
        ViewGroup viewGroup;
        String strLJJ3;
        C16ES c16es = this.d;
        Fragment fragment = null;
        if (c16es != null) {
            strLJJ = c16es.LJJ(i);
        } else {
            strLJJ = null;
        }
        ((C972803kR) this.f9748m.getValue()).b.setValue(strLJJ);
        C16ES c16es2 = this.d;
        if (c16es2 != null) {
            strLJJ2 = c16es2.LJJ(i);
        } else {
            strLJJ2 = null;
        }
        C1025620cgf.LIZ.setValue(strLJJ2);
        CollectionSuccessSnackBarManager.a.LIZJ();
        InterfaceC20637815iX interfaceC20637815iX = this.e;
        if (interfaceC20637815iX != null) {
            View view = getView();
            if (view != null) {
                viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ztr);
            } else {
                viewGroup = null;
            }
            C16ES c16es3 = this.d;
            if (c16es3 == null || (strLJJ3 = c16es3.LJJ(i)) == null) {
                strLJJ3 = "";
            }
            interfaceC20637815iX.y0(viewGroup, i, strLJJ3);
        }
        EV(i);
        BV(i, Integer.valueOf(this.f), this.g);
        int i2 = this.f;
        C16ES c16es4 = this.d;
        if (c16es4 != null) {
            fragment = c16es4.getFragment(i2);
        }
        if (fragment instanceof InterfaceC1025670cgk) {
            ((C1BXO) fragment).handlePageStop(false);
            ((InterfaceC1025670cgk) fragment).handlePauseP(new C1690660tzJ(3, 2, 0));
            if ((fragment instanceof FeedFamiliarFragment) && (feedFamiliarFragment = (FeedFamiliarFragment) fragment) != null && feedFamiliarFragment.isViewValid()) {
                feedFamiliarFragment.TV().tryDismissViewHolderGuide();
            }
        }
        zV(i);
        this.f = i;
        rw0();
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        InterfaceC1025670cgk interfaceC1025670cgk;
        C790870UtW c790870UtW;
        Fragment fragment;
        Bundle arguments;
        super.setUserVisibleHint(z);
        String strLJJ = null;
        if (vV() != null) {
            this.g = "change_tab";
            if (!z) {
                int i = this.f;
                C16ES c16es = this.d;
                if (c16es != null) {
                    strLJJ = c16es.LJJ(i);
                }
                C1109900esb.LIZJ("change_tab", strLJJ);
            } else {
                String curTabType = Gv();
                C1025610cge.LIZ.getClass();
                Intrinsics.checkNotNullParameter(curTabType, "curTabType");
                String str = C1025610cge.LIZJ;
                C1025610cge.LIZJ = null;
                if (Intrinsics.areEqual(str, "push") || Intrinsics.areEqual(str, "publish_landing") || Intrinsics.areEqual(str, "push_people")) {
                    c790870UtW = new C790870UtW("friend_moment", false);
                } else if (Intrinsics.areEqual(str, "recommend_push")) {
                    c790870UtW = new C790870UtW("friend_recommend", true);
                } else {
                    Boolean bool = C1025610cge.LIZLLL;
                    C1025610cge.LIZLLL = null;
                    if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        if (C1D3Y.LIZ() == FamiliarDotType.TRUE_DOT_UNREAD) {
                            c790870UtW = new C790870UtW("friend_moment", C1025610cge.LJ);
                        }
                        EV(this.f);
                        BV(this.f, null, this.g);
                    } else {
                        if (C20639115ik.LIZIZ.shouldForceSwitchToFriendsFeed()) {
                            c790870UtW = new C790870UtW("friend_moment", false);
                        }
                        EV(this.f);
                        BV(this.f, null, this.g);
                    }
                }
                hV(c790870UtW.LIZ);
                C16ES c16es2 = this.d;
                if (c16es2 != null && (fragment = c16es2.b.get(c16es2.LJJI("friend_recommend"), null)) != null && (arguments = fragment.getArguments()) != null) {
                    arguments.putBoolean("need_refresh", true);
                }
                if (c790870UtW.LIZIZ) {
                    nf(false);
                }
                if (Intrinsics.areEqual(c790870UtW.LIZ, curTabType)) {
                    BV(this.f, null, this.g);
                    CV(this.f);
                }
            }
        }
        Fragment fragmentVV = vV();
        if (fragmentVV != null) {
            fragmentVV.setUserVisibleHint(z);
        }
        if (z) {
            ActivityResultCaller activityResultCallerVV = vV();
            if ((activityResultCallerVV instanceof InterfaceC1025670cgk) && (interfaceC1025670cgk = (InterfaceC1025670cgk) activityResultCallerVV) != null) {
                interfaceC1025670cgk.setEnterMethod(this.g);
            }
        }
        InterfaceC20637815iX interfaceC20637815iX = this.e;
        if (interfaceC20637815iX != null) {
            interfaceC20637815iX.setUserVisibleHint(z);
        }
    }

    public final void wV(String str, boolean z) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Z1();
        AbstractC21647719h2.w.getClass();
        C565630M0g.LIZ(activity).Ol1(str, z);
        C565630M0g.LIZ(activity).i.setValue(Boolean.valueOf(!z));
    }

    @Override // X.InterfaceC1658930tA8
    public final void fu(int i, int i2) {
        if (getView() == null) {
            return;
        }
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.c).get(Integer.valueOf(R.id.h7b));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h7b)) != null) {
                this.c.put(Integer.valueOf(R.id.h7b), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
        }
        VisibilityControlledFrameLayout visibilityControlledFrameLayout = (VisibilityControlledFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (visibilityControlledFrameLayout != null) {
            visibilityControlledFrameLayout.LIZLLL(i, i2, false, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x013a  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r16, android.os.Bundle r17) throws java.lang.NoSuchMethodException, android.content.res.Resources.NotFoundException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.multitab.ui.FamiliarFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        ((C972803kR) this.f9748m.getValue()).a.setValue(new Triple<>(Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2)));
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FeedCreateStatisticsHelper.LJ(this, "onCreateView");
        IFamiliarCachePreloadService iFamiliarCachePreloadServiceCachePreloadService = FamiliarTabService.INSTANCE.cachePreloadService();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        View viewLJIIIZ = iFamiliarCachePreloadServiceCachePreloadService.LJIIIZ(R.layout.__res_0x7f0d1067, contextRequireContext);
        FeedCreateStatisticsHelper.LIZLLL(this, "onCreateView");
        return viewLJIIIZ;
    }

    public final void BV(int i, Integer num, String enterMethod) {
        boolean z;
        String strLJJ;
        String strLJJ2;
        C16ES c16es;
        if (!Intrinsics.areEqual(enterMethod, "click") && !Intrinsics.areEqual(enterMethod, "slide")) {
            z = false;
        } else {
            z = true;
        }
        C16ES c16es2 = this.d;
        String str = null;
        if (c16es2 != null) {
            strLJJ = c16es2.LJJ(i);
        } else {
            strLJJ = null;
        }
        if (num != null && z && (c16es = this.d) != null) {
            strLJJ2 = c16es.LJJ(num.intValue());
        } else {
            strLJJ2 = null;
        }
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (strLJJ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C1109900esb.LIZ.put(strLJJ, Long.valueOf(System.currentTimeMillis()));
            int iHashCode = strLJJ.hashCode();
            if (iHashCode != -1825315135) {
                if (iHashCode != -77666213) {
                    if (iHashCode == 1388007839 && strLJJ.equals("friend_list")) {
                        str = "enter_friends_list";
                    }
                } else if (strLJJ.equals("friend_recommend")) {
                    str = "enter_friend_recommend_tab";
                }
            } else if (strLJJ.equals("friend_moment")) {
                str = "enter_friends_post";
            }
            String strLIZIZ = C1109900esb.LIZIZ(strLJJ2);
            if (str != null) {
                C1109900esb.LIZ(str, enterMethod, strLIZIZ, linkedHashMap);
            }
        }
        C1109900esb.LIZJ(enterMethod, strLJJ2);
    }

    public static void FV(FamiliarFragment familiarFragment, int i, boolean z, boolean z2, int i2) {
        InterfaceC2253781D3d interfaceC2253781D3d;
        int i3 = 0;
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        if ((i2 & 8) != 0) {
            i3 = 2;
        }
        MutableLiveData<String> mutableLiveData = ((C972803kR) familiarFragment.f9748m.getValue()).c;
        C16ES c16es = familiarFragment.d;
        String strLJJ = null;
        if (c16es != null) {
            strLJJ = c16es.LJJ(i);
        }
        mutableLiveData.setValue(strLJJ);
        FlippableViewPager flippableViewPagerXV = familiarFragment.xV();
        if (flippableViewPagerXV != null) {
            flippableViewPagerXV.LJJJ(i, z);
        }
        if (z2 && familiarFragment.jD()) {
            ActivityResultCaller activityResultCallerVV = familiarFragment.vV();
            if ((activityResultCallerVV instanceof InterfaceC2253781D3d) && (interfaceC2253781D3d = (InterfaceC2253781D3d) activityResultCallerVV) != null) {
                interfaceC2253781D3d.Qt(i3);
            }
        }
    }
}
