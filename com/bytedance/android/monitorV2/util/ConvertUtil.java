package com.bytedance.android.monitorV2.util;

import X.C1290790jaM;
import X.C1563800qgh;
import X.C1GWI;
import X.C2337881GWp;
import X.C2338161GXr;
import X.C2338481GYx;
import X.InterfaceC2322471Foo;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.InternalWatcher;
import com.bytedance.android.monitorV2.hybridSetting.Switches;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.android.monitorV2.hybridSetting.entity.CheckFilter;
import com.bytedance.android.monitorV2.hybridSetting.entity.SwitchConfig;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.JsonOptAB;
import com.ss.android.ugc.aweme.lancet.JsonOptLancet;
import com.ss.android.ugc.aweme.lancet.gson.bean.DataBean;
import com.ss.android.ugc.aweme.lancet.gson.bean.HybridResponseBean;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class ConvertUtil {
    public static C2337881GWp resToResponseStepOne(String str) {
        return com_bytedance_android_monitorV2_util_ConvertUtil_com_ss_android_ugc_aweme_lancet_JsonOptLancet_resToResponseStepOne(str);
    }

    public static C2337881GWp resToResponseStepTwo(String str) {
        return com_bytedance_android_monitorV2_util_ConvertUtil_com_ss_android_ugc_aweme_lancet_JsonOptLancet_resToResponseStepTwo(str);
    }

    public static C2337881GWp com_bytedance_android_monitorV2_util_ConvertUtil__resToResponseStepOne$___twin___(String str) {
        return resToResponseStepOne(JsonUtils.safeToJsonOb(str));
    }

    public static SwitchConfig toSwitchConfig(long j) {
        SwitchConfig switchConfig = new SwitchConfig();
        switchConfig.mConfig = j;
        Switches.resetAll(j);
        return switchConfig;
    }

    public static boolean isSampleForTea(String str) {
        if (C1GWI.LIZJ) {
            return true;
        }
        return HybridMultiMonitor.getInstance().getHybridSettingManager().getBidInfo().get(str).tea_switch;
    }

    public static int isSampleForAllEventName(String str) {
        if (C1GWI.LIZJ) {
            return 1;
        }
        Map<String, Integer> allEventSample = HybridMultiMonitor.getInstance().getHybridSettingManager().getAllEventSample();
        if (!allEventSample.containsKey(str)) {
            return -1;
        }
        return allEventSample.get(str).intValue();
    }

    public static Map<String, Integer> toEventSampleMap(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (jSONObject == null) {
            return map;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, Integer.valueOf(JsonUtils.safeOptInt(jSONObject, next)));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.con22", "tesam2ma", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException("startup_handle", th);
        }
        return map;
    }

    public static Set<String> toHostWhiteSet(JSONArray jSONArray) {
        HashSet hashSet = new HashSet();
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        hashSet.add(jSONArray.optString(i));
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.con22", "thoswhise", "java/lang/Throwable", ProfileManager.VERSION);
                ExceptionUtil.handleException(th);
            }
        }
        return hashSet;
    }

    public static C2337881GWp resToResponseStepOne(JSONObject jSONObject) {
        C2337881GWp c2337881GWp = new C2337881GWp();
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            c2337881GWp.LIZJ = JsonUtils.safeOptLong(jSONObjectOptJSONObject, "update_time");
            c2337881GWp.LIZLLL = JsonUtils.safeOptInt(jSONObjectOptJSONObject, "duration");
            c2337881GWp.LJ = JsonUtils.safeOptLong(jSONObjectOptJSONObject, "setting_id");
            c2337881GWp.LIZIZ = toSwitchConfig(JsonUtils.safeOptLong(jSONObjectOptJSONObject, "enable_switch"));
            c2337881GWp.LJFF = toEventSampleMap(JsonUtils.safeOptJsonObj(jSONObjectOptJSONObject, "all_event_sample"));
            c2337881GWp.LJI = toHostWhiteSet(JsonUtils.safeOptJsonArray(jSONObjectOptJSONObject, "host_list"));
            c2337881GWp.LJII = toCheckFilter(JsonUtils.safeOptJsonObj(jSONObjectOptJSONObject, "check_filter"));
            return c2337881GWp;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.con22", "res4tres1steone", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException("startup_handle", th);
            return c2337881GWp;
        }
    }

    public static CheckFilter toCheckFilter(JSONObject jSONObject) {
        CheckFilter checkFilter = new CheckFilter();
        try {
            JSONObject jSONObjectSafeOptJsonObj = JsonUtils.safeOptJsonObj(jSONObject, "filter");
            HashMap map = new HashMap();
            for (String str : InterfaceC2322471Foo.LIZ) {
                map.put(str, JsonUtils.jsonArrToList(JsonUtils.safeOptJsonArray(jSONObjectSafeOptJsonObj, str)));
            }
            return new CheckFilter(map, JsonUtils.jsonArrToList(JsonUtils.safeOptJsonArray(jSONObject, "category")), JsonUtils.safeOptStr(jSONObject, "id"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.con22", "tchfil", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
            return checkFilter;
        }
    }

    public static C2337881GWp com_bytedance_android_monitorV2_util_ConvertUtil__resToResponseStepTwo$___twin___(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2337881GWp c2337881GWp = new C2337881GWp();
        try {
            JSONObject jSONObjectOptJSONObject = JsonUtils.safeToJsonOb(str).optJSONObject("data");
            c2337881GWp.LIZ = toBidInfo(JsonUtils.safeOptJsonObj(jSONObjectOptJSONObject, "bid_info"), JsonUtils.safeOptLong(jSONObjectOptJSONObject, "setting_id"), false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("monitor setting parse bid cost: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            MonitorLog.d("HybridMonitor", StringBuilderCache.release(sb));
            HashMap map = new HashMap();
            map.put("bid_count", Long.valueOf(c2337881GWp.LIZ.bidInfoMap.size()));
            map.put("regex_count", Long.valueOf(c2337881GWp.LIZ.regexList.size()));
            map.put("setting_parse_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            HashMap map2 = new HashMap();
            map2.put("setting_parse_type", "json");
            InternalWatcher.LIZ(null, "setting_parse_perf", map2, map);
            return c2337881GWp;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.con22", "com_bytedance_android_monitorV2_util_ConvertUtil__resToResponseStepTwo$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException("startup_handle", th);
            return c2337881GWp;
        }
    }

    public static C2337881GWp com_bytedance_android_monitorV2_util_ConvertUtil_com_ss_android_ugc_aweme_lancet_JsonOptLancet_resToResponseStepOne(String str) {
        if (!JsonOptAB.LIZ()) {
            return com_bytedance_android_monitorV2_util_ConvertUtil__resToResponseStepOne$___twin___(str);
        }
        C2337881GWp c2337881GWp = new C2337881GWp();
        try {
            DataBean data = ((HybridResponseBean) GsonUtil.fromJson(str, HybridResponseBean.class)).getData();
            c2337881GWp.LIZJ = data.getUpdateTime();
            c2337881GWp.LIZLLL = data.getDuration();
            c2337881GWp.LJ = data.getSettingId();
            c2337881GWp.LIZIZ = toSwitchConfig(data.getEnableSwitch());
            JsonObject allEventSample = data.getAllEventSample();
            HashMap map = new HashMap(allEventSample.size());
            for (Map.Entry<String, JsonElement> entry : allEventSample.entrySet()) {
                map.put(entry.getKey(), Integer.valueOf(entry.getValue().getAsInt()));
            }
            c2337881GWp.LJFF = map;
            c2337881GWp.LJI = data.getHostList();
            c2337881GWp.LJII = JsonOptLancet.toCheckFilter(data.getCheckFilter());
            return c2337881GWp;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.con22", "com_bytedance_android_monitorV2_util_ConvertUtil_com_ss_android_ugc_aweme_lancet_JsonOptLancet_resToResponseStepOne", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException("startup_handle", th);
            return c2337881GWp;
        }
    }

    public static C2337881GWp com_bytedance_android_monitorV2_util_ConvertUtil_com_ss_android_ugc_aweme_lancet_JsonOptLancet_resToResponseStepTwo(String str) {
        if (!JsonOptAB.LIZ()) {
            return com_bytedance_android_monitorV2_util_ConvertUtil__resToResponseStepTwo$___twin___(str);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2337881GWp c2337881GWp = new C2337881GWp();
        try {
            c2337881GWp.LIZ = toBidInfo(new JSONObject(C1290790jaM.LIZIZ(str, new String[]{"data", "bid_info"})), Long.parseLong(C1290790jaM.LIZIZ(str, new String[]{"data", "setting_id"}).trim()), false);
            HashMap map = new HashMap();
            map.put("bid_count", Long.valueOf(c2337881GWp.LIZ.bidInfoMap.size()));
            map.put("regex_count", Long.valueOf(c2337881GWp.LIZ.regexList.size()));
            map.put("setting_parse_time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            InternalWatcher.LIZ(null, "setting_parse_perf", null, map);
            return c2337881GWp;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.con22", "com_bytedance_android_monitorV2_util_ConvertUtil_com_ss_android_ugc_aweme_lancet_JsonOptLancet_resToResponseStepTwo", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException("startup_handle", th);
            return c2337881GWp;
        }
    }

    public static boolean isSampleForContainer(String str, BidInfo.BidConfig bidConfig) {
        if (C1GWI.LIZJ) {
            return true;
        }
        str.getClass();
        if (!str.equals("containerError")) {
            return false;
        }
        return bidConfig.container_error;
    }

    public static int isSampleForEventName(String str, String str2) {
        if (C1GWI.LIZJ) {
            return 1;
        }
        Map<String, Integer> eventNameSample = HybridMultiMonitor.getInstance().getHybridSettingManager().getBidInfo().getEventNameSample(str);
        if (!eventNameSample.containsKey(str2)) {
            return -1;
        }
        return eventNameSample.get(str2).intValue();
    }

    public static boolean isSampleForCustom(BidInfo.BidConfig bidConfig, int i) {
        boolean z;
        if (C1GWI.LIZJ) {
            return true;
        }
        switch (i) {
            case 0:
                z = bidConfig.custom_p0;
                break;
            case 1:
                z = bidConfig.custom_p1;
                break;
            case 2:
                z = bidConfig.custom_p2;
                break;
            case 3:
                z = bidConfig.custom_p3;
                break;
            case 4:
                z = bidConfig.custom_p4;
                break;
            case 5:
                z = bidConfig.custom_p5;
                break;
            case 6:
                z = bidConfig.custom_p6;
                break;
            case 7:
                z = bidConfig.custom_p7;
                break;
            default:
                z = bidConfig.custom_p8;
                break;
        }
        if (!C1563800qgh.LIZJ) {
            MonitorLog.i("CustomMonitor", String.format("canSample level: %s, sampleHit: %b, use: %s", Integer.valueOf(i), Boolean.valueOf(z), bidConfig.bid));
        }
        return z;
    }

    public static void setSample(BidInfo.BidConfig bidConfig, int i) {
        switch (i) {
            case 0:
                bidConfig.custom_p0 = true;
                break;
            case 1:
                bidConfig.custom_p1 = true;
                break;
            case 2:
                bidConfig.custom_p2 = true;
                break;
            case 3:
                bidConfig.custom_p3 = true;
                break;
            case 4:
                bidConfig.custom_p4 = true;
                break;
            case 5:
                bidConfig.custom_p5 = true;
                break;
            case 6:
                bidConfig.custom_p6 = true;
                break;
            case 7:
                bidConfig.custom_p7 = true;
                break;
            case 8:
                bidConfig.custom_p8 = true;
                break;
            case 9:
                bidConfig.perf_web = true;
                break;
            case 10:
                bidConfig.ajax_web = true;
                break;
            case 11:
                bidConfig.static_perf_web = true;
                break;
            case 12:
                bidConfig.static_error_web = true;
                break;
            case 13:
                bidConfig.js_exception_web = true;
                break;
            case 14:
                bidConfig.blank_web = true;
                break;
            case 15:
                bidConfig.fetch_error_web = true;
                break;
            case 16:
                bidConfig.jsb_error_web = true;
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                bidConfig.jsb_perf_web = true;
                break;
            case 18:
                bidConfig.falcon_perf_web = true;
                break;
            case 19:
                bidConfig.native_error_web = true;
                break;
            case 20:
                bidConfig.navigation_start_web = true;
                break;
            case 21:
                bidConfig.static_sri_web = true;
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                bidConfig.performance_lynx = true;
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                bidConfig.blank_lynx = true;
                break;
            case 24:
                bidConfig.fetch_error_lynx = true;
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                bidConfig.jsb_error_lynx = true;
                break;
            case 26:
                bidConfig.jsb_perf_lynx = true;
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                bidConfig.native_error_lynx = true;
                break;
            case 28:
                bidConfig.navigation_start_lynx = true;
                break;
            case 29:
                bidConfig.performance_reactnative = true;
                break;
            case 30:
                bidConfig.blank_reactnative = true;
                break;
            case 31:
                bidConfig.fetch_error_reactnative = true;
                break;
            case 32:
                bidConfig.jsb_error_reactnative = true;
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                bidConfig.native_error_reactnative = true;
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                bidConfig.container_error = true;
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                bidConfig.js_exception_lynx = true;
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                bidConfig.static_error_lynx = true;
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                bidConfig.tea_switch = true;
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                bidConfig.res_loader_perf_web = true;
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                bidConfig.res_loader_perf_template_web = true;
                break;
            case 40:
                bidConfig.res_loader_error_web = true;
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                bidConfig.res_loader_error_template_web = true;
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                bidConfig.res_loader_perf_lynx = true;
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                bidConfig.res_loader_perf_template_lynx = true;
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                bidConfig.res_loader_error_lynx = true;
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                bidConfig.res_loader_error_template_lynx = true;
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isReportForWebSample(java.lang.String r6, com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo.BidConfig r7) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitorV2.util.ConvertUtil.isReportForWebSample(java.lang.String, com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo$BidConfig):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isSampleForLynx(java.lang.String r6, com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo.BidConfig r7) {
        /*
            boolean r0 = X.C1GWI.LIZJ
            r5 = 1
            if (r0 == 0) goto L6
            return r5
        L6:
            r6.getClass()
            int r0 = r6.hashCode()
            r1 = 3
            r4 = 2
            r3 = 0
            switch(r0) {
                case -1480388560: goto Ld1;
                case -1323516222: goto Lc3;
                case -892481938: goto Lb7;
                case -588767010: goto Lad;
                case 93819220: goto La1;
                case 194292771: goto L95;
                case 281935726: goto L8a;
                case 299602137: goto L7f;
                case 831602183: goto L74;
                case 1008268974: goto L69;
                case 1157772918: goto L5e;
                case 1521451035: goto L53;
                case 1727072305: goto L48;
                case 1830775838: goto L3d;
                case 1910899023: goto L32;
                default: goto L13;
            }
        L13:
            r2 = 0
        L14:
            boolean r0 = X.C1563800qgh.LIZJ
            if (r0 != 0) goto L31
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r1[r3] = r6
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r1[r5] = r0
            java.lang.String r0 = r7.bid
            r1[r4] = r0
            java.lang.String r0 = "sampling eventType: %s, sampleHit: %b, use: %s"
            java.lang.String r1 = java.lang.String.format(r0, r1)
            java.lang.String r0 = "HybridMonitor"
            com.bytedance.android.monitorV2.logger.MonitorLog.i(r0, r1)
        L31:
            return r2
        L32:
            java.lang.String r0 = "jsbError"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L13
            boolean r2 = r7.jsb_error_lynx
            goto L14
        L3d:
            java.lang.String r0 = "res_loader_error_template"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L13
            boolean r2 = r7.res_loader_error_template_lynx
            goto L14
        L48:
            java.lang.String r0 = "nativeError"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L13
            boolean r2 = r7.native_error_lynx
            goto L14
        L53:
            java.lang.String r0 = "res_loader_error"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L13
            boolean r2 = r7.res_loader_error_lynx
            goto L14
        L5e:
            java.lang.String r0 = "res_loader_perf"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L13
            boolean r2 = r7.res_loader_perf_lynx
            goto L14
        L69:
            java.lang.String r0 = "navigationStart"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L13
            boolean r2 = r7.navigation_start_lynx
            goto L14
        L74:
            java.lang.String r0 = "containerError"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L13
            boolean r2 = r7.container_error
            goto L14
        L7f:
            java.lang.String r0 = "js_exception"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L13
            boolean r2 = r7.js_exception_lynx
            goto L14
        L8a:
            java.lang.String r0 = "fetchError"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L13
            boolean r2 = r7.fetch_error_lynx
            goto L14
        L95:
            java.lang.String r0 = "res_loader_perf_template"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L13
            boolean r2 = r7.res_loader_perf_template_lynx
            goto L14
        La1:
            java.lang.String r0 = "blank"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L13
            boolean r2 = r7.blank_lynx
            goto L14
        Lad:
            java.lang.String r0 = "jsbPerfV2"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Lcd
            goto L13
        Lb7:
            java.lang.String r0 = "static"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L13
            boolean r2 = r7.static_error_lynx
            goto L14
        Lc3:
            java.lang.String r0 = "jsbPerf"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto Lcd
            goto L13
        Lcd:
            boolean r2 = r7.jsb_perf_lynx
            goto L14
        Ld1:
            java.lang.String r0 = "performance"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L13
            boolean r2 = r7.performance_lynx
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitorV2.util.ConvertUtil.isSampleForLynx(java.lang.String, com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo$BidConfig):boolean");
    }

    public static BidInfo.BidConfig convertSample(BidInfo.BidConfig bidConfig, long j, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 != 0) {
                j >>= 1;
            }
            if (j % 2 == 1) {
                setSample(bidConfig, i2);
            }
        }
        return bidConfig;
    }

    public static BidInfo toBidInfo(JSONObject jSONObject, long j, boolean z) {
        BidInfo bidInfo = new BidInfo();
        if (jSONObject == null) {
            return bidInfo;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                JSONObject jSONObjectSafeOptJsonObj = JsonUtils.safeOptJsonObj(jSONObject, next);
                long jSafeOptLong = JsonUtils.safeOptLong(jSONObjectSafeOptJsonObj, "hit_sample");
                BidInfo.BidConfig bidConfig = new BidInfo.BidConfig(next);
                bidConfig.hitSample = jSafeOptLong;
                try {
                    bidConfig.settingId = j;
                    bidConfig.eventNameSample = toEventSampleMap(JsonUtils.safeOptJsonObj(jSONObjectSafeOptJsonObj, "event_name_sample"));
                    Map<String, BidInfo.BidConfig> map = bidInfo.bidInfoMap;
                    convertSample(bidConfig, jSafeOptLong, 46);
                    map.put(next, bidConfig);
                    JSONArray jSONArrayOptJSONArray = jSONObjectSafeOptJsonObj.optJSONArray("regex_list");
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            try {
                                String strOptString = jSONArrayOptJSONArray.optString(i);
                                if (z) {
                                    bidInfo.regexList.add(new C2338161GXr(next, strOptString));
                                } else {
                                    bidInfo.regexList.add(new C2338481GYx(next, new Regex(strOptString)));
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.con22", "tbidi", "java/lang/Throwable", ProfileManager.VERSION);
                                ExceptionUtil.handleException("startup_handle", th);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    CatcherTrace.reportThrowable(th, "c.b.a.mon1.uti.con22", "tbidi", "java/lang/Throwable", ProfileManager.VERSION);
                    ExceptionUtil.handleException("startup_handle", th);
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        Collections.sort(bidInfo.regexList);
        return bidInfo;
    }
}
