package com.ss.android.socialbase.downloader.cleaner;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadDirUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class CleanerConfig {
    public String mPackageName;
    public volatile Map<Integer, CleanItem> mCleanItemMaps = new HashMap();
    public volatile Map<Integer, CleanItem> mNeedCleanItemMaps = new HashMap();
    public volatile Map<Integer, List<Integer>> mCleanCacheKeyMaps = new HashMap();
    public volatile Set<Integer> mCleanDownloadIdSet = new CopyOnWriteArraySet();
    public volatile Map<Integer, String> mFileDirPathMap = new HashMap();
    public volatile Map<Integer, String> mFileNameMap = new HashMap();
    public volatile Map<Integer, String> mTempSavePath = new HashMap();
    public volatile Set<Integer> mOnlyCleanFileSet = new HashSet();
    public volatile boolean mFinish = false;

    public Map<Integer, List<Integer>> getCleanCacheKeyMaps() {
        return this.mCleanCacheKeyMaps;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public long getCacheLastReportTime() {
        return getLong("key_download_cache_last_report_time");
    }

    public long getLastCleanDirectoryTime() {
        return getLong("key_download_cache_last_directory_clean_time");
    }

    public boolean isNoCacheNeedClean() {
        return this.mCleanDownloadIdSet.isEmpty();
    }

    private SharedPreferences getDownloadCacheSp() {
        return KevaSpAopHook.getSharedPreferences(DownloadComponentManager.getAppContext(), "sp_download_cache", 0);
    }

    public boolean isNeedClean() {
        return !this.mNeedCleanItemMaps.isEmpty();
    }

    public void updateCacheReportTime() {
        putLong("key_download_cache_last_report_time", System.currentTimeMillis());
    }

    public void updateCleanDirectoryTime() {
        putLong("key_download_cache_last_directory_clean_time", System.currentTimeMillis());
    }

    public void clearData() {
        this.mCleanCacheKeyMaps.clear();
        this.mFileDirPathMap.clear();
        this.mFileNameMap.clear();
        this.mTempSavePath.clear();
        this.mOnlyCleanFileSet.clear();
        this.mCleanDownloadIdSet.clear();
    }

    public void finish() {
        this.mFinish = true;
        this.mCleanItemMaps.clear();
        this.mNeedCleanItemMaps.clear();
        clearData();
    }

    public boolean isCacheCleanEnabled() {
        if (checkTimeInterval()) {
            if (!isNoCacheNeedClean() || DirectoryCleaner.isEnabled()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public class CleanItem {
        public boolean finish;
        public List<String> prefixUrls;
        public Set<String> savePaths;
        public Set<String> scenes;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CleanItem{finish=");
            sb.append(this.finish);
            sb.append(", scenes=");
            sb.append(this.scenes);
            sb.append(", prefixUrls=");
            sb.append(this.prefixUrls);
            sb.append(", savePaths=");
            sb.append(this.savePaths);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public CleanItem() {
            this.scenes = new HashSet();
            this.prefixUrls = new ArrayList();
            this.savePaths = new HashSet();
        }
    }

    public boolean checkTimeInterval() {
        int iOptInt = DownloadSetting.obtainGlobal().optInt("clean_interval_d");
        if (iOptInt <= 0) {
            return true;
        }
        long j = getLong("key_clean_time");
        if (j > 0 && System.currentTimeMillis() - j < iOptInt * 86400000) {
            if (Logger.debug()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("It has already been clean, lastCleanTime:");
                sb.append(j);
                Logger.globalDebug("CleanerConfig", "start", StringBuilderCache.release(sb));
                return false;
            }
            return false;
        }
        putLong("key_clean_time", System.currentTimeMillis());
        return true;
    }

    public void init() {
        try {
            if (DownloadComponentManager.getAppContext() == null) {
                return;
            }
            String packageName = DownloadComponentManager.getAppContext().getPackageName();
            this.mPackageName = packageName;
            if (TextUtils.isEmpty(packageName)) {
                return;
            }
            parseCleanSetting(getString("key_download_cache_clean_strategy"));
            parseCleanSetting(DownloadSetting.getGlobalSettings());
            DirectoryCleaner.init(this);
            if (this.mCleanItemMaps.isEmpty()) {
                return;
            }
            for (Map.Entry<Integer, CleanItem> entry : this.mCleanItemMaps.entrySet()) {
                CleanItem value = entry.getValue();
                if (!value.finish) {
                    this.mNeedCleanItemMaps.put(entry.getKey(), value);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.cle9.CleanerConfig", "in", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private void parseCleanSetting(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        parseCleanSetting(new JSONObject(str));
    }

    public String getName(int i) {
        return this.mFileNameMap.get(Integer.valueOf(i));
    }

    public String getSavePath(int i) {
        return this.mFileDirPathMap.get(Integer.valueOf(i));
    }

    public String getTempSavePath(int i) {
        return this.mTempSavePath.get(Integer.valueOf(i));
    }

    public boolean isOnlyCleanFile(int i) {
        return this.mOnlyCleanFileSet.contains(Integer.valueOf(i));
    }

    public void removeFromCleanDownloadIdSet(int i) {
        this.mCleanDownloadIdSet.remove(Integer.valueOf(i));
    }

    private void addToCleanDownloadIdSet(int i) {
        if (this.mFinish || i == 0) {
            return;
        }
        this.mCleanDownloadIdSet.add(Integer.valueOf(i));
    }

    public boolean isExistInCleanSet(int i) {
        if (!this.mFinish && !this.mCleanDownloadIdSet.isEmpty()) {
            return this.mCleanDownloadIdSet.contains(Integer.valueOf(i));
        }
        return false;
    }

    private long getLong(String str) {
        try {
            return getDownloadCacheSp().getLong(str, 0L);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.cle9.CleanerConfig", "glon", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("CleanerConfig", "getLong", "Error:" + th);
            return 0L;
        }
    }

    private String getString(String str) {
        try {
            return getDownloadCacheSp().getString(str, "");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.cle9.CleanerConfig", "gstr", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("CleanerConfig", "getString", "Error:" + th);
            return "";
        }
    }

    public boolean updateCleanDownloadId(CleanDownloadInfo cleanDownloadInfo) {
        for (Map.Entry<Integer, CleanItem> entry : this.mNeedCleanItemMaps.entrySet()) {
            if (matchCleanItem(entry.getValue(), cleanDownloadInfo)) {
                addCleanDownloadItem(entry.getKey().intValue(), cleanDownloadInfo, false);
                return true;
            }
        }
        return false;
    }

    private void saveFilePath(CleanDownloadInfo cleanDownloadInfo) {
        if (!TextUtils.isEmpty(cleanDownloadInfo.getSavePath()) && !TextUtils.isEmpty(cleanDownloadInfo.getName())) {
            this.mFileDirPathMap.put(Integer.valueOf(cleanDownloadInfo.getId()), cleanDownloadInfo.getSavePath());
            this.mFileNameMap.put(Integer.valueOf(cleanDownloadInfo.getId()), cleanDownloadInfo.getName());
            if (!TextUtils.isEmpty(cleanDownloadInfo.getTempPath())) {
                this.mTempSavePath.put(Integer.valueOf(cleanDownloadInfo.getId()), cleanDownloadInfo.getTempPath());
            }
        }
    }

    private void parseCleanSetting(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (Logger.debug()) {
            Logger.globalDebug("CleanerConfig", "parseCleanSetting", "Run");
        }
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("clean_group")) != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                int iOptInt = jSONObject2.optInt("clean_id");
                if (!this.mCleanItemMaps.containsKey(Integer.valueOf(iOptInt))) {
                    CleanItem cleanItem = new CleanItem();
                    boolean zOptBoolean = jSONObject2.optBoolean("key_clean_finish");
                    cleanItem.finish = zOptBoolean;
                    if (zOptBoolean) {
                        this.mCleanItemMaps.put(Integer.valueOf(iOptInt), cleanItem);
                        this.mCleanCacheKeyMaps.put(Integer.valueOf(iOptInt), new ArrayList());
                    } else {
                        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("monitor_scene_list");
                        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                                String strOptString = jSONArrayOptJSONArray2.optString(i2);
                                if (!TextUtils.isEmpty(strOptString)) {
                                    cleanItem.scenes.add(strOptString);
                                }
                            }
                        }
                        JSONArray jSONArrayOptJSONArray3 = jSONObject2.optJSONArray("url_prefix_list");
                        if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                                String strOptString2 = jSONArrayOptJSONArray3.optString(i3);
                                if (!TextUtils.isEmpty(strOptString2)) {
                                    cleanItem.prefixUrls.add(strOptString2);
                                }
                            }
                        }
                        JSONArray jSONArrayOptJSONArray4 = jSONObject2.optJSONArray("save_path_list");
                        if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                            for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                                String strOptString3 = jSONArrayOptJSONArray4.optString(i4);
                                if (!TextUtils.isEmpty(strOptString3)) {
                                    cleanItem.savePaths.add(strOptString3);
                                }
                            }
                        }
                        if (!cleanItem.scenes.isEmpty() || !cleanItem.prefixUrls.isEmpty() || !cleanItem.savePaths.isEmpty()) {
                            this.mCleanItemMaps.put(Integer.valueOf(iOptInt), cleanItem);
                            this.mCleanCacheKeyMaps.put(Integer.valueOf(iOptInt), new ArrayList());
                        }
                    }
                }
            }
            if (Logger.debug()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Result: ");
                sb.append(this.mCleanItemMaps);
                Logger.globalDebug("CleanerConfig", "parseCleanSetting", StringBuilderCache.release(sb));
            }
        }
    }

    public void updateCleanSetting(int i) {
        boolean z;
        if (Logger.debug()) {
            Logger.globalDebug("CleanerConfig", "updateCleanSetting", "Run:" + i);
        }
        if (!this.mCleanItemMaps.isEmpty() && this.mCleanItemMaps.get(Integer.valueOf(i)) != null && !this.mCleanItemMaps.get(Integer.valueOf(i)).finish) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                for (Map.Entry<Integer, CleanItem> entry : this.mCleanItemMaps.entrySet()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("clean_id", entry.getKey());
                    CleanItem value = entry.getValue();
                    if (!value.finish && entry.getKey().intValue() != i) {
                        z = false;
                    } else {
                        z = true;
                    }
                    value.finish = z;
                    jSONObject2.put("key_clean_finish", z);
                    if (value.finish) {
                        jSONArray.put(jSONObject2);
                    } else {
                        JSONArray jSONArray2 = new JSONArray();
                        Iterator<String> it = value.scenes.iterator();
                        while (it.hasNext()) {
                            jSONArray2.put(it.next());
                        }
                        jSONObject2.put("monitor_scene_list", jSONArray2);
                        JSONArray jSONArray3 = new JSONArray();
                        Iterator<String> it2 = value.prefixUrls.iterator();
                        while (it2.hasNext()) {
                            jSONArray3.put(it2.next());
                        }
                        jSONObject2.put("url_prefix_list", jSONArray3);
                        JSONArray jSONArray4 = new JSONArray();
                        Iterator<String> it3 = value.savePaths.iterator();
                        while (it3.hasNext()) {
                            jSONArray4.put(it3.next());
                        }
                        jSONObject2.put("save_path_list", jSONArray4);
                        jSONArray.put(jSONObject2);
                    }
                }
                jSONObject.put("clean_group", jSONArray);
                putString("key_download_cache_clean_strategy", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.cle9.CleanerConfig", "updateCleanSetting", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                Logger.globalError("CleanerConfig", "updateCleanSetting", "Error:" + th);
            }
        }
    }

    public boolean forceUpdateCleanDownloadId(CleanDownloadInfo cleanDownloadInfo, boolean z) {
        if (cleanDownloadInfo == null) {
            return false;
        }
        addCleanDownloadItem(-1, cleanDownloadInfo, z);
        return true;
    }

    public static File getRealInternalFile(String str, String str2) {
        int length;
        File filesDir;
        if (TextUtils.isEmpty(str) || str.length() <= (length = str2.length()) || (filesDir = DownloadDirUtils.getFilesDir(DownloadComponentManager.getAppContext(), false)) == null) {
            return null;
        }
        String parent = filesDir.getParent();
        if (!str.startsWith(str2) || TextUtils.isEmpty(parent)) {
            return null;
        }
        return new File(parent, str.substring(length));
    }

    private void putLong(String str, long j) {
        try {
            getDownloadCacheSp().edit().putLong(str, j).apply();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.cle9.CleanerConfig", "putLong", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("CleanerConfig", "putLong", "Error:" + th);
        }
    }

    private void putString(String str, String str2) {
        try {
            getDownloadCacheSp().edit().putString(str, str2).apply();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.cle9.CleanerConfig", "putString", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("CleanerConfig", "putString", "Error:" + th);
        }
    }

    public static File getRealExternalFile(String str, String str2) {
        File externalCacheDir;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Android/data/");
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            int length = strRelease.length();
            if (str.length() <= length || (externalCacheDir = DownloadDirUtils.getExternalCacheDir(DownloadComponentManager.getAppContext(), false)) == null) {
                return null;
            }
            String parent = externalCacheDir.getParent();
            if (str.startsWith(strRelease) && !TextUtils.isEmpty(parent)) {
                return new File(parent, str.substring(length));
            }
        }
        return null;
    }

    private boolean matchCleanItem(CleanItem cleanItem, CleanDownloadInfo cleanDownloadInfo) {
        if (cleanItem != null && cleanDownloadInfo != null && !TextUtils.isEmpty(cleanDownloadInfo.getSavePath())) {
            if (!cleanItem.scenes.isEmpty() && !TextUtils.isEmpty(cleanDownloadInfo.getMonitorScene()) && cleanItem.scenes.contains(cleanDownloadInfo.getMonitorScene())) {
                return true;
            }
            if (!cleanItem.prefixUrls.isEmpty()) {
                String url = cleanDownloadInfo.getUrl();
                if (TextUtils.isEmpty(url)) {
                    return false;
                }
                Iterator<String> it = cleanItem.prefixUrls.iterator();
                while (it.hasNext()) {
                    if (url.startsWith(it.next())) {
                        return true;
                    }
                }
            }
            if (!cleanItem.savePaths.isEmpty() && !TextUtils.isEmpty(this.mPackageName)) {
                String savePath = cleanDownloadInfo.getSavePath();
                if (TextUtils.isEmpty(savePath) || savePath.indexOf(this.mPackageName) <= 0) {
                    return false;
                }
                if (savePath.endsWith("/")) {
                    savePath = savePath.substring(0, savePath.length() - 1);
                }
                if (cleanItem.savePaths.contains(savePath)) {
                    return true;
                }
            }
        }
        return false;
    }

    private void addCleanDownloadItem(int i, CleanDownloadInfo cleanDownloadInfo, boolean z) {
        List<Integer> arrayList = this.mCleanCacheKeyMaps.get(Integer.valueOf(i));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(Integer.valueOf(cleanDownloadInfo.getId()));
        addToCleanDownloadIdSet(cleanDownloadInfo.getId());
        this.mCleanCacheKeyMaps.put(Integer.valueOf(i), arrayList);
        saveFilePath(cleanDownloadInfo);
        if (z) {
            this.mOnlyCleanFileSet.add(Integer.valueOf(cleanDownloadInfo.getId()));
        }
    }
}
