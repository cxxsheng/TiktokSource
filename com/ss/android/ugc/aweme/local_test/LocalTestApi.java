package com.ss.android.ugc.aweme.local_test;

import X.AbstractC1970207gv;
import X.InterfaceC1258040ijX;
import X.InterfaceC1477705jg;
import X.InterfaceC19396910ns;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModel;
import com.bytedance.env.api.EnvConfig;
import com.bytedance.ies.bullet.kit.web.IWebViewLoadUrlInterceptorDelegate;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.popviewmanager.debug.DebugData;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.local_test.model.LocalDebugInfoParam;
import com.ss.android.ugc.aweme.local_test.services.IECLocalTestService;
import com.ss.android.ugc.aweme.local_test.services.IEventTrace;
import com.ss.android.ugc.aweme.local_test.services.IFeedDebugService;
import com.ss.android.ugc.aweme.local_test.services.IMLChannelDebugService;
import com.ss.android.ugc.aweme.local_test.services.IPanelController;
import com.ss.android.ugc.aweme.local_test.services.ISDTIntermediateUtils;
import com.ss.android.ugc.aweme.local_test.services.ISearchEcomInfoView;
import com.ss.android.ugc.aweme.local_test.services.ISearchInfoView;
import com.ss.android.ugc.aweme.local_test.services.IUGLogger;
import com.ss.android.ugc.aweme.local_test.services.LarkLoginSuccess;
import com.ss.android.ugc.aweme.local_test.services.cao.ICaoPushService;
import com.ss.android.ugc.aweme.local_test.services.homepage.IHomepageDebugService;
import com.ss.android.ugc.aweme.local_test.services.im.db.IIMDBDebugService;
import com.ss.android.ugc.aweme.local_test.services.lidar.ILidarXMockService;
import com.ss.android.ugc.aweme.local_test.services.lifeservice.IC2FeedMemoryDebugTools;
import com.ss.android.ugc.aweme.local_test.services.lifeservice.IC2FeedPerformanceTestTools;
import com.ss.android.ugc.aweme.local_test.services.lifeservice.INearbyLifeServiceOfflineDebugTools;
import com.ss.android.ugc.aweme.local_test.services.log.ILogFilterService;
import com.ss.android.ugc.aweme.local_test.services.openplatform.IMiniAppLocalService;
import com.ss.android.ugc.aweme.local_test.services.openplatform.IOpenPlatformLocalService;
import com.ss.android.ugc.aweme.local_test.services.search.memoryleak.SearchMemoryLeakHelperService;
import com.ss.android.ugc.aweme.local_test.services.search.router.ISearchRouterService;
import com.ss.android.ugc.aweme.local_test.services.ug.IUGLocalTestService;
import com.ss.android.ugc.aweme.local_test.services.ugc.IUGCDebugService;
import com.ss.android.ugc.aweme.services.IVEExternalLibraryLoader;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public interface LocalTestApi {
    void attachTimonFloatViewToWindow(Window window, Activity activity);

    void autoSleep();

    void checkAndMockSettingForAutotestLock(Context context);

    void checkApi(String str, String str2, boolean z, String str3, boolean z2, String str4);

    void checkAppLogABMockForAutotestLock(Context context);

    void clearPageDebugInfoMap(String str);

    void clearTabDebugInfoList(String str, String str2);

    void closeAlienCardControl(boolean z);

    DialogFragment createBottomDebugDialog(String str);

    INearbyLifeServiceOfflineDebugTools createGrouponAtomicTaskDebugTools();

    IC2FeedMemoryDebugTools createGrouponC2FeedMemoryDebugTools();

    IC2FeedPerformanceTestTools createGrouponC2FeedPerformanceTestTools();

    INearbyLifeServiceOfflineDebugTools createNearbyLifeServiceOfflineDebugTools();

    void deleteCommercePost(long j);

    boolean enableBoe();

    boolean enableBoeJsAPIPermissionCheckBypass();

    boolean enableDeeplinkIntercept();

    boolean enableECSearchABInsertCard();

    boolean enableLynxSec();

    boolean enablePpe();

    boolean enableWebHttps();

    boolean enableXBridgeUsePiperData();

    IFeedDebugService feedDebug();

    void filterForceDefaultKey(JsonObject jsonObject);

    void forceSSO(Context context, boolean z);

    Aweme getAdPreviewAweme(Context context);

    SheetAction getAdShareDataAction(Aweme aweme);

    ConcurrentHashSet<String> getApmKeys();

    AbstractC1970207gv getBBoxTeenInitComponent();

    List<String> getBoeBypassHostList();

    List<String> getBoeBypassPathList();

    String getBoeLane();

    ICaoPushService getCaoPushService();

    Object getCloneDataRegisterTask();

    void getDebugUrlMessage(Context context, String str, String str2);

    IECLocalTestService getECLocalTestService();

    EnvConfig getEnvConfig();

    IEventTrace getEventTraceManager();

    Object getExportDebugInfoTask();

    Object getFeatureReviewAlertTask();

    String getGeckoXDeployment();

    InterfaceC19396910ns getHistoryDetailViewHolderHelper(View view, String str, InterfaceC1477705jg interfaceC1477705jg);

    IHomepageDebugService getHomepageDebugService();

    Object getHunterDevtoolInitTask();

    IIMDBDebugService getIMDBDebugService();

    Object getInitLtedTagTask();

    <T> T getInnerLabService(Class<T> cls);

    List<String> getJsbSafeHost();

    ConcurrentHashSet<String> getLibraKeys();

    ILidarXMockService getLidarMockService();

    InterfaceC1258040ijX getLocalTestTagSettings();

    ILogFilterService getLogFilterService();

    boolean getLunaDiversionCpuAbi32Switch();

    BaseComponent<ViewModel> getMALocalTestComponent();

    IMLChannelDebugService getMLChannelDebugService();

    BaseComponent<ViewModel> getMPFLocalTestComponent();

    IMiniAppLocalService getMiniAppLocalService();

    Long getMiniLunaFakedTime();

    IOpenPlatformLocalService getOpenPlatformLocalService();

    Map<String, Map<String, List<String>>> getPluginSoDepMap();

    String getPpeLane();

    String getReleaseBuildString();

    ISDTIntermediateUtils getSDTIntermediateUtils();

    Boolean getScreenshotFeedbackEnable();

    ISearchEcomInfoView getSearchEcomInfoView();

    ISearchInfoView getSearchInfoView();

    SearchMemoryLeakHelperService getSearchMemoryLeakHelperService();

    IPanelController getSearchPanel();

    ISearchRouterService getSearchRouterService();

    ConcurrentHashSet<String> getSettingsKeys();

    Map<String, String> getSpiOwnerMap();

    String getSsoEmail();

    ArrayList<LocalDebugInfoParam> getTabDebugInfoList(String str, String str2);

    String getTimonInstallUUID();

    IUGCDebugService getUGCLocalService();

    IUGLocalTestService getUGLocalTestService();

    IUGLogger getUGLogger();

    IVEExternalLibraryLoader getVELibraryLoaderService();

    int getVisualizeAwemeIconResId();

    IWebViewLoadUrlInterceptorDelegate getWebViewLoadUrlInterceptorDelegate();

    void handleUrl(String str, String str2, String str3);

    void init(Application application);

    void initAndroid13DebuggerJankOpt(Context context);

    void initBtm();

    void initCronyManager(Application application);

    void initLightLeak();

    void initLiveTestServer();

    void initLocationMock();

    void initLogFilter();

    void initPopViewGuard();

    void initTimonFloatView();

    void initTweak();

    void initWranglerInChildProcess(Application application);

    boolean interceptScanResult(Activity activity, String str, int i);

    Object internalApi(Map<String, Object> map);

    boolean invokeSecurityTools(String str, Map<String, Object> map);

    boolean isActivityTabEnableDynamicTime();

    boolean isAdSnapShotInited();

    boolean isCloseAlienCardControl();

    boolean isDetailFeedWaterMarkDebugOpen();

    boolean isEventSenderOpen();

    boolean isFastbotRun(Context context);

    boolean isFeatureReviewAlertTaskEnable();

    Boolean isHangoutContentMarkOpen();

    Boolean isKnowLedgeAuthorMarkOpen();

    boolean isMLChannelDebugOpen();

    boolean isOpenAlienCardInsertTestTool();

    boolean isOscarRun(Context context);

    boolean isPluginBoeMode();

    boolean isProfileWaterMarkDebugOpen();

    boolean isTTWebView();

    Boolean isVisualizeAwemeToolEnabled();

    void longPressShowDebugDialog(Context context, ISchemaData iSchemaData, String str, View view);

    void nearbyOfflineDebugLog(String str, String str2, Map<String, String> map);

    void observeBottomTabLongClick(FragmentActivity fragmentActivity);

    void onAdSnapShotLogSend(String str, String str2, String str3, String str4, String str5, JSONObject jSONObject);

    void onAdSnapShotViewClick(View view);

    void onUrlEvent(String str);

    void onViewClick(Context context, int i, int i2, int i3, int i4);

    void openComposerAutoTestActivity(Context context);

    void openForceExecuteSelectDialog(FragmentActivity fragmentActivity);

    void openLocalFieldCheckDialogActivity(Context context, String str, String str2, String str3);

    void openMockActivity();

    void openTestSetting(Context context);

    boolean openXBridge3();

    List<Class<? extends IDLXBridgeMethod>> provideLocalTestBridge();

    Map<String, String> readRouterMap();

    void registerConfigBuilder();

    void registerDebugMessageHandler();

    void registerEventStackListener();

    void registerLocalTestTimonAppLog();

    void reportEventByLocalTestTimon(String str, JSONObject jSONObject);

    String requestBoePluginInfo(int i, byte[] bArr, String str);

    void saveValidPluginInfoFetched(JSONObject jSONObject, int i, int i2);

    boolean scalpelUseBoeEnv();

    boolean searchIntermediateFallback();

    void sendCrashTraceByVisionIfNeed(String str, Context context);

    void sendLarkMsg(Context context, String str, String str2);

    void setLarkLoginCallback(LarkLoginSuccess larkLoginSuccess);

    void setNearbyFragment(Fragment fragment);

    boolean shouldBulletShowDebugTagView();

    boolean shouldCatchForRxJava(Throwable th);

    boolean shouldLogInfo();

    void showAwemeVisualizationDialog(FragmentManager fragmentManager, Aweme aweme);

    void showBoeToast(Context context);

    void showHybridKitOfflineMsg();

    void showTimonFloatView();

    void showWebHttpsToast();

    void sso(Context context, long j);

    void startAutoSnapShotMonitor(View view, String str, String str2, String str3, String str4, String str5);

    void startCheckEbpfFile();

    void startConsumeTimonAppLog();

    void startEventSender(String str);

    void stopAutoSnapShotMonitor(View view);

    void stopConsumeTimonAppLog();

    void stopEventSender();

    void stopTimonFloatView();

    void switchNetworkEnv(String str, String str2, boolean z);

    void tryInitWarlockSdk(Application application);

    void updateEnvConfig(EnvConfig envConfig, boolean z);

    void uploadCustomTaskDismissCheck(String str, String str2, String str3, boolean z);

    void uploadImg(String str);

    void uploadVersionData(DebugData debugData);

    int verifySSOStatus(Context context, JSONObject jSONObject, LarkLoginSuccess larkLoginSuccess);

    void writeLogInfo(String str, JSONObject jSONObject);
}
