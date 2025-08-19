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
public final class GuardHardCodeValidator extends C029I {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((GuardHardCodeValidator$fastSelectIds$2) new Function0<Map<Integer, ? extends List<? extends Function1<? super C5785027g, ? extends String>>>>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardHardCodeValidator$fastSelectIds$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<Integer, ? extends List<? extends Function1<? super C5785027g, ? extends String>>> invoke() {
            GuardHardCodeValidator$fastSelectIds$2$s0$1 guardHardCodeValidator$fastSelectIds$2$s0$1 = (GuardHardCodeValidator$fastSelectIds$2$s0$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardHardCodeValidator$fastSelectIds$2$s0$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    if (Intrinsics.areEqual(c5785027g.LIZJ, "com.android.calendar")) {
                        return "CALENDAR_INFO_privacy";
                    }
                    return null;
                }
            };
            GuardHardCodeValidator$fastSelectIds$2$s1$1 guardHardCodeValidator$fastSelectIds$2$s1$1 = (GuardHardCodeValidator$fastSelectIds$2$s1$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardHardCodeValidator$fastSelectIds$2$s1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    if (Intrinsics.areEqual(c5785027g.LIZJ, "com.android.contacts")) {
                        return "CONTACTS_INFO_privacy";
                    }
                    return null;
                }
            };
            GuardHardCodeValidator$fastSelectIds$2$s2$1 guardHardCodeValidator$fastSelectIds$2$s2$1 = (GuardHardCodeValidator$fastSelectIds$2$s2$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardHardCodeValidator$fastSelectIds$2$s2$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    if (Intrinsics.areEqual(c5785027g.LIZJ, "media")) {
                        return "MEDIA_INFO_privacy";
                    }
                    return null;
                }
            };
            GuardHardCodeValidator$fastSelectIds$2$s3$1 guardHardCodeValidator$fastSelectIds$2$s3$1 = (GuardHardCodeValidator$fastSelectIds$2$s3$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardHardCodeValidator$fastSelectIds$2$s3$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    C5785027g c5785027g2 = c5785027g;
                    if (!Intrinsics.areEqual(c5785027g2.LIZJ, "com.android.chrome.browser") && !Intrinsics.areEqual(c5785027g2.LIZJ, "browser")) {
                        return null;
                    }
                    return "BROWSER_RECORD_privacy";
                }
            };
            GuardHardCodeValidator$fastSelectIds$2$s4$1 guardHardCodeValidator$fastSelectIds$2$s4$1 = (GuardHardCodeValidator$fastSelectIds$2$s4$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardHardCodeValidator$fastSelectIds$2$s4$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    if (Intrinsics.areEqual(c5785027g.LJI, "android_id")) {
                        return "DEVICE_INFO_privacy";
                    }
                    return null;
                }
            };
            GuardHardCodeValidator$fastSelectIds$2$s10$1 guardHardCodeValidator$fastSelectIds$2$s10$1 = (GuardHardCodeValidator$fastSelectIds$2$s10$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardHardCodeValidator$fastSelectIds$2$s10$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "DEVICE_INFO_privacy";
                }
            };
            GuardHardCodeValidator$fastSelectIds$2$s11$1 guardHardCodeValidator$fastSelectIds$2$s11$1 = (GuardHardCodeValidator$fastSelectIds$2$s11$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardHardCodeValidator$fastSelectIds$2$s11$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "DEVICE_INFO_privacy";
                }
            };
            GuardHardCodeValidator$fastSelectIds$2$s5$1 guardHardCodeValidator$fastSelectIds$2$s5$1 = (GuardHardCodeValidator$fastSelectIds$2$s5$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardHardCodeValidator$fastSelectIds$2$s5$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    if (c5785027g.LJFF == 1040) {
                        return "LOCATION_BASE_STATION_privacy";
                    }
                    return null;
                }
            };
            GuardHardCodeValidator$fastSelectIds$2$s6$1 guardHardCodeValidator$fastSelectIds$2$s6$1 = (GuardHardCodeValidator$fastSelectIds$2$s6$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardHardCodeValidator$fastSelectIds$2$s6$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    return "LOCATION_PERMISSION_privacy_basic";
                }
            };
            GuardHardCodeValidator$fastSelectIds$2$s7$1 guardHardCodeValidator$fastSelectIds$2$s7$1 = (GuardHardCodeValidator$fastSelectIds$2$s7$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardHardCodeValidator$fastSelectIds$2$s7$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    C5785027g c5785027g2 = c5785027g;
                    if (!Intrinsics.areEqual(c5785027g2.LJIIIIZZ, "android.permission.READ_CONTACTS") && !Intrinsics.areEqual(c5785027g2.LJIIIIZZ, "android.permission.ACCESS_COARSE_LOCATION") && !Intrinsics.areEqual(c5785027g2.LJIIIIZZ, "android.permission.WRITE_CONTACTS") && !Intrinsics.areEqual(c5785027g2.LJIIIIZZ, "android.permission.READ_EXTERNAL_STORAGE") && !Intrinsics.areEqual(c5785027g2.LJIIIIZZ, "android.permission.RECORD_AUDIO") && !Intrinsics.areEqual(c5785027g2.LJIIIIZZ, "android.permission.CAMERA") && !Intrinsics.areEqual(c5785027g2.LJIIIIZZ, "android.permission.WRITE_CALENDAR") && !Intrinsics.areEqual(c5785027g2.LJIIIIZZ, "android.permission.READ_CALL_LOG") && !Intrinsics.areEqual(c5785027g2.LJIIIIZZ, "android.permission.WRITE_EXTERNAL_STORAGE") && !Intrinsics.areEqual(c5785027g2.LJIIIIZZ, "android.permission.WRITE_CALL_LOG") && !Intrinsics.areEqual(c5785027g2.LJIIIIZZ, "android.permission.READ_CALENDAR") && !Intrinsics.areEqual(c5785027g2.LJIIIIZZ, "android.permission.READ_PHONE_STATE") && !Intrinsics.areEqual(c5785027g2.LJIIIIZZ, "android.permission.READ_SMS")) {
                        return null;
                    }
                    return "PERMISSION_REQUEST_privacy";
                }
            };
            GuardHardCodeValidator$fastSelectIds$2$s8$1 guardHardCodeValidator$fastSelectIds$2$s8$1 = (GuardHardCodeValidator$fastSelectIds$2$s8$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardHardCodeValidator$fastSelectIds$2$s8$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    C5785027g c5785027g2 = c5785027g;
                    if (!Intrinsics.areEqual(c5785027g2.LIZJ, "mms-sms") && !Intrinsics.areEqual(c5785027g2.LIZJ, "mms") && !Intrinsics.areEqual(c5785027g2.LIZJ, "sms")) {
                        return null;
                    }
                    return "SMS_INFO_Collection_privacy";
                }
            };
            GuardHardCodeValidator$fastSelectIds$2$s9$1 guardHardCodeValidator$fastSelectIds$2$s9$1 = (GuardHardCodeValidator$fastSelectIds$2$s9$1) new Function1<C5785027g, String>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardHardCodeValidator$fastSelectIds$2$s9$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(C5785027g c5785027g) {
                    if (Intrinsics.areEqual(c5785027g.LIZJ, "call_log")) {
                        return "PHONE_INFO_Collection_privacy";
                    }
                    return null;
                }
            };
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(guardHardCodeValidator$fastSelectIds$2$s6$1);
            List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(guardHardCodeValidator$fastSelectIds$2$s5$1);
            List listListOf3 = CollectionsKt__CollectionsJVMKt.listOf(guardHardCodeValidator$fastSelectIds$2$s10$1);
            List listListOf4 = CollectionsKt__CollectionsJVMKt.listOf(guardHardCodeValidator$fastSelectIds$2$s4$1);
            List listListOf5 = CollectionsKt__CollectionsJVMKt.listOf(guardHardCodeValidator$fastSelectIds$2$s11$1);
            List listListOf6 = CollectionsKt__CollectionsJVMKt.listOf(guardHardCodeValidator$fastSelectIds$2$s7$1);
            return MapsKt__MapsKt.mapOf(TuplesKt.to(100012, listListOf), TuplesKt.to(100913, listListOf2), TuplesKt.to(102003, listListOf3), TuplesKt.to(102004, listListOf4), TuplesKt.to(102128, listListOf5), TuplesKt.to(102600, listListOf6), TuplesKt.to(102601, listListOf6), TuplesKt.to(240004, CollectionsKt__CollectionsKt.listOf((Object[]) new Function1[]{guardHardCodeValidator$fastSelectIds$2$s2$1, guardHardCodeValidator$fastSelectIds$2$s3$1, guardHardCodeValidator$fastSelectIds$2$s9$1})), TuplesKt.to(240016, CollectionsKt__CollectionsKt.listOf((Object[]) new Function1[]{guardHardCodeValidator$fastSelectIds$2$s0$1, guardHardCodeValidator$fastSelectIds$2$s1$1, guardHardCodeValidator$fastSelectIds$2$s2$1, guardHardCodeValidator$fastSelectIds$2$s3$1, guardHardCodeValidator$fastSelectIds$2$s8$1, guardHardCodeValidator$fastSelectIds$2$s9$1})));
        }
    });
    public final Gson LIZIZ = new Gson();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<HashMap<String, List<? extends RuleHardCodeModel>>>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardHardCodeValidator$strategies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HashMap<String, List<? extends RuleHardCodeModel>> invoke() {
            JsonObject json0 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"report\"}", JsonObject.class);
            GuardHardCodeValidator$strategies$2$model0$1 guardHardCodeValidator$strategies$2$model0$1 = (GuardHardCodeValidator$strategies$2$model0$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardHardCodeValidator$strategies$2$model0$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("is_basic_mode"), Boolean.TRUE));
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json0, "json0");
            RuleHardCodeModel ruleHardCodeModel = new RuleHardCodeModel("disable_for_basic_mode", json0, guardHardCodeValidator$strategies$2$model0$1);
            RuleHardCodeModel ruleHardCodeModel2 = new RuleHardCodeModel("disable_for_privacy_alert", json0, (GuardHardCodeValidator$strategies$2$model1$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.adapter.hardcode.GuardHardCodeValidator$strategies$2$model1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("has_agreed_privacy"), Boolean.FALSE));
                }
            });
            HashMap<String, List<? extends RuleHardCodeModel>> map = new HashMap<>();
            map.put("CONTACTS_INFO_privacy", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel2));
            map.put("LOCATION_PERMISSION_privacy_basic", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel2, ruleHardCodeModel}));
            map.put("MEDIA_INFO_privacy", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel2));
            map.put("PHONE_INFO_Collection_privacy", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel2));
            map.put("LOCATION_BASE_STATION_privacy", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel2));
            map.put("CALENDAR_INFO_privacy", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel2));
            map.put("DEVICE_INFO_privacy", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel2));
            map.put("PERMISSION_REQUEST_privacy", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel2));
            map.put("SMS_INFO_Collection_privacy", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel2));
            map.put("BROWSER_RECORD_privacy", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel2));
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
        Object obj = map.get("api_id");
        Object obj2 = null;
        if (!(obj instanceof Integer)) {
            obj = null;
        }
        Integer num = (Integer) obj;
        int iIntValue2 = -1;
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
        if (obj10 instanceof String) {
            obj2 = obj10;
        }
        C5785027g c5785027g = new C5785027g(iIntValue, str, str2, str3, iIntValue2, str4, -1, str5, str6, (String) obj2);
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
