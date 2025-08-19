package com.bytedance.timon.ruler.hardcode;

import X.C027W;
import X.C029I;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ruler.base.models.RuleHardCodeModel;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.util.HashMap;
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
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((GuardFuseHardCodeValidator$fastSelectIds$2) new Function0<Map<Integer, ? extends List<String>>>() { // from class: com.bytedance.timon.ruler.hardcode.GuardFuseHardCodeValidator$fastSelectIds$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<Integer, ? extends List<String>> invoke() {
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("MEID_Collection");
            List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf("TAC_Collection");
            List listMutableListOf3 = CollectionsKt__CollectionsKt.mutableListOf("VIDEO_Collection");
            List listMutableListOf4 = CollectionsKt__CollectionsKt.mutableListOf("WIFI_APLIST_Collection");
            List listMutableListOf5 = CollectionsKt__CollectionsKt.mutableListOf("SSID_Collection");
            List listMutableListOf6 = CollectionsKt__CollectionsKt.mutableListOf("IMSI_Collection");
            List listMutableListOf7 = CollectionsKt__CollectionsKt.mutableListOf("AUDIO_Collection", "VIDEO_Collection");
            List listMutableListOf8 = CollectionsKt__CollectionsKt.mutableListOf("ICCID_Collection");
            List listMutableListOf9 = CollectionsKt__CollectionsKt.mutableListOf("LONGITIUDE_AND_LATITUDE_Collection");
            List listMutableListOf10 = CollectionsKt__CollectionsKt.mutableListOf("BASE_STATION_Collection");
            List listMutableListOf11 = CollectionsKt__CollectionsKt.mutableListOf("PRIMARY_CLIP_WRITE_Collection");
            List listMutableListOf12 = CollectionsKt__CollectionsKt.mutableListOf("PRIMARY_CLIP_READ_Collection");
            List listMutableListOf13 = CollectionsKt__CollectionsKt.mutableListOf("BLUETOOTH_ADDRESS_Collection");
            List listMutableListOf14 = CollectionsKt__CollectionsKt.mutableListOf("BLUETOOTH_DEVICES_Collection");
            List listMutableListOf15 = CollectionsKt__CollectionsKt.mutableListOf("IP_Collection");
            List listMutableListOf16 = CollectionsKt__CollectionsKt.mutableListOf("AUDIO_Collection");
            List listMutableListOf17 = CollectionsKt__CollectionsKt.mutableListOf("APP_LIST_RUNTIME_Collection");
            List listMutableListOf18 = CollectionsKt__CollectionsKt.mutableListOf("APP_LIST_Collection");
            List listMutableListOf19 = CollectionsKt__CollectionsKt.mutableListOf("MAC_Collection");
            List listMutableListOf20 = CollectionsKt__CollectionsKt.mutableListOf("SN_Collection");
            List listMutableListOf21 = CollectionsKt__CollectionsKt.mutableListOf("SCREEN_RECORD_Collection");
            List listMutableListOf22 = CollectionsKt__CollectionsKt.mutableListOf("SENSOR_Collection");
            List listMutableListOf23 = CollectionsKt__CollectionsKt.mutableListOf("IMEI_Collection");
            List listMutableListOf24 = CollectionsKt__CollectionsKt.mutableListOf("IMEI_Collection", "MEID_Collection");
            List listMutableListOf25 = CollectionsKt__CollectionsKt.mutableListOf("OTHER_ACCOUNTS_Collection");
            List listMutableListOf26 = CollectionsKt__CollectionsKt.mutableListOf("BSSID_Collection");
            List listMutableListOf27 = CollectionsKt__CollectionsKt.mutableListOf("PHONE_NUMBER_Collection");
            return MapsKt__MapsKt.mapOf(TuplesKt.to(102017, listMutableListOf), TuplesKt.to(102016, listMutableListOf2), TuplesKt.to(100100, listMutableListOf3), TuplesKt.to(101001, listMutableListOf4), TuplesKt.to(101000, listMutableListOf5), TuplesKt.to(101900, listMutableListOf6), TuplesKt.to(100500, listMutableListOf7), TuplesKt.to(100502, listMutableListOf7), TuplesKt.to(101400, listMutableListOf8), TuplesKt.to(102301, listMutableListOf4), TuplesKt.to(102300, listMutableListOf4), TuplesKt.to(102302, listMutableListOf4), TuplesKt.to(100001, listMutableListOf9), TuplesKt.to(100000, listMutableListOf9), TuplesKt.to(100003, listMutableListOf9), TuplesKt.to(100002, listMutableListOf9), TuplesKt.to(100901, listMutableListOf10), TuplesKt.to(100004, listMutableListOf9), TuplesKt.to(100900, listMutableListOf10), TuplesKt.to(100903, listMutableListOf10), TuplesKt.to(100902, listMutableListOf10), TuplesKt.to(100905, listMutableListOf10), TuplesKt.to(100904, listMutableListOf10), TuplesKt.to(101800, listMutableListOf11), TuplesKt.to(100907, listMutableListOf10), TuplesKt.to(101803, listMutableListOf12), TuplesKt.to(100906, listMutableListOf10), TuplesKt.to(100909, listMutableListOf10), TuplesKt.to(100908, listMutableListOf10), TuplesKt.to(101804, listMutableListOf12), TuplesKt.to(100015, listMutableListOf13), TuplesKt.to(100911, listMutableListOf10), TuplesKt.to(101807, listMutableListOf11), TuplesKt.to(100014, listMutableListOf13), TuplesKt.to(100910, listMutableListOf10), TuplesKt.to(100017, listMutableListOf14), TuplesKt.to(101809, listMutableListOf12), TuplesKt.to(100016, listMutableListOf15), TuplesKt.to(100400, listMutableListOf16), TuplesKt.to(100912, listMutableListOf10), TuplesKt.to(101808, listMutableListOf11), TuplesKt.to(100018, listMutableListOf14), TuplesKt.to(101301, listMutableListOf17), TuplesKt.to(101300, listMutableListOf17), TuplesKt.to(101302, listMutableListOf17), TuplesKt.to(101304, listMutableListOf18), TuplesKt.to(101307, listMutableListOf17), TuplesKt.to(101306, listMutableListOf17), TuplesKt.to(101309, listMutableListOf18), TuplesKt.to(101308, listMutableListOf18), TuplesKt.to(101310, listMutableListOf18), TuplesKt.to(101701, listMutableListOf19), TuplesKt.to(101700, listMutableListOf19), TuplesKt.to(101200, listMutableListOf20), TuplesKt.to(102101, listMutableListOf21), TuplesKt.to(102100, listMutableListOf21), TuplesKt.to(102105, listMutableListOf21), TuplesKt.to(102104, listMutableListOf21), TuplesKt.to(100700, listMutableListOf22), TuplesKt.to(100703, listMutableListOf22), TuplesKt.to(100702, listMutableListOf22), TuplesKt.to(101601, listMutableListOf23), TuplesKt.to(101600, listMutableListOf24), TuplesKt.to(101602, listMutableListOf), TuplesKt.to(102501, listMutableListOf25), TuplesKt.to(102500, listMutableListOf25), TuplesKt.to(102503, listMutableListOf25), TuplesKt.to(102502, listMutableListOf25), TuplesKt.to(102504, listMutableListOf25), TuplesKt.to(101100, listMutableListOf26), TuplesKt.to(100206, listMutableListOf3), TuplesKt.to(102001, listMutableListOf27), TuplesKt.to(102000, listMutableListOf27), TuplesKt.to(102002, listMutableListOf20), TuplesKt.to(101500, listMutableListOf8), TuplesKt.to(102015, listMutableListOf23));
        }
    });
    public final Gson LIZIZ = new Gson();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<HashMap<String, List<? extends RuleHardCodeModel>>>() { // from class: com.bytedance.timon.ruler.hardcode.GuardFuseHardCodeValidator$strategies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ HashMap<String, List<? extends RuleHardCodeModel>> invoke() {
            JsonObject json0 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZIZ, "{\"action\":\"fuse\"}", JsonObject.class);
            GuardFuseHardCodeValidator$strategies$2$model0$1 guardFuseHardCodeValidator$strategies$2$model0$1 = (GuardFuseHardCodeValidator$strategies$2$model0$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.GuardFuseHardCodeValidator$strategies$2$model0$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("has_agreed_privacy"), Boolean.FALSE));
                }
            };
            Intrinsics.checkExpressionValueIsNotNull(json0, "json0");
            RuleHardCodeModel ruleHardCodeModel = new RuleHardCodeModel("BeforePrivacyPopup_CompletelyProhibited", json0, guardFuseHardCodeValidator$strategies$2$model0$1);
            RuleHardCodeModel ruleHardCodeModel2 = new RuleHardCodeModel("TeenMode_CompletelyProhibited", json0, (GuardFuseHardCodeValidator$strategies$2$model1$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.GuardFuseHardCodeValidator$strategies$2$model1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("is_teen_mode"), Boolean.TRUE));
                }
            });
            RuleHardCodeModel ruleHardCodeModel3 = new RuleHardCodeModel("BasicMode_CompletelyProhibited", json0, (GuardFuseHardCodeValidator$strategies$2$model2$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.GuardFuseHardCodeValidator$strategies$2$model2$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C027W c027w) {
                    return Boolean.valueOf(Intrinsics.areEqual(c027w.getValue("is_basic_mode"), Boolean.TRUE));
                }
            });
            RuleHardCodeModel ruleHardCodeModel4 = new RuleHardCodeModel("Background_CompletelyProhibited", json0, (GuardFuseHardCodeValidator$strategies$2$model3$1) new Function1<C027W, Boolean>() { // from class: com.bytedance.timon.ruler.hardcode.GuardFuseHardCodeValidator$strategies$2$model3$1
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.ruler.hardcode.GuardFuseHardCodeValidator$strategies$2$model3$1.invoke(java.lang.Object):java.lang.Object");
                }
            });
            HashMap<String, List<? extends RuleHardCodeModel>> map = new HashMap<>();
            map.put("PRIMARY_CLIP_WRITE_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("SENSOR_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("BLUETOOTH_ADDRESS_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel3, ruleHardCodeModel}));
            map.put("BASE_STATION_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("SCREEN_RECORD_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("AUDIO_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel3, ruleHardCodeModel}));
            map.put("TAC_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("WIFI_APLIST_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel3, ruleHardCodeModel}));
            map.put("BLUETOOTH_DEVICES_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("IP_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel3, ruleHardCodeModel}));
            map.put("MAC_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel3, ruleHardCodeModel}));
            map.put("BSSID_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel3, ruleHardCodeModel, ruleHardCodeModel2}));
            map.put("ICCID_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel3, ruleHardCodeModel}));
            map.put("APP_LIST_RUNTIME_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("APP_LIST_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel3, ruleHardCodeModel, ruleHardCodeModel2}));
            map.put("OTHER_ACCOUNTS_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("SN_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel3, ruleHardCodeModel}));
            map.put("VIDEO_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel3, ruleHardCodeModel}));
            map.put("PRIMARY_CLIP_READ_Collection", CollectionsKt__CollectionsJVMKt.listOf(ruleHardCodeModel));
            map.put("PHONE_NUMBER_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel4, ruleHardCodeModel3, ruleHardCodeModel, ruleHardCodeModel2}));
            map.put("IMEI_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel3, ruleHardCodeModel}));
            map.put("MEID_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel3, ruleHardCodeModel}));
            map.put("IMSI_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel3, ruleHardCodeModel}));
            map.put("SSID_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel3, ruleHardCodeModel, ruleHardCodeModel2}));
            map.put("LONGITIUDE_AND_LATITUDE_Collection", CollectionsKt__CollectionsKt.listOf((Object[]) new RuleHardCodeModel[]{ruleHardCodeModel3, ruleHardCodeModel}));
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
        Object obj = map.get("api_id");
        if (obj == null) {
            obj = 0;
        }
        List list = (List) ((Map) this.LIZ.getValue()).get(obj);
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }
}
