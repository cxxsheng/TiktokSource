package com.ss.android.ugc.aweme.local_test;

import X.AbstractC1970207gv;
import X.C959080axL;
import X.InterfaceC1258040ijX;
import X.InterfaceC1477705jg;
import X.InterfaceC19396910ns;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.env.api.EnvConfig;
import com.bytedance.ies.bullet.kit.web.IWebViewLoadUrlInterceptorDelegate;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.popviewmanager.debug.DebugData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lab.empty.history.HistoryServiceImpl;
import com.ss.android.ugc.aweme.lab.empty.music.dislike.MusicDislikeServiceImpl;
import com.ss.android.ugc.aweme.lab.empty.rapid.position.RapidPositionImpl;
import com.ss.android.ugc.aweme.lab.empty.resumeplay.ResumePlayImpl;
import com.ss.android.ugc.aweme.lab.empty.shakeshake.ShakeSwitchVideoImpl;
import com.ss.android.ugc.aweme.lab.empty.visionsearch.VisionSearchServiceImpl;
import com.ss.android.ugc.aweme.lab.inner.service.IHistoryService;
import com.ss.android.ugc.aweme.lab.inner.service.IMusicDislikeService;
import com.ss.android.ugc.aweme.lab.inner.service.IRapidPositionService;
import com.ss.android.ugc.aweme.lab.inner.service.IResumePlayService;
import com.ss.android.ugc.aweme.lab.inner.service.IShakeSwitchVideoService;
import com.ss.android.ugc.aweme.lab.inner.service.IVisionSearchLabService;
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
import com.ss.android.ugc.aweme.local_test.services.ugc.UGCDebugServiceDefault;
import com.ss.android.ugc.aweme.services.IVEExternalLibraryLoader;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class LocalTest {
    public static Boolean sIsFastbotRun;
    public LocalTestApi mService;

    public static final class Holder {
        public static final LocalTest INSTANCE = new LocalTest();
    }

    public static final class DefaultLocalTestService implements LocalTestApi {
        public static DefaultLocalTestService sInstance;

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void attachTimonFloatViewToWindow(Window window, Activity activity) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void autoSleep() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void checkAndMockSettingForAutotestLock(Context context) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void checkApi(String str, String str2, boolean z, String str3, boolean z2, String str4) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void checkAppLogABMockForAutotestLock(Context context) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void clearPageDebugInfoMap(String str) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void clearTabDebugInfoList(String str, String str2) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void closeAlienCardControl(boolean z) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public DialogFragment createBottomDebugDialog(String str) {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public INearbyLifeServiceOfflineDebugTools createGrouponAtomicTaskDebugTools() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public IC2FeedMemoryDebugTools createGrouponC2FeedMemoryDebugTools() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public IC2FeedPerformanceTestTools createGrouponC2FeedPerformanceTestTools() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public INearbyLifeServiceOfflineDebugTools createNearbyLifeServiceOfflineDebugTools() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void deleteCommercePost(long j) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean enableBoe() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean enableBoeJsAPIPermissionCheckBypass() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean enableDeeplinkIntercept() {
            return true;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean enableECSearchABInsertCard() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean enableLynxSec() {
            return true;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean enablePpe() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean enableWebHttps() {
            return true;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean enableXBridgeUsePiperData() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public IFeedDebugService feedDebug() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void filterForceDefaultKey(JsonObject jsonObject) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public Aweme getAdPreviewAweme(Context context) {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public SheetAction getAdShareDataAction(Aweme aweme) {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public ConcurrentHashSet<String> getApmKeys() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public AbstractC1970207gv getBBoxTeenInitComponent() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public String getBoeLane() {
            return "";
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public ICaoPushService getCaoPushService() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public Object getCloneDataRegisterTask() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void getDebugUrlMessage(Context context, String str, String str2) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public IECLocalTestService getECLocalTestService() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public IEventTrace getEventTraceManager() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public Object getExportDebugInfoTask() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public Object getFeatureReviewAlertTask() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public String getGeckoXDeployment() {
            return "";
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public IHomepageDebugService getHomepageDebugService() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public Object getHunterDevtoolInitTask() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public IIMDBDebugService getIMDBDebugService() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public Object getInitLtedTagTask() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public List<String> getJsbSafeHost() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public ConcurrentHashSet<String> getLibraKeys() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public ILidarXMockService getLidarMockService() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public InterfaceC1258040ijX getLocalTestTagSettings() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public ILogFilterService getLogFilterService() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean getLunaDiversionCpuAbi32Switch() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public IMLChannelDebugService getMLChannelDebugService() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public IMiniAppLocalService getMiniAppLocalService() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public IOpenPlatformLocalService getOpenPlatformLocalService() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public String getPpeLane() {
            return "";
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public String getReleaseBuildString() {
            return "";
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public ISDTIntermediateUtils getSDTIntermediateUtils() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public SearchMemoryLeakHelperService getSearchMemoryLeakHelperService() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public IPanelController getSearchPanel() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public ISearchRouterService getSearchRouterService() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public ConcurrentHashSet<String> getSettingsKeys() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public String getSsoEmail() {
            return "";
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public ArrayList<LocalDebugInfoParam> getTabDebugInfoList(String str, String str2) {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public String getTimonInstallUUID() {
            return "";
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public IUGLocalTestService getUGLocalTestService() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public IUGLogger getUGLogger() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public IVEExternalLibraryLoader getVELibraryLoaderService() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public int getVisualizeAwemeIconResId() {
            return 0;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public IWebViewLoadUrlInterceptorDelegate getWebViewLoadUrlInterceptorDelegate() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void handleUrl(String str, String str2, String str3) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void init(Application application) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void initAndroid13DebuggerJankOpt(Context context) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void initBtm() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void initCronyManager(Application application) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void initLightLeak() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void initLiveTestServer() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void initLocationMock() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void initLogFilter() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void initPopViewGuard() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void initTimonFloatView() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void initWranglerInChildProcess(Application application) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean interceptScanResult(Activity activity, String str, int i) {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public Object internalApi(Map<String, Object> map) {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean invokeSecurityTools(String str, Map<String, Object> map) {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean isActivityTabEnableDynamicTime() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean isAdSnapShotInited() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean isCloseAlienCardControl() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean isDetailFeedWaterMarkDebugOpen() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean isEventSenderOpen() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean isFeatureReviewAlertTaskEnable() {
            return false;
        }

        public boolean isHangoutDebugInfoOpen() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean isMLChannelDebugOpen() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean isOpenAlienCardInsertTestTool() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean isOscarRun(Context context) {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean isPluginBoeMode() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean isProfileWaterMarkDebugOpen() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean isTTWebView() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void longPressShowDebugDialog(Context context, ISchemaData iSchemaData, String str, View view) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void nearbyOfflineDebugLog(String str, String str2, Map<String, String> map) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void observeBottomTabLongClick(FragmentActivity fragmentActivity) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void onAdSnapShotLogSend(String str, String str2, String str3, String str4, String str5, JSONObject jSONObject) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void onAdSnapShotViewClick(View view) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void onUrlEvent(String str) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void onViewClick(Context context, int i, int i2, int i3, int i4) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void openComposerAutoTestActivity(Context context) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void openForceExecuteSelectDialog(FragmentActivity fragmentActivity) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void openLocalFieldCheckDialogActivity(Context context, String str, String str2, String str3) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void openMockActivity() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void openTestSetting(Context context) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean openXBridge3() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void registerConfigBuilder() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void registerDebugMessageHandler() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void registerEventStackListener() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void registerLocalTestTimonAppLog() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void reportEventByLocalTestTimon(String str, JSONObject jSONObject) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public String requestBoePluginInfo(int i, byte[] bArr, String str) {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void saveValidPluginInfoFetched(JSONObject jSONObject, int i, int i2) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean scalpelUseBoeEnv() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean searchIntermediateFallback() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void sendCrashTraceByVisionIfNeed(String str, Context context) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void sendLarkMsg(Context context, String str, String str2) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void setLarkLoginCallback(LarkLoginSuccess larkLoginSuccess) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void setNearbyFragment(Fragment fragment) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean shouldBulletShowDebugTagView() {
            return true;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean shouldCatchForRxJava(Throwable th) {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean shouldLogInfo() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void showAwemeVisualizationDialog(FragmentManager fragmentManager, Aweme aweme) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void showBoeToast(Context context) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void showHybridKitOfflineMsg() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void showTimonFloatView() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void showWebHttpsToast() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void startAutoSnapShotMonitor(View view, String str, String str2, String str3, String str4, String str5) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void startCheckEbpfFile() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void startConsumeTimonAppLog() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void startEventSender(String str) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void stopAutoSnapShotMonitor(View view) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void stopConsumeTimonAppLog() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void stopEventSender() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void stopTimonFloatView() {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void switchNetworkEnv(String str, String str2, boolean z) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void tryInitWarlockSdk(Application application) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void updateEnvConfig(EnvConfig envConfig, boolean z) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void uploadCustomTaskDismissCheck(String str, String str2, String str3, boolean z) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void uploadImg(String str) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void uploadVersionData(DebugData debugData) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public int verifySSOStatus(Context context, JSONObject jSONObject, LarkLoginSuccess larkLoginSuccess) {
            return 0;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void writeLogInfo(String str, JSONObject jSONObject) {
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public Boolean getScreenshotFeedbackEnable() {
            return Boolean.FALSE;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public Boolean isHangoutContentMarkOpen() {
            return Boolean.FALSE;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public Boolean isKnowLedgeAuthorMarkOpen() {
            return Boolean.FALSE;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public Boolean isVisualizeAwemeToolEnabled() {
            return Boolean.FALSE;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public List<String> getBoeBypassHostList() {
            return new ArrayList();
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public List<String> getBoeBypassPathList() {
            return new ArrayList();
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public EnvConfig getEnvConfig() {
            return new EnvConfig();
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public BaseComponent<ViewModel> getMALocalTestComponent() {
            return new BaseComponent<ViewModel>() { // from class: com.ss.android.ugc.aweme.local_test.LocalTest.DefaultLocalTestService.3
                @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
                public String key() {
                    return "LocalTest$DefaultLocalTestService$3";
                }
            };
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public BaseComponent<ViewModel> getMPFLocalTestComponent() {
            return new BaseComponent<ViewModel>() { // from class: com.ss.android.ugc.aweme.local_test.LocalTest.DefaultLocalTestService.4
                @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
                public String key() {
                    return "LocalTest$DefaultLocalTestService$4";
                }
            };
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public Long getMiniLunaFakedTime() {
            return -1L;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public Map<String, Map<String, List<String>>> getPluginSoDepMap() {
            return Collections.emptyMap();
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public ISearchEcomInfoView getSearchEcomInfoView() {
            return new ISearchEcomInfoView() { // from class: com.ss.android.ugc.aweme.local_test.LocalTest.DefaultLocalTestService.2
                @Override // com.ss.android.ugc.aweme.local_test.services.ISearchEcomInfoView
                public void addPhotoSearchDebugView(Activity activity, String str) {
                }

                @Override // com.ss.android.ugc.aweme.local_test.services.ISearchEcomInfoView
                public void addSearchEcomInfoView(LifecycleOwner lifecycleOwner, ViewGroup viewGroup, ISearchEcomInfoView.Provider provider) {
                }

                @Override // com.ss.android.ugc.aweme.local_test.services.ISearchEcomInfoView
                public void hideSearchEcomInfoView(LifecycleOwner lifecycleOwner, boolean z) {
                }

                @Override // com.ss.android.ugc.aweme.local_test.services.ISearchEcomInfoView
                public void showSearchEcomInfoView(LifecycleOwner lifecycleOwner, boolean z) {
                }

                @Override // com.ss.android.ugc.aweme.local_test.services.ISearchEcomInfoView
                public Boolean addedSearchEcomInfoView(LifecycleOwner lifecycleOwner) {
                    return Boolean.FALSE;
                }

                @Override // com.ss.android.ugc.aweme.local_test.services.ISearchEcomInfoView
                public Boolean showingSearchEcomInfoView(LifecycleOwner lifecycleOwner) {
                    return Boolean.FALSE;
                }
            };
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public ISearchInfoView getSearchInfoView() {
            return new ISearchInfoView() { // from class: com.ss.android.ugc.aweme.local_test.LocalTest.DefaultLocalTestService.1
                @Override // com.ss.android.ugc.aweme.local_test.services.ISearchInfoView
                public void addSearchInfoView(LifecycleOwner lifecycleOwner, ViewGroup viewGroup) {
                }

                @Override // com.ss.android.ugc.aweme.local_test.services.ISearchInfoView
                public void addTextInjector(LifecycleOwner lifecycleOwner, Function0<String> function0) {
                }

                @Override // com.ss.android.ugc.aweme.local_test.services.ISearchInfoView
                public void hideSearchInfoView(boolean z) {
                }

                @Override // com.ss.android.ugc.aweme.local_test.services.ISearchInfoView
                public void setSearchInfoViewText(String str) {
                }

                @Override // com.ss.android.ugc.aweme.local_test.services.ISearchInfoView
                public void showSearchInfoView(boolean z) {
                }

                @Override // com.ss.android.ugc.aweme.local_test.services.ISearchInfoView
                public void updateInfoViewText() {
                }
            };
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public Map<String, String> getSpiOwnerMap() {
            return Collections.emptyMap();
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public IUGCDebugService getUGCLocalService() {
            return new UGCDebugServiceDefault();
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public List<Class<? extends IDLXBridgeMethod>> provideLocalTestBridge() {
            return Collections.emptyList();
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public Map<String, String> readRouterMap() {
            return Collections.emptyMap();
        }

        public static DefaultLocalTestService inst() {
            if (sInstance == null) {
                synchronized (DefaultLocalTestService.class) {
                    if (sInstance == null) {
                        sInstance = new DefaultLocalTestService();
                    }
                }
            }
            return sInstance;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void initTweak() throws NoSuchFieldException {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if ("integration".equals(appContextManager.getChannel())) {
                try {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.smartqa.fastbot.tweak.Provider");
                    Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("INSTANCE");
                    Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.smartqa.fastbot.tweak.ProviderConfig");
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.smartqa.fastbot.tweak.ProviderConfig$Builder");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("initialize", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2), declaredField.get(null), new Object[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3.getDeclaredMethod("build", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3.getConstructor(Application.class, GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.smartqa.fastbot.tweak.NetworkClient")).newInstance(appContextManager.getApplicationContext(), GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.smartqa.fastbot.tweak.DefaultNetworkClient").getConstructor(new Class[0]).newInstance(new Object[0])), new Object[0])});
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc.loc31", "intw", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public <T> T getInnerLabService(Class<T> clazz) throws Exception {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Map<Object, Object> map = C959080axL.LIZ;
            Object visionSearchServiceImpl = (T) ((LinkedHashMap) map).get(clazz);
            if (visionSearchServiceImpl == null) {
                if (Intrinsics.areEqual(clazz, IRapidPositionService.class)) {
                    visionSearchServiceImpl = (T) new RapidPositionImpl();
                } else if (Intrinsics.areEqual(clazz, IHistoryService.class)) {
                    visionSearchServiceImpl = new HistoryServiceImpl();
                } else if (Intrinsics.areEqual(clazz, IMusicDislikeService.class)) {
                    visionSearchServiceImpl = new MusicDislikeServiceImpl();
                } else if (Intrinsics.areEqual(clazz, IShakeSwitchVideoService.class)) {
                    visionSearchServiceImpl = new ShakeSwitchVideoImpl();
                } else if (Intrinsics.areEqual(clazz, IResumePlayService.class)) {
                    visionSearchServiceImpl = new ResumePlayImpl();
                } else if (Intrinsics.areEqual(clazz, IVisionSearchLabService.class)) {
                    visionSearchServiceImpl = new VisionSearchServiceImpl();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(clazz);
                    sb.append("  impl not register");
                    throw new Exception(StringBuilderCache.release(sb));
                }
                Intrinsics.checkNotNull(visionSearchServiceImpl);
                map.put(clazz, visionSearchServiceImpl);
            }
            return (T) visionSearchServiceImpl;
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public boolean isFastbotRun(Context context) {
            try {
                if (LocalTest.sIsFastbotRun == null) {
                    String string = Settings.Global.getString(context.getContentResolver(), "bytest_automation_info");
                    if (!TextUtils.isEmpty(string)) {
                        LocalTest.sIsFastbotRun = Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(new JSONObject(string), "fastbot_run"));
                    } else {
                        LocalTest.sIsFastbotRun = Boolean.FALSE;
                    }
                }
                return LocalTest.sIsFastbotRun.booleanValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc.loc31", "isfasru", "java/lang/Exception", ProfileManager.VERSION);
                LocalTest.sIsFastbotRun = Boolean.FALSE;
                return false;
            }
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void forceSSO(Context context, boolean z) {
            CrashlyticsWrapper.log(3, "LarkSsoHelper", "use default servcie, will not to start lark sso");
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public void sso(Context context, long j) {
            CrashlyticsWrapper.log(3, "LarkSsoHelper", "use default servcie, will not to start lark sso");
        }

        @Override // com.ss.android.ugc.aweme.local_test.LocalTestApi
        public InterfaceC19396910ns getHistoryDetailViewHolderHelper(View view, String str, InterfaceC1477705jg interfaceC1477705jg) {
            ((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).getHistoryDetailViewHolderHelper(view, str, interfaceC1477705jg);
            return null;
        }
    }

    public static LocalTestApi get() {
        return Holder.INSTANCE.mService;
    }

    public LocalTest() {
        LocalTestApi localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class);
        this.mService = localTestApi;
        if (localTestApi == null) {
            this.mService = DefaultLocalTestService.inst();
        }
    }
}
