package com.ss.android.ugc.aweme.discover.service;

import X.AbstractC1559250qZM;
import X.C0Y7Q;
import X.C0YZM;
import X.C1331610keC;
import X.C1572290quO;
import X.C19P7;
import X.C19PF;
import X.C19PN;
import X.InterfaceC1193530h3U;
import X.InterfaceC898180Z5h;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardDisplayInfo;
import com.ss.android.ugc.aweme.discover.model.HotSpotShootModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* loaded from: classes40.dex */
public interface IHotSpotFeedService {
    public static final C1331610keC Companion = C1331610keC.LIZ;

    HotSpotParam buildParam(HotListStruct hotListStruct, String str, Aweme aweme, String str2);

    void changeRelateStateByHotSpotHelper(boolean z);

    QUIModule createCommentHotSpotListQModule(String str);

    QUIModule createDetailPagePanelHotspotModule();

    QUIModule createFeedLayerMaskQModule();

    QUIModule createFeedLayerMaskQModuleV2();

    QUIModule createFollowHotSpotListQModule(String str);

    HotSpotBoardDisplayInfo createHotSpotBoardDisplayInfo(String str);

    C19PF createHotSpotBrandViewHolder(ViewStub viewStub);

    C0Y7Q createHotSpotDogTagView(ViewGroup viewGroup);

    QUIModule createHotSpotListQModule();

    QUIModule createHotSpotListQModule(String str);

    C19PN createHotSpotTopWidget(ViewGroup viewGroup);

    QUIModule createJXHotSpotListQModule(String str, Integer num);

    LynxUIWrapper<? extends View> createLynxStrokeView(C1572290quO c1572290quO);

    QUIModule createSearchOuterHotspotModule();

    boolean enableHotSpotXtab();

    String getAllSceneHotSpotMap(Aweme aweme);

    long getClientAIPrefetchDelayTime();

    HotSearchItem getCurSpot(FragmentActivity fragmentActivity);

    Map<String, Integer> getHotSpotFeedBottomViewLayoutIds();

    @Deprecated(message = "请使用IHotSpotFeedService.hotspotLabelHelper", replaceWith = @ReplaceWith(expression = "IHotSpotFeedService.hotspotLabelHelper", imports = {}))
    InterfaceC898180Z5h getHotSpotLabelHelper();

    List<AbstractC1559250qZM> getHotSpotLynxBehaviour(ContextProviderFactory contextProviderFactory);

    InterfaceC1193530h3U getHotSpotTabLayout(Context context);

    Fragment getHotSpotXTabFragment();

    C19P7 getHotSpotYellowBarPreloadConfig();

    int getHotspotCacheMaxSize();

    C0YZM getHotspotGuideHelper();

    BaseComponent<? extends ViewModel> getLandingComponent();

    Map<String, String> getMap(Context context);

    boolean handleScannedHotSearchUri(String str);

    void hotSpotDiscussCommentBindView(Context context, Aweme aweme, ViewGroup viewGroup, View.OnClickListener onClickListener, String str);

    void hotSpotLatestProgressCommentBindView(Context context, Aweme aweme, ViewGroup viewGroup, View.OnClickListener onClickListener, String str);

    boolean hotspotXTabUseMustSee();

    Intent intent(Context context, HotSpotParam hotSpotParam, String str);

    Intent intent(Context context, HotSpotParam hotSpotParam, String str, boolean z);

    boolean isClientAIPrefetchSearch();

    boolean isEnableClickSearchPrefetch();

    boolean isEnableCustomChannelBackground();

    boolean isEnableHotCombineWidgetGuide();

    boolean isEnableHotSoonCommonBottomBar();

    boolean isEnableHotspotCacheDir();

    boolean isEnableHotspotSearchAIPullRefresh();

    boolean isEnableHotspotSearchAITab();

    boolean isEnableHotspotSearchTabPreload(String str);

    boolean isEnablePressSearchPrefetch();

    boolean isEnableSearchPrefetch();

    boolean isHotSearchBillboardEnable();

    boolean isHotSpotChannelShowing();

    boolean isHotSpotListQModule(QUIModule qUIModule);

    boolean isHotSpotShootSameAIStyleEnable();

    boolean isTrendingNew(HotSearchItem hotSearchItem);

    boolean isTrendingPageHideAnchor(Aweme aweme);

    boolean isTrendingPageHideAnchorV2(Aweme aweme);

    void launchHotSpot(Context context, HotSpotParam hotSpotParam);

    void launchHotSpot(Context context, HotSpotParam hotSpotParam, String str, boolean z, String str2, boolean z2);

    void launchHotSpot(Context context, HotSpotParam hotSpotParam, boolean z);

    void launchTrendingBoard(Context context, Intent intent);

    boolean matchForHotSpot(String str, String str2);

    void mobEnterHomepageTrending(String str, String str2, String str3);

    boolean needHotListCard();

    List<IBridgeMethod> registerHotSpotModuleBridge(ContextProviderFactory contextProviderFactory);

    void shootSameStyle(Activity activity, HotSpotShootModel hotSpotShootModel);

    boolean useNewBrand();

    /* renamed from: com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService$-CC, reason: invalid class name */
    /* loaded from: classes22.dex */
    public final /* synthetic */ class CC {
        static {
            C1331610keC c1331610keC = IHotSpotFeedService.Companion;
        }

        public static InterfaceC898180Z5h getHotspotLabelHelper() {
            IHotSpotFeedService.Companion.getClass();
            return C1331610keC.LIZJ;
        }

        public static IHotSpotFeedService getInst() {
            IHotSpotFeedService.Companion.getClass();
            return C1331610keC.LIZIZ;
        }
    }
}
