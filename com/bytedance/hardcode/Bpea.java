package com.bytedance.hardcode;

import X.AbstractC716202k9;
import X.C027W;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ruler.base.interfaces.Operator;
import com.bytedance.ruler.base.models.RuleHardCodeModel;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Bpea extends AbstractC716202k9 {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.Bpea$strategyMap$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"location_init_enable\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"location_common\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"location_request\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"pasteboard_read\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"pasteboard_common\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"video_common\"}", JsonObject.class);
            JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"video_release\"}", JsonObject.class);
            JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"audio_release\"}", JsonObject.class);
            JsonObject jsonObject9 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"audio_common\"}", JsonObject.class);
            JsonObject jsonObject10 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"device_info_strategy1\"}", JsonObject.class);
            JsonObject jsonObject11 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"device_info_strategy3\"}", JsonObject.class);
            JsonObject jsonObject12 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"device_info_strategy4\"}", JsonObject.class);
            JsonObject jsonObject13 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"device_info_strategy5\"}", JsonObject.class);
            JsonObject jsonObject14 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"device_info_strategy6\"}", JsonObject.class);
            JsonObject jsonObject15 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"device_info_strict_mode\"}", JsonObject.class);
            JsonObject jsonObject16 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"permission_common\"}", JsonObject.class);
            JsonObject jsonObject17 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"record_common\"}", JsonObject.class);
            JsonObject jsonObject18 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"record_release\"}", JsonObject.class);
            JsonObject jsonObject19 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"monitor_escape\"}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"init", "locationSDK_init"});
            final List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"location_getLastKnownLocation", "locationSDK_getLastKnowLocation"});
            final List listListOf3 = CollectionsKt__CollectionsJVMKt.listOf("locationSDK");
            final List listListOf4 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"clipboard_getText", "clipboard_getClip", "clipboard_getDescription", "clipboard_addListener"});
            final List listListOf5 = CollectionsKt__CollectionsJVMKt.listOf("clipboard");
            final List listListOf6 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"camera_open1", "camera_open2"});
            final List listListOf7 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"camera_close1", "camera_close2"});
            final List listListOf8 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"audio_release", "audio_stop"});
            final List listListOf9 = CollectionsKt__CollectionsJVMKt.listOf("audio_start");
            final List listListOf10 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"deviceInfo_bluetoothAdapter_getAddress", "deviceInfo_bluetoothDevice_getAddress", "deviceInfo_networkInterface_getHardwareAddress", "deviceInfo_networkInterface_getNetworkInterfaces", "deviceInfo_subscriptionInfo_getIccId", "deviceInfo_telephonyManager_getSimSerialNumber", "deviceInfo_telephonyManager_getImei", "deviceInfo_telephonyManager_getDeviceSoftwareVersion", "deviceInfo_wifiInfo_getMacAddress", "deviceInfo_wifiInfo_getBSSID", "deviceInfo_wifimanager_getConfiguredNetworks", "deviceInfo_wifiInfo_getSSID", "deviceInfo_packageManger_getInstalledApplications", "deviceInfo_packageManger_getInstalledPackages", "deviceInfo_telephonyManager_getDeviceId", "deviceInfo_wifimanager_getConnectionInfo"});
            final List listListOf11 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"deviceInfo_telephonyManager_getCellLocation", "deviceInfo_sensorManager_getDefaultSensor", "deviceInfo_sensorManager_getSensorList", "deviceInfo_sensorManager_getDynamicSensorList"});
            final List listListOf12 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"deviceInfo_BluetoothLeScanner_startScan", "deviceInfo_wifimanager_startScan", "deviceInfo_telephonyManager_getAllCellInfo", "deviceInfo_wifimanager_getScanResults"});
            final List listListOf13 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"deviceInfo_inet4Address_getHostAddress", "deviceInfo_inet6Address_getHostAddress", "deviceInfo_wifiInfo_getIpAddress"});
            final List listListOf14 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"deviceInfo_build_getSerial", "deviceInfo_telephonyManager_getSubscriberId"});
            final List listListOf15 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"deviceInfo_telephonyManager_getLine1Number", "deviceInfo_telecomManager_getLine1Number"});
            final List listListOf16 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"mediaRecord_stop", "mediaRecord_release"});
            Intrinsics.checkNotNull(jsonObject);
            Intrinsics.checkNotNull(jsonObject2);
            Intrinsics.checkNotNull(jsonObject3);
            Intrinsics.checkNotNull(jsonObject4);
            Intrinsics.checkNotNull(jsonObject5);
            Intrinsics.checkNotNull(jsonObject6);
            Intrinsics.checkNotNull(jsonObject7);
            Intrinsics.checkNotNull(jsonObject8);
            Intrinsics.checkNotNull(jsonObject9);
            Intrinsics.checkNotNull(jsonObject10);
            Intrinsics.checkNotNull(jsonObject11);
            Intrinsics.checkNotNull(jsonObject12);
            Intrinsics.checkNotNull(jsonObject13);
            Intrinsics.checkNotNull(jsonObject14);
            Intrinsics.checkNotNull(jsonObject15);
            Intrinsics.checkNotNull(jsonObject16);
            Intrinsics.checkNotNull(jsonObject17);
            Intrinsics.checkNotNull(jsonObject18);
            Intrinsics.checkNotNull(jsonObject19);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("strategyModel0", new RuleHardCodeModel("地理位置初始化函数豁免", jsonObject, "(entry_token in [\"init\",\"locationSDK_init\"])", "地理位置初始化函数豁免", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$strategyMap$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            })), TuplesKt.to("strategyModel1", new RuleHardCodeModel("过滤特定情况，默认走 location", jsonObject2, "(entry_token in [\"location_getLastKnownLocation\",\"locationSDK_getLastKnowLocation\"])", "过滤特定情况，默认走 location", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$strategyMap$2.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf2;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            })), TuplesKt.to("strategyModel2", new RuleHardCodeModel("请求地理位置有额外策略", jsonObject3, "(entry_datatypes isIntersect [\"locationSDK\"])", "请求地理位置有额外策略", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$strategyMap$2.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("isIntersect");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("entry_datatypes"), listListOf3));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel3", new RuleHardCodeModel("剪切板读取", jsonObject4, "(entry_token in [\"clipboard_getText\",\"clipboard_getClip\",\"clipboard_getDescription\",\"clipboard_addListener\"])", "剪切板读取", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$strategyMap$2.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf4;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            })), TuplesKt.to("strategyModel4", new RuleHardCodeModel("剪切板通用规则", jsonObject5, "(entry_datatypes isIntersect [\"clipboard\"])", "剪切板通用规则", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$strategyMap$2.5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("isIntersect");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("entry_datatypes"), listListOf5));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel5", new RuleHardCodeModel("开启视频规则", jsonObject6, "(entry_token in [\"camera_open1\",\"camera_open2\"])", "开启视频规则", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$strategyMap$2.6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf6;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            })), TuplesKt.to("strategyModel6", new RuleHardCodeModel("关闭相机", jsonObject7, "(entry_token in [\"camera_close1\",\"camera_close2\"])", "关闭相机", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$strategyMap$2.7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf7;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            })), TuplesKt.to("strategyModel7", new RuleHardCodeModel("关闭麦克风", jsonObject8, "(entry_token in [\"audio_release\",\"audio_stop\"])", "关闭麦克风", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$strategyMap$2.8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf8;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            })), TuplesKt.to("strategyModel8", new RuleHardCodeModel("音频通用规则", jsonObject9, "(entry_token in [\"audio_start\"])", "音频通用规则", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$strategyMap$2.9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf9;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            })), TuplesKt.to("strategyModel9", new RuleHardCodeModel("设备信息策略1命中条件", jsonObject10, "(entry_token in [\"deviceInfo_bluetoothAdapter_getAddress\",\"deviceInfo_bluetoothDevice_getAddress\",\"deviceInfo_networkInterface_getHardwareAddress\",\"deviceInfo_networkInterface_getNetworkInterfaces\",\"deviceInfo_subscriptionInfo_getIccId\",\"deviceInfo_telephonyManager_getSimSerialNumber\",\"deviceInfo_telephonyManager_getImei\",\"deviceInfo_telephonyManager_getDeviceSoftwareVersion\",\"deviceInfo_wifiInfo_getMacAddress\",\"deviceInfo_wifiInfo_getBSSID\",\"deviceInfo_wifimanager_getConfiguredNetworks\",\"deviceInfo_wifiInfo_getSSID\",\"deviceInfo_packageManger_getInstalledApplications\",\"deviceInfo_packageManger_getInstalledPackages\",\"deviceInfo_telephonyManager_getDeviceId\",\"deviceInfo_wifimanager_getConnectionInfo\"])", "设备信息策略1命中条件", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$strategyMap$2.10
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf10;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            })), TuplesKt.to("strategyModel10", new RuleHardCodeModel("传感器", jsonObject11, "(entry_token in [\"deviceInfo_telephonyManager_getCellLocation\",\"deviceInfo_sensorManager_getDefaultSensor\",\"deviceInfo_sensorManager_getSensorList\",\"deviceInfo_sensorManager_getDynamicSensorList\"])", "传感器", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$strategyMap$2.11
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf11;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            })), TuplesKt.to("strategyModel11", new RuleHardCodeModel("wifi信息", jsonObject12, "(entry_token in [\"deviceInfo_BluetoothLeScanner_startScan\",\"deviceInfo_wifimanager_startScan\",\"deviceInfo_telephonyManager_getAllCellInfo\",\"deviceInfo_wifimanager_getScanResults\"])", "wifi信息", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$strategyMap$2.12
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf12;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            })), TuplesKt.to("strategyModel12", new RuleHardCodeModel("网络地址", jsonObject13, "(entry_token in [\"deviceInfo_inet4Address_getHostAddress\",\"deviceInfo_inet6Address_getHostAddress\",\"deviceInfo_wifiInfo_getIpAddress\"])", "网络地址", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$strategyMap$2.13
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf13;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            })), TuplesKt.to("strategyModel13", new RuleHardCodeModel("设备序列号", jsonObject14, "(entry_token in [\"deviceInfo_build_getSerial\",\"deviceInfo_telephonyManager_getSubscriberId\"])", "设备序列号", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$strategyMap$2.14
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf14;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            })), TuplesKt.to("strategyModel14", new RuleHardCodeModel("电话号码", jsonObject15, "(entry_token in [\"deviceInfo_telephonyManager_getLine1Number\",\"deviceInfo_telecomManager_getLine1Number\"])", "电话号码", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$strategyMap$2.15
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf15;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            })), TuplesKt.to("strategyModel15", new RuleHardCodeModel("权限申请通用规则", jsonObject16, "(entry_token == \"EzPermission_requestPermission\")", "权限申请通用规则", (AnonymousClass16) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$strategyMap$2.16
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("entry_token");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(value, "EzPermission_requestPermission"));
                }
            })), TuplesKt.to("strategyModel16", new RuleHardCodeModel("开启录制规则", jsonObject17, "(entry_token == \"mediaRecord_start\")", "开启录制规则", (AnonymousClass17) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$strategyMap$2.17
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("entry_token");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(value, "mediaRecord_start"));
                }
            })), TuplesKt.to("strategyModel17", new RuleHardCodeModel("结束录制", jsonObject18, "(entry_token in [\"mediaRecord_stop\",\"mediaRecord_release\"])", "结束录制", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$strategyMap$2.18
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf16;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            })), TuplesKt.to("strategyModel18", new RuleHardCodeModel("未监控场景", jsonObject19, "true", "未监控场景", (AnonymousClass19) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$strategyMap$2.19
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })));
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.Bpea$policies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"pass\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"mark\",\"reason\":\"disable in splash mode\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"mark\",\"reason\":\"disable in teen mode\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"mark\",\"reason\":\"disable in basic mode\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"mark\",\"reason\":\"disable when app in strict background\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"mark\",\"reason\":\"disable when privacy is not agreed\"}", JsonObject.class);
            JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"block\",\"reason\":\"pasteboard auto read is disabled\"}", JsonObject.class);
            JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"pass\",\"reason\":\"case not config\"}", JsonObject.class);
            JsonObject jsonObject9 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"mark\",\"reason\":\"disable anyway\"}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"bpea-live_comment_paste", "bpea-cjpay_android_edit_text_clipboard"});
            Intrinsics.checkNotNull(jsonObject);
            Intrinsics.checkNotNull(jsonObject2);
            Intrinsics.checkNotNull(jsonObject3);
            Intrinsics.checkNotNull(jsonObject4);
            Intrinsics.checkNotNull(jsonObject5);
            Intrinsics.checkNotNull(jsonObject6);
            Intrinsics.checkNotNull(jsonObject7);
            Intrinsics.checkNotNull(jsonObject8);
            Intrinsics.checkNotNull(jsonObject9);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("ruleModel0", new RuleHardCodeModel("允许", jsonObject, "true", "enable", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$policies$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel1", new RuleHardCodeModel("开屏禁用，调用 mark", jsonObject2, "(is_in_splash == true)", "disable_in_splash_mark", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$policies$2.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("is_in_splash");
                    if (value instanceof Boolean) {
                        bool = (Boolean) value;
                    } else {
                        bool = null;
                    }
                    boolean z = true;
                    if (bool != null && !bool.booleanValue()) {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel2", new RuleHardCodeModel("青少年模式下调用 mark", jsonObject3, "(is_teen_mode == true)", "disable_in_teenmode_mark", (AnonymousClass3) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$policies$2.3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("is_teen_mode");
                    if (value instanceof Boolean) {
                        bool = (Boolean) value;
                    } else {
                        bool = null;
                    }
                    boolean z = true;
                    if (bool != null && !bool.booleanValue()) {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel3", new RuleHardCodeModel("基本模式下调用 mark", jsonObject4, "(is_basic_mode == true)", "disable_in_basic_mode_mark", (AnonymousClass4) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$policies$2.4
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("is_basic_mode");
                    if (value instanceof Boolean) {
                        bool = (Boolean) value;
                    } else {
                        bool = null;
                    }
                    boolean z = true;
                    if (bool != null && !bool.booleanValue()) {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel4", new RuleHardCodeModel("后台调用 mark ", jsonObject5, "(cold_launch_duration >= 30000) && (enter_background_duration >= 15000)", "disable_in_background_mark_new", (AnonymousClass5) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$policies$2.5
                /* JADX WARN: Removed duplicated region for block: B:32:0x0076  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r7) {
                    /*
                        r6 = this;
                        X.027W r7 = (X.C027W) r7
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                        java.lang.String r3 = "cold_launch_duration"
                        java.lang.Object r2 = r7.getValue(r3)
                        boolean r1 = r2 instanceof java.lang.Long
                        r0 = 0
                        if (r1 == 0) goto L78
                        java.lang.Long r2 = (java.lang.Long) r2
                    L14:
                        if (r2 == 0) goto L5a
                        long r3 = r2.longValue()
                    L1a:
                        r1 = 30000(0x7530, double:1.4822E-319)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        r5 = 1
                        if (r0 < 0) goto L76
                        java.lang.String r2 = "enter_background_duration"
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Long
                        if (r0 == 0) goto L3e
                        java.lang.Long r1 = (java.lang.Long) r1
                        if (r1 == 0) goto L3e
                        long r3 = r1.longValue()
                    L33:
                        r1 = 15000(0x3a98, double:7.411E-320)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 < 0) goto L76
                    L39:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
                        return r0
                    L3e:
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto L76
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto L76
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        if (r0 == 0) goto L76
                        long r3 = r0.longValue()
                        goto L33
                    L5a:
                        java.lang.Object r1 = r7.getValue(r3)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto L76
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto L76
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        if (r0 == 0) goto L76
                        long r3 = r0.longValue()
                        goto L1a
                    L76:
                        r5 = 0
                        goto L39
                    L78:
                        r2 = r0
                        goto L14
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Bpea$policies$2.AnonymousClass5.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel5", new RuleHardCodeModel("隐私协议不同意 mark", jsonObject6, "(has_agreed_privacy == false)", "disable_for_privacy_alert_mark", (AnonymousClass6) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$policies$2.6
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    boolean zBooleanValue;
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("has_agreed_privacy");
                    if ((value instanceof Boolean) && (bool = (Boolean) value) != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    return Boolean.valueOf(!zBooleanValue);
                }
            })), TuplesKt.to("ruleModel6", new RuleHardCodeModel("剪切板自动读取", jsonObject7, "(enable_auto_read_clip_board == false) && (cert_token out [\"bpea-live_comment_paste\",\"bpea-cjpay_android_edit_text_clipboard\"])", "pasteboard_auto_read", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$policies$2.7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r4) {
                    /*
                        r3 = this;
                        X.027W r4 = (X.C027W) r4
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                        java.lang.String r0 = "enable_auto_read_clip_board"
                        java.lang.Object r1 = r4.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.Boolean
                        if (r0 == 0) goto L39
                        java.lang.Boolean r1 = (java.lang.Boolean) r1
                        r2 = 1
                        if (r1 == 0) goto L39
                        boolean r0 = r1.booleanValue()
                        r0 = r0 ^ 1
                        if (r0 == 0) goto L39
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "cert_token"
                        java.lang.Object r0 = r4.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        r0 = r0 ^ 1
                        if (r0 == 0) goto L39
                    L34:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
                        return r0
                    L39:
                        r2 = 0
                        goto L34
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Bpea$policies$2.AnonymousClass7.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel7", new RuleHardCodeModel("逃逸处理", jsonObject8, "true", "monitor_escape", (AnonymousClass8) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$policies$2.8
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel8", new RuleHardCodeModel("完全禁止", jsonObject9, "true", "disable_anyway_mark", (AnonymousClass9) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$policies$2.9
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })));
        }
    });
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((Bpea$strategies$2) new Function0<LinkedHashMap<String, ArrayList<String>>>() { // from class: com.bytedance.hardcode.Bpea$strategies$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, ArrayList<String>> invoke() {
            LinkedHashMap<String, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put("device_info_strategy4", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5", "ruleModel3", "ruleModel4", "ruleModel2"));
            linkedHashMap.put("location_common", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5", "ruleModel3"));
            linkedHashMap.put("audio_release", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5"));
            linkedHashMap.put("record_common", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5", "ruleModel3", "ruleModel4"));
            linkedHashMap.put("pasteboard_read", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5", "ruleModel3", "ruleModel4", "ruleModel6"));
            linkedHashMap.put("permission_common", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5", "ruleModel3"));
            linkedHashMap.put("video_common", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5", "ruleModel3", "ruleModel4"));
            linkedHashMap.put("device_info_strategy5", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5", "ruleModel2"));
            linkedHashMap.put("pasteboard_common", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5", "ruleModel3", "ruleModel4"));
            linkedHashMap.put("location_request", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5", "ruleModel3", "ruleModel4", "ruleModel2", "ruleModel1"));
            linkedHashMap.put("device_info_strategy6", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5", "ruleModel3"));
            linkedHashMap.put("record_release", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0"));
            linkedHashMap.put("video_release", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0"));
            linkedHashMap.put("device_info_strict_mode", CollectionsKt__CollectionsKt.arrayListOf("ruleModel8"));
            linkedHashMap.put("device_info_strategy3", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5", "ruleModel3", "ruleModel4"));
            linkedHashMap.put("monitor_escape", CollectionsKt__CollectionsKt.arrayListOf("ruleModel7"));
            linkedHashMap.put("location_init_enable", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0"));
            linkedHashMap.put("audio_common", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5", "ruleModel3", "ruleModel4"));
            linkedHashMap.put("device_info_strategy1", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5", "ruleModel3", "ruleModel2"));
            return linkedHashMap;
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy((Bpea$constPool$2) new Function0<LinkedHashMap<String, Object>>() { // from class: com.bytedance.hardcode.Bpea$constPool$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, Object> invoke() {
            return new LinkedHashMap<>();
        }
    });
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy((Bpea$fastSelectIds$2) new Function0<LinkedHashMap<Integer, ArrayList<String>>>() { // from class: com.bytedance.hardcode.Bpea$fastSelectIds$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<Integer, ArrayList<String>> invoke() {
            LinkedHashMap<Integer, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put(-1, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0", "strategyModel1", "strategyModel2", "strategyModel3", "strategyModel4", "strategyModel5", "strategyModel6", "strategyModel7", "strategyModel8", "strategyModel9", "strategyModel10", "strategyModel11", "strategyModel12", "strategyModel13", "strategyModel14", "strategyModel15", "strategyModel16", "strategyModel17", "strategyModel18"));
            return linkedHashMap;
        }
    });
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new Function0<ArrayList<RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.Bpea$ruleHardCodeModelList$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"location_init_enable\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"location_common\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"location_request\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"pasteboard_read\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"pasteboard_common\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"video_common\"}", JsonObject.class);
            JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"video_release\"}", JsonObject.class);
            JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"audio_release\"}", JsonObject.class);
            JsonObject jsonObject9 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"audio_common\"}", JsonObject.class);
            JsonObject jsonObject10 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"device_info_strategy1\"}", JsonObject.class);
            JsonObject jsonObject11 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"device_info_strategy3\"}", JsonObject.class);
            JsonObject jsonObject12 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"device_info_strategy4\"}", JsonObject.class);
            JsonObject jsonObject13 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"device_info_strategy5\"}", JsonObject.class);
            JsonObject jsonObject14 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"device_info_strategy6\"}", JsonObject.class);
            JsonObject jsonObject15 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"device_info_strict_mode\"}", JsonObject.class);
            JsonObject jsonObject16 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"permission_common\"}", JsonObject.class);
            JsonObject jsonObject17 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"record_common\"}", JsonObject.class);
            JsonObject jsonObject18 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"record_release\"}", JsonObject.class);
            JsonObject jsonObject19 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"monitor_escape\"}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"init", "locationSDK_init"});
            final List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"location_getLastKnownLocation", "locationSDK_getLastKnowLocation"});
            final List listListOf3 = CollectionsKt__CollectionsJVMKt.listOf("locationSDK");
            final List listListOf4 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"clipboard_getText", "clipboard_getClip", "clipboard_getDescription", "clipboard_addListener"});
            final List listListOf5 = CollectionsKt__CollectionsJVMKt.listOf("clipboard");
            final List listListOf6 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"camera_open1", "camera_open2"});
            final List listListOf7 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"camera_close1", "camera_close2"});
            final List listListOf8 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"audio_release", "audio_stop"});
            final List listListOf9 = CollectionsKt__CollectionsJVMKt.listOf("audio_start");
            final List listListOf10 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"deviceInfo_bluetoothAdapter_getAddress", "deviceInfo_bluetoothDevice_getAddress", "deviceInfo_networkInterface_getHardwareAddress", "deviceInfo_networkInterface_getNetworkInterfaces", "deviceInfo_subscriptionInfo_getIccId", "deviceInfo_telephonyManager_getSimSerialNumber", "deviceInfo_telephonyManager_getImei", "deviceInfo_telephonyManager_getDeviceSoftwareVersion", "deviceInfo_wifiInfo_getMacAddress", "deviceInfo_wifiInfo_getBSSID", "deviceInfo_wifimanager_getConfiguredNetworks", "deviceInfo_wifiInfo_getSSID", "deviceInfo_packageManger_getInstalledApplications", "deviceInfo_packageManger_getInstalledPackages", "deviceInfo_telephonyManager_getDeviceId", "deviceInfo_wifimanager_getConnectionInfo"});
            final List listListOf11 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"deviceInfo_telephonyManager_getCellLocation", "deviceInfo_sensorManager_getDefaultSensor", "deviceInfo_sensorManager_getSensorList", "deviceInfo_sensorManager_getDynamicSensorList"});
            final List listListOf12 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"deviceInfo_BluetoothLeScanner_startScan", "deviceInfo_wifimanager_startScan", "deviceInfo_telephonyManager_getAllCellInfo", "deviceInfo_wifimanager_getScanResults"});
            final List listListOf13 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"deviceInfo_inet4Address_getHostAddress", "deviceInfo_inet6Address_getHostAddress", "deviceInfo_wifiInfo_getIpAddress"});
            final List listListOf14 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"deviceInfo_build_getSerial", "deviceInfo_telephonyManager_getSubscriberId"});
            final List listListOf15 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"deviceInfo_telephonyManager_getLine1Number", "deviceInfo_telecomManager_getLine1Number"});
            final List listListOf16 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"mediaRecord_stop", "mediaRecord_release"});
            Intrinsics.checkNotNull(jsonObject);
            Intrinsics.checkNotNull(jsonObject2);
            Intrinsics.checkNotNull(jsonObject3);
            Intrinsics.checkNotNull(jsonObject4);
            Intrinsics.checkNotNull(jsonObject5);
            Intrinsics.checkNotNull(jsonObject6);
            Intrinsics.checkNotNull(jsonObject7);
            Intrinsics.checkNotNull(jsonObject8);
            Intrinsics.checkNotNull(jsonObject9);
            Intrinsics.checkNotNull(jsonObject10);
            Intrinsics.checkNotNull(jsonObject11);
            Intrinsics.checkNotNull(jsonObject12);
            Intrinsics.checkNotNull(jsonObject13);
            Intrinsics.checkNotNull(jsonObject14);
            Intrinsics.checkNotNull(jsonObject15);
            Intrinsics.checkNotNull(jsonObject16);
            Intrinsics.checkNotNull(jsonObject17);
            Intrinsics.checkNotNull(jsonObject18);
            Intrinsics.checkNotNull(jsonObject19);
            return CollectionsKt__CollectionsKt.arrayListOf(new RuleHardCodeModel("地理位置初始化函数豁免", jsonObject, "(entry_token in [\"init\",\"locationSDK_init\"])", "地理位置初始化函数豁免", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$ruleHardCodeModelList$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            }), new RuleHardCodeModel("过滤特定情况，默认走 location", jsonObject2, "(entry_token in [\"location_getLastKnownLocation\",\"locationSDK_getLastKnowLocation\"])", "过滤特定情况，默认走 location", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$ruleHardCodeModelList$2.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf2;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            }), new RuleHardCodeModel("请求地理位置有额外策略", jsonObject3, "(entry_datatypes isIntersect [\"locationSDK\"])", "请求地理位置有额外策略", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$ruleHardCodeModelList$2.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("isIntersect");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("entry_datatypes"), listListOf3));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("剪切板读取", jsonObject4, "(entry_token in [\"clipboard_getText\",\"clipboard_getClip\",\"clipboard_getDescription\",\"clipboard_addListener\"])", "剪切板读取", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$ruleHardCodeModelList$2.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf4;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            }), new RuleHardCodeModel("剪切板通用规则", jsonObject5, "(entry_datatypes isIntersect [\"clipboard\"])", "剪切板通用规则", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$ruleHardCodeModelList$2.5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("isIntersect");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("entry_datatypes"), listListOf5));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("开启视频规则", jsonObject6, "(entry_token in [\"camera_open1\",\"camera_open2\"])", "开启视频规则", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$ruleHardCodeModelList$2.6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf6;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            }), new RuleHardCodeModel("关闭相机", jsonObject7, "(entry_token in [\"camera_close1\",\"camera_close2\"])", "关闭相机", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$ruleHardCodeModelList$2.7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf7;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            }), new RuleHardCodeModel("关闭麦克风", jsonObject8, "(entry_token in [\"audio_release\",\"audio_stop\"])", "关闭麦克风", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$ruleHardCodeModelList$2.8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf8;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            }), new RuleHardCodeModel("音频通用规则", jsonObject9, "(entry_token in [\"audio_start\"])", "音频通用规则", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$ruleHardCodeModelList$2.9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf9;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            }), new RuleHardCodeModel("设备信息策略1命中条件", jsonObject10, "(entry_token in [\"deviceInfo_bluetoothAdapter_getAddress\",\"deviceInfo_bluetoothDevice_getAddress\",\"deviceInfo_networkInterface_getHardwareAddress\",\"deviceInfo_networkInterface_getNetworkInterfaces\",\"deviceInfo_subscriptionInfo_getIccId\",\"deviceInfo_telephonyManager_getSimSerialNumber\",\"deviceInfo_telephonyManager_getImei\",\"deviceInfo_telephonyManager_getDeviceSoftwareVersion\",\"deviceInfo_wifiInfo_getMacAddress\",\"deviceInfo_wifiInfo_getBSSID\",\"deviceInfo_wifimanager_getConfiguredNetworks\",\"deviceInfo_wifiInfo_getSSID\",\"deviceInfo_packageManger_getInstalledApplications\",\"deviceInfo_packageManger_getInstalledPackages\",\"deviceInfo_telephonyManager_getDeviceId\",\"deviceInfo_wifimanager_getConnectionInfo\"])", "设备信息策略1命中条件", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$ruleHardCodeModelList$2.10
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf10;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            }), new RuleHardCodeModel("传感器", jsonObject11, "(entry_token in [\"deviceInfo_telephonyManager_getCellLocation\",\"deviceInfo_sensorManager_getDefaultSensor\",\"deviceInfo_sensorManager_getSensorList\",\"deviceInfo_sensorManager_getDynamicSensorList\"])", "传感器", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$ruleHardCodeModelList$2.11
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf11;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            }), new RuleHardCodeModel("wifi信息", jsonObject12, "(entry_token in [\"deviceInfo_BluetoothLeScanner_startScan\",\"deviceInfo_wifimanager_startScan\",\"deviceInfo_telephonyManager_getAllCellInfo\",\"deviceInfo_wifimanager_getScanResults\"])", "wifi信息", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$ruleHardCodeModelList$2.12
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf12;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            }), new RuleHardCodeModel("网络地址", jsonObject13, "(entry_token in [\"deviceInfo_inet4Address_getHostAddress\",\"deviceInfo_inet6Address_getHostAddress\",\"deviceInfo_wifiInfo_getIpAddress\"])", "网络地址", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$ruleHardCodeModelList$2.13
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf13;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            }), new RuleHardCodeModel("设备序列号", jsonObject14, "(entry_token in [\"deviceInfo_build_getSerial\",\"deviceInfo_telephonyManager_getSubscriberId\"])", "设备序列号", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$ruleHardCodeModelList$2.14
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf14;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            }), new RuleHardCodeModel("电话号码", jsonObject15, "(entry_token in [\"deviceInfo_telephonyManager_getLine1Number\",\"deviceInfo_telecomManager_getLine1Number\"])", "电话号码", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$ruleHardCodeModelList$2.15
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf15;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            }), new RuleHardCodeModel("权限申请通用规则", jsonObject16, "(entry_token == \"EzPermission_requestPermission\")", "权限申请通用规则", (AnonymousClass16) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$ruleHardCodeModelList$2.16
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("entry_token");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(value, "EzPermission_requestPermission"));
                }
            }), new RuleHardCodeModel("开启录制规则", jsonObject17, "(entry_token == \"mediaRecord_start\")", "开启录制规则", (AnonymousClass17) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$ruleHardCodeModelList$2.17
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("entry_token");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(value, "mediaRecord_start"));
                }
            }), new RuleHardCodeModel("结束录制", jsonObject18, "(entry_token in [\"mediaRecord_stop\",\"mediaRecord_release\"])", "结束录制", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$ruleHardCodeModelList$2.18
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf16;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            }), new RuleHardCodeModel("未监控场景", jsonObject19, "true", "未监控场景", (AnonymousClass19) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Bpea$ruleHardCodeModelList$2.19
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            }));
        }
    });

    @Override // X.AbstractC716202k9
    public final boolean LJ() {
        return true;
    }

    @Override // X.AbstractC716202k9
    public final boolean LJI() {
        return true;
    }

    @Override // X.AbstractC716202k9
    public final void LJII() {
    }

    @Override // X.AbstractC716202k9
    public final String LJIIJ() {
        return "4b0a7a6c1c9e6a019395ae2945918d6b";
    }

    @Override // X.AbstractC716202k9
    public final JsonObject LJIIJJI() {
        return null;
    }

    @Override // X.AbstractC716202k9
    public final LinkedHashMap<String, Object> LIZ() {
        return (LinkedHashMap) this.LJ.getValue();
    }

    @Override // X.AbstractC716202k9
    public final LinkedHashMap<Integer, ArrayList<String>> LIZIZ() {
        return (LinkedHashMap) this.LJFF.getValue();
    }

    @Override // X.AbstractC716202k9
    public final LinkedHashMap<String, RuleHardCodeModel> LIZLLL() {
        return (LinkedHashMap) this.LIZJ.getValue();
    }

    @Override // X.AbstractC716202k9
    public final ArrayList<RuleHardCodeModel> LJFF() {
        return (ArrayList) this.LJI.getValue();
    }

    @Override // X.AbstractC716202k9
    public final LinkedHashMap<String, ArrayList<String>> LJIIIIZZ() {
        return (LinkedHashMap) this.LIZLLL.getValue();
    }

    @Override // X.AbstractC716202k9
    public final LinkedHashMap<String, RuleHardCodeModel> LJIIIZ() {
        return (LinkedHashMap) this.LIZIZ.getValue();
    }
}
