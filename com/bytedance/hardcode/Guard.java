package com.bytedance.hardcode;

import X.AbstractC716202k9;
import X.C027W;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.base.interfaces.Operator;
import com.bytedance.ruler.base.models.RuleHardCodeModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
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
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Guard extends AbstractC716202k9 {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"location_cold_launch_silent\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"permission_request\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"content_contact\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"content_album\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"content_calendar\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"content_calllog\"}", JsonObject.class);
            JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"content_sms\"}", JsonObject.class);
            JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"content_browser_history\"}", JsonObject.class);
            JsonObject jsonObject9 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"content_oaid\"}", JsonObject.class);
            JsonObject jsonObject10 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"base_station_listen\"}", JsonObject.class);
            JsonObject jsonObject11 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"make_or_receive_telephony\"}", JsonObject.class);
            JsonObject jsonObject12 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"settings_oaid\"}", JsonObject.class);
            JsonObject jsonObject13 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"get_android_id\"}", JsonObject.class);
            JsonObject jsonObject14 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"cmd_exec\"}", JsonObject.class);
            JsonObject jsonObject15 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"aliyun_uuid\"}", JsonObject.class);
            JsonObject jsonObject16 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"bindservice_oaid\"}", JsonObject.class);
            JsonObject jsonObject17 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"clipboard_auto_get\"}", JsonObject.class);
            JsonObject jsonObject18 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"video\"}", JsonObject.class);
            JsonObject jsonObject19 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"audio\"}", JsonObject.class);
            JsonObject jsonObject20 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"pair\"}", JsonObject.class);
            JsonObject jsonObject21 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"device_info\"}", JsonObject.class);
            JsonObject jsonObject22 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"location\"}", JsonObject.class);
            JsonObject jsonObject23 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"frequency_for_location\"}", JsonObject.class);
            JsonObject jsonObject24 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"frequency_for_device_info\"}", JsonObject.class);
            JsonObject jsonObject25 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"frequency_for_clipboard\"}", JsonObject.class);
            JsonObject jsonObject26 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"other\"}", JsonObject.class);
            JsonObject jsonObject27 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"wifi_strict\"}", JsonObject.class);
            JsonObject jsonObject28 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"location_teen_mode\"}", JsonObject.class);
            JsonObject jsonObject29 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"motion\"}", JsonObject.class);
            JsonObject jsonObject30 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"network\"}", JsonObject.class);
            JsonObject jsonObject31 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"network_teen_mode\"}", JsonObject.class);
            JsonObject jsonObject32 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"account_privacy_alert\"}", JsonObject.class);
            JsonObject jsonObject33 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"account\"}", JsonObject.class);
            JsonObject jsonObject34 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"location_with_position\"}", JsonObject.class);
            JsonObject jsonObject35 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"wifi\"}", JsonObject.class);
            JsonObject jsonObject36 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"clipboard\"}", JsonObject.class);
            JsonObject jsonObject37 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"bookmark\"}", JsonObject.class);
            JsonObject jsonObject38 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"screen_record\"}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsJVMKt.listOf("location");
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102600, 102601});
            final List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.BLUETOOTH", "android.permission.READ_PHONE_STATE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA", "android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS", "android.permission.READ_CALL_LOG", "android.permission.READ_SMS", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{240004, 240016});
            final List listListOf3 = CollectionsKt__CollectionsJVMKt.listOf("com.android.contacts");
            final List listListOf4 = CollectionsKt__CollectionsJVMKt.listOf("media");
            final List listListOf5 = CollectionsKt__CollectionsJVMKt.listOf("com.android.calendar");
            final List listListOf6 = CollectionsKt__CollectionsJVMKt.listOf("call_log");
            final List listListOf7 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"sms", "mms"});
            final List listListOf8 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"browser", "com.android.chrome.browser"});
            final List listListOf9 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.vivo.vms.IdProvider", "com.meizu.flyme.openidsdk", "cn.nubia.identity"});
            CollectionsKt__CollectionsJVMKt.listOf(100913);
            final List listListOf10 = CollectionsKt__CollectionsJVMKt.listOf(1040);
            final List listListOf11 = CollectionsKt__CollectionsJVMKt.listOf(32);
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102004, 102003});
            final List listListOf12 = CollectionsKt__CollectionsJVMKt.listOf("pps_oaid");
            final List listListOf13 = CollectionsKt__CollectionsJVMKt.listOf("android_id");
            CollectionsKt__CollectionsJVMKt.listOf(102900);
            CollectionsKt__CollectionsJVMKt.listOf(101401);
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101801, 101803, 101804, 101809});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100100, 100206});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100400, 100500, 100502});
            final List listListOf14 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{UGCMonitor.TYPE_VIDEO, "audio"});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101600, 101601, 101602, 101500, 100014, 100015, 101700, 101701});
            CollectionsKt__CollectionsJVMKt.listOf(100012);
            final List listListOf15 = CollectionsKt__CollectionsJVMKt.listOf("device_info");
            final List listListOf16 = CollectionsKt__CollectionsJVMKt.listOf("clipboard");
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102300, 102302});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102301, 100901, 100902, 100903, 100904, 100905, 100906, 100907, 100908, 100911, 100912, 100909, 100900, 100910, 101001, 102300, 100001, 100002, 100000, 100012, 100013});
            CollectionsKt__CollectionsJVMKt.listOf(100700);
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102016, 102017, 100913, 100016});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102503, 102504});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102500, 102501, 102502, 102503, 102504});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100900, 100901, 100902, 100903, 100904, 100905, 100906, 100907, 100908, 100909, 100910, 100911, 100912, 100000, 100001, 100002, 100003, 100012, 100004});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101001, 102301});
            final List listListOf17 = CollectionsKt__CollectionsJVMKt.listOf("bookmark");
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102100, 102101, 102102, 102103, 102104, 102105});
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
            Intrinsics.checkNotNull(jsonObject35);
            Intrinsics.checkNotNull(jsonObject36);
            Intrinsics.checkNotNull(jsonObject37);
            Intrinsics.checkNotNull(jsonObject38);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("strategyModel0", new RuleHardCodeModel("地理位置静默模式", jsonObject, "(data_types isIntersect [\"location\"])", "地理位置静默模式", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.1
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel1", new RuleHardCodeModel("权限申请", jsonObject2, "(api_id in [102600,102601]) && (extra_parameter_permissions in [\"android.permission.ACCESS_COARSE_LOCATION\",\"android.permission.ACCESS_FINE_LOCATION\",\"android.permission.BLUETOOTH\",\"android.permission.READ_PHONE_STATE\",\"android.permission.RECORD_AUDIO\",\"android.permission.CAMERA\",\"android.permission.READ_CONTACTS\",\"android.permission.WRITE_CONTACTS\",\"android.permission.READ_CALL_LOG\",\"android.permission.READ_SMS\",\"android.permission.READ_EXTERNAL_STORAGE\",\"android.permission.WRITE_EXTERNAL_STORAGE\",\"android.permission.READ_CALENDAR\",\"android.permission.WRITE_CALENDAR\"])", "权限申请", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.2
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_permissions")));
                }
            })), TuplesKt.to("strategyModel2", new RuleHardCodeModel("联系人", jsonObject3, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"com.android.contacts\"])", "联系人", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf3;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_authority")));
                }
            })), TuplesKt.to("strategyModel3", new RuleHardCodeModel("图库", jsonObject4, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"media\"])", "图库", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.4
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
            })), TuplesKt.to("strategyModel4", new RuleHardCodeModel("日程", jsonObject5, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"com.android.calendar\"])", "日程", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.5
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
            })), TuplesKt.to("strategyModel5", new RuleHardCodeModel("通话记录", jsonObject6, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"call_log\"])", "通话记录", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.6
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
            })), TuplesKt.to("strategyModel6", new RuleHardCodeModel("短信", jsonObject7, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"sms\",\"mms\"])", "短信", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.7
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
            })), TuplesKt.to("strategyModel7", new RuleHardCodeModel("浏览记录", jsonObject8, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"browser\",\"com.android.chrome.browser\"])", "浏览记录", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.8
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_authority")));
                }
            })), TuplesKt.to("strategyModel8", new RuleHardCodeModel("OAID(content)", jsonObject9, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"com.vivo.vms.IdProvider\",\"com.meizu.flyme.openidsdk\",\"cn.nubia.identity\"])", "OAID(content)", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.9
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_authority")));
                }
            })), TuplesKt.to("strategyModel9", new RuleHardCodeModel("基站变更监听", jsonObject10, "(api_id in [100913]) && (extra_parameter_events in [1040])", "基站变更监听", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.10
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_events")));
                }
            })), TuplesKt.to("strategyModel10", new RuleHardCodeModel("接打电话监听", jsonObject11, "(api_id == 100913) && (extra_parameter_events in [32])", "接打电话监听", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.11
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_events")));
                }
            })), TuplesKt.to("strategyModel11", new RuleHardCodeModel("OAID(Settings)", jsonObject12, "(api_id in [102004,102003]) && (extra_parameter_key in [\"pps_oaid\"])", "OAID(Settings)", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.12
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_key")));
                }
            })), TuplesKt.to("strategyModel12", new RuleHardCodeModel("android_id", jsonObject13, "(api_id in [102004,102003]) && (extra_parameter_key in [\"android_id\"])", "android_id", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.13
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_key")));
                }
            })), TuplesKt.to("strategyModel13", new RuleHardCodeModel("命令执行管控", jsonObject14, "(api_id in [102900]) && (extra_parameter_cmd == \"pm list package\")", "命令执行管控", (AnonymousClass14) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.14
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("extra_parameter_cmd");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(value, "pm list package"));
                }
            })), TuplesKt.to("strategyModel14", new RuleHardCodeModel("aliyun uuid管控", jsonObject15, "(api_id == 101604) && (extra_parameter_key == \"aliyun_uuid\")", "aliyun uuid管控", (AnonymousClass15) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.15
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("extra_parameter_key");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(value, "aliyun_uuid"));
                }
            })), TuplesKt.to("strategyModel15", new RuleHardCodeModel("OAID(bindService)", jsonObject16, "((api_id in [101401]) && (extra_parameter_action == \"com.uodis.opendevice.OPENIDS_SERVICE\")) || ((api_id in [101401]) && (extra_parameter_class_name == \"com.heytap.openid.IdentifyService\") && (extra_parameter_package_name == \"com.heytap.openid\")) || ((api_id in [101401]) && (extra_parameter_class_name == \"com.samsung.android.deviceidservice.DeviceIdService\") && (extra_parameter_package_name == \"com.samsung.android.deviceidservice\")) || ((api_id in [101401]) && (extra_parameter_package_name == \"com.zui.deviceidservice\") && (extra_parameter_class_name == \"com.zui.deviceidservice.DeviceidService\")) || ((api_id in [101401]) && (extra_parameter_package_name == \"com.asus.msa.SupplementaryDID\") && (extra_parameter_class_name == \"com.asus.msa.SupplementaryDID.SupplementaryDIDService\")) || ((api_id in [101401]) && (extra_parameter_package_name == \"com.coolpad.deviceidsupport\") && (extra_parameter_class_name == \"com.coolpad.deviceidsupport.DeviceIdService\")) || ((api_id in [101401]) && (extra_parameter_action == \"com.bun.msa.action.bindto.service\") && (extra_parameter_package_name == \"com.mdid.msa\") && (extra_parameter_class_name == \"com.mdid.msa.service.MsaIdService\"))", "OAID(bindService)", AFLambdaS363S0000000_10.get$arr$(16))), TuplesKt.to("strategyModel16", new RuleHardCodeModel("自动读取剪切板（开关关闭）", jsonObject17, "(api_id in [101801,101803,101804,101809])", "自动读取剪切板（开关关闭）", (AnonymousClass17) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.17
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel17", new RuleHardCodeModel("相机权限", jsonObject18, "(api_id in [100100,100206])", "相机权限", (AnonymousClass18) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.18
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel18", new RuleHardCodeModel("麦克风权限", jsonObject19, "(api_id in [100400,100500,100502])", "麦克风权限", (AnonymousClass19) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.19
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel19", new RuleHardCodeModel("配对型权限", jsonObject20, "(data_types isIntersect [\"video\",\"audio\"])", "配对型权限", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.20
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf14));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel20", new RuleHardCodeModel("设备信息权限", jsonObject21, "(api_id in [101600,101601,101602,101500,100014,100015,101700,101701])", "设备信息权限", (AnonymousClass21) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.21
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel21", new RuleHardCodeModel("地理位置权限", jsonObject22, "(api_id in [100012])", "地理位置权限", (AnonymousClass22) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.22
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel22", new RuleHardCodeModel("地理位置频控", jsonObject23, "(api_id != 102301) && (data_types isIntersect [\"location\"])", "地理位置频控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.23
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("isIntersect");
                    if (operatorLIZ != null) {
                        objExecute = operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf));
                    } else {
                        objExecute = null;
                    }
                    Intrinsics.checkNotNull(objExecute, "null cannot be cast to non-null type kotlin.Boolean");
                    return objExecute;
                }
            })), TuplesKt.to("strategyModel23", new RuleHardCodeModel("设备信息频控", jsonObject24, "(data_types isIntersect [\"device_info\"])", "设备信息频控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.24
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf15));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel24", new RuleHardCodeModel("剪切板频控", jsonObject25, "(data_types isIntersect [\"clipboard\"])", "剪切板频控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.25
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf16));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel25", new RuleHardCodeModel("其他权限", jsonObject26, "(api_id in [102600,102601])", "其他权限", (AnonymousClass26) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.26
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel26", new RuleHardCodeModel("WIFI信息获取管控-严格", jsonObject27, "(api_id in [102300,102302])", "WIFI信息获取管控-严格", (AnonymousClass27) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.27
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel27", new RuleHardCodeModel("地理位置权限(青少年模式)", jsonObject28, "(api_id in [102301,100901,100902,100903,100904,100905,100906,100907,100908,100911,100912,100909,100900,100910,101001,102300,100001,100002,100000,100012,100013])", "地理位置权限(青少年模式)", (AnonymousClass28) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.28
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel28", new RuleHardCodeModel("传感器权限", jsonObject29, "(api_id in [100700])", "传感器权限", (AnonymousClass29) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.29
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel29", new RuleHardCodeModel("网络状态权限", jsonObject30, "(api_id == 100913)", "网络状态权限", (AnonymousClass30) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.30
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel30", new RuleHardCodeModel("网络状态权限(青少年模式)", jsonObject31, "(api_id in [102016,102017,100913,100016])", "网络状态权限(青少年模式)", (AnonymousClass31) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.31
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel31", new RuleHardCodeModel("账户权限(隐私弹窗前)", jsonObject32, "(api_id in [102503,102504])", "账户权限(隐私弹窗前)", (AnonymousClass32) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.32
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel32", new RuleHardCodeModel("账户权限", jsonObject33, "(api_id in [102500,102501,102502,102503,102504])", "账户权限", (AnonymousClass33) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.33
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel33", new RuleHardCodeModel("位置-使用定位信息管控（GPS、基站等定位相关API集合）", jsonObject34, "(api_id in [100900,100901,100902,100903,100904,100905,100906,100907,100908,100909,100910,100911,100912,100000,100001,100002,100003,100012,100004])", "位置-使用定位信息管控（GPS、基站等定位相关API集合）", (AnonymousClass34) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.34
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel34", new RuleHardCodeModel("WIFI信息获取管控", jsonObject35, "(api_id in [101001,102301])", "WIFI信息获取管控", (AnonymousClass35) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.35
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel35", new RuleHardCodeModel("剪切板管控", jsonObject36, "(data_types isIntersect [\"clipboard\"])", "剪切板管控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.36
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf16));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel36", new RuleHardCodeModel("浏览器历史记录管控", jsonObject37, "(data_types isIntersect [\"bookmark\"])", "浏览器历史记录管控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.37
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf17));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel37", new RuleHardCodeModel("录屏管控", jsonObject38, "(api_id in [102100,102101,102102,102103,102104,102105])", "录屏管控", (AnonymousClass38) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$strategyMap$2.38
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })));
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.Guard$policies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\"}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"setting", "personal_tab"});
            Intrinsics.checkNotNull(jsonObject);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("ruleModel0", new RuleHardCodeModel("frequency_for_location", jsonObject, "(frequency(\"location\") == true)", "frequency_for_location", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$policies$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Func func = it.getFunc("frequency");
                    Boolean bool = null;
                    if (func != null) {
                        objExecute = func.execute(CollectionsKt__CollectionsJVMKt.listOf("location"));
                    } else {
                        objExecute = null;
                    }
                    if (objExecute instanceof Boolean) {
                        bool = (Boolean) objExecute;
                    }
                    boolean z = true;
                    if (bool != null && !bool.booleanValue()) {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel1", new RuleHardCodeModel("pair_not_close", jsonObject, "(is_pair_not_close == true)", "pair_not_close", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$policies$2.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("is_pair_not_close");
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
            })), TuplesKt.to("ruleModel2", new RuleHardCodeModel("frequency_for_clipboard", jsonObject, "(frequency(\"clipboard\") == true)", "frequency_for_clipboard", (AnonymousClass3) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$policies$2.3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Func func = it.getFunc("frequency");
                    Boolean bool = null;
                    if (func != null) {
                        objExecute = func.execute(CollectionsKt__CollectionsJVMKt.listOf("clipboard"));
                    } else {
                        objExecute = null;
                    }
                    if (objExecute instanceof Boolean) {
                        bool = (Boolean) objExecute;
                    }
                    boolean z = true;
                    if (bool != null && !bool.booleanValue()) {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel3", new RuleHardCodeModel("disable_for_basic_mode", jsonObject, "(is_basic_mode == true)", "disable_for_basic_mode", (AnonymousClass4) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$policies$2.4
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
            })), TuplesKt.to("ruleModel4", new RuleHardCodeModel("冷启静默规则", jsonObject, "(cold_launch_duration <= 60000) && (silent_mode_duration >= 10000) && (current_page in [\"setting\",\"personal_tab\"])", "code_launch_silient_mode", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$policies$2.5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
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
                        if (r1 == 0) goto L91
                        java.lang.Long r2 = (java.lang.Long) r2
                    L14:
                        if (r2 == 0) goto L72
                        long r3 = r2.longValue()
                    L1a:
                        r1 = 60000(0xea60, double:2.9644E-319)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        r5 = 1
                        if (r0 > 0) goto L70
                        java.lang.String r2 = "silent_mode_duration"
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Long
                        if (r0 == 0) goto L54
                        java.lang.Long r1 = (java.lang.Long) r1
                        if (r1 == 0) goto L54
                        long r3 = r1.longValue()
                    L35:
                        r1 = 10000(0x2710, double:4.9407E-320)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 < 0) goto L70
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "current_page"
                        java.lang.Object r0 = r7.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L70
                    L4f:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
                        return r0
                    L54:
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto L70
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto L70
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        if (r0 == 0) goto L70
                        long r3 = r0.longValue()
                        goto L35
                    L70:
                        r5 = 0
                        goto L4f
                    L72:
                        java.lang.Object r1 = r7.getValue(r3)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto L8e
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto L8e
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        if (r0 == 0) goto L8e
                        long r3 = r0.longValue()
                        goto L1a
                    L8e:
                        r3 = 0
                        goto L1a
                    L91:
                        r2 = r0
                        goto L14
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Guard$policies$2.AnonymousClass5.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel5", new RuleHardCodeModel("frequency_for_device_info", jsonObject, "(frequency(\"device_info\") == true)", "frequency_for_device", (AnonymousClass6) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$policies$2.6
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Func func = it.getFunc("frequency");
                    Boolean bool = null;
                    if (func != null) {
                        objExecute = func.execute(CollectionsKt__CollectionsJVMKt.listOf("device_info"));
                    } else {
                        objExecute = null;
                    }
                    if (objExecute instanceof Boolean) {
                        bool = (Boolean) objExecute;
                    }
                    boolean z = true;
                    if (bool != null && !bool.booleanValue()) {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel6", new RuleHardCodeModel("disable_for_teen_mode", jsonObject, "(is_teen_mode == true)", "disable_for_teen_mode", (AnonymousClass7) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$policies$2.7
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
            })), TuplesKt.to("ruleModel7", new RuleHardCodeModel("disable_for_background", jsonObject, "(enter_background_duration >= 15000) && (cold_launch_duration >= 30000)", "disable_for_background", (AnonymousClass8) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$policies$2.8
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
                        java.lang.String r3 = "enter_background_duration"
                        java.lang.Object r2 = r7.getValue(r3)
                        boolean r1 = r2 instanceof java.lang.Long
                        r0 = 0
                        if (r1 == 0) goto L78
                        java.lang.Long r2 = (java.lang.Long) r2
                    L14:
                        if (r2 == 0) goto L5a
                        long r3 = r2.longValue()
                    L1a:
                        r1 = 15000(0x3a98, double:7.411E-320)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        r5 = 1
                        if (r0 < 0) goto L76
                        java.lang.String r2 = "cold_launch_duration"
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Long
                        if (r0 == 0) goto L3e
                        java.lang.Long r1 = (java.lang.Long) r1
                        if (r1 == 0) goto L3e
                        long r3 = r1.longValue()
                    L33:
                        r1 = 30000(0x7530, double:1.4822E-319)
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Guard$policies$2.AnonymousClass8.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel8", new RuleHardCodeModel("pasteboard_auto_read", jsonObject, "(enable_auto_read_clip_board == false)", "pasteboard_auto_read", (AnonymousClass9) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$policies$2.9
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
            })), TuplesKt.to("ruleModel9", new RuleHardCodeModel("disable_for_privacy_alert", jsonObject, "(has_agreed_privacy == false)", "disable_for_privacy_alert", (AnonymousClass10) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$policies$2.10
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
            })), TuplesKt.to("ruleModel10", new RuleHardCodeModel("pair_delay_close", jsonObject, "(is_pair_delay_close == true)", "pair_delay_close", (AnonymousClass11) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$policies$2.11
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("is_pair_delay_close");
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
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((Guard$strategies$2) new Function0<LinkedHashMap<String, ArrayList<String>>>() { // from class: com.bytedance.hardcode.Guard$strategies$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, ArrayList<String>> invoke() {
            LinkedHashMap<String, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put("location_with_position", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel7"));
            linkedHashMap.put(UGCMonitor.TYPE_VIDEO, CollectionsKt__CollectionsKt.arrayListOf("ruleModel7"));
            linkedHashMap.put("get_android_id", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9"));
            linkedHashMap.put("location_cold_launch_silent", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("bindservice_oaid", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9"));
            linkedHashMap.put("cmd_exec", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9"));
            linkedHashMap.put("content_calendar", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9"));
            linkedHashMap.put("content_album", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9"));
            linkedHashMap.put("base_station_listen", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9"));
            linkedHashMap.put("network", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9", "ruleModel3"));
            linkedHashMap.put("frequency_for_clipboard", CollectionsKt__CollectionsKt.arrayListOf("ruleModel2"));
            linkedHashMap.put("bookmark", CollectionsKt__CollectionsKt.arrayListOf("ruleModel7"));
            linkedHashMap.put("settings_oaid", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9"));
            linkedHashMap.put("account_privacy_alert", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9"));
            linkedHashMap.put("clipboard", CollectionsKt__CollectionsKt.arrayListOf("ruleModel7"));
            linkedHashMap.put("device_info", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6"));
            linkedHashMap.put("other", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9", "ruleModel7"));
            linkedHashMap.put("content_browser_history", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9"));
            linkedHashMap.put("location", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9", "ruleModel3"));
            linkedHashMap.put("wifi_strict", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel7"));
            linkedHashMap.put("location_teen_mode", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6"));
            linkedHashMap.put("network_teen_mode", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6"));
            linkedHashMap.put("content_oaid", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9"));
            linkedHashMap.put("content_calllog", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9"));
            linkedHashMap.put("account", CollectionsKt__CollectionsKt.arrayListOf("ruleModel3", "ruleModel6", "ruleModel7"));
            linkedHashMap.put("frequency_for_device_info", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5"));
            linkedHashMap.put("make_or_receive_telephony", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9"));
            linkedHashMap.put("aliyun_uuid", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9"));
            linkedHashMap.put("content_sms", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9"));
            linkedHashMap.put("pair", CollectionsKt__CollectionsKt.arrayListOf("ruleModel1", "ruleModel10"));
            linkedHashMap.put("clipboard_auto_get", CollectionsKt__CollectionsKt.arrayListOf("ruleModel8"));
            linkedHashMap.put("screen_record", CollectionsKt__CollectionsKt.arrayListOf("ruleModel7"));
            linkedHashMap.put("permission_request", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9"));
            linkedHashMap.put("frequency_for_location", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0"));
            linkedHashMap.put("content_contact", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9"));
            linkedHashMap.put("wifi", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6"));
            linkedHashMap.put("motion", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9", "ruleModel3"));
            linkedHashMap.put("audio", CollectionsKt__CollectionsKt.arrayListOf("ruleModel7"));
            return linkedHashMap;
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy((Guard$constPool$2) new Function0<LinkedHashMap<String, Object>>() { // from class: com.bytedance.hardcode.Guard$constPool$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, Object> invoke() {
            return new LinkedHashMap<>();
        }
    });
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy((Guard$fastSelectIds$2) new Function0<LinkedHashMap<Integer, ArrayList<String>>>() { // from class: com.bytedance.hardcode.Guard$fastSelectIds$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<Integer, ArrayList<String>> invoke() {
            LinkedHashMap<Integer, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put(-1, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0", "strategyModel19", "strategyModel22", "strategyModel23", "strategyModel24", "strategyModel35", "strategyModel36"));
            linkedHashMap.put(100000, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27", "strategyModel33"));
            linkedHashMap.put(100001, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27", "strategyModel33"));
            linkedHashMap.put(100002, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27", "strategyModel33"));
            linkedHashMap.put(100003, CollectionsKt__CollectionsKt.arrayListOf("strategyModel33"));
            linkedHashMap.put(100004, CollectionsKt__CollectionsKt.arrayListOf("strategyModel33"));
            linkedHashMap.put(100012, CollectionsKt__CollectionsKt.arrayListOf("strategyModel21", "strategyModel27", "strategyModel33"));
            linkedHashMap.put(100013, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27"));
            linkedHashMap.put(100014, CollectionsKt__CollectionsKt.arrayListOf("strategyModel20"));
            linkedHashMap.put(100015, CollectionsKt__CollectionsKt.arrayListOf("strategyModel20"));
            linkedHashMap.put(100016, CollectionsKt__CollectionsKt.arrayListOf("strategyModel30"));
            linkedHashMap.put(100100, CollectionsKt__CollectionsKt.arrayListOf("strategyModel17"));
            linkedHashMap.put(100206, CollectionsKt__CollectionsKt.arrayListOf("strategyModel17"));
            linkedHashMap.put(100400, CollectionsKt__CollectionsKt.arrayListOf("strategyModel18"));
            linkedHashMap.put(100500, CollectionsKt__CollectionsKt.arrayListOf("strategyModel18"));
            linkedHashMap.put(100502, CollectionsKt__CollectionsKt.arrayListOf("strategyModel18"));
            linkedHashMap.put(100700, CollectionsKt__CollectionsKt.arrayListOf("strategyModel28"));
            linkedHashMap.put(100900, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27", "strategyModel33"));
            linkedHashMap.put(100901, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27", "strategyModel33"));
            linkedHashMap.put(100902, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27", "strategyModel33"));
            linkedHashMap.put(100903, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27", "strategyModel33"));
            linkedHashMap.put(100904, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27", "strategyModel33"));
            linkedHashMap.put(100905, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27", "strategyModel33"));
            linkedHashMap.put(100906, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27", "strategyModel33"));
            linkedHashMap.put(100907, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27", "strategyModel33"));
            linkedHashMap.put(100908, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27", "strategyModel33"));
            linkedHashMap.put(100909, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27", "strategyModel33"));
            linkedHashMap.put(100910, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27", "strategyModel33"));
            linkedHashMap.put(100911, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27", "strategyModel33"));
            linkedHashMap.put(100912, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27", "strategyModel33"));
            linkedHashMap.put(100913, CollectionsKt__CollectionsKt.arrayListOf("strategyModel9", "strategyModel10", "strategyModel29", "strategyModel30"));
            linkedHashMap.put(101001, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27", "strategyModel34"));
            linkedHashMap.put(101401, CollectionsKt__CollectionsKt.arrayListOf("strategyModel15"));
            linkedHashMap.put(101500, CollectionsKt__CollectionsKt.arrayListOf("strategyModel20"));
            linkedHashMap.put(101600, CollectionsKt__CollectionsKt.arrayListOf("strategyModel20"));
            linkedHashMap.put(101601, CollectionsKt__CollectionsKt.arrayListOf("strategyModel20"));
            linkedHashMap.put(101602, CollectionsKt__CollectionsKt.arrayListOf("strategyModel20"));
            linkedHashMap.put(101604, CollectionsKt__CollectionsKt.arrayListOf("strategyModel14"));
            linkedHashMap.put(101700, CollectionsKt__CollectionsKt.arrayListOf("strategyModel20"));
            linkedHashMap.put(101701, CollectionsKt__CollectionsKt.arrayListOf("strategyModel20"));
            linkedHashMap.put(101801, CollectionsKt__CollectionsKt.arrayListOf("strategyModel16"));
            linkedHashMap.put(101803, CollectionsKt__CollectionsKt.arrayListOf("strategyModel16"));
            linkedHashMap.put(101804, CollectionsKt__CollectionsKt.arrayListOf("strategyModel16"));
            linkedHashMap.put(101809, CollectionsKt__CollectionsKt.arrayListOf("strategyModel16"));
            linkedHashMap.put(102003, CollectionsKt__CollectionsKt.arrayListOf("strategyModel11", "strategyModel12"));
            linkedHashMap.put(102004, CollectionsKt__CollectionsKt.arrayListOf("strategyModel11", "strategyModel12"));
            linkedHashMap.put(102016, CollectionsKt__CollectionsKt.arrayListOf("strategyModel30"));
            linkedHashMap.put(102017, CollectionsKt__CollectionsKt.arrayListOf("strategyModel30"));
            linkedHashMap.put(102100, CollectionsKt__CollectionsKt.arrayListOf("strategyModel37"));
            linkedHashMap.put(102101, CollectionsKt__CollectionsKt.arrayListOf("strategyModel37"));
            linkedHashMap.put(102102, CollectionsKt__CollectionsKt.arrayListOf("strategyModel37"));
            linkedHashMap.put(102103, CollectionsKt__CollectionsKt.arrayListOf("strategyModel37"));
            linkedHashMap.put(102104, CollectionsKt__CollectionsKt.arrayListOf("strategyModel37"));
            linkedHashMap.put(102105, CollectionsKt__CollectionsKt.arrayListOf("strategyModel37"));
            linkedHashMap.put(102300, CollectionsKt__CollectionsKt.arrayListOf("strategyModel26", "strategyModel27"));
            linkedHashMap.put(102301, CollectionsKt__CollectionsKt.arrayListOf("strategyModel27", "strategyModel34"));
            linkedHashMap.put(102302, CollectionsKt__CollectionsKt.arrayListOf("strategyModel26"));
            linkedHashMap.put(102500, CollectionsKt__CollectionsKt.arrayListOf("strategyModel32"));
            linkedHashMap.put(102501, CollectionsKt__CollectionsKt.arrayListOf("strategyModel32"));
            linkedHashMap.put(102502, CollectionsKt__CollectionsKt.arrayListOf("strategyModel32"));
            linkedHashMap.put(102503, CollectionsKt__CollectionsKt.arrayListOf("strategyModel31", "strategyModel32"));
            linkedHashMap.put(102504, CollectionsKt__CollectionsKt.arrayListOf("strategyModel31", "strategyModel32"));
            linkedHashMap.put(102600, CollectionsKt__CollectionsKt.arrayListOf("strategyModel1", "strategyModel25"));
            linkedHashMap.put(102601, CollectionsKt__CollectionsKt.arrayListOf("strategyModel1", "strategyModel25"));
            linkedHashMap.put(102900, CollectionsKt__CollectionsKt.arrayListOf("strategyModel13"));
            linkedHashMap.put(240004, CollectionsKt__CollectionsKt.arrayListOf("strategyModel2", "strategyModel3", "strategyModel4", "strategyModel5", "strategyModel6", "strategyModel7", "strategyModel8"));
            linkedHashMap.put(240016, CollectionsKt__CollectionsKt.arrayListOf("strategyModel2", "strategyModel3", "strategyModel4", "strategyModel5", "strategyModel6", "strategyModel7", "strategyModel8"));
            return linkedHashMap;
        }
    });
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new Function0<ArrayList<RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"location_cold_launch_silent\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"permission_request\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"content_contact\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"content_album\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"content_calendar\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"content_calllog\"}", JsonObject.class);
            JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"content_sms\"}", JsonObject.class);
            JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"content_browser_history\"}", JsonObject.class);
            JsonObject jsonObject9 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"content_oaid\"}", JsonObject.class);
            JsonObject jsonObject10 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"base_station_listen\"}", JsonObject.class);
            JsonObject jsonObject11 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"make_or_receive_telephony\"}", JsonObject.class);
            JsonObject jsonObject12 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"settings_oaid\"}", JsonObject.class);
            JsonObject jsonObject13 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"get_android_id\"}", JsonObject.class);
            JsonObject jsonObject14 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"cmd_exec\"}", JsonObject.class);
            JsonObject jsonObject15 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"aliyun_uuid\"}", JsonObject.class);
            JsonObject jsonObject16 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"bindservice_oaid\"}", JsonObject.class);
            JsonObject jsonObject17 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"clipboard_auto_get\"}", JsonObject.class);
            JsonObject jsonObject18 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"video\"}", JsonObject.class);
            JsonObject jsonObject19 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"audio\"}", JsonObject.class);
            JsonObject jsonObject20 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"pair\"}", JsonObject.class);
            JsonObject jsonObject21 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"device_info\"}", JsonObject.class);
            JsonObject jsonObject22 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"location\"}", JsonObject.class);
            JsonObject jsonObject23 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"frequency_for_location\"}", JsonObject.class);
            JsonObject jsonObject24 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"frequency_for_device_info\"}", JsonObject.class);
            JsonObject jsonObject25 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"frequency_for_clipboard\"}", JsonObject.class);
            JsonObject jsonObject26 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"other\"}", JsonObject.class);
            JsonObject jsonObject27 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"wifi_strict\"}", JsonObject.class);
            JsonObject jsonObject28 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"location_teen_mode\"}", JsonObject.class);
            JsonObject jsonObject29 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"motion\"}", JsonObject.class);
            JsonObject jsonObject30 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"network\"}", JsonObject.class);
            JsonObject jsonObject31 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"network_teen_mode\"}", JsonObject.class);
            JsonObject jsonObject32 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"account_privacy_alert\"}", JsonObject.class);
            JsonObject jsonObject33 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"account\"}", JsonObject.class);
            JsonObject jsonObject34 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"location_with_position\"}", JsonObject.class);
            JsonObject jsonObject35 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"wifi\"}", JsonObject.class);
            JsonObject jsonObject36 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"clipboard\"}", JsonObject.class);
            JsonObject jsonObject37 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"bookmark\"}", JsonObject.class);
            JsonObject jsonObject38 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"screen_record\"}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsJVMKt.listOf("location");
            final List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102600, 102601});
            final List listListOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.BLUETOOTH", "android.permission.READ_PHONE_STATE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA", "android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS", "android.permission.READ_CALL_LOG", "android.permission.READ_SMS", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"});
            final List listListOf4 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{240004, 240016});
            final List listListOf5 = CollectionsKt__CollectionsJVMKt.listOf("com.android.contacts");
            final List listListOf6 = CollectionsKt__CollectionsJVMKt.listOf("media");
            final List listListOf7 = CollectionsKt__CollectionsJVMKt.listOf("com.android.calendar");
            final List listListOf8 = CollectionsKt__CollectionsJVMKt.listOf("call_log");
            final List listListOf9 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"sms", "mms"});
            final List listListOf10 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"browser", "com.android.chrome.browser"});
            final List listListOf11 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.vivo.vms.IdProvider", "com.meizu.flyme.openidsdk", "cn.nubia.identity"});
            final List listListOf12 = CollectionsKt__CollectionsJVMKt.listOf(100913);
            final List listListOf13 = CollectionsKt__CollectionsJVMKt.listOf(1040);
            final List listListOf14 = CollectionsKt__CollectionsJVMKt.listOf(32);
            final List listListOf15 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102004, 102003});
            final List listListOf16 = CollectionsKt__CollectionsJVMKt.listOf("pps_oaid");
            final List listListOf17 = CollectionsKt__CollectionsJVMKt.listOf("android_id");
            final List listListOf18 = CollectionsKt__CollectionsJVMKt.listOf(102900);
            List listListOf19 = CollectionsKt__CollectionsJVMKt.listOf(101401);
            final List listListOf20 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101801, 101803, 101804, 101809});
            final List listListOf21 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100100, 100206});
            final List listListOf22 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100400, 100500, 100502});
            final List listListOf23 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{UGCMonitor.TYPE_VIDEO, "audio"});
            final List listListOf24 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101600, 101601, 101602, 101500, 100014, 100015, 101700, 101701});
            final List listListOf25 = CollectionsKt__CollectionsJVMKt.listOf(100012);
            final List listListOf26 = CollectionsKt__CollectionsJVMKt.listOf("device_info");
            final List listListOf27 = CollectionsKt__CollectionsJVMKt.listOf("clipboard");
            final List listListOf28 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102300, 102302});
            final List listListOf29 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102301, 100901, 100902, 100903, 100904, 100905, 100906, 100907, 100908, 100911, 100912, 100909, 100900, 100910, 101001, 102300, 100001, 100002, 100000, 100012, 100013});
            final List listListOf30 = CollectionsKt__CollectionsJVMKt.listOf(100700);
            final List listListOf31 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102016, 102017, 100913, 100016});
            final List listListOf32 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102503, 102504});
            final List listListOf33 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102500, 102501, 102502, 102503, 102504});
            final List listListOf34 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100900, 100901, 100902, 100903, 100904, 100905, 100906, 100907, 100908, 100909, 100910, 100911, 100912, 100000, 100001, 100002, 100003, 100012, 100004});
            final List listListOf35 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101001, 102301});
            final List listListOf36 = CollectionsKt__CollectionsJVMKt.listOf("bookmark");
            final List listListOf37 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102100, 102101, 102102, 102103, 102104, 102105});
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
            Intrinsics.checkNotNull(jsonObject35);
            Intrinsics.checkNotNull(jsonObject36);
            Intrinsics.checkNotNull(jsonObject37);
            Intrinsics.checkNotNull(jsonObject38);
            return CollectionsKt__CollectionsKt.arrayListOf(new RuleHardCodeModel("地理位置静默模式", jsonObject, "(data_types isIntersect [\"location\"])", "地理位置静默模式", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.1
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("权限申请", jsonObject2, "(api_id in [102600,102601]) && (extra_parameter_permissions in [\"android.permission.ACCESS_COARSE_LOCATION\",\"android.permission.ACCESS_FINE_LOCATION\",\"android.permission.BLUETOOTH\",\"android.permission.READ_PHONE_STATE\",\"android.permission.RECORD_AUDIO\",\"android.permission.CAMERA\",\"android.permission.READ_CONTACTS\",\"android.permission.WRITE_CONTACTS\",\"android.permission.READ_CALL_LOG\",\"android.permission.READ_SMS\",\"android.permission.READ_EXTERNAL_STORAGE\",\"android.permission.WRITE_EXTERNAL_STORAGE\",\"android.permission.READ_CALENDAR\",\"android.permission.WRITE_CALENDAR\"])", "权限申请", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.2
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
                        java.lang.String r0 = "extra_parameter_permissions"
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.AnonymousClass2.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("联系人", jsonObject3, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"com.android.contacts\"])", "联系人", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.3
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.AnonymousClass3.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("图库", jsonObject4, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"media\"])", "图库", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.4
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.AnonymousClass4.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("日程", jsonObject5, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"com.android.calendar\"])", "日程", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.5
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.AnonymousClass5.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("通话记录", jsonObject6, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"call_log\"])", "通话记录", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.6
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.AnonymousClass6.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("短信", jsonObject7, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"sms\",\"mms\"])", "短信", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.7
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.AnonymousClass7.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("浏览记录", jsonObject8, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"browser\",\"com.android.chrome.browser\"])", "浏览记录", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.8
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.AnonymousClass8.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("OAID(content)", jsonObject9, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"com.vivo.vms.IdProvider\",\"com.meizu.flyme.openidsdk\",\"cn.nubia.identity\"])", "OAID(content)", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.9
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.AnonymousClass9.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("基站变更监听", jsonObject10, "(api_id in [100913]) && (extra_parameter_events in [1040])", "基站变更监听", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.10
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
                        java.util.List<java.lang.Integer> r1 = r3
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "extra_parameter_events"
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.AnonymousClass10.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("接打电话监听", jsonObject11, "(api_id == 100913) && (extra_parameter_events in [32])", "接打电话监听", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.11
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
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
                        java.lang.String r2 = "api_id"
                        java.lang.Object r1 = r6.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Long
                        if (r0 == 0) goto L3a
                        java.lang.Long r1 = (java.lang.Long) r1
                        if (r1 == 0) goto L3a
                        long r3 = r1.longValue()
                    L19:
                        r1 = 100913(0x18a31, double:4.98576E-319)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        r2 = 1
                        if (r0 != 0) goto L56
                        java.util.List<java.lang.Integer> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "extra_parameter_events"
                        java.lang.Object r0 = r6.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L56
                    L35:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
                        return r0
                    L3a:
                        java.lang.Object r1 = r6.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto L56
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto L56
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        if (r0 == 0) goto L56
                        long r3 = r0.longValue()
                        goto L19
                    L56:
                        r2 = 0
                        goto L35
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.AnonymousClass11.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("OAID(Settings)", jsonObject12, "(api_id in [102004,102003]) && (extra_parameter_key in [\"pps_oaid\"])", "OAID(Settings)", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.12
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.AnonymousClass12.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("android_id", jsonObject13, "(api_id in [102004,102003]) && (extra_parameter_key in [\"android_id\"])", "android_id", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.13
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.AnonymousClass13.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("命令执行管控", jsonObject14, "(api_id in [102900]) && (extra_parameter_cmd == \"pm list package\")", "命令执行管控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.14
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:13:0x0038  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r3) {
                    /*
                        r2 = this;
                        X.027W r3 = (X.C027W) r3
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                        java.util.List<java.lang.Integer> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "api_id"
                        java.lang.Object r0 = r3.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L38
                        java.lang.String r0 = "extra_parameter_cmd"
                        java.lang.Object r1 = r3.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L27
                        if (r1 != 0) goto L29
                    L27:
                        java.lang.String r1 = ""
                    L29:
                        java.lang.String r0 = "pm list package"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L38
                        r0 = 1
                    L33:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L38:
                        r0 = 0
                        goto L33
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.AnonymousClass14.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("aliyun uuid管控", jsonObject15, "(api_id == 101604) && (extra_parameter_key == \"aliyun_uuid\")", "aliyun uuid管控", (AnonymousClass15) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.15
                /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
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
                        java.lang.String r2 = "api_id"
                        java.lang.Object r1 = r6.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Long
                        if (r0 == 0) goto L3c
                        java.lang.Long r1 = (java.lang.Long) r1
                        if (r1 == 0) goto L3c
                        long r3 = r1.longValue()
                    L19:
                        r1 = 101604(0x18ce4, double:5.0199E-319)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        r2 = 1
                        if (r0 != 0) goto L58
                        java.lang.String r0 = "extra_parameter_key"
                        java.lang.Object r1 = r6.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L2d
                        if (r1 != 0) goto L2f
                    L2d:
                        java.lang.String r1 = ""
                    L2f:
                        java.lang.String r0 = "aliyun_uuid"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L58
                    L37:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
                        return r0
                    L3c:
                        java.lang.Object r1 = r6.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto L58
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto L58
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        if (r0 == 0) goto L58
                        long r3 = r0.longValue()
                        goto L19
                    L58:
                        r2 = 0
                        goto L37
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.AnonymousClass15.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("OAID(bindService)", jsonObject16, "((api_id in [101401]) && (extra_parameter_action == \"com.uodis.opendevice.OPENIDS_SERVICE\")) || ((api_id in [101401]) && (extra_parameter_class_name == \"com.heytap.openid.IdentifyService\") && (extra_parameter_package_name == \"com.heytap.openid\")) || ((api_id in [101401]) && (extra_parameter_class_name == \"com.samsung.android.deviceidservice.DeviceIdService\") && (extra_parameter_package_name == \"com.samsung.android.deviceidservice\")) || ((api_id in [101401]) && (extra_parameter_package_name == \"com.zui.deviceidservice\") && (extra_parameter_class_name == \"com.zui.deviceidservice.DeviceidService\")) || ((api_id in [101401]) && (extra_parameter_package_name == \"com.asus.msa.SupplementaryDID\") && (extra_parameter_class_name == \"com.asus.msa.SupplementaryDID.SupplementaryDIDService\")) || ((api_id in [101401]) && (extra_parameter_package_name == \"com.coolpad.deviceidsupport\") && (extra_parameter_class_name == \"com.coolpad.deviceidsupport.DeviceIdService\")) || ((api_id in [101401]) && (extra_parameter_action == \"com.bun.msa.action.bindto.service\") && (extra_parameter_package_name == \"com.mdid.msa\") && (extra_parameter_class_name == \"com.mdid.msa.service.MsaIdService\"))", "OAID(bindService)", new ALambdaS894S0100000_10(listListOf19, (List<Integer>) 13)), new RuleHardCodeModel("自动读取剪切板（开关关闭）", jsonObject17, "(api_id in [101801,101803,101804,101809])", "自动读取剪切板（开关关闭）", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.17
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
            }), new RuleHardCodeModel("相机权限", jsonObject18, "(api_id in [100100,100206])", "相机权限", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.18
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
            }), new RuleHardCodeModel("麦克风权限", jsonObject19, "(api_id in [100400,100500,100502])", "麦克风权限", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.19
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
            }), new RuleHardCodeModel("配对型权限", jsonObject20, "(data_types isIntersect [\"video\",\"audio\"])", "配对型权限", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.20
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf23));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("设备信息权限", jsonObject21, "(api_id in [101600,101601,101602,101500,100014,100015,101700,101701])", "设备信息权限", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.21
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf24;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("地理位置权限", jsonObject22, "(api_id in [100012])", "地理位置权限", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.22
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf25;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("地理位置频控", jsonObject23, "(api_id != 102301) && (data_types isIntersect [\"location\"])", "地理位置频控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.23
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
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
                        java.lang.String r2 = "api_id"
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Long
                        r5 = 0
                        if (r0 == 0) goto L57
                        java.lang.Long r1 = (java.lang.Long) r1
                        if (r1 == 0) goto L57
                        long r3 = r1.longValue()
                    L1a:
                        r1 = 102301(0x18f9d, double:5.05434E-319)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        r4 = 1
                        r3 = 0
                        if (r0 == 0) goto L55
                        java.lang.String r0 = "isIntersect"
                        com.bytedance.ruler.base.interfaces.Operator r2 = r7.LIZ(r0)
                        if (r2 == 0) goto L42
                        r0 = 2
                        java.lang.Object[] r1 = new java.lang.Object[r0]
                        java.lang.String r0 = "data_types"
                        java.lang.Object r0 = r7.getValue(r0)
                        r1[r3] = r0
                        java.util.List<java.lang.String> r0 = r2
                        r1[r4] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r5 = r2.execute(r0)
                    L42:
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
                        java.lang.Boolean r5 = (java.lang.Boolean) r5
                        boolean r0 = r5.booleanValue()
                        if (r0 == 0) goto L55
                    L50:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
                        return r0
                    L55:
                        r4 = 0
                        goto L50
                    L57:
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto L73
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto L73
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        if (r0 == 0) goto L73
                        long r3 = r0.longValue()
                        goto L1a
                    L73:
                        r3 = 0
                        goto L1a
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.AnonymousClass23.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("设备信息频控", jsonObject24, "(data_types isIntersect [\"device_info\"])", "设备信息频控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.24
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf26));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("剪切板频控", jsonObject25, "(data_types isIntersect [\"clipboard\"])", "剪切板频控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.25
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf27));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("其他权限", jsonObject26, "(api_id in [102600,102601])", "其他权限", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.26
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
            }), new RuleHardCodeModel("WIFI信息获取管控-严格", jsonObject27, "(api_id in [102300,102302])", "WIFI信息获取管控-严格", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.27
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
            }), new RuleHardCodeModel("地理位置权限(青少年模式)", jsonObject28, "(api_id in [102301,100901,100902,100903,100904,100905,100906,100907,100908,100911,100912,100909,100900,100910,101001,102300,100001,100002,100000,100012,100013])", "地理位置权限(青少年模式)", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.28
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
            }), new RuleHardCodeModel("传感器权限", jsonObject29, "(api_id in [100700])", "传感器权限", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.29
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
            }), new RuleHardCodeModel("网络状态权限", jsonObject30, "(api_id == 100913)", "网络状态权限", (AnonymousClass30) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.30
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
                    if (jLongValue == 100913) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            }), new RuleHardCodeModel("网络状态权限(青少年模式)", jsonObject31, "(api_id in [102016,102017,100913,100016])", "网络状态权限(青少年模式)", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.31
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
            }), new RuleHardCodeModel("账户权限(隐私弹窗前)", jsonObject32, "(api_id in [102503,102504])", "账户权限(隐私弹窗前)", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.32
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
            }), new RuleHardCodeModel("账户权限", jsonObject33, "(api_id in [102500,102501,102502,102503,102504])", "账户权限", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.33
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
            }), new RuleHardCodeModel("位置-使用定位信息管控（GPS、基站等定位相关API集合）", jsonObject34, "(api_id in [100900,100901,100902,100903,100904,100905,100906,100907,100908,100909,100910,100911,100912,100000,100001,100002,100003,100012,100004])", "位置-使用定位信息管控（GPS、基站等定位相关API集合）", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.34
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
            }), new RuleHardCodeModel("WIFI信息获取管控", jsonObject35, "(api_id in [101001,102301])", "WIFI信息获取管控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.35
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf35;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("剪切板管控", jsonObject36, "(data_types isIntersect [\"clipboard\"])", "剪切板管控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.36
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf27));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("浏览器历史记录管控", jsonObject37, "(data_types isIntersect [\"bookmark\"])", "浏览器历史记录管控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.37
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf36));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("录屏管控", jsonObject38, "(api_id in [102100,102101,102102,102103,102104,102105])", "录屏管控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Guard$ruleHardCodeModelList$2.38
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
            }));
        }
    });

    @Override // X.AbstractC716202k9
    public final boolean LJ() {
        return false;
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
        return "e716058d5ea536fc4c6f5341f78a4511";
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
