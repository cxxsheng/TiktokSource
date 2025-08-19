package com.bytedance.timon.ruler.hardcode;

import X.C027W;
import X.C029I;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ruler.base.models.RuleHardCodeModel;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public final class NetworkCommonParamsHardCodeValidator extends C029I {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(97));
    public final Gson LIZIZ = new Gson();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((NetworkCommonParamsHardCodeValidator$pattern0$2) new Function0<List<? extends Pattern>>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$pattern0$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Pattern> invoke() {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/luckycat/crossover/v\\w+/ack_install", "/luckycat/crossover/v\\w+/ack_time", "/luckycat/crossover/v\\w+/reack_install"});
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) it.next()));
            }
            return arrayList;
        }
    });
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((NetworkCommonParamsHardCodeValidator$pattern1$2) new Function0<List<? extends Pattern>>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$pattern1$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Pattern> invoke() {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/2/article/information/\\w+", "/2/article/slow_information/\\w+", "/2/comment/v\\w+/digg_reply", "/2/data/v\\w+/comment_action", "/api/2/comment/v\\w+/delete_reply", "/api/2/comment/v\\w+/digg_reply", "/api/2/data/v\\w+/comment_action", "/api/pc/2/comment/v\\w+/digg_reply", "/browser/2/comment/v\\w+/digg_reply", "/browser/2/data/v\\w+/comment_action", "/video/app/stream/v\\w+"});
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) it.next()));
            }
            return arrayList;
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy((NetworkCommonParamsHardCodeValidator$pattern2$2) new Function0<List<? extends Pattern>>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$pattern2$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Pattern> invoke() {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/motor/stream/api/news/feed/motor/\\w+", "/motor/stream/api/news/feed/web/\\w+", "/motor/stream_entrance/get_feed/\\w+", "/motor/stream_entrance/get_feed_pc/\\w+"});
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) it.next()));
            }
            return arrayList;
        }
    });
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy((NetworkCommonParamsHardCodeValidator$pattern3$2) new Function0<List<? extends Pattern>>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$pattern3$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Pattern> invoke() {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/2/article/v\\w+/stream", "/api/2/article/v\\w+/stream", "/api/event/user_clean_profile/v\\w+", "/api/feed/\\w+/\\w+", "/api/feed_backflow/profile_share/\\w+", "/api/news/feed/v\\w+"});
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) it.next()));
            }
            return arrayList;
        }
    });
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy((NetworkCommonParamsHardCodeValidator$pattern4$2) new Function0<List<? extends Pattern>>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$pattern4$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Pattern> invoke() {
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf("/api/ad/splash/\\w+/v\\w+");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) it.next()));
            }
            return arrayList;
        }
    });
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy((NetworkCommonParamsHardCodeValidator$pattern5$2) new Function0<List<? extends Pattern>>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$pattern5$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Pattern> invoke() {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/user/profile/activity/tc/recommend/login_list", "/user/switch_account/filter_user", "/user/vcd/authorize", "/user/weekly_report/data", "/user/weekly_report/delkey", "/user/weekly_report/index", "/user/weekly_report/push", "/user/weekly_report/share"});
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) it.next()));
            }
            return arrayList;
        }
    });
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy((NetworkCommonParamsHardCodeValidator$pattern6$2) new Function0<List<? extends Pattern>>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$pattern6$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Pattern> invoke() {
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf("/api/ad/v\\w+/inspire");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) it.next()));
            }
            return arrayList;
        }
    });
    public final List<String> LJIIIZ = CollectionsKt__CollectionsJVMKt.listOf("zlink.toutiao.com");
    public final List<String> LJIIJ = CollectionsKt__CollectionsJVMKt.listOf("z-qishui.activity");
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(new Function0<HashMap<String, List<? extends RuleHardCodeModel>>>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$strategies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HashMap<String, List<? extends RuleHardCodeModel>> invoke() {
            JsonObject json0 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"rm\",\"params\":[\"aliyun_uuid\",\"mac_address\",\"oaid\"]}", JsonObject.class);
            NetworkCommonParamsHardCodeValidator$strategies$2$model0$1 networkCommonParamsHardCodeValidator$strategies$2$model0$1 = (NetworkCommonParamsHardCodeValidator$strategies$2$model0$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$strategies$2$model0$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return true;
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json0, "json0");
            RuleHardCodeModel ruleHardCodeModel = new RuleHardCodeModel("disable_aliyun_uuid_mac_address_oaid", json0, networkCommonParamsHardCodeValidator$strategies$2$model0$1);
            JsonObject json1 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"rm\",\"params\":[\"aliyun_uuid\",\"uuid\"]}", JsonObject.class);
            NetworkCommonParamsHardCodeValidator$strategies$2$model1$1 networkCommonParamsHardCodeValidator$strategies$2$model1$1 = (NetworkCommonParamsHardCodeValidator$strategies$2$model1$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$strategies$2$model1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return true;
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json1, "json1");
            RuleHardCodeModel ruleHardCodeModel2 = new RuleHardCodeModel("disable_aliyun_uuid_uuid", json1, networkCommonParamsHardCodeValidator$strategies$2$model1$1);
            JsonObject json2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"mark\",\"params\":[\"uuid\",\"oaid\"]}", JsonObject.class);
            NetworkCommonParamsHardCodeValidator$strategies$2$model2$1 networkCommonParamsHardCodeValidator$strategies$2$model2$1 = (NetworkCommonParamsHardCodeValidator$strategies$2$model2$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$strategies$2$model2$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return true;
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json2, "json2");
            RuleHardCodeModel ruleHardCodeModel3 = new RuleHardCodeModel("rule_disable_oaid_uuid_mark", json2, networkCommonParamsHardCodeValidator$strategies$2$model2$1);
            JsonObject json3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"rm\",\"params\":[\"aliyun_uuid\",\"mac_address\"]}", JsonObject.class);
            NetworkCommonParamsHardCodeValidator$strategies$2$model3$1 networkCommonParamsHardCodeValidator$strategies$2$model3$1 = (NetworkCommonParamsHardCodeValidator$strategies$2$model3$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$strategies$2$model3$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return true;
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json3, "json3");
            RuleHardCodeModel ruleHardCodeModel4 = new RuleHardCodeModel("disable_aliyun_uuid_mac_address", json3, networkCommonParamsHardCodeValidator$strategies$2$model3$1);
            JsonObject json4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"rm\",\"params\":[\"imei\",\"mac_address\",\"uuid\",\"device_id\"]}", JsonObject.class);
            NetworkCommonParamsHardCodeValidator$strategies$2$model4$1 networkCommonParamsHardCodeValidator$strategies$2$model4$1 = (NetworkCommonParamsHardCodeValidator$strategies$2$model4$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$strategies$2$model4$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("is_basic_mode"), Boolean.TRUE));
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json4, "json4");
            RuleHardCodeModel ruleHardCodeModel5 = new RuleHardCodeModel("disable_in_basic_mode", json4, networkCommonParamsHardCodeValidator$strategies$2$model4$1);
            JsonObject json5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"rm\",\"params\":[\"aliyun_uuid\"]}", JsonObject.class);
            NetworkCommonParamsHardCodeValidator$strategies$2$model5$1 networkCommonParamsHardCodeValidator$strategies$2$model5$1 = (NetworkCommonParamsHardCodeValidator$strategies$2$model5$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$strategies$2$model5$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return true;
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json5, "json5");
            RuleHardCodeModel ruleHardCodeModel6 = new RuleHardCodeModel("disable_aliyun_uuid", json5, networkCommonParamsHardCodeValidator$strategies$2$model5$1);
            JsonObject json6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"rm\",\"params\":[\"aliyun_uuid\",\"mac_address\",\"openudid\"]}", JsonObject.class);
            NetworkCommonParamsHardCodeValidator$strategies$2$model6$1 networkCommonParamsHardCodeValidator$strategies$2$model6$1 = (NetworkCommonParamsHardCodeValidator$strategies$2$model6$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$strategies$2$model6$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return true;
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json6, "json6");
            RuleHardCodeModel ruleHardCodeModel7 = new RuleHardCodeModel("disable_aliyun_uuid_mac_address_openudid", json6, networkCommonParamsHardCodeValidator$strategies$2$model6$1);
            JsonObject json7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"rm\",\"params\":[\"aliyun_uuid\",\"oaid\"]}", JsonObject.class);
            NetworkCommonParamsHardCodeValidator$strategies$2$model7$1 networkCommonParamsHardCodeValidator$strategies$2$model7$1 = (NetworkCommonParamsHardCodeValidator$strategies$2$model7$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$strategies$2$model7$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return true;
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json7, "json7");
            RuleHardCodeModel ruleHardCodeModel8 = new RuleHardCodeModel("disable_aliyun_uuid_oaid", json7, networkCommonParamsHardCodeValidator$strategies$2$model7$1);
            JsonObject json8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"mark\",\"params\":[\"uuid\"]}", JsonObject.class);
            NetworkCommonParamsHardCodeValidator$strategies$2$model8$1 networkCommonParamsHardCodeValidator$strategies$2$model8$1 = (NetworkCommonParamsHardCodeValidator$strategies$2$model8$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$strategies$2$model8$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return true;
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json8, "json8");
            RuleHardCodeModel ruleHardCodeModel9 = new RuleHardCodeModel("rule_disable_uuid_mark", json8, networkCommonParamsHardCodeValidator$strategies$2$model8$1);
            JsonObject json9 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"rm\",\"params\":[\"aliyun_uuid\",\"mac_address\",\"oaid\",\"openudid\"]}", JsonObject.class);
            NetworkCommonParamsHardCodeValidator$strategies$2$model9$1 networkCommonParamsHardCodeValidator$strategies$2$model9$1 = (NetworkCommonParamsHardCodeValidator$strategies$2$model9$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$strategies$2$model9$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return true;
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json9, "json9");
            RuleHardCodeModel ruleHardCodeModel10 = new RuleHardCodeModel("disable_aliyun_uuid_mac_address_oaid_openudid", json9, networkCommonParamsHardCodeValidator$strategies$2$model9$1);
            JsonObject json10 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"rm\",\"params\":[]}", JsonObject.class);
            NetworkCommonParamsHardCodeValidator$strategies$2$model10$1 networkCommonParamsHardCodeValidator$strategies$2$model10$1 = (NetworkCommonParamsHardCodeValidator$strategies$2$model10$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$strategies$2$model10$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return true;
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json10, "json10");
            RuleHardCodeModel ruleHardCodeModel11 = new RuleHardCodeModel("disable_none", json10, networkCommonParamsHardCodeValidator$strategies$2$model10$1);
            JsonObject json11 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"rm\",\"params\":[\"aliyun_uuid\",\"mac_address\",\"oaid\",\"uuid\"]}", JsonObject.class);
            NetworkCommonParamsHardCodeValidator$strategies$2$model11$1 networkCommonParamsHardCodeValidator$strategies$2$model11$1 = (NetworkCommonParamsHardCodeValidator$strategies$2$model11$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$strategies$2$model11$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return true;
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json11, "json11");
            RuleHardCodeModel ruleHardCodeModel12 = new RuleHardCodeModel("disable_aliyun_uuid_mac_address_oaid_uuid", json11, networkCommonParamsHardCodeValidator$strategies$2$model11$1);
            JsonObject json12 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"rm\",\"params\":[\"aliyun_uuid\",\"mac_address\",\"uuid\"]}", JsonObject.class);
            NetworkCommonParamsHardCodeValidator$strategies$2$model12$1 networkCommonParamsHardCodeValidator$strategies$2$model12$1 = (NetworkCommonParamsHardCodeValidator$strategies$2$model12$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$strategies$2$model12$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return true;
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json12, "json12");
            RuleHardCodeModel ruleHardCodeModel13 = new RuleHardCodeModel("disable_aliyun_uuid_mac_address_uuid", json12, networkCommonParamsHardCodeValidator$strategies$2$model12$1);
            JsonObject json13 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"rm\",\"params\":[\"mac_address\"]}", JsonObject.class);
            NetworkCommonParamsHardCodeValidator$strategies$2$model13$1 networkCommonParamsHardCodeValidator$strategies$2$model13$1 = (NetworkCommonParamsHardCodeValidator$strategies$2$model13$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$strategies$2$model13$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return true;
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json13, "json13");
            RuleHardCodeModel ruleHardCodeModel14 = new RuleHardCodeModel("disable_mac_address", json13, networkCommonParamsHardCodeValidator$strategies$2$model13$1);
            JsonObject json14 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"rm\",\"params\":[\"aliyun_uuid\",\"mac_address\",\"oaid\",\"openudid\",\"uuid\"]}", JsonObject.class);
            NetworkCommonParamsHardCodeValidator$strategies$2$model14$1 networkCommonParamsHardCodeValidator$strategies$2$model14$1 = (NetworkCommonParamsHardCodeValidator$strategies$2$model14$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$strategies$2$model14$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return true;
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json14, "json14");
            RuleHardCodeModel ruleHardCodeModel15 = new RuleHardCodeModel("disable_all_l0", json14, networkCommonParamsHardCodeValidator$strategies$2$model14$1);
            JsonObject json15 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"mark\",\"params\":[\"imei\",\"mac_address\",\"openudid\",\"uuid\",\"device_id\",\"locale\"]}", JsonObject.class);
            NetworkCommonParamsHardCodeValidator$strategies$2$model15$1 networkCommonParamsHardCodeValidator$strategies$2$model15$1 = (NetworkCommonParamsHardCodeValidator$strategies$2$model15$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$strategies$2$model15$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("has_agreed_privacy"), Boolean.FALSE));
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json15, "json15");
            RuleHardCodeModel ruleHardCodeModel16 = new RuleHardCodeModel("disable_for_privacy_alert", json15, networkCommonParamsHardCodeValidator$strategies$2$model15$1);
            JsonObject json16 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"rm\",\"params\":[\"oaid\"]}", JsonObject.class);
            NetworkCommonParamsHardCodeValidator$strategies$2$model16$1 networkCommonParamsHardCodeValidator$strategies$2$model16$1 = (NetworkCommonParamsHardCodeValidator$strategies$2$model16$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$strategies$2$model16$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return true;
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json16, "json16");
            RuleHardCodeModel ruleHardCodeModel17 = new RuleHardCodeModel("disable_oaid", json16, networkCommonParamsHardCodeValidator$strategies$2$model16$1);
            JsonObject json17 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"mark\",\"params\":[\"imei\",\"mac_address\",\"uuid\",\"device_id\"]}", JsonObject.class);
            NetworkCommonParamsHardCodeValidator$strategies$2$model17$1 networkCommonParamsHardCodeValidator$strategies$2$model17$1 = (NetworkCommonParamsHardCodeValidator$strategies$2$model17$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.NetworkCommonParamsHardCodeValidator$strategies$2$model17$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("is_teen_mode"), Boolean.TRUE));
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json17, "json17");
            RuleHardCodeModel ruleHardCodeModel18 = new RuleHardCodeModel("disable_in_teenmode", json17, networkCommonParamsHardCodeValidator$strategies$2$model17$1);
            HashMap<String, List<? extends RuleHardCodeModel>> map = new HashMap<>();
            map.put("disable_aliyun_uuid_mac_address_openudid_eq", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel7}));
            map.put("disable_aliyun_uuid_mac_address", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel4}));
            map.put("disable_none_match", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel11}));
            map.put("strategy_disable_uuid_mark", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel9}));
            map.put("disable_aliyun_uuid_eq", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel6}));
            map.put("disable_aliyun_uuid_uuid_eq", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel2}));
            map.put("strategy_disable_oaid_uuid_mark", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel3}));
            map.put("disable_aliyun_uuid_oaid_eq", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel8}));
            map.put("disable_aliyun_uuid_mac_address_openudid_match", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel7}));
            map.put("disable_aliyun_uuid_mac_address_oaid_openudid", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel10}));
            map.put("disable_aliyun_uuid_mac_address_oaid_uuid_eq", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel12}));
            map.put("disable_none_eq_host", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel11}));
            map.put("disable_aliyun_uuid_match", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel6}));
            map.put("disable_aliyun_uuid_mac_address_uuid_eq", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel13}));
            map.put("disable_aliyun_uuid_mac_address_uuid_match", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel13}));
            map.put("disable_none_eq", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel11}));
            map.put("disable_mac_address", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel14}));
            map.put("disable_all_l0", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel15));
            map.put("disable_aliyun_uuid_mac_address_oaid_match", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel}));
            map.put("disable_oaid", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel17}));
            map.put("disable_aliyun_uuid_mac_address_oaid_uuid_match", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel12}));
            map.put("disable_aliyun_uuid_mac_address_oaid_eq", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel16, ruleHardCodeModel5, ruleHardCodeModel18, ruleHardCodeModel}));
            return map;
        }
    });

    @Override // X.C029I
    public final boolean LIZ() {
        return false;
    }

    @Override // X.C029I
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.C029I
    public final Map<String, List<RuleHardCodeModel>> LIZJ() {
        return (Map) this.LJIIJJI.getValue();
    }

    @Override // X.C029I
    public final List LIZLLL(Map map) {
        Object obj = map.get(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        Object obj2 = map.get("host");
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        String str2 = (String) obj2;
        if (((Map) this.LIZ.getValue()).get(str) != null) {
            Object obj3 = ((Map) this.LIZ.getValue()).get(str);
            if (obj3 == null) {
                Intrinsics.throwNpe();
            }
            return CollectionsKt__CollectionsJVMKt.listOf(obj3);
        }
        Iterator it = ((List) this.LIZJ.getValue()).iterator();
        while (it.hasNext()) {
            if (((Pattern) it.next()).matcher(str).matches()) {
                return CollectionsKt__CollectionsJVMKt.listOf("disable_aliyun_uuid_mac_address_oaid_uuid_match");
            }
        }
        Iterator it2 = ((List) this.LIZLLL.getValue()).iterator();
        while (it2.hasNext()) {
            if (((Pattern) it2.next()).matcher(str).matches()) {
                return CollectionsKt__CollectionsJVMKt.listOf("disable_aliyun_uuid_mac_address_oaid_match");
            }
        }
        Iterator it3 = ((List) this.LJ.getValue()).iterator();
        while (it3.hasNext()) {
            if (((Pattern) it3.next()).matcher(str).matches()) {
                return CollectionsKt__CollectionsJVMKt.listOf("disable_aliyun_uuid_mac_address_openudid_match");
            }
        }
        Iterator it4 = ((List) this.LJFF.getValue()).iterator();
        while (it4.hasNext()) {
            if (((Pattern) it4.next()).matcher(str).matches()) {
                return CollectionsKt__CollectionsJVMKt.listOf("disable_aliyun_uuid_mac_address_uuid_match");
            }
        }
        Iterator it5 = ((List) this.LJI.getValue()).iterator();
        while (it5.hasNext()) {
            if (((Pattern) it5.next()).matcher(str).matches()) {
                return CollectionsKt__CollectionsJVMKt.listOf("disable_aliyun_uuid_match");
            }
        }
        Iterator it6 = ((List) this.LJII.getValue()).iterator();
        while (it6.hasNext()) {
            if (((Pattern) it6.next()).matcher(str).matches()) {
                return CollectionsKt__CollectionsJVMKt.listOf("disable_mac_address");
            }
        }
        Iterator it7 = ((List) this.LJIIIIZZ.getValue()).iterator();
        while (it7.hasNext()) {
            if (((Pattern) it7.next()).matcher(str).matches()) {
                return CollectionsKt__CollectionsJVMKt.listOf("disable_none_match");
            }
        }
        for (String str3 : this.LJIIIZ) {
            if (str2 != null && StringsKt__StringsJVMKt.endsWith$default(str2, str3, false, 2, null)) {
                return CollectionsKt__CollectionsJVMKt.listOf("disable_none_eq_host");
            }
        }
        for (String str4 : this.LJIIJ) {
            if (str2 != null && StringsKt__StringsJVMKt.startsWith$default(str2, str4, false, 2, null)) {
                return CollectionsKt__CollectionsJVMKt.listOf("disable_none_eq_host");
            }
        }
        return CollectionsKt__CollectionsJVMKt.listOf("disable_all_l0");
    }
}
