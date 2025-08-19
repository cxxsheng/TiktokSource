package com.ss.android.downloadlib.addownload;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.IHttpCallback;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.runtime.IAdUserInfoProvider;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.model.SharedPrefsManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class OrderDownloaderRetainHelper {
    public static final String TAG = "OrderDownloaderRetainHelper";
    public final int SIGN_SHOW_PUSH_WHEN_DOWNLOAD_FINISH;
    public final int SIGN_SHOW_PUSH_WHEN_REBOOT;
    public final ConcurrentHashMap<String, String> orderDownloadUnInstalledMessageModels;
    public final ConcurrentHashMap<String, String> orderDownloadUnInstalledPushedModels;

    public static class SingleTonHolder {
        public static OrderDownloaderRetainHelper INSTANCE = new OrderDownloaderRetainHelper();
    }

    public static OrderDownloaderRetainHelper getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public OrderDownloaderRetainHelper() {
        this.orderDownloadUnInstalledPushedModels = new ConcurrentHashMap<>();
        this.orderDownloadUnInstalledMessageModels = new ConcurrentHashMap<>();
        this.SIGN_SHOW_PUSH_WHEN_DOWNLOAD_FINISH = 0;
        this.SIGN_SHOW_PUSH_WHEN_REBOOT = 1;
    }

    public void recoverUnInstalledOrderDownloadMessageTimeStamp() {
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "recoverUnInstalledOrderDownloadMessageTimeStamp", "尝试在冷启的场景,展示预约下载挽留的站内信");
        DownloadComponentManager.getInstance().submitScheduledTask(new AnonymousClass3(), 60000L);
    }

    public void recoverUnInstalledOrderDownloadPushTimeStamp() {
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "recoverUnInstalledOrderDownloadPushTimeStamp", "尝试在冷启的场景，展示预约下载挽留push");
        final JSONObject jSONObject = new JSONObject();
        DownloadComponentManager.getInstance().submitDownloadRetainScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.OrderDownloaderRetainHelper.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                final JSONObject adSettingJson = DownloadSettingUtils.getAdSettingJson();
                if (adSettingJson != null && adSettingJson.optInt("order_download_push_retain_opt", 0) == 1) {
                    TTDownloaderLogger.INSTANCE.innerLogD(OrderDownloaderRetainHelper.TAG, "recoverUnInstalledOrderDownloadPushTimeStamp", "开启开关，尝试恢复数据");
                    DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.OrderDownloaderRetainHelper.2.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() throws JSONException {
                            boolean z;
                            SharedPreferences spByName = SharedPrefsManager.getSpByName("sp_order_download_retain", 0);
                            if (spByName != null) {
                                try {
                                    String string = spByName.getString("order_download_uninstalled_pushed_models_timestamp", "");
                                    jSONObject.putOpt("order_download_recover_push_record_string", string);
                                    TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                                    String str = OrderDownloaderRetainHelper.TAG;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("冷启恢复读sp得到的下载完成弹过push的infoIds字符串为: ");
                                    sb.append(string);
                                    tTDownloaderLogger.innerLogD(str, "recoverUnInstalledOrderDownloadPushTimeStamp", StringBuilderCache.release(sb));
                                    if (!TextUtils.isEmpty(string)) {
                                        JSONObject jSONObject2 = new JSONObject(string);
                                        Iterator<String> itKeys = jSONObject2.keys();
                                        while (itKeys.hasNext()) {
                                            String next = itKeys.next();
                                            if (!TextUtils.isEmpty(next)) {
                                                NativeDownloadModel nativeModelByInfoId = ModelManager.getInstance().getNativeModelByInfoId(Integer.parseInt(next));
                                                String strOptString = jSONObject2.optString(next, GeckoXAdapter.INVALID_BUCKET_ID);
                                                jSONObject.putOpt("order_download_first_push_record_timestamp", strOptString);
                                                jSONObject.putOpt("download_info_id", next);
                                                int iOptInt = adSettingJson.optInt("order_download_push_restart_recover_timestamp", 1);
                                                jSONObject.putOpt("order_download_push_restart_recover_timestamp", Integer.valueOf(iOptInt));
                                                if (!TextUtils.equals(strOptString, GeckoXAdapter.INVALID_BUCKET_ID)) {
                                                    TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
                                                    String str2 = OrderDownloaderRetainHelper.TAG;
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("解析出当前的infoid为:");
                                                    sb2.append(next);
                                                    sb2.append(" 对应的push时间戳为:");
                                                    sb2.append(strOptString);
                                                    tTDownloaderLogger2.innerLogD(str2, "recoverUnInstalledOrderDownloadPushTimeStamp", StringBuilderCache.release(sb2));
                                                    if (OrderDownloaderRetainHelper.this.tryShowUnInstalledOrderDownloadPush(Integer.parseInt(next), Long.parseLong(strOptString), iOptInt, jSONObject)) {
                                                        StringBuilder sb3 = StringBuilderCache.get();
                                                        sb3.append("正式执行删除操作的infoId为:");
                                                        sb3.append(next);
                                                        tTDownloaderLogger2.innerLogD(str2, "recoverUnInstalledOrderDownloadPushTimeStamp", StringBuilderCache.release(sb3));
                                                        jSONObject2.remove(next);
                                                        JSONObject jSONObject3 = jSONObject;
                                                        if (!jSONObject2.has(next)) {
                                                            z = true;
                                                        } else {
                                                            z = false;
                                                        }
                                                        jSONObject3.putOpt("order_download_remove_push_record_success", Boolean.valueOf(z));
                                                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                                        OrderDownloaderRetainHelper.this.sendOrderDownloadRetainPushUserEvent(0, jSONObject, nativeModelByInfoId);
                                                    } else {
                                                        AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                                                        OrderDownloaderRetainHelper.this.sendOrderDownloadRetainPushUserEvent(5, jSONObject, nativeModelByInfoId);
                                                    }
                                                }
                                            }
                                        }
                                        TTDownloaderLogger tTDownloaderLogger3 = TTDownloaderLogger.INSTANCE;
                                        String str3 = OrderDownloaderRetainHelper.TAG;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("冷启恢复逻辑完成后的预约下载models字符串为: ");
                                        sb4.append(jSONObject2);
                                        tTDownloaderLogger3.innerLogD(str3, "recoverUnInstalledOrderDownloadPushTimeStamp", StringBuilderCache.release(sb4));
                                        OrderDownloaderRetainHelper.this.recordUnInstalledOrderDownloadModels(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), "order_download_uninstalled_pushed_models_timestamp");
                                    }
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.OrderDownloaderRetainHelper$2$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                    TTDownloaderMonitor.inst().monitorException(false, e, "unInstalled order download push retain recover exception");
                                }
                            }
                        }
                    });
                } else {
                    OrderDownloaderRetainHelper.this.sendOrderDownloadRetainPushUserEvent(2, jSONObject, null);
                }
            }
        }, 25000L);
    }

    /* renamed from: com.ss.android.downloadlib.addownload.OrderDownloaderRetainHelper$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            final JSONObject jSONObjectOptJSONObject;
            if (DownloadSettingUtils.getAdSettingJson() != null && (jSONObjectOptJSONObject = GlobalInfo.getDownloadSettings().optJSONObject("ad")) != null && jSONObjectOptJSONObject.optInt("order_download_message_retain_opt", 0) == 1) {
                TTDownloaderLogger.INSTANCE.innerLogD(OrderDownloaderRetainHelper.TAG, "recoverUnInstalledOrderDownloadMessageTimeStamp", "开启开关,尝试展示站内信信息");
                DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.OrderDownloaderRetainHelper.3.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws NumberFormatException {
                        SharedPreferences spByName = SharedPrefsManager.getSpByName("sp_order_download_retain", 0);
                        if (spByName != null) {
                            try {
                                String string = spByName.getString("order_download_uninstalled_message_models_timestamp", "");
                                TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                                String str = OrderDownloaderRetainHelper.TAG;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("冷启恢复读sp得到的需要进行站内信检测的model信息为:");
                                sb.append(string);
                                tTDownloaderLogger.innerLogD(str, "recoverUnInstalledOrderDownloadMessageTimeStamp", StringBuilderCache.release(sb));
                                if (!TextUtils.isEmpty(string)) {
                                    JSONObject jSONObject = new JSONObject(string);
                                    Iterator<String> itKeys = jSONObject.keys();
                                    while (itKeys.hasNext()) {
                                        String next = itKeys.next();
                                        if (!TextUtils.isEmpty(next)) {
                                            final JSONObject jSONObject2 = new JSONObject();
                                            final int i = Integer.parseInt(next);
                                            final NativeDownloadModel nativeModelByInfoId = ModelManager.getInstance().getNativeModelByInfoId(i);
                                            ToolUtils.safePut(jSONObject2, "download_info_id", Integer.valueOf(i));
                                            if (nativeModelByInfoId != null) {
                                                TTDownloaderLogger tTDownloaderLogger2 = TTDownloaderLogger.INSTANCE;
                                                String str2 = OrderDownloaderRetainHelper.TAG;
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("当前的下载任务的taskkey为:");
                                                sb2.append(nativeModelByInfoId.getDownloadHandlerTaskKey());
                                                tTDownloaderLogger2.innerLogD(str2, "recoverUnInstalledOrderDownloadMessageTimeStamp", StringBuilderCache.release(sb2));
                                                long jOptLong = DownloadSettingUtils.getSetting(nativeModelByInfoId).optLong("order_download_message_retain_delay_time", 7200000L);
                                                ToolUtils.safePut(jSONObject2, "order_download_message_retain_delay_check_timestamp", Long.valueOf(jOptLong));
                                                ToolUtils.safePut(jSONObject2, "order_download_message_retain_check_start_timestamp", Long.valueOf(nativeModelByInfoId.getDownloadStartDate()));
                                                if (System.currentTimeMillis() - nativeModelByInfoId.getDownloadStartDate() < jOptLong) {
                                                    long downloadStartDate = (nativeModelByInfoId.getDownloadStartDate() + jOptLong) - System.currentTimeMillis();
                                                    tTDownloaderLogger2.innerLogD(str2, "recoverUnInstalledOrderDownloadMessageTimeStamp", "冷启后的时间未到达延时检测的阈值,设置剩下的时间进行延时检测");
                                                    ToolUtils.safePut(jSONObject2, "order_download_message_retain_check_scene", 2);
                                                    ToolUtils.safePut(jSONObject2, "order_download_message_retain_delay_check_timestamp_for_reboot", Long.valueOf(downloadStartDate));
                                                    OrderDownloaderRetainHelper.this.realShowOrderDownloadUnInstalledMessage(nativeModelByInfoId, i, downloadStartDate, jSONObject2);
                                                } else {
                                                    tTDownloaderLogger2.innerLogD(str2, "recoverUnInstalledOrderDownloadMessageTimeStamp", "冷启的时间超过了原有的延时检测时间间隔,检查是否在指定天数内");
                                                    ToolUtils.safePut(jSONObject2, "order_download_message_retain_check_scene", 3);
                                                    long j = Long.parseLong(jSONObject.optString(next, GeckoXAdapter.INVALID_BUCKET_ID));
                                                    if (System.currentTimeMillis() - j < jSONObjectOptJSONObject.optInt("order_download_message_retain_max_valid_days", 7) * 86400 * 1000) {
                                                        tTDownloaderLogger2.innerLogD(str2, "recoverUnInstalledOrderDownloadMessageTimeStamp", "在指定的天数内,可以展示站内信,访问站内信接口");
                                                        final int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - j) / 86400000);
                                                        if (OrderDownloaderRetainHelper.this.isUnInstalled(Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(i), nativeModelByInfoId.getModel())) {
                                                            OrderDownloaderRetainHelper.this.requestMessageService(nativeModelByInfoId, new IOrderDownloadMessageCallback() { // from class: com.ss.android.downloadlib.addownload.OrderDownloaderRetainHelper.3.1.1
                                                                @Override // com.ss.android.downloadlib.addownload.IOrderDownloadMessageCallback
                                                                public void onResult(boolean z) throws JSONException {
                                                                    if (z) {
                                                                        ToolUtils.safePut(jSONObject2, "order_download_message_retain_show_delay_days", Integer.valueOf(iCurrentTimeMillis));
                                                                        TTDownloaderLogger tTDownloaderLogger3 = TTDownloaderLogger.INSTANCE;
                                                                        String str3 = OrderDownloaderRetainHelper.TAG;
                                                                        StringBuilder sb3 = StringBuilderCache.get();
                                                                        sb3.append("冷启恢复场景,成功展示了站内信,距离开始下载过去了多少天");
                                                                        sb3.append(iCurrentTimeMillis);
                                                                        tTDownloaderLogger3.innerLogD(str3, "recoverUnInstalledOrderDownloadMessageTimeStamp", StringBuilderCache.release(sb3));
                                                                        OrderDownloaderRetainHelper.this.removeUnInstalledOrderDownloadMessageModel(i);
                                                                        nativeModelByInfoId.setUnInstalledOrderDownloadPushRetainTimeStamp(System.currentTimeMillis());
                                                                        SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeModelByInfoId);
                                                                        OrderDownloaderRetainHelper.this.sendOrderDownloadRetainMessageUserEvent(0, jSONObject2, nativeModelByInfoId);
                                                                        return;
                                                                    }
                                                                    TTDownloaderLogger.INSTANCE.innerLogD(OrderDownloaderRetainHelper.TAG, "recoverUnInstalledOrderDownloadMessageTimeStamp", "冷启恢复场景,访问站内信接口失败,暂时不删除记录,下次冷启再次检测");
                                                                    OrderDownloaderRetainHelper.this.sendOrderDownloadRetainMessageUserEvent(2, jSONObject2, nativeModelByInfoId);
                                                                }
                                                            });
                                                        } else {
                                                            tTDownloaderLogger2.innerLogD(str2, "realShowOrderDownloadUnInstalledMessage", "已完成安装, 无需展示站内信息");
                                                            OrderDownloaderRetainHelper.this.removeUnInstalledOrderDownloadMessageModel(i);
                                                            OrderDownloaderRetainHelper.this.sendOrderDownloadRetainMessageUserEvent(3, jSONObject2, nativeModelByInfoId);
                                                        }
                                                    } else {
                                                        tTDownloaderLogger2.innerLogD(str2, "recoverUnInstalledOrderDownloadMessageTimeStamp", "超过指定天数,不能展示站内信");
                                                        OrderDownloaderRetainHelper.this.removeUnInstalledOrderDownloadMessageModel(i);
                                                        OrderDownloaderRetainHelper.this.sendOrderDownloadRetainMessageUserEvent(4, jSONObject2, nativeModelByInfoId);
                                                    }
                                                }
                                            } else {
                                                TTDownloaderLogger.INSTANCE.innerLogD(OrderDownloaderRetainHelper.TAG, "recoverUnInstalledOrderDownloadMessageTimeStamp", "NativeDownloadModel为空,不执行相应的逻辑");
                                                OrderDownloaderRetainHelper.this.removeUnInstalledOrderDownloadMessageModel(i);
                                                OrderDownloaderRetainHelper.this.sendOrderDownloadRetainMessageUserEvent(1, jSONObject2, nativeModelByInfoId);
                                            }
                                        } else {
                                            TTDownloaderLogger.INSTANCE.innerLogD(OrderDownloaderRetainHelper.TAG, "recoverUnInstalledOrderDownloadMessageTimeStamp", "遍历得到了空的DownloadInfo的id, 不符合预期");
                                        }
                                    }
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.OrderDownloaderRetainHelper$3$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                TTDownloaderMonitor.inst().monitorException(false, e, "unInstalled order download message retain recover exception");
                            }
                        }
                    }
                });
            }
        }

        public AnonymousClass3() {
        }
    }

    private void saveUnInstalledOrderDownloadMessageModel(int i) {
        if (!this.orderDownloadUnInstalledMessageModels.containsKey(String.valueOf(i))) {
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str = TAG;
            tTDownloaderLogger.innerLogD(str, "saveUnInstalledOrderDownloadMessageModel", "正式执行添加操作");
            this.orderDownloadUnInstalledMessageModels.put(String.valueOf(i), String.valueOf(ToolUtils.getTodayMillis()));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(this.orderDownloadUnInstalledMessageModels));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("添加后的整体记录信息为:");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            tTDownloaderLogger.innerLogD(str, "saveUnInstalledOrderDownloadMessageModel", StringBuilderCache.release(sb));
            recordUnInstalledOrderDownloadModels(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "order_download_uninstalled_message_models_timestamp");
        }
    }

    public void removeUnInstalledOrderDownloadMessageModel(int i) {
        if (!this.orderDownloadUnInstalledMessageModels.isEmpty() && this.orderDownloadUnInstalledMessageModels.containsKey(String.valueOf(i))) {
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str = TAG;
            tTDownloaderLogger.innerLogD(str, "removeUnInstalledOrderDownloadMessageModel", "执行删除操作");
            this.orderDownloadUnInstalledMessageModels.remove(String.valueOf(i));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(this.orderDownloadUnInstalledMessageModels));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("完成删除操作后的整体记录为:");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            tTDownloaderLogger.innerLogD(str, "removeUnInstalledOrderDownloadMessageModel", StringBuilderCache.release(sb));
            recordUnInstalledOrderDownloadModels(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "order_download_uninstalled_message_models_timestamp");
        }
    }

    public boolean isUnInstalled(DownloadInfo downloadInfo, DownloadModel downloadModel) {
        if (downloadInfo != null && downloadModel != null) {
            return !ToolUtils.isInstalledApp(downloadModel);
        }
        return false;
    }

    public void recordUnInstalledOrderDownloadModels(final String str, final String str2) {
        DownloadComponentManager.getInstance().submitIOTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.OrderDownloaderRetainHelper.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences spByName = SharedPrefsManager.getSpByName("sp_order_download_retain", 0);
                if (spByName != null) {
                    SharedPreferences.Editor editorEdit = spByName.edit();
                    editorEdit.putString(str2, str);
                    editorEdit.apply();
                }
            }
        });
    }

    public void saveUnInstalledOrderDownloadPushedModel(int i, JSONObject jSONObject) throws JSONException {
        if (!this.orderDownloadUnInstalledPushedModels.containsKey(String.valueOf(i))) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "saveUnInstalledOrderDownloadPushedModel", "执行添加记录的操作");
            this.orderDownloadUnInstalledPushedModels.put(String.valueOf(i), String.valueOf(ToolUtils.getTodayMillis()));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(this.orderDownloadUnInstalledPushedModels));
            ToolUtils.safePut(jSONObject, "order_download_push_record_string", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            recordUnInstalledOrderDownloadModels(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "order_download_uninstalled_pushed_models_timestamp");
        }
    }

    public void requestMessageService(NativeDownloadModel nativeDownloadModel, final IOrderDownloadMessageCallback iOrderDownloadMessageCallback) throws JSONException {
        IAdUserInfoProvider iAdUserInfoProvider = (IAdUserInfoProvider) DownloadAdRuntimeProvider.getInnerService(IAdUserInfoProvider.class);
        if (GlobalInfo.getDownloadNetworkFactory() == null) {
            TTDownloaderMonitor.inst().monitorDataError("getDownloadNetworkFactory == NULL");
            return;
        }
        if (iAdUserInfoProvider != null && iAdUserInfoProvider.getAppUserInfo() != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("check_id", iAdUserInfoProvider.getAppUserInfo().getUserId());
                jSONObject.put("order_id", nativeDownloadModel.getOrderId());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.OrderDownloaderRetainHelper", "requestMessageService", "org/json/JSONException", ProfileManager.VERSION);
                TTDownloaderMonitor.inst().monitorDataError("json数据处理错误");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.OrderDownloaderRetainHelper.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    OrderDownloaderRetainHelper.this.postOrderDownloadMessageRetainData("https://apps.bytesfield.com/booking/notify", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(), iOrderDownloadMessageCallback);
                }
            });
            return;
        }
        TTDownloaderMonitor.inst().monitorDataError("getUserInfoListener == NULL");
    }

    public void showOrderDownloadUnInstalledMessage(NativeDownloadModel nativeDownloadModel, int i) {
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        tTDownloaderLogger.innerLogD(str, "showOrderDownloadUnInstalledMessage", "进入预约下载广告展示站内信的场景");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前下载任务的taskKey为");
        sb.append(nativeDownloadModel.getDownloadHandlerTaskKey());
        tTDownloaderLogger.innerLogD(str, "showOrderDownloadUnInstalledMessage", StringBuilderCache.release(sb));
        if (nativeDownloadModel.isCheckingOrderMessageRetain()) {
            tTDownloaderLogger.innerLogD(str, "showOrderDownloadUnInstalledMessage", "正在进行预约下载站内信挽留的检测,不重复检测");
            return;
        }
        if (nativeDownloadModel.getUnInstalledOrderDownloadMessageRetainTimeStamp() > 0) {
            tTDownloaderLogger.innerLogD(str, "showOrderDownloadUnInstalledMessage", "有展示站内信的时间戳,代表已展示站内信,不再检测");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        long jOptLong = DownloadSettingUtils.getSetting(nativeDownloadModel).optLong("order_download_message_retain_delay_time", 7200000L);
        ToolUtils.safePut(jSONObject, "download_info_id", Integer.valueOf(i));
        ToolUtils.safePut(jSONObject, "order_download_message_retain_delay_check_timestamp", Long.valueOf(jOptLong));
        ToolUtils.safePut(jSONObject, "order_download_message_retain_check_start_timestamp", Long.valueOf(nativeDownloadModel.getDownloadStartDate()));
        AdEventHandler.getInstance().sendUserEvent("bdal_try_show_order_download_message", jSONObject, nativeDownloadModel);
        nativeDownloadModel.setCheckingOrderMessageRetain(true);
        saveUnInstalledOrderDownloadMessageModel(i);
        ToolUtils.safePut(jSONObject, "order_download_message_retain_check_scene", 1);
        realShowOrderDownloadUnInstalledMessage(nativeDownloadModel, i, jOptLong, jSONObject);
    }

    public void showOrderDownloadUnInstalledPush(final NativeDownloadModel nativeDownloadModel, final DownloadInfo downloadInfo) throws JSONException {
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        tTDownloaderLogger.innerLogD(str, "pushOrderDownloadUnInstalledMsg", "进入预约下载的弹窗push场景");
        final JSONObject jSONObject = new JSONObject();
        if (nativeDownloadModel != null && downloadInfo != null) {
            ToolUtils.safePut(jSONObject, "download_info_id", Integer.valueOf(downloadInfo.getId()));
            if (DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("order_download_push_retain_opt", 0) == 0) {
                sendOrderDownloadRetainPushUserEvent(2, jSONObject, nativeDownloadModel);
                return;
            }
            long jOptLong = DownloadSettingUtils.getSetting(nativeDownloadModel).optLong("order_download_push_retain_delay_time", 1000L);
            ToolUtils.safePut(jSONObject, "order_download_push_show_delay_time", Long.valueOf(jOptLong));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("设置的弹push时间为: ");
            sb.append(jOptLong);
            tTDownloaderLogger.innerLogD(str, "pushOrderDownloadUnInstalledMsg", StringBuilderCache.release(sb));
            if (nativeDownloadModel.getUnInstalledOrderDownloadPushRetainTimeStamp() == ToolUtils.getTodayMillis()) {
                tTDownloaderLogger.innerLogD(str, "pushOrderDownloadUnInstalledMsg", "当天已针对预约下载任务弹过push了，不能再弹了");
                sendOrderDownloadRetainPushUserEvent(3, jSONObject, nativeDownloadModel);
                return;
            } else {
                DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.OrderDownloaderRetainHelper.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        if (GlobalInfo.getDownloadPushFactory() == null) {
                            OrderDownloaderRetainHelper.this.sendOrderDownloadRetainPushUserEvent(4, jSONObject, nativeDownloadModel);
                            return;
                        }
                        if (OrderDownloaderRetainHelper.this.isUnInstalled(downloadInfo, nativeDownloadModel.getModel())) {
                            TTDownloaderLogger.INSTANCE.innerLogD(OrderDownloaderRetainHelper.TAG, "pushOrderDownloadUnInstalledMsg", "当前预约下载任务处于下载未安装状态");
                            GlobalInfo.getDownloadPushFactory().pushOrderDownloadRetainMessage(nativeDownloadModel.getModel(), 5);
                            ToolUtils.safePut(jSONObject, "order_download_push_show_timestamp", Long.valueOf(System.currentTimeMillis()));
                            ToolUtils.safePut(jSONObject, "order_download_push_show_scene", 0);
                            OrderDownloaderRetainHelper.this.saveUnInstalledOrderDownloadPushedModel(downloadInfo.getId(), jSONObject);
                            OrderDownloaderRetainHelper.this.sendOrderDownloadRetainPushUserEvent(0, jSONObject, nativeDownloadModel);
                        }
                    }
                }, jOptLong);
                return;
            }
        }
        sendOrderDownloadRetainPushUserEvent(1, jSONObject, nativeDownloadModel);
    }

    public void postOrderDownloadMessageRetainData(String str, byte[] bArr, final IOrderDownloadMessageCallback iOrderDownloadMessageCallback) {
        GlobalInfo.getDownloadNetworkFactory().postBody(str, bArr, "application/json; charset=utf-8", 0, new IHttpCallback() { // from class: com.ss.android.downloadlib.addownload.OrderDownloaderRetainHelper.7
            @Override // com.ss.android.download.api.config.IHttpCallback
            public void onError(Throwable th) {
                TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                String str2 = OrderDownloaderRetainHelper.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("访问失败,失败信息为:");
                sb.append(th.getMessage());
                tTDownloaderLogger.innerLogD(str2, "postOrderDownloadMessageRetainData", StringBuilderCache.release(sb));
                iOrderDownloadMessageCallback.onResult(false);
            }

            @Override // com.ss.android.download.api.config.IHttpCallback
            public void onResponse(String str2) {
                boolean z;
                TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                String str3 = OrderDownloaderRetainHelper.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("访问站内信接口返回的数据为:");
                sb.append(str2);
                tTDownloaderLogger.innerLogD(str3, "postOrderDownloadMessageRetainData", StringBuilderCache.release(sb));
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        int iOptInt = new JSONObject(str2).optInt("code", 0);
                        IOrderDownloadMessageCallback iOrderDownloadMessageCallback2 = iOrderDownloadMessageCallback;
                        if (iOptInt == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        iOrderDownloadMessageCallback2.onResult(z);
                        return;
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.OrderDownloaderRetainHelper$7", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                        TTDownloaderMonitor.inst().monitorDataError("站内信服务接口返回的数据结构异常,无法解析");
                        iOrderDownloadMessageCallback.onResult(false);
                        return;
                    }
                }
                iOrderDownloadMessageCallback.onResult(false);
            }
        });
    }

    public void sendOrderDownloadRetainMessageUserEvent(int i, JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) throws JSONException {
        try {
            jSONObject.putOpt("order_download_message_retain_result_code", Integer.valueOf(i));
            jSONObject.putOpt("today_mills", Long.valueOf(ToolUtils.getTodayMillis()));
            AdEventHandler.getInstance().sendUserEvent("bdal_order_download_message_retain_result", jSONObject, nativeDownloadModel);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.OrderDownloaderRetainHelper", "sendOrderDownloadRetainMessageUserEvent", "org/json/JSONException", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(false, e, "order download message retain jsonobject exception");
        }
    }

    public void sendOrderDownloadRetainPushUserEvent(int i, JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) throws JSONException {
        try {
            jSONObject.putOpt("order_download_push_result_code", Integer.valueOf(i));
            jSONObject.putOpt("today_mills", Long.valueOf(ToolUtils.getTodayMillis()));
            AdEventHandler.getInstance().sendUserEvent("bdal_order_download_push_retain_result", jSONObject, nativeDownloadModel);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.OrderDownloaderRetainHelper", "sendOrderDownloadRetainPushUserEvent", "org/json/JSONException", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(false, e, "order download push retain jsonobject exception");
        }
    }

    public void realShowOrderDownloadUnInstalledMessage(final NativeDownloadModel nativeDownloadModel, final int i, long j, final JSONObject jSONObject) {
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前检测站内信的延时时间为:");
        sb.append(j);
        tTDownloaderLogger.innerLogD(str, "realShowOrderDownloadUnInstalledMessage", StringBuilderCache.release(sb));
        final DownloadInfo downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(i);
        DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.OrderDownloaderRetainHelper.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                nativeDownloadModel.setCheckingOrderMessageRetain(false);
                if (OrderDownloaderRetainHelper.this.isUnInstalled(downloadInfo, nativeDownloadModel.getModel())) {
                    OrderDownloaderRetainHelper.this.requestMessageService(nativeDownloadModel, new IOrderDownloadMessageCallback() { // from class: com.ss.android.downloadlib.addownload.OrderDownloaderRetainHelper.4.1
                        @Override // com.ss.android.downloadlib.addownload.IOrderDownloadMessageCallback
                        public void onResult(boolean z) throws JSONException {
                            if (z) {
                                TTDownloaderLogger.INSTANCE.innerLogD(OrderDownloaderRetainHelper.TAG, "realShowOrderDownloadUnInstalledMessage", "延时检测成功展示了站内信");
                                AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                OrderDownloaderRetainHelper.this.removeUnInstalledOrderDownloadMessageModel(i);
                                nativeDownloadModel.setUnInstalledOrderDownloadMessageRetainTimeStamp(System.currentTimeMillis());
                                SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeDownloadModel);
                                AnonymousClass4 anonymousClass42 = AnonymousClass4.this;
                                OrderDownloaderRetainHelper.this.sendOrderDownloadRetainMessageUserEvent(0, jSONObject, nativeDownloadModel);
                                return;
                            }
                            TTDownloaderLogger.INSTANCE.innerLogD(OrderDownloaderRetainHelper.TAG, "realShowOrderDownloadUnInstalledMessage", "延时检测场景站内信接口访问失败,暂时不删除记录,下次冷启依然可以检测");
                            AnonymousClass4 anonymousClass43 = AnonymousClass4.this;
                            OrderDownloaderRetainHelper.this.sendOrderDownloadRetainPushUserEvent(2, jSONObject, nativeDownloadModel);
                        }
                    });
                    return;
                }
                TTDownloaderLogger.INSTANCE.innerLogD(OrderDownloaderRetainHelper.TAG, "realShowOrderDownloadUnInstalledMessage", "已完成安装, 无需展示站内信息");
                OrderDownloaderRetainHelper.this.removeUnInstalledOrderDownloadMessageModel(i);
                OrderDownloaderRetainHelper.this.sendOrderDownloadRetainMessageUserEvent(3, jSONObject, nativeDownloadModel);
            }
        }, j);
    }

    public boolean tryShowUnInstalledOrderDownloadPush(int i, long j, int i2, JSONObject jSONObject) throws JSONException {
        DownloadInfo downloadInfo;
        NativeDownloadModel nativeModelByInfo;
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前检测的infoId为:");
        sb.append(i);
        tTDownloaderLogger.innerLogD(str, "tryShowUnInstalledOrderDownloadPush", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("时间间隔为:");
        sb2.append(jCurrentTimeMillis);
        tTDownloaderLogger.innerLogD(str, "tryShowUnInstalledOrderDownloadPush", StringBuilderCache.release(sb2));
        long j2 = i2 * 86400 * 1000;
        long j3 = (i2 + 1) * 86400 * 1000;
        ToolUtils.safePut(jSONObject, "order_download_push_restart_diff_time", Long.valueOf(jCurrentTimeMillis));
        ToolUtils.safePut(jSONObject, "order_download_push_restart_diff_max_check_value", Long.valueOf(j3));
        ToolUtils.safePut(jSONObject, "order_download_push_restart_diff_min_check_value", Long.valueOf(j2));
        ToolUtils.safePut(jSONObject, "order_download_push_show_scene", 1);
        if (jCurrentTimeMillis > j2 && jCurrentTimeMillis < j3 && (downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(i)) != null && (nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo)) != null && isUnInstalled(downloadInfo, nativeModelByInfo.getModel())) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("校验成功，准备弹冷启的push且当前包名为:");
            sb3.append(nativeModelByInfo.getPackageName());
            tTDownloaderLogger.innerLogD(str, "tryShowUnInstalledOrderDownloadPush", StringBuilderCache.release(sb3));
            GlobalInfo.getDownloadPushFactory().pushOrderDownloadRetainMessage(nativeModelByInfo.getModel(), 5);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("准备进行删除的infoId为:");
            sb4.append(i);
            tTDownloaderLogger.innerLogD(str, "tryShowUnInstalledOrderDownloadPush", StringBuilderCache.release(sb4));
            return true;
        }
        return false;
    }
}
