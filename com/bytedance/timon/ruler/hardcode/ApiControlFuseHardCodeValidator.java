package com.bytedance.timon.ruler.hardcode;

import X.C027W;
import X.C029I;
import X.C467220IDt;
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
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ApiControlFuseHardCodeValidator extends C029I {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(94));
    public final Gson LIZIZ = new Gson();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<HashMap<String, List<? extends RuleHardCodeModel>>>() { // from class: com.bytedance.timon.ruler.hardcode.ApiControlFuseHardCodeValidator$strategies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HashMap<String, List<? extends RuleHardCodeModel>> invoke() {
            JsonObject json0 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"fuse\"}", JsonObject.class);
            ApiControlFuseHardCodeValidator$strategies$2$model0$1 apiControlFuseHardCodeValidator$strategies$2$model0$1 = (ApiControlFuseHardCodeValidator$strategies$2$model0$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.ApiControlFuseHardCodeValidator$strategies$2$model0$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("has_agreed_privacy"), Boolean.FALSE));
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json0, "json0");
            RuleHardCodeModel ruleHardCodeModel = new RuleHardCodeModel("BeforePrivacyPopup_CompletelyProhibited", json0, apiControlFuseHardCodeValidator$strategies$2$model0$1);
            RuleHardCodeModel ruleHardCodeModel2 = new RuleHardCodeModel("TeenMode_CompletelyProhibited", json0, (ApiControlFuseHardCodeValidator$strategies$2$model1$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.ApiControlFuseHardCodeValidator$strategies$2$model1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("is_teen_mode"), Boolean.TRUE));
                }
            });
            RuleHardCodeModel ruleHardCodeModel3 = new RuleHardCodeModel("DisablePasteboardAutoRead_WhiteListControl", json0, (ApiControlFuseHardCodeValidator$strategies$2$model2$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.ApiControlFuseHardCodeValidator$strategies$2$model2$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("enable_auto_read_clip_board"), Boolean.FALSE));
                }
            });
            RuleHardCodeModel ruleHardCodeModel4 = new RuleHardCodeModel("BasicMode_CompletelyProhibited", json0, (ApiControlFuseHardCodeValidator$strategies$2$model3$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.ApiControlFuseHardCodeValidator$strategies$2$model3$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("is_basic_mode"), Boolean.TRUE));
                }
            });
            RuleHardCodeModel ruleHardCodeModel5 = new RuleHardCodeModel("Background_CompletelyProhibited", json0, (ApiControlFuseHardCodeValidator$strategies$2$model4$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.ApiControlFuseHardCodeValidator$strategies$2$model4$1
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.ruler.hardcode.ApiControlFuseHardCodeValidator$strategies$2$model4$1.invoke(java.lang.Object):java.lang.Object");
                }
            });
            HashMap<String, List<? extends RuleHardCodeModel>> map = new HashMap<>();
            map.put("CALL_LOG_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("PRIMARY_CLIP_WRITE_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("SENSOR_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("BLUETOOTH_ADDRESS_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel4, ruleHardCodeModel}));
            map.put("BASE_STATION_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("SCREEN_RECORD_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("AUDIO_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel4, ruleHardCodeModel}));
            map.put("BROWSE_HISTORY_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("CONTACT_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("TAC_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("SMS_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("WIFI_APLIST_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel4, ruleHardCodeModel}));
            map.put("BLUETOOTH_DEVICES_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("IP_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel4, ruleHardCodeModel}));
            map.put("MAC_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel4, ruleHardCodeModel}));
            map.put("BSSID_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel4, ruleHardCodeModel, ruleHardCodeModel2}));
            map.put("ICCID_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel4, ruleHardCodeModel}));
            map.put("APP_LIST_RUNTIME_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("ANDROID_ID_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("APP_LIST_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel4, ruleHardCodeModel, ruleHardCodeModel2}));
            map.put("ALBUM_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("OTHER_ACCOUNTS_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("SN_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel4, ruleHardCodeModel}));
            map.put("VIDEO_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel4, ruleHardCodeModel}));
            map.put("PRIMARY_CLIP_READ_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel, ruleHardCodeModel3}));
            map.put("CALENDAR_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("PHONE_NUMBER_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel5, ruleHardCodeModel4, ruleHardCodeModel, ruleHardCodeModel2}));
            map.put("IMEI_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel4, ruleHardCodeModel}));
            map.put("MEID_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel4, ruleHardCodeModel}));
            map.put("IMSI_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel4, ruleHardCodeModel}));
            map.put("SSID_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel4, ruleHardCodeModel, ruleHardCodeModel2}));
            map.put("LONGITIUDE_AND_LATITUDE_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel4, ruleHardCodeModel}));
            return map;
        }
    });

    @Override // X.C029I
    public final boolean LIZ() {
        return true;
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
        C467220IDt c467220IDt = new C467220IDt(iIntValue, str, str2, str3, str4, iIntValue2, str5, str6, (String) obj2);
        ArrayList arrayList = new ArrayList();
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
