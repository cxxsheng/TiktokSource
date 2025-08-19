package com.bytedance.hardcode;

import X.AbstractC716202k9;
import X.C027W;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.base.models.RuleHardCodeModel;
import com.google.gson.Gson;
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
public final class ApiControlFuse extends AbstractC716202k9 {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ALBUM_Collection\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ANDROID_ID_Collection\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"APP_LIST_Collection\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"APP_LIST_RUNTIME_Collection\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"AUDIO_Collection\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"BASE_STATION_Collection\"}", JsonObject.class);
            JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"BLUETOOTH_ADDRESS_Collection\"}", JsonObject.class);
            JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"BLUETOOTH_DEVICES_Collection\"}", JsonObject.class);
            JsonObject jsonObject9 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"BROWSE_HISTORY_Collection\"}", JsonObject.class);
            JsonObject jsonObject10 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"BSSID_Collection\"}", JsonObject.class);
            JsonObject jsonObject11 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"CALENDAR_Collection\"}", JsonObject.class);
            JsonObject jsonObject12 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"CALL_LOG_Collection\"}", JsonObject.class);
            JsonObject jsonObject13 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"CONTACT_Collection\"}", JsonObject.class);
            JsonObject jsonObject14 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ICCID_Collection\"}", JsonObject.class);
            JsonObject jsonObject15 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"IMEI_Collection\"}", JsonObject.class);
            JsonObject jsonObject16 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"IMSI_Collection\"}", JsonObject.class);
            JsonObject jsonObject17 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"IP_Collection\"}", JsonObject.class);
            JsonObject jsonObject18 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"LONGITIUDE_AND_LATITUDE_Collection\"}", JsonObject.class);
            JsonObject jsonObject19 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"MAC_Collection\"}", JsonObject.class);
            JsonObject jsonObject20 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"MEID_Collection\"}", JsonObject.class);
            JsonObject jsonObject21 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"OAID_Collection\"}", JsonObject.class);
            JsonObject jsonObject22 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"OTHER_ACCOUNTS_Collection\"}", JsonObject.class);
            JsonObject jsonObject23 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"PHONE_NUMBER_Collection\"}", JsonObject.class);
            JsonObject jsonObject24 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"PRIMARY_CLIP_READ_Collection\"}", JsonObject.class);
            JsonObject jsonObject25 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"PRIMARY_CLIP_WRITE_Collection\"}", JsonObject.class);
            JsonObject jsonObject26 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"REQUEST_PERMISSION_Collection\"}", JsonObject.class);
            JsonObject jsonObject27 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"SCREEN_RECORD_Collection\"}", JsonObject.class);
            JsonObject jsonObject28 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"SENSOR_Collection\"}", JsonObject.class);
            JsonObject jsonObject29 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"SMS_Collection\"}", JsonObject.class);
            JsonObject jsonObject30 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"SN_Collection\"}", JsonObject.class);
            JsonObject jsonObject31 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"SSID_Collection\"}", JsonObject.class);
            JsonObject jsonObject32 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"TAC_Collection\"}", JsonObject.class);
            JsonObject jsonObject33 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"VIDEO_Collection\"}", JsonObject.class);
            JsonObject jsonObject34 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"WIFI_APLIST_Collection\"}", JsonObject.class);
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{240004, 240016});
            final List listListOf = CollectionsKt__CollectionsJVMKt.listOf("media");
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102003, 102004});
            final List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf("android_id");
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101304, 101308, 101309, 101310, 101305});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101300, 101301, 101302, 101306, 101307});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100400, 100402, 100500, 100502});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100900, 100901, 100902, 100903, 100904, 100905, 100906, 100907, 100908, 100909, 100910, 100911, 100912});
            CollectionsKt__CollectionsJVMKt.listOf(100913);
            final List listListOf3 = CollectionsKt__CollectionsJVMKt.listOf(1040);
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100014, 100015});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100017, 100018});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{240016, 240004});
            final List listListOf4 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"browser", "com.android.chrome.browser"});
            final List listListOf5 = CollectionsKt__CollectionsJVMKt.listOf("com.android.calendar");
            final List listListOf6 = CollectionsKt__CollectionsJVMKt.listOf("call_log");
            final List listListOf7 = CollectionsKt__CollectionsJVMKt.listOf("com.android.contacts");
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101400, 101500});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101601, 102015, 101600});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100000, 100001, 100002, 100003, 100004, 100012, 100005, 100011, 100007, 100009, 100006, 100010});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101700, 101701});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101602, 102017, 101600});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101603, 9000001, 9000002});
            final List listListOf8 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.asus.msa.SupplementaryDID.SupplementaryDIDService", "com.coolpad.deviceidsupport.DeviceIdService", "com.heytap.openid.IdentifyService", "com.mdid.msa.service.MsaIdService", "com.samsung.android.deviceidservice.DeviceIdService"});
            final List listListOf9 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"cn.nubia.identity", "com.meizu.flyme.openidsdk", "com.vivo.vms.IdProvider"});
            final List listListOf10 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.meizu.flyme.openidsdk", "com.vivo.vms.IdProvider", "cn.nubia.identity"});
            final List listListOf11 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.uodis.opendevice.OPENIDS_SERVICE", "com.hihonor.id.HnOaIdService"});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102500, 102501, 102502, 102503, 102504});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102000, 102001, 102012});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101804, 101803});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101800, 101807, 101808});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102600, 102601});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102100, 102101, 102104, 102105});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100700, 100702, 100703});
            final List listListOf12 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"sms", "mms"});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101200, 102002});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100100, 100206, 100500, 100502, 100200});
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
            Intrinsics.checkNotNull(jsonObject26);
            Intrinsics.checkNotNull(jsonObject27);
            Intrinsics.checkNotNull(jsonObject28);
            Intrinsics.checkNotNull(jsonObject29);
            Intrinsics.checkNotNull(jsonObject30);
            Intrinsics.checkNotNull(jsonObject31);
            Intrinsics.checkNotNull(jsonObject32);
            Intrinsics.checkNotNull(jsonObject33);
            Intrinsics.checkNotNull(jsonObject34);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("strategyModel0", new RuleHardCodeModel("ALBUM_Collection", jsonObject, "((api_id in [240004,240016]) && (extra_parameter_authority in [\"media\"])) || ((api_id == 240015) && (extra_parameter_authority == \"media\"))", "ALBUM_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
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
                        java.util.List<java.lang.String> r2 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
                        java.lang.String r1 = "extra_parameter_authority"
                        java.lang.Object r0 = r4.getValue(r1)
                        boolean r0 = r2.contains(r0)
                        if (r0 != 0) goto L35
                        java.lang.Object r1 = r4.getValue(r1)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L25
                        if (r1 != 0) goto L27
                    L25:
                        java.lang.String r1 = ""
                    L27:
                        java.lang.String r0 = "media"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 != 0) goto L35
                        r0 = 0
                    L30:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L35:
                        r0 = 1
                        goto L30
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("strategyModel1", new RuleHardCodeModel("ANDROID_ID_Collection", jsonObject2, "(api_id in [102003,102004]) && (extra_parameter_key in [\"android_id\"])", "ANDROID_ID_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.2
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_key")));
                }
            })), TuplesKt.to("strategyModel2", new RuleHardCodeModel("APP_LIST_Collection", jsonObject3, "(api_id in [101304,101308,101309,101310,101305]) || ((api_id == 102900) && (extra_parameter_cmd == \"pm list packages\"))", "APP_LIST_Collection", (AnonymousClass3) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("extra_parameter_cmd");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(value, "pm list packages"));
                }
            })), TuplesKt.to("strategyModel3", new RuleHardCodeModel("APP_LIST_RUNTIME_Collection", jsonObject4, "(api_id in [101300,101301,101302,101306,101307])", "APP_LIST_RUNTIME_Collection", (AnonymousClass4) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.4
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel4", new RuleHardCodeModel("AUDIO_Collection", jsonObject5, "(api_id in [100400,100402,100500,100502])", "AUDIO_Collection", (AnonymousClass5) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.5
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel5", new RuleHardCodeModel("BASE_STATION_Collection", jsonObject6, "(api_id in [100900,100901,100902,100903,100904,100905,100906,100907,100908,100909,100910,100911,100912]) || ((api_id in [100913]) && (extra_parameter_events in [1040]))", "BASE_STATION_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.6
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_events")));
                }
            })), TuplesKt.to("strategyModel6", new RuleHardCodeModel("BLUETOOTH_ADDRESS_Collection", jsonObject7, "(api_id in [100014,100015])", "BLUETOOTH_ADDRESS_Collection", (AnonymousClass7) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.7
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel7", new RuleHardCodeModel("BLUETOOTH_DEVICES_Collection", jsonObject8, "(api_id in [100017,100018])", "BLUETOOTH_DEVICES_Collection", (AnonymousClass8) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.8
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel8", new RuleHardCodeModel("BROWSE_HISTORY_Collection", jsonObject9, "(api_id in [240016,240004]) && (extra_parameter_authority in [\"browser\",\"com.android.chrome.browser\"])", "BROWSE_HISTORY_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.9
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_authority")));
                }
            })), TuplesKt.to("strategyModel9", new RuleHardCodeModel("BSSID_Collection", jsonObject10, "(api_id == 101100)", "BSSID_Collection", (AnonymousClass10) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.10
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel10", new RuleHardCodeModel("CALENDAR_Collection", jsonObject11, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"com.android.calendar\"])", "CALENDAR_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.11
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf5;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_authority")));
                }
            })), TuplesKt.to("strategyModel11", new RuleHardCodeModel("CALL_LOG_Collection", jsonObject12, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"call_log\"])", "CALL_LOG_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.12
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_authority")));
                }
            })), TuplesKt.to("strategyModel12", new RuleHardCodeModel("CONTACT_Collection", jsonObject13, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"com.android.contacts\"])", "CONTACT_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.13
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_authority")));
                }
            })), TuplesKt.to("strategyModel13", new RuleHardCodeModel("ICCID_Collection", jsonObject14, "(api_id in [101400,101500])", "ICCID_Collection", (AnonymousClass14) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.14
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel14", new RuleHardCodeModel("IMEI_Collection", jsonObject15, "(api_id in [101601,102015,101600])", "IMEI_Collection", (AnonymousClass15) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.15
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel15", new RuleHardCodeModel("IMSI_Collection", jsonObject16, "(api_id == 101900)", "IMSI_Collection", (AnonymousClass16) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.16
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel16", new RuleHardCodeModel("IP_Collection", jsonObject17, "(api_id == 100016)", "IP_Collection", (AnonymousClass17) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.17
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel17", new RuleHardCodeModel("LONGITIUDE_AND_LATITUDE_Collection", jsonObject18, "(api_id in [100000,100001,100002,100003,100004,100012,100005,100011,100007,100009,100006,100010])", "LONGITIUDE_AND_LATITUDE_Collection", (AnonymousClass18) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.18
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel18", new RuleHardCodeModel("MAC_Collection", jsonObject19, "(api_id in [101700,101701])", "MAC_Collection", (AnonymousClass19) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.19
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel19", new RuleHardCodeModel("MEID_Collection", jsonObject20, "(api_id in [101602,102017,101600])", "MEID_Collection", (AnonymousClass20) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.20
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel20", new RuleHardCodeModel("OAID_Collection", jsonObject21, "(api_id in [101603,9000001,9000002]) || ((api_id == 101401) && (extra_parameter_class_name in [\"com.asus.msa.SupplementaryDID.SupplementaryDIDService\",\"com.coolpad.deviceidsupport.DeviceIdService\",\"com.heytap.openid.IdentifyService\",\"com.mdid.msa.service.MsaIdService\",\"com.samsung.android.deviceidservice.DeviceIdService\"])) || ((api_id == 240004) && (extra_parameter_authority in [\"cn.nubia.identity\",\"com.meizu.flyme.openidsdk\",\"com.vivo.vms.IdProvider\"])) || ((api_id == 240008) && (extra_parameter_authority in [\"cn.nubia.identity\",\"com.meizu.flyme.openidsdk\",\"com.vivo.vms.IdProvider\"])) || ((api_id == 240016) && (extra_parameter_authority in [\"com.meizu.flyme.openidsdk\",\"com.vivo.vms.IdProvider\",\"cn.nubia.identity\"])) || ((api_id == 102027) && (extra_parameter_key == \"pps_oaid\")) || ((api_id == 101401) && (extra_parameter_action in [\"com.uodis.opendevice.OPENIDS_SERVICE\",\"com.hihonor.id.HnOaIdService\"]))", "OAID_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.21
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r6) {
                    /*
                        r5 = this;
                        X.027W r6 = (X.C027W) r6
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r2 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "extra_parameter_class_name"
                        java.lang.Object r0 = r6.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        java.lang.String r4 = "extra_parameter_authority"
                        r3 = 0
                        if (r0 != 0) goto L73
                        java.util.List<java.lang.String> r1 = r3
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.Object r0 = r6.getValue(r4)
                        boolean r0 = r1.contains(r0)
                        if (r0 != 0) goto L73
                        java.util.List<java.lang.String> r1 = r3
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.Object r0 = r6.getValue(r4)
                        boolean r0 = r1.contains(r0)
                        if (r0 != 0) goto L73
                        java.util.List<java.lang.String> r1 = r4
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.Object r0 = r6.getValue(r4)
                        boolean r0 = r1.contains(r0)
                        if (r0 != 0) goto L73
                        java.lang.String r0 = "extra_parameter_key"
                        java.lang.Object r1 = r6.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L57
                        if (r1 != 0) goto L59
                    L57:
                        java.lang.String r1 = ""
                    L59:
                        java.lang.String r0 = "pps_oaid"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 != 0) goto L73
                        java.util.List<java.lang.String> r1 = r5
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "extra_parameter_action"
                        java.lang.Object r0 = r6.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L74
                    L73:
                        r3 = 1
                    L74:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.AnonymousClass21.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("strategyModel21", new RuleHardCodeModel("OTHER_ACCOUNTS_Collection", jsonObject22, "(api_id in [102500,102501,102502,102503,102504])", "OTHER_ACCOUNTS_Collection", (AnonymousClass22) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.22
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel22", new RuleHardCodeModel("PHONE_NUMBER_Collection", jsonObject23, "(api_id in [102000,102001,102012])", "PHONE_NUMBER_Collection", (AnonymousClass23) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.23
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel23", new RuleHardCodeModel("PRIMARY_CLIP_READ_Collection", jsonObject24, "(api_id in [101804,101803])", "PRIMARY_CLIP_READ_Collection", (AnonymousClass24) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.24
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel24", new RuleHardCodeModel("PRIMARY_CLIP_WRITE_Collection", jsonObject25, "(api_id in [101800,101807,101808])", "PRIMARY_CLIP_WRITE_Collection", (AnonymousClass25) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.25
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel25", new RuleHardCodeModel("REQUEST_PERMISSION_Collection", jsonObject26, "(api_id in [102600,102601])", "REQUEST_PERMISSION_Collection", (AnonymousClass26) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.26
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel26", new RuleHardCodeModel("SCREEN_RECORD_Collection", jsonObject27, "(api_id in [102100,102101,102104,102105])", "SCREEN_RECORD_Collection", (AnonymousClass27) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.27
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel27", new RuleHardCodeModel("SENSOR_Collection", jsonObject28, "(api_id in [100700,100702,100703])", "SENSOR_Collection", (AnonymousClass28) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.28
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel28", new RuleHardCodeModel("SMS_Collection", jsonObject29, "(api_id in [240016,240004]) && (extra_parameter_authority in [\"sms\",\"mms\"])", "SMS_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.29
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_authority")));
                }
            })), TuplesKt.to("strategyModel29", new RuleHardCodeModel("SN_Collection", jsonObject30, "(api_id in [101200,102002])", "SN_Collection", (AnonymousClass30) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.30
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel30", new RuleHardCodeModel("SSID_Collection", jsonObject31, "(api_id == 101000)", "SSID_Collection", (AnonymousClass31) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.31
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel31", new RuleHardCodeModel("TAC_Collection", jsonObject32, "(api_id == 102016)", "TAC_Collection", (AnonymousClass32) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.32
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel32", new RuleHardCodeModel("VIDEO_Collection", jsonObject33, "(api_id in [100100,100206,100500,100502,100200])", "VIDEO_Collection", (AnonymousClass33) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.33
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel33", new RuleHardCodeModel("WIFI_APLIST_Collection", jsonObject34, "(api_id in [101001,102300,102301,102302])", "WIFI_APLIST_Collection", (AnonymousClass34) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategyMap$2.34
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })));
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.ApiControlFuse$policies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"fuse\"}", JsonObject.class);
            Intrinsics.checkNotNull(jsonObject);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("ruleModel0", new RuleHardCodeModel("DisablePasteboardAutoRead_WhiteListControl", jsonObject, "(enable_auto_read_clip_board == false)", "DisablePasteboardAutoRead_WhiteListControl", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$policies$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    boolean zBooleanValue;
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("enable_auto_read_clip_board");
                    if ((value instanceof Boolean) && (bool = (Boolean) value) != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    return Boolean.valueOf(!zBooleanValue);
                }
            })), TuplesKt.to("ruleModel1", new RuleHardCodeModel("AnySceneBlankList_BlackListControl", jsonObject, "(lowcase(\"a\") == \"a\")", "AnySceneBlankList_BlackListControl", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$policies$2.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Func func = it.getFunc("lowcase");
                    Object objExecute = null;
                    if (func != null) {
                        objExecute = func.execute(CollectionsKt__CollectionsJVMKt.listOf("a"));
                    }
                    if (!(objExecute instanceof String) || objExecute == null) {
                        objExecute = "";
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(objExecute, "a"));
                }
            })), TuplesKt.to("ruleModel2", new RuleHardCodeModel("Background_WhiteListControl", jsonObject, "(enter_background_duration >= 30000) && (cold_launch_duration >= 30000)", "Background_WhiteListControl", (AnonymousClass3) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$policies$2.3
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlFuse$policies$2.AnonymousClass3.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel3", new RuleHardCodeModel("BasicMode_WhiteListControl", jsonObject, "(is_basic_mode == true)", "BasicMode_WhiteListControl", (AnonymousClass4) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$policies$2.4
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
            })), TuplesKt.to("ruleModel4", new RuleHardCodeModel("BeforePrivacyPopup_CompletelyProhibited", jsonObject, "(has_agreed_privacy == false)", "BeforePrivacyPopup_CompletelyProhibited", (AnonymousClass5) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$policies$2.5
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
            })), TuplesKt.to("ruleModel5", new RuleHardCodeModel("AnyScene_BlackListControl", jsonObject, "(lowcase(\"a\") == \"a\")", "AnyScene_BlackListControl", (AnonymousClass6) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$policies$2.6
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Func func = it.getFunc("lowcase");
                    Object objExecute = null;
                    if (func != null) {
                        objExecute = func.execute(CollectionsKt__CollectionsJVMKt.listOf("a"));
                    }
                    if (!(objExecute instanceof String) || objExecute == null) {
                        objExecute = "";
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(objExecute, "a"));
                }
            })), TuplesKt.to("ruleModel6", new RuleHardCodeModel("BasicMode_CompletelyProhibited", jsonObject, "(is_basic_mode == true)", "BasicMode_CompletelyProhibited", (AnonymousClass7) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$policies$2.7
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
            })), TuplesKt.to("ruleModel7", new RuleHardCodeModel("TeenMode_CompletelyProhibited", jsonObject, "(is_teen_mode == true)", "TeenMode_CompletelyProhibited", (AnonymousClass8) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$policies$2.8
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
            })), TuplesKt.to("ruleModel8", new RuleHardCodeModel("Background_CompletelyProhibited", jsonObject, "(enter_background_duration >= 30000) && (cold_launch_duration >= 30000)", "Background_CompletelyProhibited", (AnonymousClass9) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$policies$2.9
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlFuse$policies$2.AnonymousClass9.invoke(java.lang.Object):java.lang.Object");
                }
            })));
        }
    });
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((ApiControlFuse$strategies$2) new Function0<LinkedHashMap<String, ArrayList<String>>>() { // from class: com.bytedance.hardcode.ApiControlFuse$strategies$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, ArrayList<String>> invoke() {
            LinkedHashMap<String, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put("OTHER_ACCOUNTS_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("ALBUM_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("APP_LIST_RUNTIME_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("MAC_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel1", "ruleModel6", "ruleModel4"));
            linkedHashMap.put("ICCID_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel4"));
            linkedHashMap.put("MEID_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel4"));
            linkedHashMap.put("IMEI_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel4"));
            linkedHashMap.put("IP_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel4"));
            linkedHashMap.put("SENSOR_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("OAID_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("SMS_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("BSSID_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5", "ruleModel6", "ruleModel4", "ruleModel7"));
            linkedHashMap.put("REQUEST_PERMISSION_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel2", "ruleModel6", "ruleModel4"));
            linkedHashMap.put("BLUETOOTH_DEVICES_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("WIFI_APLIST_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel4"));
            linkedHashMap.put("SCREEN_RECORD_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("PRIMARY_CLIP_READ_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel2", "ruleModel3", "ruleModel4", "ruleModel0"));
            linkedHashMap.put("AUDIO_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel4"));
            linkedHashMap.put("IMSI_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel4"));
            linkedHashMap.put("PHONE_NUMBER_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel8", "ruleModel6", "ruleModel4", "ruleModel7"));
            linkedHashMap.put("CALENDAR_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel2", "ruleModel4"));
            linkedHashMap.put("APP_LIST_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel2", "ruleModel6", "ruleModel4", "ruleModel7"));
            linkedHashMap.put("SSID_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5", "ruleModel6", "ruleModel4", "ruleModel7"));
            linkedHashMap.put("VIDEO_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel4"));
            linkedHashMap.put("BASE_STATION_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel2", "ruleModel4"));
            linkedHashMap.put("CONTACT_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel2", "ruleModel4"));
            linkedHashMap.put("TAC_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("CALL_LOG_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("BROWSE_HISTORY_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("ANDROID_ID_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel2", "ruleModel4"));
            linkedHashMap.put("PRIMARY_CLIP_WRITE_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel2", "ruleModel4"));
            linkedHashMap.put("LONGITIUDE_AND_LATITUDE_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel2", "ruleModel6", "ruleModel4"));
            linkedHashMap.put("BLUETOOTH_ADDRESS_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel4"));
            linkedHashMap.put("SN_Collection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel4"));
            return linkedHashMap;
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy((ApiControlFuse$constPool$2) new Function0<LinkedHashMap<String, Object>>() { // from class: com.bytedance.hardcode.ApiControlFuse$constPool$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, Object> invoke() {
            return new LinkedHashMap<>();
        }
    });
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy((ApiControlFuse$fastSelectIds$2) new Function0<LinkedHashMap<Integer, ArrayList<String>>>() { // from class: com.bytedance.hardcode.ApiControlFuse$fastSelectIds$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<Integer, ArrayList<String>> invoke() {
            LinkedHashMap<Integer, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put(100000, CollectionsKt__CollectionsKt.arrayListOf("strategyModel17"));
            linkedHashMap.put(100001, CollectionsKt__CollectionsKt.arrayListOf("strategyModel17"));
            linkedHashMap.put(100002, CollectionsKt__CollectionsKt.arrayListOf("strategyModel17"));
            linkedHashMap.put(100003, CollectionsKt__CollectionsKt.arrayListOf("strategyModel17"));
            linkedHashMap.put(100004, CollectionsKt__CollectionsKt.arrayListOf("strategyModel17"));
            linkedHashMap.put(100005, CollectionsKt__CollectionsKt.arrayListOf("strategyModel17"));
            linkedHashMap.put(100006, CollectionsKt__CollectionsKt.arrayListOf("strategyModel17"));
            linkedHashMap.put(100007, CollectionsKt__CollectionsKt.arrayListOf("strategyModel17"));
            linkedHashMap.put(100009, CollectionsKt__CollectionsKt.arrayListOf("strategyModel17"));
            linkedHashMap.put(100010, CollectionsKt__CollectionsKt.arrayListOf("strategyModel17"));
            linkedHashMap.put(100011, CollectionsKt__CollectionsKt.arrayListOf("strategyModel17"));
            linkedHashMap.put(100012, CollectionsKt__CollectionsKt.arrayListOf("strategyModel17"));
            linkedHashMap.put(100014, CollectionsKt__CollectionsKt.arrayListOf("strategyModel6"));
            linkedHashMap.put(100015, CollectionsKt__CollectionsKt.arrayListOf("strategyModel6"));
            linkedHashMap.put(100016, CollectionsKt__CollectionsKt.arrayListOf("strategyModel16"));
            linkedHashMap.put(100017, CollectionsKt__CollectionsKt.arrayListOf("strategyModel7"));
            linkedHashMap.put(100018, CollectionsKt__CollectionsKt.arrayListOf("strategyModel7"));
            linkedHashMap.put(100100, CollectionsKt__CollectionsKt.arrayListOf("strategyModel32"));
            linkedHashMap.put(100200, CollectionsKt__CollectionsKt.arrayListOf("strategyModel32"));
            linkedHashMap.put(100206, CollectionsKt__CollectionsKt.arrayListOf("strategyModel32"));
            linkedHashMap.put(100400, CollectionsKt__CollectionsKt.arrayListOf("strategyModel4"));
            linkedHashMap.put(100402, CollectionsKt__CollectionsKt.arrayListOf("strategyModel4"));
            linkedHashMap.put(100500, CollectionsKt__CollectionsKt.arrayListOf("strategyModel4", "strategyModel32"));
            linkedHashMap.put(100502, CollectionsKt__CollectionsKt.arrayListOf("strategyModel4", "strategyModel32"));
            linkedHashMap.put(100700, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27"));
            linkedHashMap.put(100702, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27"));
            linkedHashMap.put(100703, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27"));
            linkedHashMap.put(100900, CollectionsKt__CollectionsKt.arrayListOf("strategyModel5"));
            linkedHashMap.put(100901, CollectionsKt__CollectionsKt.arrayListOf("strategyModel5"));
            linkedHashMap.put(100902, CollectionsKt__CollectionsKt.arrayListOf("strategyModel5"));
            linkedHashMap.put(100903, CollectionsKt__CollectionsKt.arrayListOf("strategyModel5"));
            linkedHashMap.put(100904, CollectionsKt__CollectionsKt.arrayListOf("strategyModel5"));
            linkedHashMap.put(100905, CollectionsKt__CollectionsKt.arrayListOf("strategyModel5"));
            linkedHashMap.put(100906, CollectionsKt__CollectionsKt.arrayListOf("strategyModel5"));
            linkedHashMap.put(100907, CollectionsKt__CollectionsKt.arrayListOf("strategyModel5"));
            linkedHashMap.put(100908, CollectionsKt__CollectionsKt.arrayListOf("strategyModel5"));
            linkedHashMap.put(100909, CollectionsKt__CollectionsKt.arrayListOf("strategyModel5"));
            linkedHashMap.put(100910, CollectionsKt__CollectionsKt.arrayListOf("strategyModel5"));
            linkedHashMap.put(100911, CollectionsKt__CollectionsKt.arrayListOf("strategyModel5"));
            linkedHashMap.put(100912, CollectionsKt__CollectionsKt.arrayListOf("strategyModel5"));
            linkedHashMap.put(100913, CollectionsKt__CollectionsKt.arrayListOf("strategyModel5"));
            linkedHashMap.put(101000, CollectionsKt__CollectionsKt.arrayListOf("strategyModel30"));
            linkedHashMap.put(101001, CollectionsKt__CollectionsKt.arrayListOf("strategyModel33"));
            linkedHashMap.put(101100, CollectionsKt__CollectionsKt.arrayListOf("strategyModel9"));
            linkedHashMap.put(101200, CollectionsKt__CollectionsKt.arrayListOf("strategyModel29"));
            linkedHashMap.put(101300, CollectionsKt__CollectionsKt.arrayListOf("strategyModel3"));
            linkedHashMap.put(101301, CollectionsKt__CollectionsKt.arrayListOf("strategyModel3"));
            linkedHashMap.put(101302, CollectionsKt__CollectionsKt.arrayListOf("strategyModel3"));
            linkedHashMap.put(101304, CollectionsKt__CollectionsKt.arrayListOf("strategyModel2"));
            linkedHashMap.put(101305, CollectionsKt__CollectionsKt.arrayListOf("strategyModel2"));
            linkedHashMap.put(101306, CollectionsKt__CollectionsKt.arrayListOf("strategyModel3"));
            linkedHashMap.put(101307, CollectionsKt__CollectionsKt.arrayListOf("strategyModel3"));
            linkedHashMap.put(101308, CollectionsKt__CollectionsKt.arrayListOf("strategyModel2"));
            linkedHashMap.put(101309, CollectionsKt__CollectionsKt.arrayListOf("strategyModel2"));
            linkedHashMap.put(101310, CollectionsKt__CollectionsKt.arrayListOf("strategyModel2"));
            linkedHashMap.put(101400, CollectionsKt__CollectionsKt.arrayListOf("strategyModel13"));
            linkedHashMap.put(101401, CollectionsKt__CollectionsKt.arrayListOf("strategyModel20"));
            linkedHashMap.put(101500, CollectionsKt__CollectionsKt.arrayListOf("strategyModel13"));
            linkedHashMap.put(101600, CollectionsKt__CollectionsKt.arrayListOf("strategyModel14", "strategyModel19"));
            linkedHashMap.put(101601, CollectionsKt__CollectionsKt.arrayListOf("strategyModel14"));
            linkedHashMap.put(101602, CollectionsKt__CollectionsKt.arrayListOf("strategyModel19"));
            linkedHashMap.put(101603, CollectionsKt__CollectionsKt.arrayListOf("strategyModel20"));
            linkedHashMap.put(101700, CollectionsKt__CollectionsKt.arrayListOf("strategyModel18"));
            linkedHashMap.put(101701, CollectionsKt__CollectionsKt.arrayListOf("strategyModel18"));
            linkedHashMap.put(101800, CollectionsKt__CollectionsKt.arrayListOf("strategyModel24"));
            linkedHashMap.put(101803, CollectionsKt__CollectionsKt.arrayListOf("strategyModel23"));
            linkedHashMap.put(101804, CollectionsKt__CollectionsKt.arrayListOf("strategyModel23"));
            linkedHashMap.put(101807, CollectionsKt__CollectionsKt.arrayListOf("strategyModel24"));
            linkedHashMap.put(101808, CollectionsKt__CollectionsKt.arrayListOf("strategyModel24"));
            linkedHashMap.put(101900, CollectionsKt__CollectionsKt.arrayListOf("strategyModel15"));
            linkedHashMap.put(102000, CollectionsKt__CollectionsKt.arrayListOf("strategyModel22"));
            linkedHashMap.put(102001, CollectionsKt__CollectionsKt.arrayListOf("strategyModel22"));
            linkedHashMap.put(102002, CollectionsKt__CollectionsKt.arrayListOf("strategyModel29"));
            linkedHashMap.put(102003, CollectionsKt__CollectionsKt.arrayListOf("strategyModel1"));
            linkedHashMap.put(102004, CollectionsKt__CollectionsKt.arrayListOf("strategyModel1"));
            linkedHashMap.put(102012, CollectionsKt__CollectionsKt.arrayListOf("strategyModel22"));
            linkedHashMap.put(102015, CollectionsKt__CollectionsKt.arrayListOf("strategyModel14"));
            linkedHashMap.put(102016, CollectionsKt__CollectionsKt.arrayListOf("strategyModel31"));
            linkedHashMap.put(102017, CollectionsKt__CollectionsKt.arrayListOf("strategyModel19"));
            linkedHashMap.put(102027, CollectionsKt__CollectionsKt.arrayListOf("strategyModel20"));
            linkedHashMap.put(102100, CollectionsKt__CollectionsKt.arrayListOf("strategyModel26"));
            linkedHashMap.put(102101, CollectionsKt__CollectionsKt.arrayListOf("strategyModel26"));
            linkedHashMap.put(102104, CollectionsKt__CollectionsKt.arrayListOf("strategyModel26"));
            linkedHashMap.put(102105, CollectionsKt__CollectionsKt.arrayListOf("strategyModel26"));
            linkedHashMap.put(102300, CollectionsKt__CollectionsKt.arrayListOf("strategyModel33"));
            linkedHashMap.put(102301, CollectionsKt__CollectionsKt.arrayListOf("strategyModel33"));
            linkedHashMap.put(102302, CollectionsKt__CollectionsKt.arrayListOf("strategyModel33"));
            linkedHashMap.put(102500, CollectionsKt__CollectionsKt.arrayListOf("strategyModel21"));
            linkedHashMap.put(102501, CollectionsKt__CollectionsKt.arrayListOf("strategyModel21"));
            linkedHashMap.put(102502, CollectionsKt__CollectionsKt.arrayListOf("strategyModel21"));
            linkedHashMap.put(102503, CollectionsKt__CollectionsKt.arrayListOf("strategyModel21"));
            linkedHashMap.put(102504, CollectionsKt__CollectionsKt.arrayListOf("strategyModel21"));
            linkedHashMap.put(102600, CollectionsKt__CollectionsKt.arrayListOf("strategyModel25"));
            linkedHashMap.put(102601, CollectionsKt__CollectionsKt.arrayListOf("strategyModel25"));
            linkedHashMap.put(102900, CollectionsKt__CollectionsKt.arrayListOf("strategyModel2"));
            linkedHashMap.put(240004, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0", "strategyModel8", "strategyModel10", "strategyModel11", "strategyModel12", "strategyModel20", "strategyModel28"));
            linkedHashMap.put(240008, CollectionsKt__CollectionsKt.arrayListOf("strategyModel20"));
            linkedHashMap.put(240015, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0"));
            linkedHashMap.put(240016, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0", "strategyModel8", "strategyModel10", "strategyModel11", "strategyModel12", "strategyModel20", "strategyModel28"));
            linkedHashMap.put(9000001, CollectionsKt__CollectionsKt.arrayListOf("strategyModel20"));
            linkedHashMap.put(9000002, CollectionsKt__CollectionsKt.arrayListOf("strategyModel20"));
            return linkedHashMap;
        }
    });
    public final JsonObject LJI = (JsonObject) GsonProtectorUtils.fromJson(new Gson(), "{\"BSSID_Collection\":{\"AnyScene_BlackListControl\":{\"include\":{\"cert_token\":[\"bpea-auto_create_com_weibo_ssosdk_MfpBuilder_getWifiBssid_android_net_wifi_WifiInfo_getBSSID\"]}}},\"MAC_Collection\":{\"AnySceneBlankList_BlackListControl\":{\"include\":{\"cert_token\":[\"bpea-auto_create_com_tencent_open_b_c_a_android_net_wifi_WifiInfo_getMacAddress\",\"bpea-auto_create_com_weibo_ssosdk_MfpBuilder_getMacAddr_java_net_NetworkInterface_getHardwareAddress\"]}}},\"REQUEST_PERMISSION_Collection\":{\"Background_WhiteListControl\":{\"exclude\":{\"cert_token\":[]}}},\"ANDROID_ID_Collection\":{\"Background_WhiteListControl\":{\"exclude\":{\"cert_token\":[]}}},\"CONTACT_Collection\":{\"Background_WhiteListControl\":{\"exclude\":{\"cert_token\":[]}}},\"CALENDAR_Collection\":{\"Background_WhiteListControl\":{\"exclude\":{\"cert_token\":[]}}},\"APP_LIST_Collection\":{\"Background_WhiteListControl\":{\"exclude\":{\"cert_token\":[]}}},\"SSID_Collection\":{\"AnyScene_BlackListControl\":{\"include\":{\"cert_token\":[\"bpea-auto_create_com_weibo_ssosdk_MfpBuilder_getSsid_android_net_wifi_WifiInfo_getSSID\"]}}},\"BASE_STATION_Collection\":{\"Background_WhiteListControl\":{\"exclude\":{\"cert_token\":[]}}},\"PRIMARY_CLIP_WRITE_Collection\":{\"Background_WhiteListControl\":{\"exclude\":{\"cert_token\":[\"bpea-ug_share_backupflow_clipboard\",\"bpea-im_text_message_long_click_copy\",\"bpea-profile_copy_name\"]}}},\"LONGITIUDE_AND_LATITUDE_Collection\":{\"Background_WhiteListControl\":{\"exclude\":{\"cert_token\":[]}}},\"PRIMARY_CLIP_READ_Collection\":{\"DisablePasteboardAutoRead_WhiteListControl\":{\"exclude\":{\"cert_token\":[\"\",\"bpea-live_comment_paste\",\"bpea-cjpay_android_edit_text_clipboard\",\"bpea-vs_replay_emoji_paste\",\"bpea-vs_video_emoji_paste\"]}},\"Background_WhiteListControl\":{\"exclude\":{\"cert_token\":[]}}}}", JsonObject.class);
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new Function0<ArrayList<RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ALBUM_Collection\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ANDROID_ID_Collection\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"APP_LIST_Collection\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"APP_LIST_RUNTIME_Collection\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"AUDIO_Collection\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"BASE_STATION_Collection\"}", JsonObject.class);
            JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"BLUETOOTH_ADDRESS_Collection\"}", JsonObject.class);
            JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"BLUETOOTH_DEVICES_Collection\"}", JsonObject.class);
            JsonObject jsonObject9 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"BROWSE_HISTORY_Collection\"}", JsonObject.class);
            JsonObject jsonObject10 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"BSSID_Collection\"}", JsonObject.class);
            JsonObject jsonObject11 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"CALENDAR_Collection\"}", JsonObject.class);
            JsonObject jsonObject12 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"CALL_LOG_Collection\"}", JsonObject.class);
            JsonObject jsonObject13 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"CONTACT_Collection\"}", JsonObject.class);
            JsonObject jsonObject14 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ICCID_Collection\"}", JsonObject.class);
            JsonObject jsonObject15 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"IMEI_Collection\"}", JsonObject.class);
            JsonObject jsonObject16 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"IMSI_Collection\"}", JsonObject.class);
            JsonObject jsonObject17 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"IP_Collection\"}", JsonObject.class);
            JsonObject jsonObject18 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"LONGITIUDE_AND_LATITUDE_Collection\"}", JsonObject.class);
            JsonObject jsonObject19 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"MAC_Collection\"}", JsonObject.class);
            JsonObject jsonObject20 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"MEID_Collection\"}", JsonObject.class);
            JsonObject jsonObject21 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"OAID_Collection\"}", JsonObject.class);
            JsonObject jsonObject22 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"OTHER_ACCOUNTS_Collection\"}", JsonObject.class);
            JsonObject jsonObject23 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"PHONE_NUMBER_Collection\"}", JsonObject.class);
            JsonObject jsonObject24 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"PRIMARY_CLIP_READ_Collection\"}", JsonObject.class);
            JsonObject jsonObject25 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"PRIMARY_CLIP_WRITE_Collection\"}", JsonObject.class);
            JsonObject jsonObject26 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"REQUEST_PERMISSION_Collection\"}", JsonObject.class);
            JsonObject jsonObject27 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"SCREEN_RECORD_Collection\"}", JsonObject.class);
            JsonObject jsonObject28 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"SENSOR_Collection\"}", JsonObject.class);
            JsonObject jsonObject29 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"SMS_Collection\"}", JsonObject.class);
            JsonObject jsonObject30 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"SN_Collection\"}", JsonObject.class);
            JsonObject jsonObject31 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"SSID_Collection\"}", JsonObject.class);
            JsonObject jsonObject32 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"TAC_Collection\"}", JsonObject.class);
            JsonObject jsonObject33 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"VIDEO_Collection\"}", JsonObject.class);
            JsonObject jsonObject34 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"WIFI_APLIST_Collection\"}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{240004, 240016});
            final List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf("media");
            final List listListOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102003, 102004});
            final List listListOf4 = CollectionsKt__CollectionsJVMKt.listOf("android_id");
            final List listListOf5 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101304, 101308, 101309, 101310, 101305});
            final List listListOf6 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101300, 101301, 101302, 101306, 101307});
            final List listListOf7 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100400, 100402, 100500, 100502});
            final List listListOf8 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100900, 100901, 100902, 100903, 100904, 100905, 100906, 100907, 100908, 100909, 100910, 100911, 100912});
            final List listListOf9 = CollectionsKt__CollectionsJVMKt.listOf(100913);
            final List listListOf10 = CollectionsKt__CollectionsJVMKt.listOf(1040);
            final List listListOf11 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100014, 100015});
            final List listListOf12 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100017, 100018});
            final List listListOf13 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{240016, 240004});
            final List listListOf14 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"browser", "com.android.chrome.browser"});
            final List listListOf15 = CollectionsKt__CollectionsJVMKt.listOf("com.android.calendar");
            final List listListOf16 = CollectionsKt__CollectionsJVMKt.listOf("call_log");
            final List listListOf17 = CollectionsKt__CollectionsJVMKt.listOf("com.android.contacts");
            final List listListOf18 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101400, 101500});
            final List listListOf19 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101601, 102015, 101600});
            final List listListOf20 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100000, 100001, 100002, 100003, 100004, 100012, 100005, 100011, 100007, 100009, 100006, 100010});
            final List listListOf21 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101700, 101701});
            final List listListOf22 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101602, 102017, 101600});
            final List listListOf23 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101603, 9000001, 9000002});
            final List listListOf24 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.asus.msa.SupplementaryDID.SupplementaryDIDService", "com.coolpad.deviceidsupport.DeviceIdService", "com.heytap.openid.IdentifyService", "com.mdid.msa.service.MsaIdService", "com.samsung.android.deviceidservice.DeviceIdService"});
            final List listListOf25 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"cn.nubia.identity", "com.meizu.flyme.openidsdk", "com.vivo.vms.IdProvider"});
            final List listListOf26 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.meizu.flyme.openidsdk", "com.vivo.vms.IdProvider", "cn.nubia.identity"});
            final List listListOf27 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.uodis.opendevice.OPENIDS_SERVICE", "com.hihonor.id.HnOaIdService"});
            final List listListOf28 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102500, 102501, 102502, 102503, 102504});
            final List listListOf29 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102000, 102001, 102012});
            final List listListOf30 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101804, 101803});
            final List listListOf31 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101800, 101807, 101808});
            final List listListOf32 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102600, 102601});
            final List listListOf33 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102100, 102101, 102104, 102105});
            final List listListOf34 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100700, 100702, 100703});
            final List listListOf35 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"sms", "mms"});
            final List listListOf36 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101200, 102002});
            final List listListOf37 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100100, 100206, 100500, 100502, 100200});
            final List listListOf38 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101001, 102300, 102301, 102302});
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
            Intrinsics.checkNotNull(jsonObject26);
            Intrinsics.checkNotNull(jsonObject27);
            Intrinsics.checkNotNull(jsonObject28);
            Intrinsics.checkNotNull(jsonObject29);
            Intrinsics.checkNotNull(jsonObject30);
            Intrinsics.checkNotNull(jsonObject31);
            Intrinsics.checkNotNull(jsonObject32);
            Intrinsics.checkNotNull(jsonObject33);
            Intrinsics.checkNotNull(jsonObject34);
            return CollectionsKt__CollectionsKt.arrayListOf(new RuleHardCodeModel("ALBUM_Collection", jsonObject, "((api_id in [240004,240016]) && (extra_parameter_authority in [\"media\"])) || ((api_id == 240015) && (extra_parameter_authority == \"media\"))", "ALBUM_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:12:0x003e A[PHI: r1
                  0x003e: PHI (r1v5 java.lang.Long) = (r1v4 java.lang.Long), (r1v10 java.lang.Long) binds: [B:26:0x0073, B:11:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:28:0x0076  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r8) {
                    /*
                        r7 = this;
                        X.027W r8 = (X.C027W) r8
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        java.util.List<java.lang.Integer> r1 = r2
                        java.lang.String r3 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r3)
                        java.lang.String r2 = "api_id"
                        java.lang.Object r0 = r8.getValue(r2)
                        boolean r0 = r1.contains(r0)
                        java.lang.String r5 = "extra_parameter_authority"
                        r6 = 1
                        if (r0 == 0) goto L32
                        java.util.List<java.lang.String> r1 = r3
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r3)
                        java.lang.Object r0 = r8.getValue(r5)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L32
                    L2d:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
                        return r0
                    L32:
                        java.lang.Object r1 = r8.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Long
                        if (r0 == 0) goto L5e
                        java.lang.Long r1 = (java.lang.Long) r1
                        if (r1 == 0) goto L5e
                    L3e:
                        long r3 = r1.longValue()
                        r1 = 240015(0x3a98f, double:1.18583E-318)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 != 0) goto L76
                        java.lang.Object r1 = r8.getValue(r5)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L53
                        if (r1 != 0) goto L55
                    L53:
                        java.lang.String r1 = ""
                    L55:
                        java.lang.String r0 = "media"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L76
                        goto L2d
                    L5e:
                        java.lang.Object r1 = r8.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto L76
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto L76
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r1 = java.lang.Long.valueOf(r0)
                        if (r1 == 0) goto L76
                        goto L3e
                    L76:
                        r6 = 0
                        goto L2d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("ANDROID_ID_Collection", jsonObject2, "(api_id in [102003,102004]) && (extra_parameter_key in [\"android_id\"])", "ANDROID_ID_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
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
                        java.util.List<java.lang.Integer> r1 = r2
                        java.lang.String r2 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "api_id"
                        java.lang.Object r0 = r4.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L32
                        java.util.List<java.lang.String> r1 = r3
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "extra_parameter_key"
                        java.lang.Object r0 = r4.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L32
                        r0 = 1
                    L2d:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L32:
                        r0 = 0
                        goto L2d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.AnonymousClass2.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("APP_LIST_Collection", jsonObject3, "(api_id in [101304,101308,101309,101310,101305]) || ((api_id == 102900) && (extra_parameter_cmd == \"pm list packages\"))", "APP_LIST_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:25:0x0067  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0028 A[PHI: r1
                  0x0028: PHI (r1v5 java.lang.Long) = (r1v4 java.lang.Long), (r1v10 java.lang.Long) binds: [B:23:0x0064, B:7:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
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
                        java.util.List<java.lang.Integer> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r2 = "api_id"
                        java.lang.Object r0 = r7.getValue(r2)
                        boolean r0 = r1.contains(r0)
                        r5 = 1
                        if (r0 != 0) goto L4a
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Long
                        if (r0 == 0) goto L4f
                        java.lang.Long r1 = (java.lang.Long) r1
                        if (r1 == 0) goto L4f
                    L28:
                        long r3 = r1.longValue()
                        r1 = 102900(0x191f4, double:5.08394E-319)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 != 0) goto L67
                        java.lang.String r0 = "extra_parameter_cmd"
                        java.lang.Object r1 = r7.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L3f
                        if (r1 != 0) goto L41
                    L3f:
                        java.lang.String r1 = ""
                    L41:
                        java.lang.String r0 = "pm list packages"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L67
                    L4a:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
                        return r0
                    L4f:
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto L67
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto L67
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r1 = java.lang.Long.valueOf(r0)
                        if (r1 == 0) goto L67
                        goto L28
                    L67:
                        r5 = 0
                        goto L4a
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.AnonymousClass3.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("APP_LIST_RUNTIME_Collection", jsonObject4, "(api_id in [101300,101301,101302,101306,101307])", "APP_LIST_RUNTIME_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.4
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
            }), new RuleHardCodeModel("AUDIO_Collection", jsonObject5, "(api_id in [100400,100402,100500,100502])", "AUDIO_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.5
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
            }), new RuleHardCodeModel("BASE_STATION_Collection", jsonObject6, "(api_id in [100900,100901,100902,100903,100904,100905,100906,100907,100908,100909,100910,100911,100912]) || ((api_id in [100913]) && (extra_parameter_events in [1040]))", "BASE_STATION_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r6) {
                    /*
                        r5 = this;
                        X.027W r6 = (X.C027W) r6
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        java.util.List<java.lang.Integer> r1 = r2
                        java.lang.String r4 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r4)
                        java.lang.String r3 = "api_id"
                        java.lang.Object r0 = r6.getValue(r3)
                        boolean r0 = r1.contains(r0)
                        r2 = 1
                        if (r0 != 0) goto L3c
                        java.util.List<java.lang.Integer> r1 = r3
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r4)
                        java.lang.Object r0 = r6.getValue(r3)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L41
                        java.util.List<java.lang.Integer> r1 = r4
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r4)
                        java.lang.String r0 = "extra_parameter_events"
                        java.lang.Object r0 = r6.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L41
                    L3c:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
                        return r0
                    L41:
                        r2 = 0
                        goto L3c
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.AnonymousClass6.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("BLUETOOTH_ADDRESS_Collection", jsonObject7, "(api_id in [100014,100015])", "BLUETOOTH_ADDRESS_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.7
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
            }), new RuleHardCodeModel("BLUETOOTH_DEVICES_Collection", jsonObject8, "(api_id in [100017,100018])", "BLUETOOTH_DEVICES_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.8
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
            }), new RuleHardCodeModel("BROWSE_HISTORY_Collection", jsonObject9, "(api_id in [240016,240004]) && (extra_parameter_authority in [\"browser\",\"com.android.chrome.browser\"])", "BROWSE_HISTORY_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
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
                        java.util.List<java.lang.Integer> r1 = r2
                        java.lang.String r2 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "api_id"
                        java.lang.Object r0 = r4.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L32
                        java.util.List<java.lang.String> r1 = r3
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "extra_parameter_authority"
                        java.lang.Object r0 = r4.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L32
                        r0 = 1
                    L2d:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L32:
                        r0 = 0
                        goto L2d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.AnonymousClass9.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("BSSID_Collection", jsonObject10, "(api_id == 101100)", "BSSID_Collection", (AnonymousClass10) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.10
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
            }), new RuleHardCodeModel("CALENDAR_Collection", jsonObject11, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"com.android.calendar\"])", "CALENDAR_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.11
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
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
                        java.util.List<java.lang.Integer> r1 = r2
                        java.lang.String r2 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "api_id"
                        java.lang.Object r0 = r4.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L32
                        java.util.List<java.lang.String> r1 = r3
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "extra_parameter_authority"
                        java.lang.Object r0 = r4.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L32
                        r0 = 1
                    L2d:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L32:
                        r0 = 0
                        goto L2d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.AnonymousClass11.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("CALL_LOG_Collection", jsonObject12, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"call_log\"])", "CALL_LOG_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.12
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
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
                        java.util.List<java.lang.Integer> r1 = r2
                        java.lang.String r2 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "api_id"
                        java.lang.Object r0 = r4.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L32
                        java.util.List<java.lang.String> r1 = r3
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "extra_parameter_authority"
                        java.lang.Object r0 = r4.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L32
                        r0 = 1
                    L2d:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L32:
                        r0 = 0
                        goto L2d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.AnonymousClass12.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("CONTACT_Collection", jsonObject13, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"com.android.contacts\"])", "CONTACT_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.13
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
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
                        java.util.List<java.lang.Integer> r1 = r2
                        java.lang.String r2 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "api_id"
                        java.lang.Object r0 = r4.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L32
                        java.util.List<java.lang.String> r1 = r3
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "extra_parameter_authority"
                        java.lang.Object r0 = r4.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L32
                        r0 = 1
                    L2d:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L32:
                        r0 = 0
                        goto L2d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.AnonymousClass13.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("ICCID_Collection", jsonObject14, "(api_id in [101400,101500])", "ICCID_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.14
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
            }), new RuleHardCodeModel("IMEI_Collection", jsonObject15, "(api_id in [101601,102015,101600])", "IMEI_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.15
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
            }), new RuleHardCodeModel("IMSI_Collection", jsonObject16, "(api_id == 101900)", "IMSI_Collection", (AnonymousClass16) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.16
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
            }), new RuleHardCodeModel("IP_Collection", jsonObject17, "(api_id == 100016)", "IP_Collection", (AnonymousClass17) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.17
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
            }), new RuleHardCodeModel("LONGITIUDE_AND_LATITUDE_Collection", jsonObject18, "(api_id in [100000,100001,100002,100003,100004,100012,100005,100011,100007,100009,100006,100010])", "LONGITIUDE_AND_LATITUDE_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.18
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
            }), new RuleHardCodeModel("MAC_Collection", jsonObject19, "(api_id in [101700,101701])", "MAC_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.19
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf21;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("MEID_Collection", jsonObject20, "(api_id in [101602,102017,101600])", "MEID_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.20
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf22;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("OAID_Collection", jsonObject21, "(api_id in [101603,9000001,9000002]) || ((api_id == 101401) && (extra_parameter_class_name in [\"com.asus.msa.SupplementaryDID.SupplementaryDIDService\",\"com.coolpad.deviceidsupport.DeviceIdService\",\"com.heytap.openid.IdentifyService\",\"com.mdid.msa.service.MsaIdService\",\"com.samsung.android.deviceidservice.DeviceIdService\"])) || ((api_id == 240004) && (extra_parameter_authority in [\"cn.nubia.identity\",\"com.meizu.flyme.openidsdk\",\"com.vivo.vms.IdProvider\"])) || ((api_id == 240008) && (extra_parameter_authority in [\"cn.nubia.identity\",\"com.meizu.flyme.openidsdk\",\"com.vivo.vms.IdProvider\"])) || ((api_id == 240016) && (extra_parameter_authority in [\"com.meizu.flyme.openidsdk\",\"com.vivo.vms.IdProvider\",\"cn.nubia.identity\"])) || ((api_id == 102027) && (extra_parameter_key == \"pps_oaid\")) || ((api_id == 101401) && (extra_parameter_action in [\"com.uodis.opendevice.OPENIDS_SERVICE\",\"com.hihonor.id.HnOaIdService\"]))", "OAID_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.21
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:110:0x01eb  */
                /* JADX WARN: Removed duplicated region for block: B:111:0x01ee  */
                /* JADX WARN: Removed duplicated region for block: B:119:0x020a  */
                /* JADX WARN: Removed duplicated region for block: B:120:0x020d  */
                /* JADX WARN: Removed duplicated region for block: B:128:0x0229  */
                /* JADX WARN: Removed duplicated region for block: B:129:0x022c  */
                /* JADX WARN: Removed duplicated region for block: B:130:0x022f  */
                /* JADX WARN: Removed duplicated region for block: B:138:0x024b  */
                /* JADX WARN: Removed duplicated region for block: B:139:0x024e  */
                /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
                /* JADX WARN: Removed duplicated region for block: B:25:0x0083 A[PHI: r1
                  0x0083: PHI (r1v37 java.lang.Long) = (r1v35 java.lang.Long), (r1v38 java.lang.Long) binds: [B:126:0x0225, B:24:0x0081] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:30:0x0099  */
                /* JADX WARN: Removed duplicated region for block: B:42:0x00d2 A[PHI: r1
                  0x00d2: PHI (r1v30 java.lang.Long) = (r1v4 java.lang.Long), (r1v31 java.lang.Long) binds: [B:117:0x0206, B:41:0x00d0] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:47:0x00e8  */
                /* JADX WARN: Removed duplicated region for block: B:56:0x0116 A[PHI: r1
                  0x0116: PHI (r1v27 java.lang.Long) = (r1v8 java.lang.Long), (r1v28 java.lang.Long) binds: [B:108:0x01e7, B:55:0x0114] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:61:0x012c  */
                /* JADX WARN: Removed duplicated region for block: B:63:0x0143  */
                /* JADX WARN: Removed duplicated region for block: B:66:0x0149  */
                /* JADX WARN: Removed duplicated region for block: B:70:0x0155 A[PHI: r1
                  0x0155: PHI (r1v21 java.lang.Long) = (r1v12 java.lang.Long), (r1v25 java.lang.Long) binds: [B:84:0x018d, B:69:0x0153] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:86:0x0190  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0033 A[PHI: r1
                  0x0033: PHI (r1v44 java.lang.Long) = (r1v42 java.lang.Long), (r1v45 java.lang.Long) binds: [B:136:0x0247, B:7:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r13) {
                    /*
                        Method dump skipped, instructions count: 593
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.AnonymousClass21.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("OTHER_ACCOUNTS_Collection", jsonObject22, "(api_id in [102500,102501,102502,102503,102504])", "OTHER_ACCOUNTS_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.22
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf28;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("PHONE_NUMBER_Collection", jsonObject23, "(api_id in [102000,102001,102012])", "PHONE_NUMBER_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.23
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf29;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("PRIMARY_CLIP_READ_Collection", jsonObject24, "(api_id in [101804,101803])", "PRIMARY_CLIP_READ_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.24
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf30;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("PRIMARY_CLIP_WRITE_Collection", jsonObject25, "(api_id in [101800,101807,101808])", "PRIMARY_CLIP_WRITE_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.25
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf31;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("REQUEST_PERMISSION_Collection", jsonObject26, "(api_id in [102600,102601])", "REQUEST_PERMISSION_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.26
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf32;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("SCREEN_RECORD_Collection", jsonObject27, "(api_id in [102100,102101,102104,102105])", "SCREEN_RECORD_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.27
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf33;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("SENSOR_Collection", jsonObject28, "(api_id in [100700,100702,100703])", "SENSOR_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.28
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf34;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("SMS_Collection", jsonObject29, "(api_id in [240016,240004]) && (extra_parameter_authority in [\"sms\",\"mms\"])", "SMS_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.29
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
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
                        java.util.List<java.lang.Integer> r1 = r2
                        java.lang.String r2 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "api_id"
                        java.lang.Object r0 = r4.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L32
                        java.util.List<java.lang.String> r1 = r3
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "extra_parameter_authority"
                        java.lang.Object r0 = r4.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L32
                        r0 = 1
                    L2d:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L32:
                        r0 = 0
                        goto L2d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.AnonymousClass29.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("SN_Collection", jsonObject30, "(api_id in [101200,102002])", "SN_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.30
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf36;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("SSID_Collection", jsonObject31, "(api_id == 101000)", "SSID_Collection", (AnonymousClass31) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.31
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
            }), new RuleHardCodeModel("TAC_Collection", jsonObject32, "(api_id == 102016)", "TAC_Collection", (AnonymousClass32) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.32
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
            }), new RuleHardCodeModel("VIDEO_Collection", jsonObject33, "(api_id in [100100,100206,100500,100502,100200])", "VIDEO_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.33
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf37;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("WIFI_APLIST_Collection", jsonObject34, "(api_id in [101001,102300,102301,102302])", "WIFI_APLIST_Collection", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlFuse$ruleHardCodeModelList$2.34
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf38;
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
        return "db71f2cd308c0bfa41f963bcd7a19840";
    }

    @Override // X.AbstractC716202k9
    public final JsonObject LJIIJJI() {
        return this.LJI;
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
        return (ArrayList) this.LJII.getValue();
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
