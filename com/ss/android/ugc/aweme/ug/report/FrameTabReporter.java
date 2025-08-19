package com.ss.android.ugc.aweme.ug.report;

import O.O;
import X.C997103oM;
import Y.AConsumerS127S0100000_40;
import android.os.SystemClock;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.activitytab.ActivityTopicTabServiceImpl;
import com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.xtab.XTabService;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes42.dex */
public final class FrameTabReporter {
    public static final Map<String, Boolean> LIZ = new LinkedHashMap();
    public static final Map<String, Boolean> LIZIZ = new LinkedHashMap();
    public static final Map<String, Map<String, Object>> LIZJ = new LinkedHashMap();
    public static final Map<String, Map<String, Object>> LIZLLL = new LinkedHashMap();
    public static final Map<String, Long> LJ = new LinkedHashMap();
    public static final Set<String> LJFF;
    public static final Map<String, Map<String, Object>> LJI;
    public static final Map<String, Long> LJII;
    public static final Map<String, String> LJIIIIZZ;
    public static final Map<String, Integer> LJIIIZ;
    public static final Map<String, Long> LJIIJ;
    public static long LJIIJJI;
    public static boolean LJIIL;
    public static boolean LJIILIIL;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LJFF = linkedHashSet;
        LJI = new LinkedHashMap();
        LJII = new LinkedHashMap();
        LJIIIIZZ = new LinkedHashMap();
        LJIIIZ = new LinkedHashMap();
        LJIIJ = new LinkedHashMap();
        linkedHashSet.add("homepage_shopping_lite");
        linkedHashSet.add("mall");
        linkedHashSet.add("money");
        linkedHashSet.add("live");
        linkedHashSet.add("homepage_hot");
        linkedHashSet.add("homepage_follow");
        linkedHashSet.add("homepage_fusion_content");
        linkedHashSet.add("hotspot");
        linkedHashSet.add("hotspot_olympic");
        linkedHashSet.add("learn");
        linkedHashSet.add("nearby");
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS385S0000000_27.get$arr$(103), 76));
    }

    public static int LIZIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (StringsKt__StringsJVMKt.endsWith$default(path, "shopping/feed", false, 2, null)) {
            return 52;
        }
        StringsKt__StringsJVMKt.endsWith$default(path, "/aweme/v2/feed/", false, 2, null);
        return 0;
    }

    public static void LJIILIIL(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        LJIIJ(0, LIZJ(LIZIZ(path)), "success", null);
    }

    public static boolean LIZ(String str) {
        boolean z;
        Map<String, Boolean> map = LIZ;
        if (((LinkedHashMap) map).get(str) == null) {
            z = true;
        } else {
            z = false;
        }
        map.put(str, Boolean.valueOf(z));
        Boolean bool = (Boolean) ((LinkedHashMap) map).get(str);
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public static String LIZLLL(int i) {
        String str;
        if (i != 51) {
            if (i != 61) {
                if (i != 62) {
                    str = "";
                } else {
                    str = "homepage_activity3";
                }
            } else {
                str = "homepage_activity2";
            }
        } else {
            str = "homepage_activity";
        }
        IActivityTopicTabService iActivityTopicTabServiceLJJIII = ActivityTopicTabServiceImpl.LJJIII();
        if (!iActivityTopicTabServiceLJJIII.LIZLLL(str)) {
            return "";
        }
        return iActivityTopicTabServiceLJJIII.LJIIIIZZ(str);
    }

    public static void LJ(int i) {
        String strLIZJ = LIZJ(i);
        if (LJFF.contains(strLIZJ)) {
            Map<String, Long> map = LJIIJ;
            if (((LinkedHashMap) map).get(strLIZJ) == null) {
                map.put(strLIZJ, Long.valueOf(SystemClock.elapsedRealtime()));
            }
        }
    }

    public static String LIZJ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 7) {
                    if (i != 34) {
                        if (i != 37) {
                            if (i != 30) {
                                if (i != 31) {
                                    if (i != 51) {
                                        if (i != 52) {
                                            switch (i) {
                                                case 61:
                                                case BaseNotice.CREATOR /* 62 */:
                                                    break;
                                                case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                                                    return "money";
                                                default:
                                                    return "unkown_page_name";
                                            }
                                        } else {
                                            return "homepage_shopping_lite";
                                        }
                                    }
                                    if (!LJIILIIL) {
                                        LJIILIIL = true;
                                        String strLIZLLL = LIZLLL(51);
                                        if (strLIZLLL.length() > 0) {
                                            LJFF.add(strLIZLLL);
                                        }
                                        String strLIZLLL2 = LIZLLL(61);
                                        if (strLIZLLL2.length() > 0) {
                                            LJFF.add(strLIZLLL2);
                                        }
                                        String strLIZLLL3 = LIZLLL(62);
                                        if (strLIZLLL3.length() > 0) {
                                            LJFF.add(strLIZLLL3);
                                        }
                                    }
                                    return LIZLLL(i);
                                }
                                return "learn";
                            }
                            return String.valueOf(XTabService.INSTANCE.getShowingXTabChannel());
                        }
                        return "mall";
                    }
                    return "hotspot";
                }
                return "nearby";
            }
            return "homepage_follow";
        }
        return "homepage_hot";
    }

    public static void LJIILJJIL(String str) {
        long jLongValue;
        long jLongValue2;
        long jElapsedRealtime;
        int i;
        if (!LJFF.contains(str)) {
            return;
        }
        Map<String, Long> map = LJIIJ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        if (linkedHashMap.get(str) == null) {
            return;
        }
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) LIZJ;
        if (linkedHashMap2.get(O.C("dylite_homepage_tab_load_process", str)) != null) {
            LIZIZ.put(str, Boolean.TRUE);
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        Long l = (Long) ((LinkedHashMap) LJ).get(O.C("dylite_homepage_tab_load_process", str));
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            Long l2 = (Long) linkedHashMap.get(str);
            if (l2 != null) {
                jLongValue = l2.longValue();
            } else {
                jLongValue = 0;
            }
        }
        long j = jElapsedRealtime2 - jLongValue;
        map.put(str, null);
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) LIZLLL;
        Map map2 = (Map) linkedHashMap3.get(str);
        if (map2 != null) {
            map2.put("duration", Long.valueOf(j));
        }
        Map<String, Long> map3 = LJII;
        Long l3 = (Long) ((LinkedHashMap) map3).get(O.C("dylite_homepage_tab_load_process", str));
        if (l3 != null) {
            jLongValue2 = l3.longValue();
        } else {
            jLongValue2 = 0;
        }
        map3.put(O.C("dylite_homepage_tab_load_process", str), null);
        if (jLongValue2 == 0) {
            jElapsedRealtime = j;
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime() - jLongValue2;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("current_tab", str);
        eventMapBuilderNewBuilder.appendParam("page_status", (String) ((LinkedHashMap) LJIIIIZZ).get(str));
        eventMapBuilderNewBuilder.appendParam("real_duration", jElapsedRealtime);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        if (linkedHashMap2.get(O.C("dylite_homepage_tab_load_process", str)) == null) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("if_loading", i);
        eventMapBuilderNewBuilder.appendParam("is_cold_start", LIZ(O.C("dylite_homepage_tab_is_page_out", str)) ? 1 : 0);
        Map map4 = (Map) linkedHashMap3.get(str);
        if (map4 != null) {
            ArrayList arrayList = new ArrayList(map4.size());
            for (Map.Entry entry : map4.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
                arrayList.add(eventMapBuilderNewBuilder);
            }
        }
        ((LinkedHashMap) LIZLLL).clear();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_homepage_tab_is_page_out", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ug.report.FrameTabReporter", "com.ss.android.ugc.aweme.ug.report.FrameTabReporter", "reportPageJumpOutEvent", "(Ljava/lang/String;)V", "0");
    }

    public static void LJIIJJI(String path, String errorMsg) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        LJIIJ(0, LIZJ(LIZIZ(path)), "failed", errorMsg);
    }

    public static void LJIIL(int i, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        LJIIJ(Integer.valueOf(i), LIZJ(LIZIZ(path)), "start", null);
    }

    public static void LJIJJ(int i, String status, String str, int i2) {
        String str2 = str;
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        Intrinsics.checkNotNullParameter(status, "status");
        LJIJI(LIZJ(i), status, str2, null, null, null);
    }

    public static void LJIJJLI(String tabName, String status, String str, int i) {
        String str2 = str;
        if ((i & 4) != 0) {
            str2 = null;
        }
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(status, "status");
        LJIJI(tabName, status, str2, null, null, null);
    }

    public static void LJIIJ(Integer num, String tabName, String status, String str) {
        long jElapsedRealtime;
        Object obj;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(status, "status");
        if (!LJFF.contains(tabName)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tabName);
        sb.append(num);
        String strRelease = StringBuilderCache.release(sb);
        if (Intrinsics.areEqual(status, "start")) {
            LJIIJJI = SystemClock.elapsedRealtime();
            LJIIIZ.put(strRelease, num);
            jElapsedRealtime = 0;
            obj = num;
        } else {
            Map<String, Integer> map = LJIIIZ;
            Object obj2 = ((LinkedHashMap) map).get(strRelease);
            map.put(strRelease, null);
            jElapsedRealtime = SystemClock.elapsedRealtime() - LJIIJJI;
            obj = obj2;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("current_tab", tabName);
        eventMapBuilderNewBuilder.appendParam("status", status);
        eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
        eventMapBuilderNewBuilder.appendParam("query_type", obj);
        eventMapBuilderNewBuilder.appendParam("error_msg", str);
        eventMapBuilderNewBuilder.appendParam("is_foreground", !LJIIL ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("app_launch_duration", SystemClock.uptimeMillis() - C997103oM.LIZ.LJJIFFI);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_homepage_tab_net", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ug.report.FrameTabReporter", "com.ss.android.ugc.aweme.ug.report.FrameTabReporter", "reportNetRequestEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "0");
    }

    public static void LJI(int i, String status, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(status, "status");
        LJII(LIZJ(i), status, str, str2, str3);
    }

    public static void LJIILL(int i, String status, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(status, "status");
        LJIILLIIL(LIZJ(i), status, str, str2, str3);
    }

    public static void LJII(String tabName, String status, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(status, "status");
        if (!LJFF.contains(tabName)) {
            return;
        }
        LJIIIIZZ.put(tabName, status);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_method", str2);
        LJFF("dylite_homepage_tab_load_process", tabName, status, str3, str, linkedHashMap);
    }

    public static void LJIILLIIL(String tabName, String status, String str, String str2, String str3) {
        Object obj;
        Object obj2 = str2;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(status, "status");
        if (!LJFF.contains(tabName)) {
            return;
        }
        if (obj2 == null && Intrinsics.areEqual(status, "start")) {
            Map<String, Map<String, Object>> map = LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dylite_homepage_tab_load_process");
            sb.append(tabName);
            Map map2 = (Map) ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
            if (map2 != null && (obj = map2.get("enter_from")) != null && (obj instanceof String)) {
                obj2 = obj;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("container_type", str3);
        LJFF("dylite_homepage_tab_load_uri_process", tabName, status, str, (String) obj2, linkedHashMap);
    }

    public static void LJIJI(String tabName, String status, String str, String str2, Long l, String str3) {
        Object obj;
        Object obj2 = str2;
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(status, "status");
        if (!LJFF.contains(tabName)) {
            return;
        }
        if (obj2 == null && Intrinsics.areEqual(status, "start")) {
            Map<String, Map<String, Object>> map = LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dylite_homepage_tab_load_process");
            sb.append(tabName);
            Map map2 = (Map) ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
            if (map2 != null && (obj = map2.get("enter_from")) != null && (obj instanceof String)) {
                obj2 = obj;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("plugin_name", str3);
        linkedHashMap.put("plugin_load_time", l);
        LJFF("dylite_homepage_tab_plugin_process", tabName, status, str, (String) obj2, linkedHashMap);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.util.Map r20) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ug.report.FrameTabReporter.LJFF(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Map):void");
    }
}
