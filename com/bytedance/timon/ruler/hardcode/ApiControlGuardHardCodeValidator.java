package com.bytedance.timon.ruler.hardcode;

import X.C027W;
import X.C029I;
import X.C467220IDt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.base.models.RuleHardCodeModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ApiControlGuardHardCodeValidator extends C029I {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(95));
    public final Gson LIZIZ = new Gson();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<HashMap<String, List<? extends RuleHardCodeModel>>>() { // from class: com.bytedance.timon.ruler.hardcode.ApiControlGuardHardCodeValidator$strategies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HashMap<String, List<? extends RuleHardCodeModel>> invoke() {
            JsonObject json0 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"report\"}", JsonObject.class);
            ApiControlGuardHardCodeValidator$strategies$2$model0$1 apiControlGuardHardCodeValidator$strategies$2$model0$1 = (ApiControlGuardHardCodeValidator$strategies$2$model0$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.ApiControlGuardHardCodeValidator$strategies$2$model0$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("is_in_splash"), Boolean.TRUE));
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json0, "json0");
            RuleHardCodeModel ruleHardCodeModel = new RuleHardCodeModel("disable_in_splash_report", json0, apiControlGuardHardCodeValidator$strategies$2$model0$1);
            RuleHardCodeModel ruleHardCodeModel2 = new RuleHardCodeModel("frequency_for_device", json0, (ApiControlGuardHardCodeValidator$strategies$2$model1$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.ApiControlGuardHardCodeValidator$strategies$2$model1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    Object objExecute;
                    Func func = c027w.getFunc("frequency");
                    if (func != null) {
                        objExecute = func.execute(CollectionsKt__CollectionsJVMKt.listOf("device_info"));
                    } else {
                        objExecute = null;
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(objExecute, Boolean.TRUE));
                }
            });
            RuleHardCodeModel ruleHardCodeModel3 = new RuleHardCodeModel("pair_delay_close", json0, (ApiControlGuardHardCodeValidator$strategies$2$model2$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.ApiControlGuardHardCodeValidator$strategies$2$model2$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("is_pair_delay_close"), Boolean.TRUE));
                }
            });
            RuleHardCodeModel ruleHardCodeModel4 = new RuleHardCodeModel("frequency_for_clipboard", json0, (ApiControlGuardHardCodeValidator$strategies$2$model3$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.ApiControlGuardHardCodeValidator$strategies$2$model3$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    Object objExecute;
                    Func func = c027w.getFunc("frequency");
                    if (func != null) {
                        objExecute = func.execute(CollectionsKt__CollectionsJVMKt.listOf("clipboard"));
                    } else {
                        objExecute = null;
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(objExecute, Boolean.TRUE));
                }
            });
            RuleHardCodeModel ruleHardCodeModel5 = new RuleHardCodeModel("code_launch_silient_mode", json0, (ApiControlGuardHardCodeValidator$strategies$2$model4$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.ApiControlGuardHardCodeValidator$strategies$2$model4$1
                /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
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
                        if (r0 == 0) goto L57
                        java.lang.Long r0 = (java.lang.Long) r0
                        long r3 = r0.longValue()
                        r1 = 60000(0xea60, double:2.9644E-319)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 > 0) goto L4f
                        java.lang.String r0 = "silent_mode_duration"
                        java.lang.Object r0 = r7.getValue(r0)
                        if (r0 == 0) goto L51
                        java.lang.Long r0 = (java.lang.Long) r0
                        long r3 = r0.longValue()
                        r1 = 10000(0x2710, double:4.9407E-320)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 < 0) goto L4f
                        java.lang.String r1 = "setting"
                        java.lang.String r0 = "personal_tab"
                        java.lang.String[] r0 = new java.lang.String[]{r1, r0}
                        java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r0)
                        java.lang.String r0 = "current_page"
                        java.lang.Object r0 = r7.getValue(r0)
                        boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
                        if (r0 == 0) goto L4f
                        r0 = 1
                    L4a:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L4f:
                        r0 = 0
                        goto L4a
                    L51:
                        kotlin.TypeCastException r0 = new kotlin.TypeCastException
                        r0.<init>(r5)
                        throw r0
                    L57:
                        kotlin.TypeCastException r0 = new kotlin.TypeCastException
                        r0.<init>(r5)
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.ruler.hardcode.ApiControlGuardHardCodeValidator$strategies$2$model4$1.invoke(java.lang.Object):java.lang.Object");
                }
            });
            RuleHardCodeModel ruleHardCodeModel6 = new RuleHardCodeModel("frequency_for_location", json0, (ApiControlGuardHardCodeValidator$strategies$2$model5$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.ApiControlGuardHardCodeValidator$strategies$2$model5$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    Object objExecute;
                    Func func = c027w.getFunc("frequency");
                    if (func != null) {
                        objExecute = func.execute(CollectionsKt__CollectionsJVMKt.listOf("location"));
                    } else {
                        objExecute = null;
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(objExecute, Boolean.TRUE));
                }
            });
            RuleHardCodeModel ruleHardCodeModel7 = new RuleHardCodeModel("pair_not_close", json0, (ApiControlGuardHardCodeValidator$strategies$2$model6$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.ApiControlGuardHardCodeValidator$strategies$2$model6$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("is_pair_not_close"), Boolean.TRUE));
                }
            });
            RuleHardCodeModel ruleHardCodeModel8 = new RuleHardCodeModel("location_disable_in_specfic_page_mark", json0, (ApiControlGuardHardCodeValidator$strategies$2$model7$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.ApiControlGuardHardCodeValidator$strategies$2$model7$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"personal_tab", "setting"}), c027w.getValue("current_page")));
                }
            });
            RuleHardCodeModel ruleHardCodeModel9 = new RuleHardCodeModel("disable_for_background", json0, (ApiControlGuardHardCodeValidator$strategies$2$model8$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.ApiControlGuardHardCodeValidator$strategies$2$model8$1
                /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Boolean invoke(X.C027W r7) {
                    /*
                        r6 = this;
                        X.027W r7 = (X.C027W) r7
                        java.lang.String r0 = "enter_background_duration"
                        java.lang.Object r0 = r7.getValue(r0)
                        java.lang.String r5 = "null cannot be cast to non-null type kotlin.Long"
                        if (r0 == 0) goto L3b
                        java.lang.Long r0 = (java.lang.Long) r0
                        long r3 = r0.longValue()
                        r1 = 15000(0x3a98, double:7.411E-320)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 < 0) goto L33
                        java.lang.String r0 = "cold_launch_duration"
                        java.lang.Object r0 = r7.getValue(r0)
                        if (r0 == 0) goto L35
                        java.lang.Long r0 = (java.lang.Long) r0
                        long r3 = r0.longValue()
                        r1 = 30000(0x7530, double:1.4822E-319)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 < 0) goto L33
                        r0 = 1
                    L2e:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L33:
                        r0 = 0
                        goto L2e
                    L35:
                        kotlin.TypeCastException r0 = new kotlin.TypeCastException
                        r0.<init>(r5)
                        throw r0
                    L3b:
                        kotlin.TypeCastException r0 = new kotlin.TypeCastException
                        r0.<init>(r5)
                        throw r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.ruler.hardcode.ApiControlGuardHardCodeValidator$strategies$2$model8$1.invoke(java.lang.Object):java.lang.Object");
                }
            });
            RuleHardCodeModel ruleHardCodeModel10 = new RuleHardCodeModel("disable_for_basic_mode", json0, (ApiControlGuardHardCodeValidator$strategies$2$model9$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.ApiControlGuardHardCodeValidator$strategies$2$model9$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("is_basic_mode"), Boolean.TRUE));
                }
            });
            RuleHardCodeModel ruleHardCodeModel11 = new RuleHardCodeModel("disable_for_teen_mode", json0, (ApiControlGuardHardCodeValidator$strategies$2$model10$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.ApiControlGuardHardCodeValidator$strategies$2$model10$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("is_teen_mode"), Boolean.TRUE));
                }
            });
            RuleHardCodeModel ruleHardCodeModel12 = new RuleHardCodeModel("disable_for_privacy_alert", json0, (ApiControlGuardHardCodeValidator$strategies$2$model11$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.ApiControlGuardHardCodeValidator$strategies$2$model11$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("has_agreed_privacy"), Boolean.FALSE));
                }
            });
            HashMap<String, List<? extends RuleHardCodeModel>> map = new HashMap<>();
            map.put("location_request", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel, ruleHardCodeModel8}));
            map.put("location_teen_mode", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel11));
            map.put("clipboard", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel9));
            map.put("frequency_for_location", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel6));
            map.put("get_android_id", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel12));
            map.put("account_privacy_alert", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel12));
            map.put("app_list_installed_app", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel12, ruleHardCodeModel10}));
            map.put("audio_common", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel9));
            map.put("base_station_listen", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel12, ruleHardCodeModel10}));
            map.put("wifi", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel11));
            map.put("frequency_for_clipboard", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel4));
            map.put("device_info_strategy4", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel12, ruleHardCodeModel10, ruleHardCodeModel9, ruleHardCodeModel11}));
            map.put("device_info_strategy3", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel12, ruleHardCodeModel10, ruleHardCodeModel9}));
            map.put("aliyun_uuid", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel12));
            map.put("location_common", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel12, ruleHardCodeModel10}));
            map.put("device_info_strategy5", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel12, ruleHardCodeModel11}));
            map.put("frequency_for_device_info", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel2));
            map.put("video_disable_for_privacy_alert", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel12));
            map.put("device_info_strategy1", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel12, ruleHardCodeModel10, ruleHardCodeModel11}));
            map.put("bindservice_oaid", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel12));
            map.put("bookmark", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel9));
            map.put("network_teen_mode", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel11));
            map.put("content_contact", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel12));
            map.put("content_calllog", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel12));
            map.put("gps_lat_lon", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel12, ruleHardCodeModel10}));
            map.put("content_sms", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel12));
            map.put("other", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel12, ruleHardCodeModel9}));
            map.put("location_with_position", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel11, ruleHardCodeModel9}));
            map.put(UGCMonitor.TYPE_VIDEO, CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel9));
            map.put("record_common", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel9));
            map.put("network", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel12, ruleHardCodeModel10}));
            map.put("content_album", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel12));
            map.put("screen_record", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel9));
            map.put("content_calendar", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel12));
            map.put("permission_request", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel12));
            map.put("audio", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel9));
            map.put("cmd_exec", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel12));
            map.put("permission_common", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel12, ruleHardCodeModel10}));
            map.put("wifi_strict", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel11, ruleHardCodeModel9}));
            map.put("content_oaid", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel12));
            map.put("motion", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel12, ruleHardCodeModel10}));
            map.put("content_browser_history", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel12));
            map.put("pair", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel7, ruleHardCodeModel3}));
            map.put("location_cold_launch_silent", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel5));
            map.put("settings_oaid", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel12));
            map.put("device_info", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel11));
            map.put("location", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel12, ruleHardCodeModel10}));
            map.put("make_or_receive_telephony", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel12));
            map.put("account", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel10, ruleHardCodeModel11, ruleHardCodeModel9}));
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
        Object obj3 = map.get("entry_token");
        if (!(obj3 instanceof String)) {
            obj3 = null;
        }
        Object obj4 = map.get("entry_datatypes");
        if (!(obj4 instanceof Collection)) {
            obj4 = null;
        }
        Collection collection = (Collection) obj4;
        Object obj5 = map.get("extra_parameter_action");
        if (!(obj5 instanceof String)) {
            obj5 = null;
        }
        String str = (String) obj5;
        Object obj6 = map.get("extra_parameter_authority");
        if (!(obj6 instanceof String)) {
            obj6 = null;
        }
        String str2 = (String) obj6;
        Object obj7 = map.get("extra_parameter_class_name");
        if (!(obj7 instanceof String)) {
            obj7 = null;
        }
        String str3 = (String) obj7;
        Object obj8 = map.get("extra_parameter_cmd");
        if (!(obj8 instanceof String)) {
            obj8 = null;
        }
        String str4 = (String) obj8;
        Object obj9 = map.get("extra_parameter_events");
        if (!(obj9 instanceof Integer)) {
            obj9 = null;
        }
        Integer num2 = (Integer) obj9;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        Object obj10 = map.get("extra_parameter_key");
        if (!(obj10 instanceof String)) {
            obj10 = null;
        }
        String str5 = (String) obj10;
        Object obj11 = map.get("extra_parameter_package_name");
        if (!(obj11 instanceof String)) {
            obj11 = null;
        }
        String str6 = (String) obj11;
        Object obj12 = map.get("extra_parameter_permissions");
        if (obj12 instanceof String) {
            obj2 = obj12;
        }
        C467220IDt c467220IDt = new C467220IDt(iIntValue, str, str2, str3, str4, iIntValue2, str5, str6, (String) obj2);
        ArrayList arrayList = new ArrayList();
        if (Intrinsics.areEqual(obj3, "locationSDK_getLastKnowLocation")) {
            arrayList.add("location_common");
        } else if (Intrinsics.areEqual(obj3, "EzPermission_requestPermission")) {
            arrayList.add("permission_common");
        }
        if (collection != null && collection.contains("locationSDK")) {
            arrayList.add("location_request");
        }
        List list = (List) ((Map) this.LIZ.getValue()).get(Integer.valueOf(iIntValue));
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object objInvoke = ((Function1) it.next()).invoke(c467220IDt);
                if (objInvoke != null) {
                    arrayList.add(objInvoke);
                }
            }
        }
        return arrayList;
    }
}
