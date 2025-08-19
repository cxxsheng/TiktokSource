package com.bytedance.hardcode;

import X.AbstractC716202k9;
import X.C027W;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ruler.base.models.RuleHardCodeModel;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GuardFuse extends AbstractC716202k9 {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"APP_LIST_Collection\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"APP_LIST_RUNTIME_Collection\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"AUDIO_Collection\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"BASE_STATION_Collection\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"BLUETOOTH_ADDRESS_Collection\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"BLUETOOTH_DEVICES_Collection\"}", JsonObject.class);
            JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"BSSID_Collection\"}", JsonObject.class);
            JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ICCID_Collection\"}", JsonObject.class);
            JsonObject jsonObject9 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"IMEI_Collection\"}", JsonObject.class);
            JsonObject jsonObject10 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"IMSI_Collection\"}", JsonObject.class);
            JsonObject jsonObject11 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"IP_Collection\"}", JsonObject.class);
            JsonObject jsonObject12 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"LONGITIUDE_AND_LATITUDE_Collection\"}", JsonObject.class);
            JsonObject jsonObject13 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"MAC_Collection\"}", JsonObject.class);
            JsonObject jsonObject14 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"MEID_Collection\"}", JsonObject.class);
            JsonObject jsonObject15 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"OTHER_ACCOUNTS_Collection\"}", JsonObject.class);
            JsonObject jsonObject16 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"PHONE_NUMBER_Collection\"}", JsonObject.class);
            JsonObject jsonObject17 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"PRIMARY_CLIP_READ_Collection\"}", JsonObject.class);
            JsonObject jsonObject18 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"PRIMARY_CLIP_WRITE_Collection\"}", JsonObject.class);
            JsonObject jsonObject19 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"SCREEN_RECORD_Collection\"}", JsonObject.class);
            JsonObject jsonObject20 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"SENSOR_Collection\"}", JsonObject.class);
            JsonObject jsonObject21 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"SN_Collection\"}", JsonObject.class);
            JsonObject jsonObject22 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"SSID_Collection\"}", JsonObject.class);
            JsonObject jsonObject23 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"TAC_Collection\"}", JsonObject.class);
            JsonObject jsonObject24 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"VIDEO_Collection\"}", JsonObject.class);
            JsonObject jsonObject25 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"WIFI_APLIST_Collection\"}", JsonObject.class);
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101304, 101308, 101309, 101310});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101300, 101301, 101302, 101306, 101307});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100400, 100402, 100500, 100502});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100900, 100901, 100902, 100903, 100904, 100905, 100906, 100907, 100908, 100909, 100910, 100911, 100912});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100014, 100015});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100017, 100018});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101400, 101500});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101601, 102015, 101600});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100000, 100001, 100002, 100003, 100004});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101700, 101701});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101602, 102017, 101600});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102500, 102501, 102502, 102503, 102504});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102000, 102001});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101804, 101803, 101809});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101800, 101807, 101808});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102100, 102101, 102104, 102105});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100700, 100702, 100703});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101200, 102002});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100100, 100206, 100500, 100502});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101001, 102300, 102301, 102302});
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
            Intrinsics.checkNotNull(jsonObject20);
            Intrinsics.checkNotNull(jsonObject21);
            Intrinsics.checkNotNull(jsonObject22);
            Intrinsics.checkNotNull(jsonObject23);
            Intrinsics.checkNotNull(jsonObject24);
            Intrinsics.checkNotNull(jsonObject25);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("strategyModel0", new RuleHardCodeModel("APP_LIST_Collection", jsonObject, "(api_id in [101304,101308,101309,101310])", "APP_LIST_Collection", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel1", new RuleHardCodeModel("APP_LIST_RUNTIME_Collection", jsonObject2, "(api_id in [101300,101301,101302,101306,101307])", "APP_LIST_RUNTIME_Collection", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel2", new RuleHardCodeModel("AUDIO_Collection", jsonObject3, "(api_id in [100400,100402,100500,100502])", "AUDIO_Collection", (AnonymousClass3) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel3", new RuleHardCodeModel("BASE_STATION_Collection", jsonObject4, "(api_id in [100900,100901,100902,100903,100904,100905,100906,100907,100908,100909,100910,100911,100912])", "BASE_STATION_Collection", (AnonymousClass4) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.4
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel4", new RuleHardCodeModel("BLUETOOTH_ADDRESS_Collection", jsonObject5, "(api_id in [100014,100015])", "BLUETOOTH_ADDRESS_Collection", (AnonymousClass5) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.5
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel5", new RuleHardCodeModel("BLUETOOTH_DEVICES_Collection", jsonObject6, "(api_id in [100017,100018])", "BLUETOOTH_DEVICES_Collection", (AnonymousClass6) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.6
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel6", new RuleHardCodeModel("BSSID_Collection", jsonObject7, "(api_id == 101100)", "BSSID_Collection", (AnonymousClass7) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.7
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel7", new RuleHardCodeModel("ICCID_Collection", jsonObject8, "(api_id in [101400,101500])", "ICCID_Collection", (AnonymousClass8) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.8
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel8", new RuleHardCodeModel("IMEI_Collection", jsonObject9, "(api_id in [101601,102015,101600])", "IMEI_Collection", (AnonymousClass9) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.9
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel9", new RuleHardCodeModel("IMSI_Collection", jsonObject10, "(api_id == 101900)", "IMSI_Collection", (AnonymousClass10) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.10
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel10", new RuleHardCodeModel("IP_Collection", jsonObject11, "(api_id == 100016)", "IP_Collection", (AnonymousClass11) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.11
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel11", new RuleHardCodeModel("LONGITIUDE_AND_LATITUDE_Collection", jsonObject12, "(api_id in [100000,100001,100002,100003,100004])", "LONGITIUDE_AND_LATITUDE_Collection", (AnonymousClass12) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.12
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel12", new RuleHardCodeModel("MAC_Collection", jsonObject13, "(api_id in [101700,101701])", "MAC_Collection", (AnonymousClass13) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.13
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel13", new RuleHardCodeModel("MEID_Collection", jsonObject14, "(api_id in [101602,102017,101600])", "MEID_Collection", (AnonymousClass14) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.14
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel14", new RuleHardCodeModel("OTHER_ACCOUNTS_Collection", jsonObject15, "(api_id in [102500,102501,102502,102503,102504])", "OTHER_ACCOUNTS_Collection", (AnonymousClass15) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.15
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel15", new RuleHardCodeModel("PHONE_NUMBER_Collection", jsonObject16, "(api_id in [102000,102001])", "PHONE_NUMBER_Collection", (AnonymousClass16) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.16
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel16", new RuleHardCodeModel("PRIMARY_CLIP_READ_Collection", jsonObject17, "(api_id in [101804,101803,101809])", "PRIMARY_CLIP_READ_Collection", (AnonymousClass17) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.17
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel17", new RuleHardCodeModel("PRIMARY_CLIP_WRITE_Collection", jsonObject18, "(api_id in [101800,101807,101808])", "PRIMARY_CLIP_WRITE_Collection", (AnonymousClass18) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.18
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel18", new RuleHardCodeModel("SCREEN_RECORD_Collection", jsonObject19, "(api_id in [102100,102101,102104,102105])", "SCREEN_RECORD_Collection", (AnonymousClass19) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.19
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel19", new RuleHardCodeModel("SENSOR_Collection", jsonObject20, "(api_id in [100700,100702,100703])", "SENSOR_Collection", (AnonymousClass20) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.20
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel20", new RuleHardCodeModel("SN_Collection", jsonObject21, "(api_id in [101200,102002])", "SN_Collection", (AnonymousClass21) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.21
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel21", new RuleHardCodeModel("SSID_Collection", jsonObject22, "(api_id == 101000)", "SSID_Collection", (AnonymousClass22) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.22
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel22", new RuleHardCodeModel("TAC_Collection", jsonObject23, "(api_id == 102016)", "TAC_Collection", (AnonymousClass23) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.23
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel23", new RuleHardCodeModel("VIDEO_Collection", jsonObject24, "(api_id in [100100,100206,100500,100502])", "VIDEO_Collection", (AnonymousClass24) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.24
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel24", new RuleHardCodeModel("WIFI_APLIST_Collection", jsonObject25, "(api_id in [101001,102300,102301,102302])", "WIFI_APLIST_Collection", (AnonymousClass25) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$strategyMap$2.25
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })));
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.GuardFuse$policies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"fuse\"}", JsonObject.class);
            Intrinsics.checkNotNull(jsonObject);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("ruleModel0", new RuleHardCodeModel("BasicMode_CompletelyProhibited", jsonObject, "(is_basic_mode == true)", "BasicMode_CompletelyProhibited", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$policies$2.1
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
            })), TuplesKt.to("ruleModel1", new RuleHardCodeModel("BeforePrivacyPopup_CompletelyProhibited", jsonObject, "(has_agreed_privacy == false)", "BeforePrivacyPopup_CompletelyProhibited", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$policies$2.2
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
            })), TuplesKt.to("ruleModel2", new RuleHardCodeModel("Background_CompletelyProhibited", jsonObject, "(enter_background_duration >= 30000) && (cold_launch_duration >= 30000)", "Background_CompletelyProhibited", (AnonymousClass3) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$policies$2.3
                /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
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
                        java.lang.String r3 = "enter_background_duration"
                        java.lang.Object r2 = r7.getValue(r3)
                        boolean r1 = r2 instanceof java.lang.Long
                        r0 = 0
                        if (r1 == 0) goto L76
                        java.lang.Long r2 = (java.lang.Long) r2
                    L14:
                        if (r2 == 0) goto L58
                        long r1 = r2.longValue()
                    L1a:
                        r4 = 30000(0x7530, double:1.4822E-319)
                        int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                        r3 = 1
                        if (r0 < 0) goto L74
                        java.lang.String r2 = "cold_launch_duration"
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Long
                        if (r0 == 0) goto L3c
                        java.lang.Long r1 = (java.lang.Long) r1
                        if (r1 == 0) goto L3c
                        long r1 = r1.longValue()
                    L33:
                        int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                        if (r0 < 0) goto L74
                    L37:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
                        return r0
                    L3c:
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto L74
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto L74
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        if (r0 == 0) goto L74
                        long r1 = r0.longValue()
                        goto L33
                    L58:
                        java.lang.Object r1 = r7.getValue(r3)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto L74
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto L74
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        if (r0 == 0) goto L74
                        long r1 = r0.longValue()
                        goto L1a
                    L74:
                        r3 = 0
                        goto L37
                    L76:
                        r2 = r0
                        goto L14
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.GuardFuse$policies$2.AnonymousClass3.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel3", new RuleHardCodeModel("TeenMode_CompletelyProhibited", jsonObject, "(is_teen_mode == true)", "TeenMode_CompletelyProhibited", (AnonymousClass4) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$policies$2.4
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
            })));
        }
    });
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((GuardFuse$strategies$2) new Function0<LinkedHashMap<String, ArrayList<String>>>() { // from class: com.bytedance.hardcode.GuardFuse$strategies$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, ArrayList<String>> invoke() {
            LinkedHashMap<String, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put("OTHER_ACCOUNTS_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel1"));
            linkedHashMap.put("MAC_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0", "ruleModel1"));
            linkedHashMap.put("MEID_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0", "ruleModel1"));
            linkedHashMap.put("SENSOR_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel1"));
            linkedHashMap.put("IP_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0", "ruleModel1"));
            linkedHashMap.put("IMEI_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0", "ruleModel1"));
            linkedHashMap.put("BSSID_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0", "ruleModel1", "ruleModel3"));
            linkedHashMap.put("APP_LIST_RUNTIME_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel1"));
            linkedHashMap.put("BLUETOOTH_DEVICES_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel1"));
            linkedHashMap.put("WIFI_APLIST_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0", "ruleModel1"));
            linkedHashMap.put("SCREEN_RECORD_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel1"));
            linkedHashMap.put("PRIMARY_CLIP_READ_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel1"));
            linkedHashMap.put("AUDIO_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0", "ruleModel1"));
            linkedHashMap.put("IMSI_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0", "ruleModel1"));
            linkedHashMap.put("PHONE_NUMBER_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel2", "ruleModel0", "ruleModel1", "ruleModel3"));
            linkedHashMap.put("APP_LIST_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0", "ruleModel1", "ruleModel3"));
            linkedHashMap.put("SSID_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0", "ruleModel1", "ruleModel3"));
            linkedHashMap.put("VIDEO_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0", "ruleModel1"));
            linkedHashMap.put("BASE_STATION_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel1"));
            linkedHashMap.put("TAC_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel1"));
            linkedHashMap.put("ICCID_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0", "ruleModel1"));
            linkedHashMap.put("PRIMARY_CLIP_WRITE_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel1"));
            linkedHashMap.put("LONGITIUDE_AND_LATITUDE_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0", "ruleModel1"));
            linkedHashMap.put("BLUETOOTH_ADDRESS_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0", "ruleModel1"));
            linkedHashMap.put("SN_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0", "ruleModel1"));
            return linkedHashMap;
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy((GuardFuse$constPool$2) new Function0<LinkedHashMap<String, Object>>() { // from class: com.bytedance.hardcode.GuardFuse$constPool$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, Object> invoke() {
            return new LinkedHashMap<>();
        }
    });
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy((GuardFuse$fastSelectIds$2) new Function0<LinkedHashMap<Integer, ArrayList<String>>>() { // from class: com.bytedance.hardcode.GuardFuse$fastSelectIds$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<Integer, ArrayList<String>> invoke() {
            LinkedHashMap<Integer, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put(100000, CollectionsKt__CollectionsKt.arrayListOf("strategyModel11"));
            linkedHashMap.put(100001, CollectionsKt__CollectionsKt.arrayListOf("strategyModel11"));
            linkedHashMap.put(100002, CollectionsKt__CollectionsKt.arrayListOf("strategyModel11"));
            linkedHashMap.put(100003, CollectionsKt__CollectionsKt.arrayListOf("strategyModel11"));
            linkedHashMap.put(100004, CollectionsKt__CollectionsKt.arrayListOf("strategyModel11"));
            linkedHashMap.put(100014, CollectionsKt__CollectionsKt.arrayListOf("strategyModel4"));
            linkedHashMap.put(100015, CollectionsKt__CollectionsKt.arrayListOf("strategyModel4"));
            linkedHashMap.put(100016, CollectionsKt__CollectionsKt.arrayListOf("strategyModel10"));
            linkedHashMap.put(100017, CollectionsKt__CollectionsKt.arrayListOf("strategyModel5"));
            linkedHashMap.put(100018, CollectionsKt__CollectionsKt.arrayListOf("strategyModel5"));
            linkedHashMap.put(100100, CollectionsKt__CollectionsKt.arrayListOf("strategyModel23"));
            linkedHashMap.put(100206, CollectionsKt__CollectionsKt.arrayListOf("strategyModel23"));
            linkedHashMap.put(100400, CollectionsKt__CollectionsKt.arrayListOf("strategyModel2"));
            linkedHashMap.put(100402, CollectionsKt__CollectionsKt.arrayListOf("strategyModel2"));
            linkedHashMap.put(100500, CollectionsKt__CollectionsKt.arrayListOf("strategyModel2", "strategyModel23"));
            linkedHashMap.put(100502, CollectionsKt__CollectionsKt.arrayListOf("strategyModel2", "strategyModel23"));
            linkedHashMap.put(100700, CollectionsKt__CollectionsKt.arrayListOf("strategyModel19"));
            linkedHashMap.put(100702, CollectionsKt__CollectionsKt.arrayListOf("strategyModel19"));
            linkedHashMap.put(100703, CollectionsKt__CollectionsKt.arrayListOf("strategyModel19"));
            linkedHashMap.put(100900, CollectionsKt__CollectionsKt.arrayListOf("strategyModel3"));
            linkedHashMap.put(100901, CollectionsKt__CollectionsKt.arrayListOf("strategyModel3"));
            linkedHashMap.put(100902, CollectionsKt__CollectionsKt.arrayListOf("strategyModel3"));
            linkedHashMap.put(100903, CollectionsKt__CollectionsKt.arrayListOf("strategyModel3"));
            linkedHashMap.put(100904, CollectionsKt__CollectionsKt.arrayListOf("strategyModel3"));
            linkedHashMap.put(100905, CollectionsKt__CollectionsKt.arrayListOf("strategyModel3"));
            linkedHashMap.put(100906, CollectionsKt__CollectionsKt.arrayListOf("strategyModel3"));
            linkedHashMap.put(100907, CollectionsKt__CollectionsKt.arrayListOf("strategyModel3"));
            linkedHashMap.put(100908, CollectionsKt__CollectionsKt.arrayListOf("strategyModel3"));
            linkedHashMap.put(100909, CollectionsKt__CollectionsKt.arrayListOf("strategyModel3"));
            linkedHashMap.put(100910, CollectionsKt__CollectionsKt.arrayListOf("strategyModel3"));
            linkedHashMap.put(100911, CollectionsKt__CollectionsKt.arrayListOf("strategyModel3"));
            linkedHashMap.put(100912, CollectionsKt__CollectionsKt.arrayListOf("strategyModel3"));
            linkedHashMap.put(101000, CollectionsKt__CollectionsKt.arrayListOf("strategyModel21"));
            linkedHashMap.put(101001, CollectionsKt__CollectionsKt.arrayListOf("strategyModel24"));
            linkedHashMap.put(101100, CollectionsKt__CollectionsKt.arrayListOf("strategyModel6"));
            linkedHashMap.put(101200, CollectionsKt__CollectionsKt.arrayListOf("strategyModel20"));
            linkedHashMap.put(101300, CollectionsKt__CollectionsKt.arrayListOf("strategyModel1"));
            linkedHashMap.put(101301, CollectionsKt__CollectionsKt.arrayListOf("strategyModel1"));
            linkedHashMap.put(101302, CollectionsKt__CollectionsKt.arrayListOf("strategyModel1"));
            linkedHashMap.put(101304, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0"));
            linkedHashMap.put(101306, CollectionsKt__CollectionsKt.arrayListOf("strategyModel1"));
            linkedHashMap.put(101307, CollectionsKt__CollectionsKt.arrayListOf("strategyModel1"));
            linkedHashMap.put(101308, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0"));
            linkedHashMap.put(101309, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0"));
            linkedHashMap.put(101310, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0"));
            linkedHashMap.put(101400, CollectionsKt__CollectionsKt.arrayListOf("strategyModel7"));
            linkedHashMap.put(101500, CollectionsKt__CollectionsKt.arrayListOf("strategyModel7"));
            linkedHashMap.put(101600, CollectionsKt__CollectionsKt.arrayListOf("strategyModel8", "strategyModel13"));
            linkedHashMap.put(101601, CollectionsKt__CollectionsKt.arrayListOf("strategyModel8"));
            linkedHashMap.put(101602, CollectionsKt__CollectionsKt.arrayListOf("strategyModel13"));
            linkedHashMap.put(101700, CollectionsKt__CollectionsKt.arrayListOf("strategyModel12"));
            linkedHashMap.put(101701, CollectionsKt__CollectionsKt.arrayListOf("strategyModel12"));
            linkedHashMap.put(101800, CollectionsKt__CollectionsKt.arrayListOf("strategyModel17"));
            linkedHashMap.put(101803, CollectionsKt__CollectionsKt.arrayListOf("strategyModel16"));
            linkedHashMap.put(101804, CollectionsKt__CollectionsKt.arrayListOf("strategyModel16"));
            linkedHashMap.put(101807, CollectionsKt__CollectionsKt.arrayListOf("strategyModel17"));
            linkedHashMap.put(101808, CollectionsKt__CollectionsKt.arrayListOf("strategyModel17"));
            linkedHashMap.put(101809, CollectionsKt__CollectionsKt.arrayListOf("strategyModel16"));
            linkedHashMap.put(101900, CollectionsKt__CollectionsKt.arrayListOf("strategyModel9"));
            linkedHashMap.put(102000, CollectionsKt__CollectionsKt.arrayListOf("strategyModel15"));
            linkedHashMap.put(102001, CollectionsKt__CollectionsKt.arrayListOf("strategyModel15"));
            linkedHashMap.put(102002, CollectionsKt__CollectionsKt.arrayListOf("strategyModel20"));
            linkedHashMap.put(102015, CollectionsKt__CollectionsKt.arrayListOf("strategyModel8"));
            linkedHashMap.put(102016, CollectionsKt__CollectionsKt.arrayListOf("strategyModel22"));
            linkedHashMap.put(102017, CollectionsKt__CollectionsKt.arrayListOf("strategyModel13"));
            linkedHashMap.put(102100, CollectionsKt__CollectionsKt.arrayListOf("strategyModel18"));
            linkedHashMap.put(102101, CollectionsKt__CollectionsKt.arrayListOf("strategyModel18"));
            linkedHashMap.put(102104, CollectionsKt__CollectionsKt.arrayListOf("strategyModel18"));
            linkedHashMap.put(102105, CollectionsKt__CollectionsKt.arrayListOf("strategyModel18"));
            linkedHashMap.put(102300, CollectionsKt__CollectionsKt.arrayListOf("strategyModel24"));
            linkedHashMap.put(102301, CollectionsKt__CollectionsKt.arrayListOf("strategyModel24"));
            linkedHashMap.put(102302, CollectionsKt__CollectionsKt.arrayListOf("strategyModel24"));
            linkedHashMap.put(102500, CollectionsKt__CollectionsKt.arrayListOf("strategyModel14"));
            linkedHashMap.put(102501, CollectionsKt__CollectionsKt.arrayListOf("strategyModel14"));
            linkedHashMap.put(102502, CollectionsKt__CollectionsKt.arrayListOf("strategyModel14"));
            linkedHashMap.put(102503, CollectionsKt__CollectionsKt.arrayListOf("strategyModel14"));
            linkedHashMap.put(102504, CollectionsKt__CollectionsKt.arrayListOf("strategyModel14"));
            return linkedHashMap;
        }
    });
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new Function0<ArrayList<RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"APP_LIST_Collection\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"APP_LIST_RUNTIME_Collection\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"AUDIO_Collection\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"BASE_STATION_Collection\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"BLUETOOTH_ADDRESS_Collection\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"BLUETOOTH_DEVICES_Collection\"}", JsonObject.class);
            JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"BSSID_Collection\"}", JsonObject.class);
            JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ICCID_Collection\"}", JsonObject.class);
            JsonObject jsonObject9 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"IMEI_Collection\"}", JsonObject.class);
            JsonObject jsonObject10 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"IMSI_Collection\"}", JsonObject.class);
            JsonObject jsonObject11 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"IP_Collection\"}", JsonObject.class);
            JsonObject jsonObject12 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"LONGITIUDE_AND_LATITUDE_Collection\"}", JsonObject.class);
            JsonObject jsonObject13 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"MAC_Collection\"}", JsonObject.class);
            JsonObject jsonObject14 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"MEID_Collection\"}", JsonObject.class);
            JsonObject jsonObject15 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"OTHER_ACCOUNTS_Collection\"}", JsonObject.class);
            JsonObject jsonObject16 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"PHONE_NUMBER_Collection\"}", JsonObject.class);
            JsonObject jsonObject17 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"PRIMARY_CLIP_READ_Collection\"}", JsonObject.class);
            JsonObject jsonObject18 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"PRIMARY_CLIP_WRITE_Collection\"}", JsonObject.class);
            JsonObject jsonObject19 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"SCREEN_RECORD_Collection\"}", JsonObject.class);
            JsonObject jsonObject20 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"SENSOR_Collection\"}", JsonObject.class);
            JsonObject jsonObject21 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"SN_Collection\"}", JsonObject.class);
            JsonObject jsonObject22 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"SSID_Collection\"}", JsonObject.class);
            JsonObject jsonObject23 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"TAC_Collection\"}", JsonObject.class);
            JsonObject jsonObject24 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"VIDEO_Collection\"}", JsonObject.class);
            JsonObject jsonObject25 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"WIFI_APLIST_Collection\"}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101304, 101308, 101309, 101310});
            final List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101300, 101301, 101302, 101306, 101307});
            final List listListOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100400, 100402, 100500, 100502});
            final List listListOf4 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100900, 100901, 100902, 100903, 100904, 100905, 100906, 100907, 100908, 100909, 100910, 100911, 100912});
            final List listListOf5 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100014, 100015});
            final List listListOf6 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100017, 100018});
            final List listListOf7 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101400, 101500});
            final List listListOf8 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101601, 102015, 101600});
            final List listListOf9 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100000, 100001, 100002, 100003, 100004});
            final List listListOf10 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101700, 101701});
            final List listListOf11 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101602, 102017, 101600});
            final List listListOf12 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102500, 102501, 102502, 102503, 102504});
            final List listListOf13 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102000, 102001});
            final List listListOf14 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101804, 101803, 101809});
            final List listListOf15 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101800, 101807, 101808});
            final List listListOf16 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102100, 102101, 102104, 102105});
            final List listListOf17 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100700, 100702, 100703});
            final List listListOf18 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101200, 102002});
            final List listListOf19 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100100, 100206, 100500, 100502});
            final List listListOf20 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101001, 102300, 102301, 102302});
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
            Intrinsics.checkNotNull(jsonObject20);
            Intrinsics.checkNotNull(jsonObject21);
            Intrinsics.checkNotNull(jsonObject22);
            Intrinsics.checkNotNull(jsonObject23);
            Intrinsics.checkNotNull(jsonObject24);
            Intrinsics.checkNotNull(jsonObject25);
            return CollectionsKt__CollectionsKt.arrayListOf(new RuleHardCodeModel("APP_LIST_Collection", jsonObject, "(api_id in [101304,101308,101309,101310])", "APP_LIST_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("APP_LIST_RUNTIME_Collection", jsonObject2, "(api_id in [101300,101301,101302,101306,101307])", "APP_LIST_RUNTIME_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf2;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("AUDIO_Collection", jsonObject3, "(api_id in [100400,100402,100500,100502])", "AUDIO_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf3;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("BASE_STATION_Collection", jsonObject4, "(api_id in [100900,100901,100902,100903,100904,100905,100906,100907,100908,100909,100910,100911,100912])", "BASE_STATION_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf4;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("BLUETOOTH_ADDRESS_Collection", jsonObject5, "(api_id in [100014,100015])", "BLUETOOTH_ADDRESS_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf5;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("BLUETOOTH_DEVICES_Collection", jsonObject6, "(api_id in [100017,100018])", "BLUETOOTH_DEVICES_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf6;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("BSSID_Collection", jsonObject7, "(api_id == 101100)", "BSSID_Collection", (AnonymousClass7) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.7
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Integer num;
                    Long lValueOf;
                    long jLongValue;
                    boolean z;
                    Long l;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("api_id");
                    if ((value instanceof Long) && (l = (Long) value) != null) {
                        jLongValue = l.longValue();
                    } else {
                        Object value2 = it.getValue("api_id");
                        if ((value2 instanceof Integer) && (num = (Integer) value2) != null && (lValueOf = Long.valueOf(num.intValue())) != null) {
                            jLongValue = lValueOf.longValue();
                        }
                        z = false;
                        return Boolean.valueOf(z);
                    }
                    if (jLongValue == 101100) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            }), new RuleHardCodeModel("ICCID_Collection", jsonObject8, "(api_id in [101400,101500])", "ICCID_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf7;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("IMEI_Collection", jsonObject9, "(api_id in [101601,102015,101600])", "IMEI_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf8;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("IMSI_Collection", jsonObject10, "(api_id == 101900)", "IMSI_Collection", (AnonymousClass10) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.10
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Integer num;
                    Long lValueOf;
                    long jLongValue;
                    boolean z;
                    Long l;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("api_id");
                    if ((value instanceof Long) && (l = (Long) value) != null) {
                        jLongValue = l.longValue();
                    } else {
                        Object value2 = it.getValue("api_id");
                        if ((value2 instanceof Integer) && (num = (Integer) value2) != null && (lValueOf = Long.valueOf(num.intValue())) != null) {
                            jLongValue = lValueOf.longValue();
                        }
                        z = false;
                        return Boolean.valueOf(z);
                    }
                    if (jLongValue == 101900) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            }), new RuleHardCodeModel("IP_Collection", jsonObject11, "(api_id == 100016)", "IP_Collection", (AnonymousClass11) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.11
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Integer num;
                    Long lValueOf;
                    long jLongValue;
                    boolean z;
                    Long l;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("api_id");
                    if ((value instanceof Long) && (l = (Long) value) != null) {
                        jLongValue = l.longValue();
                    } else {
                        Object value2 = it.getValue("api_id");
                        if ((value2 instanceof Integer) && (num = (Integer) value2) != null && (lValueOf = Long.valueOf(num.intValue())) != null) {
                            jLongValue = lValueOf.longValue();
                        }
                        z = false;
                        return Boolean.valueOf(z);
                    }
                    if (jLongValue == 100016) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            }), new RuleHardCodeModel("LONGITIUDE_AND_LATITUDE_Collection", jsonObject12, "(api_id in [100000,100001,100002,100003,100004])", "LONGITIUDE_AND_LATITUDE_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.12
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf9;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("MAC_Collection", jsonObject13, "(api_id in [101700,101701])", "MAC_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.13
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf10;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("MEID_Collection", jsonObject14, "(api_id in [101602,102017,101600])", "MEID_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.14
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf11;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("OTHER_ACCOUNTS_Collection", jsonObject15, "(api_id in [102500,102501,102502,102503,102504])", "OTHER_ACCOUNTS_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.15
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf12;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("PHONE_NUMBER_Collection", jsonObject16, "(api_id in [102000,102001])", "PHONE_NUMBER_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.16
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf13;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("PRIMARY_CLIP_READ_Collection", jsonObject17, "(api_id in [101804,101803,101809])", "PRIMARY_CLIP_READ_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.17
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf14;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("PRIMARY_CLIP_WRITE_Collection", jsonObject18, "(api_id in [101800,101807,101808])", "PRIMARY_CLIP_WRITE_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.18
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf15;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("SCREEN_RECORD_Collection", jsonObject19, "(api_id in [102100,102101,102104,102105])", "SCREEN_RECORD_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.19
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf16;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("SENSOR_Collection", jsonObject20, "(api_id in [100700,100702,100703])", "SENSOR_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.20
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf17;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("SN_Collection", jsonObject21, "(api_id in [101200,102002])", "SN_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.21
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf18;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("SSID_Collection", jsonObject22, "(api_id == 101000)", "SSID_Collection", (AnonymousClass22) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.22
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Integer num;
                    Long lValueOf;
                    long jLongValue;
                    boolean z;
                    Long l;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("api_id");
                    if ((value instanceof Long) && (l = (Long) value) != null) {
                        jLongValue = l.longValue();
                    } else {
                        Object value2 = it.getValue("api_id");
                        if ((value2 instanceof Integer) && (num = (Integer) value2) != null && (lValueOf = Long.valueOf(num.intValue())) != null) {
                            jLongValue = lValueOf.longValue();
                        }
                        z = false;
                        return Boolean.valueOf(z);
                    }
                    if (jLongValue == 101000) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            }), new RuleHardCodeModel("TAC_Collection", jsonObject23, "(api_id == 102016)", "TAC_Collection", (AnonymousClass23) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.23
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Integer num;
                    Long lValueOf;
                    long jLongValue;
                    boolean z;
                    Long l;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("api_id");
                    if ((value instanceof Long) && (l = (Long) value) != null) {
                        jLongValue = l.longValue();
                    } else {
                        Object value2 = it.getValue("api_id");
                        if ((value2 instanceof Integer) && (num = (Integer) value2) != null && (lValueOf = Long.valueOf(num.intValue())) != null) {
                            jLongValue = lValueOf.longValue();
                        }
                        z = false;
                        return Boolean.valueOf(z);
                    }
                    if (jLongValue == 102016) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            }), new RuleHardCodeModel("VIDEO_Collection", jsonObject24, "(api_id in [100100,100206,100500,100502])", "VIDEO_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.24
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf19;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("WIFI_APLIST_Collection", jsonObject25, "(api_id in [101001,102300,102301,102302])", "WIFI_APLIST_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.GuardFuse$ruleHardCodeModelList$2.25
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf20;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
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
        return false;
    }

    @Override // X.AbstractC716202k9
    public final void LJII() {
    }

    @Override // X.AbstractC716202k9
    public final String LJIIJ() {
        return "0a2088467a1d0b2bc243943cfc9a0380";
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
