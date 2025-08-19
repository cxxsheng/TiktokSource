package com.ut.mini.sdkevents;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.alibaba.a.b.b;
import com.alibaba.a.b.c;
import com.alibaba.a.b.d.i;
import com.alibaba.a.b.e.a;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ut.mini.UTAnalytics;
import com.ut.mini.UTInterfaceCallDelegate;
import com.ut.mini.UTTracker;
import com.ut.mini.core.appstatus.UTMCAppStatusCallbacks;
import com.ut.mini.internal.UTOriginalCustomHitBuilder;
import com.ut.mini.plugin.UTPlugin;
import java.util.List;
import java.util.Map;

/* loaded from: classes41.dex */
public class UTMI1010_2001Event extends UTPlugin implements UTMCAppStatusCallbacks {
    public long C;
    public long D;
    public long E;

    private void a(long j) {
        if (c.a().c()) {
            return;
        }
        if (j > 0) {
            long jElapsedRealtime = 0 != this.E ? SystemClock.elapsedRealtime() - this.E : 0L;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(j);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(jElapsedRealtime);
            UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder("UT", 1010, strRelease, StringBuilderCache.release(sb2), null, null);
            UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
            if (defaultTracker != null) {
                defaultTracker.send(uTOriginalCustomHitBuilder.build());
            } else {
                i.a("Record app display event error", "Fatal Error,must call setRequestAuthentication method first.");
            }
        }
    }

    public static List com_ut_mini_sdkevents_UTMI1010_2001Event_1186781325_android_app_ActivityManager_getRunningTasks(ActivityManager activityManager, int i) {
        if (HeliosOptimize.shouldSkip(101301, activityManager)) {
            return activityManager.getRunningTasks(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101301, activityManager, objArr)) {
            return activityManager.getRunningTasks(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/util/List;");
        extraInfo.setHashTokenValue(1186781325);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101301, "android/app/ActivityManager", "getRunningTasks", activityManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : activityManager.getRunningTasks(i);
    }

    public static String com_ut_mini_sdkevents_UTMI1010_2001Event_1186781325_android_content_ComponentName_getPackageName(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1186781325);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String packageName = componentName.getPackageName();
        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
        return packageName;
    }

    public static boolean m() {
        String packageName;
        ActivityManager activityManager;
        ComponentName componentName;
        try {
            Context contextD = b.a().d();
            if (contextD != null && (packageName = contextD.getPackageName()) != null && (activityManager = (ActivityManager) contextD.getSystemService("activity")) != null) {
                try {
                    List listCom_ut_mini_sdkevents_UTMI1010_2001Event_1186781325_android_app_ActivityManager_getRunningTasks = com_ut_mini_sdkevents_UTMI1010_2001Event_1186781325_android_app_ActivityManager_getRunningTasks(activityManager, 1);
                    if (listCom_ut_mini_sdkevents_UTMI1010_2001Event_1186781325_android_app_ActivityManager_getRunningTasks != null && listCom_ut_mini_sdkevents_UTMI1010_2001Event_1186781325_android_app_ActivityManager_getRunningTasks.size() > 0 && (componentName = ((ActivityManager.RunningTaskInfo) listCom_ut_mini_sdkevents_UTMI1010_2001Event_1186781325_android_app_ActivityManager_getRunningTasks.get(0)).topActivity) != null) {
                        if (packageName.contains(com_ut_mini_sdkevents_UTMI1010_2001Event_1186781325_android_content_ComponentName_getPackageName(componentName))) {
                            return false;
                        }
                    }
                } catch (Exception e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.ut.mini.core.appstatus.UTMCAppStatusCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.ut.mini.core.appstatus.UTMCAppStatusCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // com.ut.mini.core.appstatus.UTMCAppStatusCallbacks
    public void onActivityPaused(Activity activity) {
        UTInterfaceCallDelegate.pageDisAppearByAuto(activity);
    }

    @Override // com.ut.mini.core.appstatus.UTMCAppStatusCallbacks
    public void onActivityResumed(Activity activity) {
        UTInterfaceCallDelegate.pageAppearByAuto(activity);
    }

    @Override // com.ut.mini.core.appstatus.UTMCAppStatusCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // com.ut.mini.core.appstatus.UTMCAppStatusCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // com.ut.mini.core.appstatus.UTMCAppStatusCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // com.ut.mini.plugin.UTPlugin
    public void onPluginMsgArrivedFromSDK(int i, Object obj) throws NumberFormatException {
        long j;
        if (i == 3) {
            Map map = (Map) obj;
            a aVar = a.EVENTID;
            if (map.containsKey(aVar.toString()) && "2001".equals(map.get(aVar.toString()))) {
                a aVar2 = a.ARG3;
                if (map.containsKey(aVar2.toString())) {
                    try {
                        j = Long.parseLong((String) map.get(aVar2.toString()));
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                } else {
                    j = 0;
                }
                this.C += j;
                if (m()) {
                    a(this.C);
                    this.C = 0L;
                }
            }
        }
    }

    @Override // com.ut.mini.core.appstatus.UTMCAppStatusCallbacks
    public void onSwitchBackground() {
        a(SystemClock.elapsedRealtime() - this.D);
        this.E = SystemClock.elapsedRealtime();
    }

    @Override // com.ut.mini.core.appstatus.UTMCAppStatusCallbacks
    public void onSwitchForeground() {
        this.D = SystemClock.elapsedRealtime();
    }

    @Override // com.ut.mini.plugin.UTPlugin
    public int[] returnRequiredMsgIds() {
        return new int[]{3};
    }
}
