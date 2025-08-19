package com.ss.android.ugc.aweme.memory;

import X.AbstractC1267670iz4;
import X.C1261580ipF;
import X.C1263120irj;
import X.C1263270iry;
import X.C1263320is3;
import X.C1263340is5;
import X.C1263420isD;
import X.C1289540jYL;
import android.content.Context;
import android.os.Debug;
import android.os.Process;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.common.jato.memory.los.HeapLargeObjectExclusion;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.message.log.PushLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMiniAppEventService;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class MemoryStateRig {
    public static int LIZ;
    public static int LIZIZ;
    public static volatile C1263320is3 LIZJ;
    public static final HashSet<Long> LIZLLL = new HashSet<>();
    public static final HashSet<String> LJ = new HashSet<>();
    public static String LJFF = "";
    public static String LJI = "";
    public static String LJII = "";

    public enum ReportType {
        LOOP,
        COMMON,
        MAIN_WAIT_GC,
        AFTER_GC
    }

    public static C1263340is5 LIZJ() {
        C1263340is5 c1263340is5 = new C1263340is5();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/proc/");
        sb.append(Process.myPid());
        sb.append("/status");
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(StringBuilderCache.release(sb)));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        if (line.startsWith("VmSize:")) {
                            String[] strArrSplit = line.split("\\s+");
                            if (strArrSplit.length >= 2) {
                                c1263340is5.LIZ = Long.parseLong(strArrSplit[1]);
                            }
                        }
                        if (line.startsWith("VmRSS:")) {
                            String[] strArrSplit2 = line.split("\\s+");
                            if (strArrSplit2.length >= 2) {
                                c1263340is5.LIZIZ = Long.parseLong(strArrSplit2[1]);
                            }
                        }
                    } else {
                        bufferedReader.close();
                        return c1263340is5;
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mem.mem3", "gstamem3d", "java/lang/Throwable", ProfileManager.VERSION);
            return c1263340is5;
        }
    }

    public static void LIZLLL(C1261580ipF c1261580ipF, C1263120irj c1263120irj) {
        if (c1261580ipF == null) {
            return;
        }
        LJFF = ((AbstractC1267670iz4) c1261580ipF.LIZIZ()).LIZIZ;
        HashSet<String> hashSet = LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJFF);
        sb.append("#");
        sb.append(LJI);
        if (hashSet.add(StringBuilderCache.release(sb))) {
            LJI(c1263120irj, C1263420isD.LIZ(), true, ReportType.COMMON);
        }
    }

    public static void LJ(C1261580ipF c1261580ipF, C1263120irj c1263120irj) {
        if (c1261580ipF == null) {
            return;
        }
        LJI = ((AbstractC1267670iz4) c1261580ipF.LIZIZ()).LIZIZ;
        HashSet<String> hashSet = LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJFF);
        sb.append("#");
        sb.append(LJI);
        if (hashSet.add(StringBuilderCache.release(sb))) {
            LJI(c1263120irj, C1263420isD.LIZ(), true, ReportType.COMMON);
        }
    }

    public static void LIZ(Context context, final String str, final JSONObject jSONObject) throws JSONException {
        if (!ToolUtils.getCurProcessName(context).contains("miniapp") && !ToolUtils.getCurProcessName(context).contains("minigame")) {
            if (ToolUtils.getCurProcessName(context).endsWith(":push")) {
                PushLog.onEventV3(context, str, jSONObject);
            } else {
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.memory.MemoryStateRig", "com.ss.android.ugc.aweme.memory.MemoryStateRig", "doReportInMultiProcess", "(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;)V", ProfileManager.VERSION);
            }
        } else {
            Hive.INSTANCE.loadServiceByUser(IMiniAppEventService.class, "MemoryMonitorRig-mini", new Function2<IMiniAppEventService, String, Unit>() { // from class: X.03OX
                @Override // kotlin.jvm.functions.Function2
                public final Unit invoke(IMiniAppEventService iMiniAppEventService, String str2) {
                    try {
                        iMiniAppEventService.onAppLogEventV3(str, jSONObject);
                        return null;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem.MemoryStateRig$3", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
            });
        }
        AppContextManager.INSTANCE.getChannel().equals("local_test");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Long LIZIZ(int i, Debug.MemoryInfo memoryInfo, C1263340is5 c1263340is5) {
        long largeObjectAllocatedBytes;
        Map<String, String> memoryStats = memoryInfo.getMemoryStats();
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem.mem3", "gmem2si", "java/lang/Exception", ProfileManager.VERSION);
        }
        switch (i) {
            case 0:
                largeObjectAllocatedBytes = Long.parseLong(memoryStats.get("summary.java-heap"));
                break;
            case 1:
                largeObjectAllocatedBytes = Long.parseLong(memoryStats.get("summary.native-heap"));
                break;
            case 2:
                largeObjectAllocatedBytes = Long.parseLong(memoryStats.get("summary.code"));
                break;
            case 3:
                largeObjectAllocatedBytes = Long.parseLong(memoryStats.get("summary.graphics"));
                break;
            case 4:
                largeObjectAllocatedBytes = Long.parseLong(memoryStats.get("summary.private-other"));
                break;
            case 5:
                largeObjectAllocatedBytes = Long.parseLong(memoryStats.get("summary.total-pss"));
                break;
            case 6:
                largeObjectAllocatedBytes = Long.parseLong(Debug.getRuntimeStat("art.gc.gc-count"));
                break;
            case 7:
                largeObjectAllocatedBytes = Long.parseLong(Debug.getRuntimeStat("art.gc.gc-time"));
                break;
            case 8:
                largeObjectAllocatedBytes = Long.parseLong(Debug.getRuntimeStat("art.gc.blocking-gc-count"));
                break;
            case 9:
                largeObjectAllocatedBytes = Long.parseLong(Debug.getRuntimeStat("art.gc.blocking-gc-time"));
                break;
            case 10:
                Runtime runtime = Runtime.getRuntime();
                largeObjectAllocatedBytes = runtime.totalMemory() - runtime.freeMemory();
                break;
            case 11:
                if (c1263340is5 != null) {
                    largeObjectAllocatedBytes = c1263340is5.LIZ;
                    break;
                }
                largeObjectAllocatedBytes = 0;
                break;
            case 12:
                if (c1263340is5 != null) {
                    largeObjectAllocatedBytes = c1263340is5.LIZIZ;
                    break;
                }
                largeObjectAllocatedBytes = 0;
                break;
            case 13:
                Runtime runtime2 = Runtime.getRuntime();
                largeObjectAllocatedBytes = ((runtime2.totalMemory() - runtime2.freeMemory()) * 1000) / runtime2.maxMemory();
                break;
            case 14:
                largeObjectAllocatedBytes = Runtime.getRuntime().maxMemory();
                break;
            case 15:
                C1263270iry.LIZ.getClass();
                largeObjectAllocatedBytes = C1263270iry.LIZJ;
                break;
            case 16:
                C1263270iry.LIZ.getClass();
                largeObjectAllocatedBytes = C1263270iry.LIZLLL;
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                C1263270iry.LIZ.getClass();
                largeObjectAllocatedBytes = C1263270iry.LJ;
                break;
            case 18:
                C1263270iry.LIZ.getClass();
                largeObjectAllocatedBytes = C1263270iry.LJFF;
                break;
            case 19:
                C1263270iry.LIZ.getClass();
                largeObjectAllocatedBytes = C1263270iry.LJI;
                break;
            case 20:
                C1263270iry.LIZ.getClass();
                largeObjectAllocatedBytes = C1263270iry.LJII;
                break;
            case 21:
                C1263270iry.LIZ.getClass();
                largeObjectAllocatedBytes = C1263270iry.LJIIIZ;
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                C1263270iry.LIZ.getClass();
                largeObjectAllocatedBytes = C1263270iry.LJIIIIZZ;
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                C1263270iry.LIZ.getClass();
                largeObjectAllocatedBytes = C1263270iry.LJIIJJI;
                break;
            case 24:
                C1263270iry.LIZ.getClass();
                largeObjectAllocatedBytes = C1263270iry.LJIIJ;
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                largeObjectAllocatedBytes = (HeapLargeObjectExclusion.getLargeObjectAllocatedBytes() * 100) / Runtime.getRuntime().maxMemory();
                break;
            default:
                largeObjectAllocatedBytes = 0;
                break;
        }
        return Long.valueOf(largeObjectAllocatedBytes);
    }

    public static void LJI(C1263120irj c1263120irj, long j, boolean z, ReportType reportType) {
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        C1263340is5 c1263340is5LIZJ = LIZJ();
        C1263320is3 c1263320is3 = new C1263320is3();
        for (int i = 0; i < c1263120irj.LIZJ.size(); i++) {
            int iIntValue = c1263120irj.LIZJ.get(i).intValue();
            c1263320is3.LIZ.put(String.valueOf(iIntValue), LIZIZ(iIntValue, memoryInfo, c1263340is5LIZJ));
        }
        HashMap map = new HashMap();
        if (!z) {
            int i2 = LIZIZ + 1;
            LIZIZ = i2;
            map.put("reportTimes", String.valueOf(i2));
        }
        map.put("core_data", Boolean.valueOf(z));
        map.put("collect_time_point", String.valueOf(j));
        map.put("report_type", reportType.name());
        LJFF(ApplicationHolder.getApplication().getApplicationContext(), "prf_memory_usage_v2", c1263320is3, map);
    }

    public static void LJFF(Context context, String str, C1263320is3 c1263320is3, Map<String, Object> map) throws JSONException {
        C1289540jYL c1289540jYL = new C1289540jYL();
        c1289540jYL.LIZ(c1263320is3.LIZ, "memory_detail");
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            c1289540jYL.LIZ(entry.getValue(), (String) entry.getKey());
        }
        c1289540jYL.LIZIZ("is_background", String.valueOf(!ActivityLifeObserver.getInstance().isForeground()));
        c1289540jYL.LIZIZ("memory_info", LJFF);
        c1289540jYL.LIZIZ("memory_info_fragment", LJI);
        c1289540jYL.LIZIZ("process_name", ToolUtils.getCurProcessName(context));
        c1289540jYL.LIZ(Boolean.valueOf(Process.is64Bit()), "is_64_app");
        c1289540jYL.LIZ(Boolean.valueOf(c1263320is3.LJFF), "is_new_create");
        if (!TextUtils.isEmpty(LJII)) {
            c1289540jYL.LIZIZ("scene_tag", LJII);
        }
        LIZ(context, str, c1289540jYL.LIZJ());
    }
}
