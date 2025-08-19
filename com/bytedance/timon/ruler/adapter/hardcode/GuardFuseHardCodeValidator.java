package com.bytedance.timon.ruler.adapter.hardcode;

import X.C027W;
import X.C029I;
import X.C5785027g;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ruler.base.models.RuleHardCodeModel;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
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
public final class GuardFuseHardCodeValidator extends C029I {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((GuardFuseHardCodeValidator$fastSelectIds$2) new Function0<Map<Integer, ? extends List<? extends Function1<? super C5785027g, ? extends String>>>>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<Integer, ? extends List<? extends Function1<? super C5785027g, ? extends String>>> invoke() {
            GuardFuseHardCodeValidator$fastSelectIds$2$s0$1 guardFuseHardCodeValidator$fastSelectIds$2$s0$1 = (GuardFuseHardCodeValidator$fastSelectIds$2$s0$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2$s0$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "OTHER_ACCOUNTS_Collection_privacy";
                }
            };
            GuardFuseHardCodeValidator$fastSelectIds$2$s1$1 guardFuseHardCodeValidator$fastSelectIds$2$s1$1 = (GuardFuseHardCodeValidator$fastSelectIds$2$s1$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2$s1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "SCREEN_RECORD_Collection_privacy";
                }
            };
            GuardFuseHardCodeValidator$fastSelectIds$2$s2$1 guardFuseHardCodeValidator$fastSelectIds$2$s2$1 = (GuardFuseHardCodeValidator$fastSelectIds$2$s2$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2$s2$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "TAC_Collection_privacy";
                }
            };
            GuardFuseHardCodeValidator$fastSelectIds$2$s3$1 guardFuseHardCodeValidator$fastSelectIds$2$s3$1 = (GuardFuseHardCodeValidator$fastSelectIds$2$s3$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2$s3$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "PHONE_NUMBER_Collection_privacy_basic_teen";
                }
            };
            GuardFuseHardCodeValidator$fastSelectIds$2$s4$1 guardFuseHardCodeValidator$fastSelectIds$2$s4$1 = (GuardFuseHardCodeValidator$fastSelectIds$2$s4$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2$s4$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "CLIPBOARD_INFO_Collection_privacy";
                }
            };
            GuardFuseHardCodeValidator$fastSelectIds$2$s5$1 guardFuseHardCodeValidator$fastSelectIds$2$s5$1 = (GuardFuseHardCodeValidator$fastSelectIds$2$s5$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2$s5$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "LOCATION_WIFI_Collection_privacy_basic";
                }
            };
            GuardFuseHardCodeValidator$fastSelectIds$2$s6$1 guardFuseHardCodeValidator$fastSelectIds$2$s6$1 = (GuardFuseHardCodeValidator$fastSelectIds$2$s6$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2$s6$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "APP_LIST_RUNTIME_Collection_basic_teen";
                }
            };
            GuardFuseHardCodeValidator$fastSelectIds$2$s7$1 guardFuseHardCodeValidator$fastSelectIds$2$s7$1 = (GuardFuseHardCodeValidator$fastSelectIds$2$s7$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2$s7$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "APP_LIST_RUNTIME_Collection_privacy_alert";
                }
            };
            GuardFuseHardCodeValidator$fastSelectIds$2$s8$1 guardFuseHardCodeValidator$fastSelectIds$2$s8$1 = (GuardFuseHardCodeValidator$fastSelectIds$2$s8$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2$s8$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "DEVICE_INFO_Collection_teenmode";
                }
            };
            GuardFuseHardCodeValidator$fastSelectIds$2$s9$1 guardFuseHardCodeValidator$fastSelectIds$2$s9$1 = (GuardFuseHardCodeValidator$fastSelectIds$2$s9$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2$s9$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "DEVICE_INFO_Collection_privacy_basic";
                }
            };
            GuardFuseHardCodeValidator$fastSelectIds$2$s10$1 guardFuseHardCodeValidator$fastSelectIds$2$s10$1 = (GuardFuseHardCodeValidator$fastSelectIds$2$s10$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2$s10$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "BASE_STATION_Collection";
                }
            };
            GuardFuseHardCodeValidator$fastSelectIds$2$s11$1 guardFuseHardCodeValidator$fastSelectIds$2$s11$1 = (GuardFuseHardCodeValidator$fastSelectIds$2$s11$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2$s11$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    int i = c5785027g.LJIIIZ;
                    if (i != 19 && i != 18 && i != 17 && i != 16 && i != 15 && i != 14 && i != 13 && i != 24 && i != 12 && i != 23 && i != 11 && i != 22 && i != 10 && i != 21 && i != 20 && i != 7 && i != 8 && i != 9 && i != 3 && i != 4 && i != 5 && i != 6 && i != 1 && i != 2) {
                        return null;
                    }
                    return "SENSOR_Collection";
                }
            };
            GuardFuseHardCodeValidator$fastSelectIds$2$s17$1 guardFuseHardCodeValidator$fastSelectIds$2$s17$1 = (GuardFuseHardCodeValidator$fastSelectIds$2$s17$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2$s17$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "SENSOR_Collection";
                }
            };
            GuardFuseHardCodeValidator$fastSelectIds$2$s18$1 guardFuseHardCodeValidator$fastSelectIds$2$s18$1 = (GuardFuseHardCodeValidator$fastSelectIds$2$s18$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2$s18$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "SENSOR_Collection";
                }
            };
            GuardFuseHardCodeValidator$fastSelectIds$2$s12$1 guardFuseHardCodeValidator$fastSelectIds$2$s12$1 = (GuardFuseHardCodeValidator$fastSelectIds$2$s12$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2$s12$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "VIDEO_Collection";
                }
            };
            GuardFuseHardCodeValidator$fastSelectIds$2$s13$1 guardFuseHardCodeValidator$fastSelectIds$2$s13$1 = (GuardFuseHardCodeValidator$fastSelectIds$2$s13$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2$s13$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "BLUETOOTH_ADDRESS_Collection_basic_mode";
                }
            };
            GuardFuseHardCodeValidator$fastSelectIds$2$s14$1 guardFuseHardCodeValidator$fastSelectIds$2$s14$1 = (GuardFuseHardCodeValidator$fastSelectIds$2$s14$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2$s14$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "BLUETOOTH_ADDRESS_Collection_privacy_alert";
                }
            };
            GuardFuseHardCodeValidator$fastSelectIds$2$s15$1 guardFuseHardCodeValidator$fastSelectIds$2$s15$1 = (GuardFuseHardCodeValidator$fastSelectIds$2$s15$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2$s15$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "LONGITIUDE_AND_LATITUDE_Collection_basic_mode";
                }
            };
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Function1[]{guardFuseHardCodeValidator$fastSelectIds$2$s15$1, (GuardFuseHardCodeValidator$fastSelectIds$2$s16$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2$s16$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "LONGITIUDE_AND_LATITUDE_Collection_Privacy_forbid";
                }
            }});
            List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(guardFuseHardCodeValidator$fastSelectIds$2$s15$1);
            List listListOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new Function1[]{guardFuseHardCodeValidator$fastSelectIds$2$s13$1, guardFuseHardCodeValidator$fastSelectIds$2$s14$1});
            List listListOf4 = CollectionsKt__CollectionsJVMKt.listOf(guardFuseHardCodeValidator$fastSelectIds$2$s14$1);
            List listListOf5 = CollectionsKt__CollectionsJVMKt.listOf(guardFuseHardCodeValidator$fastSelectIds$2$s12$1);
            List listListOf6 = CollectionsKt__CollectionsJVMKt.listOf(guardFuseHardCodeValidator$fastSelectIds$2$s18$1);
            List listListOf7 = CollectionsKt__CollectionsJVMKt.listOf(guardFuseHardCodeValidator$fastSelectIds$2$s17$1);
            List listListOf8 = CollectionsKt__CollectionsJVMKt.listOf(guardFuseHardCodeValidator$fastSelectIds$2$s11$1);
            List listListOf9 = CollectionsKt__CollectionsJVMKt.listOf(guardFuseHardCodeValidator$fastSelectIds$2$s10$1);
            List listListOf10 = CollectionsKt__CollectionsKt.listOf((Object[]) new Function1[]{guardFuseHardCodeValidator$fastSelectIds$2$s8$1, guardFuseHardCodeValidator$fastSelectIds$2$s9$1});
            List listListOf11 = CollectionsKt__CollectionsJVMKt.listOf(guardFuseHardCodeValidator$fastSelectIds$2$s9$1);
            List listListOf12 = CollectionsKt__CollectionsJVMKt.listOf(guardFuseHardCodeValidator$fastSelectIds$2$s7$1);
            List listListOf13 = CollectionsKt__CollectionsJVMKt.listOf(guardFuseHardCodeValidator$fastSelectIds$2$s6$1);
            List listListOf14 = CollectionsKt__CollectionsJVMKt.listOf(guardFuseHardCodeValidator$fastSelectIds$2$s5$1);
            List listListOf15 = CollectionsKt__CollectionsJVMKt.listOf(guardFuseHardCodeValidator$fastSelectIds$2$s4$1);
            List listListOf16 = CollectionsKt__CollectionsJVMKt.listOf(guardFuseHardCodeValidator$fastSelectIds$2$s3$1);
            List listListOf17 = CollectionsKt__CollectionsJVMKt.listOf(guardFuseHardCodeValidator$fastSelectIds$2$s2$1);
            List listListOf18 = CollectionsKt__CollectionsJVMKt.listOf(guardFuseHardCodeValidator$fastSelectIds$2$s1$1);
            List listListOf19 = CollectionsKt__CollectionsJVMKt.listOf(guardFuseHardCodeValidator$fastSelectIds$2$s0$1);
            return MapsKt__MapsKt.mapOf(TuplesKt.to(100000, listListOf), TuplesKt.to(100001, listListOf), TuplesKt.to(100002, listListOf), TuplesKt.to(100003, listListOf), TuplesKt.to(100004, listListOf), TuplesKt.to(100005, listListOf2), TuplesKt.to(100006, listListOf2), TuplesKt.to(100007, listListOf2), TuplesKt.to(100014, listListOf3), TuplesKt.to(100015, listListOf3), TuplesKt.to(100016, listListOf3), TuplesKt.to(100017, listListOf4), TuplesKt.to(100018, listListOf4), TuplesKt.to(100100, listListOf5), TuplesKt.to(100206, listListOf5), TuplesKt.to(100400, listListOf5), TuplesKt.to(100500, listListOf5), TuplesKt.to(100502, listListOf5), TuplesKt.to(100700, listListOf6), TuplesKt.to(100702, listListOf7), TuplesKt.to(100703, listListOf8), TuplesKt.to(100901, listListOf9), TuplesKt.to(100902, listListOf9), TuplesKt.to(100903, listListOf9), TuplesKt.to(100904, listListOf9), TuplesKt.to(100905, listListOf9), TuplesKt.to(100906, listListOf9), TuplesKt.to(100907, listListOf9), TuplesKt.to(100908, listListOf9), TuplesKt.to(100909, listListOf9), TuplesKt.to(100910, listListOf9), TuplesKt.to(100911, listListOf9), TuplesKt.to(100912, listListOf9), TuplesKt.to(101000, listListOf10), TuplesKt.to(101001, listListOf11), TuplesKt.to(101100, listListOf10), TuplesKt.to(101200, listListOf11), TuplesKt.to(101300, listListOf12), TuplesKt.to(101301, listListOf12), TuplesKt.to(101302, listListOf12), TuplesKt.to(101303, listListOf12), TuplesKt.to(101304, listListOf13), TuplesKt.to(101306, listListOf12), TuplesKt.to(101307, listListOf12), TuplesKt.to(101308, listListOf13), TuplesKt.to(101309, listListOf13), TuplesKt.to(101310, listListOf13), TuplesKt.to(101400, listListOf11), TuplesKt.to(101500, listListOf11), TuplesKt.to(101600, listListOf11), TuplesKt.to(101601, listListOf11), TuplesKt.to(101602, listListOf11), TuplesKt.to(101700, listListOf11), TuplesKt.to(101701, listListOf14), TuplesKt.to(101800, listListOf15), TuplesKt.to(101803, listListOf15), TuplesKt.to(101804, listListOf15), TuplesKt.to(101807, listListOf15), TuplesKt.to(101808, listListOf15), TuplesKt.to(101809, listListOf15), TuplesKt.to(101900, listListOf11), TuplesKt.to(102000, listListOf16), TuplesKt.to(102001, listListOf16), TuplesKt.to(102002, listListOf11), TuplesKt.to(102015, listListOf11), TuplesKt.to(102016, listListOf17), TuplesKt.to(102017, listListOf11), TuplesKt.to(102100, listListOf18), TuplesKt.to(102101, listListOf18), TuplesKt.to(102104, listListOf18), TuplesKt.to(102105, listListOf18), TuplesKt.to(102300, listListOf14), TuplesKt.to(102301, listListOf14), TuplesKt.to(102302, listListOf14), TuplesKt.to(102500, listListOf19), TuplesKt.to(102501, listListOf19), TuplesKt.to(102502, listListOf19), TuplesKt.to(102503, listListOf19), TuplesKt.to(102504, listListOf19));
        }
    });
    public final Gson LIZIZ = new Gson();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<HashMap<String, List<? extends RuleHardCodeModel>>>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$strategies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HashMap<String, List<? extends RuleHardCodeModel>> invoke() {
            JsonObject json0 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"fuse\"}", JsonObject.class);
            GuardFuseHardCodeValidator$strategies$2$model0$1 guardFuseHardCodeValidator$strategies$2$model0$1 = (GuardFuseHardCodeValidator$strategies$2$model0$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$strategies$2$model0$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("is_basic_mode"), Boolean.TRUE));
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json0, "json0");
            RuleHardCodeModel ruleHardCodeModel = new RuleHardCodeModel("disable_for_basic_mode", json0, guardFuseHardCodeValidator$strategies$2$model0$1);
            RuleHardCodeModel ruleHardCodeModel2 = new RuleHardCodeModel("disable_for_teen_mode", json0, (GuardFuseHardCodeValidator$strategies$2$model1$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$strategies$2$model1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("is_teen_mode"), Boolean.TRUE));
                }
            });
            RuleHardCodeModel ruleHardCodeModel3 = new RuleHardCodeModel("disable_for_privacy_alert", json0, (GuardFuseHardCodeValidator$strategies$2$model2$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardFuseHardCodeValidator$strategies$2$model2$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("has_agreed_privacy"), Boolean.FALSE));
                }
            });
            HashMap<String, List<? extends RuleHardCodeModel>> map = new HashMap<>();
            map.put("CLIPBOARD_INFO_Collection_privacy", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel3));
            map.put("SENSOR_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel3));
            map.put("BASE_STATION_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel3));
            map.put("APP_LIST_RUNTIME_Collection_privacy_alert", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel3));
            map.put("VIDEO_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel3, ruleHardCodeModel}));
            map.put("SCREEN_RECORD_Collection_privacy", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel3));
            map.put("OTHER_ACCOUNTS_Collection_privacy", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel3));
            map.put("DEVICE_INFO_Collection_teenmode", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel2));
            map.put("LOCATION_WIFI_Collection_privacy_basic", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel3, ruleHardCodeModel}));
            map.put("BLUETOOTH_ADDRESS_Collection_privacy_alert", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel3));
            map.put("LONGITIUDE_AND_LATITUDE_Collection_basic_mode", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("LONGITIUDE_AND_LATITUDE_Collection_Privacy_forbid", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel3));
            map.put("BLUETOOTH_ADDRESS_Collection_basic_mode", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("TAC_Collection_privacy", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel3));
            map.put("DEVICE_INFO_Collection_privacy_basic", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel3, ruleHardCodeModel}));
            map.put("PHONE_NUMBER_Collection_privacy_basic_teen", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel3, ruleHardCodeModel, ruleHardCodeModel2}));
            map.put("APP_LIST_RUNTIME_Collection_basic_teen", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel, ruleHardCodeModel2}));
            return map;
        }
    });

    @Override // X.C029I
    public final boolean LIZ() {
        return false;
    }

    @Override // X.C029I
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.C029I
    public final Map<String, List<RuleHardCodeModel>> LIZJ() {
        return (Map) this.LIZJ.getValue();
    }

    @Override // X.C029I
    public final List LIZLLL(Map map) {
        int iIntValue;
        int iIntValue2;
        Object obj = map.get("api_id");
        Object obj2 = null;
        if (!(obj instanceof Integer)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        int iIntValue3 = -1;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        Object obj3 = map.get("extra_parameter_action");
        if (!(obj3 instanceof String)) {
            obj3 = null;
        }
        String str = (String) obj3;
        Object obj4 = map.get("extra_parameter_authority");
        if (!(obj4 instanceof String)) {
            obj4 = null;
        }
        String str2 = (String) obj4;
        Object obj5 = map.get("extra_parameter_class_name");
        if (!(obj5 instanceof String)) {
            obj5 = null;
        }
        String str3 = (String) obj5;
        Object obj6 = map.get("extra_parameter_cmd");
        if (!(obj6 instanceof String)) {
            obj6 = null;
        }
        String str4 = (String) obj6;
        Object obj7 = map.get("extra_parameter_events");
        if (!(obj7 instanceof Integer)) {
            obj7 = null;
        }
        Integer num2 = (Integer) obj7;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = -1;
        }
        Object obj8 = map.get("extra_parameter_key");
        if (!(obj8 instanceof String)) {
            obj8 = null;
        }
        String str5 = (String) obj8;
        Object obj9 = map.get("extra_parameter_package_name");
        if (!(obj9 instanceof String)) {
            obj9 = null;
        }
        String str6 = (String) obj9;
        Object obj10 = map.get("extra_parameter_permissions");
        if (!(obj10 instanceof String)) {
            obj10 = null;
        }
        String str7 = (String) obj10;
        Object obj11 = map.get("extra_parameter_type");
        if (obj11 instanceof Integer) {
            obj2 = obj11;
        }
        Integer num3 = (Integer) obj2;
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        }
        C5785027g c5785027g = new C5785027g(iIntValue, str, str2, str3, iIntValue2, str4, iIntValue3, str5, str6, str7);
        ArrayList arrayList = new ArrayList();
        List list = (List) ((Map) this.LIZ.getValue()).get(Integer.valueOf(iIntValue));
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object objInvoke = ((Function1) it.next()).invoke(c5785027g);
                if (objInvoke != null) {
                    arrayList.add(objInvoke);
                }
            }
        }
        return arrayList;
    }
}
