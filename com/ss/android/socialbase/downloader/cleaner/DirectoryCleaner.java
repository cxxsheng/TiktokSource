package com.ss.android.socialbase.downloader.cleaner;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.cleaner.CleanerImpl;
import com.ss.android.socialbase.downloader.depend.IDirectoryCleanerListener;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DirectoryCleaner implements CleanerImpl.CleanerHandler {
    public static volatile boolean sEnabled;
    public static volatile long sExpiredTime;
    public long mCleanDuration;
    public CleanerConfig mCleanerConfig;
    public CleanerImpl mCleanerImpl;
    public int mDeleteFileCount;
    public IDirectoryCleanerListener mDirectoryCleanerListener;
    public String mPackageName;
    public int mSearchDBCount;

    public DirectoryCleaner() {
    }

    public static boolean isEnabled() {
        return sEnabled;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.ss.android.socialbase.downloader.cleaner.CleanerImpl.CleanerHandler
    public void start() {
        if (Logger.debug()) {
            Logger.globalDebug("DirectoryCleaner", "start", "Run");
        }
        long jNanoTime = System.nanoTime();
        try {
            startImpl();
            if (Logger.debug()) {
                Logger.globalDebug("DirectoryCleaner", "start", "Run End");
            }
            long jNanoTime2 = ((System.nanoTime() - jNanoTime) / 1000) / 1000;
            this.mCleanDuration = jNanoTime2;
            IDirectoryCleanerListener iDirectoryCleanerListener = this.mDirectoryCleanerListener;
            if (iDirectoryCleanerListener != null) {
                iDirectoryCleanerListener.onFinish(null, this.mSearchDBCount, this.mDeleteFileCount, jNanoTime2);
            }
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.cle9.DirectoryCleaner", "st", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error:");
                sb.append(th);
                Logger.globalError("DirectoryCleaner", "start", StringBuilderCache.release(sb));
                if (Logger.debug()) {
                    Logger.globalDebug("DirectoryCleaner", "start", "Run End");
                }
                long jNanoTime3 = ((System.nanoTime() - jNanoTime) / 1000) / 1000;
                this.mCleanDuration = jNanoTime3;
                IDirectoryCleanerListener iDirectoryCleanerListener2 = this.mDirectoryCleanerListener;
                if (iDirectoryCleanerListener2 != null) {
                    iDirectoryCleanerListener2.onFinish(th, this.mSearchDBCount, this.mDeleteFileCount, jNanoTime3);
                }
            } catch (Throwable th2) {
                if (Logger.debug()) {
                    Logger.globalDebug("DirectoryCleaner", "start", "Run End");
                }
                long jNanoTime4 = ((System.nanoTime() - jNanoTime) / 1000) / 1000;
                this.mCleanDuration = jNanoTime4;
                IDirectoryCleanerListener iDirectoryCleanerListener3 = this.mDirectoryCleanerListener;
                if (iDirectoryCleanerListener3 != null) {
                    iDirectoryCleanerListener3.onFinish(null, this.mSearchDBCount, this.mDeleteFileCount, jNanoTime4);
                }
                throw th2;
            }
        }
    }

    private void startImpl() {
        Context appContext = DownloadComponentManager.getAppContext();
        if (appContext == null) {
            Logger.globalError("DirectoryCleaner", "init", "Error context is null");
            return;
        }
        this.mPackageName = appContext.getPackageName();
        if (sExpiredTime < 0) {
            sExpiredTime = DownloadSetting.obtainGlobal().optInt("clean_directory_expired_time_d", -1);
        }
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ExpiredTime");
            sb.append(sExpiredTime);
            Logger.globalDebug("DirectoryCleaner", "init", StringBuilderCache.release(sb));
        }
        if (sExpiredTime < 0) {
            return;
        }
        sExpiredTime *= 86400000;
        CleanerConfig cleanerConfig = this.mCleanerConfig;
        if (cleanerConfig != null) {
            cleanerConfig.updateCleanDirectoryTime();
        }
        JSONArray jSONArrayOptJSONArray = DownloadSetting.obtainGlobal().optJSONArray("clean_directory_list");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("directory_path");
                    if (Logger.debug()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Run directoryPath:");
                        sb2.append(strOptString);
                        Logger.globalDebug("DirectoryCleaner", "startImpl", StringBuilderCache.release(sb2));
                    }
                    if (TextUtils.isEmpty(strOptString)) {
                        continue;
                    } else {
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("path_contains_list");
                        ArrayList arrayList = new ArrayList();
                        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                                String strOptString2 = jSONArrayOptJSONArray2.optString(i2);
                                if (!TextUtils.isEmpty(strOptString2)) {
                                    arrayList.add(strOptString2);
                                }
                            }
                        }
                        File realExternalFile = CleanerConfig.getRealExternalFile(strOptString, this.mPackageName);
                        if (realExternalFile != null && realExternalFile.isDirectory()) {
                            deleteCacheData(realExternalFile, arrayList);
                        } else {
                            CleanerImpl cleanerImpl = this.mCleanerImpl;
                            if (cleanerImpl != null && cleanerImpl.isStop()) {
                                return;
                            }
                            File realInternalFile = CleanerConfig.getRealInternalFile(strOptString, this.mPackageName);
                            if (realInternalFile != null && realInternalFile.isDirectory()) {
                                deleteCacheData(realInternalFile, arrayList);
                            }
                            CleanerImpl cleanerImpl2 = this.mCleanerImpl;
                            if (cleanerImpl2 != null && cleanerImpl2.isStop()) {
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    public void setDirectoryCleanerListener(IDirectoryCleanerListener iDirectoryCleanerListener) {
        this.mDirectoryCleanerListener = iDirectoryCleanerListener;
    }

    public static void init(CleanerConfig cleanerConfig) {
        JSONArray jSONArrayOptJSONArray;
        if (Logger.debug()) {
            Logger.globalDebug("DirectoryCleaner", "init", "Run");
        }
        DownloadSetting downloadSettingObtainGlobal = DownloadSetting.obtainGlobal();
        if (downloadSettingObtainGlobal.optInt("auto_clean_directory") > 0 && (jSONArrayOptJSONArray = downloadSettingObtainGlobal.optJSONArray("clean_directory_list")) != null && jSONArrayOptJSONArray.length() > 0) {
            int iOptInt = downloadSettingObtainGlobal.optInt("clean_directory_check_interval_d");
            if (Logger.debug()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Clean_directory_check_interval_d:");
                sb.append(iOptInt);
                sb.append(" clean_directory_list:");
                sb.append(jSONArrayOptJSONArray);
                Logger.globalDebug("DirectoryCleaner", "init", StringBuilderCache.release(sb));
            }
            if (iOptInt > 0) {
                long lastCleanDirectoryTime = cleanerConfig.getLastCleanDirectoryTime();
                if (lastCleanDirectoryTime > 0 && System.currentTimeMillis() - lastCleanDirectoryTime < iOptInt * 86400000) {
                    if (Logger.debug()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("It has already been clean, lastCleanTime:");
                        sb2.append(lastCleanDirectoryTime);
                        Logger.globalDebug("DirectoryCleaner", "start", StringBuilderCache.release(sb2));
                        return;
                    }
                    return;
                }
            }
            sEnabled = true;
            if (Logger.debug()) {
                Logger.globalDebug("DirectoryCleaner", "init", "Run End");
            }
        }
    }

    public DirectoryCleaner(CleanerImpl cleanerImpl, CleanerConfig cleanerConfig) {
        this.mCleanerImpl = cleanerImpl;
        this.mCleanerConfig = cleanerConfig;
    }

    private List<File> getExpiredFiles(File file, final List<String> list) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final ArrayList arrayList = new ArrayList();
        final LinkedList linkedList = new LinkedList();
        linkedList.add(file);
        FileFilter fileFilter = new FileFilter() { // from class: com.ss.android.socialbase.downloader.cleaner.DirectoryCleaner.1
            public boolean mTempRv;

            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                if (file2.isFile()) {
                    String absolutePath = file2.getAbsolutePath();
                    if (TextUtils.isEmpty(absolutePath)) {
                        return false;
                    }
                    this.mTempRv = false;
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (absolutePath.contains((String) it.next())) {
                            this.mTempRv = true;
                            break;
                        }
                    }
                    if (this.mTempRv && jCurrentTimeMillis - file2.lastModified() > DirectoryCleaner.sExpiredTime) {
                        arrayList.add(file2);
                    }
                } else if (file2.isDirectory()) {
                    linkedList.add(file2);
                    return false;
                }
                return false;
            }
        };
        while (!linkedList.isEmpty()) {
            ((File) linkedList.poll()).listFiles(fileFilter);
        }
        return arrayList;
    }

    private void deleteCacheData(File file, List<String> list) {
        Pair<Integer, Long> pair;
        List<File> expiredFiles = getExpiredFiles(file, list);
        if (expiredFiles != null && !expiredFiles.isEmpty()) {
            Downloader downloader = Downloader.getInstance(DownloadComponentManager.getAppContext());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(file.getAbsolutePath());
            sb.append("%");
            Map<String, Pair<Integer, Long>> installedTimeStampBySavePath = downloader.getInstalledTimeStampBySavePath(StringBuilderCache.release(sb));
            if (installedTimeStampBySavePath != null) {
                this.mSearchDBCount += installedTimeStampBySavePath.size();
            }
            for (File file2 : expiredFiles) {
                CleanerImpl cleanerImpl = this.mCleanerImpl;
                if (cleanerImpl != null && cleanerImpl.isStop()) {
                    return;
                }
                String absolutePath = file2.getAbsolutePath();
                if (installedTimeStampBySavePath != null && (pair = installedTimeStampBySavePath.get(absolutePath.toLowerCase(Locale.getDefault()))) != null && ((Long) pair.second).longValue() <= 0) {
                    DownloadComponentManager.getDownloadCache().removeDownloadTaskData(((Integer) pair.first).intValue());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                this.mDeleteFileCount++;
                if (Logger.debug()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Delete DownloadData:");
                    sb2.append(absolutePath);
                    Logger.globalDebug("DirectoryCleaner", "deleteCacheDataImpl", StringBuilderCache.release(sb2));
                }
            }
        }
    }
}
