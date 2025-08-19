package com.ss.android.ugc.aweme.commerce.service;

import X.C0W64;
import X.C1025820cgz;
import X.C1026560ciB;
import X.C1027860ckH;
import X.C1042500d7t;
import X.C21629419e5;
import X.C2254591D6g;
import X.C920760ZxX;
import X.InterfaceC1026540ci9;
import X.InterfaceC1026680ciN;
import X.InterfaceC1026840cid;
import X.InterfaceC1027710ck2;
import X.InterfaceC1028290cky;
import X.InterfaceC1028550clO;
import X.InterfaceC1028590clS;
import X.InterfaceC1028730clg;
import X.InterfaceC1042510d7u;
import X.InterfaceC1042690d8C;
import X.InterfaceC1271570j5M;
import X.InterfaceC1271760j5f;
import X.InterfaceC1277160jEN;
import X.InterfaceC1292220jcf;
import X.InterfaceC1350730l92;
import X.InterfaceC1351100l9d;
import X.InterfaceC1354870lFi;
import X.InterfaceC1668770tQ0;
import X.InterfaceC1846640y2t;
import X.InterfaceC19403410ov;
import X.InterfaceC19407610pb;
import X.InterfaceC20666515nA;
import X.InterfaceC2238708j8;
import X.InterfaceC546080LNb;
import X.InterfaceC594690NEa;
import X.InterfaceC922690a0e;
import X.InterfaceC927830a8w;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.util.Pair;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.end.EcomWindowRankGuideCardData;
import com.bytedance.android.livesdk.end.EndingPageShopCardInfo;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.IMallBubbleService;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.service.models.MallTabIconConfig;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public interface ICommerceService {

    /* loaded from: classes24.dex */
    public static final class DefaultImpls {
    }

    void addARAnchorPublishExtension(ArrayList<Pair<Class<?>, IAVPublishExtension<?>>> arrayList);

    void addBannerHideListener(Function1<? super String, Unit> function1);

    void addBannerShowListener(Function3<? super JSONObject, ? super String, ? super Boolean, Unit> function3);

    void addBrandMallFractionListener(Function2<? super String, ? super WindowManager, Unit> function2, Function2<? super String, ? super Integer, Unit> function22, Function1<? super String, Unit> function1);

    void addFractionListener(Function2<? super String, ? super Float, Unit> function2, Function2<? super String, ? super Integer, Unit> function22, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super String, Unit> function14, Function2<? super String, ? super String, Unit> function23);

    void addGoodsPublishExtension(ArrayList<Pair<Class<?>, IAVPublishExtension<?>>> arrayList);

    void addMediaWrapperView(List<Object> list);

    void addOrderShowPostCallback(String str);

    void anchorPreloadInnerFlow();

    void bindBarrageTagLayout(Aweme aweme, RemoteImageView remoteImageView, DmtTextView dmtTextView);

    void businessGoodsDraftInfoClearCache();

    void businessGoodsDraftInfoRemoveUserSetting(String str);

    boolean canShowShopFeedAnchor(Aweme aweme);

    boolean cansShowFoodTakeoutCommentHeader();

    Object checkCreateECCommonAnchor(Object obj, ViewGroup viewGroup, Activity activity, String str, int i, OnShowHeightChangeListener onShowHeightChangeListener);

    boolean checkIsMallFragment(Fragment fragment);

    void checkLawHint(Context context, long j, Function2<? super Boolean, ? super Boolean, Unit> function2);

    void checkShopDraft(String str);

    boolean checkShowGoodsLabelDialog(Context context);

    boolean checkTowHopPageIntercept(String str, Uri uri, boolean z);

    void clearMallRedPointData();

    void clickECVideoAnchor(int i, Aweme aweme, String str, Activity activity, View view);

    void clickFeedMallAnchor(Activity activity, Aweme aweme, String str, View view);

    AmeBaseFragment createCollectGoodsFragment();

    String createDurationMonitor(String str);

    void createECCommonAnchorExtension(ArrayList<Pair<Class<?>, IAVPublishExtension<?>>> arrayList);

    Object createECInstantAnchor(ViewGroup viewGroup, Activity activity, String str, FeedParam feedParam, int i, OnShowHeightChangeListener onShowHeightChangeListener, int i2);

    Object createECMarkAnchor(ViewGroup viewGroup, Activity activity, String str, String str2, FeedParam feedParam);

    Object createECTakeoutAnchor(ViewGroup viewGroup, Activity activity, String str, FeedParam feedParam, int i, int i2);

    Fragment createMallEntranceFragment();

    void createOrderShowAnchorExtension(ArrayList<Pair<Class<?>, IAVPublishExtension<?>>> arrayList);

    InterfaceC1028590clS createPicGoodsAnchorView(ViewGroup viewGroup);

    InterfaceC922690a0e createProductCardView(Context context);

    Object createShopFeedsAnchor(ViewGroup viewGroup, Activity activity, String str, FeedParam feedParam, int i, OnShowHeightChangeListener onShowHeightChangeListener, int i2, boolean z);

    InterfaceC927830a8w createVideoPlaybackFragment(Bundle bundle);

    void directCall(Activity activity, String str, boolean z);

    void ecAnchorPublishExtensionClick(int i, UrlModel urlModel, String str);

    boolean enableCollectYataReconsitution();

    boolean enableRouteToMallEvent();

    boolean enableVideoScale();

    InterfaceC1354870lFi generateProductNavView(Context context);

    InterfaceC1271760j5f generateRegisterRouter();

    Map<String, String> getAnchorEventData(Aweme aweme, String str);

    InterfaceC1277160jEN getAppLifecycleObserver();

    Aweme getAwemeById(String str);

    Class<?> getBottomCartFragmentClazz();

    Class<?> getBottomMallFragmentClazz();

    int getCommentHeaderAnchorLayoutID();

    boolean getCommerceBulletExperiment();

    Map<String, String> getCommerceEventParams(Aweme aweme);

    InterfaceC1271570j5M getCommerceRoutes();

    InterfaceC546080LNb getECAwemeListModelListener();

    InterfaceC594690NEa getECClientAIService();

    AnchorInfo getECFoodTakeoutAnchorInfoCache(String str);

    RecyclerView.OnScrollListener getECFpsPerformanceMonitor(String str);

    int getECInstantAnchorLayoutId(Integer num);

    InterfaceC1026540ci9 getECPlayerControllerService();

    InterfaceC1351100l9d getECShareMonitorService();

    int getECTakeoutAnchorLayoutId(Integer num);

    InterfaceC1668770tQ0 getECVideoViewHolder(Context context, Fragment fragment, View view, FrameLayout frameLayout, FrameLayout frameLayout2, int i, FeedParam feedParam, String str, Object obj);

    String getEcomImageClickFrame(Aweme aweme);

    String getEcomTuwenGuideInfo(Aweme aweme);

    String getEcomTuwenPostType(Aweme aweme);

    String getEcomTuwenType(Aweme aweme);

    InterfaceC1028290cky getFoodTakeoutAnchorHelper();

    String getFullScreenMallSceneId();

    Map<String, String> getGrassLogParams();

    Map<String, String> getGrassParams(String str, String str2);

    String getHomepageTopMallTitle();

    Map<String, Object> getHostBridgeMethods(Context context, Object obj);

    AnchorInfo getInstantAnchorInfoCache(String str);

    HashSet<String> getInstantCommonAnchorAIdCache();

    InterfaceC1026680ciN getJumpTabInfoService();

    LegoTask getLegouDownloadTask();

    InterfaceC1028730clg<EcomWindowRankGuideCardData> getLiveEndWindowRankCardService(EcomWindowRankGuideCardData ecomWindowRankGuideCardData);

    List<Class<? extends Activity>> getLivePlayActivityClass();

    BaseComponent<ViewModel> getMPFMallComponent();

    IMallBubbleService getMallBubbleService();

    LegoTask getMallColdStartTask();

    AbsGlobalNitaView getMallEntranceFragmentNitaView();

    LegoTask getMallLynxCardPreloadTask();

    Map<String, String> getMallMarketingRequestQueryWithParams(String str);

    C2254591D6g getMallRedPointData();

    MallTabIconConfig getMallTabIconConfig();

    LegoTask getMixedMallConfigPreloadTask();

    QUIModule getOrderVideoPurchaseModule(int i);

    InterfaceC1292220jcf getPreConnectMobNetworkPartner();

    String getPreviousPage();

    InterfaceC19403410ov getProductCardService();

    AbsFragment getProductCommentFragment(Aweme aweme, VideoCommentPageParam videoCommentPageParam);

    InterfaceC1027710ck2 getProductCommentService();

    QUIModule getProductImageButtonModule();

    InterfaceC19407610pb getProfileMallCardEntryService();

    InterfaceC19407610pb getProfileOrderCardEntryService();

    Class<? extends BaseSideBarCellComponent> getProfileSideBarComponent();

    Function1<Object, Unit> getPublishVideoCB();

    LegoTask getPushCouponWhenExistsTask();

    InterfaceC1042510d7u getSP(Context context);

    InterfaceC1026840cid getSettingPageService();

    InterfaceC1350730l92 getShareBeforeReturnService();

    InterfaceC1028550clO getShareBeforeShareService();

    C0W64 getShareEventDataService();

    InterfaceC1846640y2t getShareExperimentService();

    InterfaceC20666515nA getShareService();

    int getShopFeedsAnchorLayoutId(Integer num);

    int getShopFeedsAnchorLayoutIdAdapt();

    InterfaceC1028730clg<EndingPageShopCardInfo> getShopLiveEndCardService(EndingPageShopCardInfo endingPageShopCardInfo);

    InterfaceC19407610pb getShopWindowCardEntryService();

    List<IInterceptor> getShoppingInterceptor();

    Class<? extends BaseSideBarCellComponent> getSideBarCellClazz();

    Class<? extends BaseSideBarEntranceComponent> getSideBarEntranceClazz();

    List<String> getSimpleProductIds(Aweme aweme);

    C920760ZxX getSimplePromotionFromAweme(Aweme aweme);

    boolean getTabMallTheme();

    int getTagAnchorDefaultDrawable(int i);

    Map<String, String> getVideoGuideMallForInflowFeed();

    View getViewByAsyncInflater(Context context, int i, ViewGroup viewGroup, boolean z);

    void goBindTaobao(String str, Context context);

    boolean handleMallBootIntent(Intent intent, String str, String str2);

    void handleMallDrainagePreload(String str);

    Map<String, Object> handleMallSchema(Uri uri);

    boolean handleScannedSharedShopSchemaUrl(String str, int i, String str2, Function0<Unit> function0);

    boolean handleScannedSharedVideoSchemaUrl(String str, int i, String str2, Map<String, String> map);

    boolean handleStatusBarOnMainTabChanged(Activity activity, String str);

    boolean hasMPFMallComponent();

    int hasSearchSimilarProductPermission();

    void init();

    boolean isCommerceVideo(String str);

    boolean isECAnchor(int i);

    boolean isECAnchorWithSelectPage(int i);

    boolean isECFoodTakeoutAnchor(Object obj);

    boolean isECInstantAnchor(Object obj);

    boolean isHitNewProductCardExp();

    boolean isHuaweiFoldableDevice();

    boolean isLiveRoomCartShow();

    boolean isMallNeedGetGrassParams(String str);

    boolean isMultiTabMallFragment(Fragment fragment);

    boolean isPDPExpanded();

    boolean isPhotoProductDataErrorEnable();

    boolean isShopAnchorDialogShow(Context context);

    boolean isShopFeedsAnchor(Object obj);

    boolean isTabMallBottomBarTheme();

    void jumpProductDetailFromProductImage(Context context, View view, View view2, ImageUrlStruct imageUrlStruct, String str, Aweme aweme, C1026560ciB c1026560ciB, String str2, String str3, String str4);

    void jumpToOriginMall(Bundle bundle);

    void logAndStartAnchorV3(Context context, Aweme aweme, String str, String str2, long j, User user, String str3, String str4, String str5, String str6, long j2, String str7, JSONObject jSONObject, Map<String, String> map, boolean z, boolean z2, boolean z3, String str8);

    void logClickEnterTagDetail(String str, String str2, String str3);

    void logCommerceAnchorShowEvent(Aweme aweme);

    void logCommerceEvents(String str, C1027860ckH c1027860ckH);

    void logCommerceTag(Context context, Aweme aweme, String str);

    void logEcomProductTuwenFrameShowEvent(Aweme aweme, String str, String str2);

    void mallAddSchemaTimeLister(Bundle bundle, String str);

    void markOrderLogisticsMessagRead(int i);

    IInterceptor nativeMallInterceptor();

    boolean nativeMallPopupActive();

    boolean needFixMultiReport(Aweme aweme, Object obj);

    boolean needMainTabShowConfig();

    boolean needPicShowGoodsLabel();

    boolean needProductPhotoFetchColor();

    boolean needShowProductCommentFragment(Aweme aweme);

    void notifyMallBlockPopups(boolean z, String str);

    void notifyMallPageVisibilityChange(FragmentActivity fragmentActivity, boolean z);

    void onClickToMall();

    void onFeedAnchorClick(Context context, Aweme aweme, SimplePromotion simplePromotion, boolean z, String str, String str2, String str3, long j, String str4, String str5, JSONObject jSONObject, String str6, C1025820cgz c1025820cgz, Function0<Unit> function0, OnShowHeightChangeListener onShowHeightChangeListener, int i, String str7, View view, Boolean bool, Fragment fragment, String str8);

    void onFeedMallAnchorClick(Activity activity, String str);

    void onInnerVideoProductCardClick(Context context, Aweme aweme, String str, String str2, String str3, boolean z, String str4, String str5, String str6, String str7, JSONObject jSONObject);

    void onMallRouterHandle(Bundle bundle, Map<String, Object> map);

    Object onReceiveMessage(String str);

    void onTrimMemory(int i);

    void openCommerceRouterSchema(Activity activity, String str);

    void openTaobao(Context context, String str, String str2, String str3, String str4, String str5, String str6, Function2<? super Boolean, ? super Boolean, Unit> function2);

    void openThirdPlatform(Activity activity, C1042500d7t c1042500d7t);

    void openThirdPlatformFromLive(Activity activity, String str, Bundle bundle);

    void openWithRifle(Context context, String str, Bundle bundle);

    void parseCommerceSetting(JSONObject jSONObject);

    void postGrassEvent(String str);

    void preInitECSdk();

    void prefetchMallApis(String str);

    void preloadLayout(Context context, List<Integer> list, boolean z);

    void preloadMultiTabMallLayout(Context context);

    void preloadPdpBySchema(Context context, String str);

    void preloadShopFromAD(String str);

    void registerABSDKSettings();

    void registerECFeedCardEvent();

    void registerEcomTopTabMallActionRecordTabEvent();

    void registerLeafCategoriesEvent();

    void registerLoadMallBottomTabEvent();

    void registerPitayaGrassEvent();

    void registerPitayaPredictEnterMall();

    void registerPitayaShopFeedsAnchorPreloadEvent();

    void releaseMallDataEngine(boolean z);

    void removeFractionListener(Function2<? super String, ? super Float, Unit> function2, Function2<? super String, ? super Integer, Unit> function22, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, Function1<? super String, Unit> function14, Function2<? super String, ? super String, Unit> function23);

    void reportAndRemoveDurationMonitor(String str);

    void reportPluginInstallTime(String str, long j, boolean z);

    void requestForShoppingAccess(Context context, String str);

    void runMallSubsidyBootPreTask(String str, String str2, boolean z);

    void runMallSubsidyNaRedirectPreTask(String str);

    void saveShopFeedsAnchorReqParam(Context context, Aweme aweme, SimplePromotion simplePromotion, String str, String str2, String str3, String str4);

    void setCommerceHybridListModel(String str);

    void setECKolVideoListModel(String str);

    void setECommerceListModel(String str);

    void setLawHintShowed(long j);

    void setReplaceToBottomMallTab(boolean z);

    void setReplaceToTopMallTab(boolean z);

    void setSearchSimilarProductSettings(Context context, boolean z);

    void shopFeedsAnchorSetMOnInternalEventListener(Object obj, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8);

    void showAnchorBubble(RemoteImageView remoteImageView);

    void showAwemeDetailLynxWidget(Context context, String str, Function1<? super JSONObject, Unit> function1, ViewGroup viewGroup);

    boolean showECAnchor(Aweme aweme);

    void showGallery(Context context, int i, int i2, List<String> list, List<String> list2, List<String> list3, boolean z, boolean z2, Function1<? super Integer, Unit> function1, Function1<? super Integer, Unit> function12);

    boolean showMallTeachPopupWindow(String str, String str2);

    String showTaskBanner(Context context, Map<String, ? extends Object> map, FrameLayout frameLayout);

    void startOrStopMetricDurationMonitor(boolean z, String str, String str2);

    void startShopCollectionActivity(Context context, String str, String str2, String str3, String str4, String str5, Long l, JSONObject jSONObject);

    void tryCheckRealName(Context context, String str, String str2, InterfaceC1042690d8C interfaceC1042690d8C);

    void tryCloseInnerPage(String str);

    boolean twoHopPageRedirect(Context context, String str, Uri uri, boolean z, Function0<Unit> function0);

    void unRegisterMallPitaya();

    void verifyABtestAnchor();
}
