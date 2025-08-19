package com.bytedance.caijing.sdk.infra.base.api.env;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.android.ttcjpaysdk.base.adapter.TTCJPayLoadingAdapter;
import com.android.ttcjpaysdk.base.adapter.TTCJPayToastAdapter;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayOpenSchemeWithContextInterface;
import com.bytedance.caijing.sdk.infra.base.api.router.CJHostRouterService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes35.dex */
public interface CJHostService extends ICJService {
    void addAppBackGroundListener(OnAppBackGroundListener onAppBackGroundListener);

    Activity[] getActivityStack();

    int getBootType();

    long getColdBootBeginMs();

    long getColdBootBeginUptimeMS();

    String getDeviceId();

    IDidCheckControl getDidCheckControl();

    IHostEnvController getEnvController();

    float getFontScale();

    String getHostAid();

    String getHostAppName();

    Application getHostApplication();

    String getHostChannel();

    String getHostSettingsConfig();

    int getHostUpdateVersionCode();

    String getHostUserId();

    int getHostVersionCode();

    String getHostVersionName();

    String getIID();

    INetEnv getNetEnvHelper();

    String getPackageName();

    int getPluginVersion();

    String getStringFromHostRepo(String str, String str2);

    ArrayList<? extends Object> getTTNetInterceptors();

    void goLarkSSOAuth(Context context, ILarkSSOAuthCallback iLarkSSOAuthCallback);

    boolean hostIsDebug();

    TTCJPayLoadingAdapter<? extends Object> hostLoadingAdapter();

    TTCJPayToastAdapter hostToastAdapter();

    boolean isBasicMode();

    boolean isColdBoot();

    boolean isDarkMode();

    boolean isFollowSystemTheme();

    boolean isGreyChannel();

    boolean isLivePluginAvailable();

    boolean isLocalTestChannel();

    boolean isMainProcess(Context context);

    boolean isStdUIDebugMode();

    boolean isSupportSettingsUpdateOpt();

    boolean isVerifyDebuggable();

    boolean isVerifyDefaultMode();

    String networkParamsLoadToUrl(String str, boolean z);

    void onSDKInvoke();

    boolean openSchemaRouter(String str, Activity activity);

    void removeAppBackGroundListener(OnAppBackGroundListener onAppBackGroundListener);

    void setAttachWindowSpecialEffectController(FragmentActivity fragmentActivity);

    void setWXIndependentSign(boolean z);

    void stopApmStartUpMonitor();

    void storeStringInHostRepo(String str, String str2);

    void tryShowUpdateDialog(IHostUpdateDialogCallback iHostUpdateDialogCallback);

    public static final class DefaultImpls {
        public static void addAppBackGroundListener(CJHostService cJHostService, OnAppBackGroundListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
        }

        public static Activity[] getActivityStack(CJHostService cJHostService) {
            return null;
        }

        public static int getBootType(CJHostService cJHostService) {
            return -1;
        }

        public static long getColdBootBeginMs(CJHostService cJHostService) {
            return 0L;
        }

        public static long getColdBootBeginUptimeMS(CJHostService cJHostService) {
            return 0L;
        }

        public static IDidCheckControl getDidCheckControl(CJHostService cJHostService) {
            return null;
        }

        public static IHostEnvController getEnvController(CJHostService cJHostService) {
            return null;
        }

        public static float getFontScale(CJHostService cJHostService) {
            return 1.0f;
        }

        public static String getHostSettingsConfig(CJHostService cJHostService) {
            return "";
        }

        public static String getIID(CJHostService cJHostService) {
            return "";
        }

        public static INetEnv getNetEnvHelper(CJHostService cJHostService) {
            return null;
        }

        public static String getPackageName(CJHostService cJHostService) {
            return "com.ss.android.ugc.aweme.cjpay";
        }

        public static int getPluginVersion(CJHostService cJHostService) {
            return 0;
        }

        public static String getStringFromHostRepo(CJHostService cJHostService, String key, String defaultValue) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
            return "";
        }

        public static void goLarkSSOAuth(CJHostService cJHostService, Context context, ILarkSSOAuthCallback callback) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(callback, "callback");
        }

        public static TTCJPayLoadingAdapter<? extends Object> hostLoadingAdapter(CJHostService cJHostService) {
            return null;
        }

        public static TTCJPayToastAdapter hostToastAdapter(CJHostService cJHostService) {
            return null;
        }

        public static boolean isBasicMode(CJHostService cJHostService) {
            return false;
        }

        public static boolean isColdBoot(CJHostService cJHostService) {
            return false;
        }

        public static boolean isDarkMode(CJHostService cJHostService) {
            return false;
        }

        public static boolean isFollowSystemTheme(CJHostService cJHostService) {
            return false;
        }

        public static boolean isGreyChannel(CJHostService cJHostService) {
            return false;
        }

        public static boolean isLivePluginAvailable(CJHostService cJHostService) {
            return false;
        }

        public static boolean isStdUIDebugMode(CJHostService cJHostService) {
            return false;
        }

        public static boolean isSupportSettingsUpdateOpt(CJHostService cJHostService) {
            return false;
        }

        public static boolean isVerifyDebuggable(CJHostService cJHostService) {
            return false;
        }

        public static boolean isVerifyDefaultMode(CJHostService cJHostService) {
            return false;
        }

        public static String networkParamsLoadToUrl(CJHostService cJHostService, String url, boolean z) {
            Intrinsics.checkNotNullParameter(url, "url");
            return url;
        }

        public static void onSDKInvoke(CJHostService cJHostService) {
        }

        public static void removeAppBackGroundListener(CJHostService cJHostService, OnAppBackGroundListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
        }

        public static void setAttachWindowSpecialEffectController(CJHostService cJHostService, FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        public static void setWXIndependentSign(CJHostService cJHostService, boolean z) {
        }

        public static void stopApmStartUpMonitor(CJHostService cJHostService) {
        }

        public static void storeStringInHostRepo(CJHostService cJHostService, String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
        }

        public static void tryShowUpdateDialog(CJHostService cJHostService, IHostUpdateDialogCallback iHostUpdateDialogCallback) {
        }

        public static ArrayList<? extends Object> getTTNetInterceptors(CJHostService cJHostService) {
            return new ArrayList<>();
        }

        public static boolean isLocalTestChannel(CJHostService cJHostService) {
            return StringsKt__StringsJVMKt.equals("local_test", cJHostService.getHostChannel(), true);
        }

        public static boolean openSchemaRouter(CJHostService cJHostService, String schema, Activity activity) {
            TTCJPayOpenSchemeWithContextInterface openSchemeWithContextInterface;
            Intrinsics.checkNotNullParameter(schema, "schema");
            CJHostRouterService cJHostRouterService = (CJHostRouterService) CJServiceManager.INSTANCE.getService(CJHostRouterService.class);
            if (cJHostRouterService != null && (openSchemeWithContextInterface = cJHostRouterService.getOpenSchemeWithContextInterface()) != null) {
                openSchemeWithContextInterface.openScheme(activity, schema);
                return false;
            }
            return false;
        }
    }
}
