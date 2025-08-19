package com.bytedance.timon.network.downgrade;

import X.C1243110iLS;
import X.C1243160iLX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.timon.network.api.INetworkComplianceApi;
import com.bytedance.timon.network.api.INetworkComplianceApiService;
import com.bytedance.timon.network.api.NetworkComplianceBusinessService;
import com.bytedance.timon.network.downgrade.DowngradeKeyManager;
import com.bytedance.timon.network.downgrade.DowngradeManager;
import com.bytedance.timon.network.downgrade.config.DowngradeSensitiveConfig;
import com.bytedance.timon.network.downgrade.utils.Crc32Util;
import com.bytedance.timon.network.impl.NetworkComplianceBusinessServiceImpl;
import com.bytedance.timonbase.TMInjection;
import com.bytedance.timonbase.report.TMDataCollector;
import com.bytedance.timonbase.utils.TMThreadUtils;
import com.google.gson.JsonObject;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.zip.CRC32;
import kotlin.Lazy;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class NetworkComplianceDowngradeService implements INetworkComplianceApiService {
    public static volatile NetworkComplianceDowngradeService LIZ;

    public static NetworkComplianceDowngradeService LIZLLL() {
        if (LIZ == null) {
            synchronized (NetworkComplianceDowngradeService.class) {
                if (LIZ == null) {
                    LIZ = new NetworkComplianceDowngradeService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final String LIZ() {
        return "timon_network_downgrade";
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final String LIZIZ() {
        return "network_control_common_params_downgrade_enable";
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final void init() {
        NetworkComplianceBusinessService networkComplianceBusinessServiceLIZ = NetworkComplianceBusinessServiceImpl.LIZ();
        JsonObject jsonObjectLJJIIJ = networkComplianceBusinessServiceLIZ.LJJIIJ("timon_network_downgrade");
        if (jsonObjectLJJIIJ != null) {
            C1243110iLS.LIZ(jsonObjectLJJIIJ);
            C1243160iLX c1243160iLX = C1243110iLS.LIZIZ;
            if (c1243160iLX != null && c1243160iLX.LIZIZ()) {
                networkComplianceBusinessServiceLIZ.LJJIJIL(new INetworkComplianceApi() { // from class: X.0iLT
                    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                    public final String name() {
                        return "query_request_downgrade";
                    }

                    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                    public final INetworkComplianceApi.Type LIZ() {
                        return INetworkComplianceApi.Type.REQUEST_FUSE;
                    }

                    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                    public final INetworkComplianceApi.Priority priority() {
                        return INetworkComplianceApi.Priority.MIDDLE;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.Map] */
                    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                    public final C1243010iLI LIZIZ(final C1242280iK7 c1242280iK7) {
                        LinkedHashMap linkedHashMap;
                        LinkedHashMap linkedHashMap2;
                        boolean z;
                        LinkedHashMap linkedHashMapEmptyMap;
                        Set setEmptySet;
                        C1243140iLV c1243140iLVLIZ;
                        String str;
                        String strValueOf;
                        Map<String, List<String>> mapInvoke;
                        C1243160iLX c1243160iLX2 = C1243110iLS.LIZIZ;
                        if (c1243160iLX2 != null && !c1243160iLX2.LIZIZ()) {
                            return null;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        final String str2 = c1242280iK7.LIZJ;
                        final String str3 = c1242280iK7.LIZLLL;
                        Function0<Map<String, List<String>>> function0 = c1242280iK7.LJFF;
                        DowngradeSensitiveConfig downgradeSensitiveConfigLIZIZ = C1243110iLS.LIZIZ(str3, str2);
                        if (downgradeSensitiveConfigLIZIZ == null) {
                            return null;
                        }
                        C1243150iLW c1243150iLW = DowngradeManager.LIZ;
                        if (c1243150iLW != null) {
                            long level = downgradeSensitiveConfigLIZIZ.getLevel() + c1243150iLW.LIZJ();
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            linkedHashMap3.put("timon_sdc", String.valueOf(downgradeSensitiveConfigLIZIZ.getId()));
                            linkedHashMap3.put("timon_sdv", String.valueOf(c1243150iLW.LIZIZ()));
                            linkedHashMap3.put("timon_rdid", String.valueOf(DowngradeKeyManager.LIZ()));
                            linkedHashMap3.put("timon_sd_key", String.valueOf(DowngradeKeyManager.LIZIZ()));
                            if (c1243150iLW.LJ().isEmpty()) {
                                DowngradeManager.LIZ(false);
                                C1243720iMR.LIZ("Timon-net-monitor-", "handleDowngrade: sensitiveData  signMap is empty");
                                c1243140iLVLIZ = new C1243140iLV(linkedHashMap3, SetsKt__SetsKt.emptySet(), downgradeSensitiveConfigLIZIZ, false, false, downgradeSensitiveConfigLIZIZ.getAction());
                            } else if (level <= 0) {
                                linkedHashMap3.put("timon_sdc", String.valueOf(c1243150iLW.LIZJ()));
                                c1243140iLVLIZ = new C1243140iLV(linkedHashMap3, SetsKt__SetsKt.emptySet(), downgradeSensitiveConfigLIZIZ, false, true, downgradeSensitiveConfigLIZIZ.getAction());
                            } else {
                                if (function0 != null && (mapInvoke = function0.invoke()) != null) {
                                    linkedHashMap = new LinkedHashMap();
                                    for (Map.Entry<String, List<String>> entry : mapInvoke.entrySet()) {
                                        if (downgradeSensitiveConfigLIZIZ.getSensitiveDataKeys().contains(entry.getKey())) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                } else {
                                    linkedHashMap = null;
                                }
                                C1243140iLV c1243140iLV = new C1243140iLV(linkedHashMap3, SetsKt__SetsKt.emptySet(), null, false, false, "");
                                String strRelease = "";
                                if (linkedHashMap != null) {
                                    linkedHashMap2 = new LinkedHashMap();
                                    z = false;
                                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                        Object key = entry2.getKey();
                                        List list = (List) entry2.getValue();
                                        if (list == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull(list)) == null) {
                                            str = "";
                                        }
                                        Lazy lazy = Crc32Util.LIZ;
                                        if (str.length() == 0) {
                                            strValueOf = "";
                                        } else {
                                            Lazy lazy2 = Crc32Util.LIZ;
                                            ((CRC32) lazy2.getValue()).reset();
                                            CRC32 crc32 = (CRC32) lazy2.getValue();
                                            byte[] bytes = str.getBytes(Charsets.UTF_8);
                                            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                                            crc32.update(bytes);
                                            long value = ((CRC32) lazy2.getValue()).getValue();
                                            ((CRC32) lazy2.getValue()).reset();
                                            strValueOf = String.valueOf(value);
                                        }
                                        String str4 = c1243150iLW.LJ().get(key);
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        boolean zAreEqual = Intrinsics.areEqual(strValueOf, str4);
                                        if (str4.length() > 0) {
                                            if (!zAreEqual) {
                                                z = true;
                                            } else {
                                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                                            }
                                        } else if (zAreEqual) {
                                            linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                                        }
                                    }
                                    Set setKeySet = linkedHashMap2.keySet();
                                    if (setKeySet != null) {
                                        for (Object obj : setKeySet) {
                                            if (strRelease.length() > 0) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append(strRelease);
                                                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                                strRelease = StringBuilderCache.release(sb);
                                            }
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(strRelease);
                                            sb2.append(downgradeSensitiveConfigLIZIZ.getSensitiveDataKeys().indexOf(obj));
                                            strRelease = StringBuilderCache.release(sb2);
                                        }
                                    }
                                } else {
                                    linkedHashMap2 = null;
                                    z = false;
                                }
                                if (Intrinsics.areEqual(downgradeSensitiveConfigLIZIZ.getAction(), "mark")) {
                                    linkedHashMap3.put("timon_sdr_idx", strRelease);
                                    linkedHashMapEmptyMap = MapsKt__MapsKt.emptyMap();
                                } else {
                                    linkedHashMap3.put("timon_rm_idx", strRelease);
                                    linkedHashMapEmptyMap = linkedHashMap2;
                                }
                                if (z) {
                                    DowngradeManager.LIZ(true);
                                }
                                if (linkedHashMapEmptyMap == null || (setEmptySet = linkedHashMapEmptyMap.keySet()) == null) {
                                    setEmptySet = SetsKt__SetsKt.emptySet();
                                }
                                c1243140iLVLIZ = C1243140iLV.LIZ(c1243140iLV, setEmptySet, downgradeSensitiveConfigLIZIZ, z, downgradeSensitiveConfigLIZIZ.getAction());
                            }
                            if (c1243140iLVLIZ == null) {
                                return null;
                            }
                            if (NetworkComplianceBusinessServiceImpl.LIZ().LJIJJLI()) {
                                final long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                Lazy lazy3 = TMThreadUtils.LIZ;
                                final C1243140iLV c1243140iLV2 = c1243140iLVLIZ;
                                TMThreadUtils.LIZ(new Function0<Unit>() { // from class: com.bytedance.timon.network.downgrade.consumer.NetworkComplianceDowngradeRequestImpl$report$1
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                                        JSONObject jSONObject = new JSONObject(GsonProtectorUtils.toJson(TMInjection.LIZ(), c1243140iLV2));
                                        jSONObject.put("cos_time", jCurrentTimeMillis2);
                                        jSONObject.put("net_client", c1242280iK7.LIZ);
                                        jSONObject.put("host", str2);
                                        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str3);
                                        TMDataCollector.INSTANCE.reportAppLog("timon_network_common_params_downgrade", jSONObject, false, null);
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                            return new C1243010iLI(c1243140iLVLIZ.LIZ, null, CollectionsKt___CollectionsKt.toList(c1243140iLVLIZ.LIZJ()), null, false, false, 58);
                        }
                        DowngradeManager.LIZ(false);
                        C1243720iMR.LIZ("Timon-net-monitor-", "handleDowngrade: init sensitiveData");
                        return null;
                    }
                });
                networkComplianceBusinessServiceLIZ.LJJIJIL(new INetworkComplianceApi() { // from class: X.0iLU
                    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                    public final String name() {
                        return "query_response_downgrade";
                    }

                    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                    public final INetworkComplianceApi.Type LIZ() {
                        return INetworkComplianceApi.Type.RESPONSE_FUSE;
                    }

                    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                    public final INetworkComplianceApi.Priority priority() {
                        return INetworkComplianceApi.Priority.MIDDLE;
                    }

                    @Override // com.bytedance.timon.network.api.INetworkComplianceApi
                    public final C1243010iLI LIZIZ(C1242280iK7 c1242280iK7) throws NumberFormatException {
                        Function0<Map<String, List<String>>> function0;
                        Map<String, List<String>> mapInvoke;
                        String lowerCase;
                        Object objFirstOrNull;
                        String str;
                        C1243150iLW c1243150iLWLIZ;
                        C1243160iLX c1243160iLX2 = C1243110iLS.LIZIZ;
                        if ((c1243160iLX2 == null || c1243160iLX2.LIZIZ()) && (function0 = c1242280iK7.LJI) != null && (mapInvoke = function0.invoke()) != null) {
                            int i = 0;
                            for (Map.Entry<String, List<String>> entry : mapInvoke.entrySet()) {
                                if (entry.getKey() == null) {
                                    lowerCase = "";
                                } else {
                                    String key = entry.getKey();
                                    Locale locale = Locale.ROOT;
                                    Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ROOT");
                                    if (key != null) {
                                        lowerCase = key.toLowerCase(locale);
                                        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                                    } else {
                                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                                    }
                                }
                                if (Intrinsics.areEqual("sensitive_down_grade", lowerCase)) {
                                    List<String> value = entry.getValue();
                                    if (value != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) value)) != null) {
                                        long j = Long.parseLong(str);
                                        if (j != 0) {
                                            C1243150iLW c1243150iLW = DowngradeManager.LIZ;
                                            if (c1243150iLW != null) {
                                                c1243150iLWLIZ = C1243150iLW.LIZ(c1243150iLW, j);
                                            } else {
                                                c1243150iLWLIZ = null;
                                            }
                                            DowngradeManager.LIZ = c1243150iLWLIZ;
                                        }
                                    }
                                    i++;
                                }
                                if (Intrinsics.areEqual("sensitive_refresh", lowerCase)) {
                                    List<String> value2 = entry.getValue();
                                    if (value2 != null) {
                                        objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) value2);
                                    } else {
                                        objFirstOrNull = null;
                                    }
                                    if (Intrinsics.areEqual(objFirstOrNull, ProfileManager.VERSION)) {
                                        DowngradeManager.LIZ = null;
                                        DowngradeManager.LIZ(false);
                                    }
                                    i++;
                                }
                                if (i >= 2) {
                                    return null;
                                }
                            }
                        }
                        return null;
                    }
                });
            }
        }
    }

    @Override // com.bytedance.timon.network.api.INetworkComplianceApiService
    public final void LIZJ(JsonObject jsonObject) {
        C1243110iLS.LIZ(jsonObject);
    }
}
