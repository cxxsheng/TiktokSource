package com.tt.miniapp;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* loaded from: classes49.dex */
public class AppbrandConstant {
    public static File sMiniAppRootDir;

    public static class ApiErrorExtraMsg {
    }

    public static class AppInfo {
        public static final String VERSION_CODE = "version_code";
    }

    public static class AppPackage {
    }

    public static class AppRouter {
    }

    public static class Commond {
    }

    /* loaded from: classes43.dex */
    public static final class Component {
    }

    public static final class DevelopDebugSettingConfig {
    }

    public static class ErrCode {
    }

    public static class InnerLaunchFrom {
    }

    public static final class InnerNavigationBarConfig {
    }

    public static class MGConstantUtil {
    }

    public static class MonitorServiceName {
    }

    public static class MonitorStatus {
    }

    public static class MpStartErrorMsg {
    }

    public static class NativeWebCommand {
    }

    public static final class OpenMiniAppVersionConfig {

        public static final class VersionConfig {
        }
    }

    /* loaded from: classes4.dex */
    public static class OpenSchemaExtra {
        public static final String FORCE_HOT_BOOT = "forceHotBoot";
    }

    public static class OpenSchemaLaunchFlag {
    }

    public static class Open_Appbrand_Params {
        public static final String PARAMS_FORCE_HOT_LAUNCH = "forceHotLaunch";
    }

    public static final class RemoteDebugAutoTestConfig {
    }

    public static class SDKUpdateStatus {
    }

    public static class Scope {
    }

    /* loaded from: classes4.dex */
    public static class SharePreferences {
    }

    public static class SpFile {
    }

    public static class StartMode {
    }

    public static class SubscribeMessage {
    }

    public static class TabConfig {
    }

    /* loaded from: classes4.dex */
    public static class TechType {
    }

    public static class ThreadWarning {
    }

    /* loaded from: classes4.dex */
    public static class TitleBarConfig {
    }

    public static class VideoAttribute {
    }

    public static class ViewModeConfig {
    }

    public static class XScreenConfig {
    }

    /* loaded from: classes4.dex */
    public static class OpenApi {
        public static volatile OpenApi sInst;
        public String mCurrentBaseUrl;
        public String mNewBaseUrl = "https://ma.zijieapi.com";

        public String getNOT_SUPPORT_URL() {
            return "https://developer.toutiao.com/unsupported";
        }

        public String getRequestRefere() {
            return "https://tmaservice.developer.toutiao.com/";
        }

        public String getRoomGameList() {
            return "https://i.snssdk.com/tfe/route/ttg_wonderland/social/games";
        }

        public String getSchemaIllegalUrl() {
            return "https://developer.toutiao.com/schema-error";
        }

        public String getShareLaunchBaseUrl() {
            return "https://i.snssdk.com/ttgame/mgplatform/activity/";
        }

        public String getCurrentDomain() {
            return this.mCurrentBaseUrl;
        }

        public static OpenApi getInst() {
            if (sInst == null) {
                synchronized (OpenApi.class) {
                    if (sInst == null) {
                        sInst = new OpenApi();
                    }
                }
            }
            return sInst;
        }

        public String getAccomplishTask() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mCurrentBaseUrl);
            sb.append("/api/apps/activation/accomplish_task");
            return StringBuilderCache.release(sb);
        }

        public String getAppOfflineUrl() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mCurrentBaseUrl);
            sb.append("/appoffline");
            return StringBuilderCache.release(sb);
        }

        public String getCheckAdNewUserUrl() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mCurrentBaseUrl);
            sb.append("/api/apps/new_user/check");
            return StringBuilderCache.release(sb);
        }

        public String getFeedbackPage() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mCurrentBaseUrl);
            sb.append("/feedback/feedback/list");
            return StringBuilderCache.release(sb);
        }

        public String getGetUserBalance() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mCurrentBaseUrl);
            sb.append("/api/apps/activation/get_user_balance");
            return StringBuilderCache.release(sb);
        }

        public String getGetUserTask() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mCurrentBaseUrl);
            sb.append("/api/apps/activation/get_user_task");
            return StringBuilderCache.release(sb);
        }

        public String getIsAuthenticatedURL() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mCurrentBaseUrl);
            sb.append("/api/apps/health/query_health");
            return StringBuilderCache.release(sb);
        }

        public String getOFFLINE_URL() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mCurrentBaseUrl);
            sb.append("/appdownv2");
            return StringBuilderCache.release(sb);
        }

        public String getPrivacyProtocolPage() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mCurrentBaseUrl);
            sb.append("/feedback/report/privacy?appid=");
            return StringBuilderCache.release(sb);
        }

        public String getReportCollectPrivacyPage() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mCurrentBaseUrl);
            sb.append("/feedback/report/feedback?type=331&backForbidden=1");
            return StringBuilderCache.release(sb);
        }

        public String getSYSTEMDOWN() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mCurrentBaseUrl);
            sb.append("/systemdown");
            return StringBuilderCache.release(sb);
        }

        public String getUNSUPPORTED_MODEL() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mCurrentBaseUrl);
            sb.append("/unsupported?type=model_unsupported");
            return StringBuilderCache.release(sb);
        }

        public String getUNSUPPORTED_OS() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mCurrentBaseUrl);
            sb.append("/unsupported?type=os_unsupported");
            return StringBuilderCache.release(sb);
        }

        public OpenApi() {
            this.mCurrentBaseUrl = "https://developer.toutiao.com";
            String strReplaceOpenApiDomain = ((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).replaceOpenApiDomain();
            this.mCurrentBaseUrl = "https://developer.toutiao.com";
            if (!TextUtils.isEmpty(strReplaceOpenApiDomain)) {
                this.mCurrentBaseUrl = strReplaceOpenApiDomain;
            }
        }
    }

    public static File getMiniAppRootDir(Context context) {
        if (sMiniAppRootDir == null) {
            sMiniAppRootDir = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "appbrand");
        }
        if (!sMiniAppRootDir.exists()) {
            sMiniAppRootDir.mkdir();
        }
        return sMiniAppRootDir;
    }
}
