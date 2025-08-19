package com.bytedance.android.shopping.api.host;

import X.InterfaceC528500KhJ;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.model.ECAdInfo;
import com.bytedance.android.ec.model.hybrid.IECBridgeMethod;
import com.bytedance.android.shopping.api.AliTradeCallback;
import com.bytedance.android.shopping.api.anchorv3.IEcTurnaroundService;
import com.bytedance.android.shopping.api.host.anchorv3.IECAnchorV3HostService;
import com.bytedance.android.shopping.api.host.downgrade.IECDowngradeService;
import com.bytedance.android.shopping.api.host.feed.IECFeedHostService;
import com.bytedance.android.shopping.api.host.store.IECStoreHostService;
import com.bytedance.android.shopping.api.host.weaknet.IECWeakNetService;
import com.bytedance.android.shopping.api.playback.IVideoPlaybackService;
import com.bytedance.android.shopping.api.preconnect.IPreConnectAbility;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes50.dex */
public interface IEShoppingHostService {
    JSONObject coverSearchHistoryData(JSONObject jSONObject);

    void deliverDismiss(String str);

    void deliverShow(String str);

    void download3DMap();

    int getBootType();

    IECCertService getCertService();

    String getCurrentBcmChain();

    Boolean getCurrentLivePlayerMute();

    IECDowngradeService getECDowngradeService();

    IECMarketingService getECMarketingService();

    IECWeakNetService getECWeakNetService();

    float getFontScale();

    Fragment getFullProductFlowFragment(Fragment fragment, Object obj);

    boolean getFullProductFlowFragmentIsResume(Fragment fragment);

    int getHomePageMallSource();

    List<IECBridgeMethod> getHostJsb();

    IECAnchorV3HostService getIECAnchorV3HostService();

    IECFeedHostService getIECFeedHostService();

    IECABHostService getIECHostABService();

    IECGeckoHostService getIECHostGeckoService();

    IECPlayerHostService getIECHostPlayerService();

    IECShareHostService getIECHostShareService();

    IECVideoHostService getIECHostVideoService();

    IECLightMissionService getIECLightMissionService();

    IECOrderListHostService getIECOrderListService();

    IECStoreHostService getIECStoreHostService();

    IEcTurnaroundService getIECTurnaroundService();

    IECWindowHostFeedService getIECWindowHostFeedService();

    ECAdInfo getLatestRecommendFeedAdInfo(String str);

    long getLaunchTime();

    Observable<Boolean> getLiveInitObservable();

    Integer getLocationPermissionParam();

    String getMallOpenSchema(Context context, String str);

    int getNetErrorCode(Throwable th);

    String getOHRHandResult(String str);

    String getOrderSchema();

    IVideoPlaybackService getPlaybackService();

    IPreConnectAbility getPreConnectAbility();

    JSONObject getSearchHistoryData(JSONObject jSONObject);

    String getSearchId(String str);

    int getSearchSimilarProductPermission();

    Map<String, Object> getSettings(List<String> list);

    JsonObject getTabKitDeeplinkPrefetchConfig();

    Boolean hasLivePlayingMute();

    boolean hasRegisterExternalBrowserService();

    void injectMallPrefetchJsb();

    boolean isFirstLaunch();

    boolean isMultiMallSupported();

    boolean isNightMode();

    boolean isPad();

    boolean isProfileTabLandingStrategyEnable();

    boolean isSearchScreenshotBubbleMobOpen();

    boolean isTabMallTabSupported();

    InterfaceC528500KhJ mallDeliveryMonitor();

    boolean needBootFinish();

    void notifyMallPageVisibilityChanged(FragmentActivity fragmentActivity, boolean z);

    void onConvertPagePause(int i);

    void onConvertPageResume(int i);

    void onEnterConvertPage(int i);

    void onLeaveConvertPage(int i);

    void onPageSuccess(String str, JSONObject jSONObject);

    void openPayLaterLynxDialog(Context context, String str, Function1<? super Integer, Unit> function1);

    void openTaobao(Context context, String str, Map<String, ? extends Object> map, AliTradeCallback aliTradeCallback);

    void postAdAlogEvent(String str, String str2);

    void postAdEvent(String str, String str2, String str3, String str4, String str5, Map<String, ? extends Object> map, String str6, String str7);

    String prefetchMallGul(String str, String str2);

    void productDetailShotFilePathNotify(FragmentActivity fragmentActivity, String str, String str2, String str3);

    void registerExternalBrowserService();

    void reportDeliveryTti(String str, Map<String, ? extends Object> map);

    void scheduleOnBootFinish(Runnable runnable);

    void setSearchSimilarProductSettings(Context context, boolean z);

    void setViewGroupNoZoom(ViewGroup viewGroup, int i);

    void setViewNoZoom(View view);

    void showVerifyDialog(Activity activity, String str, IECBdTuringCallback iECBdTuringCallback);

    void tryInitLiveSdk();

    void tryInitLynxEnv();

    void tryInstallShoppingFakeIcon(String str, int i, Object obj, Function3<? super Integer, ? super String, ? super JSONObject, Unit> function3);

    void uploadOrderShowInfo(String str, String str2, String str3, Function1<? super Integer, Unit> function1, Function0<Unit> function0);

    /* loaded from: classes47.dex */
    public static final class DefaultImpls {
        public static void deliverDismiss(IEShoppingHostService iEShoppingHostService, String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        }

        public static void deliverShow(IEShoppingHostService iEShoppingHostService, String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        }

        public static int getBootType(IEShoppingHostService iEShoppingHostService) {
            return 1;
        }

        public static IECCertService getCertService(IEShoppingHostService iEShoppingHostService) {
            return null;
        }

        public static IECDowngradeService getECDowngradeService(IEShoppingHostService iEShoppingHostService) {
            return null;
        }

        public static IECMarketingService getECMarketingService(IEShoppingHostService iEShoppingHostService) {
            return null;
        }

        public static IECWeakNetService getECWeakNetService(IEShoppingHostService iEShoppingHostService) {
            return null;
        }

        public static Fragment getFullProductFlowFragment(IEShoppingHostService iEShoppingHostService, Fragment fragment, Object callback) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(callback, "callback");
            return null;
        }

        public static boolean getFullProductFlowFragmentIsResume(IEShoppingHostService iEShoppingHostService, Fragment fragment) {
            return true;
        }

        public static List<IECBridgeMethod> getHostJsb(IEShoppingHostService iEShoppingHostService) {
            return null;
        }

        public static IECOrderListHostService getIECOrderListService(IEShoppingHostService iEShoppingHostService) {
            return null;
        }

        public static IEcTurnaroundService getIECTurnaroundService(IEShoppingHostService iEShoppingHostService) {
            return null;
        }

        public static long getLaunchTime(IEShoppingHostService iEShoppingHostService) {
            return 0L;
        }

        public static Observable<Boolean> getLiveInitObservable(IEShoppingHostService iEShoppingHostService) {
            return null;
        }

        public static Integer getLocationPermissionParam(IEShoppingHostService iEShoppingHostService) {
            return null;
        }

        public static String getMallOpenSchema(IEShoppingHostService iEShoppingHostService, Context context, String schema) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(schema, "schema");
            return "";
        }

        public static int getNetErrorCode(IEShoppingHostService iEShoppingHostService, Throwable th) {
            return 0;
        }

        public static String getOHRHandResult(IEShoppingHostService iEShoppingHostService, String str) {
            return "unknown";
        }

        public static IVideoPlaybackService getPlaybackService(IEShoppingHostService iEShoppingHostService) {
            return null;
        }

        public static IPreConnectAbility getPreConnectAbility(IEShoppingHostService iEShoppingHostService) {
            return null;
        }

        public static JsonObject getTabKitDeeplinkPrefetchConfig(IEShoppingHostService iEShoppingHostService) {
            return null;
        }

        public static boolean hasRegisterExternalBrowserService(IEShoppingHostService iEShoppingHostService) {
            return true;
        }

        public static void injectMallPrefetchJsb(IEShoppingHostService iEShoppingHostService) {
        }

        public static boolean isFirstLaunch(IEShoppingHostService iEShoppingHostService) {
            return false;
        }

        public static boolean isPad(IEShoppingHostService iEShoppingHostService) {
            return false;
        }

        public static InterfaceC528500KhJ mallDeliveryMonitor(IEShoppingHostService iEShoppingHostService) {
            return null;
        }

        public static boolean needBootFinish(IEShoppingHostService iEShoppingHostService) {
            return false;
        }

        public static void notifyMallPageVisibilityChanged(IEShoppingHostService iEShoppingHostService, FragmentActivity activity, boolean z) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        public static void onPageSuccess(IEShoppingHostService iEShoppingHostService, String str, JSONObject data) {
            Intrinsics.checkNotNullParameter(data, "data");
        }

        public static String prefetchMallGul(IEShoppingHostService iEShoppingHostService, String schema, String pageName) {
            Intrinsics.checkNotNullParameter(schema, "schema");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            return null;
        }

        public static void reportDeliveryTti(IEShoppingHostService iEShoppingHostService, String sessionId, Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        }

        public static void scheduleOnBootFinish(IEShoppingHostService iEShoppingHostService, Runnable action) {
            Intrinsics.checkNotNullParameter(action, "action");
        }

        public static void tryInitLiveSdk(IEShoppingHostService iEShoppingHostService) {
        }

        public static void tryInitLynxEnv(IEShoppingHostService iEShoppingHostService) {
        }

        public static /* synthetic */ ECAdInfo getLatestRecommendFeedAdInfo$default(IEShoppingHostService iEShoppingHostService, String str, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    str = null;
                }
                return iEShoppingHostService.getLatestRecommendFeedAdInfo(str);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLatestRecommendFeedAdInfo");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void reportDeliveryTti$default(IEShoppingHostService iEShoppingHostService, String str, Map map, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    map = null;
                }
                iEShoppingHostService.reportDeliveryTti(str, map);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportDeliveryTti");
        }

        public static /* synthetic */ void productDetailShotFilePathNotify$default(IEShoppingHostService iEShoppingHostService, FragmentActivity fragmentActivity, String str, String str2, String str3, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    str2 = "";
                }
                if ((i & 8) != 0) {
                    str3 = "0";
                }
                iEShoppingHostService.productDetailShotFilePathNotify(fragmentActivity, str, str2, str3);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: productDetailShotFilePathNotify");
        }

        public static /* synthetic */ void uploadOrderShowInfo$default(IEShoppingHostService iEShoppingHostService, String str, String str2, String str3, Function1 function1, Function0 function0, int i, Object obj) {
            Function1 function12 = function1;
            String str4 = str2;
            if (obj == null) {
                String str5 = "";
                if ((i & 2) != 0) {
                    str4 = "";
                }
                if ((i & 4) == 0) {
                    str5 = str3;
                }
                Function0 function02 = null;
                if ((i & 8) != 0) {
                    function12 = null;
                }
                if ((i & 16) == 0) {
                    function02 = function0;
                }
                iEShoppingHostService.uploadOrderShowInfo(str, str4, str5, function12, function02);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: uploadOrderShowInfo");
        }
    }
}
