package com.ss.android.ugc.aweme.teen.recommendfeed.ui;

import X.C1304350jwE;
import X.C512660Jwr;
import android.os.Bundle;
import android.view.View;
import android.widget.TabWidget;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.uikit.tabhost.FragmentTabHost;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.guide.TeenModeEnterOptService;
import com.ss.android.ugc.aweme.teen.base.model.TeenChannel;
import com.ss.android.ugc.aweme.teen.base.utils.FragmentTabHostExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.common.settings.TeenC2RecommendExp;
import com.ss.android.ugc.aweme.teen.homepage.api.channel.TeenFeedChannelSelectActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.MainPageDataViewModel;
import com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenRecommendContainerFragment extends TeenAmeBaseFragment {
    public FragmentTabHost g;
    public int h;
    public boolean j;
    public String k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12998m = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 874));
    public final Lazy n = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 872));
    public final Lazy o = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 871));

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/recommendfeed/ui/TeenRecommendContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenRecommendContainerFragment";
    }

    public final HomePageTabActivityVM getHomePageTabVM() {
        return (HomePageTabActivityVM) this.n.getValue();
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<Pair<Boolean, String>> recommendC2SelectedEvent;
        MutableLiveData<Pair<Boolean, String>> recommendC2SelectedEvent2;
        MutableLiveData<Pair<Boolean, String>> recommendC2SelectedEvent3;
        MutableLiveData<Pair<Boolean, String>> recommendC2SelectedEvent4;
        MutableLiveData<Pair<Boolean, String>> recommendC2SelectedEvent5;
        TabWidget tabWidget;
        MutableLiveData<Pair<Boolean, String>> recommendC2SelectedEvent6;
        MutableLiveData<TeenChannel> selectChannel;
        LiveData<String> repeatClickTab;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (!TeenLaunchSessionManager.LIZ.isChangeEnterTeenMode()) {
            new C1304350jwE().LIZIZ.sendEmptyMessageDelayed(43333163, 180000L);
        }
        TeenC2RecommendExp teenC2RecommendExp = TeenC2RecommendExp.INSTANCE;
        if (teenC2RecommendExp.getEnable()) {
            MainPageDataViewModel mainPageDataViewModel = (MainPageDataViewModel) this.f12998m.getValue();
            if (mainPageDataViewModel != null && (repeatClickTab = mainPageDataViewModel.getRepeatClickTab()) != null) {
                repeatClickTab.observe(getViewLifecycleOwner(), new C512660Jwr(new ALambdaS912S0100000_28(this, 561)));
            }
            TeenFeedChannelSelectActivityVM teenFeedChannelSelectActivityVM = (TeenFeedChannelSelectActivityVM) this.o.getValue();
            if (teenFeedChannelSelectActivityVM != null && (selectChannel = teenFeedChannelSelectActivityVM.getSelectChannel()) != null) {
                selectChannel.observe(getViewLifecycleOwner(), new C512660Jwr(new ALambdaS912S0100000_28(this, 562)));
            }
            HomePageTabActivityVM homePageTabVM = getHomePageTabVM();
            if (homePageTabVM != null && (recommendC2SelectedEvent6 = homePageTabVM.getRecommendC2SelectedEvent()) != null) {
                recommendC2SelectedEvent6.observe(getViewLifecycleOwner(), new C512660Jwr(new ALambdaS912S0100000_28(this, 563)));
            }
        }
        FragmentTabHost fragmentTabHost = this.g;
        if (fragmentTabHost != null) {
            fragmentTabHost.setup(getActivity(), getChildFragmentManager(), R.id.ztr);
        }
        FragmentTabHost fragmentTabHost2 = this.g;
        if (fragmentTabHost2 != null && (tabWidget = fragmentTabHost2.getTabWidget()) != null) {
            tabWidget.setVisibility(8);
        }
        int group = teenC2RecommendExp.getGroup();
        if (group != 0) {
            if (group != 1) {
                FragmentTabHost fragmentTabHost3 = this.g;
                if (fragmentTabHost3 != null) {
                    FragmentTabHostExtKt.addFragmentClass$default(fragmentTabHost3, TeenRecommendC2Fragment.class, "tab_name_recommend_c2", null, 4, null);
                }
                FragmentTabHost fragmentTabHost4 = this.g;
                if (fragmentTabHost4 != null) {
                    FragmentTabHostExtKt.addFragmentClass$default(fragmentTabHost4, TeenRecommendFeedFragment.class, "tab_name_recommend_feed", null, 4, null);
                }
                Boolean latestRecommendIsC2 = HomePageTabActivityVM.Companion.getLatestRecommendIsC2();
                Boolean bool = Boolean.FALSE;
                if (Intrinsics.areEqual(latestRecommendIsC2, bool)) {
                    HomePageTabActivityVM homePageTabVM2 = getHomePageTabVM();
                    if (homePageTabVM2 != null && (recommendC2SelectedEvent5 = homePageTabVM2.getRecommendC2SelectedEvent()) != null) {
                        recommendC2SelectedEvent5.setValue(TuplesKt.to(bool, "default"));
                    }
                } else {
                    HomePageTabActivityVM homePageTabVM3 = getHomePageTabVM();
                    if (homePageTabVM3 != null && (recommendC2SelectedEvent4 = homePageTabVM3.getRecommendC2SelectedEvent()) != null) {
                        recommendC2SelectedEvent4.setValue(TuplesKt.to(Boolean.TRUE, "default"));
                    }
                }
            } else {
                FragmentTabHost fragmentTabHost5 = this.g;
                if (fragmentTabHost5 != null) {
                    FragmentTabHostExtKt.addFragmentClass$default(fragmentTabHost5, TeenRecommendFeedFragment.class, "tab_name_recommend_feed", null, 4, null);
                }
                FragmentTabHost fragmentTabHost6 = this.g;
                if (fragmentTabHost6 != null) {
                    FragmentTabHostExtKt.addFragmentClass$default(fragmentTabHost6, TeenRecommendC2Fragment.class, "tab_name_recommend_c2", null, 4, null);
                }
                Boolean latestRecommendIsC22 = HomePageTabActivityVM.Companion.getLatestRecommendIsC2();
                Boolean bool2 = Boolean.TRUE;
                if (Intrinsics.areEqual(latestRecommendIsC22, bool2)) {
                    HomePageTabActivityVM homePageTabVM4 = getHomePageTabVM();
                    if (homePageTabVM4 != null && (recommendC2SelectedEvent3 = homePageTabVM4.getRecommendC2SelectedEvent()) != null) {
                        recommendC2SelectedEvent3.setValue(TuplesKt.to(bool2, "default"));
                    }
                } else {
                    HomePageTabActivityVM homePageTabVM5 = getHomePageTabVM();
                    if (homePageTabVM5 != null && (recommendC2SelectedEvent2 = homePageTabVM5.getRecommendC2SelectedEvent()) != null) {
                        recommendC2SelectedEvent2.setValue(TuplesKt.to(Boolean.FALSE, "default"));
                    }
                }
            }
        } else {
            FragmentTabHost fragmentTabHost7 = this.g;
            if (fragmentTabHost7 != null) {
                FragmentTabHostExtKt.addFragmentClass$default(fragmentTabHost7, TeenRecommendFeedFragment.class, "tab_name_recommend_feed", null, 4, null);
            }
            HomePageTabActivityVM homePageTabVM6 = getHomePageTabVM();
            if (homePageTabVM6 != null && (recommendC2SelectedEvent = homePageTabVM6.getRecommendC2SelectedEvent()) != null) {
                recommendC2SelectedEvent.setValue(TuplesKt.to(Boolean.FALSE, "default"));
            }
        }
        vV(new ALambdaS912S0100000_28(this, 564));
        TeenModeEnterOptService teenModeEnterOptService = TeenModeEnterOptService.INSTANCE;
        if (teenModeEnterOptService.needAgeScopeV2PageShown()) {
            teenModeEnterOptService.setAgeScopeV2PageHasShown();
            SmartRouter.buildRoute(getContext(), "//teen_mode_only/teen_new_user_guide").open();
        }
        TeenLaunchTaskUtils.LIZIZ(AFLambdaS326S0000000_28.get$arr$(626), AFLambdaS326S0000000_28.get$arr$(627));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0027  */
    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) throws java.lang.Throwable {
        /*
            r4 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Class<com.ss.android.ugc.aweme.teen.api.ITeenHomepageService> r0 = com.ss.android.ugc.aweme.teen.api.ITeenHomepageService.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.Object r2 = com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(r0)
            com.ss.android.ugc.aweme.teen.api.ITeenHomepageService r2 = (com.ss.android.ugc.aweme.teen.api.ITeenHomepageService) r2
            r3 = 2131572299(0x7f0d364b, float:1.8770305E38)
            if (r2 == 0) goto L27
            androidx.fragment.app.FragmentActivity r1 = r4.requireActivity()
            java.lang.String r0 = "requireActivity(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "TeenRecommendFeedNitaView"
            android.view.View r2 = r2.LIZIZ(r1, r3, r0)
            if (r2 != 0) goto L2c
        L27:
            r0 = 0
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r5, r3, r6, r0)
        L2c:
            r0 = 2131398097(0x7f0a8dd1, float:1.8416982E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            com.bytedance.ies.uikit.tabhost.FragmentTabHost r1 = (com.bytedance.ies.uikit.tabhost.FragmentTabHost) r1
            r4.g = r1
            if (r1 == 0) goto L3d
            r0 = 1
            r1.setHideWhenTabChanged(r0)
        L3d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.recommendfeed.ui.TeenRecommendContainerFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
