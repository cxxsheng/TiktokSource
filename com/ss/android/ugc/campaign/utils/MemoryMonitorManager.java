package com.ss.android.ugc.campaign.utils;

import X.C155M;
import X.C2301061EvN;
import X.C407890FsG;
import android.app.Activity;
import android.content.ComponentName;
import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.OpenStatusCallback;
import com.bytedance.router.RouteManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.settings.UgCampaignMemoryMonitorWhitelist;
import com.ss.android.ugc.campaign.utils.MemoryMonitorManager;
import com.ss.android.ugc.campaign.utils.ThreadPoolUtils;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class MemoryMonitorManager {
    public static int LIZLLL;
    public static int LJ;
    public static long LJFF;
    public static ScheduledFuture<?> LJI;
    public static int LJIIIIZZ;
    public static int LJIIIZ;
    public static final MemoryMonitorManager INSTANCE = new MemoryMonitorManager();
    public static String LIZ = "";
    public static Integer LIZIZ = 0;
    public static final HashMap<String, C155M> LIZJ = new HashMap<>();
    public static C2301061EvN LJII = new C2301061EvN();

    public static boolean LJFF() {
        Integer num = LIZIZ;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static int LIZLLL() {
        Runtime runtime = Runtime.getRuntime();
        return LIZ(runtime.maxMemory()) - (LIZ(runtime.totalMemory()) - LIZ(runtime.freeMemory()));
    }

    public static int LJ() {
        Runtime runtime = Runtime.getRuntime();
        return LIZ(runtime.totalMemory()) - LIZ(runtime.freeMemory());
    }

    public final void init() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        UgCampaignMemoryMonitorWhitelist ugCampaignMemoryMonitorWhitelist = C407890FsG.LIZ;
        UgCampaignMemoryMonitorWhitelist ugCampaignMemoryMonitorWhitelist2 = (UgCampaignMemoryMonitorWhitelist) settingsManager.getValueSafely("ug_campaign_memory_monitor_whitelist", UgCampaignMemoryMonitorWhitelist.class, ugCampaignMemoryMonitorWhitelist);
        if (ugCampaignMemoryMonitorWhitelist2 != null) {
            ugCampaignMemoryMonitorWhitelist = ugCampaignMemoryMonitorWhitelist2;
        }
        LIZIZ = ugCampaignMemoryMonitorWhitelist.getSwitch();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setting=");
        sb.append(ugCampaignMemoryMonitorWhitelist);
        ALog.d("MemoryMonitorManager", StringBuilderCache.release(sb));
        C155M[] list = ugCampaignMemoryMonitorWhitelist.getList();
        if (list != null) {
            for (C155M c155m : list) {
                String strLIZLLL = c155m.LIZLLL();
                if (strLIZLLL != null && strLIZLLL.length() > 0) {
                    LIZJ.put(c155m.LIZLLL(), c155m);
                }
            }
        }
        if (LJFF()) {
            RouteManager.getInstance().addGlobalStatusCallback(new OpenStatusCallback() { // from class: X.1FNq
                @Override // com.bytedance.router.OpenStatusCallback
                public final void onStart(String str) {
                    MemoryMonitorManager.INSTANCE.getClass();
                    if (MemoryMonitorManager.LJFF()) {
                        Intrinsics.checkNotNull(str);
                        if (MemoryMonitorManager.LJI(str)) {
                            if (MemoryMonitorManager.LIZLLL == 0) {
                                MemoryMonitorManager.LJIIIIZZ(str);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("hit whiteList schema=");
                                sb2.append(str);
                                ALog.d("MemoryMonitorManager", StringBuilderCache.release(sb2));
                                return;
                            }
                            MemoryMonitorManager.LIZIZ(false);
                            MemoryMonitorManager.LJIIIIZZ(str);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("change url=");
                            sb3.append(str);
                            ALog.d("MemoryMonitorManager", StringBuilderCache.release(sb3));
                        }
                    }
                }
            });
            RouteManager.getInstance().addGlobalResultCallback(new OpenResultCallback() { // from class: X.1FNo
                @Override // com.bytedance.router.OpenResultCallback
                public final void onActionResult(Object obj) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onIntercept(String str) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onMatched(String str) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onMissed(String str) {
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onSuccess() {
                    MemoryMonitorManager memoryMonitorManager = MemoryMonitorManager.INSTANCE;
                    memoryMonitorManager.getClass();
                    if (MemoryMonitorManager.LJFF() && MemoryMonitorManager.LIZLLL > 0) {
                        ALog.d("MemoryMonitorManager", "route onSuccess");
                        ScheduledFuture<?> scheduledFuture = MemoryMonitorManager.LJI;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(true);
                        }
                        int i = MemoryMonitorManager.LJII.LIZ;
                        if (i != 0) {
                            if (i == 1) {
                                memoryMonitorManager.LIZJ(true);
                            }
                        } else {
                            ALog.d("MemoryMonitorManager", "countDown2Report");
                            MemoryMonitorManager.LJI = ((ScheduledThreadPoolExecutor) ThreadPoolUtils.LIZ.getValue()).schedule(new Runnable() { // from class: X.1FNr
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String className;
                                    ComponentName componentName;
                                    MemoryMonitorManager memoryMonitorManager2 = MemoryMonitorManager.INSTANCE;
                                    int i2 = MemoryMonitorManager.LIZLLL;
                                    memoryMonitorManager2.getClass();
                                    int iLJ = MemoryMonitorManager.LJ();
                                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                                    if (currentActivity != null && (componentName = currentActivity.getComponentName()) != null) {
                                        className = componentName.getClassName();
                                    } else {
                                        className = null;
                                    }
                                    MemoryMonitorManager.LJII(i2, iLJ, className);
                                }
                            }, MemoryMonitorManager.LJII.LIZIZ * 1000, TimeUnit.MILLISECONDS);
                        }
                    }
                }

                @Override // com.bytedance.router.OpenResultCallback
                public final void onFail(String str, String str2) {
                    MemoryMonitorManager.INSTANCE.getClass();
                    if (MemoryMonitorManager.LJFF() && MemoryMonitorManager.LIZLLL > 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("route onFail, url=");
                        sb2.append(str);
                        sb2.append(", error=");
                        sb2.append(str2);
                        ALog.d("MemoryMonitorManager", StringBuilderCache.release(sb2));
                        MemoryMonitorManager.LIZIZ(true);
                    }
                }
            });
        }
    }

    public static int LIZ(long j) {
        long j2 = 1024;
        return (int) ((j / j2) / j2);
    }

    public static void LJIIIIZZ(String str) {
        LIZ = str;
        LJFF = SystemClock.elapsedRealtime();
        LIZLLL = LJ();
        LJ = LIZLLL();
    }

    public static void LIZIZ(boolean z) {
        ALog.d("MemoryMonitorManager", "clear");
        LIZ = "";
        LJFF = 0L;
        LIZLLL = 0;
        LJ = 0;
        LJIIIZ = 0;
        LJIIIIZZ = 0;
        ScheduledFuture<?> scheduledFuture = LJI;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        if (z) {
            LJII = new C2301061EvN();
        }
    }

    public static boolean LJI(String str) {
        int iIntValue;
        Map.Entry<String, C155M> next;
        int iIntValue2;
        int iIntValue3;
        Iterator<Map.Entry<String, C155M>> it = LIZJ.entrySet().iterator();
        do {
            iIntValue = 0;
            if (!it.hasNext()) {
                return false;
            }
            next = it.next();
        } while (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) next.getKey(), false, 2, (Object) null));
        C155M value = next.getValue();
        C2301061EvN c2301061EvN = LJII;
        Integer numLIZJ = value.LIZJ();
        if (numLIZJ != null) {
            iIntValue = numLIZJ.intValue();
        }
        c2301061EvN.LIZ = iIntValue;
        C2301061EvN c2301061EvN2 = LJII;
        Integer numLIZIZ = value.LIZIZ();
        int iIntValue4 = 3;
        if (numLIZIZ != null) {
            iIntValue2 = numLIZIZ.intValue();
        } else {
            iIntValue2 = 3;
        }
        c2301061EvN2.LIZIZ = iIntValue2;
        C2301061EvN c2301061EvN3 = LJII;
        Integer numLIZ = value.LIZ();
        if (numLIZ != null) {
            iIntValue4 = numLIZ.intValue();
        }
        c2301061EvN3.LIZLLL = iIntValue4;
        C2301061EvN c2301061EvN4 = LJII;
        Integer numLJ = value.LJ();
        if (numLJ != null) {
            iIntValue3 = numLJ.intValue();
        } else {
            iIntValue3 = 10;
        }
        c2301061EvN4.LIZJ = iIntValue3;
        return true;
    }

    public final void LIZJ(boolean z) {
        String className;
        ComponentName componentName;
        if (z) {
            ALog.d("MemoryMonitorManager", "compare2Report");
            LJIIIIZZ = LJ();
        } else {
            int iLJ = LJ();
            int i = iLJ - LJIIIIZZ;
            if (i <= LJII.LIZJ) {
                LJIIIZ++;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("diff=");
                sb.append(i);
                sb.append(", threshold=");
                sb.append(LJII.LIZJ);
                sb.append(" completedCompareCount=");
                sb.append(LJIIIZ);
                ALog.d("MemoryMonitorManager", StringBuilderCache.release(sb));
                if (LJIIIZ == LJII.LIZLLL) {
                    int i2 = LIZLLL;
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity != null && (componentName = currentActivity.getComponentName()) != null) {
                        className = componentName.getClassName();
                    } else {
                        className = null;
                    }
                    LJII(i2, iLJ, className);
                    return;
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("diff=");
                sb2.append(i);
                sb2.append(", threshold=");
                sb2.append(LJII.LIZJ);
                sb2.append(" reset");
                ALog.d("MemoryMonitorManager", StringBuilderCache.release(sb2));
                LJIIIZ = 0;
            }
            LJIIIIZZ = iLJ;
        }
        LJI = ((ScheduledThreadPoolExecutor) ThreadPoolUtils.LIZ.getValue()).schedule(new Runnable() { // from class: X.1FNu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MemoryMonitorManager.INSTANCE.LIZJ(false);
            }
        }, 1000L, TimeUnit.MILLISECONDS);
    }

    public static void LJII(int i, int i2, String str) {
        Integer numValueOf;
        Integer numValueOf2;
        String strSubstring;
        String queryParameter;
        int iLIZLLL = LIZLLL();
        int iLIZ = LIZ(Runtime.getRuntime().maxMemory());
        String str2 = LIZ;
        if (str2 != null) {
            numValueOf = Integer.valueOf(StringsKt__StringsKt.indexOf$default((CharSequence) str2, "//", 0, false, 6, (Object) null));
            numValueOf2 = Integer.valueOf(StringsKt__StringsKt.indexOf$default((CharSequence) str2, "?", 0, false, 6, (Object) null));
        } else {
            numValueOf = null;
            numValueOf2 = null;
        }
        String str3 = "";
        if (numValueOf == null || numValueOf.intValue() < 0 || numValueOf2 == null || numValueOf2.intValue() < 0 || numValueOf.intValue() >= numValueOf2.intValue()) {
            strSubstring = "";
        } else {
            strSubstring = str2.substring(numValueOf.intValue() + 2, numValueOf2.intValue());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - LJFF;
        StringBuilder sb = new StringBuilder("origin_m=");
        sb.append(i);
        sb.append(",end_m=");
        sb.append(i2);
        sb.append(",diff=");
        int i3 = i2 - i;
        sb.append(i3);
        sb.append(",page=");
        sb.append(str);
        sb.append(" available_memory_start=");
        sb.append(LJ);
        sb.append(" available_memory_end=");
        sb.append(iLIZLLL);
        sb.append(" total_memory=");
        sb.append(iLIZ);
        sb.append(" path=");
        sb.append(strSubstring);
        sb.append(" caculateTime=");
        sb.append(jElapsedRealtime);
        ALog.d("MemoryMonitorManager", sb.toString());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("schema", LIZ);
        eventMapBuilderNewBuilder.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strSubstring);
        eventMapBuilderNewBuilder.appendParam("page_name", str);
        eventMapBuilderNewBuilder.appendParam("origin_memory", i);
        eventMapBuilderNewBuilder.appendParam("current_memory", i2);
        eventMapBuilderNewBuilder.appendParam("memory_diff", i3);
        String str4 = LIZ;
        if (StringsKt__StringsKt.contains$default((CharSequence) str4, (CharSequence) "surl", false, 2, (Object) null) && (queryParameter = Uri.parse(str4).getQueryParameter("surl")) != null) {
            str3 = queryParameter;
        }
        eventMapBuilderNewBuilder.appendParam("surl", str3);
        eventMapBuilderNewBuilder.appendParam("available_memory_start", LJ);
        eventMapBuilderNewBuilder.appendParam("available_memory_end", iLIZLLL);
        eventMapBuilderNewBuilder.appendParam("total_memory", iLIZ);
        eventMapBuilderNewBuilder.appendParam("caculate_time", jElapsedRealtime);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("activity_memory_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.campaign.utils.MemoryMonitorManager", "com.ss.android.ugc.campaign.utils.MemoryMonitorManager", "mob", "(IILjava/lang/String;)V", "0");
        LIZIZ(true);
    }
}
