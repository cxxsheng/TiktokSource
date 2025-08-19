package com.ss.android.ugc.aweme.mix.publish;

import X.C094P;
import X.C1214150hak;
import X.C1699950uEI;
import X.C1B8C;
import X.C20841216aF;
import X.C2203921B7j;
import X.C554370Lhw;
import X.C555070Lj4;
import X.InterfaceC20843616ad;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow;
import com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel;
import com.ss.android.ugc.aweme.mix.publish.CollectionListFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class CollectionListFragment extends Fragment implements C1B8C, SceneInterface {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f11298m = 0;
    public String c;
    public InterfaceC20843616ad d;
    public SmartRefreshLayout e;
    public RecyclerView f;
    public DmtStatusView g;
    public Aweme h;
    public boolean j;
    public AddCompilationViewModel k;
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 403));

    @Override // X.C1B8C
    public final int E10() {
        return -1;
    }

    @Override // X.C1B8C
    public final void HG() {
    }

    @Override // X.C1B8C
    public final int HP0() {
        return 2;
    }

    @Override // X.C1B8C
    public final void Uk1() {
    }

    @Override // X.C1B8C
    public final boolean Z60() {
        return false;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/mix/publish/CollectionListFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CollectionListFragment";
    }

    @Override // X.C1B8C
    public final boolean z01() {
        return false;
    }

    @Override // X.C1B8C
    public final void Wq0() {
        CompilationCollectionListFlow compilationCollectionListFlow;
        AddCompilationViewModel addCompilationViewModel = this.k;
        if (addCompilationViewModel != null && (compilationCollectionListFlow = addCompilationViewModel.g) != null) {
            compilationCollectionListFlow.rl1(null);
        }
    }

    @Override // X.C1B8C
    public final boolean Sp() {
        CompilationCollectionListFlow compilationCollectionListFlow;
        BaseDataFlowViewModel<T, K>.a aVar;
        AddCompilationViewModel addCompilationViewModel = this.k;
        if (addCompilationViewModel != null && (compilationCollectionListFlow = addCompilationViewModel.g) != null && (aVar = compilationCollectionListFlow.f10126t) != null) {
            return BaseDataFlowViewModel.this.q;
        }
        return false;
    }

    @Override // X.C1B8C
    public final boolean Jh1() {
        CompilationCollectionListFlow compilationCollectionListFlow;
        BaseDataFlowViewModel<T, K>.a aVar;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        AddCompilationViewModel addCompilationViewModel = this.k;
        if (addCompilationViewModel != null && (compilationCollectionListFlow = addCompilationViewModel.g) != null && (aVar = compilationCollectionListFlow.f10126t) != null && (mutableLiveData = BaseDataFlowViewModel.this.e) != null && (value = mutableLiveData.getValue()) != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        AddCompilationViewModel addCompilationViewModel;
        CompilationCollectionListFlow compilationCollectionListFlow;
        CompilationCollectionListFlow compilationCollectionListFlow2;
        MutableLiveData<C554370Lhw<MixStruct>> mutableLiveDataOl1;
        CompilationCollectionListFlow compilationCollectionListFlow3;
        BaseDataFlowViewModel<T, K>.a aVar;
        NextLiveData<Boolean> nextLiveData;
        CompilationCollectionListFlow compilationCollectionListFlow4;
        BaseDataFlowViewModel<T, K>.a aVar2;
        NextLiveData<Boolean> nextLiveData2;
        CompilationCollectionListFlow compilationCollectionListFlow5;
        BaseDataFlowViewModel<T, K>.a aVar3;
        MutableLiveData<Boolean> mutableLiveData;
        CompilationCollectionListFlow compilationCollectionListFlow6;
        BaseDataFlowViewModel<T, K>.a aVar4;
        MutableLiveData<Boolean> mutableLiveData2;
        super.onActivityCreated(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            addCompilationViewModel = (AddCompilationViewModel) ViewModelProviders.of(activity).get(AddCompilationViewModel.class);
        } else {
            addCompilationViewModel = null;
        }
        this.k = addCompilationViewModel;
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            AddCompilationViewModel addCompilationViewModel2 = this.k;
            if (addCompilationViewModel2 != null && (compilationCollectionListFlow6 = addCompilationViewModel2.g) != null && (aVar4 = compilationCollectionListFlow6.f10126t) != null && (mutableLiveData2 = BaseDataFlowViewModel.this.g) != null) {
                mutableLiveData2.observe(this, new C094P(new CollectionListFragment$initViewModel$2$1(this)));
            }
            AddCompilationViewModel addCompilationViewModel3 = this.k;
            if (addCompilationViewModel3 != null && (compilationCollectionListFlow5 = addCompilationViewModel3.g) != null && (aVar3 = compilationCollectionListFlow5.f10126t) != null && (mutableLiveData = BaseDataFlowViewModel.this.c) != null) {
                mutableLiveData.observe(this, new C094P(new CollectionListFragment$initViewModel$2$2(this)));
            }
            AddCompilationViewModel addCompilationViewModel4 = this.k;
            if (addCompilationViewModel4 != null && (compilationCollectionListFlow4 = addCompilationViewModel4.g) != null && (aVar2 = compilationCollectionListFlow4.f10126t) != null && (nextLiveData2 = BaseDataFlowViewModel.this.i) != null) {
                nextLiveData2.observe(this, new C094P(new CollectionListFragment$initViewModel$2$3(this)));
            }
            AddCompilationViewModel addCompilationViewModel5 = this.k;
            if (addCompilationViewModel5 != null && (compilationCollectionListFlow3 = addCompilationViewModel5.g) != null && (aVar = compilationCollectionListFlow3.f10126t) != null && (nextLiveData = BaseDataFlowViewModel.this.j) != null) {
                nextLiveData.observe(this, new C094P(new CollectionListFragment$initViewModel$2$4(this)));
            }
            AddCompilationViewModel addCompilationViewModel6 = this.k;
            if (addCompilationViewModel6 != null && (compilationCollectionListFlow2 = addCompilationViewModel6.g) != null && (mutableLiveDataOl1 = compilationCollectionListFlow2.ol1()) != null) {
                mutableLiveDataOl1.observe(activity2, new C094P(new CollectionListFragment$initViewModel$2$5(this)));
            }
        }
        AddCompilationViewModel addCompilationViewModel7 = this.k;
        if (addCompilationViewModel7 != null && (compilationCollectionListFlow = addCompilationViewModel7.g) != null) {
            compilationCollectionListFlow.qU(null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) C1214150hak.LJ(R.id.d6x, view);
        smartRefreshLayout.setEnableRefresh(false);
        smartRefreshLayout.LIZIZ(true);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        smartRefreshLayout.LJJIII(new C1699950uEI(contextRequireContext, new ALambdaS873S0100000_42(this, 404)), -2);
        smartRefreshLayout.setNestedScrollingEnabled(false);
        this.e = smartRefreshLayout;
        RecyclerView recyclerView = (RecyclerView) C1214150hak.LJ(R.id.d6f, view);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter((RecyclerView.Adapter) this.l.getValue());
        String string2 = null;
        recyclerView.setItemAnimator(null);
        recyclerView.setNestedScrollingEnabled(true);
        C2203921B7j.LIZ(recyclerView, this);
        this.f = recyclerView;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.16ay
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NextLiveData<Boolean> nextLiveData;
                RecyclerView.LayoutManager layoutManager;
                int iFindLastCompletelyVisibleItemPosition;
                CollectionListFragment collectionListFragment = this.a;
                AddCompilationViewModel addCompilationViewModel = collectionListFragment.k;
                if (addCompilationViewModel != null && (nextLiveData = addCompilationViewModel.i) != null) {
                    RecyclerView recyclerView2 = collectionListFragment.f;
                    if (recyclerView2 != null) {
                        layoutManager = recyclerView2.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    boolean z = false;
                    if (linearLayoutManager != null) {
                        iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                    } else {
                        iFindLastCompletelyVisibleItemPosition = 0;
                    }
                    if (iFindLastCompletelyVisibleItemPosition < ((RecyclerView.Adapter) collectionListFragment.l.getValue()).getItemCount() - 1) {
                        z = true;
                    }
                    nextLiveData.postValue(Boolean.valueOf(z));
                }
            }
        });
        if (C20841216aF.LIZ(this.c)) {
            DmtStatusView dmtStatusView = (DmtStatusView) C1214150hak.LJ(R.id.uje, view);
            DmtStatusView.Builder builder = new DmtStatusView.Builder(requireContext());
            builder.useDefaultLoadingView();
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            DuxTextView duxTextView = new DuxTextView(contextRequireContext2, null, 0);
            Resources resources = duxTextView.getResources();
            if (resources != null) {
                string = resources.getString(R.string.__res_0x7f115d4c);
            } else {
                string = null;
            }
            duxTextView.setText(string);
            DuxTextView.TextSpec textSpec = DuxTextView.TextSpec.H4;
            duxTextView.setTextSpec(textSpec);
            duxTextView.setTextColor(C555070Lj4.LIZ(R.color.TextPrimary));
            duxTextView.setGravity(17);
            builder.setEmptyView(duxTextView);
            Context contextRequireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
            DuxTextView duxTextView2 = new DuxTextView(contextRequireContext3, null, 0);
            Resources resources2 = duxTextView2.getResources();
            if (resources2 != null) {
                string2 = resources2.getString(R.string.__res_0x7f115413);
            }
            duxTextView2.setText(string2);
            duxTextView2.setTextSpec(textSpec);
            duxTextView2.setTextColor(C555070Lj4.LIZ(R.color.TextPrimary));
            duxTextView2.setGravity(17);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS42S0100000_4(this, 424));
            builder.setErrorView(duxTextView2);
            dmtStatusView.setBuilder(builder);
            this.g = dmtStatusView;
            return;
        }
        C1214150hak.LJ(R.id.uje, view).setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d127b, viewGroup, false);
    }
}
