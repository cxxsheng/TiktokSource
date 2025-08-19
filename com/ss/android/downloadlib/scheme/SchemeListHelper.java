package com.ss.android.downloadlib.scheme;

import android.os.SystemClock;
import android.text.TextUtils;
import com.ss.android.download.api.settings.TTDownloadSettingsAdapter;
import com.ss.android.download.api.settings.TTDownloadSettingsModel;
import com.ss.android.downloadlib.DownloadAdRuntimeInitializer;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.scheme.SchemeListHelper;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;

/* loaded from: classes35.dex */
public class SchemeListHelper {
    public static final String TAG = "SchemeListHelper";
    public static volatile SchemeListHelper sInstance;
    public static SchemeListChecker sSchemeListChecker;

    public static boolean schemeCacheSwitch() {
        if (DownloadSetting.obtainGlobal().optInt("scheme_list_cache_switch", 1) == 1) {
            return true;
        }
        return false;
    }

    public static int schemeListQueryCount() {
        return DownloadSetting.obtainGlobal().optInt("scheme_list_check_count", 5);
    }

    public static String getSchemeListDomain() {
        String strOptString = DownloadSetting.obtainGlobal().optString("scheme_list_check_domain");
        if (TextUtils.isEmpty(strOptString)) {
            return "https://i.snssdk.com/";
        }
        return strOptString;
    }

    public static SchemeListHelper inst() {
        if (sInstance == null) {
            synchronized (SchemeListHelper.class) {
                if (sInstance == null) {
                    sInstance = new SchemeListHelper();
                }
            }
        }
        return sInstance;
    }

    public static long schemeListCheckDelay() {
        return Math.max(DownloadSetting.obtainGlobal().optInt("scheme_list_check_delay", 0), GlobalInfo.getDownloadSettings().optInt("scheme_list_check_delay", 0)) * 60 * 1000;
    }

    public static long schemeListCheckInterval() {
        return Math.max(DownloadSetting.obtainGlobal().optInt("scheme_list_check_interval", 15), GlobalInfo.getDownloadSettings().optInt("scheme_list_check_interval", 15)) * 60 * 1000;
    }

    public static boolean schemeListSwitch() {
        if (DownloadSetting.obtainGlobal().optInt("scheme_list_check_switch") == 1 || GlobalInfo.getDownloadSettings().optInt("scheme_list_check_switch") == 1) {
            return true;
        }
        return false;
    }

    public synchronized void start() {
        if (sSchemeListChecker == null) {
            sSchemeListChecker = new SchemeListChecker();
        }
        if (GlobalInfo.getDownloadSettings().optInt("enable_download_ad_runtime_switch", 0) == 0) {
            TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
            if (tTDownloadSettingsModel != null && tTDownloadSettingsModel.getEnableSchemeCheckerOpt() == 1) {
                innerTryStartCheck(0L);
            } else {
                sSchemeListChecker.startCheck();
            }
        } else {
            innerTryStartCheck(0L);
        }
    }

    public static void innerTryStartCheck(final long j) {
        DownloadComponentManager.getInstance().submitScheduledTask(new Runnable() { // from class: X.11aW
            @Override // java.lang.Runnable
            public final void run() {
                SchemeListHelper.lambda$innerTryStartCheck$0(j);
            }
        }, 12000L);
    }

    public static /* synthetic */ void lambda$innerTryStartCheck$0(long j) {
        int i = 10;
        while (!DownloadAdRuntimeInitializer.INSTANCE.getInitialized().get()) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "innerTryStartCheck", "未完成初始化,暂时不开始scheme探针检测能力");
            i--;
            if (i == 0) {
                return;
            }
            SystemClock.sleep(5000L);
            if (i <= 0) {
                return;
            }
        }
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "innerTryStartCheck", "已完成初始化,开始scheme探针检测");
        if (j == 0) {
            sSchemeListChecker.startCheck();
        } else {
            sSchemeListChecker.startCheck(j);
        }
    }

    public static synchronized void start(long j) {
        if (sSchemeListChecker == null) {
            sSchemeListChecker = new SchemeListChecker();
        }
        if (GlobalInfo.getDownloadSettings().optInt("enable_download_ad_runtime_switch", 0) == 0) {
            TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
            if (tTDownloadSettingsModel != null && tTDownloadSettingsModel.getEnableSchemeCheckerOpt() == 1) {
                innerTryStartCheck(j);
            } else {
                sSchemeListChecker.startCheck(j);
            }
        } else {
            innerTryStartCheck(j);
        }
    }
}
