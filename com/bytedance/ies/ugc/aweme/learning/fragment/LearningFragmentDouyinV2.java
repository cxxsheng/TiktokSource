package com.bytedance.ies.ugc.aweme.learning.fragment;

import X.C0LNW;
import X.C0XIN;
import X.C1075160dyZ;
import X.C10FX;
import X.C112J;
import X.C112K;
import X.C1360010lO0;
import X.C14HE;
import X.C18NZ;
import X.C1AH4;
import X.C1AH7;
import X.C1AHK;
import X.C1AHL;
import X.C1AHM;
import X.C1AHP;
import X.C1AHQ;
import X.C1AHR;
import X.C1AI0;
import X.C2180991AHe;
import X.C920003bv;
import X.InterfaceC202384140t;
import X.InterfaceC202449143g;
import X.InterfaceC2181201AHz;
import X.InterfaceC714370RtQ;
import X.InterfaceC831440Wcl;
import X.InterfaceC994470bsQ;
import Y.ACallableS8S0200100_38;
import Y.AConsumerS133S0100000_46;
import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.core.view.KeyEventDispatcher;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.learning.experiment.LearningFeedVideoCardExperiment;
import com.bytedance.ies.ugc.aweme.learning.manager.LearningFeedFirstDataManager;
import com.bytedance.ies.ugc.aweme.learning.presenter.LearningContainerPresenter;
import com.bytedance.ies.ugc.aweme.learning.presenter.LearningRefreshPresenter;
import com.bytedance.ies.ugc.aweme.learning.presenter.LearningStatusPresenter;
import com.bytedance.ies.ugc.aweme.learning.utils.mob.ILearningLaunchStatistics;
import com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob;
import com.bytedance.ies.ugc.aweme.learning.view.CustomFrameLayout;
import com.bytedance.ies.ugc.aweme.learning.view.LearningRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.xtab.guidemanager.EnterLearnPageTrigger;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LearningFragmentDouyinV2 extends LearningBaseFeedFragment implements InterfaceC202384140t, InterfaceC994470bsQ, LazyFragmentPagerAdapter.Laziable, InterfaceC2181201AHz, InterfaceC831440Wcl, InterfaceC714370RtQ {
    public final C1AHM A;
    public final int B;
    public final Lazy C;
    public final Lazy D;
    public final AObjectS182S0100000_46 E;
    public boolean F;
    public final Lazy G;
    public Map<Integer, View> s = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public boolean f7735t;
    public boolean u;
    public boolean v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final C2180991AHe z;

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
    }

    @Override // X.InterfaceC831440Wcl
    public final void Rn() {
    }

    @Override // X.InterfaceC994470bsQ
    public final String getChannelName() {
        return "learn";
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.fragment.LearningBaseFeedFragment, com.bytedance.ies.ugc.aweme.learning.base.BaseFeedQuickFragment, X.C10FU, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/learning/fragment/LearningFragmentDouyinV2";
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.fragment.LearningBaseFeedFragment, com.bytedance.ies.ugc.aweme.learning.base.BaseFeedQuickFragment, X.C10FU, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LearningFragmentDouyinV2";
    }

    @Override // X.InterfaceC994470bsQ
    public final boolean isDarkMode() {
        return false;
    }

    @Override // X.InterfaceC994470bsQ
    public final boolean l3() {
        throw null;
    }

    @Override // X.InterfaceC2181201AHz
    public final void onRefresh() {
    }

    @Override // X.InterfaceC994470bsQ
    public final /* synthetic */ void s(String str, String str2) {
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.base.BaseFeedQuickFragment
    public final List<QUIModule> subModules() {
        return null;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.fragment.LearningBaseFeedFragment
    public final AObjectS182S0100000_46 EV() {
        return this.E;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.base.BaseFeedQuickFragment
    public final int getLayoutId() {
        return this.B;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.fragment.LearningBaseFeedFragment
    public final C1AHQ BV() {
        return (C1AHQ) this.D.getValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.fragment.LearningBaseFeedFragment
    public final C1AHP CV() {
        return (C1AHP) this.C.getValue();
    }

    public final ILearningLaunchStatistics FV() {
        return (ILearningLaunchStatistics) this.y.getValue();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        boolean z = true;
        this.u = true;
        if (!this.v) {
            z = false;
        }
        HV(z);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.u = false;
        HV(false);
        FV().LJIIJJI(false);
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.base.BaseFeedQuickFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        AccountProxyService.userService().removeUserChangeListener(this.z);
        ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(this.A);
        KeyEventDispatcher.Component activity = getActivity();
        if (activity != null && (activity instanceof IMainActivity)) {
            ((C0XIN) activity).unRegisterActivityOnKeyDownListener(this);
        }
        ((LinkedHashMap) this.s).clear();
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.1AHe] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.1AHM] */
    public LearningFragmentDouyinV2() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS344S0000000_46.get$arr$(35));
        this.x = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 80));
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(34));
        this.z = new IAccountUserService.IAccountUserChangeListener() { // from class: X.1AHe
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "LearningFragmentDouyinV2";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                this.a.CV().b.setValue(C1AHJ.LIZIZ);
                LearningMob.LJI("user_login");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                this.a.CV().b.setValue(C1AHJ.LIZIZ);
                LearningMob.LJI("user_exit");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                this.a.CV().b.setValue(C1AHJ.LIZIZ);
            }
        };
        this.A = new C18NZ() { // from class: X.1AHM
            @Override // X.C18NZ
            public final void LJJLL(boolean z) {
                if (!z) {
                    this.a.CV().b.setValue(C1AHJ.LIZIZ);
                }
            }
        };
        this.B = R.layout.__res_0x7f0d2165;
        this.C = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 83));
        this.D = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 82));
        this.E = new AObjectS182S0100000_46(this, 13);
        this.F = true;
        this.G = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(36));
    }

    @Override // X.C1B2O
    public final void AV() {
        if (!getUserVisibleHint()) {
            return;
        }
        if (this.c != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
            if (jCurrentTimeMillis > 0) {
                Task.callInBackground(new ACallableS8S0200100_38(this, jCurrentTimeMillis, C1AI0.LIZIZ.getRouteParams().LIZ(), 0));
            }
            this.c = -1L;
        }
        if (getUserVisibleHint()) {
            this.F = false;
            ((BaseBundle) this.G.getValue()).putBoolean("feed_learning_open_status", this.F);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.base.BaseFeedQuickFragment
    public final List<Pair<Integer, QPresenter>> subPresenters() {
        ArrayList arrayList = new ArrayList();
        Integer numValueOf = Integer.valueOf(R.id.olc);
        arrayList.add(new Pair(numValueOf, this.w.getValue()));
        arrayList.add(new Pair(Integer.valueOf(R.id.vt8), new LearningStatusPresenter()));
        arrayList.add(new Pair(Integer.valueOf(R.id.omc), this.x.getValue()));
        arrayList.add(new Pair(numValueOf, new C10FX() { // from class: X.10FR
            @Override // X.C10FX
            public final void W() {
                ViewExtensionsKt.LJIIIIZZ(U(R.id.omc));
            }
        }));
        Integer numValueOf2 = Integer.valueOf(R.id.ol__res_0x7f0a61b7);
        LearningContainerPresenter learningContainerPresenter = new LearningContainerPresenter();
        learningContainerPresenter.d = this;
        arrayList.add(new Pair(numValueOf2, learningContainerPresenter));
        return arrayList;
    }

    @Override // X.C1B2O
    public final void zV() {
        super.zV();
        if (getUserVisibleHint()) {
            this.F = true;
            if (C1360010lO0.LIZ() != 0) {
                ((BaseBundle) this.G.getValue()).putBoolean("feed_learning_open_status", this.F);
                ((BaseBundle) this.G.getValue()).putString("event_type", "homepage_learn");
                Context context = getContext();
                if (context != null) {
                    C112J c112jLIZ = C112K.LIZ(C112J.LIZJ, context, this);
                    LifecycleOwner lifecycleOwner = c112jLIZ.LIZIZ;
                    EnterLearnPageTrigger enterLearnPageTrigger = EnterLearnPageTrigger.LIZ;
                    enterLearnPageTrigger.getClass();
                    PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{C0LNW.LIZ(enterLearnPageTrigger)}, new ALambdaS877S0100000_46(this, 81));
                    PopViewManager.LJIIJJI(c112jLIZ, enterLearnPageTrigger);
                }
            }
        }
    }

    @Override // X.C1B2O
    public final void handlePageResume(boolean z) {
        super.handlePageResume(z);
        GV(true);
        FV().LJIIJJI(true);
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
        GV(false);
        FV().LJIIJJI(false);
    }

    public final void GV(boolean z) {
        boolean z2;
        this.v = z;
        if (getActivity() != null) {
            CV().g.setValue(Boolean.valueOf(z));
            if (z && this.u) {
                z2 = true;
            } else {
                z2 = false;
            }
            HV(z2);
        }
    }

    public final void HV(boolean z) {
        if (this.f7735t == z) {
            return;
        }
        this.f7735t = z;
        if (getActivity() != null) {
            CV().h.setValue(Boolean.valueOf(z));
        }
        FV().LJIIJJI(z);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.s == null) {
            this.s = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.s.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.s.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.base.BaseFeedQuickFragment, X.C1B2O
    public final boolean nf(boolean z) {
        if (isDetached() || getActivity() == null) {
            return false;
        }
        if (!z) {
            return true;
        }
        C1AH4 value = CV().b.getValue();
        if (value != null && value.LIZ) {
            return true;
        }
        LearningRefreshPresenter learningRefreshPresenter = (LearningRefreshPresenter) this.w.getValue();
        if (!(learningRefreshPresenter.Z().b.getValue() instanceof C1AHK)) {
            LearningRefreshLayout learningRefreshLayout = learningRefreshPresenter.b;
            if (learningRefreshLayout != null) {
                learningRefreshLayout.LJIIJ();
            }
            learningRefreshPresenter.d = z;
            learningRefreshPresenter.Z().f4561t.setValue(Boolean.TRUE);
        } else {
            learningRefreshPresenter.Z().b.setValue(C1AH7.LIZIZ);
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        FV().LIZIZ();
        Disposable disposableSubscribe = LearningFeedFirstDataManager.LJIIIZ.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(new AtomicInteger(0), this, 4), 16), new AConsumerS133S0100000_46((Function1) AFLambdaS387S0000000_29.get$arr$(19), 16));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        C1075160dyZ c1075160dyZ = this.l;
        c1075160dyZ.getClass();
        c1075160dyZ.LIZ(disposableSubscribe);
        FV().LJIIIIZZ();
        Task.callInBackground(new Callable() { // from class: X.0ewI
            @Override // java.util.concurrent.Callable
            public final Object call() {
                LearningFeedFirstDataManager learningFeedFirstDataManager = LearningFeedFirstDataManager.LIZ;
                if (!LearningFeedFirstDataManager.LIZLLL) {
                    learningFeedFirstDataManager.LJFF();
                }
                return Unit.INSTANCE;
            }
        });
        CV().b.postValue(C1AHL.LIZIZ);
        LearningFeedFirstDataManager learningFeedFirstDataManager = LearningFeedFirstDataManager.LIZ;
        C1AHP viewModel = CV();
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Task.callInBackground(new C1AHR(viewModel, false, true));
        super.onCreate(bundle);
        BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b742768", (String) null);
    }

    @Override // X.InterfaceC714370RtQ
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 24) {
            BV().f.postValue(Boolean.FALSE);
            BV().g = true;
        }
        Intrinsics.checkNotNull(Boolean.FALSE, "null cannot be cast to non-null type kotlin.Boolean");
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.learning.base.BaseFeedQuickFragment, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = getView();
        if (view2 != null) {
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.omd);
            if (viewStub != null) {
                viewStub.inflate();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.omc);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            Intrinsics.checkNotNullParameter(recyclerView, "<set-?>");
            this.o = recyclerView;
        }
        CustomFrameLayout customFrameLayout = (CustomFrameLayout) _$_findCachedViewById(R.id.ol5);
        customFrameLayout.setPadding(customFrameLayout.getPaddingLeft(), UIUtils.getStatusBarHeight(AppContextManager.INSTANCE.getApplicationContext()) + ViewUtilsKt.LIZLLL(R.dimen.__res_0x7f070748), customFrameLayout.getPaddingRight(), 0);
        customFrameLayout.setViewModel(CV());
        customFrameLayout.setTabContainer(this);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.olc);
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        Context context = view_$_findCachedViewById.getContext();
        c14he.getClass();
        view_$_findCachedViewById.setPadding(0, 0, 0, C14HE.LJFF(context));
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.vt8);
        ViewGroup.LayoutParams layoutParams = view_$_findCachedViewById2.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = C14HE.LJFF(getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, marginLayoutParams);
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.olc);
            if (LearningFeedVideoCardExperiment.LIZ()) {
                view_$_findCachedViewById3.setBackground(new ColorDrawable(-1));
            }
            nf(false);
            CV().getClass();
            this.d = "homepage_learn";
            CV().j.setValue(Boolean.TRUE);
            AccountProxyService.userService().addUserChangeListener(this.z);
            ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(this.A);
            KeyEventDispatcher.Component activity = getActivity();
            if (activity != null && (activity instanceof IMainActivity)) {
                ((C0XIN) activity).registerActivityOnKeyDownListener(this);
            }
            FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create("homepage_learn");
            RecyclerView recyclerView2 = this.o;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView2 = null;
            }
            fpsMonitorCreate.startRecyclerView(recyclerView2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }
}
