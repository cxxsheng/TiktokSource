package com.bytedance.android.ug.legacy.api.desktopguide.utils;

import O.O;
import X.C1110340etJ;
import X.C1110520etb;
import android.text.TextUtils;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DesktopGuideMonitorModel {
    public static boolean LIZLLL;
    public static List<? extends Map<String, String>> LJ;
    public static final DesktopGuideMonitorModel LIZ = new DesktopGuideMonitorModel();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(70));
    public static final CopyOnWriteArrayList<Map<String, String>> LIZJ = new CopyOnWriteArrayList<>();
    public static final LinkedHashSet<String> LJFF = new LinkedHashSet<>();

    public final synchronized void LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveDesktopAppMonitorInfoList() called with: mMonitorList = ");
        CopyOnWriteArrayList<Map<String, String>> copyOnWriteArrayList = LIZJ;
        sb.append(copyOnWriteArrayList);
        ALog.i("DesktopGuideApmMonitor", StringBuilderCache.release(sb));
        if (!LIZLLL) {
            LJ = LIZ();
            LIZLLL = true;
        }
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((Keva) value).storeString("desktop_guide_monitor", FormatExtensionKtKt.toJSONString(copyOnWriteArrayList));
    }

    public final synchronized List<Map<String, String>> LIZ() {
        List<Map<String, String>> arrayList;
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        String string = ((Keva) value).getString("desktop_guide_monitor", "[]");
        if (TextUtils.isEmpty(string)) {
            return new ArrayList();
        }
        try {
            arrayList = (List) new Gson().fromJson(string, new TypeToken<List<? extends Map<String, ? extends String>>>() { // from class: X.01Sk
            }.getType());
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.api.des.ut.des24", "lodes4appmoili", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i("DesktopGuideApmMonitor", O.C("loadDesktopAppMonitorInfoList: ", e.getMessage()));
            arrayList = new ArrayList<>();
        }
        return arrayList;
    }

    public static void LIZIZ(DesktopRequestData desktopRequestData, String str) {
        String str2;
        String enterFrom;
        Pair[] pairArr = new Pair[4];
        String str3 = null;
        if (desktopRequestData != null) {
            str2 = desktopRequestData.LIZ;
        } else {
            str2 = null;
        }
        pairArr[0] = TuplesKt.to("scene_name", str2);
        if (desktopRequestData != null) {
            enterFrom = desktopRequestData.getEnterFrom();
        } else {
            enterFrom = null;
        }
        pairArr[1] = TuplesKt.to("enter_from", enterFrom);
        if (desktopRequestData != null) {
            str3 = desktopRequestData.LIZJ;
        }
        pairArr[2] = TuplesKt.to("pop_type", str3);
        pairArr[3] = TuplesKt.to("result", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_desktop_app_track_check_result", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(pairArr), "com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel", "com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel", "logDesktopAppCheckResult", "(Lcom/bytedance/android/ug/legacy/api/desktopguide/DesktopRequestData;Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(DesktopRequestData desktopRequestData, C1110520etb c1110520etb, C1110340etJ c1110340etJ, String str) {
        String str2;
        String enterFrom;
        String strLIZIZ;
        String strLIZJ;
        String strLIZLLL;
        String strLIZIZ2;
        Pair[] pairArr = new Pair[8];
        String str3 = null;
        if (desktopRequestData != null) {
            str2 = desktopRequestData.LIZ;
        } else {
            str2 = null;
        }
        pairArr[0] = TuplesKt.to("scene_name", str2);
        if (desktopRequestData != null) {
            enterFrom = desktopRequestData.getEnterFrom();
        } else {
            enterFrom = null;
        }
        pairArr[1] = TuplesKt.to("enter_from", enterFrom);
        if (c1110520etb != null) {
            strLIZIZ = c1110520etb.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        pairArr[2] = TuplesKt.to("pop_type", strLIZIZ);
        if (c1110340etJ != null) {
            strLIZJ = c1110340etJ.LIZJ();
        } else {
            strLIZJ = null;
        }
        pairArr[3] = TuplesKt.to("guide_mid_type", strLIZJ);
        if (c1110340etJ != null) {
            strLIZLLL = c1110340etJ.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        pairArr[4] = TuplesKt.to("install_type", strLIZLLL);
        if (c1110340etJ != null) {
            strLIZIZ2 = c1110340etJ.LIZIZ();
        } else {
            strLIZIZ2 = null;
        }
        pairArr[5] = TuplesKt.to("install_name", strLIZIZ2);
        if (desktopRequestData != null) {
            str3 = desktopRequestData.LJFF;
        }
        pairArr[6] = TuplesKt.to("trace_id", str3);
        pairArr[7] = TuplesKt.to("result", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_desktop_app_track_preload_result", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(pairArr), "com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel", "com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel", "logDesktopAppPreloadResult", "(Lcom/bytedance/android/ug/legacy/api/desktopguide/DesktopRequestData;Lcom/bytedance/android/ug/legacy/api/desktopguide/guidestrategy/DesktopGuideConfig;Lcom/bytedance/android/ug/legacy/api/desktopguide/installstrategy/DesktopInstallConfig;Ljava/lang/String;)V", "0");
    }

    public final void LIZLLL(DesktopRequestData desktopRequestData, C1110520etb c1110520etb, C1110340etJ c1110340etJ, String str, String str2, boolean z) {
        String str3;
        String enterFrom;
        String str4;
        String enterFrom2;
        String strLIZIZ;
        String strLIZJ;
        String strLIZLLL;
        String strLIZIZ2;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        Map<String, String> next;
        StringBuilder sb = new StringBuilder();
        if (desktopRequestData != null) {
            str3 = desktopRequestData.LIZ;
        } else {
            str3 = null;
        }
        sb.append(str3);
        sb.append('_');
        if (desktopRequestData != null) {
            enterFrom = desktopRequestData.getEnterFrom();
        } else {
            enterFrom = null;
        }
        sb.append(enterFrom);
        String string = sb.toString();
        Pair[] pairArr = new Pair[10];
        if (desktopRequestData != null) {
            str4 = desktopRequestData.LIZ;
        } else {
            str4 = null;
        }
        pairArr[0] = TuplesKt.to("scene_name", str4);
        if (desktopRequestData != null) {
            enterFrom2 = desktopRequestData.getEnterFrom();
        } else {
            enterFrom2 = null;
        }
        pairArr[1] = TuplesKt.to("enter_from", enterFrom2);
        if (c1110520etb != null) {
            strLIZIZ = c1110520etb.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        pairArr[2] = TuplesKt.to("pop_type", strLIZIZ);
        if (c1110340etJ != null) {
            strLIZJ = c1110340etJ.LIZJ();
        } else {
            strLIZJ = null;
        }
        pairArr[3] = TuplesKt.to("guide_mid_type", strLIZJ);
        if (c1110340etJ != null) {
            strLIZLLL = c1110340etJ.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        pairArr[4] = TuplesKt.to("install_type", strLIZLLL);
        if (c1110340etJ != null) {
            strLIZIZ2 = c1110340etJ.LIZIZ();
        } else {
            strLIZIZ2 = null;
        }
        pairArr[5] = TuplesKt.to("install_name", strLIZIZ2);
        if (desktopRequestData != null) {
            str5 = desktopRequestData.LJFF;
        } else {
            str5 = null;
        }
        pairArr[6] = TuplesKt.to("trace_id", str5);
        pairArr[7] = TuplesKt.to("result", str);
        if (LJFF.contains(string)) {
            str6 = ProfileManager.VERSION;
        } else {
            str6 = "0";
        }
        pairArr[8] = TuplesKt.to("has_pre_check", str6);
        pairArr[9] = TuplesKt.to("end_stage", str2);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (desktopRequestData != null && (str9 = desktopRequestData.LJFF) != null && str9.length() != 0) {
            Iterator<Map<String, String>> it = LIZJ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.get("trace_id"), str9)) {
                        for (Map.Entry<String, String> entry : mapMutableMapOf.entrySet()) {
                            String key = entry.getKey();
                            String value = entry.getValue();
                            if (value != null && value.length() != 0) {
                                next.put(key, value);
                            }
                        }
                    }
                } else {
                    next = null;
                    LIZJ.add(mapMutableMapOf);
                    break;
                }
            }
            LJFF();
            if (next != null) {
                mapMutableMapOf = next;
            }
        }
        if (z) {
            String str10 = mapMutableMapOf.get("enter_from");
            if (str10 != null && str10.length() != 0 && (str8 = mapMutableMapOf.get("trace_id")) != null && str8.length() != 0) {
                LJFF.remove(string);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_desktop_app_track_action_result", mapMutableMapOf, "com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel", "com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel", "logDesktopAppTrackAction", "(Lcom/bytedance/android/ug/legacy/api/desktopguide/DesktopRequestData;Lcom/bytedance/android/ug/legacy/api/desktopguide/guidestrategy/DesktopGuideConfig;Lcom/bytedance/android/ug/legacy/api/desktopguide/installstrategy/DesktopInstallConfig;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
            }
            if (desktopRequestData != null && (str7 = desktopRequestData.LJFF) != null && str7.length() != 0) {
                Iterator<Map<String, String>> it2 = LIZJ.iterator();
                while (it2.hasNext()) {
                    Map<String, String> next2 = it2.next();
                    if (Intrinsics.areEqual(next2.get("trace_id"), str7)) {
                        LIZJ.remove(next2);
                    }
                }
                LJFF();
            }
        }
    }
}
