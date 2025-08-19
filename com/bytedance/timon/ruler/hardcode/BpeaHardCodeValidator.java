package com.bytedance.timon.ruler.hardcode;

import X.C027W;
import X.C029I;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ruler.base.models.RuleHardCodeModel;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class BpeaHardCodeValidator extends C029I {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BpeaHardCodeValidator$fastSelectToken$2) new Function0<Map<String, ? extends Pair<? extends Integer, ? extends String>>>() { // from class: com.bytedance.timon.ruler.hardcode.BpeaHardCodeValidator$fastSelectToken$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Pair<? extends Integer, ? extends String>> invoke() {
            return MapsKt__MapsKt.mapOf(TuplesKt.to("camera_open2", new Pair(5, "video_common")), TuplesKt.to("camera_open1", new Pair(5, "video_common")), TuplesKt.to("deviceInfo_subscriptionInfo_getIccId", new Pair(9, "device_info_strategy1")), TuplesKt.to("clipboard_getClip", new Pair(3, "pasteboard_read")), TuplesKt.to("deviceInfo_wifimanager_getConfiguredNetworks", new Pair(9, "device_info_strategy1")), TuplesKt.to("deviceInfo_bluetoothDevice_getAddress", new Pair(9, "device_info_strategy1")), TuplesKt.to("deviceInfo_wifimanager_getScanResults", new Pair(11, "device_info_strategy4")), TuplesKt.to("audio_stop", new Pair(7, "audio_release")), TuplesKt.to("deviceInfo_inet6Address_getHostAddress", new Pair(12, "device_info_strategy5")), TuplesKt.to("audio_release", new Pair(7, "audio_release")), TuplesKt.to("deviceInfo_packageManger_getInstalledPackages", new Pair(9, "device_info_strategy1")), TuplesKt.to("deviceInfo_sensorManager_getDynamicSensorList", new Pair(10, "device_info_strategy3")), TuplesKt.to("mediaRecord_release", new Pair(17, "record_release")), TuplesKt.to("deviceInfo_telephonyManager_getDeviceId", new Pair(9, "device_info_strategy1")), TuplesKt.to("deviceInfo_packageManger_getInstalledApplications", new Pair(9, "device_info_strategy1")), TuplesKt.to("init", new Pair(0, "location_init_enable")), TuplesKt.to("deviceInfo_sensorManager_getDefaultSensor", new Pair(10, "device_info_strategy3")), TuplesKt.to("deviceInfo_wifiInfo_getBSSID", new Pair(9, "device_info_strategy1")), TuplesKt.to("deviceInfo_telephonyManager_getImei", new Pair(9, "device_info_strategy1")), TuplesKt.to("location_getLastKnownLocation", new Pair(1, "location_common")), TuplesKt.to("deviceInfo_BluetoothLeScanner_startScan", new Pair(11, "device_info_strategy4")), TuplesKt.to("deviceInfo_wifiInfo_getIpAddress", new Pair(12, "device_info_strategy5")), TuplesKt.to("deviceInfo_build_getSerial", new Pair(13, "device_info_strategy6")), TuplesKt.to("deviceInfo_inet4Address_getHostAddress", new Pair(12, "device_info_strategy5")), TuplesKt.to("camera_close2", new Pair(6, "video_release")), TuplesKt.to("camera_close1", new Pair(6, "video_release")), TuplesKt.to("deviceInfo_networkInterface_getNetworkInterfaces", new Pair(9, "device_info_strategy1")), TuplesKt.to("mediaRecord_start", new Pair(16, "record_common")), TuplesKt.to("EzPermission_requestPermission", new Pair(15, "permission_common")), TuplesKt.to("deviceInfo_telephonyManager_getCellLocation", new Pair(10, "device_info_strategy3")), TuplesKt.to("deviceInfo_bluetoothAdapter_getAddress", new Pair(9, "device_info_strategy1")), TuplesKt.to("deviceInfo_wifimanager_getConnectionInfo", new Pair(9, "device_info_strategy1")), TuplesKt.to("deviceInfo_telephonyManager_getLine1Number", new Pair(14, "device_info_strict_mode")), TuplesKt.to("locationSDK_getLastKnowLocation", new Pair(1, "location_common")), TuplesKt.to("clipboard_addListener", new Pair(3, "pasteboard_read")), TuplesKt.to("deviceInfo_wifiInfo_getMacAddress", new Pair(9, "device_info_strategy1")), TuplesKt.to("deviceInfo_wifiInfo_getSSID", new Pair(9, "device_info_strategy1")), TuplesKt.to("mediaRecord_stop", new Pair(17, "record_release")), TuplesKt.to("deviceInfo_telephonyManager_getAllCellInfo", new Pair(11, "device_info_strategy4")), TuplesKt.to("clipboard_getText", new Pair(3, "pasteboard_read")), TuplesKt.to("deviceInfo_wifimanager_startScan", new Pair(11, "device_info_strategy4")), TuplesKt.to("deviceInfo_telephonyManager_getSimSerialNumber", new Pair(9, "device_info_strategy1")), TuplesKt.to("clipboard_getDescription", new Pair(3, "pasteboard_read")), TuplesKt.to("audio_start", new Pair(8, "audio_common")), TuplesKt.to("locationSDK_init", new Pair(0, "location_init_enable")), TuplesKt.to("deviceInfo_telephonyManager_getDeviceSoftwareVersion", new Pair(9, "device_info_strategy1")), TuplesKt.to("deviceInfo_telecomManager_getLine1Number", new Pair(14, "device_info_strict_mode")), TuplesKt.to("deviceInfo_sensorManager_getSensorList", new Pair(10, "device_info_strategy3")), TuplesKt.to("deviceInfo_telephonyManager_getSubscriberId", new Pair(13, "device_info_strategy6")), TuplesKt.to("deviceInfo_networkInterface_getHardwareAddress", new Pair(9, "device_info_strategy1")));
        }
    });
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((BpeaHardCodeValidator$fastSelectDataTypes$2) new Function0<Map<String, ? extends Pair<? extends Integer, ? extends String>>>() { // from class: com.bytedance.timon.ruler.hardcode.BpeaHardCodeValidator$fastSelectDataTypes$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Pair<? extends Integer, ? extends String>> invoke() {
            return MapsKt__MapsKt.mapOf(TuplesKt.to("clipboard", new Pair(4, "pasteboard_common")), TuplesKt.to("locationSDK", new Pair(2, "location_request")));
        }
    });
    public final Gson LIZJ = new Gson();
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new Function0<HashMap<String, List<? extends RuleHardCodeModel>>>() { // from class: com.bytedance.timon.ruler.hardcode.BpeaHardCodeValidator$strategies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HashMap<String, List<? extends RuleHardCodeModel>> invoke() {
            JsonObject json0 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ, "{\"reason\":\"disable in teen mode\",\"action\":\"mark\"}", JsonObject.class);
            BpeaHardCodeValidator$strategies$2$model0$1 bpeaHardCodeValidator$strategies$2$model0$1 = (BpeaHardCodeValidator$strategies$2$model0$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.BpeaHardCodeValidator$strategies$2$model0$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("is_teen_mode"), Boolean.TRUE));
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json0, "json0");
            RuleHardCodeModel ruleHardCodeModel = new RuleHardCodeModel("disable_in_teenmode_mark", json0, bpeaHardCodeValidator$strategies$2$model0$1);
            JsonObject json1 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ, "{\"reason\":\"case not config\",\"action\":\"pass\"}", JsonObject.class);
            BpeaHardCodeValidator$strategies$2$model1$1 bpeaHardCodeValidator$strategies$2$model1$1 = (BpeaHardCodeValidator$strategies$2$model1$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.BpeaHardCodeValidator$strategies$2$model1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return true;
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json1, "json1");
            RuleHardCodeModel ruleHardCodeModel2 = new RuleHardCodeModel("monitor_escape", json1, bpeaHardCodeValidator$strategies$2$model1$1);
            JsonObject json2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ, "{\"reason\":\"pasteboard auto read is disabled\",\"action\":\"block\"}", JsonObject.class);
            BpeaHardCodeValidator$strategies$2$model2$1 bpeaHardCodeValidator$strategies$2$model2$1 = (BpeaHardCodeValidator$strategies$2$model2$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.BpeaHardCodeValidator$strategies$2$model2$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    boolean z;
                    C027W c027w2 = c027w;
                    if (Intrinsics.areEqual(c027w2.getValue("enable_auto_read_clip_board"), Boolean.FALSE) && !CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"bpea-live_comment_paste", "bpea-cjpay_android_edit_text_clipboard"}), c027w2.getValue("cert_token"))) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json2, "json2");
            RuleHardCodeModel ruleHardCodeModel3 = new RuleHardCodeModel("pasteboard_auto_read", json2, bpeaHardCodeValidator$strategies$2$model2$1);
            JsonObject json3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ, "{\"reason\":\"disable anyway\",\"action\":\"mark\"}", JsonObject.class);
            BpeaHardCodeValidator$strategies$2$model3$1 bpeaHardCodeValidator$strategies$2$model3$1 = (BpeaHardCodeValidator$strategies$2$model3$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.BpeaHardCodeValidator$strategies$2$model3$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return true;
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json3, "json3");
            RuleHardCodeModel ruleHardCodeModel4 = new RuleHardCodeModel("disable_anyway_mark", json3, bpeaHardCodeValidator$strategies$2$model3$1);
            JsonObject json4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ, "{\"action\":\"pass\"}", JsonObject.class);
            BpeaHardCodeValidator$strategies$2$model4$1 bpeaHardCodeValidator$strategies$2$model4$1 = (BpeaHardCodeValidator$strategies$2$model4$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.BpeaHardCodeValidator$strategies$2$model4$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return true;
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json4, "json4");
            RuleHardCodeModel ruleHardCodeModel5 = new RuleHardCodeModel("enable", json4, bpeaHardCodeValidator$strategies$2$model4$1);
            JsonObject json5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ, "{\"reason\":\"disable in basic mode\",\"action\":\"mark\"}", JsonObject.class);
            BpeaHardCodeValidator$strategies$2$model5$1 bpeaHardCodeValidator$strategies$2$model5$1 = (BpeaHardCodeValidator$strategies$2$model5$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.BpeaHardCodeValidator$strategies$2$model5$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("is_basic_mode"), Boolean.TRUE));
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json5, "json5");
            RuleHardCodeModel ruleHardCodeModel6 = new RuleHardCodeModel("disable_in_basic_mode_mark", json5, bpeaHardCodeValidator$strategies$2$model5$1);
            JsonObject json6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ, "{\"reason\":\"disable when privacy is not agreed\",\"action\":\"mark\"}", JsonObject.class);
            BpeaHardCodeValidator$strategies$2$model6$1 bpeaHardCodeValidator$strategies$2$model6$1 = (BpeaHardCodeValidator$strategies$2$model6$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.BpeaHardCodeValidator$strategies$2$model6$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("has_agreed_privacy"), Boolean.FALSE));
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json6, "json6");
            RuleHardCodeModel ruleHardCodeModel7 = new RuleHardCodeModel("disable_for_privacy_alert_mark", json6, bpeaHardCodeValidator$strategies$2$model6$1);
            JsonObject json7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ, "{\"reason\":\"disable in splash mode\",\"action\":\"mark\"}", JsonObject.class);
            BpeaHardCodeValidator$strategies$2$model7$1 bpeaHardCodeValidator$strategies$2$model7$1 = (BpeaHardCodeValidator$strategies$2$model7$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.BpeaHardCodeValidator$strategies$2$model7$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("is_in_splash"), Boolean.TRUE));
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json7, "json7");
            RuleHardCodeModel ruleHardCodeModel8 = new RuleHardCodeModel("disable_in_splash_mark", json7, bpeaHardCodeValidator$strategies$2$model7$1);
            JsonObject json8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ, "{\"reason\":\"disable when app in strict background\",\"action\":\"mark\"}", JsonObject.class);
            BpeaHardCodeValidator$strategies$2$model8$1 bpeaHardCodeValidator$strategies$2$model8$1 = (BpeaHardCodeValidator$strategies$2$model8$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.BpeaHardCodeValidator$strategies$2$model8$1
                /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Boolean invoke(X.C027W r7) {
                    /*
                        r6 = this;
                        X.027W r7 = (X.C027W) r7
                        java.lang.String r0 = "cold_launch_duration"
                        java.lang.Object r0 = r7.getValue(r0)
                        java.lang.String r5 = "null cannot be cast to non-null type kotlin.Long"
                        if (r0 == 0) goto L3d
                        java.lang.Long r0 = (java.lang.Long) r0
                        long r3 = r0.longValue()
                        r0 = 30000(0x7530, float:4.2039E-41)
                        long r1 = (long) r0
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 < 0) goto L35
                        java.lang.String r0 = "enter_background_duration"
                        java.lang.Object r0 = r7.getValue(r0)
                        if (r0 == 0) goto L37
                        java.lang.Long r0 = (java.lang.Long) r0
                        long r3 = r0.longValue()
                        r0 = 15000(0x3a98, float:2.102E-41)
                        long r1 = (long) r0
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 < 0) goto L35
                        r0 = 1
                    L30:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L35:
                        r0 = 0
                        goto L30
                    L37:
                        kotlin.TypeCastException r0 = new kotlin.TypeCastException
                        r0.<init>(r5)
                        throw r0
                    L3d:
                        kotlin.TypeCastException r0 = new kotlin.TypeCastException
                        r0.<init>(r5)
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.ruler.hardcode.BpeaHardCodeValidator$strategies$2$model8$1.invoke(java.lang.Object):java.lang.Object");
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json8, "json8");
            RuleHardCodeModel ruleHardCodeModel9 = new RuleHardCodeModel("disable_in_background_mark_new", json8, bpeaHardCodeValidator$strategies$2$model8$1);
            HashMap<String, List<? extends RuleHardCodeModel>> map = new HashMap<>();
            map.put("monitor_escape", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel2));
            map.put("pasteboard_common", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel7, ruleHardCodeModel6, ruleHardCodeModel9}));
            map.put("location_request", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel7, ruleHardCodeModel6, ruleHardCodeModel9, ruleHardCodeModel, ruleHardCodeModel8}));
            map.put("device_info_strategy4", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel7, ruleHardCodeModel6, ruleHardCodeModel9, ruleHardCodeModel}));
            map.put("device_info_strategy3", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel7, ruleHardCodeModel6, ruleHardCodeModel9}));
            map.put("device_info_strict_mode", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel4));
            map.put("location_common", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel7, ruleHardCodeModel6}));
            map.put("device_info_strategy6", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel7, ruleHardCodeModel6}));
            map.put("device_info_strategy5", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel7, ruleHardCodeModel}));
            map.put("record_release", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel5));
            map.put("device_info_strategy1", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel7, ruleHardCodeModel6, ruleHardCodeModel}));
            map.put("location_init_enable", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel5));
            map.put("video_release", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel5));
            map.put("record_common", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel7, ruleHardCodeModel6, ruleHardCodeModel9}));
            map.put("pasteboard_read", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel7, ruleHardCodeModel6, ruleHardCodeModel9, ruleHardCodeModel3}));
            map.put("audio_release", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel7));
            map.put("audio_common", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel7, ruleHardCodeModel6, ruleHardCodeModel9}));
            map.put("video_common", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel7, ruleHardCodeModel6, ruleHardCodeModel9}));
            map.put("permission_common", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel7, ruleHardCodeModel6}));
            return map;
        }
    });

    @Override // X.C029I
    public final boolean LIZ() {
        return true;
    }

    @Override // X.C029I
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.C029I
    public final Map<String, List<RuleHardCodeModel>> LIZJ() {
        return (Map) this.LIZLLL.getValue();
    }

    @Override // X.C029I
    public final List LIZLLL(Map map) {
        Object obj = map.get("entry_token");
        Object obj2 = map.get("entry_datatypes");
        if (!(obj2 instanceof Collection)) {
            obj2 = null;
        }
        Collection collection = (Collection) obj2;
        Pair pair = (Pair) ((Map) this.LIZ.getValue()).get(obj);
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                Pair pair2 = (Pair) ((Map) this.LIZIZ.getValue()).get(it.next());
                if (pair2 != null && (pair == null || ((Number) pair2.getFirst()).intValue() < ((Number) pair.getFirst()).intValue())) {
                    pair = pair2;
                }
            }
        }
        if (pair == null) {
            pair = new Pair(18, "monitor_escape");
        }
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(pair.getSecond());
        if (listListOf == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listListOf;
    }
}
