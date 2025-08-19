package com.bytedance.timon.network.trans.detect.detector;

import X.C1242280iK7;
import X.C1242830iL0;
import X.C1242880iL5;
import X.C1242890iL6;
import X.C1243010iLI;
import X.C719402kf;
import X.C722402l9;
import X.C903940ZRl;
import android.app.Application;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.network.api.INetworkComplianceApi;
import com.bytedance.timon.network.api.model.TMContentDetectionItem;
import com.bytedance.timon.network.trans.detect.config.TransDetectConfigManager;
import com.bytedance.timonbase.TMEnv;
import com.bytedance.timonbase.permission.PermissionChecker;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.scene.PageDataManager;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class TransRequestDetector implements INetworkComplianceApi {
    public static final Map<Integer, Integer> LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(-1, 3), TuplesKt.to(0, 4));
    public final Gson LIZ = new Gson();

    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
    public final String name() {
        return "trans_request_detector";
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
    public final INetworkComplianceApi.Type LIZ() {
        return INetworkComplianceApi.Type.REQUEST_GUARD;
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
    public final INetworkComplianceApi.Priority priority() {
        return INetworkComplianceApi.Priority.MIDDLE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:207:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x060a  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0629  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x05cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.bytedance.timon.network.api.model.TMContentDetectionItem r26) {
        /*
            Method dump skipped, instructions count: 2224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.network.trans.detect.detector.TransRequestDetector.LJI(com.bytedance.timon.network.api.model.TMContentDetectionItem):void");
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
    public final C1243010iLI LIZIZ(C1242280iK7 c1242280iK7) {
        Lazy lazy = TMThreadUtils.LIZ;
        TMThreadUtils.LIZ(new ALambdaS552S0200000_27(this, c1242280iK7, 21));
        return null;
    }

    public static String LJIIIZ(String str) {
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, "\n", "", false, 4, (Object) null), "\r", "", false, 4, (Object) null), " ", "", false, 4, (Object) null);
        if (strReplace$default != null) {
            return StringsKt__StringsKt.trim((CharSequence) strReplace$default).toString();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    public static String LIZLLL(Map map) {
        String strRelease = "";
        for (Map.Entry entry : map.entrySet()) {
            if (strRelease.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                strRelease = StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(LIZJ(entry.getValue()));
            strRelease = StringBuilderCache.release(sb2);
        }
        return LJIIIZ(strRelease);
    }

    public static String LIZJ(Object obj) throws UnsupportedEncodingException {
        boolean z;
        if (obj instanceof List) {
            String strRelease = "";
            for (Object obj2 : (List) obj) {
                if (strRelease.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strRelease);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    strRelease = StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(LIZJ(obj2));
                strRelease = StringBuilderCache.release(sb2);
            }
            if (strRelease == null) {
                return null;
            }
            return LJIIIZ(strRelease);
        }
        String strLJIIIZ = LJIIIZ(String.valueOf(obj));
        try {
            String strDecode = URLDecoder.decode(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(strLJIIIZ, "%(?![0-9a-fA-F]{2})", "%25", false, 4, (Object) null), "\\+", "%2B", false, 4, (Object) null), "UTF-8");
            Intrinsics.checkExpressionValueIsNotNull(strDecode, "URLDecoder.decode(safeContent, \"UTF-8\")");
            strLJIIIZ = strDecode;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.n.trans.detect.det19.TransRequestDetector", "contentString", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (strLJIIIZ == null) {
            return null;
        }
        return LJIIIZ(strLJIIIZ);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Pair LJII(String str, HashMap map) {
        Set set;
        Set set2;
        Set set3;
        Map map2;
        Set set4;
        List list;
        Set set5;
        List list2;
        Map map3;
        Map map4;
        Set set6;
        List list3;
        Set set7;
        List list4;
        Set set8;
        List list5;
        Map map5;
        Map map6;
        Set set9;
        List list6;
        Set set10;
        List list7;
        Set set11;
        List list8;
        Set set12;
        Set set13;
        Set set14;
        Set set15;
        Set set16;
        Set set17;
        Set set18;
        Set set19;
        Set set20;
        Set set21;
        Set set22;
        Set set23;
        Set set24;
        Set set25;
        Set set26;
        Set set27;
        Set set28;
        Set set29;
        Set set30;
        Set set31;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List list9 = null;
        list = null;
        List list10 = null;
        list9 = null;
        list = null;
        List list11 = null;
        list9 = null;
        list = null;
        List list12 = null;
        list9 = null;
        list = null;
        List list13 = null;
        list9 = null;
        list = null;
        List list14 = null;
        list9 = null;
        list = null;
        List list15 = null;
        list9 = null;
        list = null;
        List list16 = null;
        list9 = null;
        list = null;
        List list17 = null;
        list9 = null;
        list = null;
        List list18 = null;
        list9 = null;
        list = null;
        List list19 = null;
        list9 = null;
        list = null;
        List list20 = null;
        list9 = null;
        list = null;
        List list21 = null;
        list9 = null;
        list = null;
        List list22 = null;
        list9 = null;
        list = null;
        List list23 = null;
        list9 = null;
        list = null;
        List list24 = null;
        list9 = null;
        list = null;
        List list25 = null;
        list9 = null;
        list = null;
        List list26 = null;
        list9 = null;
        list = null;
        List list27 = null;
        list9 = null;
        list = null;
        List list28 = null;
        list9 = null;
        list = null;
        List list29 = null;
        list9 = null;
        list9 = null;
        list9 = null;
        list9 = null;
        list = null;
        List list30 = null;
        list9 = null;
        list = null;
        List list31 = null;
        list9 = null;
        list = null;
        List list32 = null;
        list9 = null;
        list9 = null;
        if (str != null) {
            switch (str.hashCode()) {
                case -1897135820:
                    if (str.equals("station")) {
                        Pair pair = (Pair) map.get("station_items");
                        if (pair != null && (set = (Set) pair.getFirst()) != null) {
                            list32 = CollectionsKt___CollectionsKt.toList(set);
                        }
                        Pair pair2 = (Pair) map.get("station_items");
                        list9 = list32;
                        if (pair2 != null) {
                            Map map7 = (Map) pair2.getSecond();
                            list9 = list32;
                            if (map7 != null) {
                                linkedHashMap.putAll(map7);
                                list9 = list32;
                                break;
                            }
                        }
                    }
                    break;
                case -1814943484:
                    if (str.equals("mac_address")) {
                        Pair pair3 = (Pair) map.get("mac_address_items");
                        if (pair3 != null && (set2 = (Set) pair3.getFirst()) != null) {
                            list31 = CollectionsKt___CollectionsKt.toList(set2);
                        }
                        Pair pair4 = (Pair) map.get("mac_address_items");
                        list9 = list31;
                        if (pair4 != null) {
                            Map map8 = (Map) pair4.getSecond();
                            list9 = list31;
                            if (map8 != null) {
                                linkedHashMap.putAll(map8);
                                list9 = list31;
                                break;
                            }
                        }
                    }
                    break;
                case -1600397930:
                    if (str.equals("clipboard")) {
                        Pair pair5 = (Pair) map.get("clipboard_items");
                        if (pair5 != null && (set3 = (Set) pair5.getFirst()) != null) {
                            list30 = CollectionsKt___CollectionsKt.toList(set3);
                        }
                        Pair pair6 = (Pair) map.get("clipboard_items");
                        list9 = list30;
                        if (pair6 != null) {
                            Map map9 = (Map) pair6.getSecond();
                            list9 = list30;
                            if (map9 != null) {
                                linkedHashMap.putAll(map9);
                                list9 = list30;
                                break;
                            }
                        }
                    }
                    break;
                case -1517721395:
                    if (str.equals("applist_time")) {
                        ArrayList arrayList = new ArrayList();
                        Pair pair7 = (Pair) map.get("first_install_time_items");
                        if (pair7 != null && (set5 = (Set) pair7.getFirst()) != null && (list2 = CollectionsKt___CollectionsKt.toList(set5)) != null) {
                            arrayList.addAll(list2);
                        }
                        Pair pair8 = (Pair) map.get("last_update_time_items");
                        if (pair8 != null && (set4 = (Set) pair8.getFirst()) != null && (list = CollectionsKt___CollectionsKt.toList(set4)) != null) {
                            arrayList.addAll(list);
                        }
                        Pair pair9 = (Pair) map.get("first_install_time_items");
                        if (pair9 != null && (map2 = (Map) pair9.getSecond()) != null) {
                            linkedHashMap.putAll(map2);
                        }
                        Pair pair10 = (Pair) map.get("last_update_time_items");
                        list9 = arrayList;
                        if (pair10 != null) {
                            Map map10 = (Map) pair10.getSecond();
                            list9 = arrayList;
                            if (map10 != null) {
                                linkedHashMap.putAll(map10);
                                list9 = arrayList;
                                break;
                            }
                        }
                    }
                    break;
                case -1468244204:
                    if (str.equals("storage_systemSize")) {
                        ArrayList arrayList2 = new ArrayList();
                        Pair pair11 = (Pair) map.get("systemSize_B_items");
                        if (pair11 != null && (set8 = (Set) pair11.getFirst()) != null && (list5 = CollectionsKt___CollectionsKt.toList(set8)) != null) {
                            arrayList2.addAll(list5);
                        }
                        Pair pair12 = (Pair) map.get("systemSize_KB_items");
                        if (pair12 != null && (set7 = (Set) pair12.getFirst()) != null && (list4 = CollectionsKt___CollectionsKt.toList(set7)) != null) {
                            arrayList2.addAll(list4);
                        }
                        Pair pair13 = (Pair) map.get("systemSize_MB_items");
                        if (pair13 != null && (set6 = (Set) pair13.getFirst()) != null && (list3 = CollectionsKt___CollectionsKt.toList(set6)) != null) {
                            arrayList2.addAll(list3);
                        }
                        Pair pair14 = (Pair) map.get("systemSize_B_items");
                        if (pair14 != null && (map4 = (Map) pair14.getSecond()) != null) {
                            linkedHashMap.putAll(map4);
                        }
                        Pair pair15 = (Pair) map.get("systemSize_KB_items");
                        if (pair15 != null && (map3 = (Map) pair15.getSecond()) != null) {
                            linkedHashMap.putAll(map3);
                        }
                        Pair pair16 = (Pair) map.get("systemSize_MB_items");
                        list9 = arrayList2;
                        if (pair16 != null) {
                            Map map11 = (Map) pair16.getSecond();
                            list9 = arrayList2;
                            if (map11 != null) {
                                linkedHashMap.putAll(map11);
                                list9 = arrayList2;
                                break;
                            }
                        }
                    }
                    break;
                case -1203170784:
                    if (str.equals("storage_systemFreeSize")) {
                        ArrayList arrayList3 = new ArrayList();
                        Pair pair17 = (Pair) map.get("systemFreeSize_B_items");
                        if (pair17 != null && (set11 = (Set) pair17.getFirst()) != null && (list8 = CollectionsKt___CollectionsKt.toList(set11)) != null) {
                            arrayList3.addAll(list8);
                        }
                        Pair pair18 = (Pair) map.get("systemFreeSize_KB_items");
                        if (pair18 != null && (set10 = (Set) pair18.getFirst()) != null && (list7 = CollectionsKt___CollectionsKt.toList(set10)) != null) {
                            arrayList3.addAll(list7);
                        }
                        Pair pair19 = (Pair) map.get("systemFreeSize_MB_items");
                        if (pair19 != null && (set9 = (Set) pair19.getFirst()) != null && (list6 = CollectionsKt___CollectionsKt.toList(set9)) != null) {
                            arrayList3.addAll(list6);
                        }
                        Pair pair20 = (Pair) map.get("systemFreeSize_B_items");
                        if (pair20 != null && (map6 = (Map) pair20.getSecond()) != null) {
                            linkedHashMap.putAll(map6);
                        }
                        Pair pair21 = (Pair) map.get("systemFreeSize_KB_items");
                        if (pair21 != null && (map5 = (Map) pair21.getSecond()) != null) {
                            linkedHashMap.putAll(map5);
                        }
                        Pair pair22 = (Pair) map.get("systemFreeSize_MB_items");
                        list9 = arrayList3;
                        if (pair22 != null) {
                            Map map12 = (Map) pair22.getSecond();
                            list9 = arrayList3;
                            if (map12 != null) {
                                linkedHashMap.putAll(map12);
                                list9 = arrayList3;
                                break;
                            }
                        }
                    }
                    break;
                case -905839116:
                    if (str.equals("serial")) {
                        Pair pair23 = (Pair) map.get("serial_items");
                        if (pair23 != null && (set12 = (Set) pair23.getFirst()) != null) {
                            list29 = CollectionsKt___CollectionsKt.toList(set12);
                        }
                        Pair pair24 = (Pair) map.get("serial_items");
                        list9 = list29;
                        if (pair24 != null) {
                            Map map13 = (Map) pair24.getSecond();
                            list9 = list29;
                            if (map13 != null) {
                                linkedHashMap.putAll(map13);
                                list9 = list29;
                                break;
                            }
                        }
                    }
                    break;
                case -612351174:
                    if (str.equals("phone_number")) {
                        Pair pair25 = (Pair) map.get("phone_number_items");
                        if (pair25 != null && (set13 = (Set) pair25.getFirst()) != null) {
                            list28 = CollectionsKt___CollectionsKt.toList(set13);
                        }
                        Pair pair26 = (Pair) map.get("phone_number_items");
                        list9 = list28;
                        if (pair26 != null) {
                            Map map14 = (Map) pair26.getSecond();
                            list9 = list28;
                            if (map14 != null) {
                                linkedHashMap.putAll(map14);
                                list9 = list28;
                                break;
                            }
                        }
                    }
                    break;
                case -178324674:
                    if (str.equals("calendar")) {
                        Pair pair27 = (Pair) map.get("calendar_items");
                        if (pair27 != null && (set14 = (Set) pair27.getFirst()) != null) {
                            list27 = CollectionsKt___CollectionsKt.toList(set14);
                        }
                        Pair pair28 = (Pair) map.get("calendar_items");
                        list9 = list27;
                        if (pair28 != null) {
                            Map map15 = (Map) pair28.getSecond();
                            list9 = list27;
                            if (map15 != null) {
                                linkedHashMap.putAll(map15);
                                list9 = list27;
                                break;
                            }
                        }
                    }
                    break;
                case -89466789:
                    if (str.equals("applist_process_name")) {
                        Pair pair29 = (Pair) map.get("applist_process_name_items");
                        if (pair29 != null && (set15 = (Set) pair29.getFirst()) != null) {
                            list26 = CollectionsKt___CollectionsKt.toList(set15);
                        }
                        Pair pair30 = (Pair) map.get("applist_process_name_items");
                        list9 = list26;
                        if (pair30 != null) {
                            Map map16 = (Map) pair30.getSecond();
                            list9 = list26;
                            if (map16 != null) {
                                linkedHashMap.putAll(map16);
                                list9 = list26;
                                break;
                            }
                        }
                    }
                    break;
                case 3367:
                    if (str.equals("ip")) {
                        Pair pair31 = (Pair) map.get("ip_items");
                        if (pair31 != null && (set16 = (Set) pair31.getFirst()) != null) {
                            list25 = CollectionsKt___CollectionsKt.toList(set16);
                        }
                        Pair pair32 = (Pair) map.get("ip_items");
                        list9 = list25;
                        if (pair32 != null) {
                            Map map17 = (Map) pair32.getSecond();
                            list9 = list25;
                            if (map17 != null) {
                                linkedHashMap.putAll(map17);
                                list9 = list25;
                                break;
                            }
                        }
                    }
                    break;
                case 113879:
                    if (str.equals("sim")) {
                        Pair pair33 = (Pair) map.get("sim_items");
                        if (pair33 != null && (set17 = (Set) pair33.getFirst()) != null) {
                            list24 = CollectionsKt___CollectionsKt.toList(set17);
                        }
                        Pair pair34 = (Pair) map.get("sim_items");
                        list9 = list24;
                        if (pair34 != null) {
                            Map map18 = (Map) pair34.getSecond();
                            list9 = list24;
                            if (map18 != null) {
                                linkedHashMap.putAll(map18);
                                list9 = list24;
                                break;
                            }
                        }
                    }
                    break;
                case 114582:
                    if (str.equals("tac")) {
                        Pair pair35 = (Pair) map.get("tac_items");
                        if (pair35 != null && (set18 = (Set) pair35.getFirst()) != null) {
                            list23 = CollectionsKt___CollectionsKt.toList(set18);
                        }
                        Pair pair36 = (Pair) map.get("tac_items");
                        list9 = list23;
                        if (pair36 != null) {
                            Map map19 = (Map) pair36.getSecond();
                            list9 = list23;
                            if (map19 != null) {
                                linkedHashMap.putAll(map19);
                                list9 = list23;
                                break;
                            }
                        }
                    }
                    break;
                case 3236040:
                    if (str.equals("imei")) {
                        Pair pair37 = (Pair) map.get("imei_items");
                        if (pair37 != null && (set19 = (Set) pair37.getFirst()) != null) {
                            list22 = CollectionsKt___CollectionsKt.toList(set19);
                        }
                        Pair pair38 = (Pair) map.get("imei_items");
                        list9 = list22;
                        if (pair38 != null) {
                            Map map20 = (Map) pair38.getSecond();
                            list9 = list22;
                            if (map20 != null) {
                                linkedHashMap.putAll(map20);
                                list9 = list22;
                                break;
                            }
                        }
                    }
                    break;
                case 3236474:
                    if (str.equals("imsi")) {
                        Pair pair39 = (Pair) map.get("imsi_items");
                        if (pair39 != null && (set20 = (Set) pair39.getFirst()) != null) {
                            list21 = CollectionsKt___CollectionsKt.toList(set20);
                        }
                        Pair pair40 = (Pair) map.get("imsi_items");
                        list9 = list21;
                        if (pair40 != null) {
                            Map map21 = (Map) pair40.getSecond();
                            list9 = list21;
                            if (map21 != null) {
                                linkedHashMap.putAll(map21);
                                list9 = list21;
                                break;
                            }
                        }
                    }
                    break;
                case 3347635:
                    if (str.equals("meid")) {
                        Pair pair41 = (Pair) map.get("meid_items");
                        if (pair41 != null && (set21 = (Set) pair41.getFirst()) != null) {
                            list20 = CollectionsKt___CollectionsKt.toList(set21);
                        }
                        Pair pair42 = (Pair) map.get("meid_items");
                        list9 = list20;
                        if (pair42 != null) {
                            Map map22 = (Map) pair42.getSecond();
                            list9 = list20;
                            if (map22 != null) {
                                linkedHashMap.putAll(map22);
                                list9 = list20;
                                break;
                            }
                        }
                    }
                    break;
                case 3403373:
                    if (str.equals("oaid")) {
                        Pair pair43 = (Pair) map.get("oaid_items");
                        if (pair43 != null && (set22 = (Set) pair43.getFirst()) != null) {
                            list19 = CollectionsKt___CollectionsKt.toList(set22);
                        }
                        Pair pair44 = (Pair) map.get("oaid_items");
                        list9 = list19;
                        if (pair44 != null) {
                            Map map23 = (Map) pair44.getSecond();
                            list9 = list19;
                            if (map23 != null) {
                                linkedHashMap.putAll(map23);
                                list9 = list19;
                                break;
                            }
                        }
                    }
                    break;
                case 3539835:
                    if (str.equals("ssid")) {
                        Pair pair45 = (Pair) map.get("ssid_items");
                        if (pair45 != null && (set23 = (Set) pair45.getFirst()) != null) {
                            list18 = CollectionsKt___CollectionsKt.toList(set23);
                        }
                        Pair pair46 = (Pair) map.get("ssid_items");
                        list9 = list18;
                        if (pair46 != null) {
                            Map map24 = (Map) pair46.getSecond();
                            list9 = list18;
                            if (map24 != null) {
                                linkedHashMap.putAll(map24);
                                list9 = list18;
                                break;
                            }
                        }
                    }
                    break;
                case 94044893:
                    if (str.equals("bssid")) {
                        Pair pair47 = (Pair) map.get("bssid_items");
                        if (pair47 != null && (set24 = (Set) pair47.getFirst()) != null) {
                            list17 = CollectionsKt___CollectionsKt.toList(set24);
                        }
                        Pair pair48 = (Pair) map.get("bssid_items");
                        list9 = list17;
                        if (pair48 != null) {
                            Map map25 = (Map) pair48.getSecond();
                            list9 = list17;
                            if (map25 != null) {
                                linkedHashMap.putAll(map25);
                                list9 = list17;
                                break;
                            }
                        }
                    }
                    break;
                case 100017508:
                    if (str.equals("iccid")) {
                        Pair pair49 = (Pair) map.get("iccid_items");
                        if (pair49 != null && (set25 = (Set) pair49.getFirst()) != null) {
                            list16 = CollectionsKt___CollectionsKt.toList(set25);
                        }
                        Pair pair50 = (Pair) map.get("iccid_items");
                        list9 = list16;
                        if (pair50 != null) {
                            Map map26 = (Map) pair50.getSecond();
                            list9 = list16;
                            if (map26 != null) {
                                linkedHashMap.putAll(map26);
                                list9 = list16;
                                break;
                            }
                        }
                    }
                    break;
                case 335139044:
                    if (str.equals("applist_package_name")) {
                        Pair pair51 = (Pair) map.get("applist_package_name_items");
                        if (pair51 != null && (set26 = (Set) pair51.getFirst()) != null) {
                            list15 = CollectionsKt___CollectionsKt.toList(set26);
                        }
                        Pair pair52 = (Pair) map.get("applist_package_name_items");
                        list9 = list15;
                        if (pair52 != null) {
                            Map map27 = (Map) pair52.getSecond();
                            list9 = list15;
                            if (map27 != null) {
                                linkedHashMap.putAll(map27);
                                list9 = list15;
                                break;
                            }
                        }
                    }
                    break;
                case 722989291:
                    if (str.equals("android_id")) {
                        Pair pair53 = (Pair) map.get("android_id_items");
                        if (pair53 != null && (set27 = (Set) pair53.getFirst()) != null) {
                            list14 = CollectionsKt___CollectionsKt.toList(set27);
                        }
                        Pair pair54 = (Pair) map.get("android_id_items");
                        list9 = list14;
                        if (pair54 != null) {
                            Map map28 = (Map) pair54.getSecond();
                            list9 = list14;
                            if (map28 != null) {
                                linkedHashMap.putAll(map28);
                                list9 = list14;
                                break;
                            }
                        }
                    }
                    break;
                case 951526432:
                    if (str.equals("contact")) {
                        Pair pair55 = (Pair) map.get("contact_items");
                        if (pair55 != null && (set28 = (Set) pair55.getFirst()) != null) {
                            list13 = CollectionsKt___CollectionsKt.toList(set28);
                        }
                        Pair pair56 = (Pair) map.get("contact_items");
                        list9 = list13;
                        if (pair56 != null) {
                            Map map29 = (Map) pair56.getSecond();
                            list9 = list13;
                            if (map29 != null) {
                                linkedHashMap.putAll(map29);
                                list9 = list13;
                                break;
                            }
                        }
                    }
                    break;
                case 954925063:
                    if (str.equals("message")) {
                        Pair pair57 = (Pair) map.get("message_items");
                        if (pair57 != null && (set29 = (Set) pair57.getFirst()) != null) {
                            list12 = CollectionsKt___CollectionsKt.toList(set29);
                        }
                        Pair pair58 = (Pair) map.get("message_items");
                        list9 = list12;
                        if (pair58 != null) {
                            Map map30 = (Map) pair58.getSecond();
                            list9 = list12;
                            if (map30 != null) {
                                linkedHashMap.putAll(map30);
                                list9 = list12;
                                break;
                            }
                        }
                    }
                    break;
                case 1901043637:
                    if (str.equals("location")) {
                        Pair pair59 = (Pair) map.get("location_origin_items");
                        if (pair59 != null && (set30 = (Set) pair59.getFirst()) != null) {
                            list11 = CollectionsKt___CollectionsKt.toList(set30);
                        }
                        Pair pair60 = (Pair) map.get("location_origin_items");
                        list9 = list11;
                        if (pair60 != null) {
                            Map map31 = (Map) pair60.getSecond();
                            list9 = list11;
                            if (map31 != null) {
                                linkedHashMap.putAll(map31);
                                list9 = list11;
                                break;
                            }
                        }
                    }
                    break;
                case 1968882350:
                    if (str.equals("bluetooth")) {
                        Pair pair61 = (Pair) map.get("bluetooth_items");
                        if (pair61 != null && (set31 = (Set) pair61.getFirst()) != null) {
                            list10 = CollectionsKt___CollectionsKt.toList(set31);
                        }
                        Pair pair62 = (Pair) map.get("bluetooth_items");
                        list9 = list10;
                        if (pair62 != null) {
                            Map map32 = (Map) pair62.getSecond();
                            list9 = list10;
                            if (map32 != null) {
                                linkedHashMap.putAll(map32);
                                list9 = list10;
                                break;
                            }
                        }
                    }
                    break;
            }
        }
        return new Pair(list9, linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C903940ZRl LJFF(String str, String str2, Map map) throws UnsupportedEncodingException {
        JsonElement jsonElement;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        if (((Boolean) new Function1<String, Boolean>() { // from class: com.bytedance.timon.network.trans.detect.detector.TransRequestDetector$detectJsonString$isJsonValid$1
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(String str3) {
                boolean z;
                String str4 = str3;
                boolean z2 = true;
                boolean z3 = false;
                if (str4.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && ((StringsKt__StringsKt.startsWith$default((CharSequence) str4, '{', false, 2, (Object) null) && StringsKt__StringsKt.endsWith$default((CharSequence) str4, '}', false, 2, (Object) null)) || (StringsKt__StringsKt.startsWith$default((CharSequence) str4, '[', false, 2, (Object) null) && StringsKt__StringsKt.endsWith$default((CharSequence) str4, ']', false, 2, (Object) null)))) {
                    try {
                        objectRef.element = GsonProtectorUtils.fromJson(new Gson(), str4, JsonElement.class);
                    } catch (JsonParseException e) {
                        CatcherTrace.reportThrowable(e, "c.b.tim.n.trans.detect.det19.TransRequestDetector$detectJsonString$isJsonValid$1", "inv1", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                        z2 = false;
                    }
                    z3 = z2;
                }
                return Boolean.valueOf(z3);
            }
        }.invoke(str)).booleanValue() && (jsonElement = (JsonElement) objectRef.element) != null) {
            return LJ(str2, jsonElement, map);
        }
        Map mapEmptyMap = (Map) map.get(str2);
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        try {
            String strDecode = URLDecoder.decode(str, "UTF-8");
            if (strDecode != null) {
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) LJIIIZ(strDecode), str2, 0, false, 6, (Object) null);
                if (iIndexOf$default >= 0) {
                    return new C903940ZRl("", CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(iIndexOf$default), Integer.valueOf((iIndexOf$default + str2.length()) - 1)}), !Intrinsics.areEqual(r7, str2), mapEmptyMap);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.n.trans.detect.det19.TransRequestDetector", "detectJsonString", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    public static C903940ZRl LJ(String str, JsonElement jsonElement, Map map) {
        if (jsonElement instanceof JsonObject) {
            JsonObject jsonObject = (JsonObject) jsonElement;
            Set<String> setKeySet = jsonObject.keySet();
            Intrinsics.checkExpressionValueIsNotNull(setKeySet, "jsonObject.keySet()");
            for (String str2 : setKeySet) {
                JsonElement element = jsonObject.get(str2);
                Intrinsics.checkExpressionValueIsNotNull(element, "element");
                C903940ZRl c903940ZRlLJ = LJ(str, element, map);
                if (c903940ZRlLJ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("::");
                    sb.append(str2);
                    sb.append(c903940ZRlLJ.LIZLLL());
                    return new C903940ZRl(StringBuilderCache.release(sb), c903940ZRlLJ.LIZJ(), c903940ZRlLJ.LJFF(), c903940ZRlLJ.LIZIZ());
                }
            }
            return null;
        }
        if (jsonElement instanceof JsonArray) {
            Iterator<JsonElement> it = ((JsonArray) jsonElement).iterator();
            int i = 0;
            while (it.hasNext()) {
                JsonElement next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                JsonElement jsonElement2 = next;
                Intrinsics.checkExpressionValueIsNotNull(jsonElement2, "jsonElement");
                C903940ZRl c903940ZRlLJ2 = LJ(str, jsonElement2, map);
                if (c903940ZRlLJ2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('<');
                    sb2.append(i);
                    sb2.append('>');
                    sb2.append(c903940ZRlLJ2.LIZLLL());
                    return new C903940ZRl(StringBuilderCache.release(sb2), c903940ZRlLJ2.LIZJ(), c903940ZRlLJ2.LJFF(), c903940ZRlLJ2.LIZIZ());
                }
                i = i2;
            }
            return null;
        }
        if (!(jsonElement instanceof JsonPrimitive)) {
            return null;
        }
        String asString = jsonElement.getAsString();
        Intrinsics.checkExpressionValueIsNotNull(asString, "jsonElement.asString");
        return LJFF(asString, str, map);
    }

    public final void LJIIIIZZ(TMContentDetectionItem tMContentDetectionItem, C722402l9 c722402l9, List<C903940ZRl> list, String str, Map<String, Object> map) throws JSONException {
        String str2;
        String str3;
        String key;
        String strLIZJ;
        Application application;
        C1242280iK7 c1242280iK7 = tMContentDetectionItem.LIZ;
        Object value = null;
        if (c1242280iK7 != null) {
            str2 = c1242280iK7.LIZLLL;
            str3 = c1242280iK7.LIZJ;
        } else {
            str2 = null;
            str3 = null;
        }
        if (c722402l9 == null) {
            key = "not_hit_rule";
        } else {
            C719402kf c719402kf = c722402l9.LIZJ;
            if (c719402kf == null || (key = c719402kf.getKey()) == null) {
                key = "unknown";
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("postback_host", str3);
        jSONObject.put("postback_path", str2);
        jSONObject.put("detection_type", tMContentDetectionItem.LIZLLL.getValue());
        jSONObject.put(MiPushMessage.KEY_EXTRA, GsonProtectorUtils.toJson(this.LIZ, tMContentDetectionItem.LIZJ));
        jSONObject.put("source", tMContentDetectionItem.LIZ.LIZ);
        jSONObject.put("hit_detection_rule", key);
        jSONObject.put("privacy_data_type_ranges", TransDetectConfigManager.LJIIIZ.getValue());
        PageDataManager.LJ.getClass();
        List<C1242880iL5> listLIZ = C1242890iL6.LIZ().LIZ();
        if (!listLIZ.isEmpty()) {
            strLIZJ = listLIZ.get(listLIZ.size() - 1).LIZJ();
        } else {
            strLIZJ = "null";
        }
        jSONObject.put("page_name_source", strLIZJ);
        int iIntValue = 0;
        if ((list == null || list.isEmpty()) && !Intrinsics.areEqual(key, "not_hit_rule")) {
            return;
        }
        String json = GsonProtectorUtils.toJson(this.LIZ, list);
        json.toString();
        jSONObject.put("key_paths", json);
        Map<String, Object> map2 = tMContentDetectionItem.LIZ.LJIIJ;
        if (map2 != null && map2.containsKey("x-logid")) {
            Map<String, Object> map3 = tMContentDetectionItem.LIZ.LJIIJ;
            if (map3 != null) {
                value = MapsKt__MapsKt.getValue(map3, "x-logid");
            }
            jSONObject.put("logid", value);
        }
        if (str != null && str.length() != 0) {
            jSONObject.put("data_type", str);
        }
        if (Intrinsics.areEqual(str, "location") && (application = TMEnv.LJ) != null) {
            Integer num = LIZIZ.get(Integer.valueOf(PermissionChecker.LIZ(application, "android.permission.ACCESS_COARSE_LOCATION")));
            if (num != null) {
                num.intValue();
                jSONObject.put("permission_state", new JSONObject().put("location", num.intValue()));
            }
        }
        if (map != null) {
            jSONObject.put("frequency_info", map.toString());
        }
        if (C1242830iL0.LIZIZ(tMContentDetectionItem)) {
            jSONObject.put("detect_sample_rate", 1);
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C1242830iL0.LIZIZ;
            Integer num2 = (Integer) concurrentHashMap.get(tMContentDetectionItem);
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
            concurrentHashMap.put(tMContentDetectionItem, Integer.valueOf(iIntValue + 1));
        } else {
            jSONObject.put("detect_sample_rate", TransDetectConfigManager.LIZIZ);
        }
        TMDataCollector.INSTANCE.reportAppLog("timon_postback_problem_detection", jSONObject, true, null);
    }
}
