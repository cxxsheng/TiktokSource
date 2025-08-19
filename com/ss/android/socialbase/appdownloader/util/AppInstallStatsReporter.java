package com.ss.android.socialbase.appdownloader.util;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.depend.IAppInstallStatsReporter;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AppInstallStatsReporter {
    public static int mDelayTime = 120;
    public static volatile boolean mEnabled;
    public static Future mFuture;
    public static IAppInstallStatsReporter mReporter;
    public static Set<String> mSceneSet = Collections.synchronizedSet(new HashSet());
    public static List<String> mAppInstallStats = new CopyOnWriteArrayList();
    public static int mMaxStatsSize = 20;
    public static int mItemMaxLength = 1000;
    public static AtomicBoolean mTimerFlag = new AtomicBoolean(false);
    public static AtomicBoolean mInitSetting = new AtomicBoolean(false);

    public static boolean isEnabled() {
        initSetting();
        return mEnabled;
    }

    public static void initSetting() {
        boolean z = true;
        if (!mInitSetting.compareAndSet(false, true)) {
            return;
        }
        if (DownloadSetting.obtainGlobal().optInt("enable_app_install_and_resume_report") <= 0) {
            z = false;
        }
        mEnabled = z;
        if (Logger.debug()) {
            Logger.globalDebug("AppInstallStatsReporter", "initSetting", "Enable:" + mEnabled);
        }
        if (!mEnabled) {
            return;
        }
        int iOptInt = DownloadSetting.obtainGlobal().optInt("app_install_and_resume_delay_time_s");
        if (iOptInt > 0) {
            mDelayTime = iOptInt;
        }
        int iOptInt2 = DownloadSetting.obtainGlobal().optInt("app_install_and_resume_max_size");
        if (iOptInt2 > 0) {
            mMaxStatsSize = iOptInt2;
        }
        int iOptInt3 = DownloadSetting.obtainGlobal().optInt("app_install_and_resume_item_max_length");
        if (iOptInt3 > 0) {
            mItemMaxLength = iOptInt3;
        }
        try {
            JSONArray jSONArrayOptJSONArray = DownloadSetting.obtainGlobal().optJSONArray("app_install_and_resume_scene_list");
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    mSceneSet.add(strOptString);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.AppInstallStatsReporter", "initSetting", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("AppInstallStatsReporter", "getSceneSet", "Error:" + th);
        }
    }

    public static void report() {
        if (mReporter != null && !mAppInstallStats.isEmpty()) {
            try {
                if (Logger.debug()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Run:");
                    sb.append(mAppInstallStats.size());
                    Logger.globalDebug("AppInstallStatsReporter", "report", StringBuilderCache.release(sb));
                }
                JSONObject jSONObject = new JSONObject();
                Iterator<String> it = mAppInstallStats.iterator();
                while (it.hasNext()) {
                    String[] strArrSplit = it.next().split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit != null && strArrSplit.length == 3) {
                        String str = strArrSplit[0];
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strArrSplit[1]);
                        sb2.append(" Res:");
                        sb2.append(strArrSplit[2]);
                        jSONObject.put(str, StringBuilderCache.release(sb2));
                    }
                }
                if (jSONObject.length() > 0) {
                    mReporter.report(jSONObject);
                }
                mAppInstallStats.clear();
                mTimerFlag.set(false);
                Future future = mFuture;
                if (future != null && !future.isDone()) {
                    future.cancel(false);
                }
                mFuture = null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.AppInstallStatsReporter", "r", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Error:");
                sb3.append(th);
                Logger.globalError("AppInstallStatsReporter", "report", StringBuilderCache.release(sb3));
            }
        }
    }

    public static void setReporter(IAppInstallStatsReporter iAppInstallStatsReporter) {
        mReporter = iAppInstallStatsReporter;
    }

    public static boolean isEnabled(String str) {
        initSetting();
        if (mEnabled && !TextUtils.isEmpty(str)) {
            return mSceneSet.contains(str);
        }
        return false;
    }

    public static void addStats(int i, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (mAppInstallStats.size() > mMaxStatsSize) {
            if (!DownloadUtils.isMainThread()) {
                report();
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        int length = strRelease.length();
        int i2 = mItemMaxLength;
        if (length > i2) {
            strRelease = strRelease.substring(0, i2);
        }
        mAppInstallStats.add(strRelease);
        if (mTimerFlag.compareAndSet(false, true)) {
            mFuture = DownloadComponentManager.getScheduledExecutorService().schedule(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.util.AppInstallStatsReporter.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (Logger.debug()) {
                        Logger.globalDebug("AppInstallStatsReporter", "addStats", "Clear");
                    }
                    AppInstallStatsReporter.report();
                    AppInstallStatsReporter.mAppInstallStats.clear();
                    AppInstallStatsReporter.mFuture = null;
                    AppInstallStatsReporter.mTimerFlag.set(false);
                }
            }, mDelayTime, TimeUnit.SECONDS);
        }
    }
}
