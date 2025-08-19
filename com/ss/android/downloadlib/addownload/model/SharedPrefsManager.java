package com.ss.android.downloadlib.addownload.model;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class SharedPrefsManager {
    public static String TAG = "SharedPrefsManager";

    public static class SingleTonHolder {
        public static SharedPrefsManager INSTANCE = new SharedPrefsManager();
    }

    public SharedPrefsManager() {
    }

    public static SharedPrefsManager getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public SharedPreferences getDownloadModelSp() {
        return KevaSpAopHook.getSharedPreferences(GlobalInfo.getContext(), "sp_ad_download_event", 0);
    }

    public ConcurrentHashMap<Long, NativeDownloadModel> getAllNativeDownloadModels() {
        ConcurrentHashMap<Long, NativeDownloadModel> concurrentHashMap = new ConcurrentHashMap<>();
        Map<String, ?> all = getDownloadModelSp().getAll();
        if (all == null) {
            return concurrentHashMap;
        }
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry.getValue() != null) {
                try {
                    long jLongValue = Long.valueOf(entry.getKey()).longValue();
                    NativeDownloadModel nativeDownloadModelFromJson = NativeDownloadModel.fromJson(new JSONObject(String.valueOf(entry.getValue())));
                    if (jLongValue > 0 && nativeDownloadModelFromJson != null) {
                        concurrentHashMap.put(Long.valueOf(jLongValue), nativeDownloadModelFromJson);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.mo.SharedPrefsManager", "getAllNativeDownloadModels", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return concurrentHashMap;
    }

    public void saveNativeDownloadModel(NativeDownloadModel nativeDownloadModel) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(nativeDownloadModel);
        saveNativeDownloadModels(arrayList);
    }

    public void removeNativeDownloadModels(final List<String> list) {
        if (list != null && !list.isEmpty()) {
            DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.model.SharedPrefsManager.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    SharedPreferences.Editor editorEdit = SharedPrefsManager.this.getDownloadModelSp().edit();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        editorEdit.remove((String) it.next());
                    }
                    editorEdit.apply();
                }
            }, true);
        }
    }

    public synchronized void saveNativeDownloadModels(final Collection<NativeDownloadModel> collection) {
        if (collection != null) {
            if (!collection.isEmpty()) {
                DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: com.ss.android.downloadlib.addownload.model.SharedPrefsManager.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        SharedPreferences.Editor editorEdit = SharedPrefsManager.this.getDownloadModelSp().edit();
                        for (NativeDownloadModel nativeDownloadModel : collection) {
                            if (nativeDownloadModel != null && nativeDownloadModel.getId() != 0) {
                                editorEdit.putString(String.valueOf(nativeDownloadModel.getId()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(nativeDownloadModel.toJson()));
                            }
                        }
                        editorEdit.apply();
                    }
                }, true);
            }
        }
    }

    public static List<String> getNativeModelIds(List<NativeDownloadModel> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (NativeDownloadModel nativeDownloadModel : list) {
                if (nativeDownloadModel != null) {
                    arrayList.add(String.valueOf(nativeDownloadModel.getId()));
                }
            }
            return arrayList;
        }
        return null;
    }

    public static SharedPreferences getSpByName(String str, int i) {
        Context context = GlobalInfo.getContext();
        if (Build.VERSION.SDK_INT > 24 && context.isDeviceProtectedStorage()) {
            Context contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
            if (!contextCreateDeviceProtectedStorageContext.moveSharedPreferencesFrom(context, str)) {
                Logger.w(TAG, "Failed to migrate shared preferences.");
            }
            context = contextCreateDeviceProtectedStorageContext;
        }
        return KevaSpAopHook.getSharedPreferences(context, str, i);
    }
}
