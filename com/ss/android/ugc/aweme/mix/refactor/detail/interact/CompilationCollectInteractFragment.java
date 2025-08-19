package com.ss.android.ugc.aweme.mix.refactor.detail.interact;

import X.C1312304y6;
import X.C19451210wd;
import X.C1B8C;
import X.C2203921B7j;
import X.C2207211BKa;
import X.C554370Lhw;
import X.C616730O0u;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnLoadMoreListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.mix.flow.CompilationCollectedUserFlow;
import com.ss.android.ugc.aweme.mix.model.MixCollectedUserStruct;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class CompilationCollectInteractFragment extends DuxBasicPanelFragment {
    public long collectedNum;
    public CompilationCollectedUserFlow flow;
    public C19451210wd listAdapter;
    public RecyclerView recyclerView;
    public SmartRefreshLayout refreshLayout;
    public DmtStatusView statusView;
    public String enterMethod = "";
    public String enterFrom = "";
    public final Lazy compilationDetailVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 573));

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mix/refactor/detail/interact/CompilationCollectInteractFragment";
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CompilationCollectInteractFragment";
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    private final C2207211BKa getCompilationDetailVM() {
        return (C2207211BKa) this.compilationDetailVM$delegate.getValue();
    }

    private final void initData() {
        CompilationCollectedUserFlow compilationCollectedUserFlow;
        List<MixCollectedUserStruct> listNl1;
        CompilationCollectedUserFlow compilationCollectedUserFlow2 = this.flow;
        if ((compilationCollectedUserFlow2 == null || (listNl1 = compilationCollectedUserFlow2.nl1()) == null || listNl1.isEmpty()) && (compilationCollectedUserFlow = this.flow) != null) {
            compilationCollectedUserFlow.qU(null);
        }
    }

    private final void initPanel() {
        Context context = getContext();
        if (context != null) {
            setPanelHeader(new BasicPanelDefaultHeader(context, new ACListenerS40S0100000_2(this, 3171), "收藏", false, false, 24, null));
            setFixedPanelHeight(true);
            AhaUtil.Companion.getClass();
            setMaxPanelHeight((int) (UIUtils.getScreenHeight(context) * 0.7d));
        }
    }

    private final void initRefreshLayout() {
        SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.setEnabled(true);
            smartRefreshLayout.setNestedScrollingEnabled(false);
            smartRefreshLayout.setEnableRefresh(false);
            smartRefreshLayout.G = true;
            final Context context = smartRefreshLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            smartRefreshLayout.LJJIII(new C616730O0u(context) { // from class: X.05nv
                @Override // X.C616730O0u
                public final int LJIIZILJ() {
                    return R.layout.__res_0x7f0d0a0c;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, null, 0);
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // X.C616730O0u, X.AbstractC2287641EZj, android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.v.CompilationCollectedFooter", "com_ss_android_ugc_aweme_mix_view_CompilationCollectedFooter_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            }, -2);
            smartRefreshLayout.LIZIZ(true);
            smartRefreshLayout.LJJIFFI(new OnLoadMoreListener() { // from class: X.1BKZ
                @Override // com.scwang.smartrefresh.layout.listener.OnLoadMoreListener
                public final void onLoadMore(RefreshLayout it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    CompilationCollectedUserFlow compilationCollectedUserFlow = this.a.flow;
                    if (compilationCollectedUserFlow != null) {
                        compilationCollectedUserFlow.rl1(null);
                    }
                }
            });
            smartRefreshLayout.f8325J = false;
            smartRefreshLayout.I = false;
        }
    }

    private final void mobShow() {
        String string;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "compilation_detail");
        eventMapBuilderNewBuilder.appendParam("enter_method", this.enterMethod);
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("previous_page");
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", string);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favorite_compilation_users_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.refactor.detail.interact.CompilationCollectInteractFragment", "com.ss.android.ugc.aweme.mix.refactor.detail.interact.CompilationCollectInteractFragment", "mobShow", "()V", "0");
    }

    private final void initParams() {
        long j;
        String string;
        String string2;
        String string3;
        Bundle arguments = getArguments();
        if (arguments != null) {
            j = arguments.getLong("collect_num");
        } else {
            j = -1;
        }
        this.collectedNum = j;
        Bundle arguments2 = getArguments();
        CompilationCollectedUserFlow compilationCollectedUserFlow = null;
        if (arguments2 != null) {
            string = arguments2.getString("mix_id");
        } else {
            string = null;
        }
        String str = "";
        if (string == null) {
            string = "";
        }
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string2 = arguments3.getString("nid")) == null) {
            string2 = "";
        }
        Bundle arguments4 = getArguments();
        if (arguments4 != null && (string3 = arguments4.getString("collected_uids")) != null) {
            str = string3;
        }
        C2207211BKa compilationDetailVM = getCompilationDetailVM();
        if (compilationDetailVM != null) {
            compilationCollectedUserFlow = compilationDetailVM.a;
        }
        this.flow = compilationCollectedUserFlow;
        if (compilationCollectedUserFlow == null) {
            CompilationCollectedUserFlow compilationCollectedUserFlow2 = new CompilationCollectedUserFlow(string);
            compilationCollectedUserFlow2.C = string2;
            compilationCollectedUserFlow2.D = str;
            this.flow = compilationCollectedUserFlow2;
            C2207211BKa compilationDetailVM2 = getCompilationDetailVM();
            if (compilationDetailVM2 != null) {
                compilationDetailVM2.a = this.flow;
            }
        }
        CompilationCollectedUserFlow compilationCollectedUserFlow3 = this.flow;
        if (compilationCollectedUserFlow3 != null) {
            compilationCollectedUserFlow3.E = this.enterFrom;
        }
    }

    private final void initRecyclerView() {
        Map<String, String> map;
        String string;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            C2207211BKa compilationDetailVM = getCompilationDetailVM();
            C19451210wd c19451210wd = null;
            if (compilationDetailVM != null) {
                c19451210wd = compilationDetailVM.b;
            }
            this.listAdapter = c19451210wd;
            String str = "";
            if (c19451210wd == null) {
                C19451210wd c19451210wd2 = new C19451210wd();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Bundle arguments = getArguments();
                if (arguments == null || (string = arguments.getString("previous_page")) == null) {
                    string = "";
                }
                linkedHashMap.put("previous_page", string);
                c19451210wd2.c = linkedHashMap;
                this.listAdapter = c19451210wd2;
                C2207211BKa compilationDetailVM2 = getCompilationDetailVM();
                if (compilationDetailVM2 != null) {
                    compilationDetailVM2.b = this.listAdapter;
                }
            }
            C19451210wd c19451210wd3 = this.listAdapter;
            if (c19451210wd3 != null && (map = c19451210wd3.c) != null) {
                String str2 = this.enterMethod;
                if (str2 != null) {
                    str = str2;
                }
                map.put("enter_method", str);
            }
            recyclerView.setAdapter(this.listAdapter);
            C2203921B7j.LIZ(recyclerView, new C1B8C() { // from class: X.1BKY
                @Override // X.C1B8C
                public final int E10() {
                    return -1;
                }

                @Override // X.C1B8C
                public final void HG() {
                }

                @Override // X.C1B8C
                public final int HP0() {
                    return 5;
                }

                @Override // X.C1B8C
                public final void Uk1() {
                }

                @Override // X.C1B8C
                public final boolean Z60() {
                    return false;
                }

                @Override // X.C1B8C
                public final boolean z01() {
                    return false;
                }

                @Override // X.C1B8C
                public final boolean Jh1() {
                    BaseDataFlowViewModel<T, K>.a aVar;
                    MutableLiveData<Boolean> mutableLiveData;
                    Boolean value;
                    CompilationCollectedUserFlow compilationCollectedUserFlow = this.a.flow;
                    if (compilationCollectedUserFlow != null && (aVar = compilationCollectedUserFlow.f10126t) != null && (mutableLiveData = BaseDataFlowViewModel.this.e) != null && (value = mutableLiveData.getValue()) != null) {
                        return value.booleanValue();
                    }
                    return false;
                }

                @Override // X.C1B8C
                public final boolean Sp() {
                    BaseDataFlowViewModel<T, K>.a aVar;
                    CompilationCollectedUserFlow compilationCollectedUserFlow = this.a.flow;
                    if (compilationCollectedUserFlow != null && (aVar = compilationCollectedUserFlow.f10126t) != null) {
                        return BaseDataFlowViewModel.this.q;
                    }
                    return false;
                }

                @Override // X.C1B8C
                public final void Wq0() {
                    CompilationCollectedUserFlow compilationCollectedUserFlow;
                    BaseDataFlowViewModel<T, K>.a aVar;
                    MutableLiveData<Boolean> mutableLiveData;
                    CompilationCollectedUserFlow compilationCollectedUserFlow2 = this.a.flow;
                    if ((compilationCollectedUserFlow2 == null || (aVar = compilationCollectedUserFlow2.f10126t) == null || (mutableLiveData = BaseDataFlowViewModel.this.e) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) && (compilationCollectedUserFlow = this.a.flow) != null) {
                        compilationCollectedUserFlow.rl1(null);
                    }
                }
            });
        }
    }

    private final void initStatusView() {
        Context context = getContext();
        if (context != null) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
            builder.placeHolderDrawable(ContextCompat.getDrawable(context, R.drawable.__res_0x7f083489));
            builder.LJFF(getString(R.string.__res_0x7f116154));
            builder.LIZJ(getString(R.string.__res_0x7f116218));
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(context);
            builder2.placeHolderDrawable(ContextCompat.getDrawable(context, R.drawable.__res_0x7f083473));
            builder2.LJFF(getString(R.string.__res_0x7f111ef9));
            builder2.LIZJ(getString(R.string.__res_0x7f11631e));
            DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
            DmtStatusView.Builder builder3 = new DmtStatusView.Builder(context);
            builder3.useDefaultLoadingView();
            builder3.setEmptyViewStatus(dmtDefaultStatusBuild2);
            builder3.setErrorViewStatus(dmtDefaultStatusBuild);
            DmtStatusView dmtStatusView = this.statusView;
            if (dmtStatusView != null) {
                dmtStatusView.setForceLightTheme(Boolean.TRUE);
            }
            DmtStatusView dmtStatusView2 = this.statusView;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setBuilder(builder3);
            }
        }
    }

    private final void initObservers() {
        BaseDataFlowViewModel<T, K>.a aVar;
        NextLiveData<Boolean> nextLiveData;
        BaseDataFlowViewModel<T, K>.a aVar2;
        NextLiveData<Boolean> nextLiveData2;
        BaseDataFlowViewModel<T, K>.a aVar3;
        MutableLiveData<Boolean> mutableLiveData;
        BaseDataFlowViewModel<T, K>.a aVar4;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<C554370Lhw<MixCollectedUserStruct>> mutableLiveDataOl1;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            CompilationCollectedUserFlow compilationCollectedUserFlow = this.flow;
            if (compilationCollectedUserFlow != null && (mutableLiveDataOl1 = compilationCollectedUserFlow.ol1()) != null) {
                mutableLiveDataOl1.observe(activity, new C1312304y6(new CompilationCollectInteractFragment$initObservers$1$1(this)));
            }
            CompilationCollectedUserFlow compilationCollectedUserFlow2 = this.flow;
            if (compilationCollectedUserFlow2 != null && (aVar4 = compilationCollectedUserFlow2.f10126t) != null && (mutableLiveData2 = BaseDataFlowViewModel.this.g) != null) {
                mutableLiveData2.observe(this, new C1312304y6(new CompilationCollectInteractFragment$initObservers$1$2(this)));
            }
            CompilationCollectedUserFlow compilationCollectedUserFlow3 = this.flow;
            if (compilationCollectedUserFlow3 != null && (aVar3 = compilationCollectedUserFlow3.f10126t) != null && (mutableLiveData = BaseDataFlowViewModel.this.c) != null) {
                mutableLiveData.observe(this, new C1312304y6(new CompilationCollectInteractFragment$initObservers$1$3(this)));
            }
            CompilationCollectedUserFlow compilationCollectedUserFlow4 = this.flow;
            if (compilationCollectedUserFlow4 != null && (aVar2 = compilationCollectedUserFlow4.f10126t) != null && (nextLiveData2 = BaseDataFlowViewModel.this.j) != null) {
                nextLiveData2.observe(this, new C1312304y6(new CompilationCollectInteractFragment$initObservers$1$4(this)));
            }
            CompilationCollectedUserFlow compilationCollectedUserFlow5 = this.flow;
            if (compilationCollectedUserFlow5 != null && (aVar = compilationCollectedUserFlow5.f10126t) != null && (nextLiveData = BaseDataFlowViewModel.this.i) != null) {
                nextLiveData.observe(this, new C1312304y6(new CompilationCollectInteractFragment$initObservers$1$5(this)));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        BaseDataFlowViewModel<T, K>.a aVar;
        NextLiveData<Boolean> nextLiveData;
        BaseDataFlowViewModel<T, K>.a aVar2;
        NextLiveData<Boolean> nextLiveData2;
        BaseDataFlowViewModel<T, K>.a aVar3;
        MutableLiveData<Boolean> mutableLiveData;
        BaseDataFlowViewModel<T, K>.a aVar4;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<C554370Lhw<MixCollectedUserStruct>> mutableLiveDataOl1;
        CompilationCollectedUserFlow compilationCollectedUserFlow;
        super.onDestroy();
        CompilationCollectedUserFlow compilationCollectedUserFlow2 = this.flow;
        if (compilationCollectedUserFlow2 != null) {
            compilationCollectedUserFlow2.reset();
            compilationCollectedUserFlow2.x = 0L;
            compilationCollectedUserFlow2.y = 0;
            compilationCollectedUserFlow2.v = false;
        }
        C2207211BKa compilationDetailVM = getCompilationDetailVM();
        if (compilationDetailVM != null && (compilationCollectedUserFlow = compilationDetailVM.a) != null) {
            compilationCollectedUserFlow.reset();
            compilationCollectedUserFlow.x = 0L;
            compilationCollectedUserFlow.y = 0;
            compilationCollectedUserFlow.v = false;
        }
        CompilationCollectedUserFlow compilationCollectedUserFlow3 = this.flow;
        if (compilationCollectedUserFlow3 != null && (mutableLiveDataOl1 = compilationCollectedUserFlow3.ol1()) != null) {
            mutableLiveDataOl1.removeObserver(new C1312304y6(new AnonymousClass1(this)));
        }
        CompilationCollectedUserFlow compilationCollectedUserFlow4 = this.flow;
        if (compilationCollectedUserFlow4 != null && (aVar4 = compilationCollectedUserFlow4.f10126t) != null && (mutableLiveData2 = BaseDataFlowViewModel.this.g) != null) {
            mutableLiveData2.removeObserver(new C1312304y6(new AnonymousClass2(this)));
        }
        CompilationCollectedUserFlow compilationCollectedUserFlow5 = this.flow;
        if (compilationCollectedUserFlow5 != null && (aVar3 = compilationCollectedUserFlow5.f10126t) != null && (mutableLiveData = BaseDataFlowViewModel.this.c) != null) {
            mutableLiveData.removeObserver(new C1312304y6(new AnonymousClass3(this)));
        }
        CompilationCollectedUserFlow compilationCollectedUserFlow6 = this.flow;
        if (compilationCollectedUserFlow6 != null && (aVar2 = compilationCollectedUserFlow6.f10126t) != null && (nextLiveData2 = BaseDataFlowViewModel.this.j) != null) {
            nextLiveData2.removeObserver(new C1312304y6(new AnonymousClass4(this)));
        }
        CompilationCollectedUserFlow compilationCollectedUserFlow7 = this.flow;
        if (compilationCollectedUserFlow7 != null && (aVar = compilationCollectedUserFlow7.f10126t) != null && (nextLiveData = BaseDataFlowViewModel.this.i) != null) {
            nextLiveData.removeObserver(new C1312304y6(new AnonymousClass5(this)));
        }
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    /* renamed from: com.ss.android.ugc.aweme.mix.refactor.detail.interact.CompilationCollectInteractFragment$onDestroy$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C554370Lhw<MixCollectedUserStruct>, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, CompilationCollectInteractFragment.class, "onDataUpdate", "onDataUpdate(Lcom/ss/android/ugc/aweme/feed/viewmodel/FlowDataSet;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C554370Lhw<MixCollectedUserStruct> c554370Lhw) {
            invoke2(c554370Lhw);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C554370Lhw<MixCollectedUserStruct> p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((CompilationCollectInteractFragment) this.receiver).onDataUpdate(p0);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.mix.refactor.detail.interact.CompilationCollectInteractFragment$onDestroy$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, CompilationCollectInteractFragment.class, "onEmpty", "onEmpty(Z)V", 0);
        }

        public final void invoke(boolean z) {
            ((CompilationCollectInteractFragment) this.receiver).onEmpty(z);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.mix.refactor.detail.interact.CompilationCollectInteractFragment$onDestroy$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, CompilationCollectInteractFragment.class, "onRefreshing", "onRefreshing(Z)V", 0);
        }

        public final void invoke(boolean z) {
            ((CompilationCollectInteractFragment) this.receiver).onRefreshing(z);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.mix.refactor.detail.interact.CompilationCollectInteractFragment$onDestroy$4, reason: invalid class name */
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass4(Object obj) {
            super(1, obj, CompilationCollectInteractFragment.class, "onRefreshSuccess", "onRefreshSuccess(Z)V", 0);
        }

        public final void invoke(boolean z) {
            ((CompilationCollectInteractFragment) this.receiver).onRefreshSuccess(z);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.mix.refactor.detail.interact.CompilationCollectInteractFragment$onDestroy$5, reason: invalid class name */
    public /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass5(Object obj) {
            super(1, obj, CompilationCollectInteractFragment.class, "onRefreshFail", "onRefreshFail(Z)V", 0);
        }

        public final void invoke(boolean z) {
            ((CompilationCollectInteractFragment) this.receiver).onRefreshFail(z);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initParams();
        initPanel();
        initData();
    }

    public final void onEmpty(boolean z) {
        if (z) {
            SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.setVisibility(8);
            }
            DmtStatusView dmtStatusView = this.statusView;
            if (dmtStatusView != null) {
                dmtStatusView.showEmpty();
            }
        }
    }

    public final void onRefreshFail(boolean z) {
        if (z) {
            SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.setVisibility(8);
            }
            DmtStatusView dmtStatusView = this.statusView;
            if (dmtStatusView != null) {
                dmtStatusView.showError(false);
            }
        }
    }

    public final void onRefreshing(boolean z) {
        if (z) {
            SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.setVisibility(8);
            }
            DmtStatusView dmtStatusView = this.statusView;
            if (dmtStatusView != null) {
                dmtStatusView.showLoading();
            }
        }
    }

    private final void initView(View view) {
        this.refreshLayout = (SmartRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d6x);
        this.recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d67);
        this.statusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        initRefreshLayout();
        initRecyclerView();
        initStatusView();
    }

    public final void onRefreshSuccess(boolean z) {
        CompilationCollectedUserFlow compilationCollectedUserFlow;
        List<MixCollectedUserStruct> listNl1;
        if (z && (compilationCollectedUserFlow = this.flow) != null && (listNl1 = compilationCollectedUserFlow.nl1()) != null && (!listNl1.isEmpty())) {
            SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.setVisibility(0);
            }
            DmtStatusView dmtStatusView = this.statusView;
            if (dmtStatusView != null) {
                dmtStatusView.setVisibility(8);
            }
        }
    }

    public final void onDataUpdate(C554370Lhw<MixCollectedUserStruct> c554370Lhw) {
        BaseDataFlowViewModel<T, K>.a aVar;
        C19451210wd c19451210wd = this.listAdapter;
        if (c19451210wd != null) {
            final List<MixCollectedUserStruct> list = c19451210wd.b;
            final List<MixCollectedUserStruct> list2 = c554370Lhw.LIZIZ;
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.10we
                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areContentsTheSame(int i, int i2) {
                    return true;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getNewListSize() {
                    List<MixCollectedUserStruct> list3 = list2;
                    if (list3 != null) {
                        return list3.size();
                    }
                    return 0;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final int getOldListSize() {
                    List<MixCollectedUserStruct> list3 = list;
                    if (list3 != null) {
                        return list3.size();
                    }
                    return 0;
                }

                @Override // androidx.recyclerview.widget.DiffUtil.Callback
                public final boolean areItemsTheSame(int i, int i2) {
                    MixCollectedUserStruct mixCollectedUserStruct;
                    MixCollectedUserStruct mixCollectedUserStruct2;
                    String uid;
                    List<MixCollectedUserStruct> list3 = list;
                    String uid2 = null;
                    if (list3 != null) {
                        mixCollectedUserStruct = list3.get(i);
                    } else {
                        mixCollectedUserStruct = null;
                    }
                    List<MixCollectedUserStruct> list4 = list2;
                    if (list4 != null) {
                        mixCollectedUserStruct2 = list4.get(i2);
                    } else {
                        mixCollectedUserStruct2 = null;
                    }
                    if (mixCollectedUserStruct != null) {
                        uid = mixCollectedUserStruct.getUid();
                    } else {
                        uid = null;
                    }
                    if (mixCollectedUserStruct2 != null) {
                        uid2 = mixCollectedUserStruct2.getUid();
                    }
                    return Intrinsics.areEqual(uid, uid2);
                }
            });
            Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
            diffResultCalculateDiff.dispatchUpdatesTo(c19451210wd);
            ((ArrayList) c19451210wd.b).clear();
            if (list2 != null) {
                ((ArrayList) c19451210wd.b).addAll(list2);
            }
        }
        CompilationCollectedUserFlow compilationCollectedUserFlow = this.flow;
        if (compilationCollectedUserFlow != null && (aVar = compilationCollectedUserFlow.f10126t) != null && BaseDataFlowViewModel.this.q) {
            SmartRefreshLayout smartRefreshLayout = this.refreshLayout;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.LJJI(false);
            }
            SmartRefreshLayout smartRefreshLayout2 = this.refreshLayout;
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.finishLoadMore();
                return;
            }
            return;
        }
        SmartRefreshLayout smartRefreshLayout3 = this.refreshLayout;
        if (smartRefreshLayout3 != null) {
            smartRefreshLayout3.LJJI(true);
        }
        SmartRefreshLayout smartRefreshLayout4 = this.refreshLayout;
        if (smartRefreshLayout4 == null) {
            return;
        }
        smartRefreshLayout4.finishLoadMoreWithNoMoreData();
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        View view2;
        ConstraintLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Object parent = view.getParent();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (parent instanceof RadiusLayout) {
            view2 = (View) parent;
            if (view2 != null) {
                layoutParams2 = view2.getLayoutParams();
            }
        } else {
            view2 = null;
        }
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams).height = 0;
            layoutParams.bottomToBottom = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
        initView(view);
        initObservers();
        mobShow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d127c, viewGroup, false);
    }
}
