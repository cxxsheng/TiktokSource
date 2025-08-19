package com.ss.android.downloadlib.addownload;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.download.api.config.DownloadPushFactory;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListenerForInstall;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.DownloadDispatcher;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.model.SharedPrefsManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class MarketDownloadRetainHelper {
    public static volatile boolean spInit;
    public static volatile long unInstalledMarketDownloadId;
    public static final MarketDownloadRetainHelper INSTANCE = new MarketDownloadRetainHelper();
    public static final ConcurrentHashMap<String, String> unInstalledMarketDownloadModels = new ConcurrentHashMap<>();

    public final boolean getSpInit() {
        return spInit;
    }

    public final void clearMarketDownloadRecordPerDay() {
        DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.MarketDownloadRetainHelper.clearMarketDownloadRecordPerDay.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SharedPreferences spByName = SharedPrefsManager.getSpByName("sp_market_install_retain", 0);
                Intrinsics.checkExpressionValueIsNotNull(spByName, "SharedPrefsManager.getSp…IN, Context.MODE_PRIVATE)");
                SharedPreferences.Editor editorEdit = spByName.edit();
                editorEdit.remove("filed_market_uninstalled_download_id");
                editorEdit.remove("field_market_uninstalled_download_reboot_show_push_timestamp");
                editorEdit.remove("field_market_uninstalled_download_normal_show_push_timestamp");
                editorEdit.apply();
            }
        });
    }

    public final void recoverMarketDownloadRecordForReboot() {
        DownloadComponentManager.getInstance().submitDownloadRetainScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.MarketDownloadRetainHelper.recoverMarketDownloadRecordForReboot.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final JSONObject adSettingJson = DownloadSettingUtils.getAdSettingJson();
                if (adSettingJson != null && adSettingJson.optInt("enable_market_download_push_retain_opt", 0) == 1 && adSettingJson.optInt("enable_market_download_push_retain_opt_for_reboot", 0) == 1) {
                    DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.MarketDownloadRetainHelper.recoverMarketDownloadRecordForReboot.1.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            NativeDownloadModel nativeDownloadModel;
                            SharedPreferences spByName = SharedPrefsManager.getSpByName("sp_market_install_retain", 0);
                            Intrinsics.checkExpressionValueIsNotNull(spByName, "SharedPrefsManager.getSp…ATE\n                    )");
                            final long jOptLong = adSettingJson.optLong("market_download_push_retain_delay_check_timestamp_for_reboot", 180000L);
                            int iOptInt = adSettingJson.optInt("market_download_push_retain_strategy");
                            if (iOptInt != 1) {
                                if (iOptInt != 2) {
                                    return;
                                }
                                long todayMillis = ToolUtils.getTodayMillis();
                                NativeDownloadModel nativeDownloadModel2 = null;
                                String string = spByName.getString("field_market_uninstalled_download_models_timestamp", null);
                                if (string != null) {
                                    TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("冷启后恢复，读sp得到的未下载完成models字符串为:");
                                    sb.append(string);
                                    tTDownloaderLogger.innerLogD("MarketDownloadRetainHelper", "recoverMarketDownloadRecordForReboot", StringBuilderCache.release(sb));
                                    if (!TextUtils.isEmpty(string)) {
                                        JSONObject jSONObject = new JSONObject(string);
                                        Iterator<String> itKeys = jSONObject.keys();
                                        Intrinsics.checkExpressionValueIsNotNull(itKeys, "keys()");
                                        long j = 0;
                                        while (itKeys.hasNext()) {
                                            String modelId = itKeys.next();
                                            long jOptLong2 = jSONObject.optLong(modelId, -1L);
                                            if (jOptLong2 != -1) {
                                                MarketDownloadRetainHelper marketDownloadRetainHelper = MarketDownloadRetainHelper.INSTANCE;
                                                Intrinsics.checkExpressionValueIsNotNull(modelId, "modelId");
                                                if (marketDownloadRetainHelper.checkTimeStampEnableForRetain(jOptLong2, todayMillis, Long.parseLong(modelId)) && (nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(Long.parseLong(modelId))) != null) {
                                                    if (nativeDownloadModel.getShowMarketDownloadPushTimestamp() != todayMillis && jOptLong2 > j) {
                                                        j = jOptLong2;
                                                    }
                                                    nativeDownloadModel2 = nativeDownloadModel;
                                                }
                                            }
                                        }
                                        if (nativeDownloadModel2 != null) {
                                            TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("需要在冷启阶段进行检测的任务为:");
                                            sb2.append(nativeDownloadModel2.getPackageName());
                                            tTDownloaderLogger2.innerLogD("MarketDownloadRetainHelper", "recoverMarketDownloadRecordForReboot", StringBuilderCache.release(sb2));
                                            JSONObject jSONObject2 = new JSONObject();
                                            jSONObject2.putOpt("market_uninstall_push_retain_source", 2);
                                            jSONObject2.putOpt("market_uninstall_push_retain_strategy", 2);
                                            MarketDownloadRetainHelper.INSTANCE.delayNotifyMarketInstallPerTask(nativeDownloadModel2, jOptLong, jSONObject2);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            MarketDownloadRetainHelper marketDownloadRetainHelper2 = MarketDownloadRetainHelper.INSTANCE;
                            final NativeDownloadModel latestMarketUnInstallModel = marketDownloadRetainHelper2.getLatestMarketUnInstallModel();
                            if (latestMarketUnInstallModel != null) {
                                final JSONObject jSONObject3 = new JSONObject();
                                marketDownloadRetainHelper2.recoverMarketInstallRetainRecord(latestMarketUnInstallModel, new IMarketInstallRetainOptCallback() { // from class: com.ss.android.downloadlib.addownload.MarketDownloadRetainHelper.recoverMarketDownloadRecordForReboot.1.1.1
                                    @Override // com.ss.android.downloadlib.addownload.IMarketInstallRetainOptCallback
                                    public void getMarketInstallRetainRecord() throws JSONException {
                                        TTDownloaderLogger.INSTANCE.innerLogD("MarketDownloadRetainHelper", "delayNotifyMarketInstallPerDay", "冷启兜底场景数据恢复完成，进入延时检测逻辑");
                                        ToolUtils.safePut(jSONObject3, "market_uninstall_push_retain_strategy", 1);
                                        ToolUtils.safePut(jSONObject3, "market_uninstall_push_retain_source", 2);
                                        AdEventHandler.getInstance().sendUserEvent("bdal_try_show_market_download_push_retain", jSONObject3, latestMarketUnInstallModel);
                                        MarketDownloadRetainHelper.INSTANCE.realShowRetainPushPerDay(jOptLong, latestMarketUnInstallModel, jSONObject3, Boolean.TRUE);
                                    }
                                }, adSettingJson, true);
                            }
                        }
                    });
                }
            }
        }, 50000L);
    }

    public final NativeDownloadModel getLatestMarketUnInstallModel() {
        long todayMillis = ToolUtils.getTodayMillis();
        ModelManager modelManager = ModelManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(modelManager, "ModelManager.getInstance()");
        NativeDownloadModel nativeDownloadModel = null;
        for (NativeDownloadModel nativeDownloadModel2 : modelManager.getAllNativeModels().values()) {
            if (nativeDownloadModel2 != null && nativeDownloadModel2.getFirstMarketOpenSuccessTimestamp() <= todayMillis) {
                todayMillis = nativeDownloadModel2.getFirstMarketOpenSuccessTimestamp();
                nativeDownloadModel = nativeDownloadModel2;
            }
        }
        return nativeDownloadModel;
    }

    public final String generateMarketUnInstalledModelListString() throws NumberFormatException {
        StringBuilder sb = new StringBuilder();
        ConcurrentHashMap<String, String> concurrentHashMap = unInstalledMarketDownloadModels;
        if (concurrentHashMap.isEmpty()) {
            return null;
        }
        for (String str : concurrentHashMap.keySet()) {
            if (!TextUtils.isEmpty(str)) {
                ModelManager modelManager = ModelManager.getInstance();
                Long lValueOf = Long.valueOf(str);
                Intrinsics.checkExpressionValueIsNotNull(lValueOf, "java.lang.Long.valueOf(modelId)");
                NativeDownloadModel nativeDownloadModel = modelManager.getNativeDownloadModel(lValueOf.longValue());
                if (nativeDownloadModel != null) {
                    sb.append(nativeDownloadModel.getPackageName());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        if (sb.length() <= 0) {
            return null;
        }
        return sb.substring(0, sb.length() - 1);
    }

    public final void setSpInit(boolean z) {
        spInit = z;
    }

    private final void realRecordMarketDownloadRecordPerRecord(final String str) {
        DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.MarketDownloadRetainHelper.realRecordMarketDownloadRecordPerRecord.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SharedPreferences spByName = SharedPrefsManager.getSpByName("sp_market_install_retain", 0);
                if (spByName != null) {
                    SharedPreferences.Editor editorEdit = spByName.edit();
                    editorEdit.putString("field_market_uninstalled_download_models_timestamp", str);
                    editorEdit.apply();
                }
            }
        });
    }

    public final void delayNotifyMarketInstall(AdDownloadModel adDownloadModel) {
        JSONObject taskSettingJson;
        NativeDownloadModel nativeDownloadModel;
        if (adDownloadModel != null && (taskSettingJson = DownloadSettingUtils.getTaskSettingJson(adDownloadModel)) != null) {
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("获取到的广告settings为:");
            sb.append(taskSettingJson);
            tTDownloaderLogger.innerLogD("MarketDownloadRetainHelper", "delayNotifyMarketInstall", StringBuilderCache.release(sb));
            if (taskSettingJson.optInt("enable_market_download_push_retain_opt", 0) != 0 && (nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(adDownloadModel.getId())) != null) {
                if (nativeDownloadModel.isCheckingMarketDownloadPushRetain()) {
                    tTDownloaderLogger.innerLogD("MarketDownloadRetainHelper", "delayNotifyMarketInstall", "正在执行商店场景push挽留检测,不再次执行检测逻辑");
                    return;
                }
                long jOptLong = taskSettingJson.optLong("market_download_push_retain_delay_check_timestamp", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
                int iOptInt = taskSettingJson.optInt("market_download_push_retain_strategy");
                if (iOptInt != 1) {
                    if (iOptInt != 2) {
                        tTDownloaderLogger.innerLogD("MarketDownloadRetainHelper", "delayNotifyMarketInstall", "策略读取错误,不执行后续逻辑");
                        return;
                    } else {
                        tTDownloaderLogger.innerLogD("MarketDownloadRetainHelper", "delayNotifyMarketInstall", "执行下载任务级别的挽留策略");
                        delayNotifyMarketInstallPerTask(nativeDownloadModel, jOptLong, new JSONObject().putOpt("market_uninstall_push_retain_source", 1));
                        return;
                    }
                }
                tTDownloaderLogger.innerLogD("MarketDownloadRetainHelper", "delayNotifyMarketInstall", "执行天级别的挽留策略,每天在正常途径展示1次，冷启兜底展示一次，总共算两次");
                delayNotifyMarketInstallPerDay(nativeDownloadModel, taskSettingJson, jOptLong);
            }
        }
    }

    public final void saveMarketDownloadRecordPerDay(final long j, final boolean z) {
        DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.MarketDownloadRetainHelper.saveMarketDownloadRecordPerDay.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SharedPreferences spByName = SharedPrefsManager.getSpByName("sp_market_install_retain", 0);
                Intrinsics.checkExpressionValueIsNotNull(spByName, "SharedPrefsManager.getSp…IN, Context.MODE_PRIVATE)");
                SharedPreferences.Editor editorEdit = spByName.edit();
                editorEdit.putString("filed_market_uninstalled_download_id", String.valueOf(j));
                if (z) {
                    editorEdit.putString("field_market_uninstalled_download_reboot_show_push_timestamp", String.valueOf(ToolUtils.getTodayMillis()));
                } else {
                    editorEdit.putString("field_market_uninstalled_download_normal_show_push_timestamp", String.valueOf(ToolUtils.getTodayMillis()));
                }
                editorEdit.apply();
            }
        });
    }

    public final void recordMarketDownloadRecordPerRecord(long j, int i) {
        ConcurrentHashMap<String, String> concurrentHashMap = unInstalledMarketDownloadModels;
        if (!concurrentHashMap.containsKey(String.valueOf(j))) {
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            tTDownloaderLogger.innerLogD("MarketDownloadRetainHelper", "saveMarketDownloadRecordPerRecord", "执行添加操作");
            if (i == 1) {
                concurrentHashMap.put(String.valueOf(j), String.valueOf(System.currentTimeMillis()));
            } else if (i == 2) {
                concurrentHashMap.remove(String.valueOf(j));
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(concurrentHashMap));
            Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject(\n            …\n            ).toString()");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("进行添加未安装完成商店直投任务后的整体记录为:");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            tTDownloaderLogger.innerLogD("MarketDownloadRetainHelper", "saveMarketDownloadRecordPerRecord", StringBuilderCache.release(sb));
            realRecordMarketDownloadRecordPerRecord(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }

    public final boolean checkTimeStampEnableForRetain(long j, long j2, long j3) {
        if (j > j2 || j2 - j <= 604800000) {
            return true;
        }
        recordMarketDownloadRecordPerRecord(j3, 2);
        return false;
    }

    private final void delayNotifyMarketInstallPerDay(final NativeDownloadModel nativeDownloadModel, JSONObject jSONObject, final long j) throws JSONException {
        final JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("market_uninstall_push_retain_strategy", 1);
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("正式执行天级别的挽留策略检查,延时检测时间为:");
        sb.append(j);
        tTDownloaderLogger.innerLogD("MarketDownloadRetainHelper", "delayNotifyMarketInstallPerDay", StringBuilderCache.release(sb));
        if (unInstalledMarketDownloadId != 0) {
            tTDownloaderLogger.innerLogD("MarketDownloadRetainHelper", "delayNotifyMarketInstallPerDay", "当天已展示过挽留push，不再展示");
        } else {
            nativeDownloadModel.setCheckingMarketDownloadPushRetain(true);
            recoverMarketInstallRetainRecord(nativeDownloadModel, new IMarketInstallRetainOptCallback() { // from class: com.ss.android.downloadlib.addownload.MarketDownloadRetainHelper.delayNotifyMarketInstallPerDay.1
                @Override // com.ss.android.downloadlib.addownload.IMarketInstallRetainOptCallback
                public void getMarketInstallRetainRecord() throws JSONException {
                    TTDownloaderLogger.INSTANCE.innerLogD("MarketDownloadRetainHelper", "delayNotifyMarketInstallPerDay", "常规场景数据恢复完成，进入延时检测逻辑");
                    ToolUtils.safePut(jSONObject2, "market_uninstall_push_retain_source", 1);
                    AdEventHandler.getInstance().sendUserEvent("bdal_try_show_market_download_push_retain", jSONObject2, nativeDownloadModel);
                    MarketDownloadRetainHelper.INSTANCE.realShowRetainPushPerDay(j, nativeDownloadModel, jSONObject2, Boolean.FALSE);
                }
            }, jSONObject, false);
        }
    }

    public final void delayNotifyMarketInstallPerTask(final NativeDownloadModel nativeDownloadModel, long j, final JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            jSONObject.putOpt("market_uninstall_push_retain_strategy", 2);
        } else {
            new JSONObject();
        }
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("正式执行下载任务级别的挽留策略检查,延时检测时间为:");
        sb.append(j);
        tTDownloaderLogger.innerLogD("MarketDownloadRetainHelper", "delayNotifyMarketInstallPerDay", StringBuilderCache.release(sb));
        if (nativeDownloadModel.getShowMarketDownloadPushTimestamp() == ToolUtils.getTodayMillis()) {
            tTDownloaderLogger.innerLogD("MarketDownloadRetainHelper", "delayNotifyMarketInstallPerTask", "当前任务在当天已经发过商店挽留push了，不再进行检测");
            return;
        }
        nativeDownloadModel.setCheckingMarketDownloadPushRetain(true);
        recordMarketDownloadRecordPerRecord(nativeDownloadModel.getId(), 1);
        AdEventHandler.getInstance().sendUserEvent("bdal_try_show_market_download_push_retain", jSONObject, nativeDownloadModel);
        DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.MarketDownloadRetainHelper.delayNotifyMarketInstallPerTask.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                nativeDownloadModel.setCheckingMarketDownloadPushRetain(false);
                nativeDownloadModel.setShowMarketDownloadPushTimestamp(ToolUtils.getTodayMillis());
                if (GlobalInfo.getDownloadPushFactory() == null) {
                    TTDownloaderLogger.INSTANCE.innerLogD("MarketDownloadRetainHelper", "delayNotifyMarketInstallPerTask", "未注入能力,不展示商店挽留push");
                    return;
                }
                if (!ToolUtils.isInstalledApp(nativeDownloadModel) && GlobalInfo.getDownloadPushFactory().pushMarketDownloadRetainMessage(nativeDownloadModel.getModel())) {
                    TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
                    tTDownloaderLogger2.innerLogD("MarketDownloadRetainHelper", "delayNotifyMarketInstallPerTask", "展示下载任务级别的商店直投挽留push");
                    if (TextUtils.isEmpty(nativeDownloadModel.getAppIcon())) {
                        tTDownloaderLogger2.innerLogD("MarketDownloadRetainHelper", "delayNotifyMarketInstallPerTask", "model内传入的appIcon为空");
                    }
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 != null) {
                        jSONObject2.putOpt("market_uninstall_push_retain_result", 1);
                    }
                    JSONObject jSONObject3 = jSONObject;
                    if (jSONObject3 != null) {
                        jSONObject3.putOpt("market_uninstalled_model_list_string", MarketDownloadRetainHelper.INSTANCE.generateMarketUnInstalledModelListString());
                    }
                    JSONObject jSONObject4 = jSONObject;
                    if (jSONObject4 != null) {
                        jSONObject4.putOpt("show_market_uninstalled_retain_push_timestamp", Long.valueOf(System.currentTimeMillis()));
                    }
                    SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeDownloadModel);
                } else {
                    TTDownloaderLogger.INSTANCE.innerLogD("MarketDownloadRetainHelper", "delayNotifyMarketInstallPerTask", "下载任务级别检测，到达检测时间时, 已完成安装");
                    JSONObject jSONObject5 = jSONObject;
                    if (jSONObject5 != null) {
                        jSONObject5.putOpt("market_uninstall_push_retain_result", 2);
                    }
                }
                AdEventHandler.getInstance().sendUserEvent("bdal_market_download_push_retain_result", jSONObject, nativeDownloadModel);
            }
        }, j);
    }

    public final void realShowRetainPushPerDay(long j, final NativeDownloadModel nativeDownloadModel, final JSONObject jSONObject, final Boolean bool) {
        if (unInstalledMarketDownloadId != 0) {
            TTDownloaderLogger.INSTANCE.innerLogD("MarketDownloadRetainHelper", "delayNotifyMarketInstallPerDay", "经过检测发现当天已经展示过push了，不再展示");
        } else {
            DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.MarketDownloadRetainHelper.realShowRetainPushPerDay.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    boolean zBooleanValue;
                    if (GlobalInfo.getDownloadPushFactory() == null) {
                        TTDownloaderLogger.INSTANCE.innerLogD("MarketDownloadRetainHelper", "delayNotifyMarketInstallPerDay", "未注入能力,不展示商店挽留push");
                        return;
                    }
                    DownloadPushFactory downloadPushFactory = GlobalInfo.getDownloadPushFactory();
                    if (!ToolUtils.isInstalledApp(nativeDownloadModel) && downloadPushFactory != null) {
                        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                            TTDownloaderLogger.INSTANCE.innerLogD("MarketDownloadRetainHelper", "realShowRetainPushPerDay", "冷启场景可能没有对任务进行bind,需要先进行bind");
                            DownloadDispatcher downloadDispatcher = DownloadDispatcher.getInstance();
                            Intrinsics.checkExpressionValueIsNotNull(downloadDispatcher, "DownloadDispatcher.getInstance()");
                            downloadDispatcher.getMainHandler().post(new Runnable() { // from class: com.ss.android.downloadlib.addownload.MarketDownloadRetainHelper.realShowRetainPushPerDay.1.1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    TTDownloader.inst(GlobalInfo.getContext()).bind(1, (DownloadStatusChangeListenerForInstall) null, (DownloadModel) nativeDownloadModel.getModel());
                                }
                            });
                        }
                        if (downloadPushFactory.pushMarketDownloadRetainMessage(nativeDownloadModel.getModel())) {
                            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                            tTDownloaderLogger.innerLogD("MarketDownloadRetainHelper", "delayNotifyMarketInstallPerTask", "展示天级别的商店直投挽留push");
                            if (TextUtils.isEmpty(nativeDownloadModel.getAppIcon())) {
                                tTDownloaderLogger.innerLogD("MarketDownloadRetainHelper", "delayNotifyMarketInstallPerDay", "model内传入的appIcon为空");
                            }
                            MarketDownloadRetainHelper marketDownloadRetainHelper = MarketDownloadRetainHelper.INSTANCE;
                            MarketDownloadRetainHelper.unInstalledMarketDownloadId = nativeDownloadModel.getId();
                            long id = nativeDownloadModel.getId();
                            Boolean bool2 = bool;
                            if (bool2 != null) {
                                zBooleanValue = bool2.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            marketDownloadRetainHelper.saveMarketDownloadRecordPerDay(id, zBooleanValue);
                            jSONObject.putOpt("market_uninstall_push_retain_result", 1);
                        }
                    } else {
                        jSONObject.putOpt("market_uninstall_push_retain_result", 2);
                    }
                    nativeDownloadModel.setCheckingMarketDownloadPushRetain(false);
                    AdEventHandler.getInstance().sendUserEvent("bdal_market_download_push_retain_result", jSONObject, nativeDownloadModel);
                }
            }, j);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void recoverMarketInstallRetainRecord(final com.ss.android.downloadad.api.model.NativeDownloadModel r3, final com.ss.android.downloadlib.addownload.IMarketInstallRetainOptCallback r4, org.json.JSONObject r5, final boolean r6) {
        /*
            r2 = this;
            if (r4 == 0) goto L29
            boolean r0 = com.ss.android.downloadlib.addownload.MarketDownloadRetainHelper.spInit
            if (r0 == 0) goto La
            r4.getMarketInstallRetainRecord()
            return
        La:
            if (r5 != 0) goto L14
            org.json.JSONObject r0 = com.ss.android.downloadlib.utils.DownloadSettingUtils.getAdSettingJson()
            if (r0 == 0) goto L29
            if (r5 == 0) goto L1d
        L14:
            java.lang.String r1 = "enable_market_download_push_retain_opt"
            r0 = 0
            int r0 = r5.optInt(r1, r0)
            if (r0 == 0) goto L29
        L1d:
            com.ss.android.downloadlib.DownloadComponentManager r1 = com.ss.android.downloadlib.DownloadComponentManager.getInstance()
            com.ss.android.downloadlib.addownload.MarketDownloadRetainHelper$recoverMarketInstallRetainRecord$1 r0 = new com.ss.android.downloadlib.addownload.MarketDownloadRetainHelper$recoverMarketInstallRetainRecord$1
            r0.<init>()
            r1.submitIOTask(r0)
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.addownload.MarketDownloadRetainHelper.recoverMarketInstallRetainRecord(com.ss.android.downloadad.api.model.NativeDownloadModel, com.ss.android.downloadlib.addownload.IMarketInstallRetainOptCallback, org.json.JSONObject, boolean):void");
    }
}
