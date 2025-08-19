package com.bytedance.news.common.settings;

import X.C205017154a;
import X.C205018154b;
import X.C433790Gsw;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.news.common.settings.SettingsUpdateListener;
import com.bytedance.news.common.settings.api.Response;
import com.bytedance.news.common.settings.api.SettingsData;
import com.bytedance.news.common.settings.api.annotation.ILocalSettings;
import com.bytedance.news.common.settings.api.annotation.ISettings;
import com.bytedance.news.common.settings.api.cache.CtxInfoManager;
import com.bytedance.news.common.settings.api.model.SettingsByteSyncModel;
import com.bytedance.news.common.settings.api.model.SettingsRequestModel;
import com.bytedance.news.common.settings.api.request.RequestV3Service;
import com.bytedance.news.common.settings.internal.GlobalConfig;
import com.bytedance.news.common.settings.internal.LocalCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class IndividualManager {
    public final ConcurrentHashMap<SettingsUpdateListener, Boolean> LISTENERS;
    public final Handler MAIN_HANDLER;
    public final C205018154b mLocalSettingsCache;
    public final C205017154a mSettingsCache;
    public volatile SettingsConfig mSettingsConfig;
    public String mSettingsId;
    public volatile boolean sIsUpdating;
    public long sLastTryUpdateTime;
    public long sLastUpdateTime;
    public volatile LazyConfig sLazyConfig;
    public SettingsByteSyncModel settingsByteSyncModel;
    public static final ConcurrentMap<String, IndividualManager> MANAGER_CACHE = new ConcurrentHashMap();
    public static ConcurrentHashMap<String, Long> requestTimeMap = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<String, Boolean> firstRequestServerMap = new ConcurrentHashMap<>();

    private void checkConfig() {
        if (this.sLazyConfig != null) {
            synchronized (this) {
                if (this.sLazyConfig != null) {
                    SettingsConfig settingsConfigCreate = this.sLazyConfig.create();
                    settingsConfigCreate.setId(this.mSettingsId);
                    GlobalConfig.init(settingsConfigCreate.getContext());
                    this.mSettingsConfig = settingsConfigCreate;
                }
                this.sLazyConfig = null;
            }
        }
        if (this.mSettingsConfig != null) {
        } else {
            throw new IllegalStateException("IndividualManager尚未被配置");
        }
    }

    public void init(LazyConfig lazyConfig) {
        this.sLazyConfig = lazyConfig;
    }

    public void unregisterListener(SettingsUpdateListener settingsUpdateListener) {
        this.LISTENERS.remove(settingsUpdateListener);
    }

    public boolean setSettingsByteSyncModel(SettingsByteSyncModel settingsByteSyncModel) {
        if (settingsByteSyncModel.timeStamp < Math.max(requestTimeMap.get(this.mSettingsId).longValue(), SettingsManager.requestTime)) {
            return false;
        }
        this.settingsByteSyncModel = settingsByteSyncModel;
        return true;
    }

    public void updateSettings(final boolean z) {
        checkConfig();
        if (this.sIsUpdating) {
            return;
        }
        this.mSettingsConfig.getExecutor().execute(new Runnable() { // from class: X.154k
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.doUpdateSettings(z);
            }
        });
    }

    public IndividualManager(String str) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "IndividualManager_<init>_MAIN_HANDLER");
        this.MAIN_HANDLER = transmitHandler;
        this.LISTENERS = new ConcurrentHashMap<>();
        this.mSettingsCache = new C205017154a();
        this.mLocalSettingsCache = new C205018154b();
        this.settingsByteSyncModel = null;
        this.sLastUpdateTime = 0L;
        this.sLastTryUpdateTime = 0L;
        this.sIsUpdating = false;
        this.mSettingsId = str;
        firstRequestServerMap.put(str, Boolean.TRUE);
    }

    public static IndividualManager obtainManager(String str) {
        IndividualManager individualManager;
        if (!TextUtils.isEmpty(str)) {
            ConcurrentMap<String, IndividualManager> concurrentMap = MANAGER_CACHE;
            IndividualManager individualManager2 = concurrentMap.get(str);
            if (individualManager2 == null) {
                synchronized (IndividualManager.class) {
                    individualManager = concurrentMap.get(str);
                    if (individualManager == null) {
                        individualManager = new IndividualManager(str);
                        concurrentMap.putIfAbsent(str, individualManager);
                    }
                }
                return individualManager;
            }
            return individualManager2;
        }
        throw new IllegalArgumentException("settingsId不能为空");
    }

    private void onUpdateSettings(final SettingsData settingsData) {
        for (final Map.Entry<SettingsUpdateListener, Boolean> entry : this.LISTENERS.entrySet()) {
            if (entry != null) {
                if (entry.getValue().booleanValue()) {
                    this.MAIN_HANDLER.post(new Runnable() { // from class: X.154h
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((SettingsUpdateListener) entry.getKey()).onSettingsUpdate(settingsData);
                        }
                    });
                } else {
                    entry.getKey().onSettingsUpdate(settingsData);
                }
            }
        }
    }

    public <T> T obtain(Class<T> cls) {
        checkConfig();
        if (ISettings.class.isAssignableFrom(cls)) {
            return (T) this.mSettingsCache.LIZJ(cls, this.mSettingsConfig, this.mSettingsId);
        }
        if (ILocalSettings.class.isAssignableFrom(cls)) {
            return (T) this.mLocalSettingsCache.LIZIZ(cls, this.mSettingsConfig, this.mSettingsId);
        }
        throw new IllegalArgumentException("tClass必须是ISettings或ILocalSettings的子类");
    }

    private void notifySettingsUpdate(Response response) {
        SettingsData settingsData = response.settingsData;
        if (settingsData != null) {
            this.mSettingsCache.LIZLLL(settingsData, this.mSettingsConfig, firstRequestServerMap.get(this.mSettingsId).booleanValue());
        }
        CtxInfoManager.getInstance(GlobalConfig.getContext()).updateSdkCtxInfo(this.mSettingsId, response.ctxInfos);
        CtxInfoManager.getInstance(GlobalConfig.getContext()).updateSdkSettingsTime(this.mSettingsId, response.settingsTime);
        SettingsData localSettingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData(this.mSettingsConfig.getId());
        if (localSettingsData != null) {
            onUpdateSettings(localSettingsData);
        }
    }

    public void updateSettingKey(JSONObject jSONObject) throws JSONException {
        SettingsData localSettingsData = LocalCache.getInstance(GlobalConfig.getContext()).getLocalSettingsData(this.mSettingsConfig.getId());
        if (localSettingsData != null) {
            JSONObject appSettings = localSettingsData.getAppSettings();
            if (appSettings != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (appSettings.has(next)) {
                        try {
                            appSettings.put(next, jSONObject.opt(next));
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.news.com.set1.IndividualManager", "updateSettingKey", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            }
            this.mSettingsCache.LIZLLL(localSettingsData, this.mSettingsConfig, false);
            onUpdateSettings(localSettingsData);
        }
    }

    public void doUpdateSettings(boolean z) {
        Response responseRequest;
        boolean zIsMainProcess = this.mSettingsConfig.isMainProcess();
        this.mSettingsConfig.getSettingsLogService();
        StringBuilder sb = new StringBuilder();
        this.mSettingsConfig.getRequestParamsModel();
        SettingsRequestModel settingsRequestModel = null;
        if (this.settingsByteSyncModel != null) {
            sb.append("&pull_task_data=");
            sb.append(this.settingsByteSyncModel.taskData);
            sb.append("&pull_task_ids=");
            sb.append(this.settingsByteSyncModel.taskId);
            this.settingsByteSyncModel = null;
        } else {
            String sdkCtxInfo = CtxInfoManager.getInstance(GlobalConfig.getContext()).getSdkCtxInfo(this.mSettingsId);
            if (!TextUtils.isEmpty(sdkCtxInfo)) {
                sb.append("&ctx_infos=");
                sb.append(sdkCtxInfo);
            }
        }
        String string = sb.toString();
        if (zIsMainProcess) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z || (jCurrentTimeMillis - this.sLastUpdateTime > this.mSettingsConfig.getUpdateInterval() && C433790Gsw.LIZ(this.mSettingsConfig.getContext()) && jCurrentTimeMillis - this.sLastTryUpdateTime > this.mSettingsConfig.getRetryInterval())) {
                boolean z2 = true;
                this.sIsUpdating = true;
                this.sLastTryUpdateTime = jCurrentTimeMillis;
                if (!TextUtils.isEmpty(string)) {
                    settingsRequestModel = new SettingsRequestModel();
                    settingsRequestModel.urlParams = string;
                    if (string.contains("pull_task_data")) {
                        settingsRequestModel.isReturnCtxInfo = false;
                    } else {
                        settingsRequestModel.isReturnCtxInfo = true;
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                RequestV3Service requestV3Service = this.mSettingsConfig.getRequestV3Service();
                if (z2) {
                    if (requestV3Service != null) {
                        responseRequest = requestV3Service.requestV3(settingsRequestModel);
                    }
                    requestTimeMap.put(this.mSettingsId, Long.valueOf(System.currentTimeMillis()));
                    firstRequestServerMap.put(this.mSettingsId, Boolean.FALSE);
                    this.sIsUpdating = false;
                }
                if (requestV3Service != null) {
                    responseRequest = requestV3Service.requestV3(settingsRequestModel);
                } else {
                    responseRequest = this.mSettingsConfig.getRequestService().request();
                }
                if (responseRequest != null && responseRequest.success) {
                    notifySettingsUpdate(responseRequest);
                    this.sLastUpdateTime = jCurrentTimeMillis;
                }
                requestTimeMap.put(this.mSettingsId, Long.valueOf(System.currentTimeMillis()));
                firstRequestServerMap.put(this.mSettingsId, Boolean.FALSE);
                this.sIsUpdating = false;
            }
        }
    }

    public void registerListener(SettingsUpdateListener settingsUpdateListener, boolean z) {
        this.LISTENERS.put(settingsUpdateListener, Boolean.valueOf(z));
    }
}
