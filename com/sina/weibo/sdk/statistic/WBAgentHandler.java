package com.sina.weibo.sdk.statistic;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.mark.proxy.DeviceInfoProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.sina.weibo.sdk.utils.LogUtil;
import com.sina.weibo.sdk.utils.MD5;
import com.sina.weibo.sdk.utils.Utility;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes3.dex */
public class WBAgentHandler {
    public static int MAX_CACHE_SIZE = 5;
    public static CopyOnWriteArrayList<PageLog> mActivePages;
    public static WBAgentHandler mInstance;
    public static Timer mLogTimer;
    public static Map<String, PageLog> mPages;
    public static Timer mTimer;

    public static int com_sina_weibo_sdk_statistic_WBAgentHandler_2008810546_android_app_ActivityManager$RunningAppProcessInfo_importance(ActivityManager.RunningAppProcessInfo runningAppProcessInfo) {
        if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo)) {
            return runningAppProcessInfo.importance;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo, objArr)) {
            return runningAppProcessInfo.importance;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "I");
        extraInfo.setHashTokenValue(2008810546);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int i = runningAppProcessInfo.importance;
        heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, Integer.valueOf(i), extraInfo, true);
        return i;
    }

    public static List com_sina_weibo_sdk_statistic_WBAgentHandler_2008810546_android_app_ActivityManager_getRunningAppProcesses(ActivityManager activityManager) {
        if (HeliosOptimize.shouldSkip(101303, activityManager)) {
            return activityManager.getRunningAppProcesses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101303, activityManager, objArr)) {
            return activityManager.getRunningAppProcesses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(2008810546);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, "java.util.List", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (List) resultPreInvoke.getReturnValue();
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        heliosApiHook.postInvoke(101303, "android/app/ActivityManager", "getRunningAppProcesses", activityManager, objArr, runningAppProcesses, extraInfo, true);
        return runningAppProcesses;
    }

    private void closeTimer() {
        Timer timer = mTimer;
        if (timer != null) {
            timer.cancel();
            mTimer = null;
        }
    }

    public WBAgentHandler() {
        mActivePages = new CopyOnWriteArrayList<>();
        mPages = new HashMap();
        LogUtil.i("WBAgent", "init handler");
    }

    public static synchronized WBAgentHandler getInstance() {
        if (mInstance == null) {
            mInstance = new WBAgentHandler();
        }
        return mInstance;
    }

    public void onKillProcess() {
        LogUtil.i("WBAgent", "save applogs and close timer and shutdown thread executor");
        synchronized (mActivePages) {
            saveActivePages(mActivePages);
        }
        mInstance = null;
        closeTimer();
        WBAgentExecutor.shutDownExecutor();
    }

    public synchronized String getLogsInMemory() {
        String pageLogs;
        pageLogs = "";
        if (mActivePages.size() > 0) {
            synchronized (mActivePages) {
                pageLogs = LogBuilder.getPageLogs(mActivePages);
                mActivePages.clear();
            }
        }
        return pageLogs;
    }

    public void onStop(Context context) {
        checkAppStatus(context);
    }

    private void checkAppStatus(Context context) {
        if (isBackground(context)) {
            synchronized (mActivePages) {
                saveActivePages(mActivePages);
                mActivePages.clear();
            }
        }
    }

    public static String getImei(Context context) {
        try {
            return DeviceInfoProxy.getDeviceId((TelephonyManager) context.getSystemService("phone"), TokenCert.with("bpea-auto_create_com_sina_weibo_sdk_statistic_WBAgentHandler_getImei_android_telephony_TelephonyManager_getDeviceId"));
        } catch (Exception unused) {
            return "";
        }
    }

    public static boolean isFirstStartBoolean(Context context) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "third_app_is_first_tag", 0);
        boolean z = sharedPreferences.getBoolean("third_app_is_first_key", true);
        if (z) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean("third_app_is_first_key", false);
            editorEdit.commit();
        }
        return z;
    }

    private synchronized void saveActivePages(CopyOnWriteArrayList<PageLog> copyOnWriteArrayList) {
        final String pageLogs = LogBuilder.getPageLogs(copyOnWriteArrayList);
        WBAgentExecutor.execute(new Runnable() { // from class: com.sina.weibo.sdk.statistic.WBAgentHandler.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LogFileUtil.writeToFile(LogFileUtil.getAppLogPath("app_logs"), pageLogs, true);
            }
        });
    }

    public void onPageStart(String str) {
        if (!StatisticConfig.ACTIVITY_DURATION_OPEN) {
            PageLog pageLog = new PageLog(str);
            pageLog.setType(LogType.FRAGMENT);
            synchronized (mPages) {
                mPages.put(str, pageLog);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(", ");
            sb.append(pageLog.getStartTime() / 1000);
            LogUtil.d("WBAgent", StringBuilderCache.release(sb));
        }
    }

    public void uploadAppLogs(final Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis() - LogReport.getTime(context);
        if (LogReport.getTime(context) > 0 && jCurrentTimeMillis < 30000) {
            timerTask(context, 30000 - jCurrentTimeMillis, 0L);
        } else {
            WBAgentExecutor.execute(new Runnable() { // from class: com.sina.weibo.sdk.statistic.WBAgentHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LogReport.uploadAppLogs(context, WBAgentHandler.this.getLogsInMemory());
                }
            });
        }
    }

    private boolean isBackground(Context context) {
        Iterator it = com_sina_weibo_sdk_statistic_WBAgentHandler_2008810546_android_app_ActivityManager_getRunningAppProcesses((ActivityManager) context.getSystemService("activity")).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) it.next();
            if (runningAppProcessInfo.processName.equals(context.getPackageName())) {
                if (com_sina_weibo_sdk_statistic_WBAgentHandler_2008810546_android_app_ActivityManager$RunningAppProcessInfo_importance(runningAppProcessInfo) == 400) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("后台:");
                    sb.append(runningAppProcessInfo.processName);
                    LogUtil.i("WBAgent", StringBuilderCache.release(sb));
                    return true;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("前台:");
                sb2.append(runningAppProcessInfo.processName);
                LogUtil.i("WBAgent", StringBuilderCache.release(sb2));
            }
        }
        return false;
    }

    public void onResume(Context context) {
        if (LogReport.getPackageName() == null) {
            LogReport.setPackageName(context.getPackageName());
        }
        if (mTimer == null) {
            mTimer = timerTask(context, 500L, StatisticConfig.getUploadInterval());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String name = context.getClass().getName();
        checkNewSession(context, jCurrentTimeMillis);
        if (StatisticConfig.ACTIVITY_DURATION_OPEN) {
            PageLog pageLog = new PageLog(name, jCurrentTimeMillis);
            pageLog.setType(LogType.ACTIVITY);
            synchronized (mPages) {
                mPages.put(name, pageLog);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name);
        sb.append(", ");
        sb.append(jCurrentTimeMillis / 1000);
        LogUtil.d("WBAgent", StringBuilderCache.release(sb));
    }

    public void onPageEnd(String str) {
        if (!StatisticConfig.ACTIVITY_DURATION_OPEN) {
            if (mPages.containsKey(str)) {
                PageLog pageLog = mPages.get(str);
                pageLog.setDuration(System.currentTimeMillis() - pageLog.getStartTime());
                synchronized (mActivePages) {
                    mActivePages.add(pageLog);
                }
                synchronized (mPages) {
                    mPages.remove(str);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(", ");
                sb.append(pageLog.getStartTime() / 1000);
                sb.append(", ");
                sb.append(pageLog.getDuration() / 1000);
                LogUtil.d("WBAgent", StringBuilderCache.release(sb));
            } else {
                LogUtil.e("WBAgent", "please call onPageStart before onPageEnd");
            }
            if (mActivePages.size() >= MAX_CACHE_SIZE) {
                synchronized (mActivePages) {
                    saveActivePages(mActivePages);
                    mActivePages.clear();
                }
            }
        }
    }

    public void onPause(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String name = context.getClass().getName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update last page endtime:");
        sb.append(jCurrentTimeMillis / 1000);
        LogUtil.i("WBAgent", StringBuilderCache.release(sb));
        PageLog.updateSession(context, null, 0L, Long.valueOf(jCurrentTimeMillis));
        if (StatisticConfig.ACTIVITY_DURATION_OPEN) {
            if (mPages.containsKey(name)) {
                PageLog pageLog = mPages.get(name);
                pageLog.setDuration(jCurrentTimeMillis - pageLog.getStartTime());
                synchronized (mActivePages) {
                    mActivePages.add(pageLog);
                }
                synchronized (mPages) {
                    mPages.remove(name);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(name);
                sb2.append(", ");
                sb2.append(pageLog.getStartTime() / 1000);
                sb2.append(", ");
                sb2.append(pageLog.getDuration() / 1000);
                LogUtil.d("WBAgent", StringBuilderCache.release(sb2));
            } else {
                LogUtil.e("WBAgent", "please call onResume before onPause");
            }
            if (mActivePages.size() >= MAX_CACHE_SIZE) {
                synchronized (mActivePages) {
                    saveActivePages(mActivePages);
                    mActivePages.clear();
                }
            }
        }
        checkAppStatus(context);
    }

    public void uploadAdlog(final Context context, AdEventLog adEventLog) {
        mActivePages.add(adEventLog);
        WBAgentExecutor.execute(new Runnable() { // from class: com.sina.weibo.sdk.statistic.WBAgentHandler.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LogReport.uploadAppLogs(context, WBAgentHandler.this.getLogsInMemory());
            }
        });
    }

    private void checkNewSession(Context context, long j) {
        if (PageLog.isNewSession(context, j)) {
            PageLog pageLog = new PageLog(context);
            pageLog.setType(LogType.SESSION_END);
            PageLog pageLog2 = new PageLog(context, j);
            pageLog2.setType(LogType.SESSION_START);
            synchronized (mActivePages) {
                if (pageLog.getEndTime() > 0) {
                    mActivePages.add(pageLog);
                } else {
                    LogUtil.d("WBAgent", "is a new install");
                }
                mActivePages.add(pageLog2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("last session--- starttime:");
            sb.append(pageLog.getStartTime());
            sb.append(" ,endtime:");
            sb.append(pageLog.getEndTime());
            LogUtil.d("WBAgent", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("is a new session--- starttime:");
            sb2.append(pageLog2.getStartTime());
            LogUtil.d("WBAgent", StringBuilderCache.release(sb2));
            return;
        }
        LogUtil.i("WBAgent", "is not a new session");
    }

    private Timer timerTask(final Context context, long j, long j2) {
        PthreadTimer pthreadTimer = new PthreadTimer("BAgentHandler");
        TransmitTimerTask transmitTimerTask = new TransmitTimerTask() { // from class: com.sina.weibo.sdk.statistic.WBAgentHandler.3
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                try {
                    StackCarrier.replay(this);
                    com_sina_weibo_sdk_statistic_WBAgentHandler$3_fork_by_async_run();
                } finally {
                    StackCarrier.restore(this);
                }
            }

            public void com_sina_weibo_sdk_statistic_WBAgentHandler$3_fork_by_async_run() {
                LogReport.uploadAppLogs(context, WBAgentHandler.this.getLogsInMemory());
            }
        };
        if (j2 == 0) {
            pthreadTimer.schedule(transmitTimerTask, j);
            return pthreadTimer;
        }
        pthreadTimer.schedule(transmitTimerTask, j, j2);
        return pthreadTimer;
    }

    public void onEvent(String str, String str2, Map<String, String> map) {
        EventLog eventLog = new EventLog(str, str2, map);
        eventLog.setType(LogType.EVENT);
        synchronized (mActivePages) {
            mActivePages.add(eventLog);
        }
        if (map == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("event--- page:");
            sb.append(str);
            sb.append(" ,event name:");
            sb.append(str2);
            LogUtil.d("WBAgent", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("event--- page:");
            sb2.append(str);
            sb2.append(" ,event name:");
            sb2.append(str2);
            sb2.append(" ,extend:");
            sb2.append(map.toString());
            LogUtil.d("WBAgent", StringBuilderCache.release(sb2));
        }
        if (mActivePages.size() >= MAX_CACHE_SIZE) {
            synchronized (mActivePages) {
                saveActivePages(mActivePages);
                mActivePages.clear();
            }
        }
    }

    public void registerApptoAd(final Context context, final String str, Map<String, String> map) {
        try {
            final AdEventLog adEventLog = new AdEventLog();
            adEventLog.setType(LogType.APP_AD_START);
            if (isFirstStartBoolean(context)) {
                adEventLog.setmEvent_id(ProfileManager.VERSION);
            }
            adEventLog.setmImei(MD5.hexdigest(getImei(context)));
            adEventLog.setmStart_time(System.currentTimeMillis());
            adEventLog.setmExtend(map);
            String aid = Utility.getAid(context, str);
            if (TextUtils.isEmpty(aid)) {
                TransmitTimerTask transmitTimerTask = new TransmitTimerTask() { // from class: com.sina.weibo.sdk.statistic.WBAgentHandler.4
                    public CallbackRunnable _d_p;

                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        try {
                            StackCarrier.replay(this);
                            com_sina_weibo_sdk_statistic_WBAgentHandler$4_fork_by_async_run();
                        } finally {
                            StackCarrier.restore(this);
                        }
                    }

                    public void com_sina_weibo_sdk_statistic_WBAgentHandler$4_fork_by_async_run() {
                        adEventLog.setmAid(Utility.getAid(context, str));
                        WBAgentHandler.this.uploadAdlog(context, adEventLog);
                    }
                };
                PthreadTimer pthreadTimer = new PthreadTimer("BAgentHandler");
                mLogTimer = pthreadTimer;
                pthreadTimer.schedule(transmitTimerTask, 5000L);
                return;
            }
            adEventLog.setmAid(aid);
            uploadAdlog(context, adEventLog);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
