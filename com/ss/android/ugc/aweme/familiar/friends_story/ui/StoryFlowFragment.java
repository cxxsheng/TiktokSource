package com.ss.android.ugc.aweme.familiar.friends_story.ui;

import X.AbstractC1023460cdB;
import X.AbstractC1025220cg1;
import X.AbstractC1025520cgV;
import X.C05KS;
import X.C1009790cH8;
import X.C1019740cXB;
import X.C1023700cdZ;
import X.C1023860cdp;
import X.C1023910cdu;
import X.C1023990ce2;
import X.C1024710cfC;
import X.C1025110cfq;
import X.C1025370cgG;
import X.C1025430cgM;
import X.C1025440cgN;
import X.C1025580cgb;
import X.C118Y;
import X.C2254131D4m;
import X.C783010Ugq;
import X.C788130Up6;
import X.C860380XiL;
import X.InterfaceC1017920cUF;
import X.InterfaceC1025590cgc;
import X.InterfaceC1512505pI;
import X.InterfaceC202449143g;
import X.InterfaceC986203mb;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.familiar.friends_story.logic.StoryListLogicWrapper;
import com.ss.android.ugc.aweme.familiar.friends_story.presenter.StoryFlowFetchPresenter;
import com.ss.android.ugc.aweme.familiar.friends_story.service.StoryFlowServiceImpl;
import com.ss.android.ugc.aweme.familiar.friends_story.ui.StoryFlowFragment;
import com.ss.android.ugc.aweme.familiar.friends_story.ui.view.StoryFlowEmptyView;
import com.ss.android.ugc.aweme.familiar.friends_story.vm.StoryFragmentViewModel;
import com.ss.android.ugc.aweme.familiar.service.IStoryFlowService;
import com.ss.android.ugc.aweme.familiar.story.StoryFlowPageState;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel;
import com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType;
import com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes17.dex */
public final class StoryFlowFragment extends AbstractC1025220cg1 {
    public static final /* synthetic */ int I = 0;
    public final Lazy A;
    public InterfaceC202449143g B;
    public final Lazy C;
    public final Lazy D;
    public InterfaceC1025590cgc E;
    public final Lazy F;
    public Job G;
    public String H;
    public RecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public View f9742m;
    public View n;
    public View o;
    public DmtStatusView p;
    public DoubleBallSwipeRefreshLayout q;
    public AbstractC1025520cgV r;
    public final StoryFlowFetchPresenter s = new StoryFlowFetchPresenter();

    /* renamed from: t, reason: collision with root package name */
    public boolean f9743t;
    public final IStoryFlowService u;
    public StoryFlowEmptyView v;
    public final C1025430cgM w;
    public Job x;
    public boolean y;
    public C1025370cgG z;

    @Override // X.C118Y
    public final boolean GG(Aweme aweme) {
        return true;
    }

    @Override // X.AbstractC1025220cg1, X.C1BXO
    public final void Gs() {
    }

    @Override // X.AbstractC1025220cg1, X.C1BXO
    public final Aweme getCurrentAweme() {
        return null;
    }

    @Override // X.C118Y
    public final int getCurrentPos() {
        return 0;
    }

    @Override // X.AbstractC1025220cg1, X.C1B2O
    public final String getEnterFrom() {
        return "homepage_familiar";
    }

    @Override // X.C118Y
    public final Fragment getFragment() {
        return this;
    }

    @Override // X.AbstractC1025220cg1, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/familiar/friends_story/ui/StoryFlowFragment";
    }

    @Override // X.AbstractC1025220cg1, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "StoryFlowFragment";
    }

    @Override // X.C118Y
    public final Aweme yv(int i) {
        return null;
    }

    @Override // X.InterfaceC1023510cdG
    public final void hk1() {
        HV(StoryFlowPageState.CONTENT);
    }

    @Override // X.AbstractC1025220cg1, X.C0XH9
    public final void showLoadEmpty() {
        this.f9743t = false;
        d40(true);
    }

    public final StoryFragmentViewModel CV() {
        return (StoryFragmentViewModel) this.D.getValue();
    }

    public final StoryListLogicWrapper EV() {
        return (StoryListLogicWrapper) this.F.getValue();
    }

    public final C1023990ce2 FV() {
        return (C1023990ce2) this.C.getValue();
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Job job = this.x;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.v = null;
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        EV().LJFF();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        EV().LJI();
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EV().LIZJ();
        C1025370cgG c1025370cgG = this.z;
        if (c1025370cgG != null) {
            c1025370cgG.LJFF = null;
        }
        this.z = null;
        this.s.getClass();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        EV().LIZLLL();
        C1025370cgG c1025370cgG = this.z;
        if (c1025370cgG != null) {
            c1025370cgG.LIZLLL = false;
            c1025370cgG.LIZJ = false;
            c1025370cgG.LIZIZ(false);
        }
    }

    public final void BV() {
        int screenWidth;
        Context context = getContext();
        if (context == null) {
            return;
        }
        if (C860380XiL.LIZ()) {
            screenWidth = C860380XiL.LIZJ();
        } else {
            screenWidth = UIUtils.getScreenWidth(context);
        }
        int iMax = Math.max((screenWidth - this.u.getFlowContainerWidth(context)) / 2, 0);
        CV().getClass();
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            recyclerView.setPadding(iMax, 0, iMax, 0);
        }
        DmtStatusView dmtStatusView = this.p;
        if (dmtStatusView != null) {
            dmtStatusView.setPadding(iMax, 0, iMax, 0);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.q;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setNestedScrollingEnabled(true);
        }
        if (!this.y) {
            nf(false);
            this.y = true;
        }
        EV().LJ();
        C1025370cgG c1025370cgG = this.z;
        if (c1025370cgG != null) {
            c1025370cgG.LIZ();
        }
    }

    public StoryFlowFragment() {
        IStoryFlowService iStoryFlowServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IStoryFlowService.class, false);
        if (serviceFromMap != null) {
            iStoryFlowServiceLIZ = (IStoryFlowService) serviceFromMap;
        } else {
            iStoryFlowServiceLIZ = StoryFlowServiceImpl.LIZ();
        }
        this.u = iStoryFlowServiceLIZ;
        this.w = new C1025430cgM();
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 354));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 355));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 222));
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 353));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean GV() {
        if (this.f9743t) {
            return true;
        }
        AbstractC1025520cgV abstractC1025520cgV = this.r;
        if (abstractC1025520cgV != null) {
            abstractC1025520cgV.showLoadMoreLoading();
        }
        this.f9743t = true;
        StoryFlowFetchPresenter storyFlowFetchPresenter = this.s;
        List items = ((AbstractC1023460cdB) this.s.getModel()).getItems();
        this.s.getClass();
        Boolean boolValueOf = Boolean.valueOf(FullFeedFamiliarFetchPresenter.LJJJLL());
        C2254131D4m.LIZ.getClass();
        return storyFlowFetchPresenter.sendRequest(4, new C1023860cdp(2, 0L, 0, items, null, null, 0, null, 0, null, boolValueOf, C2254131D4m.LIZIZ(), false, null, null, 1036278));
    }

    @Override // X.C118Y
    public final void Xm(Aweme aweme) {
        InterfaceC1025590cgc interfaceC1025590cgc = this.E;
        if (interfaceC1025590cgc != null) {
            interfaceC1025590cgc.onPause();
        }
    }

    @Override // X.AbstractC1025220cg1, X.InterfaceC1023630cdS
    public final void onItemChanged(int i) {
        AbstractC1025520cgV abstractC1025520cgV = this.r;
        if (abstractC1025520cgV != null) {
            abstractC1025520cgV.notifyItemChanged(i);
        }
    }

    @Override // X.AbstractC1025220cg1, X.InterfaceC1023630cdS
    public final void onItemDeleted(int i) {
        AbstractC1025520cgV abstractC1025520cgV = this.r;
        if (abstractC1025520cgV != null) {
            abstractC1025520cgV.notifyItemRemoved(i);
        }
    }

    @Override // X.AbstractC1025220cg1, X.InterfaceC1025670cgk
    public final void setEnterMethod(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.H = enterMethod;
    }

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        this.B = interfaceC202449143g;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.q;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setOnSwipeChangeListener(interfaceC202449143g);
        }
    }

    @Override // X.AbstractC1025220cg1, X.C1B2O
    public final void handlePageResume(boolean z) {
        C1025370cgG c1025370cgG;
        if (BaseMainPageExperimentHelper.LIZ() && (c1025370cgG = this.z) != null) {
            c1025370cgG.LIZ();
        }
    }

    @Override // X.C118Y
    public final void iM(Aweme aweme) {
        InterfaceC1025590cgc interfaceC1025590cgc = this.E;
        if (interfaceC1025590cgc != null) {
            interfaceC1025590cgc.onResume(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        C1025370cgG c1025370cgG = this.z;
        if (c1025370cgG != null) {
            c1025370cgG.LIZLLL = true;
            c1025370cgG.LIZIZ(!z);
        }
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        C1025370cgG c1025370cgG = this.z;
        if (c1025370cgG != null) {
            c1025370cgG.LIZJ = true;
            c1025370cgG.LIZIZ(z);
        }
    }

    @Override // X.InterfaceC1023510cdG
    public final void d40(boolean z) {
        Job job = this.G;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.G = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new StoryFlowFragment$prepareEmptyViewAndShow$1(this, z, null), 3, null);
    }

    @Override // X.AbstractC1025220cg1, X.C1B2O
    public final void handlePageStop(boolean z) {
        C1025370cgG c1025370cgG;
        if (BaseMainPageExperimentHelper.LIZ() && (c1025370cgG = this.z) != null) {
            c1025370cgG.LIZLLL = false;
            c1025370cgG.LIZJ = false;
            c1025370cgG.LIZIZ(false);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        BV();
        InterfaceC986203mb interfaceC986203mb = this.w.LIZLLL;
        if (interfaceC986203mb != null) {
            interfaceC986203mb.q81(newConfig);
        }
    }

    @Override // X.AbstractC1025220cg1, X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        AbstractC1025520cgV abstractC1025520cgV = this.r;
        if (abstractC1025520cgV != null) {
            abstractC1025520cgV.setShowFooter(true);
        }
        this.f9743t = false;
        FV().e.setValue(3);
        Context context = getContext();
        if (context != null) {
            DmtToast.makeNeutralToast(context, R.string.__res_0x7f11865b).show();
        }
    }

    @Override // X.AbstractC1025220cg1, X.InterfaceC2253781D3d
    public final void Qt(int i) {
        C1024710cfC c1024710cfC;
        if ((i == 10 && (c1024710cfC = (C1024710cfC) EventBus.getDefault().getStickyEvent(C1024710cfC.class)) != null && Intrinsics.areEqual(c1024710cfC.LJ, "FAMILIAR")) || !isViewValid()) {
            return;
        }
        StoryFlowFetchPresenter storyFlowFetchPresenter = this.s;
        String strLIZ = C1023910cdu.LIZ(Integer.valueOf(i));
        storyFlowFetchPresenter.getClass();
        if (!TextUtils.isEmpty(strLIZ)) {
            storyFlowFetchPresenter.b = strLIZ;
        }
        if (i != 1 && i != 2) {
            nf(false);
        } else {
            nf(true);
        }
        C1023910cdu.LJFF(null, Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        int iIntValue;
        super.onCreate(bundle);
        C1025430cgM c1025430cgM = this.w;
        c1025430cgM.LIZIZ = this;
        c1025430cgM.LIZ = this;
        c1025430cgM.LIZJ = getActivity();
        c1025430cgM.LJI = this.s;
        c1025430cgM.LJII = "homepage_familiar";
        c1025430cgM.LJIIIIZZ = 22;
        c1025430cgM.LJIIIZ = this.H;
        c1025430cgM.LJIIJ = "homepage_familiar";
        FeedParam feedParam = new FeedParam();
        feedParam.setEnterFrom(c1025430cgM.LJII);
        Integer num = c1025430cgM.LJIIIIZZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        feedParam.setPageType(iIntValue);
        feedParam.setEventType(c1025430cgM.LJIIJ);
        feedParam.setEnterMethodValue(c1025430cgM.LJIIIZ);
        c1025430cgM.LJIIJJI = feedParam;
        EV().LIZ();
        C1025370cgG c1025370cgG = new C1025370cgG();
        this.z = c1025370cgG;
        c1025370cgG.LJFF = new ALambdaS907S0100000_23(this, 367);
        C1025110cfq.LJII(this);
    }

    @Override // X.AbstractC1025220cg1, X.C0XH9
    public final void showLoadError(Exception exc) {
        if (FV().cF()) {
            FV().e.setValue(19);
            HV(StoryFlowPageState.ERROR);
            return;
        }
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.q;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setRefreshing(false);
        }
        AbstractC1025520cgV abstractC1025520cgV = this.r;
        if (abstractC1025520cgV != null) {
            abstractC1025520cgV.setShowFooter(true);
        }
        FV().e.setValue(3);
        Context context = getContext();
        if (context == null) {
            return;
        }
        DmtToast.makeNeutralToast(context, R.string.__res_0x7f11865b).show();
    }

    public final void HV(StoryFlowPageState storyFlowPageState) {
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.q;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setRefreshing(false);
        }
        int i = C1025440cgN.LIZ[storyFlowPageState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            RecyclerView recyclerView = this.l;
                            if (recyclerView != null) {
                                recyclerView.setVisibility(8);
                            }
                            DmtStatusView dmtStatusView = this.p;
                            if (dmtStatusView != null) {
                                dmtStatusView.setVisibility(8);
                            }
                            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = this.q;
                            if (doubleBallSwipeRefreshLayout2 != null) {
                                doubleBallSwipeRefreshLayout2.setEnabled(false);
                                return;
                            }
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    RecyclerView recyclerView2 = this.l;
                    if (recyclerView2 != null) {
                        recyclerView2.setVisibility(8);
                    }
                    DmtStatusView dmtStatusView2 = this.p;
                    if (dmtStatusView2 != null) {
                        dmtStatusView2.showError();
                    }
                    DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout3 = this.q;
                    if (doubleBallSwipeRefreshLayout3 == null) {
                        return;
                    }
                    doubleBallSwipeRefreshLayout3.setEnabled(false);
                    return;
                }
                RecyclerView recyclerView3 = this.l;
                if (recyclerView3 != null) {
                    recyclerView3.setVisibility(8);
                }
                DmtStatusView dmtStatusView3 = this.p;
                if (dmtStatusView3 != null) {
                    dmtStatusView3.showEmpty();
                }
                DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout4 = this.q;
                if (doubleBallSwipeRefreshLayout4 == null) {
                    return;
                }
                doubleBallSwipeRefreshLayout4.setEnabled(true);
                return;
            }
            RecyclerView recyclerView4 = this.l;
            if (recyclerView4 != null) {
                recyclerView4.setVisibility(8);
            }
            DmtStatusView dmtStatusView4 = this.p;
            if (dmtStatusView4 != null) {
                dmtStatusView4.showLoading();
            }
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout5 = this.q;
            if (doubleBallSwipeRefreshLayout5 == null) {
                return;
            }
            doubleBallSwipeRefreshLayout5.setEnabled(false);
            return;
        }
        RecyclerView recyclerView5 = this.l;
        if (recyclerView5 != null) {
            recyclerView5.setVisibility(0);
        }
        DmtStatusView dmtStatusView5 = this.p;
        if (dmtStatusView5 != null) {
            dmtStatusView5.setVisibility(8);
        }
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout6 = this.q;
        if (doubleBallSwipeRefreshLayout6 == null) {
            return;
        }
        doubleBallSwipeRefreshLayout6.setEnabled(true);
    }

    @Override // X.AbstractC1025220cg1, X.C1B2O
    public final boolean nf(boolean z) {
        if (!AccountProxyService.userService().isLogin()) {
            showLoadEmpty();
            C1009790cH8.LIZ(true, true);
            return false;
        }
        FV().c.setValue(Boolean.TRUE);
        if (!FV().cF()) {
            RecyclerView recyclerView = this.l;
            if (recyclerView != null) {
                recyclerView.scrollToPosition(0);
            }
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.q;
            if (doubleBallSwipeRefreshLayout != null) {
                doubleBallSwipeRefreshLayout.setRefreshing(true);
            }
        }
        CV().e = System.currentTimeMillis();
        C2254131D4m c2254131D4m = C2254131D4m.LIZ;
        FamiliarFeedStashType familiarFeedStashType = FamiliarFeedStashType.NONE;
        c2254131D4m.getClass();
        C2254131D4m.LJFF(familiarFeedStashType, "resume_enter");
        InterfaceC1025590cgc interfaceC1025590cgc = this.E;
        if (interfaceC1025590cgc != null) {
            interfaceC1025590cgc.onPause();
        }
        FV().e.setValue(17);
        return this.s.sendRequest(1, new C1023860cdp(0, 0L, 7, null, null, null, 0, null, 0, null, null, C2254131D4m.LIZIZ(), false, null, null, 1038330));
    }

    @Override // X.AbstractC1025220cg1, X.InterfaceC1023630cdS
    public final void onItemInserted(List<FamiliarFeed> list, int i) {
        AbstractC1025520cgV abstractC1025520cgV = this.r;
        if (abstractC1025520cgV != null) {
            abstractC1025520cgV.notifyItemInserted(i);
        }
    }

    @Override // X.InterfaceC1023510cdG
    public final void Eu(List<FamiliarFeed> list, boolean z) {
        this.f9743t = false;
        if (list == null) {
            return;
        }
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.q;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setRefreshing(false);
        }
        onLoadMoreResult(list, z);
        FV().c.setValue(Boolean.valueOf(z));
        if (list.isEmpty()) {
            FV().e.setValue(4);
        } else {
            FV().e.setValue(2);
        }
    }

    @Override // X.AbstractC1025220cg1, X.C0XH9
    public final void onLoadLatestResult(List<FamiliarFeed> list, boolean z) {
        AbstractC1025520cgV abstractC1025520cgV;
        int size = 0;
        this.f9743t = false;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.q;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setRefreshing(false);
        }
        FV().c.setValue(Boolean.valueOf(z));
        FV().e.setValue(2);
        if (!z && (abstractC1025520cgV = this.r) != null) {
            abstractC1025520cgV.LLLLLLLLLL();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadLatestResult list size: ");
        if (list != null) {
            size = list.size();
        }
        sb.append(size);
        sb.append(" hasMore:");
        sb.append(z);
        C1023700cdZ.LIZ("StoryListFragment", StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1025220cg1, X.C0XH9
    public final void onLoadMoreResult(List<FamiliarFeed> list, boolean z) {
        int size = 0;
        this.f9743t = false;
        AbstractC1025520cgV abstractC1025520cgV = this.r;
        if (abstractC1025520cgV != null) {
            abstractC1025520cgV.LLLLZI(list);
        }
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.q;
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setRefreshing(false);
        }
        FV().c.setValue(Boolean.valueOf(z));
        FV().e.setValue(2);
        if (!z) {
            AbstractC1025520cgV abstractC1025520cgV2 = this.r;
            if (abstractC1025520cgV2 != null) {
                abstractC1025520cgV2.LLLLLLLLLL();
            }
        } else {
            AbstractC1025520cgV abstractC1025520cgV3 = this.r;
            if (abstractC1025520cgV3 != null) {
                abstractC1025520cgV3.resetLoadMoreState();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadMoreResult list size: ");
        if (list != null) {
            size = list.size();
        }
        sb.append(size);
        sb.append(" hasMore:");
        sb.append(z);
        C1023700cdZ.LIZ("StoryListFragment", StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1025220cg1, X.C0XH9
    public final void onRefreshResult(List<FamiliarFeed> list, boolean z) {
        int size = 0;
        if (!((BaseFamiliarModel) this.s.mModel).LJJLIIIJJI()) {
            HV(StoryFlowPageState.CONTENT);
        } else {
            d40(false);
        }
        AbstractC1025520cgV abstractC1025520cgV = this.r;
        if (abstractC1025520cgV != null) {
            abstractC1025520cgV.setData(list);
        }
        InterfaceC1025590cgc interfaceC1025590cgc = this.E;
        if (interfaceC1025590cgc != null) {
            interfaceC1025590cgc.LIZ();
        }
        InterfaceC1025590cgc interfaceC1025590cgc2 = this.E;
        if (interfaceC1025590cgc2 != null) {
            interfaceC1025590cgc2.onResume(true);
        }
        FV().c.setValue(Boolean.valueOf(z));
        FV().e.setValue(18);
        AbstractC1025520cgV abstractC1025520cgV2 = this.r;
        if (abstractC1025520cgV2 != null) {
            abstractC1025520cgV2.setShowFooter(true);
        }
        if (!z) {
            AbstractC1025520cgV abstractC1025520cgV3 = this.r;
            if (abstractC1025520cgV3 != null) {
                abstractC1025520cgV3.LLLLLLLLLL();
            }
        } else {
            AbstractC1025520cgV abstractC1025520cgV4 = this.r;
            if (abstractC1025520cgV4 != null) {
                abstractC1025520cgV4.resetLoadMoreState();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefreshResult list size: ");
        if (list != null) {
            size = list.size();
        }
        sb.append(size);
        sb.append(" hasMore:");
        sb.append(z);
        C1023700cdZ.LIZ("StoryListFragment", StringBuilderCache.release(sb));
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Context context;
        MutableLiveData mutableLiveDataRc0;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout;
        View view2;
        View view3;
        View view4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        StoryFlowFetchPresenter storyFlowFetchPresenter = this.s;
        storyFlowFetchPresenter.getClass();
        storyFlowFetchPresenter.LJJ(this);
        storyFlowFetchPresenter.LJJJJL(this);
        this.s.bindModel(new FamiliarFeedModel() { // from class: X.0cd5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel
            public final boolean LJJLIIIJJI() {
                List<FamiliarFeed> items;
                FamiliarFeedList familiarFeedList;
                List<FamiliarFeed> items2;
                FamiliarFeedList familiarFeedList2 = (FamiliarFeedList) this.mData;
                if (familiarFeedList2 != null && (items = familiarFeedList2.getItems()) != null && !items.isEmpty() && ((familiarFeedList = (FamiliarFeedList) this.mData) == null || (items2 = familiarFeedList.getItems()) == null || items2.size() != 1 || !LJJLIIIJLLLLLLLZ())) {
                    return false;
                }
                return true;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel
            public final boolean LJJLIIIJLLLLLLLZ() {
                List<FamiliarFeed> items;
                FamiliarFeedList familiarFeedList = (FamiliarFeedList) this.mData;
                if (familiarFeedList != null && (items = familiarFeedList.getItems()) != null) {
                    for (Object obj : items) {
                        if (((FamiliarFeed) obj).l == 0) {
                            if (obj != null) {
                                return true;
                            }
                            return false;
                        }
                    }
                    return false;
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel, X.AbstractC1023460cdB
            public final /* bridge */ /* synthetic */ boolean deleteItem(Object obj) {
                return deleteItem((FamiliarFeed) obj);
            }

            @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel
            /* renamed from: LJLJLLL */
            public final boolean deleteItem(FamiliarFeed familiarFeed) {
                int iIndexOf;
                Boolean boolValueOf;
                if (CollectionUtils.isEmpty(getItems()) || CollectionUtils.isEmpty(getItems())) {
                    return false;
                }
                List<FamiliarFeed> items = getItems();
                if (items != null) {
                    iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends FamiliarFeed>) items, familiarFeed);
                } else {
                    iIndexOf = -1;
                }
                List<FamiliarFeed> items2 = getItems();
                if (items2 != null) {
                    boolValueOf = Boolean.valueOf(TypeIntrinsics.asMutableCollection(items2).remove(familiarFeed));
                } else {
                    boolValueOf = null;
                }
                if (iIndexOf >= 0) {
                    for (InterfaceC410620Fwf interfaceC410620Fwf : this.mNotifyListeners) {
                        if (interfaceC410620Fwf != null && (interfaceC410620Fwf instanceof InterfaceC1023640cdT)) {
                            ((InterfaceC1023640cdT) interfaceC410620Fwf).onItemDeleted(iIndexOf);
                        }
                    }
                }
                if (boolValueOf == null) {
                    return false;
                }
                return boolValueOf.booleanValue();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel, com.ss.android.ugc.aweme.mvp.TetrisBaseListModel, X.AbstractC1023460cdB
            public final void loadMoreList(Object... params) {
                long cursor;
                int level;
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.length > 1) {
                    Object obj = params[1];
                    if (obj instanceof C1023860cdp) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.api.FamiliarFeedParam");
                        C1023860cdp c1023860cdp = (C1023860cdp) obj;
                        FamiliarFeedList familiarFeedList = (FamiliarFeedList) this.mData;
                        if (familiarFeedList != null) {
                            cursor = familiarFeedList.getCursor();
                        } else {
                            cursor = 0;
                        }
                        FamiliarFeedList familiarFeedList2 = (FamiliarFeedList) this.mData;
                        if (familiarFeedList2 != null) {
                            level = familiarFeedList2.getLevel();
                        } else {
                            level = 7;
                        }
                        LJLLILLLL(C1023860cdp.LIZ(c1023860cdp, 0, cursor, level, null, 0, 0, null, 0, null, 2, null, null, 1015801));
                    }
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel, com.ss.android.ugc.aweme.mvp.TetrisBaseListModel, X.AbstractC1023460cdB
            public final void refreshList(Object... params) {
                String aid;
                List<FamiliarFeed> items;
                BaseFlowFeed baseFlowFeed;
                Aweme aweme;
                Intrinsics.checkNotNullParameter(params, "params");
                FamiliarFeedList familiarFeedList = (FamiliarFeedList) this.mData;
                if (familiarFeedList != null && (items = familiarFeedList.getItems()) != null && (baseFlowFeed = (BaseFlowFeed) CollectionsKt___CollectionsKt.getOrNull(items, 0)) != null && (aweme = baseFlowFeed.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                LJLIIIL(aid);
                C1682410tm0.LIZLLL.storeInt("once_show_times", 0);
                if (params.length > 1) {
                    Object obj = params[1];
                    if (obj instanceof C1023860cdp) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.api.FamiliarFeedParam");
                        LJLLILLLL(C1023860cdp.LIZ((C1023860cdp) obj, 0, 0L, 7, null, 0, 0, null, 0, null, 2, null, null, 1015801));
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel, X.AbstractC1023460cdB
            public final /* bridge */ /* synthetic */ boolean insertItem(Object obj, int i) {
                return insertItem(i, (FamiliarFeed) obj);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel
            /* renamed from: LJZL */
            public final boolean insertItem(int i, FamiliarFeed familiarFeed) {
                if (familiarFeed == null) {
                    return false;
                }
                ((FamiliarFeedList) this.mData).LJJLIIIJLJLI(i, familiarFeed);
                for (InterfaceC410620Fwf interfaceC410620Fwf : this.mNotifyListeners) {
                    if (interfaceC410620Fwf != null && (interfaceC410620Fwf instanceof InterfaceC1023640cdT)) {
                        ((InterfaceC1023640cdT) interfaceC410620Fwf).onItemInserted(LJLLJ(), i);
                    }
                }
                LJJLIIJ("insertItem");
                return true;
            }
        });
        this.l = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h_l);
        FpsMonitorFactory.Companion.create("homepage_familiar_story_flow").startRecyclerView(this.l);
        this.f9742m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._00y_res_0x7f0aafb6);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h_8_res_0x7f0a391e);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bottom_space);
        this.q = (DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h_k);
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h_m);
        this.p = dmtStatusView;
        if (dmtStatusView == null || (context = dmtStatusView.getContext()) == null) {
            context = getContext();
        }
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 1996));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Context context2 = getContext();
        if (context2 != null) {
            StoryFlowEmptyView storyFlowEmptyView = new StoryFlowEmptyView(context2, new C783010Ugq(this));
            storyFlowEmptyView.LIZ();
            this.v = storyFlowEmptyView;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        StoryFlowEmptyView storyFlowEmptyView2 = this.v;
        if (storyFlowEmptyView2 != null) {
            builderCreateDefaultBuilder.setEmptyView(storyFlowEmptyView2);
        }
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        DmtStatusView dmtStatusView2 = this.p;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
        }
        DmtStatusView dmtStatusView3 = this.p;
        if (dmtStatusView3 != null) {
            dmtStatusView3.setVisibility(8);
        }
        if (IPadCommonServiceDelegate.INSTANCE.isPad() || IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            BV();
        }
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("top_space") && (view4 = this.f9742m) != null) {
            ALambdaS907S0100000_23 aLambdaS907S0100000_23 = new ALambdaS907S0100000_23(this, 363);
            ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams);
            aLambdaS907S0100000_23.invoke(layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams);
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && arguments2.containsKey("familiar_page_top_bar_space") && (view3 = this.n) != null) {
            ALambdaS907S0100000_23 aLambdaS907S0100000_232 = new ALambdaS907S0100000_23(this, 364);
            ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2);
            aLambdaS907S0100000_232.invoke(layoutParams2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams2);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null && arguments3.containsKey("bottom_space") && (view2 = this.o) != null) {
            ALambdaS907S0100000_23 aLambdaS907S0100000_233 = new ALambdaS907S0100000_23(this, 365);
            ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3);
            aLambdaS907S0100000_233.invoke(layoutParams3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams3);
        }
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            InterfaceC1025590cgc storyScrollStateManager = this.u.getStoryScrollStateManager(recyclerView, this, this.w);
            this.E = storyScrollStateManager;
            AbstractC1025520cgV storyFlowAdapter = this.u.getStoryFlowAdapter(this, storyScrollStateManager);
            this.r = storyFlowAdapter;
            if (storyFlowAdapter != null) {
                storyFlowAdapter.LLLLZLL(this.w);
                storyFlowAdapter.o = new InterfaceC1512505pI() { // from class: X.0cgR
                    @Override // X.InterfaceC1512505pI
                    public final void loadMore() {
                        this.a.GV();
                    }
                };
                this.u.getStoryFlowViewHolderRegister(storyFlowAdapter).LIZ();
            }
            recyclerView.addOnScrollListener(new C1019740cXB(recyclerView, new InterfaceC1017920cUF() { // from class: X.0cgO
                @Override // X.InterfaceC1017920cUF
                public final void handleHasMore(boolean z) {
                }

                @Override // X.InterfaceC1017920cUF
                public final void preload() {
                    StoryFlowFragment storyFlowFragment = this.a;
                    if (!storyFlowFragment.f9743t) {
                        storyFlowFragment.GV();
                    }
                }

                @Override // X.InterfaceC1017920cUF
                public final boolean hasMore() {
                    Boolean value = this.a.FV().c.getValue();
                    if (value != null) {
                        return value.booleanValue();
                    }
                    return true;
                }
            }, 6));
            IStoryFlowService iStoryFlowService = this.u;
            RecyclerView recyclerView2 = this.l;
            Context context3 = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            recyclerView.setLayoutManager(iStoryFlowService.getStoryFlowLayoutManager(recyclerView2, context3));
            recyclerView.setAdapter(this.r);
            final InterfaceC1025590cgc interfaceC1025590cgc = this.E;
            recyclerView.setItemAnimator(new DefaultItemAnimator(interfaceC1025590cgc) { // from class: X.0cgZ
                public final InterfaceC1025590cgc LJIIL;

                {
                    this.LJIIL = interfaceC1025590cgc;
                }

                @Override // androidx.recyclerview.widget.SimpleItemAnimator
                public final void onAddFinished(RecyclerView.ViewHolder viewHolder) {
                    super.onAddFinished(viewHolder);
                    InterfaceC1025590cgc interfaceC1025590cgc2 = this.LJIIL;
                    if (interfaceC1025590cgc2 != null) {
                        interfaceC1025590cgc2.onResume(false);
                    }
                }

                @Override // androidx.recyclerview.widget.SimpleItemAnimator
                public final void onRemoveFinished(RecyclerView.ViewHolder viewHolder) {
                    super.onRemoveFinished(viewHolder);
                    InterfaceC1025590cgc interfaceC1025590cgc2 = this.LJIIL;
                    if (interfaceC1025590cgc2 != null) {
                        interfaceC1025590cgc2.onResume(false);
                    }
                }

                @Override // androidx.recyclerview.widget.SimpleItemAnimator
                public final void onChangeFinished(RecyclerView.ViewHolder viewHolder, boolean z) {
                    super.onChangeFinished(viewHolder, z);
                    InterfaceC1025590cgc interfaceC1025590cgc2 = this.LJIIL;
                    if (interfaceC1025590cgc2 != null) {
                        interfaceC1025590cgc2.onResume(false);
                    }
                }
            });
        }
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = this.q;
        if (doubleBallSwipeRefreshLayout2 != null) {
            doubleBallSwipeRefreshLayout2.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.0cgQ
                @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    this.a.nf(true);
                }
            });
        }
        InterfaceC202449143g interfaceC202449143g = this.B;
        if (interfaceC202449143g != null && (doubleBallSwipeRefreshLayout = this.q) != null) {
            doubleBallSwipeRefreshLayout.setOnSwipeChangeListener(interfaceC202449143g);
        }
        C1025430cgM c1025430cgM = this.w;
        c1025430cgM.LIZ = this;
        c1025430cgM.LIZJ = getActivity();
        c1025430cgM.LIZLLL = FV();
        c1025430cgM.LJ = CV();
        c1025430cgM.LJI = this.s;
        c1025430cgM.LJFF = (C1025580cgb) this.A.getValue();
        C1023990ce2 c1023990ce2FV = FV();
        c1023990ce2FV.getClass();
        c1023990ce2FV.a = this.l;
        StoryFlowFetchPresenter presenter = this.s;
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        c1023990ce2FV.b = presenter;
        CV().c = this;
        HV(StoryFlowPageState.LOADING);
        this.x = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new StoryFlowFragment$loadLocalStashedList$1(this, null), 3, null);
        InterfaceC986203mb interfaceC986203mb = this.w.LIZLLL;
        if (interfaceC986203mb != null && (mutableLiveDataRc0 = interfaceC986203mb.rc0()) != null) {
            mutableLiveDataRc0.observe(this, new C05KS(new ALambdaS907S0100000_23(this, 366)));
        }
        this.y = false;
        C788130Up6.LIZ.getClass();
        C788130Up6.LIZ(C118Y.class, this, this);
        EV().LJII(view);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1095, viewGroup, false);
        EV().LIZIZ();
        C1025370cgG c1025370cgG = this.z;
        if (c1025370cgG != null) {
            c1025370cgG.LIZIZ = true;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
