package com.ss.android.downloadlib.addownload.model;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.download.api.settings.TTDownloadSettingsAdapter;
import com.ss.android.download.api.settings.TTDownloadSettingsModel;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ModelManager {
    public final ConcurrentHashMap<Long, DownloadController> controllers;
    public final ConcurrentHashMap<Long, DownloadEventConfig> eventConfigs;
    public volatile boolean init;
    public final ConcurrentHashMap<Long, DownloadModel> models;
    public final ConcurrentHashMap<Long, NativeDownloadModel> nativeModels;

    public static class SingleTonHolder {
        public static final ModelManager INSTANCE = new ModelManager();
    }

    public static ModelManager getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public ConcurrentHashMap<Long, NativeDownloadModel> getAllNativeModels() {
        return this.nativeModels;
    }

    public void init() {
        DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.model.ModelManager.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (!ModelManager.this.init) {
                    synchronized (ModelManager.class) {
                        if (!ModelManager.this.init) {
                            ModelManager.this.nativeModels.putAll(SharedPrefsManager.getInstance().getAllNativeDownloadModels());
                            ModelManager.this.init = true;
                        }
                    }
                }
            }
        }, true);
    }

    public ModelManager() {
        this.models = new ConcurrentHashMap<>();
        this.eventConfigs = new ConcurrentHashMap<>();
        this.controllers = new ConcurrentHashMap<>();
        this.nativeModels = new ConcurrentHashMap<>();
    }

    public DownloadController getDownloadController(long j) {
        return this.controllers.get(Long.valueOf(j));
    }

    public DownloadEventConfig getDownloadEventConfig(long j) {
        return this.eventConfigs.get(Long.valueOf(j));
    }

    public DownloadModel getDownloadModel(long j) {
        return this.models.get(Long.valueOf(j));
    }

    public NativeDownloadModel getNativeDownloadModelForAppLink(long j) {
        return this.nativeModels.get(Long.valueOf(j));
    }

    public synchronized void putNativeModel(NativeDownloadModel nativeDownloadModel) {
        if (nativeDownloadModel == null) {
            return;
        }
        this.nativeModels.put(Long.valueOf(nativeDownloadModel.getId()), nativeDownloadModel);
        SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeDownloadModel);
    }

    public void removeMemoryCaches(long j) {
        this.models.remove(Long.valueOf(j));
        this.eventConfigs.remove(Long.valueOf(j));
        this.controllers.remove(Long.valueOf(j));
    }

    public synchronized void removeNativeModel(NativeDownloadModel nativeDownloadModel) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(nativeDownloadModel);
        removeNativeModels(arrayList);
    }

    public DownloadModel getDownloadModel(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (DownloadModel downloadModel : this.models.values()) {
            if (downloadModel != null && str.equals(downloadModel.getPackageName())) {
                return downloadModel;
            }
        }
        return null;
    }

    public NativeDownloadModel getNativeModelByInfoId(int i) {
        for (NativeDownloadModel nativeDownloadModel : this.nativeModels.values()) {
            if (nativeDownloadModel != null && nativeDownloadModel.getDownloadId() == i) {
                return nativeDownloadModel;
            }
        }
        return null;
    }

    public NativeDownloadModel getNativeModelByPkg(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (NativeDownloadModel nativeDownloadModel : this.nativeModels.values()) {
            if (nativeDownloadModel != null && str.equals(nativeDownloadModel.getPackageName())) {
                return nativeDownloadModel;
            }
        }
        return null;
    }

    public NativeDownloadModel getNativeModelByTaskKey(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (NativeDownloadModel nativeDownloadModel : this.nativeModels.values()) {
            if (nativeDownloadModel != null && str.equals(nativeDownloadModel.getDownloadHandlerTaskKey())) {
                return nativeDownloadModel;
            }
        }
        return null;
    }

    public NativeDownloadModel getNativeModelByUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (NativeDownloadModel nativeDownloadModel : this.nativeModels.values()) {
            if (nativeDownloadModel != null && str.equals(nativeDownloadModel.getDownloadUrl())) {
                return nativeDownloadModel;
            }
        }
        return null;
    }

    public synchronized void removeNativeModels(List<NativeDownloadModel> list) {
        SharedPrefsManager.getInstance().removeNativeDownloadModels(SharedPrefsManager.getNativeModelIds(list));
        Iterator<NativeDownloadModel> it = list.iterator();
        while (it.hasNext()) {
            this.nativeModels.remove(Long.valueOf(it.next().getId()));
        }
    }

    public synchronized void removeNativeModelsById(List<Long> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<Long> it = list.iterator();
        while (it.hasNext()) {
            long jLongValue = it.next().longValue();
            arrayList.add(String.valueOf(jLongValue));
            this.nativeModels.remove(Long.valueOf(jLongValue));
        }
        SharedPrefsManager.getInstance().removeNativeDownloadModels(arrayList);
    }

    public NativeDownloadModel getNativeDownloadModel(long j) {
        NativeDownloadModel nativeDownloadModel = this.nativeModels.get(Long.valueOf(j));
        AdDownloadModel adDownloadModel = (AdDownloadModel) getDownloadModel(j);
        if (adDownloadModel == null) {
            return null;
        }
        AdDownloadEventConfig adDownloadEventConfigBuild = (AdDownloadEventConfig) getDownloadEventConfig(j);
        boolean z = true;
        if (adDownloadEventConfigBuild == null) {
            AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
            builder.setDefaultEventConfigSign(true);
            adDownloadEventConfigBuild = builder.build();
        }
        AdDownloadController adDownloadControllerBuild = (AdDownloadController) getDownloadController(j);
        if (adDownloadControllerBuild == null) {
            AdDownloadController.Builder builder2 = new AdDownloadController.Builder();
            builder2.setDefaultControllerSign(true);
            adDownloadControllerBuild = builder2.build();
        }
        if (nativeDownloadModel == null) {
            return new NativeDownloadModel(adDownloadModel, adDownloadEventConfigBuild, adDownloadControllerBuild);
        }
        nativeDownloadModel.updateDownloadModel(adDownloadModel);
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("enable_controller_event_config_update_opt", 1) != 1) {
            z = false;
        }
        if (!adDownloadControllerBuild.defaultControllerSign() && z) {
            nativeDownloadModel.updateDownloadController(adDownloadControllerBuild);
        }
        if (adDownloadEventConfigBuild.defaultEventConfigSign() || !z) {
            return nativeDownloadModel;
        }
        nativeDownloadModel.updateDownloadEventConfig(adDownloadEventConfigBuild);
        return nativeDownloadModel;
    }

    public void mergeDownloadList(List<DownloadInfo> list) {
        NativeDownloadModel nativeDownloadModelTransferDownloadInfoIntoNativeDownloadModel;
        ArrayList arrayList = new ArrayList();
        Iterator<NativeDownloadModel> it = this.nativeModels.values().iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(it.next().getId()));
        }
        for (DownloadInfo downloadInfo : list) {
            if (DownloadStatus.isDownloadOver(downloadInfo.getStatus()) && (nativeDownloadModelTransferDownloadInfoIntoNativeDownloadModel = ToolUtils.transferDownloadInfoIntoNativeDownloadModel(downloadInfo)) != null && arrayList.contains(Long.valueOf(nativeDownloadModelTransferDownloadInfoIntoNativeDownloadModel.getId()))) {
                putNativeModel(nativeDownloadModelTransferDownloadInfoIntoNativeDownloadModel);
            }
        }
    }

    public NativeDownloadModel getNativeModelByInfo(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return null;
        }
        for (NativeDownloadModel nativeDownloadModel : this.nativeModels.values()) {
            if (nativeDownloadModel != null && nativeDownloadModel.getDownloadId() == downloadInfo.getId()) {
                return nativeDownloadModel;
            }
        }
        if (!TextUtils.isEmpty(downloadInfo.getExtra())) {
            try {
                long jOptLong = ToolUtils.optLong(new JSONObject(downloadInfo.getExtra()), MiPushMessage.KEY_EXTRA);
                if (jOptLong != 0) {
                    for (NativeDownloadModel nativeDownloadModel2 : this.nativeModels.values()) {
                        if (nativeDownloadModel2 != null && nativeDownloadModel2.getId() == jOptLong) {
                            return nativeDownloadModel2;
                        }
                    }
                    TTDownloaderMonitor.inst().monitorDataError("getNativeModelByInfo");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.mo.ModelManager", "getNativeModelByInfo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        for (NativeDownloadModel nativeDownloadModel3 : this.nativeModels.values()) {
            if (nativeDownloadModel3 != null && TextUtils.equals(nativeDownloadModel3.getDownloadUrl(), downloadInfo.getUrl())) {
                return nativeDownloadModel3;
            }
        }
        return null;
    }

    public void addDownloadController(long j, DownloadController downloadController) {
        if (downloadController != null) {
            this.controllers.put(Long.valueOf(j), downloadController);
        }
    }

    public void addDownloadEventConfig(long j, DownloadEventConfig downloadEventConfig) {
        if (downloadEventConfig != null) {
            TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
            if (tTDownloadSettingsModel != null && tTDownloadSettingsModel.getFixWebTrackPoint() == 1) {
                if ((downloadEventConfig instanceof AdDownloadEventConfig) && ((AdDownloadEventConfig) downloadEventConfig).defaultEventConfigSign()) {
                    return;
                }
                this.eventConfigs.put(Long.valueOf(j), downloadEventConfig);
                return;
            }
            this.eventConfigs.put(Long.valueOf(j), downloadEventConfig);
        }
    }

    public void correctModelsPkgName(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            for (DownloadModel downloadModel : this.models.values()) {
                if ((downloadModel instanceof AdDownloadModel) && TextUtils.equals(downloadModel.getDownloadUrl(), str)) {
                    ((AdDownloadModel) downloadModel).setPackageName(str2);
                }
            }
        }
    }

    public static DeepLink mergeDeepLinkFieldsWhenEmpty(DownloadModel downloadModel, DownloadModel downloadModel2) {
        DeepLink deepLink = downloadModel2.getDeepLink();
        DeepLink deepLink2 = downloadModel.getDeepLink();
        if (deepLink == null) {
            return deepLink2;
        }
        if (deepLink2 != null) {
            if (TextUtils.isEmpty(deepLink.getOpenUrl())) {
                deepLink.setOpenUrl(deepLink2.getOpenUrl());
            }
            if (TextUtils.isEmpty(deepLink.getWebUrl())) {
                deepLink.setWebUrl(deepLink2.getWebUrl());
            }
            if (TextUtils.isEmpty(deepLink.getPackageName())) {
                deepLink.setPackageName(deepLink2.getPackageName());
                return deepLink;
            }
        }
        return deepLink;
    }

    public void addDownloadModel(DownloadModel downloadModel, int i) {
        if (downloadModel == null) {
            return;
        }
        DownloadModel downloadModel2 = this.models.get(Long.valueOf(downloadModel.getId()));
        if (downloadModel2 != null) {
            ConcurrentHashMap<Long, DownloadModel> concurrentHashMap = this.models;
            Long lValueOf = Long.valueOf(downloadModel.getId());
            generateDownloadModel(downloadModel2, downloadModel, i);
            concurrentHashMap.put(lValueOf, downloadModel);
            return;
        }
        this.models.put(Long.valueOf(downloadModel.getId()), downloadModel);
        if (downloadModel.getDeepLink() == null) {
            return;
        }
        downloadModel.getDeepLink().setId(downloadModel.getId());
        downloadModel.getDeepLink().setPackageName(downloadModel.getPackageName());
    }

    public Map<Long, NativeDownloadModel> correctNativeModelsPkgName(String str, String str2) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            for (NativeDownloadModel nativeDownloadModel : this.nativeModels.values()) {
                if (nativeDownloadModel != null && TextUtils.equals(nativeDownloadModel.getDownloadUrl(), str)) {
                    nativeDownloadModel.getModel().setPackageName(str2);
                    map.put(Long.valueOf(nativeDownloadModel.getId()), nativeDownloadModel);
                }
            }
        }
        return map;
    }

    public DownloadModel getDownloadModel(String str, boolean z) {
        if (!TextUtils.isEmpty(str) && z) {
            for (DownloadModel downloadModel : this.models.values()) {
                if (downloadModel != null && str.equals(downloadModel.getDownloadUrl())) {
                    return downloadModel;
                }
            }
        }
        return null;
    }

    public static DownloadModel generateDownloadModel(DownloadModel downloadModel, DownloadModel downloadModel2, int i) {
        String packageName;
        String logExtra;
        String filePath;
        String name;
        String appIcon;
        String complianceData;
        int callScene;
        if (downloadModel != null && (downloadModel2 instanceof AdDownloadModel)) {
            AdDownloadModel adDownloadModel = (AdDownloadModel) downloadModel2;
            try {
                if (TextUtils.isEmpty(downloadModel2.getPackageName())) {
                    packageName = downloadModel.getPackageName();
                } else {
                    packageName = downloadModel2.getPackageName();
                }
                adDownloadModel.setPackageName(packageName);
                if (TextUtils.isEmpty(downloadModel2.getLogExtra())) {
                    logExtra = downloadModel.getLogExtra();
                } else {
                    logExtra = downloadModel2.getLogExtra();
                }
                adDownloadModel.setLogExtra(logExtra);
                if (TextUtils.isEmpty(downloadModel2.getFilePath())) {
                    filePath = downloadModel.getFilePath();
                } else {
                    filePath = downloadModel2.getFilePath();
                }
                adDownloadModel.setFilePath(filePath);
                if (DownloadInsideHelper.isGameUnionLive(downloadModel) && (downloadModel2.getCallScene() == 9 || downloadModel2.getCallScene() == 10)) {
                    adDownloadModel.setExtra(ToolUtils.mergeJson(downloadModel.getExtra(), downloadModel2.getExtra()));
                }
                if (downloadModel.getCallScene() != 9 && downloadModel.getCallScene() != 10) {
                    if (downloadModel2.getCallScene() == 0) {
                        callScene = downloadModel.getCallScene();
                    } else {
                        callScene = downloadModel2.getCallScene();
                    }
                    adDownloadModel.setCallScene(callScene);
                }
                if (TextUtils.isEmpty(downloadModel2.getName())) {
                    name = downloadModel.getName();
                } else {
                    name = downloadModel2.getName();
                }
                adDownloadModel.setAppName(name);
                if (TextUtils.isEmpty(downloadModel2.getAppIcon())) {
                    appIcon = downloadModel.getAppIcon();
                } else {
                    appIcon = downloadModel2.getAppIcon();
                }
                adDownloadModel.setAppIcon(appIcon);
                if (!TextUtils.isEmpty(downloadModel2.getComplianceData()) && !TextUtils.isEmpty(downloadModel.getComplianceData())) {
                    if (adDownloadModel.isComplianceDataFromLogExtra() && (downloadModel instanceof AdDownloadModel) && !((AdDownloadModel) downloadModel).isComplianceDataFromLogExtra()) {
                        adDownloadModel.setComplianceData(downloadModel.getComplianceData());
                    }
                } else {
                    if (TextUtils.isEmpty(downloadModel2.getComplianceData())) {
                        complianceData = downloadModel.getComplianceData();
                    } else {
                        complianceData = downloadModel2.getComplianceData();
                    }
                    adDownloadModel.setComplianceData(complianceData);
                }
                if (downloadModel.distinctDir()) {
                    adDownloadModel.setDistinctDir(true);
                }
                if (DownloadInsideHelper.isGameUnionLive(downloadModel2) && DownloadSettingUtils.getSetting(adDownloadModel).optInt("enable_skip_set_download_model", 0) == 1 && i == 0 && downloadModel.getExtra() != null) {
                    adDownloadModel.setExtra(downloadModel.getExtra());
                }
                adDownloadModel.setDeepLink(mergeDeepLinkFieldsWhenEmpty(downloadModel, downloadModel2));
                return adDownloadModel;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.mo.ModelManager", "generateDownloadModel", "java/lang/Exception", ProfileManager.VERSION);
                GlobalInfo.getTTMonitor().monitorException(e, "generateDownloadModel");
                return adDownloadModel;
            }
        }
        return downloadModel2;
    }
}
