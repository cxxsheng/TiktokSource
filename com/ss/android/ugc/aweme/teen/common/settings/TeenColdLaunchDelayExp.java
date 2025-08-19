package com.ss.android.ugc.aweme.teen.common.settings;

import X.C1305580jyD;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

@ABKey(preciseExperiment = true, value = "teen_cold_launch_delay")
/* loaded from: classes22.dex */
public final class TeenColdLaunchDelayExp {

    @Group(isDefault = true, value = "无优化")
    public static final C1305580jyD LIZ = new C1305580jyD(false, CollectionsKt__CollectionsKt.mutableListOf("TeenAmeBaseFragment_fitsStatusBarOverlap", "TeenBaseFeedPanel_doAdaptation", "TeenBaseFeedPanel_fpsMonitor", "TeenBaseFeedViewHolder_bind", "TeenBaseFeedViewHolder_initView", "TeenFeedViewHolder_bind", "TeenFeedViewHolder_onViewHolderSelected_seekbar", "TeenFeedViewHolder_onViewHolderSelected_landscapePlayEntrance", "TeenFeedViewHolder_onViewHolderSelected_feedDescModule", "TeenFeedViewHolder_init", "TeenBaseFeedFragment_initQUIManager", "TeenPlayerImpl_startLoadProgressThumbRx", "TeenBaseFeedVideoMobComponent_initMobPresenter", "MainBottomTabView_init", "MainBottomTabView_setActivity_observeTopTabChangedIfNeeded", "MainBottomTabView_setTabs_TeenC2RecommendExp", "TeenMainFragment_onViewCreated", "TeenHomePageUmbrellaComponent_initActions", "TeenHomePageFragment_fitsStatusBarOverlap", "TeenHomePageFragment_initViewModel", "TeenHomePageFragment_onTeenModeSettingsResponse", "TeenHomePageFragment_onViewCreated", "TeenMainPageFragment_initViewModel_recommendTabSelectedEvent", "TeenMainPageFragment_initViewModel_recommendC2SelectedEvent", "TeenMainPageFragment_initViewModel_noticeTabRedDot", "TeenMainPageFragment_onTabSwitched", "TeenMainPageFragment_onViewCreated_accountTeenChangeListener", "TeenMainPageFragment_onViewCreated_discoverPopoverManager", "TeenMainPageFragment_onViewCreated_publishGuideHelper", "TeenMainFragmentProxy_initViewModel_updateEnterAweme", "TeenMainFragmentProxy_onViewCreated", "TeenMainPageFragmentUIInit_initViewAndTabs", "HomeTopColorHelper_changeColor", "TeenHomeTabPopoverGuideComponent_onViewCreated", "TeenMineTabPopoverGuideComponent_tryShowPopover", "TeenAwemeListFragment_initStatus", "TeenRecommendContainerFragment_initVisibilityChangeListener", "TeenRecommendContainerFragment_onViewCreated", "TeenRecommendFeedFragment_initVoiceSearch", "TeenSubscribeFeedFragment_initStatusView", "TeenSubscribeFeedFragment_onViewCreated", "TeenMainActivity_onResume", "TeenMainActivity_setStatusBarColor", "TeenProfileAuthorFragment_initViews", "ComplianceManager_tryMobComplianceSetting", "CompliancePresenter_getComplianceSetting"), CollectionsKt__CollectionsKt.mutableListOf("TeenMainPageFragmentUIInit_initViewAndTabs"));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(542));

    public static boolean LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Lazy lazy = LIZIZ;
        if (((C1305580jyD) lazy.getValue()).LIZJ() && ((C1305580jyD) lazy.getValue()).LIZIZ().contains(key) && !((C1305580jyD) lazy.getValue()).LIZ().contains(key)) {
            return true;
        }
        return false;
    }
}
