package com.bytedance.android.livesdkapi.service;

import X.AbstractBinderC1450780nkP;
import X.AbstractC272200Aet;
import X.AbstractC945640abf;
import X.AnonymousClass0690;
import X.C06AC;
import X.C073F;
import X.C07L9;
import X.C07N2;
import X.C07RV;
import X.C0B36;
import X.C0ZTJ;
import X.C1407900mdF;
import X.C1445430nbm;
import X.C1485210odw;
import X.C1HOT;
import X.C280640AsV;
import X.C282550Ava;
import X.C922850a0u;
import X.InterfaceC1012920cMB;
import X.InterfaceC1092620eQj;
import X.InterfaceC1236290iAS;
import X.InterfaceC1292360jct;
import X.InterfaceC1407190mc6;
import X.InterfaceC1407300mcH;
import X.InterfaceC1407340mcL;
import X.InterfaceC1407350mcM;
import X.InterfaceC1407370mcO;
import X.InterfaceC1407380mcP;
import X.InterfaceC1407390mcQ;
import X.InterfaceC1407400mcR;
import X.InterfaceC1407410mcS;
import X.InterfaceC1407420mcT;
import X.InterfaceC1407430mcU;
import X.InterfaceC1407440mcV;
import X.InterfaceC1407460mcX;
import X.InterfaceC1407470mcY;
import X.InterfaceC1407480mcZ;
import X.InterfaceC1407490mca;
import X.InterfaceC1407500mcb;
import X.InterfaceC1407510mcc;
import X.InterfaceC1407520mcd;
import X.InterfaceC1407530mce;
import X.InterfaceC1407540mcf;
import X.InterfaceC1407780md3;
import X.InterfaceC1410430mhK;
import X.InterfaceC1416190mqc;
import X.InterfaceC1416290mqm;
import X.InterfaceC1445490nbs;
import X.InterfaceC1448000nfv;
import X.InterfaceC1448010nfw;
import X.InterfaceC1453760npD;
import X.InterfaceC15942065x;
import X.InterfaceC1640410sgG;
import X.InterfaceC21151517jC;
import X.InterfaceC2266921DhP;
import X.InterfaceC2267101Dhh;
import X.InterfaceC278940Apl;
import X.InterfaceC278990Apq;
import X.InterfaceC279930ArM;
import X.InterfaceC282640Avj;
import X.InterfaceC283580AxF;
import X.InterfaceC310590Bzi;
import X.InterfaceC311710C3q;
import X.InterfaceC639530Ow0;
import X.InterfaceC670190QAk;
import X.InterfaceC819210Vy8;
import X.InterfaceC890390Ype;
import X.InterfaceC902890ZNk;
import X.InterfaceC904320ZSx;
import X.InterfaceC908010Zcy;
import X.InterfaceC910970Zhk;
import X.InterfaceC914390ZnG;
import X.InterfaceC915710ZpO;
import X.InterfaceC916060Zpx;
import X.InterfaceC926660a73;
import X.InterfaceC926810a7I;
import X.InterfaceC927350a8A;
import X.InterfaceC944200aZL;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.format.service.IFormatSDKService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerLayoutManager;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.platformplayer.layout.LayoutContextCollect;
import com.bytedance.android.live.platformplayer.layout.LivePlayerLayoutContext;
import com.bytedance.android.livesdk.chatroom.multitask.ILiveInnerDependentTaskHelper;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalVideoService;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.listener.IEnterReplayCallback;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdkapi.ILiveMiscService;
import com.bytedance.android.livesdkapi.IRecordStub;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.auth.IAuthRoutine;
import com.bytedance.android.livesdkapi.broadcast.IBroadcastMiniAppService;
import com.bytedance.android.livesdkapi.browse.ILiveBrowserService;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.android.livesdkapi.coin.CoinTaskStatus;
import com.bytedance.android.livesdkapi.config.FastStartLiveConfig;
import com.bytedance.android.livesdkapi.customize.ICustomizeTool;
import com.bytedance.android.livesdkapi.depend.live.ILiveMessageBridge;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILivePreviewContainer;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.IDislikeRepository;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.feed.ILiveFeedOuterService;
import com.bytedance.android.livesdkapi.feed.IOpenFeedRepository;
import com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign;
import com.bytedance.android.livesdkapi.feed.constant.FeedType;
import com.bytedance.android.livesdkapi.feed.manager.IInteractFeedViewManager;
import com.bytedance.android.livesdkapi.feed.manager.ILivePreviewKtvComponentWidget;
import com.bytedance.android.livesdkapi.feed.manager.ISingleBroadcastPreviewKtvComponent;
import com.bytedance.android.livesdkapi.feed.open.IOpenLiveListFactory;
import com.bytedance.android.livesdkapi.gamecp.IGameCpService;
import com.bytedance.android.livesdkapi.hybrid.ILiveHybridTool;
import com.bytedance.android.livesdkapi.lifecycle.ILiveLifecycle;
import com.bytedance.android.livesdkapi.livestate.ILiveStateChecker;
import com.bytedance.android.livesdkapi.livestate.ILiveStateService;
import com.bytedance.android.livesdkapi.livetrace.ILiveCloudGameTraceMonitor;
import com.bytedance.android.livesdkapi.livetrace.ILiveGameTraceMonitor;
import com.bytedance.android.livesdkapi.log.IAuthLogHelper;
import com.bytedance.android.livesdkapi.message.IPreviewMessageManager;
import com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService;
import com.bytedance.android.livesdkapi.model.AbsLiveMessage;
import com.bytedance.android.livesdkapi.model.ParseSeiData;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.monitor.ILiveHybridMonitor;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.livesdkapi.preview.IPreviewSeiService;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClientPool;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerFunctionHandler;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePreviewCoverView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePreviewFragment;
import com.bytedance.android.livesdkapi.roomplayer.ILivePurePreviewView;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LiveMetricsParams;
import com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService;
import com.bytedance.android.livesdkapi.service.vs.IVSVideoService;
import com.bytedance.android.livesdkapi.setting.HostSettingKey;
import com.bytedance.android.livesdkapi.share.ILiveQrCodeShareHelper;
import com.bytedance.android.livesdkapi.test.ILiveTestService;
import com.bytedance.android.livesdkapi.urge.IExternalGiftService;
import com.bytedance.android.livesdkapi.util.IInteractPlayView;
import com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics;
import com.bytedance.android.livesdkapi.view.ILivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.android.livesdkapi.wallet.ILiveCJPayObserver;
import com.bytedance.android.livesdkapi.wallet.ILiveRealNameCallback;
import com.bytedance.android.openlive.realtime.IUserRealtimeSignalFeature;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public interface ILiveService extends IMiddlewareLiveService, InterfaceC1407410mcS {
    Observable<Unit> addExternalJsBridgeFactory(String str, AbstractC945640abf abstractC945640abf);

    void addParamsToFEGlobalProps(Map<String, Object> map);

    void addPrefetchInfoToWeb(Intent intent, HashMap<String, String> map);

    void addRoomLifecycleObserver(long j, IRoomLifecycleObserver iRoomLifecycleObserver);

    void addXBridgeList(ArrayList<Class<?>> arrayList);

    IAnnouncementService announcementService();

    void asyncCheckRoomStatus(long j, InterfaceC279930ArM interfaceC279930ArM);

    /* bridge */ /* synthetic */ void asyncCheckRoomStatus(long j, String str, InterfaceC278990Apq interfaceC278990Apq);

    void asyncCommerceFlashBubble();

    void asyncCommerceGoodsPageStatus(int i);

    /* bridge */ /* synthetic */ IAuthRoutine authRoutine();

    void blockVSLiveRotate(Boolean bool);

    boolean canHandleScheme(Uri uri);

    Boolean canShowLandeScape(Room room);

    void changeCoverVisibility(boolean z);

    void changePublishStatus(ILiveRecordService.PublishStatus publishStatus, int i);

    void cjPay(Context context, String str, String str2, Map<String, String> map, String str3, Map<String, String> map2, Map<String, String> map3, ILiveCJPayObserver iLiveCJPayObserver);

    Long clearAppAssetDir(boolean z);

    /* bridge */ /* synthetic */ void clearGiftMarkResource();

    void clearMarkResource();

    Bundle clearOverdueResource();

    void clearSensitiveLRUAsset();

    void closeDrawer(Activity activity);

    void closeRoom(String str);

    AbstractBinderC1450780nkP creatBgBroadcastBinder();

    Fragment createCommonVerifyFragment(Context context, Bundle bundle);

    IMessageManager createCustomSceneMessageManager(String str, long j, Context context, Map<String, String> map);

    Fragment createFansClubAutoLightFragment();

    InterfaceC819210Vy8 createLiveBgBroadcastFragment(Bundle bundle);

    Fragment createLiveBroadcastFragment(InterfaceC15942065x interfaceC15942065x, Bundle bundle);

    InterfaceC1416290mqm createLiveBrowserFragment(Bundle bundle);

    InterfaceC927350a8A createLiveDistributionController(boolean z, C282550Ava c282550Ava);

    Fragment createLiveDynamicFragment(long j, Bundle bundle);

    /* bridge */ /* synthetic */ View createLiveEntranceView(Context context);

    Fragment createLiveGiftAdFragment();

    Fragment createLiveLynxFragment(Context context, Bundle bundle);

    Fragment createLiveLynxFragmentWithLifecycle(Context context, Bundle bundle, CommonLifecycle commonLifecycle);

    Fragment createLiveNotificationSettingFragment(Bundle bundle);

    InterfaceC1407540mcf createLiveResponseExtraInfoParser();

    InterfaceC282640Avj createLiveRoomFragment(long j, Bundle bundle);

    Fragment createLiveSettingFragment();

    Fragment createLiveSubBroadcastFragment(InterfaceC15942065x interfaceC15942065x, Bundle bundle);

    /* bridge */ /* synthetic */ InterfaceC1407380mcP createLiveVerticalViewPager(Context context);

    IPaidLivePresenter createPaidLivePresenter();

    IPaidLiveTraceMonitor createPaidLiveTraceMonitor();

    ILivePreviewContainer createPreviewContainerFragment(Bundle bundle);

    /* bridge */ /* synthetic */ void createPreviewContainerFragment(Context context, Bundle bundle, InterfaceC1448000nfv interfaceC1448000nfv);

    IPreviewMessageManager createPreviewMessageManager(Context context, long j, Map<String, String> map);

    AbstractC272200Aet createRoomListProvider(C922850a0u c922850a0u);

    /* bridge */ /* synthetic */ InterfaceC1416290mqm createSimpleBrowserFragment(Bundle bundle);

    InterfaceC1453760npD createStartLiveFragment();

    /* bridge */ /* synthetic */ void createStartLiveFragment(Context context, Bundle bundle, InterfaceC1448010nfw interfaceC1448010nfw);

    Fragment createTakeTicketFragment(Intent intent);

    IMessageManager createUnifyMessageManager(int i, int i2, long j, Context context, Map<String, String> map);

    <T> T createUplinkService(Class<T> cls);

    void destroyInitStartLiveData(boolean z);

    /* bridge */ /* synthetic */ void dismissLiveWindow();

    /* bridge */ /* synthetic */ void dismissLiveWindowAndStop();

    void endWatchLiveForCall(boolean z, Function0<Unit> function0);

    /* bridge */ /* synthetic */ void enterLiveForTask(InterfaceC278990Apq interfaceC278990Apq, CoinTaskStatus coinTaskStatus, Map map);

    InterfaceC1407520mcd eventBus();

    C06AC eventService();

    void fastStartLivePreLoad(FragmentActivity fragmentActivity, FastStartLiveConfig fastStartLiveConfig);

    ILiveFeedOuterService feedOuterService();

    Map<String, String> filterLiveEvent(String str, Map<String, String> map);

    void firstShowSeek(ILivePlayerClient iLivePlayerClient, int i);

    void forceResumeLivePlayController(String str);

    /* bridge */ /* synthetic */ IGameCpService gameCpService();

    void gamePromoteMonitorLink(int i, String str, Map<String, String> map);

    IGamecpDependService gamecpDependService();

    void genCreateRoomTopic(Map<String, String> map, ArrayList<Map<String, String>> arrayList);

    InterfaceC916060Zpx genOptRecommendHintService();

    C280640AsV getActivityProxy(FragmentActivity fragmentActivity, int i);

    ILiveAnchorShareService getAnchorShareService();

    /* bridge */ /* synthetic */ IAuthLogHelper getAuthLogHelper();

    /* bridge */ /* synthetic */ long getAuthToastTimeWithId(String str);

    InterfaceC1407480mcZ getBarrageLauncher(Context context, ViewGroup viewGroup);

    /* bridge */ /* synthetic */ AbstractBinderC1450780nkP getBgBroadcastService();

    IBroadcastMiniGameService getBroadcastMiniGameService();

    /* bridge */ /* synthetic */ IBroadcastMiniAppService getBroadcastMiniappService();

    Map<String, Object> getCacheByScheme(String str);

    Fragment getCacheListFragment();

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    /* synthetic */ ICalendarManager getCalendarManager(Context context);

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    /* synthetic */ ILiveCloudGameTraceMonitor getCloudGameTraceMonitor();

    JSONObject getCommonProps(Context context, String str, Boolean bool, String str2);

    IComponentsAlign getComponentsAlign(AnonymousClass0690 anonymousClass0690);

    void getConfigAndStrategyByKeyInt(JSONObject jSONObject);

    /* bridge */ /* synthetic */ ICustomizeTool getCustomizeTool();

    MutableLiveData<Boolean> getDialogShowViewModel();

    Boolean getDiggScoreDegrade();

    /* bridge */ /* synthetic */ IDislikeRepository getDislikeRepository();

    IExternalGiftService getExternalGiftService();

    InterfaceC915710ZpO getFakeDiggView(Context context);

    InterfaceC902890ZNk getFeatureOuterService();

    /* bridge */ /* synthetic */ IOpenFeedRepository getFeedRepository();

    InterfaceC1407530mce getFeedSceneTracer();

    Observable<C1485210odw> getFollowService(String str, long j, String str2, String str3, HashMap<String, String> map);

    IFormatSDKService getFormatSDKService();

    void getGamePromoteRankSetting(String str, InterfaceC1407190mc6 interfaceC1407190mc6);

    /* synthetic */ C1HOT getGameStickerServiceV2();

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    /* synthetic */ ILiveGameTraceMonitor getGameTraceMonitor();

    /* bridge */ /* synthetic */ HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle);

    /* bridge */ /* synthetic */ HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle);

    IInteractFeedView getInteractFeedViewByVer(Context context, SeiAppData seiAppData, int i, IFeedRevenueContext iFeedRevenueContext);

    List<InterfaceC908010Zcy> getInteractFeedViewImCaches();

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    IInteractPlayView getInteractPlayView(Context context);

    InterfaceC1407430mcU getInteractStateMonitor();

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    /* synthetic */ InterfaceC311710C3q getKtvComponentFeedViewManage();

    InterfaceC670190QAk getKtvComponentFeedViewService();

    IInteractFeedView getKtvRoomView(Context context, boolean z, int i);

    IInteractFeedView getKtvRoomView(View view, Context context, boolean z, int i);

    long getLastEnterRoomTime();

    Bitmap getLastFrame();

    ILiveLifecycle getLifeCycle();

    ILiveBrowserService getLiveBrowserService();

    List<CallAdapter.Factory> getLiveCallAdapters();

    List<Converter.Factory> getLiveConverters();

    String getLiveCoreVersion();

    String getLiveFloatWindowTag();

    String getLiveFloatWindowTypeForLog();

    Pair<Bitmap, String> getLiveGeckoImgSrc(String str);

    InterfaceC1640410sgG getLiveGiftPlayControllerManager();

    /* bridge */ /* synthetic */ ILiveHybridMonitor getLiveHybridMonitor();

    /* bridge */ /* synthetic */ ILiveHybridTool getLiveHybridTool();

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    /* synthetic */ ILiveInnerDependentTaskHelper getLiveInnerDependentTaskHelper();

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    /* synthetic */ InterfaceC283580AxF getLiveInnerIndependentManage();

    List<Interceptor> getLiveInterceptors();

    Fragment getLiveLynxFragment(Context context, String str);

    ILiveMessageBridge getLiveMessageBridge();

    InterfaceC914390ZnG getLiveMultiTabNewService();

    InterfaceC926810a7I getLiveMultiTabService();

    InterfaceC1292360jct getLiveNetConfigService();

    ILiveNetworkPredict getLiveNetworkPredict();

    boolean getLiveNotificationSettingEnableShow();

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    C0B36 getLiveOntologyRecord();

    InterfaceC1012920cMB getLivePlayController();

    ILivePlayerClientPool getLivePlayerClientPool();

    /* bridge */ /* synthetic */ ILivePlayerFunctionHandler getLivePlayerFunctionHandler();

    LivePlayerLayoutContext getLivePlayerLayoutContext(LayoutContextCollect layoutContextCollect);

    ILivePlayerLayoutManager getLivePlayerLayoutManager();

    ILivePlayerPosition getLivePlayerPosition(IRenderView iRenderView);

    ILivePlayerView getLivePlayerView(Context context);

    <T> T getLivePluginProperties(String str, T t2);

    /* bridge */ /* synthetic */ ILivePreviewFragment getLivePreviewFragment(Context context, LiveMetricsParams liveMetricsParams);

    ILivePreviewKtvComponentWidget getLivePreviewKtvComponentWidget(ViewGroup viewGroup, ISingleBroadcastPreviewKtvComponent iSingleBroadcastPreviewKtvComponent);

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    /* synthetic */ InterfaceC904320ZSx getLivePreviewMultiLinkCommonWidget();

    <T> T getLiveProperties(String str, T t2);

    /* bridge */ /* synthetic */ InterfaceC1407470mcY getLiveProvider();

    /* bridge */ /* synthetic */ InterfaceC1407440mcV getLivePush();

    /* bridge */ /* synthetic */ IRecordStub getLiveRecordStub();

    InterfaceC1407400mcR getLiveRetrofitFacade();

    ILiveRoomPreloadService getLiveRoomPreloadService();

    /* bridge */ /* synthetic */ ILiveStateChecker getLiveStateChecker();

    /* bridge */ /* synthetic */ ILiveStateService getLiveStateService();

    InterfaceC1407420mcT getLiveStreamMockService();

    ILiveTestService getLiveTestService();

    int getLiveViewKtvRoomFeedResId(boolean z);

    long getLocalPlayProgress(long j);

    Class getMessageClass(String str);

    IMessageManager getMessageManager(long j, Context context, String str);

    String getMultiProcessShareData();

    IMultiScenePreviewStatistics getMultiScenePreviewStatistics(long j);

    int getNotificationIconResId(long j);

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    /* synthetic */ long getNotificationOppositeValue(long j);

    /* bridge */ /* synthetic */ IOpenLiveListFactory getOpenLiveListFactory();

    Object getOriginSettingValue(String str);

    /* bridge */ /* synthetic */ String getOutFlowFeedUrl(String str, String str2, FeedType feedType);

    /* bridge */ /* synthetic */ InterfaceC1407460mcX getOuterLiveRoomService();

    IPerformanceManager getPerformanceManager();

    IMessageManager getPersonalPageMessageManager(long j, Context context, Map<String, String> map);

    InterfaceC1092620eQj getPreviewBarrageService();

    /* bridge */ /* synthetic */ IInteractFeedViewManager getPreviewInteractFeedViewManager(ViewGroup viewGroup, int i);

    /* synthetic */ IPreviewSeiService getPreviewSeiService();

    InterfaceC1407510mcc getPreviewTraceMonitor();

    IMessageManager getPrivateLetterMessageManager(long j, Context context, Map<String, String> map);

    ILiveQrCodeShareHelper getQrCodeShareHelper(int i);

    /* bridge */ /* synthetic */ InterfaceC1407350mcM getRecommendController();

    long getReplayCacheSize();

    InterfaceC2266921DhP getReplayPlayService();

    IReplayExternalVideoService getReplayVideoPlayerService();

    InterfaceC1407370mcO getSTIService();

    IMessageManager getSearchMessageManager(long j, Context context, Map<String, String> map);

    IMessageManager getSearchPreviewMessageManager(long j, Context context, Map<String, String> map);

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    /* synthetic */ Pair<Integer, Integer> getSeiVersionAndUILayoutForMultiLink(int i, int i2);

    Long getSensitiveClearAssetSize();

    Observable<Long> getServerPlayProgress(long j);

    InterfaceC278940Apl getStartLiveRoomIntercepter();

    InterfaceC278940Apl getStartLiveRoomIntercepter(Context context);

    C0ZTJ getStrategyOuterService();

    long getUpdatePreviewSelectedTime();

    int getUserConsumeLevel();

    /* bridge */ /* synthetic */ IUserRealtimeSignalFeature getUserRealtimeSignalFeature();

    InterfaceC890390Ype getUserSearchService();

    IVSVideoService getVSVideoService();

    IVideoFloatManager getVideoFloatManager();

    Set<String> getWatchedRoomIds();

    String getWebOriginSchema(Intent intent);

    IWidgetLiveService getWidgetLiveService();

    InterfaceC2267101Dhh getXTabRoomCacheService();

    /* bridge */ /* synthetic */ boolean handleSchemaFromHost(Context context, Uri uri, boolean z);

    boolean handleSchemaWithCallback(Context context, Uri uri, DialogInterface.OnDismissListener onDismissListener);

    boolean handleSchemaWithHostFallback(Context context, String str);

    void handleShowGamePromoteRankSetting(Context context, int i, String str, Boolean bool, InterfaceC1407190mc6 interfaceC1407190mc6);

    void handleShowLinkDistributionSetting(Context context, int i, String str, Boolean bool, InterfaceC310590Bzi interfaceC310590Bzi);

    Boolean hasLivePlayingMute();

    void hideLiveOperationArea();

    void hotLiveEnterRoom(Map<String, String> map);

    void initBroadcast();

    Context initContext(Context context);

    /* bridge */ /* synthetic */ void initECFloatWindowService();

    /* bridge */ /* synthetic */ void initFileProvider(String str);

    void initGiftResourceCache();

    void initGiftResourceManager(Context context);

    void initWidgetDefaultPriority(Context context);

    void injectProtoDecoders(Map<Class, IProtoDecoder> map);

    void injectRoomControllerProvider(ILiveRoomControllerProvider iLiveRoomControllerProvider);

    boolean isAllowF2PopWindow();

    boolean isAudienceLinkEngineOn();

    Boolean isCurrentLivePlayerMute();

    /* bridge */ /* synthetic */ boolean isDigHoleDevice(Context context);

    boolean isEnteringLinkmicFloatWindowSameRoom(long j);

    boolean isFaceLiveSdkActivity(Activity activity);

    boolean isFoldScreen();

    boolean isFromLiveForPreviewOrVideoHead(boolean z, boolean z2, long j);

    boolean isInShop();

    boolean isLayoutSei(String str);

    boolean isLiveScene();

    boolean isLiveShakeEnable();

    boolean isLiveShareWithImExtra();

    boolean isLiveTalkRoomFloatWindowShowing();

    boolean isMergeVSMediaRoom(IRoom iRoom);

    boolean isNeedShowVSCacheEntrance();

    boolean isPbRequestEnabled(Request request);

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    /* synthetic */ boolean isSupportedCommonInteractFeedView(int i, int i2);

    void joinLiveMatrix(String str, InterfaceC1407300mcH interfaceC1407300mcH);

    void launchMatchShareByRoomId(Context context, String str, int i, String str2, String str3, String str4, boolean z);

    void launchMatchTicketShare(Activity activity, Boolean bool, String str, String str2, String str3);

    <T> T liveAdService(Class<T> cls);

    InterfaceC1407490mca liveFeedEvent();

    void liveGeckoRegister();

    <T> T liveLocalLifeService(Class<T> cls);

    InterfaceC1407500mcb liveLogger();

    <T> T liveMiniAppService(Class<T> cls);

    ILiveMiscService liveMiscService();

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService
    ILivePlayerService livePlayerService();

    void liveRoomReport(Context context, Bundle bundle);

    void liveVerifyMonitor(String str, JSONObject jSONObject);

    void logNotificationShow(long j, String str, String str2);

    /* bridge */ /* synthetic */ ILivePreviewCoverView makePreviewCoverView(Context context);

    /* bridge */ /* synthetic */ ILivePreviewCoverView makePreviewCoverView(Context context, LiveMetricsParams liveMetricsParams);

    /* bridge */ /* synthetic */ ILivePreviewCoverView makePreviewCoverView(Context context, LiveMetricsParams liveMetricsParams, Bundle bundle);

    /* bridge */ /* synthetic */ ILivePurePreviewView makePurePreviewView(Context context, LiveMetricsParams liveMetricsParams);

    void matchRoomOnDismissDialog(String str);

    void matchRoomOnShowDialog(String str, Dialog dialog, int i);

    void matchRoomOnShowDialog(String str, DialogFragment dialogFragment, int i);

    void muteLivePlayer();

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    /* synthetic */ void notificationSettingModify(Context context, String str, long j, String str2, InterfaceC944200aZL interfaceC944200aZL, boolean z);

    void notifyCommodityNoFilterStatus(boolean z, boolean z2, ICommodityNoFilterUploadCallBack iCommodityNoFilterUploadCallBack);

    void notifyIMFansManagePageDestory();

    void notifyPreviewOrVideoHeadSelected(boolean z, long j);

    void observePlayerEventHub(IRoomEventHub iRoomEventHub, LifecycleOwner lifecycleOwner, String str);

    void onLocaleChanged(Locale locale);

    void onOffsetChanged(float f, int i, long j);

    /* bridge */ /* synthetic */ void openAnchorCenter(FragmentActivity fragmentActivity, String str, ILiveAnchorCenter iLiveAnchorCenter);

    void openCashVerify(Context context);

    boolean openExternalUrl(Context context, String str, Uri uri);

    void openGameCPPlayerRankInstruction(Context context);

    Fragment openLiveDrawer(Activity activity, Bundle bundle, boolean z);

    void openLiveForenoticeDetailDialog(Context context, InterfaceC1445490nbs interfaceC1445490nbs, int i);

    void openLiveForenoticeDetailDialog(Context context, InterfaceC1445490nbs interfaceC1445490nbs, int i, String str);

    void openLiveForenoticeDialog(Context context, InterfaceC1445490nbs interfaceC1445490nbs);

    void openRealNameAuth(Activity activity, String str, String str2, String str3, String str4, String str5, String str6, ILiveRealNameCallback iLiveRealNameCallback);

    void openShareDialog(Context context, Activity activity, DataCenter dataCenter, Room room, C07RV c07rv);

    void openWallet(Context context, String str);

    Spannable parseEmoji(Spannable spannable, int i);

    Spannable parseEmojiV2(SpannableString spannableString, int i);

    <T> T parseLiveStatusPushEvent(byte[] bArr, Class<T> cls);

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    /* synthetic */ ParseSeiData parseSeiDataBySei(String str);

    void pauseLivePlayController();

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    /* synthetic */ void postDialogSuccess(boolean z);

    void postReportReason(long j, long j2, long j3, String str);

    boolean preCreateSurface(Context context, long j, Bundle bundle);

    void preInflateGiftPanelView(Context context, int i);

    void preInflateLiveView(Context context, int i);

    void preInflateVSView(Context context, int i);

    void preInflateVSViewAtOnce(Context context, int i);

    void preInflateVerticalView(Context context, int i, int i2, Set<String> set, boolean z);

    void preInitStartLiveData(Long l, String... strArr);

    void preInitStartLiveData(String... strArr);

    void preInitStartLiveDataWithBundle(Bundle bundle, Long l, String... strArr);

    void preInitStartLiveOnComponentCreate(Long l, String... strArr);

    void preOperateNoFilterStatus(boolean z, Bundle bundle);

    boolean prePullStream(long j, Bundle bundle);

    void preRequestReplayBySchema(String str, boolean z);

    void preRequestVideoBySchema(String str, boolean z);

    void prefetch(String str);

    C1407900mdF preload(String str, String str2);

    void prepareReplayBackground(long j, ImageModel imageModel);

    boolean prepareReplayPlayer(String str, Context context, Bundle bundle);

    void prepareVideoBackground(long j, ImageModel imageModel);

    boolean prepareVideoPlayer(String str, Context context, Bundle bundle);

    void processPicoRoom(Room room, Context context);

    List<Object> provideLynxLiveBehaviors();

    boolean proxyLiveJsb(Context context, String str, JSONObject jSONObject, InterfaceC1410430mhK interfaceC1410430mhK);

    Single<Long> queryLivePushStatus(HashMap<String, String> map);

    Single<Long> queryRoomId(String str, String str2);

    JSONObject readGeckoFile(String str, String str2, String str3);

    long readGeckoFileVersion(String str, String str2, String str3);

    JSONObject readGeckoFromChannel(String str, String str2, String str3);

    void recordEnterStart(String str);

    void registerGeckoAk();

    void registerPrepareListener(Long l, InterfaceC1407390mcQ interfaceC1407390mcQ);

    void registerReplayPrepareListener(Long l, C073F c073f);

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    /* synthetic */ void registerUgDialog(InterfaceC1407340mcL interfaceC1407340mcL);

    void releaseAllPreparedReplayPlayer(Context context);

    void releaseAllPreparedVideoPlayer(Context context);

    void relevantLiveEnterDrawerFeed(Context context, String str, String str2, Bundle bundle);

    void requestLLPanelIfWatchLater(long j, CompositeDisposable compositeDisposable, String str, Function1<List<C07N2>, Unit> function1);

    void requestLiveAddWatchLater(long j, String str, CompositeDisposable compositeDisposable, String str2, Function1<C07L9, Unit> function1);

    void requestLiveCancelWatchLater(long j, String str, CompositeDisposable compositeDisposable, String str2, Function1<C07L9, Unit> function1);

    void resumeLivePlayController();

    ILiveRoomService roomService();

    void saveFirstShowProgressToLocal(long j, long j2, boolean z);

    <T> void saveLivePluginProperties(String str, T t2);

    void saveProgressToLocal(long j, long j2);

    void saveProgressToServer(long j, long j2);

    void sendGift(String str, boolean z);

    void sendLog(String str, Map<String, String> map, Object... objArr);

    void sendMessage(AbsLiveMessage absLiveMessage);

    void sendMessage(boolean z);

    void sentLoginSuccessEvent();

    void setAutoUnmute(boolean z);

    /* bridge */ /* synthetic */ void setEventListener(InterfaceC1407780md3 interfaceC1407780md3);

    void setGamePromoteRankSetting(String str, int i, InterfaceC1407190mc6 interfaceC1407190mc6);

    void setGyroInitialStatus(int i);

    void setIsOnNeedMuteAudioFullPage(boolean z);

    void setLiveNotificationLogParams(HashMap<String, String> map);

    /* synthetic */ void setOnNeedMuteAudioFullPage(boolean z);

    void setPbAdapterConfig();

    void setRoomCache(Room room);

    boolean shouldLivePushPreload(String str, String str2, String str3);

    void showDefaultNotificationSettingDialog(Context context, String str);

    void showLiveOperationArea();

    /* bridge */ /* synthetic */ void showLiveWindow(Activity activity, JSONObject jSONObject);

    void showNotificationSettingBottomDialog(Context context, long j, String str, String str2, InterfaceC944200aZL interfaceC944200aZL);

    DialogFragment showRechargeDialogExternal(Context context, Bundle bundle, InterfaceC21151517jC interfaceC21151517jC);

    void slideToExitRoom();

    boolean startAiPredict(String str, JSONObject jSONObject, InterfaceC910970Zhk interfaceC910970Zhk);

    void startLiveBrowser(String str, Bundle bundle, Context context);

    InterfaceC639530Ow0 startLiveManager();

    void startPreviewCardConditionMonitor(FragmentActivity fragmentActivity, Map<String, String> map);

    void startPreviewExitGuideConditionMonitor(FragmentActivity fragmentActivity, Map<String, String> map);

    void stopAndRecycleRoomPlayer(String str);

    void syncAssetsList();

    void syncGiftList();

    void tryGetReplayRoom(long j, long j2, String str, IEnterReplayCallback iEnterReplayCallback);

    void tryPreloadMultiLinkResource();

    void unMuteLivePlayer();

    @Override // com.bytedance.android.livesdkapi.service.IMiddlewareLiveService, com.ss.android.ugc.aweme.live.ILive
    /* synthetic */ void unRegisterUgDialog(InterfaceC1407340mcL interfaceC1407340mcL);

    void unregisterPreRequestListener(Long l);

    void unregisterReplayPreRequestListener(Long l);

    /* bridge */ /* synthetic */ void updateAppSettings(JSONObject jSONObject);

    void updateBroadcastRoomHashTag(C1445430nbm c1445430nbm, InterfaceC926660a73 interfaceC926660a73);

    void updateDynamicStrategyInfo();

    /* bridge */ /* synthetic */ void updateSetting(HostSettingKey hostSettingKey, Object obj);

    void verify(Activity activity, String str, Bundle bundle, InterfaceC1236290iAS interfaceC1236290iAS, boolean z);

    Single<Map<String, Boolean>> verifyWithDrawCertification(Activity activity, String str, List<String> list);

    void walletIntercept(Activity activity, int i, String str, InterfaceC1416190mqc interfaceC1416190mqc, String str2, String str3, boolean z);

    String warmUpRoomPlayer(long j, Bundle bundle, Context context);
}
