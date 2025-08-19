package com.ss.android.socialbase.downloader.setting;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.service.DownloadServiceManager;
import com.ss.android.socialbase.downloader.service.IDownloadComponentManagerService;
import com.ss.android.socialbase.downloader.service.IDownloadProcessDispatcherService;
import com.ss.android.socialbase.downloader.utils.LruCache;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadSetting {
    public static JSONObject sDisabledTaskKeys;
    public static Boolean sGlobalBugFixDefault;
    public static JSONObject sGlobalBugFixSetting;
    public static JSONObject sGlobalTaskSetting;
    public static DownloadSetting sLastSetting;
    public static boolean sTaskSettingDisabled;
    public final Boolean mBugFixDefault;
    public final JSONObject mBugFixSetting;
    public int mDownloadId;
    public final JSONObject mTaskSetting;
    public static final LruCache<Integer, DownloadSetting> sCache = new LruCache<>(16, 16);
    public static final DownloadSetting sGlobal = new DownloadSetting(null);

    public static JSONObject getGlobalTaskSettings() {
        return sGlobalTaskSetting;
    }

    public static DownloadSetting obtainGlobal() {
        return sGlobal;
    }

    public static JSONObject getGlobalSettings() {
        return ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getDownloadSetting();
    }

    static {
        init();
    }

    public static void init() {
        boolean z;
        Boolean boolValueOf;
        JSONObject downloadSetting = ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getDownloadSetting();
        boolean z2 = false;
        if (downloadSetting.optInt("disable_task_setting", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        sTaskSettingDisabled = z;
        sDisabledTaskKeys = downloadSetting.optJSONObject("disabled_task_keys");
        sGlobalTaskSetting = downloadSetting.optJSONObject("global_task_setting");
        JSONObject jSONObjectOptJSONObject = downloadSetting.optJSONObject("bugfix");
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("default")) {
            if (jSONObjectOptJSONObject.optInt("default", 0) == 1) {
                z2 = true;
            }
            boolValueOf = Boolean.valueOf(z2);
        } else {
            boolValueOf = null;
        }
        sGlobalBugFixSetting = jSONObjectOptJSONObject;
        sGlobalBugFixDefault = boolValueOf;
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SettingUpdate:");
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(downloadSetting));
            Logger.globalDebug("DownloadSetting", "init", StringBuilderCache.release(sb));
        }
    }

    public String toString() {
        try {
            return "DownloadSetting{mTaskSetting=" + this.mTaskSetting + ", mBugFixSetting=" + this.mBugFixSetting + ", mBugFixDefault=" + this.mBugFixDefault + ", mDownloadId=" + this.mDownloadId + ", globalSetting=" + getGlobalSettings() + '}';
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.set.DownloadSetting", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("DownloadSetting", "toString", "Error:" + th);
            return "DownloadSetting Error";
        }
    }

    public static DownloadSetting obtain(int i) {
        return obtain(i, null);
    }

    public boolean optBoolean(String str) {
        return optBoolean(str, false);
    }

    public boolean optBugFix(String str) {
        return optBugFix(str, false);
    }

    public double optDouble(String str) {
        return optDouble(str, Double.NaN);
    }

    public int optInt(String str) {
        return optInt(str, 0);
    }

    public long optLong(String str) {
        return optLong(str, 0L);
    }

    public String optString(String str) {
        return optString(str, "");
    }

    public static boolean isTaskKeyDisabled(String str) {
        JSONObject jSONObject = sDisabledTaskKeys;
        if (jSONObject == null || jSONObject.optInt(str, 0) != 1) {
            return false;
        }
        return true;
    }

    public static DownloadSetting obtain(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return sGlobal;
        }
        return obtain(downloadInfo.getId(), downloadInfo);
    }

    public static boolean matchSceneTaskSetting(String str) {
        if (sGlobalTaskSetting != null && !TextUtils.isEmpty(str) && sGlobalTaskSetting.has(str)) {
            return true;
        }
        return false;
    }

    public static void removeTaskDownloadSetting(int i) {
        DownloadSetting downloadSetting = sLastSetting;
        if (downloadSetting != null && downloadSetting.mDownloadId == i) {
            sLastSetting = null;
        }
        LruCache<Integer, DownloadSetting> lruCache = sCache;
        synchronized (lruCache) {
            lruCache.remove(Integer.valueOf(i));
        }
    }

    public boolean has(String str) {
        if (this.mTaskSetting != null && !isTaskKeyDisabled(str)) {
            return this.mTaskSetting.has(str);
        }
        return getGlobalSettings().has(str);
    }

    public Object opt(String str) {
        JSONObject jSONObject = this.mTaskSetting;
        if (jSONObject != null && jSONObject.has(str) && !isTaskKeyDisabled(str)) {
            return this.mTaskSetting.opt(str);
        }
        return getGlobalSettings().opt(str);
    }

    public JSONArray optJSONArray(String str) {
        JSONObject jSONObject = this.mTaskSetting;
        if (jSONObject != null && jSONObject.has(str) && !isTaskKeyDisabled(str)) {
            return this.mTaskSetting.optJSONArray(str);
        }
        return getGlobalSettings().optJSONArray(str);
    }

    public JSONObject optJSONObject(String str) {
        JSONObject jSONObject = this.mTaskSetting;
        if (jSONObject != null && jSONObject.has(str) && !isTaskKeyDisabled(str)) {
            return this.mTaskSetting.optJSONObject(str);
        }
        return getGlobalSettings().optJSONObject(str);
    }

    public DownloadSetting(JSONObject jSONObject) {
        Boolean bool;
        this.mTaskSetting = jSONObject;
        JSONObject jSONObject2 = null;
        boolValueOf = null;
        boolValueOf = null;
        Boolean boolValueOf = null;
        if (jSONObject != null && !isTaskKeyDisabled("bugfix")) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("bugfix");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("default") && !isTaskKeyDisabled("default")) {
                boolValueOf = Boolean.valueOf(jSONObjectOptJSONObject.optInt("default", 0) == 1);
            }
            bool = boolValueOf;
            jSONObject2 = jSONObjectOptJSONObject;
        } else {
            bool = null;
        }
        this.mBugFixSetting = jSONObject2;
        this.mBugFixDefault = bool;
    }

    public static DownloadSetting create(int i) {
        DownloadInfo downloadInfo;
        if (sTaskSettingDisabled) {
            return sGlobal;
        }
        if (((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getAppContext() != null && (downloadInfo = ((IDownloadProcessDispatcherService) DownloadServiceManager.getService(IDownloadProcessDispatcherService.class)).getDownloadInfo(i)) != null) {
            return create(downloadInfo);
        }
        return sGlobal;
    }

    public static DownloadSetting create(DownloadInfo downloadInfo) {
        JSONObject jSONObject;
        if (sTaskSettingDisabled) {
            return sGlobal;
        }
        try {
            String downloadSettingString = downloadInfo.getDownloadSettingString();
            if (!TextUtils.isEmpty(downloadSettingString)) {
                jSONObject = new JSONObject(downloadSettingString);
            } else {
                jSONObject = null;
            }
            JSONObject jSONObjectMergeGlobalTaskSetting = mergeGlobalTaskSetting(jSONObject, downloadInfo.getMonitorScene());
            if (jSONObjectMergeGlobalTaskSetting != null) {
                return new DownloadSetting(jSONObjectMergeGlobalTaskSetting);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.set.DownloadSetting", "c", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return sGlobal;
    }

    public static DownloadSetting obtain(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject != getGlobalSettings() && !sTaskSettingDisabled) {
            DownloadSetting downloadSetting = sLastSetting;
            if (downloadSetting != null && downloadSetting.mTaskSetting == jSONObject) {
                return downloadSetting;
            }
            LruCache<Integer, DownloadSetting> lruCache = sCache;
            synchronized (lruCache) {
                for (DownloadSetting downloadSetting2 : lruCache.values()) {
                    if (downloadSetting2.mTaskSetting == jSONObject) {
                        sLastSetting = downloadSetting2;
                        return downloadSetting2;
                    }
                }
                DownloadSetting downloadSetting3 = new DownloadSetting(jSONObject);
                sLastSetting = downloadSetting3;
                return downloadSetting3;
            }
        }
        return sGlobal;
    }

    public static void addTaskDownloadSetting(int i, JSONObject jSONObject) {
        addTaskDownloadSetting(i, null, jSONObject);
    }

    public boolean optBoolean(String str, boolean z) {
        JSONObject jSONObject = this.mTaskSetting;
        if (jSONObject != null && jSONObject.has(str) && !isTaskKeyDisabled(str)) {
            return this.mTaskSetting.optBoolean(str, z);
        }
        return getGlobalSettings().optBoolean(str, z);
    }

    public double optDouble(String str, double d) {
        JSONObject jSONObject = this.mTaskSetting;
        if (jSONObject != null && jSONObject.has(str) && !isTaskKeyDisabled(str)) {
            return this.mTaskSetting.optDouble(str, d);
        }
        return getGlobalSettings().optDouble(str, d);
    }

    public int optInt(String str, int i) {
        JSONObject jSONObject = this.mTaskSetting;
        if (jSONObject != null && jSONObject.has(str) && !isTaskKeyDisabled(str)) {
            return this.mTaskSetting.optInt(str, i);
        }
        return getGlobalSettings().optInt(str, i);
    }

    public long optLong(String str, long j) {
        JSONObject jSONObject = this.mTaskSetting;
        if (jSONObject != null && jSONObject.has(str) && !isTaskKeyDisabled(str)) {
            return this.mTaskSetting.optLong(str, j);
        }
        return getGlobalSettings().optLong(str, j);
    }

    public String optString(String str, String str2) {
        JSONObject jSONObject = this.mTaskSetting;
        if (jSONObject != null && jSONObject.has(str) && !isTaskKeyDisabled(str)) {
            return this.mTaskSetting.optString(str, str2);
        }
        return getGlobalSettings().optString(str, str2);
    }

    public static DownloadSetting obtain(int i, DownloadInfo downloadInfo) {
        DownloadSetting downloadSettingCreate;
        DownloadSetting downloadSetting = sLastSetting;
        if (downloadSetting != null && downloadSetting.mDownloadId == i) {
            return downloadSetting;
        }
        LruCache<Integer, DownloadSetting> lruCache = sCache;
        synchronized (lruCache) {
            downloadSettingCreate = lruCache.get(Integer.valueOf(i));
        }
        if (downloadSettingCreate == null) {
            if (downloadInfo == null) {
                downloadSettingCreate = create(i);
            } else {
                downloadSettingCreate = create(downloadInfo);
            }
            synchronized (lruCache) {
                lruCache.put(Integer.valueOf(i), downloadSettingCreate);
            }
        }
        downloadSettingCreate.mDownloadId = i;
        sLastSetting = downloadSettingCreate;
        return downloadSettingCreate;
    }

    public static void setGlobalBugFix(String str, boolean z) throws JSONException {
        int i;
        try {
            if (sGlobalBugFixSetting == null) {
                sGlobalBugFixSetting = new JSONObject();
            }
            JSONObject jSONObject = sGlobalBugFixSetting;
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put(str, i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.set.DownloadSetting", "setGlobalBugFix", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static JSONObject mergeGlobalTaskSetting(JSONObject jSONObject, String str) {
        JSONObject jSONObjectOptJSONObject;
        try {
            if (matchSceneTaskSetting(str)) {
                jSONObjectOptJSONObject = sGlobalTaskSetting.optJSONObject(str);
            } else {
                jSONObjectOptJSONObject = null;
            }
            if (jSONObject != null && jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectOptJSONObject.get(next));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.set.DownloadSetting", "mergeGlobalTaskSetting", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("DownloadSetting", "mergeGlobalTaskSetting", "Error:" + th + " " + str);
        }
        if (jSONObject != null) {
            return jSONObject;
        }
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        return jSONObjectOptJSONObject;
    }

    public boolean optBugFix(String str, boolean z) {
        if (this.mBugFixSetting != null && !isTaskKeyDisabled(str)) {
            if (this.mBugFixSetting.has(str)) {
                if (this.mBugFixSetting.optInt(str, z ? 1 : 0) != 1) {
                    return false;
                }
                return true;
            }
            Boolean bool = this.mBugFixDefault;
            if (bool != null) {
                return bool.booleanValue();
            }
        }
        JSONObject jSONObject = sGlobalBugFixSetting;
        if (jSONObject != null) {
            if (jSONObject.has(str)) {
                if (sGlobalBugFixSetting.optInt(str, z ? 1 : 0) != 1) {
                    return false;
                }
                return true;
            }
            Boolean bool2 = sGlobalBugFixDefault;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
        }
        return z;
    }

    public static void addTaskDownloadSetting(int i, String str, JSONObject jSONObject) {
        JSONObject jSONObjectMergeGlobalTaskSetting = mergeGlobalTaskSetting(jSONObject, str);
        if (jSONObjectMergeGlobalTaskSetting != null && jSONObjectMergeGlobalTaskSetting != getGlobalSettings() && !sTaskSettingDisabled) {
            LruCache<Integer, DownloadSetting> lruCache = sCache;
            synchronized (lruCache) {
                DownloadSetting downloadSetting = sLastSetting;
                if (downloadSetting != null && downloadSetting.mTaskSetting == jSONObjectMergeGlobalTaskSetting) {
                    downloadSetting.mDownloadId = i;
                } else {
                    Iterator<DownloadSetting> it = lruCache.values().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            downloadSetting = it.next();
                            if (downloadSetting.mTaskSetting == jSONObjectMergeGlobalTaskSetting) {
                                downloadSetting.mDownloadId = i;
                                break;
                            }
                        } else {
                            downloadSetting = new DownloadSetting(jSONObjectMergeGlobalTaskSetting);
                            downloadSetting.mDownloadId = i;
                            break;
                        }
                    }
                    sLastSetting = downloadSetting;
                }
                sCache.put(Integer.valueOf(i), downloadSetting);
            }
        }
    }
}
