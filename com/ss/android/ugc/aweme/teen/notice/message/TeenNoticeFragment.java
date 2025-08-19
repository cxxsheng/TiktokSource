package com.ss.android.ugc.aweme.teen.notice.message;

import X.AbstractC1307960k23;
import X.C1305130jxU;
import X.C1305620jyH;
import X.C1311870k8M;
import X.C1311880k8N;
import X.C1313180kAT;
import X.C1316604yn;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel;
import com.ss.android.ugc.aweme.teen.notice.reddot.TeenNoticeCountManager;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenNoticeFragment extends TeenAmeBaseFragment implements SwipeRefreshLayout.OnRefreshListener, InterfaceC1512505pI {
    public C1311870k8M h;
    public C1313180kAT j;
    public Map<Integer, View> g = new LinkedHashMap();
    public final Lazy k = UiExtKt.LJJI(new ALambdaS858S0100000_27(this, 227));
    public final C1311880k8N l = new AbstractC1307960k23() { // from class: X.0k8N
        @Override // X.AbstractC1307960k23
        public final void LIZIZ() {
            this.LIZ.zV(1);
        }

        @Override // X.AbstractC1307960k23
        public final void LIZJ() {
            this.LIZ.zV(1);
        }
    };

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/notice/message/TeenNoticeFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenNoticeFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1305620jyH.LIZIZ.removeTeenAccountChangeListener(this.l);
        this.g.clear();
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        C1313180kAT c1313180kAT = this.j;
        if (c1313180kAT != null) {
            c1313180kAT.showLoadMoreLoading();
        }
        C1311870k8M c1311870k8M = this.h;
        if (c1311870k8M != null) {
            c1311870k8M.Zk1(2, c1311870k8M.a, c1311870k8M.b);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
    public final void onRefresh() {
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.s73);
            if (doubleBallSwipeRefreshLayout != null) {
                doubleBallSwipeRefreshLayout.setRefreshing(false);
            }
            DmtToast.makeNeutralToast(getContext(), getString(R.string.__res_0x7f11891f)).show();
            return;
        }
        zV(2);
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment
    public final void initActions() {
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        LiveData<String> repeatClickTab;
        MutableLiveData<C1305130jxU<BaseNotice>> mutableLiveData4;
        FragmentActivity activity = getActivity();
        C1311870k8M c1311870k8M = null;
        ViewModel viewModel = null;
        if (activity != null) {
            try {
                viewModel = new ViewModelProvider(activity).get((Class<ViewModel>) C1311870k8M.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.not.mes.tee78", "invmod", "java/lang/Exception", ProfileManager.VERSION);
            }
            c1311870k8M = (C1311870k8M) viewModel;
        }
        this.h = c1311870k8M;
        if (c1311870k8M != null && (mutableLiveData4 = c1311870k8M.h) != null) {
            mutableLiveData4.observe(this, new C1316604yn(new ALambdaS912S0100000_28(this, 498)));
        }
        TeenNoticeCountManager.LIZJ.observe(this, new C1316604yn(new ALambdaS912S0100000_28(this, 501)));
        MainPageDataViewModel mainPageDataViewModel = (MainPageDataViewModel) this.k.getValue();
        if (mainPageDataViewModel != null && (repeatClickTab = mainPageDataViewModel.getRepeatClickTab()) != null) {
            repeatClickTab.observe(getViewLifecycleOwner(), new C1316604yn(new ALambdaS912S0100000_28(this, LivePhotoEditExperiments.DEFAULT)));
        }
        C1311870k8M c1311870k8M2 = this.h;
        if (c1311870k8M2 != null && (mutableLiveData3 = c1311870k8M2.e) != null) {
            mutableLiveData3.observe(this, new C1316604yn(new ALambdaS912S0100000_28(this, 499)));
        }
        C1311870k8M c1311870k8M3 = this.h;
        if (c1311870k8M3 != null && (mutableLiveData2 = c1311870k8M3.f) != null) {
            mutableLiveData2.observe(this, new C1316604yn(new ALambdaS912S0100000_28(this, 502)));
        }
        C1311870k8M c1311870k8M4 = this.h;
        if (c1311870k8M4 != null && (mutableLiveData = c1311870k8M4.g) != null) {
            mutableLiveData.observe(this, new C1316604yn(new ALambdaS912S0100000_28(this, 503)));
        }
        zV(1);
        C1305620jyH.LIZIZ.addTeenAccountChangeListener(this.l);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.g.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void zV(int i) {
        MutableLiveData<Boolean> mutableLiveData;
        DmtStatusView dmtStatusView;
        if (i == 1 && (dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.uje)) != null) {
            dmtStatusView.showLoading();
        }
        C1311870k8M c1311870k8M = this.h;
        if (c1311870k8M != null && (mutableLiveData = c1311870k8M.e) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        C1311870k8M c1311870k8M2 = this.h;
        if (c1311870k8M2 != null) {
            c1311870k8M2.d = i;
            c1311870k8M2.a = 0L;
            c1311870k8M2.b = 0L;
            c1311870k8M2.Zk1(1, 0L, 0L);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment
    public final void initViews(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.status_bar);
        if (view_$_findCachedViewById != null) {
            UiExtKt.LIZLLL(view_$_findCachedViewById, AFLambdaS386S0000000_28.get$arr$(178));
        }
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        builder.LIZLLL(R.drawable.__res_0x7f0840be);
        builder.LJFF(" ");
        builder.desc(R.string.__res_0x7f118942);
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getActivity());
        builder2.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder2.title(R.string.__res_0x7f11b48d);
        builder2.desc(R.string.__res_0x7f11b489);
        builder2.button(ButtonStyle.BORDER, R.string.__res_0x7f118943, new ACListenerS40S0100000_2(this, 4161));
        DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild2, "build(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.uje);
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
            builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild2);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.s73);
        if (doubleBallSwipeRefreshLayout != null) {
            doubleBallSwipeRefreshLayout.setOnRefreshListener(this);
        }
        C1313180kAT c1313180kAT = new C1313180kAT();
        this.j = c1313180kAT;
        c1313180kAT.o = this;
        c1313180kAT.setShowFooter(true);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.sc8);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(this.j);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d369e, viewGroup, false);
    }
}
