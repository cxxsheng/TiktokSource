package com.ss.android.socialbase.appdownloader;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.socialbase.appdownloader.AhUtils;
import com.ss.android.socialbase.appdownloader.ah.AbsDevicePlan;
import com.ss.android.socialbase.appdownloader.ah.AndroidUnknownSourcePlan;
import com.ss.android.socialbase.appdownloader.ah.DevicePlans;
import com.ss.android.socialbase.appdownloader.ah.M1UnknownSourcePlan;
import com.ss.android.socialbase.appdownloader.depend.IDownloadAppInstallHandler;
import com.ss.android.socialbase.appdownloader.util.AnUtils;
import com.ss.android.socialbase.appdownloader.util.AppInstallStatsReporter;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.appdownloader.view.JumpUnknownSourceActivity;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.thread.WeakDownloadHandler;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AhUtilsImpl {
    public static final String TAG = "AhUtilsImpl";
    public static AppStatusObserver sLastObserver;
    public static AhUtils.OnAhAttemptListener sOnAhAttemptListener;

    /* loaded from: classes21.dex */
    public interface ConditionCheckCallable {
        boolean isConditionFit(Context context);
    }

    public static class AppStatusObserver implements AppStatusManager.AppStatusChangeListener {
        public JSONObject antiConfig;
        public final QueryHandlerImpl queryHandlerImpl;
        public final int queryInterval;

        @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
        public void onAppForeground() {
            if (!this.queryHandlerImpl.isOriginActivityStarted) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 2;
                this.queryHandlerImpl.mainHandler.sendMessage(messageObtain);
            }
            AppStatusManager.getInstance().unregisterAppSwitchListener(this);
            AhUtilsImpl.sLastObserver = null;
        }

        @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
        public void onAppBackground() {
            int iOptInt = this.antiConfig.optInt("time_out_second", 20);
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            this.queryHandlerImpl.mainHandler.sendMessage(messageObtain);
            if (iOptInt > 0 && iOptInt < 60) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 2;
                this.queryHandlerImpl.mainHandler.sendMessageDelayed(messageObtain2, iOptInt * 1000);
            }
        }

        public AppStatusObserver(Context context, Intent intent, int i, JSONObject jSONObject, ConditionCheckCallable conditionCheckCallable) {
            this.antiConfig = jSONObject;
            int iOptInt = jSONObject.optInt("query_interval", 1000);
            this.queryInterval = iOptInt;
            this.queryHandlerImpl = new QueryHandlerImpl(context, intent, i, conditionCheckCallable, iOptInt);
        }
    }

    /* loaded from: classes21.dex */
    public static class QueryCallable implements Callable<Boolean> {
        public final ConditionCheckCallable mConditionCheck;
        public final Context mContext;
        public final Handler mainHandler;
        public final long queryInterval;

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() {
            ConditionCheckCallable conditionCheckCallable;
            boolean zIsConditionFit;
            try {
                conditionCheckCallable = this.mConditionCheck;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.AhUtilsImpl$QueryCallable", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (conditionCheckCallable != null) {
                long j = this.queryInterval;
                if (j > 0 && j <= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    Context context = this.mContext;
                    if (context != null) {
                        zIsConditionFit = conditionCheckCallable.isConditionFit(context);
                    } else {
                        zIsConditionFit = false;
                    }
                    Message messageObtain = Message.obtain();
                    if (zIsConditionFit) {
                        messageObtain.what = 2;
                        this.mainHandler.sendMessage(messageObtain);
                    } else {
                        messageObtain.what = 1;
                        this.mainHandler.sendMessageDelayed(messageObtain, this.queryInterval);
                    }
                    return Boolean.FALSE;
                }
            }
            return Boolean.FALSE;
        }

        public QueryCallable(Handler handler, Context context, ConditionCheckCallable conditionCheckCallable, long j) {
            this.mContext = context;
            this.mConditionCheck = conditionCheckCallable;
            this.mainHandler = handler;
            this.queryInterval = j;
        }
    }

    public static void setOnAhAttemptListener(AhUtils.OnAhAttemptListener onAhAttemptListener) {
        sOnAhAttemptListener = onAhAttemptListener;
    }

    public static boolean checkDeviceRomMatch(JSONObject jSONObject) {
        return AnUtils.checkDeviceRomMatch(jSONObject);
    }

    public static boolean checkOsApiLevel(JSONObject jSONObject) {
        return AnUtils.checkOsApiLevel(jSONObject);
    }

    public static boolean checkSecure(JSONObject jSONObject) {
        return AnUtils.checkSecure(jSONObject);
    }

    public static AhAttempt checkHwUnknownSourceConfig(JSONObject jSONObject) {
        AhAttempt ahAttempt = new AhAttempt();
        if (jSONObject == null) {
            return ahAttempt;
        }
        ahAttempt.anti_plan_type = "plan_i";
        if (checkDeviceRomMatch(jSONObject)) {
            ahAttempt.error_code = 0;
            return ahAttempt;
        }
        ahAttempt.error_code = 2;
        return ahAttempt;
    }

    public static boolean isAndroidOUnknownSourcesEnabled(Context context) {
        if (context == null) {
            return true;
        }
        try {
            return context.getPackageManager().canRequestPackageInstalls();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.AhUtilsImpl", "isAndroidOUnknownSourcesEnabled", "java/lang/Throwable", ProfileManager.VERSION);
            return true;
        }
    }

    public static boolean isXiaomiUnknownSourcesEnabled(Context context) {
        if (context == null) {
            return true;
        }
        try {
            if (Settings.Secure.getInt(context.getContentResolver(), "install_non_market_apps", 1) > 0) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.AhUtilsImpl", "isXiaomiUnknownSourcesEnabled", "java/lang/Throwable", ProfileManager.VERSION);
            return true;
        }
    }

    public static String parseThrowable(Throwable th) {
        String string = th.toString();
        if (string.length() > 800) {
            return string.substring(0, LivePhotoEditExperiments.DEFAULT);
        }
        return string;
    }

    public static boolean isUnknownSourceEnabled(Context context) {
        if (context == null) {
            return true;
        }
        try {
            if (RomUtils.isMiui() && Build.VERSION.SDK_INT < 26) {
                return isXiaomiUnknownSourcesEnabled(context);
            }
            if (Build.VERSION.SDK_INT < 26 || context.getApplicationInfo().targetSdkVersion < 26) {
                return true;
            }
            return isAndroidOUnknownSourcesEnabled(context);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.AhUtilsImpl", "isUnknownSourceEnabled", "java/lang/Throwable", ProfileManager.VERSION);
            return true;
        }
    }

    public static class QueryHandlerImpl implements WeakDownloadHandler.IHandler {
        public static int currentStatus;
        public static int id;
        public final ConditionCheckCallable conditionCheck;
        public final Context context;
        public Future<Boolean> future;
        public boolean isOriginActivityStarted;
        public final Handler mainHandler;
        public final Intent originIntent;
        public final long queryInterval;

        @Override // com.ss.android.socialbase.downloader.thread.WeakDownloadHandler.IHandler
        public void handleMsg(Message message) throws JSONException {
            if (message != null) {
                int i = message.what;
                boolean z = true;
                if (i == 1) {
                    long j = this.queryInterval;
                    if (j > 0 && j <= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        currentStatus = 1;
                        this.future = DownloadComponentManager.getCPUThreadExecutor().submit(new QueryCallable(this.mainHandler, this.context, this.conditionCheck, this.queryInterval));
                        return;
                    }
                    return;
                }
                if (i != 2) {
                    return;
                }
                currentStatus = 2;
                QmiHandler.removeMessages2(this.mainHandler, 2);
                QmiHandler.removeMessages2(this.mainHandler, 1);
                Future<Boolean> future = this.future;
                if (future != null) {
                    future.cancel(true);
                }
                if (!this.isOriginActivityStarted && (Build.VERSION.SDK_INT < 29 || AppStatusManager.getInstance().isAppForeground())) {
                    Intent intent = this.originIntent;
                    if (intent != null) {
                        AhUtilsImpl.tryStartActivity(this.context, intent);
                    } else {
                        DownloadInfo downloadInfo = Downloader.getInstance(this.context).getDownloadInfo(id);
                        if (downloadInfo != null && downloadInfo.isDownloadOverStatus()) {
                            AppDownloadUtils.proxyStartViewIntent(this.context, id, false);
                        }
                    }
                    this.isOriginActivityStarted = true;
                }
                int i2 = id;
                if (this.originIntent != null) {
                    z = false;
                }
                AhUtilsImpl.sendGuideAuthResultEvent(i2, z, AhUtilsImpl.isUnknownSourceEnabled(this.context));
            }
        }

        public QueryHandlerImpl(Context context, Intent intent, int i, ConditionCheckCallable conditionCheckCallable, long j) {
            this.context = context;
            this.originIntent = intent;
            id = i;
            this.conditionCheck = conditionCheckCallable;
            WeakDownloadHandler weakDownloadHandler = new WeakDownloadHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
            QmiHandler.setName2(weakDownloadHandler, "AhUtilsImpl$QueryHandlerImpl_<init>_mainHandler");
            this.mainHandler = weakDownloadHandler;
            this.queryInterval = j;
        }
    }

    public static int getSavePathRedirectedCode(DownloadSetting downloadSetting) {
        if (downloadSetting.optJSONObject("download_dir") != null && (!TextUtils.isEmpty(r1.optString("dir_name")))) {
            JSONArray jSONArrayOptJSONArray = downloadSetting.optJSONArray("ah_plans");
            int i = -1;
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                    if (AnUtils.checkAnConfig(jSONObjectOptJSONObject)) {
                        String strOptString = jSONObjectOptJSONObject.optString("type");
                        if (!"plan_a".equals(strOptString) && !"plan_b".equals(strOptString) && !"plan_e".equals(strOptString) && !"plan_f".equals(strOptString) && !"plan_j".equals(strOptString)) {
                            if ("plan_d".equalsIgnoreCase(strOptString) || "plan_h".equalsIgnoreCase(strOptString) || ("plan_g".equalsIgnoreCase(strOptString) && (i = checkBrowserInstallConfig(jSONObjectOptJSONObject, downloadSetting).error_code) == 0)) {
                                return 0;
                            }
                        } else {
                            i = checkJumpFileManagerConfig(jSONObjectOptJSONObject, downloadSetting).error_code;
                            if (i == 0) {
                                return 0;
                            }
                        }
                    }
                }
            }
            return i;
        }
        return 5;
    }

    public static boolean tryStartActivity(Context context, Intent intent) {
        return tryStartActivity(context, intent, true, true);
    }

    public static void appendErrorCode(AhAttempt ahAttempt, int i) {
        int i2 = ahAttempt.error_code;
        if (i2 != -1) {
            ahAttempt.error_code = (i2 * 10) + i;
        } else {
            ahAttempt.error_code = i;
        }
    }

    public static AhAttempt checkBrowserInstallConfig(JSONObject jSONObject, DownloadSetting downloadSetting) {
        AhAttempt ahAttempt = new AhAttempt();
        if (jSONObject == null) {
            return ahAttempt;
        }
        ahAttempt.anti_plan_type = jSONObject.optString("type");
        ahAttempt.device_plans = "vbi";
        if (DevicePlans.checkDevicePlanValid(DownloadComponentManager.getAppContext(), "vbi", jSONObject, downloadSetting)) {
            ahAttempt.error_code = 0;
            return ahAttempt;
        }
        appendErrorCode(ahAttempt, 3);
        return ahAttempt;
    }

    public static void sendGuideAuthDialogCancelEvent(int i, JSONObject jSONObject) {
        boolean z;
        int i2 = 1;
        if (jSONObject.optInt("show_unknown_source_on_startup") == 1) {
            z = true;
        } else {
            z = false;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            i2 = 2;
        }
        try {
            jSONObject2.put(Scene.SCENE_SERVICE, i2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AhUtilsImpl", "sendGuideAuthDialogCancelEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        DownloadComponentManager.getEventListener().onUnityEvent(i, "guide_auth_dialog_cancel", jSONObject2);
    }

    public static void sendGuideAuthDialogConfirmEvent(int i, JSONObject jSONObject) {
        boolean z;
        int i2 = 1;
        if (jSONObject.optInt("show_unknown_source_on_startup") == 1) {
            z = true;
        } else {
            z = false;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            i2 = 2;
        }
        try {
            jSONObject2.put(Scene.SCENE_SERVICE, i2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AhUtilsImpl", "sendGuideAuthDialogConfirmEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        DownloadComponentManager.getEventListener().onUnityEvent(i, "guide_auth_dialog_confirm", jSONObject2);
    }

    public static void sendGuideAuthDialogShowEvent(int i, JSONObject jSONObject) throws JSONException {
        boolean z;
        int i2 = 1;
        if (jSONObject.optInt("show_unknown_source_on_startup") == 1) {
            z = true;
        } else {
            z = false;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            i2 = 2;
        }
        try {
            jSONObject2.put(Scene.SCENE_SERVICE, i2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AhUtilsImpl", "sendGuideAuthDialogShowEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        DownloadComponentManager.getEventListener().onUnityEvent(i, "guide_auth_dialog_show", jSONObject2);
    }

    public static void sendGuideAuthOpenSettingEvent(int i, JSONObject jSONObject) {
        boolean z;
        int i2 = 1;
        if (jSONObject.optInt("show_unknown_source_on_startup") == 1) {
            z = true;
        } else {
            z = false;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            i2 = 2;
        }
        try {
            jSONObject2.put(Scene.SCENE_SERVICE, i2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AhUtilsImpl", "sendGuideAuthOpenSettingEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        DownloadComponentManager.getEventListener().onUnityEvent(i, "guide_auth_open_setting", jSONObject2);
    }

    public static AhAttempt checkJumpFileManagerConfig(JSONObject jSONObject, DownloadSetting downloadSetting) {
        AhAttempt ahAttempt = new AhAttempt();
        if (jSONObject == null) {
            return ahAttempt;
        }
        String strOptString = jSONObject.optString("type");
        ahAttempt.anti_plan_type = strOptString;
        if ("plan_b".equals(strOptString)) {
            ahAttempt.device_plans = "custom";
            if (DevicePlans.checkDevicePlanValid(DownloadComponentManager.getAppContext(), "custom", jSONObject, downloadSetting)) {
                ahAttempt.error_code = 0;
                return ahAttempt;
            }
            appendErrorCode(ahAttempt, 3);
        } else {
            String strOptString2 = jSONObject.optString("device_plans");
            ahAttempt.device_plans = strOptString2;
            if (!TextUtils.isEmpty(strOptString2)) {
                for (String str : strOptString2.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    if (DevicePlans.checkDevicePlanValid(DownloadComponentManager.getAppContext(), str, jSONObject, downloadSetting)) {
                        ahAttempt.error_code = 0;
                        return ahAttempt;
                    }
                    appendErrorCode(ahAttempt, 3);
                }
            }
        }
        return ahAttempt;
    }

    public static boolean enableJumpUnKnownSource(Context context, JSONObject jSONObject) {
        long jOptLong;
        if (context == null || jSONObject == null) {
            return false;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "sp_ah_config", 0);
        long j = sharedPreferences.getLong("last_jump_unknown_source_time", 0L);
        int i = sharedPreferences.getInt("jump_unknown_source_count", 0);
        if (jSONObject.optInt("jump_interval_by_seq") == 1) {
            jOptLong = new int[]{1, 1, 2, 3, 5, 8, 13, 21, 30}[i % 9] * 60 * 24;
        } else {
            jOptLong = jSONObject.optLong("jump_interval", 0L);
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() - j) / 60000;
        if (jOptLong <= 0 || jCurrentTimeMillis < jOptLong) {
            return false;
        }
        return true;
    }

    public static boolean tryStartActivity(Context context, Intent intent, boolean z) {
        return tryStartActivity(context, intent, z, true);
    }

    public static void sendGuideAuthResultEvent(int i, boolean z, boolean z2) throws JSONException {
        int i2;
        JSONObject jSONObject = new JSONObject();
        int i3 = 1;
        if (z) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        try {
            jSONObject.put(Scene.SCENE_SERVICE, i2);
            if (!z2) {
                i3 = 2;
            }
            jSONObject.put("result_code", i3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AhUtilsImpl", "sendGuideAuthResultEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        DownloadComponentManager.getEventListener().onUnityEvent(i, "guide_auth_result", jSONObject);
    }

    public static boolean createDescFile(File file, DownloadInfo downloadInfo, JSONObject jSONObject) {
        if (file == null) {
            return false;
        }
        String path = file.getPath();
        JSONObject jSONObjectOptJSONObject = DownloadSetting.obtain(downloadInfo.getId()).optJSONObject("download_dir");
        String strOptString = null;
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("ins_desc");
        }
        if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString)) {
            new StringBuilder();
            File file2 = new File(O.C(path, File.separator, strOptString));
            try {
                if (file2.createNewFile()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_deleteOnExit(file2);
                    return true;
                }
                return true;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.AhUtilsImpl", "createDescFile", "java/io/IOException", ProfileManager.VERSION);
                return false;
            }
        }
        return true;
    }

    public static boolean antiHijack(Context context, DownloadInfo downloadInfo, Intent intent, boolean z) {
        JSONArray jSONArrayOptJSONArray = DownloadSetting.obtain(downloadInfo.getId()).optJSONArray("ah_plans");
        if (jSONArrayOptJSONArray == null) {
            return false;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (AnUtils.checkAnConfig(jSONObjectOptJSONObject) && runAntiHijack(context, downloadInfo, intent, jSONObjectOptJSONObject, z)) {
                return true;
            }
        }
        return false;
    }

    public static AhAttempt checkMInstallConfig(JSONObject jSONObject, String str, Context context, DownloadSetting downloadSetting) {
        AhAttempt ahAttempt = new AhAttempt();
        if (jSONObject != null && RomUtils.isMiui()) {
            ahAttempt.anti_plan_type = jSONObject.optString("type");
            if (downloadSetting.optInt("bi", 0) == 1) {
                ahAttempt.error_code = 0;
                return ahAttempt;
            }
            if (isUnknownSourceEnabled(context)) {
                ahAttempt.error_code = 2;
                return ahAttempt;
            }
            if (AnUtils.queryPackageInfo(str) != null) {
                ahAttempt.error_code = 0;
                return ahAttempt;
            }
            ahAttempt.error_code = 9;
        }
        return ahAttempt;
    }

    public static boolean jumpCustomBrowserPage(Context context, DownloadInfo downloadInfo, JSONObject jSONObject, AhAttempt ahAttempt) {
        if (context != null && jSONObject != null) {
            String savePath = downloadInfo.getSavePath();
            if (TextUtils.isEmpty(savePath)) {
                return false;
            }
            ahAttempt.real_device_plan = "custom";
            AbsDevicePlan absDevicePlanCreateDevicePlan = DevicePlans.createDevicePlan(context, "custom", jSONObject, downloadInfo);
            if (absDevicePlanCreateDevicePlan != null && absDevicePlanCreateDevicePlan.isValid()) {
                Intent jumpIntent = absDevicePlanCreateDevicePlan.getJumpIntent();
                if (jumpIntent == null) {
                    return false;
                }
                if (createDescFile(new File(savePath), downloadInfo, jSONObject)) {
                    if (tryStartActivity(context, jumpIntent)) {
                        ahAttempt.error_code = 0;
                        return true;
                    }
                    ahAttempt.error_code = 1;
                    return false;
                }
                ahAttempt.error_code = 6;
                return false;
            }
            ahAttempt.error_code = 3;
        }
        return false;
    }

    public static boolean realJumpUnknownSource(Context context, Intent intent, int i, JSONObject jSONObject) {
        try {
            if (RomUtils.isMiui() && Build.VERSION.SDK_INT < 26 && !isXiaomiUnknownSourcesEnabled(context)) {
                M1UnknownSourcePlan m1UnknownSourcePlan = new M1UnknownSourcePlan(context);
                if (m1UnknownSourcePlan.isValid()) {
                    monitor(context, intent, i, jSONObject, new ConditionCheckCallable() { // from class: com.ss.android.socialbase.appdownloader.AhUtilsImpl.1
                        @Override // com.ss.android.socialbase.appdownloader.AhUtilsImpl.ConditionCheckCallable
                        public boolean isConditionFit(Context context2) {
                            return AhUtilsImpl.isXiaomiUnknownSourcesEnabled(context2);
                        }
                    });
                    return tryStartActivity(context, m1UnknownSourcePlan.getJumpIntent());
                }
            } else if (Build.VERSION.SDK_INT >= 26 && context.getApplicationInfo().targetSdkVersion >= 26 && !isAndroidOUnknownSourcesEnabled(context)) {
                AndroidUnknownSourcePlan androidUnknownSourcePlan = new AndroidUnknownSourcePlan(context);
                if (androidUnknownSourcePlan.isValid()) {
                    monitor(context, intent, i, jSONObject, new ConditionCheckCallable() { // from class: com.ss.android.socialbase.appdownloader.AhUtilsImpl.2
                        @Override // com.ss.android.socialbase.appdownloader.AhUtilsImpl.ConditionCheckCallable
                        public boolean isConditionFit(Context context2) {
                            return AhUtilsImpl.isAndroidOUnknownSourcesEnabled(context2);
                        }
                    });
                    return tryStartActivity(context, androidUnknownSourcePlan.getJumpIntent());
                }
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.AhUtilsImpl", "realJumpUnknownSource", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean tryStartActivity(Context context, Intent intent, boolean z, boolean z2) {
        if (context == null || intent == null) {
            return false;
        }
        if (AppInstallStatsReporter.isEnabled()) {
            AppInstallStatsReporter.report();
        }
        IDownloadAppInstallHandler appInstallHandler = AppDownloader.getInstance().getAppInstallHandler();
        if (z) {
            try {
                intent.putExtra("start_only_for_android", true);
                if (appInstallHandler != null && z2) {
                    appInstallHandler.startActivity(context, intent);
                    return true;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.AhUtilsImpl", "trstac", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
        intent.putExtra("start_only_for_android", true);
        if (appInstallHandler != null && z2) {
            appInstallHandler.startActivity(context, intent);
            return true;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public static boolean jumpFileManagerPage(Context context, DownloadInfo downloadInfo, JSONObject jSONObject, AhAttempt ahAttempt) {
        ?? r2 = 0;
        if (context == null || jSONObject == null) {
            return false;
        }
        String strOptString = jSONObject.optString("device_plans");
        ahAttempt.device_plans = strOptString;
        if (TextUtils.isEmpty(strOptString)) {
            return false;
        }
        String[] strArrSplit = strOptString.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        String savePath = downloadInfo.getSavePath();
        if (TextUtils.isEmpty(savePath)) {
            return false;
        }
        File file = new File(savePath);
        StringBuilder sb = new StringBuilder();
        int length = strArrSplit.length;
        int i = 0;
        while (i < length) {
            String str = strArrSplit[i];
            AbsDevicePlan absDevicePlanCreateDevicePlan = DevicePlans.createDevicePlan(context, str, jSONObject, downloadInfo);
            if (absDevicePlanCreateDevicePlan != null) {
                Intent jumpIntent = absDevicePlanCreateDevicePlan.getJumpIntent();
                if (jumpIntent != null) {
                    if (createDescFile(file, downloadInfo, jSONObject)) {
                        try {
                            tryStartActivity(context, jumpIntent, r2);
                            ahAttempt.real_device_plan = str;
                            ahAttempt.error_code = r2;
                            return true;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.AhUtilsImpl", "jumpFileManagerPage", "java/lang/Throwable", ProfileManager.VERSION);
                            sb.append(str);
                            sb.append(" startActivity failed : ");
                            sb.append(parseThrowable(th));
                            appendErrorCode(ahAttempt, 1);
                        }
                    } else {
                        appendErrorCode(ahAttempt, 6);
                        sb.append(str);
                        sb.append(" createDescFile failed! ");
                    }
                } else {
                    appendErrorCode(ahAttempt, 3);
                    sb.append(str);
                    sb.append(" resolveActivity failed! ");
                }
            }
            sb.append("  ");
            i++;
            r2 = 0;
        }
        ahAttempt.error_msg = sb.toString();
        return false;
    }

    public static void monitor(Context context, Intent intent, int i, JSONObject jSONObject, ConditionCheckCallable conditionCheckCallable) {
        if (sLastObserver != null) {
            AppStatusManager.getInstance().unregisterAppSwitchListener(sLastObserver);
            sLastObserver = null;
        }
        sLastObserver = new AppStatusObserver(context, intent, i, jSONObject, conditionCheckCallable);
        AppStatusManager.getInstance().registerAppSwitchListener(sLastObserver);
    }

    public static boolean tryBrowserInstaller(Context context, DownloadInfo downloadInfo, JSONObject jSONObject, AhAttempt ahAttempt, DownloadSetting downloadSetting) {
        String strOptString = jSONObject.optString("type");
        ahAttempt.anti_plan_type = strOptString;
        Intent jumpIntent = DevicePlans.createDevicePlan(context, "vbi", jSONObject, downloadInfo).getJumpIntent();
        StringBuilder sb = new StringBuilder();
        try {
            if (tryStartActivity(context, jumpIntent)) {
                ahAttempt.error_code = 0;
                return true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.AhUtilsImpl", "tryBrowserInstaller", "java/lang/Throwable", ProfileManager.VERSION);
            sb.append(strOptString);
            sb.append(" startActivity failed : ");
            sb.append(parseThrowable(th));
            appendErrorCode(ahAttempt, 1);
        }
        ahAttempt.error_msg = sb.toString();
        return true;
    }

    public static boolean tryShowUnknownSource(Context context, Intent intent, JSONObject jSONObject, int i, AhAttempt ahAttempt) {
        if (context == null || jSONObject == null || isUnknownSourceEnabled(context)) {
            return false;
        }
        if (jSONObject.optInt("show_unknown_source_dialog", 0) == 1) {
            try {
                if (tryStartActivity(context, JumpUnknownSourceActivity.getIntent(context, intent, jSONObject, i), false, false)) {
                    sendGuideAuthDialogShowEvent(i, jSONObject);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.AhUtilsImpl", "tryShowUnknownSource", "java/lang/Throwable", ProfileManager.VERSION);
                if (ahAttempt != null) {
                    ahAttempt.error_code = 1;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tryShowUnknownSourceDialog");
                    sb.append(parseThrowable(th));
                    ahAttempt.error_msg = StringBuilderCache.release(sb);
                    return false;
                }
                return false;
            }
        } else if (realJumpUnknownSource(context, intent, i, jSONObject)) {
            sendGuideAuthOpenSettingEvent(i, jSONObject);
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "sp_ah_config", 0);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        int i2 = (sharedPreferences.getInt("jump_unknown_source_count", 0) + 1) % 9;
        editorEdit.putLong("last_jump_unknown_source_time", System.currentTimeMillis());
        editorEdit.putInt("jump_unknown_source_count", i2).apply();
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018d A[PHI: r1 r7
      0x018d: PHI (r1v8 boolean) = (r1v6 boolean), (r1v9 boolean) binds: [B:40:0x00dd, B:79:0x018b] A[DONT_GENERATE, DONT_INLINE]
      0x018d: PHI (r7v4 com.ss.android.socialbase.appdownloader.AhAttempt) = (r7v0 com.ss.android.socialbase.appdownloader.AhAttempt), (r7v5 com.ss.android.socialbase.appdownloader.AhAttempt) binds: [B:40:0x00dd, B:79:0x018b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean runAntiHijack(android.content.Context r12, com.ss.android.socialbase.downloader.model.DownloadInfo r13, android.content.Intent r14, org.json.JSONObject r15, boolean r16) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.AhUtilsImpl.runAntiHijack(android.content.Context, com.ss.android.socialbase.downloader.model.DownloadInfo, android.content.Intent, org.json.JSONObject, boolean):boolean");
    }
}
