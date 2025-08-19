package com.ss.android.ugc.aweme.teen.recommendfeed.ui;

import X.C1028703tS;
import X.C1300120jpP;
import X.C1304520jwV;
import X.C1304530jwW;
import X.C1304540jwX;
import X.C1305620jyH;
import X.C1305840jyd;
import X.InterfaceC1304690jwm;
import X.InterfaceC1305120jxT;
import Y.AObjectS165S0100000_28;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel;
import com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenSubscribePresenter;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendFeedFragment;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenSubscribeFeedFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenSubscribeFeedFragment extends TeenRecommendFeedFragment {
    public View H;
    public TeenSubscribeRecommendPanel I;

    /* renamed from: J, reason: collision with root package name */
    public C1028703tS f13000J;
    public Map<Integer, View> F = new LinkedHashMap();
    public boolean G = true;
    public final C1304520jwV K = new InterfaceC1305120jxT() { // from class: X.0jwV
        @Override // X.InterfaceC1305120jxT
        public final void S2(boolean z) {
            if (z) {
                if (C1305620jyH.LIZIZ.hasLogin()) {
                    TeenSubscribeFeedFragment teenSubscribeFeedFragment = this.a;
                    if (!teenSubscribeFeedFragment.G || ((TeenSubscribePresenter) teenSubscribeFeedFragment.M.getValue()).LJII) {
                        TeenRecommendFeedFragment.WV(this.a, false, false, 3);
                        this.a.G = true;
                        return;
                    }
                    return;
                }
                return;
            }
            MainPageDataViewModel mainPageDataViewModelPV = this.a.PV();
            if (mainPageDataViewModelPV == null) {
                return;
            }
            mainPageDataViewModelPV.showToRecommendGuide(false);
        }
    };
    public final Lazy L = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 886));
    public final Lazy M = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 885));

    @Override // com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendFeedFragment, X.AbstractC1306010jyu
    public final String FV() {
        return "homepage_subscribe";
    }

    @Override // com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendFeedFragment
    public final int getPanelType() {
        return 3;
    }

    @Override // com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendFeedFragment, X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/recommendfeed/ui/TeenSubscribeFeedFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendFeedFragment, X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenSubscribeFeedFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendFeedFragment
    public final String getSubScene() {
        return "Subscribe";
    }

    @Override // com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendFeedFragment
    public final InterfaceC1305120jxT TV() {
        return this.K;
    }

    @Override // com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendFeedFragment
    public final InterfaceC1304690jwm NV() {
        return (TeenSubscribePresenter) this.M.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendFeedFragment, X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1305620jyH.LIZIZ.removeLoginLogoutListener(this.f13000J);
        TeenSubscribeRecommendPanel teenSubscribeRecommendPanel = this.I;
        if (teenSubscribeRecommendPanel != null) {
            EventBusWrapper.unregister(teenSubscribeRecommendPanel);
        }
        ((LinkedHashMap) this.F).clear();
    }

    @Override // com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendFeedFragment
    public final void initStatusView(DmtStatusView statusView) {
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS538S0200000_13(statusView, this, 51), AFLambdaS326S0000000_28.get$arr$(629));
    }

    public final void XV(boolean z) {
        View view = this.H;
        if (view != null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_t_res_0x7f0aaae2);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_r_res_0x7f0aaae0);
            if (z) {
                textView.setText(R.string.__res_0x7f11893b);
                textView2.setText(R.string.__res_0x7f11893a);
            } else {
                textView.setText(R.string.__res_0x7f118938);
                textView2.setText(R.string.__res_0x7f118937);
            }
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.F == null) {
            this.F = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.F.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.F.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendFeedFragment, X.AbstractC1306010jyu, com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        C1304530jwW c1304530jwW;
        C1304530jwW c1304530jwW2;
        MutableLiveData<Aweme> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(this, "<this>");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            long j = C1300120jpP.LIZ(activity).f;
            TeenLaunchSessionManager.LIZ.getClass();
            TeenLaunchSessionManager.LJFF(j, "section_fragment_teen_subscribe_view_created");
        }
        super.onViewCreated(view, bundle);
        boolean zHasLogin = C1305620jyH.LIZIZ.hasLogin();
        this.G = zHasLogin;
        if (zHasLogin) {
            this.M.getValue().getClass();
            TeenSubscribePresenter.LIZLLL();
        }
        C1305840jyd c1305840jydSV = SV();
        if (c1305840jydSV != null && (mutableLiveData = c1305840jydSV.d) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 214));
        }
        XV(this.G);
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 887), AFLambdaS326S0000000_28.get$arr$(630));
        if (!this.G) {
            C1304540jwX c1304540jwX = (C1304540jwX) this.L.getValue();
            String str2 = null;
            if (c1304540jwX != null && c1304540jwX.c != null) {
                C1304540jwX c1304540jwX2 = (C1304540jwX) this.L.getValue();
                if (c1304540jwX2 == null || (c1304530jwW2 = c1304540jwX2.c) == null || (str = c1304530jwW2.LIZIZ) == null) {
                    str = "homepage_follow";
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), "//teen_mode_only/video_detail");
                C1304540jwX c1304540jwX3 = (C1304540jwX) this.L.getValue();
                if (c1304540jwX3 != null && (c1304530jwW = c1304540jwX3.c) != null) {
                    str2 = c1304530jwW.LIZ;
                }
                smartRouteBuildRoute.withParam("aid", str2);
                smartRouteBuildRoute.withParam("enter_from", str);
                smartRouteBuildRoute.open();
            }
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            long j2 = C1300120jpP.LIZ(activity2).f;
            TeenLaunchSessionManager.LIZ.getClass();
            TeenLaunchSessionManager.LIZIZ(j2, "section_fragment_teen_subscribe_view_created");
        }
    }
}
