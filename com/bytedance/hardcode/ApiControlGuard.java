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
public final class ApiControlGuard extends AbstractC716202k9 {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"for_background_report\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"getPackageInfo_report\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"exif_read_location\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"TelecomManager_getLine1Number\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"video_disable_for_privacy_alert\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"network\"}", JsonObject.class);
            JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"location_cold_launch_silent\"}", JsonObject.class);
            JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"gps_lat_lon\"}", JsonObject.class);
            JsonObject jsonObject9 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"app_list_installed_app\"}", JsonObject.class);
            JsonObject jsonObject10 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"location_common\"}", JsonObject.class);
            JsonObject jsonObject11 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"device_info_strategy5\"}", JsonObject.class);
            JsonObject jsonObject12 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"record_common\"}", JsonObject.class);
            JsonObject jsonObject13 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"permission_common\"}", JsonObject.class);
            JsonObject jsonObject14 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"device_info_strategy4\"}", JsonObject.class);
            JsonObject jsonObject15 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"device_info_strategy3\"}", JsonObject.class);
            JsonObject jsonObject16 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"device_info_strategy1\"}", JsonObject.class);
            JsonObject jsonObject17 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"audio_common\"}", JsonObject.class);
            JsonObject jsonObject18 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"location_request\"}", JsonObject.class);
            JsonObject jsonObject19 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"bindservice_oaid\"}", JsonObject.class);
            JsonObject jsonObject20 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"aliyun_uuid\"}", JsonObject.class);
            JsonObject jsonObject21 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"cmd_exec\"}", JsonObject.class);
            JsonObject jsonObject22 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"get_android_id\"}", JsonObject.class);
            JsonObject jsonObject23 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"settings_oaid\"}", JsonObject.class);
            JsonObject jsonObject24 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"make_or_receive_telephony\"}", JsonObject.class);
            JsonObject jsonObject25 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"base_station_listen\"}", JsonObject.class);
            JsonObject jsonObject26 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"content_oaid\"}", JsonObject.class);
            JsonObject jsonObject27 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"content_browser_history\"}", JsonObject.class);
            JsonObject jsonObject28 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"content_sms\"}", JsonObject.class);
            JsonObject jsonObject29 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"content_calllog\"}", JsonObject.class);
            JsonObject jsonObject30 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"content_calendar\"}", JsonObject.class);
            JsonObject jsonObject31 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"content_album\"}", JsonObject.class);
            JsonObject jsonObject32 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"content_contact\"}", JsonObject.class);
            JsonObject jsonObject33 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"permission_request\"}", JsonObject.class);
            JsonObject jsonObject34 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"screen_record\"}", JsonObject.class);
            JsonObject jsonObject35 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"bookmark\"}", JsonObject.class);
            JsonObject jsonObject36 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"clipboard\"}", JsonObject.class);
            JsonObject jsonObject37 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"wifi\"}", JsonObject.class);
            JsonObject jsonObject38 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"location_with_position\"}", JsonObject.class);
            JsonObject jsonObject39 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"account\"}", JsonObject.class);
            JsonObject jsonObject40 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"account_privacy_alert\"}", JsonObject.class);
            JsonObject jsonObject41 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"network_teen_mode\"}", JsonObject.class);
            JsonObject jsonObject42 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"motion\"}", JsonObject.class);
            JsonObject jsonObject43 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"location_teen_mode\"}", JsonObject.class);
            JsonObject jsonObject44 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"wifi_strict\"}", JsonObject.class);
            JsonObject jsonObject45 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"other\"}", JsonObject.class);
            JsonObject jsonObject46 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"frequency_for_clipboard\"}", JsonObject.class);
            JsonObject jsonObject47 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"frequency_for_device_info\"}", JsonObject.class);
            JsonObject jsonObject48 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"frequency_for_location\"}", JsonObject.class);
            JsonObject jsonObject49 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"video\"}", JsonObject.class);
            JsonObject jsonObject50 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"audio\"}", JsonObject.class);
            JsonObject jsonObject51 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"pair\"}", JsonObject.class);
            JsonObject jsonObject52 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"device_info\"}", JsonObject.class);
            JsonObject jsonObject53 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"location\"}", JsonObject.class);
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100718, 100703, 240020, 101400, 101900, 101200, 100015, 102300, 102002, 101500, 100014, 240020, 100702});
            final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"media", "sms", "call_log"});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100020, 100021, 100022, 100054});
            final List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"GPSLatitude", "GPSLongitude"});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100019, 100053, 100051});
            CollectionsKt__CollectionsJVMKt.listOf(102012);
            CollectionsKt__CollectionsJVMKt.listOf(100200);
            final List listListOf3 = CollectionsKt__CollectionsJVMKt.listOf("location");
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100005, 100006, 100007, 100009, 100010, 100011, 100012, 100000, 100001, 100002, 100003, 100004});
            final List listListOf4 = CollectionsKt__CollectionsJVMKt.listOf("locationSDK_getLastKnowLocation");
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100028, 100027, 102304});
            CollectionsKt__CollectionsJVMKt.listOf(100502);
            final List listListOf5 = CollectionsKt__CollectionsJVMKt.listOf("EzPermission_requestPermission");
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100025, 102302, 100909, 102300});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100900, 100703, 100702, 100704});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100015, 100014, 101701, 100016, 101500, 101400, 101601, 102015, 101700, 101100, 101001, 101000, 101304, 101309, 101600, 102301});
            CollectionsKt__CollectionsJVMKt.listOf(100400);
            final List listListOf6 = CollectionsKt__CollectionsJVMKt.listOf("locationSDK");
            CollectionsKt__CollectionsJVMKt.listOf(101401);
            final List listListOf7 = CollectionsKt__CollectionsJVMKt.listOf("aliyun_uuid");
            CollectionsKt__CollectionsJVMKt.listOf(101604);
            CollectionsKt__CollectionsJVMKt.listOf(102900);
            final List listListOf8 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"pm list package", "pm list packages"});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102004, 102003});
            final List listListOf9 = CollectionsKt__CollectionsJVMKt.listOf("android_id");
            final List listListOf10 = CollectionsKt__CollectionsJVMKt.listOf("pps_oaid");
            final List listListOf11 = CollectionsKt__CollectionsJVMKt.listOf(32);
            CollectionsKt__CollectionsJVMKt.listOf(100913);
            final List listListOf12 = CollectionsKt__CollectionsJVMKt.listOf(1040);
            final List listListOf13 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.vivo.vms.IdProvider", "com.meizu.flyme.openidsdk", "cn.nubia.identity"});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{240004, 240016});
            final List listListOf14 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"browser", "com.android.chrome.browser"});
            final List listListOf15 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"sms", "mms"});
            final List listListOf16 = CollectionsKt__CollectionsJVMKt.listOf("call_log");
            final List listListOf17 = CollectionsKt__CollectionsJVMKt.listOf("com.android.calendar");
            final List listListOf18 = CollectionsKt__CollectionsJVMKt.listOf("media");
            final List listListOf19 = CollectionsKt__CollectionsJVMKt.listOf("com.android.contacts");
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102600, 102601});
            final List listListOf20 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.BLUETOOTH", "android.permission.READ_PHONE_STATE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA", "android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS", "android.permission.READ_CALL_LOG", "android.permission.READ_SMS", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_CALENDAR", "android.permission.WRITE_CALL_LOG"});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102100, 102101, 102102, 102103, 102104, 102105});
            final List listListOf21 = CollectionsKt__CollectionsJVMKt.listOf("bookmark");
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101803, 101804});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101001, 102301});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100900, 100901, 100902, 100903, 100904, 100905, 100906, 100907, 100908, 100909, 100910, 100911, 100912, 100000, 100001, 100002, 100003, 100004, 100012});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102500, 102501, 102502, 102503, 102504});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102503, 102504});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102016, 102017, 100913, 100016});
            CollectionsKt__CollectionsJVMKt.listOf(100700);
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102301, 100901, 100902, 100903, 100904, 100905, 100906, 100907, 100908, 100909, 100910, 100911, 100912, 101001, 102300, 100001, 100002, 100000, 100012, 100013, 100900});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102300, 102302});
            final List listListOf22 = CollectionsKt__CollectionsJVMKt.listOf("clipboard");
            final List listListOf23 = CollectionsKt__CollectionsJVMKt.listOf("device_info");
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100100, 100206});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100400, 100500, 100502});
            final List listListOf24 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{UGCMonitor.TYPE_VIDEO, "audio"});
            CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101600, 101601, 101602, 101500, 100014, 100015, 101700, 101701});
            CollectionsKt__CollectionsJVMKt.listOf(100012);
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
            Intrinsics.checkNotNull(jsonObject39);
            Intrinsics.checkNotNull(jsonObject40);
            Intrinsics.checkNotNull(jsonObject41);
            Intrinsics.checkNotNull(jsonObject42);
            Intrinsics.checkNotNull(jsonObject43);
            Intrinsics.checkNotNull(jsonObject44);
            Intrinsics.checkNotNull(jsonObject45);
            Intrinsics.checkNotNull(jsonObject46);
            Intrinsics.checkNotNull(jsonObject47);
            Intrinsics.checkNotNull(jsonObject48);
            Intrinsics.checkNotNull(jsonObject49);
            Intrinsics.checkNotNull(jsonObject50);
            Intrinsics.checkNotNull(jsonObject51);
            Intrinsics.checkNotNull(jsonObject52);
            Intrinsics.checkNotNull(jsonObject53);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("strategyModel0", new RuleHardCodeModel("后台模式拦截专项", jsonObject, "(api_id in [100718,100703,240020,101400,101900,101200,100015,102300,102002,101500,100014,240020,100702]) || ((api_id == 240004) && (extra_parameter_authority in [\"media\",\"sms\",\"call_log\"]))", "后台模式拦截专项", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.1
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_authority")));
                }
            })), TuplesKt.to("strategyModel1", new RuleHardCodeModel("getPackageInfo", jsonObject2, "(api_id == 101312)", "getPackageInfo", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel2", new RuleHardCodeModel("相册位置信息", jsonObject3, "((api_id in [100020,100021,100022,100054]) && (extra_parameter_tag in [\"GPSLatitude\",\"GPSLongitude\"])) || (api_id in [100019,100053,100051]) || ((api_id == 100023) && (extra_parameter_key_code == 23))", "相册位置信息", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Integer num;
                    Long lValueOf;
                    long jLongValue;
                    Long l;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf2;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    boolean z = true;
                    if (!list.contains(it.getValue("extra_parameter_tag"))) {
                        Object value = it.getValue("extra_parameter_key_code");
                        if ((value instanceof Long) && (l = (Long) value) != null) {
                            jLongValue = l.longValue();
                        } else {
                            Object value2 = it.getValue("extra_parameter_key_code");
                            if ((value2 instanceof Integer) && (num = (Integer) value2) != null && (lValueOf = Long.valueOf(num.intValue())) != null) {
                                jLongValue = lValueOf.longValue();
                            }
                            z = false;
                        }
                        if (jLongValue != 23) {
                            z = false;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("strategyModel3", new RuleHardCodeModel("用户信息-本机号码", jsonObject4, "(api_id in [102012])", "用户信息-本机号码", (AnonymousClass4) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.4
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel4", new RuleHardCodeModel("音视频-录像-隐私弹窗前", jsonObject5, "(api_id in [100200])", "音视频-录像-隐私弹窗前", (AnonymousClass5) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.5
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel5", new RuleHardCodeModel("网络状态权限", jsonObject6, "(api_id == 100913)", "网络状态权限", (AnonymousClass6) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.6
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel6", new RuleHardCodeModel("地理位置静默模式", jsonObject7, "(data_types isIntersect [\"location\"])", "地理位置静默模式", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.7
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf3));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel7", new RuleHardCodeModel("地理位置-经纬度", jsonObject8, "(api_id in [100005,100006,100007,100009,100010,100011,100012,100000,100001,100002,100003,100004])", "地理位置-经纬度", (AnonymousClass8) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.8
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel8", new RuleHardCodeModel("应用信息-安装应用列表", jsonObject9, "(api_id == 101305)", "应用信息-安装应用列表", (AnonymousClass9) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.9
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel9", new RuleHardCodeModel("过滤特定情况，默认走 location", jsonObject10, "(entry_token in [\"locationSDK_getLastKnowLocation\"])", "过滤特定情况，默认走 location", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.10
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
            })), TuplesKt.to("strategyModel10", new RuleHardCodeModel("ip v4 v6 网络地址", jsonObject11, "(api_id in [100028,100027,102304])", "ip v4 v6 网络地址", (AnonymousClass11) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.11
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel11", new RuleHardCodeModel("开启录制规则", jsonObject12, "(api_id in [100502])", "开启录制规则", (AnonymousClass12) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.12
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel12", new RuleHardCodeModel("权限申请通用规则", jsonObject13, "(entry_token in [\"EzPermission_requestPermission\"])", "权限申请通用规则", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.13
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
                    return Boolean.valueOf(list.contains(it.getValue("entry_token")));
                }
            })), TuplesKt.to("strategyModel13", new RuleHardCodeModel("wifi信息", jsonObject14, "(api_id in [100025,102302,100909,102300])", "wifi信息", (AnonymousClass14) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.14
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel14", new RuleHardCodeModel("传感器", jsonObject15, "(api_id in [100900,100703,100702,100704])", "传感器", (AnonymousClass15) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.15
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel15", new RuleHardCodeModel("设备信息策略1命中条件", jsonObject16, "(api_id in [100015,100014,101701,100016,101500,101400,101601,102015,101700,101100,101001,101000,101304,101309,101600,102301])", "设备信息策略1命中条件", (AnonymousClass16) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.16
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel16", new RuleHardCodeModel("音频通用规则(基本模式、后台调用)", jsonObject17, "(api_id in [100400])", "音频通用规则(基本模式、后台调用)", (AnonymousClass17) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.17
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel17", new RuleHardCodeModel("请求地理位置有额外策略", jsonObject18, "(entry_datatypes isIntersect [\"locationSDK\"])", "请求地理位置有额外策略", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.18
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("entry_datatypes"), listListOf6));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel18", new RuleHardCodeModel("OAID(bindService)", jsonObject19, "((extra_parameter_action == \"com.uodis.opendevice.OPENIDS_SERVICE\") && (api_id in [101401])) || ((extra_parameter_package_name == \"com.heytap.openid\") && (extra_parameter_class_name == \"com.heytap.openid.IdentifyService\") && (api_id in [101401])) || ((extra_parameter_package_name == \"com.samsung.android.deviceidservice\") && (extra_parameter_class_name == \"com.samsung.android.deviceidservice.DeviceIdService\") && (api_id in [101401])) || ((extra_parameter_package_name == \"com.zui.deviceidservice\") && (extra_parameter_class_name == \"com.zui.deviceidservice.DeviceidService\") && (api_id in [101401])) || ((extra_parameter_action == \"com.asus.msa.action.ACCESS_DID\") && (extra_parameter_package_name == \"com.asus.msa.SupplementaryDID\") && (extra_parameter_class_name == \"com.asus.msa.SupplementaryDID.SupplementaryDIDService\") && (api_id in [101401])) || ((extra_parameter_package_name == \"com.coolpad.deviceidsupport\") && (extra_parameter_class_name == \"com.coolpad.deviceidsupport.DeviceIdService\") && (api_id in [101401])) || ((extra_parameter_action == \"com.bun.msa.action.bindto.service\") && (extra_parameter_package_name == \"com.mdid.msa\") && (extra_parameter_class_name == \"com.mdid.msa.service.MsaIdService\") && (api_id in [101401]))", "OAID(bindService)", AFLambdaS363S0000000_10.get$arr$(15))), TuplesKt.to("strategyModel19", new RuleHardCodeModel("aliyun uuid管控", jsonObject20, "(extra_parameter_key in [\"aliyun_uuid\"]) && (api_id in [101604])", "aliyun uuid管控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.20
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_key")));
                }
            })), TuplesKt.to("strategyModel20", new RuleHardCodeModel("应用安装列表——命令行", jsonObject21, "(api_id in [102900]) && (extra_parameter_cmd in [\"pm list package\",\"pm list packages\"])", "应用安装列表——命令行", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.21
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_cmd")));
                }
            })), TuplesKt.to("strategyModel21", new RuleHardCodeModel("android_id", jsonObject22, "(api_id in [102004,102003]) && (extra_parameter_key in [\"android_id\"])", "android_id", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.22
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_key")));
                }
            })), TuplesKt.to("strategyModel22", new RuleHardCodeModel("OAID(Settings)", jsonObject23, "(api_id in [102004,102003]) && (extra_parameter_key in [\"pps_oaid\"])", "OAID(Settings)", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.23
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_key")));
                }
            })), TuplesKt.to("strategyModel23", new RuleHardCodeModel("接打电话监听", jsonObject24, "(extra_parameter_events in [32]) && (api_id in [100913])", "接打电话监听", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.24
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
            })), TuplesKt.to("strategyModel24", new RuleHardCodeModel("基站变更监听", jsonObject25, "(api_id in [100913]) && (extra_parameter_events in [1040])", "基站变更监听", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.25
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_events")));
                }
            })), TuplesKt.to("strategyModel25", new RuleHardCodeModel("OAID(content)", jsonObject26, "(extra_parameter_authority in [\"com.vivo.vms.IdProvider\",\"com.meizu.flyme.openidsdk\",\"cn.nubia.identity\"]) && (api_id in [240004,240016])", "OAID(content)", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.26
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_authority")));
                }
            })), TuplesKt.to("strategyModel26", new RuleHardCodeModel("浏览记录", jsonObject27, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"browser\",\"com.android.chrome.browser\"])", "浏览记录", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.27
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_authority")));
                }
            })), TuplesKt.to("strategyModel27", new RuleHardCodeModel("短信", jsonObject28, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"sms\",\"mms\"])", "短信", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.28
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_authority")));
                }
            })), TuplesKt.to("strategyModel28", new RuleHardCodeModel("通话记录", jsonObject29, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"call_log\"])", "通话记录", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.29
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
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_authority")));
                }
            })), TuplesKt.to("strategyModel29", new RuleHardCodeModel("日程", jsonObject30, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"com.android.calendar\"])", "日程", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.30
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf17;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_authority")));
                }
            })), TuplesKt.to("strategyModel30", new RuleHardCodeModel("图库", jsonObject31, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"media\"])", "图库", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.31
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf18;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_authority")));
                }
            })), TuplesKt.to("strategyModel31", new RuleHardCodeModel("联系人", jsonObject32, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"com.android.contacts\"])", "联系人", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.32
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf19;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_authority")));
                }
            })), TuplesKt.to("strategyModel32", new RuleHardCodeModel("权限申请", jsonObject33, "(api_id in [102600,102601]) && (extra_parameter_permissions in [\"android.permission.ACCESS_COARSE_LOCATION\",\"android.permission.ACCESS_FINE_LOCATION\",\"android.permission.BLUETOOTH\",\"android.permission.READ_PHONE_STATE\",\"android.permission.RECORD_AUDIO\",\"android.permission.CAMERA\",\"android.permission.READ_CONTACTS\",\"android.permission.WRITE_CONTACTS\",\"android.permission.READ_CALL_LOG\",\"android.permission.READ_SMS\",\"android.permission.READ_EXTERNAL_STORAGE\",\"android.permission.WRITE_EXTERNAL_STORAGE\",\"android.permission.READ_CALENDAR\",\"android.permission.WRITE_CALL_LOG\"])", "权限申请", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.33
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf20;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("extra_parameter_permissions")));
                }
            })), TuplesKt.to("strategyModel33", new RuleHardCodeModel("录屏管控", jsonObject34, "(api_id in [102100,102101,102102,102103,102104,102105])", "录屏管控", (AnonymousClass34) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.34
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel34", new RuleHardCodeModel("浏览器历史记录管控", jsonObject35, "(data_types isIntersect [\"bookmark\"])", "浏览器历史记录管控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.35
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf21));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel35", new RuleHardCodeModel("剪切板读管控上报", jsonObject36, "(api_id in [101803,101804])", "剪切板读管控上报", (AnonymousClass36) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.36
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel36", new RuleHardCodeModel("WIFI信息获取管控", jsonObject37, "(api_id in [101001,102301])", "WIFI信息获取管控", (AnonymousClass37) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.37
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel37", new RuleHardCodeModel("位置-使用定位信息管控（GPS、基站等定位相关API集合）", jsonObject38, "(api_id in [100900,100901,100902,100903,100904,100905,100906,100907,100908,100909,100910,100911,100912,100000,100001,100002,100003,100004,100012])", "位置-使用定位信息管控（GPS、基站等定位相关API集合）", (AnonymousClass38) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.38
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel38", new RuleHardCodeModel("账户权限", jsonObject39, "(api_id in [102500,102501,102502,102503,102504])", "账户权限", (AnonymousClass39) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.39
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel39", new RuleHardCodeModel("账户权限(隐私弹窗前)", jsonObject40, "(api_id in [102503,102504])", "账户权限(隐私弹窗前)", (AnonymousClass40) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.40
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel40", new RuleHardCodeModel("网络状态权限(青少年模式)", jsonObject41, "(api_id in [102016,102017,100913,100016])", "网络状态权限(青少年模式)", (AnonymousClass41) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.41
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel41", new RuleHardCodeModel("传感器权限", jsonObject42, "(api_id in [100700])", "传感器权限", (AnonymousClass42) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.42
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel42", new RuleHardCodeModel("地理位置权限(青少年模式)", jsonObject43, "(api_id in [102301,100901,100902,100903,100904,100905,100906,100907,100908,100909,100910,100911,100912,101001,102300,100001,100002,100000,100012,100013,100900])", "地理位置权限(青少年模式)", (AnonymousClass43) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.43
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel43", new RuleHardCodeModel("WIFI信息获取管控-严格", jsonObject44, "(api_id in [102300,102302])", "WIFI信息获取管控-严格", (AnonymousClass44) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.44
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel44", new RuleHardCodeModel("其他权限", jsonObject45, "(api_id in [102600,102601])", "其他权限", (AnonymousClass45) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.45
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel45", new RuleHardCodeModel("剪切板频控", jsonObject46, "(data_types isIntersect [\"clipboard\"])", "剪切板频控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.46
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf22));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel46", new RuleHardCodeModel("设备信息频控", jsonObject47, "(data_types isIntersect [\"device_info\"])", "设备信息频控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.47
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
            })), TuplesKt.to("strategyModel47", new RuleHardCodeModel("地理位置频控", jsonObject48, "(api_id != 102301) && (data_types isIntersect [\"location\"])", "地理位置频控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.48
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
                        objExecute = operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf3));
                    } else {
                        objExecute = null;
                    }
                    Intrinsics.checkNotNull(objExecute, "null cannot be cast to non-null type kotlin.Boolean");
                    return objExecute;
                }
            })), TuplesKt.to("strategyModel48", new RuleHardCodeModel("相机权限", jsonObject49, "(api_id in [100100,100206])", "相机权限", (AnonymousClass49) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.49
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel49", new RuleHardCodeModel("麦克风权限", jsonObject50, "(api_id in [100400,100500,100502])", "麦克风权限", (AnonymousClass50) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.50
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel50", new RuleHardCodeModel("配对型权限", jsonObject51, "(data_types isIntersect [\"video\",\"audio\"])", "配对型权限", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.51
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf24));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel51", new RuleHardCodeModel("设备信息权限", jsonObject52, "(api_id in [101600,101601,101602,101500,100014,100015,101700,101701])", "设备信息权限", (AnonymousClass52) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.52
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("strategyModel52", new RuleHardCodeModel("地理位置权限", jsonObject53, "(api_id in [100012])", "地理位置权限", (AnonymousClass53) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategyMap$2.53
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })));
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.ApiControlGuard$policies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\"}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"setting", "personal_tab"});
            final List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"personal_tab", "setting"});
            Intrinsics.checkNotNull(jsonObject);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("ruleModel0", new RuleHardCodeModel("frequency_for_location", jsonObject, "(frequency(\"location\") == true)", "frequency_for_location", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$policies$2.1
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
            })), TuplesKt.to("ruleModel1", new RuleHardCodeModel("pair_not_close", jsonObject, "(is_pair_not_close == true)", "pair_not_close", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$policies$2.2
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
            })), TuplesKt.to("ruleModel2", new RuleHardCodeModel("frequency_for_clipboard", jsonObject, "(frequency(\"clipboard\") == true)", "frequency_for_clipboard", (AnonymousClass3) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$policies$2.3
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
            })), TuplesKt.to("ruleModel3", new RuleHardCodeModel("冷启静默规则", jsonObject, "(cold_launch_duration <= 60000) && (current_page in [\"setting\",\"personal_tab\"]) && ((cold_launch_duration - silent_mode_duration) <= 1000)", "code_launch_silient_mode", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$policies$2.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:12:0x002d A[PHI: r1
                  0x002d: PHI (r1v3 java.lang.Long) = (r1v2 java.lang.Long), (r1v14 java.lang.Long) binds: [B:5:0x0014, B:11:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:40:0x00bd  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r11) {
                    /*
                        r10 = this;
                        X.027W r11 = (X.C027W) r11
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                        java.lang.String r4 = "cold_launch_duration"
                        java.lang.Object r1 = r11.getValue(r4)
                        boolean r0 = r1 instanceof java.lang.Long
                        r2 = 0
                        if (r0 == 0) goto Lc3
                        java.lang.Long r1 = (java.lang.Long) r1
                    L14:
                        if (r1 != 0) goto L2d
                        java.lang.Object r1 = r11.getValue(r4)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto Lbf
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto Lbf
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r1 = java.lang.Long.valueOf(r0)
                        if (r1 == 0) goto Lbf
                    L2d:
                        long r7 = r1.longValue()
                    L31:
                        r5 = 60000(0xea60, double:2.9644E-319)
                        int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
                        r9 = 1
                        r8 = 0
                        if (r0 > 0) goto Lbd
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "current_page"
                        java.lang.Object r0 = r11.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto Lbd
                        java.lang.String r7 = "-"
                        com.bytedance.ruler.base.interfaces.Operator r3 = r11.LIZ(r7)
                        java.lang.String r6 = "silent_mode_duration"
                        r5 = 2
                        if (r3 == 0) goto Lbb
                        java.lang.Object[] r1 = new java.lang.Object[r5]
                        java.lang.Object r0 = r11.getValue(r4)
                        r1[r8] = r0
                        java.lang.Object r0 = r11.getValue(r6)
                        r1[r9] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r1 = r3.execute(r0)
                    L70:
                        boolean r0 = r1 instanceof java.lang.Long
                        if (r0 == 0) goto L87
                        java.lang.Long r1 = (java.lang.Long) r1
                        if (r1 == 0) goto L87
                        long r3 = r1.longValue()
                    L7c:
                        r1 = 1000(0x3e8, double:4.94E-321)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 > 0) goto Lbd
                    L82:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r9)
                        return r0
                    L87:
                        com.bytedance.ruler.base.interfaces.Operator r3 = r11.LIZ(r7)
                        if (r3 == 0) goto La3
                        java.lang.Object[] r1 = new java.lang.Object[r5]
                        java.lang.Object r0 = r11.getValue(r4)
                        r1[r8] = r0
                        java.lang.Object r0 = r11.getValue(r6)
                        r1[r9] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r2 = r3.execute(r0)
                    La3:
                        boolean r0 = r2 instanceof java.lang.Integer
                        if (r0 == 0) goto L82
                        java.lang.Integer r2 = (java.lang.Integer) r2
                        if (r2 == 0) goto L82
                        int r0 = r2.intValue()
                        long r0 = (long) r0
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        if (r0 == 0) goto L82
                        long r3 = r0.longValue()
                        goto L7c
                    Lbb:
                        r1 = r2
                        goto L70
                    Lbd:
                        r9 = 0
                        goto L82
                    Lbf:
                        r7 = 0
                        goto L31
                    Lc3:
                        r1 = r2
                        goto L14
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlGuard$policies$2.AnonymousClass4.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel4", new RuleHardCodeModel("disable_for_background", jsonObject, "(enter_background_duration >= 31000) && (cold_launch_duration >= 30000)", "disable_for_background", (AnonymousClass5) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$policies$2.5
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
                        r1 = 31000(0x7918, double:1.5316E-319)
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlGuard$policies$2.AnonymousClass5.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel5", new RuleHardCodeModel("剪切板不满足 web-url 或者电话要求", jsonObject, "(detectPasteboardPatterns(\"url\") <= 0.0) && (detectPasteboardPatterns(\"phone\") <= 0.0)", "pasteboard_not_pattern_web_url_or_phone_number", (AnonymousClass6) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$policies$2.6
                /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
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
                        java.lang.String r6 = "detectPasteboardPatterns"
                        com.bytedance.ruler.base.interfaces.Func r2 = r8.getFunc(r6)
                        r1 = 0
                        if (r2 == 0) goto L5b
                        java.lang.String r0 = "url"
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                        java.lang.Object r2 = r2.execute(r0)
                    L1b:
                        boolean r0 = r2 instanceof java.lang.Double
                        if (r0 == 0) goto L59
                        java.lang.Double r2 = (java.lang.Double) r2
                    L21:
                        r4 = 0
                        if (r2 == 0) goto L56
                        double r2 = r2.doubleValue()
                    L29:
                        int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                        r3 = 1
                        if (r0 > 0) goto L54
                        com.bytedance.ruler.base.interfaces.Func r2 = r8.getFunc(r6)
                        if (r2 == 0) goto L3f
                        java.lang.String r0 = "phone"
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                        java.lang.Object r1 = r2.execute(r0)
                    L3f:
                        boolean r0 = r1 instanceof java.lang.Double
                        if (r0 == 0) goto L4f
                        java.lang.Double r1 = (java.lang.Double) r1
                        if (r1 == 0) goto L4f
                        double r1 = r1.doubleValue()
                        int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                        if (r0 > 0) goto L54
                    L4f:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
                        return r0
                    L54:
                        r3 = 0
                        goto L4f
                    L56:
                        r2 = 0
                        goto L29
                    L59:
                        r2 = r1
                        goto L21
                    L5b:
                        r2 = r1
                        goto L1b
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlGuard$policies$2.AnonymousClass6.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel6", new RuleHardCodeModel("剪切板非重复读取", jsonObject, "(clipboard_content_is_changed == true)", "pasteboard_none_repeat_read", (AnonymousClass7) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$policies$2.7
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("clipboard_content_is_changed");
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
            })), TuplesKt.to("ruleModel7", new RuleHardCodeModel("frequency_for_device_info", jsonObject, "(frequency(\"device_info\") == true)", "frequency_for_device", (AnonymousClass8) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$policies$2.8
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
            })), TuplesKt.to("ruleModel8", new RuleHardCodeModel("开屏禁用，调用", jsonObject, "(is_in_splash == true)", "disable_in_splash_report", (AnonymousClass9) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$policies$2.9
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
            })), TuplesKt.to("ruleModel9", new RuleHardCodeModel("disable_for_teen_mode", jsonObject, "(is_teen_mode == true)", "disable_for_teen_mode", (AnonymousClass10) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$policies$2.10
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
            })), TuplesKt.to("ruleModel10", new RuleHardCodeModel("剪切板重复读取", jsonObject, "(clipboard_content_is_changed == false)", "pasteboard_repeat_read", (AnonymousClass11) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$policies$2.11
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    boolean zBooleanValue;
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("clipboard_content_is_changed");
                    if ((value instanceof Boolean) && (bool = (Boolean) value) != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    return Boolean.valueOf(!zBooleanValue);
                }
            })), TuplesKt.to("ruleModel11", new RuleHardCodeModel("pair_delay_close", jsonObject, "(is_pair_delay_close == true)", "pair_delay_close", (AnonymousClass12) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$policies$2.12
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
            })), TuplesKt.to("ruleModel12", new RuleHardCodeModel("disable_for_privacy_alert", jsonObject, "(has_agreed_privacy == false)", "disable_for_privacy_alert", (AnonymousClass13) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$policies$2.13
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
            })), TuplesKt.to("ruleModel13", new RuleHardCodeModel("读取相册中的位置管控规则", jsonObject, "(enable_read_exif_location == false)", "read_exif_location", (AnonymousClass14) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$policies$2.14
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    boolean zBooleanValue;
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("enable_read_exif_location");
                    if ((value instanceof Boolean) && (bool = (Boolean) value) != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    return Boolean.valueOf(!zBooleanValue);
                }
            })), TuplesKt.to("ruleModel14", new RuleHardCodeModel("地理位置黑名单页面", jsonObject, "(current_page in [\"personal_tab\",\"setting\"])", "location_disable_in_specfic_page_mark", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$policies$2.15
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
                    return Boolean.valueOf(list.contains(it.getValue("current_page")));
                }
            })), TuplesKt.to("ruleModel15", new RuleHardCodeModel("disable_for_basic_mode", jsonObject, "(is_basic_mode == true)", "disable_for_basic_mode", (AnonymousClass16) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$policies$2.16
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
            })));
        }
    });
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((ApiControlGuard$strategies$2) new Function0<LinkedHashMap<String, ArrayList<String>>>() { // from class: com.bytedance.hardcode.ApiControlGuard$strategies$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, ArrayList<String>> invoke() {
            LinkedHashMap<String, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put("location_with_position", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9", "ruleModel4"));
            linkedHashMap.put("record_common", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("location_cold_launch_silent", CollectionsKt__CollectionsKt.arrayListOf("ruleModel3"));
            linkedHashMap.put("TelecomManager_getLine1Number", CollectionsKt__CollectionsKt.arrayListOf("ruleModel15", "ruleModel4"));
            linkedHashMap.put("device_info_strategy4", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12", "ruleModel15", "ruleModel4", "ruleModel9"));
            linkedHashMap.put("device_info_strategy5", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12", "ruleModel9"));
            linkedHashMap.put(UGCMonitor.TYPE_VIDEO, CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("device_info_strategy1", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12", "ruleModel15", "ruleModel9"));
            linkedHashMap.put("device_info_strategy3", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12", "ruleModel15", "ruleModel4"));
            linkedHashMap.put("bindservice_oaid", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12"));
            linkedHashMap.put("cmd_exec", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12", "ruleModel15"));
            linkedHashMap.put("exif_read_location", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12", "ruleModel15", "ruleModel13"));
            linkedHashMap.put("content_calendar", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12"));
            linkedHashMap.put("app_list_installed_app", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12", "ruleModel15"));
            linkedHashMap.put("content_album", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12"));
            linkedHashMap.put("base_station_listen", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12", "ruleModel15"));
            linkedHashMap.put("location_common", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12", "ruleModel15"));
            linkedHashMap.put("network", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12", "ruleModel15"));
            linkedHashMap.put("frequency_for_clipboard", CollectionsKt__CollectionsKt.arrayListOf("ruleModel2"));
            linkedHashMap.put("bookmark", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("getPackageInfo_report", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12"));
            linkedHashMap.put("permission_common", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12", "ruleModel15"));
            linkedHashMap.put("settings_oaid", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12"));
            linkedHashMap.put("video_disable_for_privacy_alert", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12"));
            linkedHashMap.put("account_privacy_alert", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12"));
            linkedHashMap.put("location_request", CollectionsKt__CollectionsKt.arrayListOf("ruleModel8", "ruleModel14"));
            linkedHashMap.put("device_info", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9"));
            linkedHashMap.put("clipboard", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4", "ruleModel5", "ruleModel10", "ruleModel6"));
            linkedHashMap.put("content_browser_history", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12"));
            linkedHashMap.put("location", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12", "ruleModel15"));
            linkedHashMap.put("wifi_strict", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9", "ruleModel4"));
            linkedHashMap.put("get_android_id", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12"));
            linkedHashMap.put("location_teen_mode", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9"));
            linkedHashMap.put("network_teen_mode", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9"));
            linkedHashMap.put("audio_common", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("for_background_report", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("content_oaid", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12"));
            linkedHashMap.put("content_calllog", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12"));
            linkedHashMap.put("frequency_for_location", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0"));
            linkedHashMap.put("gps_lat_lon", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12", "ruleModel15", "ruleModel4", "ruleModel14", "ruleModel3"));
            linkedHashMap.put("make_or_receive_telephony", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12"));
            linkedHashMap.put("aliyun_uuid", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12"));
            linkedHashMap.put("content_sms", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12"));
            linkedHashMap.put("pair", CollectionsKt__CollectionsKt.arrayListOf("ruleModel1", "ruleModel11"));
            linkedHashMap.put("frequency_for_device_info", CollectionsKt__CollectionsKt.arrayListOf("ruleModel7"));
            linkedHashMap.put("screen_record", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("permission_request", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12"));
            linkedHashMap.put("account", CollectionsKt__CollectionsKt.arrayListOf("ruleModel15", "ruleModel9", "ruleModel4"));
            linkedHashMap.put("content_contact", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12", "ruleModel15"));
            linkedHashMap.put("wifi", CollectionsKt__CollectionsKt.arrayListOf("ruleModel9"));
            linkedHashMap.put("motion", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12", "ruleModel15"));
            linkedHashMap.put("audio", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("other", CollectionsKt__CollectionsKt.arrayListOf("ruleModel12", "ruleModel4"));
            return linkedHashMap;
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy((ApiControlGuard$constPool$2) new Function0<LinkedHashMap<String, Object>>() { // from class: com.bytedance.hardcode.ApiControlGuard$constPool$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, Object> invoke() {
            return new LinkedHashMap<>();
        }
    });
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy((ApiControlGuard$fastSelectIds$2) new Function0<LinkedHashMap<Integer, ArrayList<String>>>() { // from class: com.bytedance.hardcode.ApiControlGuard$fastSelectIds$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<Integer, ArrayList<String>> invoke() {
            LinkedHashMap<Integer, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put(-1, CollectionsKt__CollectionsKt.arrayListOf("strategyModel6", "strategyModel9", "strategyModel12", "strategyModel17", "strategyModel34", "strategyModel45", "strategyModel46", "strategyModel47", "strategyModel50"));
            linkedHashMap.put(100000, CollectionsKt__CollectionsKt.arrayListOf("strategyModel7", "strategyModel37", "strategyModel42"));
            linkedHashMap.put(100001, CollectionsKt__CollectionsKt.arrayListOf("strategyModel7", "strategyModel37", "strategyModel42"));
            linkedHashMap.put(100002, CollectionsKt__CollectionsKt.arrayListOf("strategyModel7", "strategyModel37", "strategyModel42"));
            linkedHashMap.put(100003, CollectionsKt__CollectionsKt.arrayListOf("strategyModel7", "strategyModel37"));
            linkedHashMap.put(100004, CollectionsKt__CollectionsKt.arrayListOf("strategyModel7", "strategyModel37"));
            linkedHashMap.put(100005, CollectionsKt__CollectionsKt.arrayListOf("strategyModel7"));
            linkedHashMap.put(100006, CollectionsKt__CollectionsKt.arrayListOf("strategyModel7"));
            linkedHashMap.put(100007, CollectionsKt__CollectionsKt.arrayListOf("strategyModel7"));
            linkedHashMap.put(100009, CollectionsKt__CollectionsKt.arrayListOf("strategyModel7"));
            linkedHashMap.put(100010, CollectionsKt__CollectionsKt.arrayListOf("strategyModel7"));
            linkedHashMap.put(100011, CollectionsKt__CollectionsKt.arrayListOf("strategyModel7"));
            linkedHashMap.put(100012, CollectionsKt__CollectionsKt.arrayListOf("strategyModel7", "strategyModel37", "strategyModel42", "strategyModel52"));
            linkedHashMap.put(100013, CollectionsKt__CollectionsKt.arrayListOf("strategyModel42"));
            linkedHashMap.put(100014, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0", "strategyModel15", "strategyModel51"));
            linkedHashMap.put(100015, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0", "strategyModel15", "strategyModel51"));
            linkedHashMap.put(100016, CollectionsKt__CollectionsKt.arrayListOf("strategyModel15", "strategyModel40"));
            linkedHashMap.put(100019, CollectionsKt__CollectionsKt.arrayListOf("strategyModel2"));
            linkedHashMap.put(100020, CollectionsKt__CollectionsKt.arrayListOf("strategyModel2"));
            linkedHashMap.put(100021, CollectionsKt__CollectionsKt.arrayListOf("strategyModel2"));
            linkedHashMap.put(100022, CollectionsKt__CollectionsKt.arrayListOf("strategyModel2"));
            linkedHashMap.put(100023, CollectionsKt__CollectionsKt.arrayListOf("strategyModel2"));
            linkedHashMap.put(100025, CollectionsKt__CollectionsKt.arrayListOf("strategyModel13"));
            linkedHashMap.put(100027, CollectionsKt__CollectionsKt.arrayListOf("strategyModel10"));
            linkedHashMap.put(100028, CollectionsKt__CollectionsKt.arrayListOf("strategyModel10"));
            linkedHashMap.put(100051, CollectionsKt__CollectionsKt.arrayListOf("strategyModel2"));
            linkedHashMap.put(100053, CollectionsKt__CollectionsKt.arrayListOf("strategyModel2"));
            linkedHashMap.put(100054, CollectionsKt__CollectionsKt.arrayListOf("strategyModel2"));
            linkedHashMap.put(100100, CollectionsKt__CollectionsKt.arrayListOf("strategyModel48"));
            linkedHashMap.put(100200, CollectionsKt__CollectionsKt.arrayListOf("strategyModel4"));
            linkedHashMap.put(100206, CollectionsKt__CollectionsKt.arrayListOf("strategyModel48"));
            linkedHashMap.put(100400, CollectionsKt__CollectionsKt.arrayListOf("strategyModel16", "strategyModel49"));
            linkedHashMap.put(100500, CollectionsKt__CollectionsKt.arrayListOf("strategyModel49"));
            linkedHashMap.put(100502, CollectionsKt__CollectionsKt.arrayListOf("strategyModel11", "strategyModel49"));
            linkedHashMap.put(100700, CollectionsKt__CollectionsKt.arrayListOf("strategyModel41"));
            linkedHashMap.put(100702, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0", "strategyModel14"));
            linkedHashMap.put(100703, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0", "strategyModel14"));
            linkedHashMap.put(100704, CollectionsKt__CollectionsKt.arrayListOf("strategyModel14"));
            linkedHashMap.put(100718, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0"));
            linkedHashMap.put(100900, CollectionsKt__CollectionsKt.arrayListOf("strategyModel14", "strategyModel37", "strategyModel42"));
            linkedHashMap.put(100901, CollectionsKt__CollectionsKt.arrayListOf("strategyModel37", "strategyModel42"));
            linkedHashMap.put(100902, CollectionsKt__CollectionsKt.arrayListOf("strategyModel37", "strategyModel42"));
            linkedHashMap.put(100903, CollectionsKt__CollectionsKt.arrayListOf("strategyModel37", "strategyModel42"));
            linkedHashMap.put(100904, CollectionsKt__CollectionsKt.arrayListOf("strategyModel37", "strategyModel42"));
            linkedHashMap.put(100905, CollectionsKt__CollectionsKt.arrayListOf("strategyModel37", "strategyModel42"));
            linkedHashMap.put(100906, CollectionsKt__CollectionsKt.arrayListOf("strategyModel37", "strategyModel42"));
            linkedHashMap.put(100907, CollectionsKt__CollectionsKt.arrayListOf("strategyModel37", "strategyModel42"));
            linkedHashMap.put(100908, CollectionsKt__CollectionsKt.arrayListOf("strategyModel37", "strategyModel42"));
            linkedHashMap.put(100909, CollectionsKt__CollectionsKt.arrayListOf("strategyModel13", "strategyModel37", "strategyModel42"));
            linkedHashMap.put(100910, CollectionsKt__CollectionsKt.arrayListOf("strategyModel37", "strategyModel42"));
            linkedHashMap.put(100911, CollectionsKt__CollectionsKt.arrayListOf("strategyModel37", "strategyModel42"));
            linkedHashMap.put(100912, CollectionsKt__CollectionsKt.arrayListOf("strategyModel37", "strategyModel42"));
            linkedHashMap.put(100913, CollectionsKt__CollectionsKt.arrayListOf("strategyModel5", "strategyModel23", "strategyModel24", "strategyModel40"));
            linkedHashMap.put(101000, CollectionsKt__CollectionsKt.arrayListOf("strategyModel15"));
            linkedHashMap.put(101001, CollectionsKt__CollectionsKt.arrayListOf("strategyModel15", "strategyModel36", "strategyModel42"));
            linkedHashMap.put(101100, CollectionsKt__CollectionsKt.arrayListOf("strategyModel15"));
            linkedHashMap.put(101200, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0"));
            linkedHashMap.put(101304, CollectionsKt__CollectionsKt.arrayListOf("strategyModel15"));
            linkedHashMap.put(101305, CollectionsKt__CollectionsKt.arrayListOf("strategyModel8"));
            linkedHashMap.put(101309, CollectionsKt__CollectionsKt.arrayListOf("strategyModel15"));
            linkedHashMap.put(101312, CollectionsKt__CollectionsKt.arrayListOf("strategyModel1"));
            linkedHashMap.put(101400, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0", "strategyModel15"));
            linkedHashMap.put(101401, CollectionsKt__CollectionsKt.arrayListOf("strategyModel18"));
            linkedHashMap.put(101500, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0", "strategyModel15", "strategyModel51"));
            linkedHashMap.put(101600, CollectionsKt__CollectionsKt.arrayListOf("strategyModel15", "strategyModel51"));
            linkedHashMap.put(101601, CollectionsKt__CollectionsKt.arrayListOf("strategyModel15", "strategyModel51"));
            linkedHashMap.put(101602, CollectionsKt__CollectionsKt.arrayListOf("strategyModel51"));
            linkedHashMap.put(101604, CollectionsKt__CollectionsKt.arrayListOf("strategyModel19"));
            linkedHashMap.put(101700, CollectionsKt__CollectionsKt.arrayListOf("strategyModel15", "strategyModel51"));
            linkedHashMap.put(101701, CollectionsKt__CollectionsKt.arrayListOf("strategyModel15", "strategyModel51"));
            linkedHashMap.put(101803, CollectionsKt__CollectionsKt.arrayListOf("strategyModel35"));
            linkedHashMap.put(101804, CollectionsKt__CollectionsKt.arrayListOf("strategyModel35"));
            linkedHashMap.put(101900, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0"));
            linkedHashMap.put(102002, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0"));
            linkedHashMap.put(102003, CollectionsKt__CollectionsKt.arrayListOf("strategyModel21", "strategyModel22"));
            linkedHashMap.put(102004, CollectionsKt__CollectionsKt.arrayListOf("strategyModel21", "strategyModel22"));
            linkedHashMap.put(102012, CollectionsKt__CollectionsKt.arrayListOf("strategyModel3"));
            linkedHashMap.put(102015, CollectionsKt__CollectionsKt.arrayListOf("strategyModel15"));
            linkedHashMap.put(102016, CollectionsKt__CollectionsKt.arrayListOf("strategyModel40"));
            linkedHashMap.put(102017, CollectionsKt__CollectionsKt.arrayListOf("strategyModel40"));
            linkedHashMap.put(102100, CollectionsKt__CollectionsKt.arrayListOf("strategyModel33"));
            linkedHashMap.put(102101, CollectionsKt__CollectionsKt.arrayListOf("strategyModel33"));
            linkedHashMap.put(102102, CollectionsKt__CollectionsKt.arrayListOf("strategyModel33"));
            linkedHashMap.put(102103, CollectionsKt__CollectionsKt.arrayListOf("strategyModel33"));
            linkedHashMap.put(102104, CollectionsKt__CollectionsKt.arrayListOf("strategyModel33"));
            linkedHashMap.put(102105, CollectionsKt__CollectionsKt.arrayListOf("strategyModel33"));
            linkedHashMap.put(102300, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0", "strategyModel13", "strategyModel42", "strategyModel43"));
            linkedHashMap.put(102301, CollectionsKt__CollectionsKt.arrayListOf("strategyModel15", "strategyModel36", "strategyModel42"));
            linkedHashMap.put(102302, CollectionsKt__CollectionsKt.arrayListOf("strategyModel13", "strategyModel43"));
            linkedHashMap.put(102304, CollectionsKt__CollectionsKt.arrayListOf("strategyModel10"));
            linkedHashMap.put(102500, CollectionsKt__CollectionsKt.arrayListOf("strategyModel38"));
            linkedHashMap.put(102501, CollectionsKt__CollectionsKt.arrayListOf("strategyModel38"));
            linkedHashMap.put(102502, CollectionsKt__CollectionsKt.arrayListOf("strategyModel38"));
            linkedHashMap.put(102503, CollectionsKt__CollectionsKt.arrayListOf("strategyModel38", "strategyModel39"));
            linkedHashMap.put(102504, CollectionsKt__CollectionsKt.arrayListOf("strategyModel38", "strategyModel39"));
            linkedHashMap.put(102600, CollectionsKt__CollectionsKt.arrayListOf("strategyModel32", "strategyModel44"));
            linkedHashMap.put(102601, CollectionsKt__CollectionsKt.arrayListOf("strategyModel32", "strategyModel44"));
            linkedHashMap.put(102900, CollectionsKt__CollectionsKt.arrayListOf("strategyModel20"));
            linkedHashMap.put(240004, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0", "strategyModel25", "strategyModel26", "strategyModel27", "strategyModel28", "strategyModel29", "strategyModel30", "strategyModel31"));
            linkedHashMap.put(240016, CollectionsKt__CollectionsKt.arrayListOf("strategyModel25", "strategyModel26", "strategyModel27", "strategyModel28", "strategyModel29", "strategyModel30", "strategyModel31"));
            linkedHashMap.put(240020, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0"));
            return linkedHashMap;
        }
    });
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new Function0<ArrayList<RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"for_background_report\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"getPackageInfo_report\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"exif_read_location\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"TelecomManager_getLine1Number\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"video_disable_for_privacy_alert\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"network\"}", JsonObject.class);
            JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"location_cold_launch_silent\"}", JsonObject.class);
            JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"gps_lat_lon\"}", JsonObject.class);
            JsonObject jsonObject9 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"app_list_installed_app\"}", JsonObject.class);
            JsonObject jsonObject10 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"location_common\"}", JsonObject.class);
            JsonObject jsonObject11 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"device_info_strategy5\"}", JsonObject.class);
            JsonObject jsonObject12 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"record_common\"}", JsonObject.class);
            JsonObject jsonObject13 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"permission_common\"}", JsonObject.class);
            JsonObject jsonObject14 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"device_info_strategy4\"}", JsonObject.class);
            JsonObject jsonObject15 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"device_info_strategy3\"}", JsonObject.class);
            JsonObject jsonObject16 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"device_info_strategy1\"}", JsonObject.class);
            JsonObject jsonObject17 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"audio_common\"}", JsonObject.class);
            JsonObject jsonObject18 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"location_request\"}", JsonObject.class);
            JsonObject jsonObject19 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"bindservice_oaid\"}", JsonObject.class);
            JsonObject jsonObject20 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"aliyun_uuid\"}", JsonObject.class);
            JsonObject jsonObject21 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"cmd_exec\"}", JsonObject.class);
            JsonObject jsonObject22 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"get_android_id\"}", JsonObject.class);
            JsonObject jsonObject23 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"settings_oaid\"}", JsonObject.class);
            JsonObject jsonObject24 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"make_or_receive_telephony\"}", JsonObject.class);
            JsonObject jsonObject25 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"base_station_listen\"}", JsonObject.class);
            JsonObject jsonObject26 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"content_oaid\"}", JsonObject.class);
            JsonObject jsonObject27 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"content_browser_history\"}", JsonObject.class);
            JsonObject jsonObject28 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"content_sms\"}", JsonObject.class);
            JsonObject jsonObject29 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"content_calllog\"}", JsonObject.class);
            JsonObject jsonObject30 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"content_calendar\"}", JsonObject.class);
            JsonObject jsonObject31 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"content_album\"}", JsonObject.class);
            JsonObject jsonObject32 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"content_contact\"}", JsonObject.class);
            JsonObject jsonObject33 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"permission_request\"}", JsonObject.class);
            JsonObject jsonObject34 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"screen_record\"}", JsonObject.class);
            JsonObject jsonObject35 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"bookmark\"}", JsonObject.class);
            JsonObject jsonObject36 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"clipboard\"}", JsonObject.class);
            JsonObject jsonObject37 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"wifi\"}", JsonObject.class);
            JsonObject jsonObject38 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"location_with_position\"}", JsonObject.class);
            JsonObject jsonObject39 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"account\"}", JsonObject.class);
            JsonObject jsonObject40 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"account_privacy_alert\"}", JsonObject.class);
            JsonObject jsonObject41 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"network_teen_mode\"}", JsonObject.class);
            JsonObject jsonObject42 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"motion\"}", JsonObject.class);
            JsonObject jsonObject43 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"location_teen_mode\"}", JsonObject.class);
            JsonObject jsonObject44 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"wifi_strict\"}", JsonObject.class);
            JsonObject jsonObject45 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"other\"}", JsonObject.class);
            JsonObject jsonObject46 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"frequency_for_clipboard\"}", JsonObject.class);
            JsonObject jsonObject47 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"frequency_for_device_info\"}", JsonObject.class);
            JsonObject jsonObject48 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"frequency_for_location\"}", JsonObject.class);
            JsonObject jsonObject49 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"video\"}", JsonObject.class);
            JsonObject jsonObject50 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"audio\"}", JsonObject.class);
            JsonObject jsonObject51 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"pair\"}", JsonObject.class);
            JsonObject jsonObject52 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"device_info\"}", JsonObject.class);
            JsonObject jsonObject53 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZJ(), "{\"strategy\":\"location\"}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100718, 100703, 240020, 101400, 101900, 101200, 100015, 102300, 102002, 101500, 100014, 240020, 100702});
            final List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"media", "sms", "call_log"});
            final List listListOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100020, 100021, 100022, 100054});
            final List listListOf4 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"GPSLatitude", "GPSLongitude"});
            final List listListOf5 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100019, 100053, 100051});
            final List listListOf6 = CollectionsKt__CollectionsJVMKt.listOf(102012);
            final List listListOf7 = CollectionsKt__CollectionsJVMKt.listOf(100200);
            final List listListOf8 = CollectionsKt__CollectionsJVMKt.listOf("location");
            final List listListOf9 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100005, 100006, 100007, 100009, 100010, 100011, 100012, 100000, 100001, 100002, 100003, 100004});
            final List listListOf10 = CollectionsKt__CollectionsJVMKt.listOf("locationSDK_getLastKnowLocation");
            final List listListOf11 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100028, 100027, 102304});
            final List listListOf12 = CollectionsKt__CollectionsJVMKt.listOf(100502);
            final List listListOf13 = CollectionsKt__CollectionsJVMKt.listOf("EzPermission_requestPermission");
            final List listListOf14 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100025, 102302, 100909, 102300});
            final List listListOf15 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100900, 100703, 100702, 100704});
            final List listListOf16 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100015, 100014, 101701, 100016, 101500, 101400, 101601, 102015, 101700, 101100, 101001, 101000, 101304, 101309, 101600, 102301});
            final List listListOf17 = CollectionsKt__CollectionsJVMKt.listOf(100400);
            final List listListOf18 = CollectionsKt__CollectionsJVMKt.listOf("locationSDK");
            List listListOf19 = CollectionsKt__CollectionsJVMKt.listOf(101401);
            final List listListOf20 = CollectionsKt__CollectionsJVMKt.listOf("aliyun_uuid");
            final List listListOf21 = CollectionsKt__CollectionsJVMKt.listOf(101604);
            final List listListOf22 = CollectionsKt__CollectionsJVMKt.listOf(102900);
            final List listListOf23 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"pm list package", "pm list packages"});
            final List listListOf24 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102004, 102003});
            final List listListOf25 = CollectionsKt__CollectionsJVMKt.listOf("android_id");
            final List listListOf26 = CollectionsKt__CollectionsJVMKt.listOf("pps_oaid");
            final List listListOf27 = CollectionsKt__CollectionsJVMKt.listOf(32);
            final List listListOf28 = CollectionsKt__CollectionsJVMKt.listOf(100913);
            final List listListOf29 = CollectionsKt__CollectionsJVMKt.listOf(1040);
            final List listListOf30 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.vivo.vms.IdProvider", "com.meizu.flyme.openidsdk", "cn.nubia.identity"});
            final List listListOf31 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{240004, 240016});
            final List listListOf32 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"browser", "com.android.chrome.browser"});
            final List listListOf33 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"sms", "mms"});
            final List listListOf34 = CollectionsKt__CollectionsJVMKt.listOf("call_log");
            final List listListOf35 = CollectionsKt__CollectionsJVMKt.listOf("com.android.calendar");
            final List listListOf36 = CollectionsKt__CollectionsJVMKt.listOf("media");
            final List listListOf37 = CollectionsKt__CollectionsJVMKt.listOf("com.android.contacts");
            final List listListOf38 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102600, 102601});
            final List listListOf39 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.BLUETOOTH", "android.permission.READ_PHONE_STATE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA", "android.permission.READ_CONTACTS", "android.permission.WRITE_CONTACTS", "android.permission.READ_CALL_LOG", "android.permission.READ_SMS", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_CALENDAR", "android.permission.WRITE_CALL_LOG"});
            final List listListOf40 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102100, 102101, 102102, 102103, 102104, 102105});
            final List listListOf41 = CollectionsKt__CollectionsJVMKt.listOf("bookmark");
            final List listListOf42 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101803, 101804});
            final List listListOf43 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101001, 102301});
            final List listListOf44 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100900, 100901, 100902, 100903, 100904, 100905, 100906, 100907, 100908, 100909, 100910, 100911, 100912, 100000, 100001, 100002, 100003, 100004, 100012});
            final List listListOf45 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102500, 102501, 102502, 102503, 102504});
            final List listListOf46 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102503, 102504});
            final List listListOf47 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102016, 102017, 100913, 100016});
            final List listListOf48 = CollectionsKt__CollectionsJVMKt.listOf(100700);
            final List listListOf49 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102301, 100901, 100902, 100903, 100904, 100905, 100906, 100907, 100908, 100909, 100910, 100911, 100912, 101001, 102300, 100001, 100002, 100000, 100012, 100013, 100900});
            final List listListOf50 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{102300, 102302});
            final List listListOf51 = CollectionsKt__CollectionsJVMKt.listOf("clipboard");
            final List listListOf52 = CollectionsKt__CollectionsJVMKt.listOf("device_info");
            final List listListOf53 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100100, 100206});
            final List listListOf54 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{100400, 100500, 100502});
            final List listListOf55 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{UGCMonitor.TYPE_VIDEO, "audio"});
            final List listListOf56 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{101600, 101601, 101602, 101500, 100014, 100015, 101700, 101701});
            final List listListOf57 = CollectionsKt__CollectionsJVMKt.listOf(100012);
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
            Intrinsics.checkNotNull(jsonObject39);
            Intrinsics.checkNotNull(jsonObject40);
            Intrinsics.checkNotNull(jsonObject41);
            Intrinsics.checkNotNull(jsonObject42);
            Intrinsics.checkNotNull(jsonObject43);
            Intrinsics.checkNotNull(jsonObject44);
            Intrinsics.checkNotNull(jsonObject45);
            Intrinsics.checkNotNull(jsonObject46);
            Intrinsics.checkNotNull(jsonObject47);
            Intrinsics.checkNotNull(jsonObject48);
            Intrinsics.checkNotNull(jsonObject49);
            Intrinsics.checkNotNull(jsonObject50);
            Intrinsics.checkNotNull(jsonObject51);
            Intrinsics.checkNotNull(jsonObject52);
            Intrinsics.checkNotNull(jsonObject53);
            return CollectionsKt__CollectionsKt.arrayListOf(new RuleHardCodeModel("后台模式拦截专项", jsonObject, "(api_id in [100718,100703,240020,101400,101900,101200,100015,102300,102002,101500,100014,240020,100702]) || ((api_id == 240004) && (extra_parameter_authority in [\"media\",\"sms\",\"call_log\"]))", "后台模式拦截专项", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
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
                        java.lang.String r5 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r5)
                        java.lang.String r2 = "api_id"
                        java.lang.Object r0 = r8.getValue(r2)
                        boolean r0 = r1.contains(r0)
                        r6 = 1
                        if (r0 != 0) goto L44
                        java.lang.Object r1 = r8.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Long
                        if (r0 == 0) goto L49
                        java.lang.Long r1 = (java.lang.Long) r1
                        if (r1 == 0) goto L49
                        long r3 = r1.longValue()
                    L2c:
                        r1 = 240004(0x3a984, double:1.185777E-318)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 != 0) goto L65
                        java.util.List<java.lang.String> r1 = r3
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r5)
                        java.lang.String r0 = "extra_parameter_authority"
                        java.lang.Object r0 = r8.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L65
                    L44:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
                        return r0
                    L49:
                        java.lang.Object r1 = r8.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto L65
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto L65
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        if (r0 == 0) goto L65
                        long r3 = r0.longValue()
                        goto L2c
                    L65:
                        r6 = 0
                        goto L44
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("getPackageInfo", jsonObject2, "(api_id == 101312)", "getPackageInfo", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.2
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
                    if (jLongValue == 101312) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            }), new RuleHardCodeModel("相册位置信息", jsonObject3, "((api_id in [100020,100021,100022,100054]) && (extra_parameter_tag in [\"GPSLatitude\",\"GPSLongitude\"])) || (api_id in [100019,100053,100051]) || ((api_id == 100023) && (extra_parameter_key_code == 23))", "相册位置信息", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:20:0x0065 A[PHI: r2
                  0x0065: PHI (r2v4 java.lang.Long) = (r2v3 java.lang.Long), (r2v6 java.lang.Long) binds: [B:13:0x004c, B:19:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:38:0x00a7  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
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
                        java.lang.String r2 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r3 = "api_id"
                        java.lang.Object r0 = r7.getValue(r3)
                        boolean r0 = r1.contains(r0)
                        r5 = 1
                        if (r0 == 0) goto L32
                        java.util.List<java.lang.String> r1 = r3
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "extra_parameter_tag"
                        java.lang.Object r0 = r7.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L32
                    L2d:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
                        return r0
                    L32:
                        java.util.List<java.lang.Integer> r1 = r4
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.Object r0 = r7.getValue(r3)
                        boolean r0 = r1.contains(r0)
                        if (r0 != 0) goto L2d
                        java.lang.Object r2 = r7.getValue(r3)
                        boolean r1 = r2 instanceof java.lang.Long
                        r0 = 0
                        if (r1 == 0) goto La5
                        java.lang.Long r2 = (java.lang.Long) r2
                    L4c:
                        if (r2 != 0) goto L65
                        java.lang.Object r1 = r7.getValue(r3)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto La7
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto La7
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r2 = java.lang.Long.valueOf(r0)
                        if (r2 == 0) goto La7
                    L65:
                        long r3 = r2.longValue()
                        r1 = 100023(0x186b7, double:4.9418E-319)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 != 0) goto La7
                        java.lang.String r2 = "extra_parameter_key_code"
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Long
                        if (r0 == 0) goto L89
                        java.lang.Long r1 = (java.lang.Long) r1
                        if (r1 == 0) goto L89
                        long r3 = r1.longValue()
                    L82:
                        r1 = 23
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 != 0) goto La7
                        goto L2d
                    L89:
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto La7
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto La7
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        if (r0 == 0) goto La7
                        long r3 = r0.longValue()
                        goto L82
                    La5:
                        r2 = r0
                        goto L4c
                    La7:
                        r5 = 0
                        goto L2d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.AnonymousClass3.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("用户信息-本机号码", jsonObject4, "(api_id in [102012])", "用户信息-本机号码", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.4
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
            }), new RuleHardCodeModel("音视频-录像-隐私弹窗前", jsonObject5, "(api_id in [100200])", "音视频-录像-隐私弹窗前", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.5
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
            }), new RuleHardCodeModel("网络状态权限", jsonObject6, "(api_id == 100913)", "网络状态权限", (AnonymousClass6) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.6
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
            }), new RuleHardCodeModel("地理位置静默模式", jsonObject7, "(data_types isIntersect [\"location\"])", "地理位置静默模式", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.7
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf8));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("地理位置-经纬度", jsonObject8, "(api_id in [100005,100006,100007,100009,100010,100011,100012,100000,100001,100002,100003,100004])", "地理位置-经纬度", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.8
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
            }), new RuleHardCodeModel("应用信息-安装应用列表", jsonObject9, "(api_id == 101305)", "应用信息-安装应用列表", (AnonymousClass9) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.9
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
                    if (jLongValue == 101305) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            }), new RuleHardCodeModel("过滤特定情况，默认走 location", jsonObject10, "(entry_token in [\"locationSDK_getLastKnowLocation\"])", "过滤特定情况，默认走 location", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.10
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
            }), new RuleHardCodeModel("ip v4 v6 网络地址", jsonObject11, "(api_id in [100028,100027,102304])", "ip v4 v6 网络地址", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.11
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
            }), new RuleHardCodeModel("开启录制规则", jsonObject12, "(api_id in [100502])", "开启录制规则", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.12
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
            }), new RuleHardCodeModel("权限申请通用规则", jsonObject13, "(entry_token in [\"EzPermission_requestPermission\"])", "权限申请通用规则", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.13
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
            }), new RuleHardCodeModel("wifi信息", jsonObject14, "(api_id in [100025,102302,100909,102300])", "wifi信息", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.14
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
            }), new RuleHardCodeModel("传感器", jsonObject15, "(api_id in [100900,100703,100702,100704])", "传感器", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.15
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
            }), new RuleHardCodeModel("设备信息策略1命中条件", jsonObject16, "(api_id in [100015,100014,101701,100016,101500,101400,101601,102015,101700,101100,101001,101000,101304,101309,101600,102301])", "设备信息策略1命中条件", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.16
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
            }), new RuleHardCodeModel("音频通用规则(基本模式、后台调用)", jsonObject17, "(api_id in [100400])", "音频通用规则(基本模式、后台调用)", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.17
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
            }), new RuleHardCodeModel("请求地理位置有额外策略", jsonObject18, "(entry_datatypes isIntersect [\"locationSDK\"])", "请求地理位置有额外策略", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.18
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("entry_datatypes"), listListOf18));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("OAID(bindService)", jsonObject19, "((extra_parameter_action == \"com.uodis.opendevice.OPENIDS_SERVICE\") && (api_id in [101401])) || ((extra_parameter_package_name == \"com.heytap.openid\") && (extra_parameter_class_name == \"com.heytap.openid.IdentifyService\") && (api_id in [101401])) || ((extra_parameter_package_name == \"com.samsung.android.deviceidservice\") && (extra_parameter_class_name == \"com.samsung.android.deviceidservice.DeviceIdService\") && (api_id in [101401])) || ((extra_parameter_package_name == \"com.zui.deviceidservice\") && (extra_parameter_class_name == \"com.zui.deviceidservice.DeviceidService\") && (api_id in [101401])) || ((extra_parameter_action == \"com.asus.msa.action.ACCESS_DID\") && (extra_parameter_package_name == \"com.asus.msa.SupplementaryDID\") && (extra_parameter_class_name == \"com.asus.msa.SupplementaryDID.SupplementaryDIDService\") && (api_id in [101401])) || ((extra_parameter_package_name == \"com.coolpad.deviceidsupport\") && (extra_parameter_class_name == \"com.coolpad.deviceidsupport.DeviceIdService\") && (api_id in [101401])) || ((extra_parameter_action == \"com.bun.msa.action.bindto.service\") && (extra_parameter_package_name == \"com.mdid.msa\") && (extra_parameter_class_name == \"com.mdid.msa.service.MsaIdService\") && (api_id in [101401]))", "OAID(bindService)", new ALambdaS894S0100000_10(listListOf19, (List<Integer>) 12)), new RuleHardCodeModel("aliyun uuid管控", jsonObject20, "(extra_parameter_key in [\"aliyun_uuid\"]) && (api_id in [101604])", "aliyun uuid管控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.20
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
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r2 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "extra_parameter_key"
                        java.lang.Object r0 = r4.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L32
                        java.util.List<java.lang.Integer> r1 = r3
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "api_id"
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.AnonymousClass20.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("应用安装列表——命令行", jsonObject21, "(api_id in [102900]) && (extra_parameter_cmd in [\"pm list package\",\"pm list packages\"])", "应用安装列表——命令行", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.21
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
                        java.lang.String r0 = "extra_parameter_cmd"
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.AnonymousClass21.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("android_id", jsonObject22, "(api_id in [102004,102003]) && (extra_parameter_key in [\"android_id\"])", "android_id", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.22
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.AnonymousClass22.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("OAID(Settings)", jsonObject23, "(api_id in [102004,102003]) && (extra_parameter_key in [\"pps_oaid\"])", "OAID(Settings)", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.23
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.AnonymousClass23.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("接打电话监听", jsonObject24, "(extra_parameter_events in [32]) && (api_id in [100913])", "接打电话监听", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.24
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
                        java.lang.String r0 = "extra_parameter_events"
                        java.lang.Object r0 = r4.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L32
                        java.util.List<java.lang.Integer> r1 = r3
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "api_id"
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.AnonymousClass24.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("基站变更监听", jsonObject25, "(api_id in [100913]) && (extra_parameter_events in [1040])", "基站变更监听", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.25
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.AnonymousClass25.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("OAID(content)", jsonObject26, "(extra_parameter_authority in [\"com.vivo.vms.IdProvider\",\"com.meizu.flyme.openidsdk\",\"cn.nubia.identity\"]) && (api_id in [240004,240016])", "OAID(content)", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.26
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
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r2 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "extra_parameter_authority"
                        java.lang.Object r0 = r4.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L32
                        java.util.List<java.lang.Integer> r1 = r3
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "api_id"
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.AnonymousClass26.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("浏览记录", jsonObject27, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"browser\",\"com.android.chrome.browser\"])", "浏览记录", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.27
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.AnonymousClass27.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("短信", jsonObject28, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"sms\",\"mms\"])", "短信", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.28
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.AnonymousClass28.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("通话记录", jsonObject29, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"call_log\"])", "通话记录", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.29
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.AnonymousClass29.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("日程", jsonObject30, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"com.android.calendar\"])", "日程", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.30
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.AnonymousClass30.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("图库", jsonObject31, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"media\"])", "图库", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.31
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.AnonymousClass31.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("联系人", jsonObject32, "(api_id in [240004,240016]) && (extra_parameter_authority in [\"com.android.contacts\"])", "联系人", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.32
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.AnonymousClass32.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("权限申请", jsonObject33, "(api_id in [102600,102601]) && (extra_parameter_permissions in [\"android.permission.ACCESS_COARSE_LOCATION\",\"android.permission.ACCESS_FINE_LOCATION\",\"android.permission.BLUETOOTH\",\"android.permission.READ_PHONE_STATE\",\"android.permission.RECORD_AUDIO\",\"android.permission.CAMERA\",\"android.permission.READ_CONTACTS\",\"android.permission.WRITE_CONTACTS\",\"android.permission.READ_CALL_LOG\",\"android.permission.READ_SMS\",\"android.permission.READ_EXTERNAL_STORAGE\",\"android.permission.WRITE_EXTERNAL_STORAGE\",\"android.permission.READ_CALENDAR\",\"android.permission.WRITE_CALL_LOG\"])", "权限申请", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.33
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.AnonymousClass33.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("录屏管控", jsonObject34, "(api_id in [102100,102101,102102,102103,102104,102105])", "录屏管控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.34
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf40;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("浏览器历史记录管控", jsonObject35, "(data_types isIntersect [\"bookmark\"])", "浏览器历史记录管控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.35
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf41));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("剪切板读管控上报", jsonObject36, "(api_id in [101803,101804])", "剪切板读管控上报", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.36
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf42;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("WIFI信息获取管控", jsonObject37, "(api_id in [101001,102301])", "WIFI信息获取管控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.37
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf43;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("位置-使用定位信息管控（GPS、基站等定位相关API集合）", jsonObject38, "(api_id in [100900,100901,100902,100903,100904,100905,100906,100907,100908,100909,100910,100911,100912,100000,100001,100002,100003,100004,100012])", "位置-使用定位信息管控（GPS、基站等定位相关API集合）", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.38
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf44;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("账户权限", jsonObject39, "(api_id in [102500,102501,102502,102503,102504])", "账户权限", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.39
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf45;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("账户权限(隐私弹窗前)", jsonObject40, "(api_id in [102503,102504])", "账户权限(隐私弹窗前)", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.40
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf46;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("网络状态权限(青少年模式)", jsonObject41, "(api_id in [102016,102017,100913,100016])", "网络状态权限(青少年模式)", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.41
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf47;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("传感器权限", jsonObject42, "(api_id in [100700])", "传感器权限", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.42
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf48;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("地理位置权限(青少年模式)", jsonObject43, "(api_id in [102301,100901,100902,100903,100904,100905,100906,100907,100908,100909,100910,100911,100912,101001,102300,100001,100002,100000,100012,100013,100900])", "地理位置权限(青少年模式)", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.43
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf49;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("WIFI信息获取管控-严格", jsonObject44, "(api_id in [102300,102302])", "WIFI信息获取管控-严格", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.44
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf50;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("其他权限", jsonObject45, "(api_id in [102600,102601])", "其他权限", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.45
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
            }), new RuleHardCodeModel("剪切板频控", jsonObject46, "(data_types isIntersect [\"clipboard\"])", "剪切板频控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.46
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf51));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("设备信息频控", jsonObject47, "(data_types isIntersect [\"device_info\"])", "设备信息频控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.47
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf52));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("地理位置频控", jsonObject48, "(api_id != 102301) && (data_types isIntersect [\"location\"])", "地理位置频控", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.48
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.AnonymousClass48.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("相机权限", jsonObject49, "(api_id in [100100,100206])", "相机权限", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.49
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf53;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("麦克风权限", jsonObject50, "(api_id in [100400,100500,100502])", "麦克风权限", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.50
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf54;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("配对型权限", jsonObject51, "(data_types isIntersect [\"video\",\"audio\"])", "配对型权限", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.51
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("data_types"), listListOf55));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("设备信息权限", jsonObject52, "(api_id in [101600,101601,101602,101500,100014,100015,101700,101701])", "设备信息权限", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.52
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf56;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("api_id")));
                }
            }), new RuleHardCodeModel("地理位置权限", jsonObject53, "(api_id in [100012])", "地理位置权限", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ApiControlGuard$ruleHardCodeModelList$2.53
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<Integer> list = listListOf57;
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
        return "b503cdb32acb424f66fc8fa244bc0a52";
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
