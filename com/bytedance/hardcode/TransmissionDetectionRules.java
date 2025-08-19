package com.bytedance.hardcode;

import X.AbstractC716202k9;
import X.C027W;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ruler.base.interfaces.Operator;
import com.bytedance.ruler.base.models.RuleHardCodeModel;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS884S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TransmissionDetectionRules extends AbstractC716202k9 {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS884S0100000_53(this, 30));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"query\",\"data\":\"bssid\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"detect\",\"data\":\"location\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"query\",\"data\":\"iccid\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"body\",\"data\":\"applist_time\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"detect\",\"data\":\"tac\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"body\",\"data\":\"applist_package_name\"}", JsonObject.class);
            JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"header\",\"data\":\"station\"}", JsonObject.class);
            JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"body\",\"data\":\"oaid\"}", JsonObject.class);
            JsonObject jsonObject9 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"header\",\"data\":\"storage_systemFreeSize\"}", JsonObject.class);
            JsonObject jsonObject10 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"detect\",\"data\":\"iccid\"}", JsonObject.class);
            JsonObject jsonObject11 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"detect\",\"data\":\"bluetooth\"}", JsonObject.class);
            JsonObject jsonObject12 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"detect\",\"data\":\"android_id\"}", JsonObject.class);
            JsonObject jsonObject13 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"header\",\"data\":\"clipboard\"}", JsonObject.class);
            JsonObject jsonObject14 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"header\",\"data\":\"tac\"}", JsonObject.class);
            JsonObject jsonObject15 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"header\",\"data\":\"applist_time\"}", JsonObject.class);
            JsonObject jsonObject16 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"query\",\"data\":\"station\"}", JsonObject.class);
            JsonObject jsonObject17 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"body\",\"data\":\"tac\"}", JsonObject.class);
            JsonObject jsonObject18 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"body\",\"data\":\"storage_systemFreeSize\"}", JsonObject.class);
            JsonObject jsonObject19 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"query\",\"data\":\"imsi\"}", JsonObject.class);
            JsonObject jsonObject20 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"detect\",\"data\":\"oaid\"}", JsonObject.class);
            JsonObject jsonObject21 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"header\",\"data\":\"ssid\"}", JsonObject.class);
            JsonObject jsonObject22 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"detect\",\"data\":\"applist_package_name\"}", JsonObject.class);
            JsonObject jsonObject23 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"query\",\"data\":\"android_id\"}", JsonObject.class);
            JsonObject jsonObject24 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"detect\",\"data\":\"imsi\"}", JsonObject.class);
            JsonObject jsonObject25 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"body\",\"data\":\"bssid\"}", JsonObject.class);
            JsonObject jsonObject26 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"detect\",\"data\":\"storage_systemSize\"}", JsonObject.class);
            JsonObject jsonObject27 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"detect\",\"data\":\"contact\"}", JsonObject.class);
            JsonObject jsonObject28 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"detect\",\"data\":\"ssid\"}", JsonObject.class);
            JsonObject jsonObject29 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"header\",\"data\":\"mac_address\"}", JsonObject.class);
            JsonObject jsonObject30 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"query\",\"data\":\"applist_process_name\"}", JsonObject.class);
            JsonObject jsonObject31 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"header\",\"data\":\"applist_package_name\"}", JsonObject.class);
            JsonObject jsonObject32 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"header\",\"data\":\"oaid\"}", JsonObject.class);
            JsonObject jsonObject33 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"detect\",\"data\":\"station\"}", JsonObject.class);
            JsonObject jsonObject34 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"query\",\"data\":\"applist_package_name\"}", JsonObject.class);
            JsonObject jsonObject35 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"body\",\"data\":\"iccid\"}", JsonObject.class);
            JsonObject jsonObject36 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"body\",\"data\":\"android_id\"}", JsonObject.class);
            JsonObject jsonObject37 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"body\",\"data\":\"bluetooth\"}", JsonObject.class);
            JsonObject jsonObject38 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"query\",\"data\":\"tac\"}", JsonObject.class);
            JsonObject jsonObject39 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"header\",\"data\":\"contact\"}", JsonObject.class);
            JsonObject jsonObject40 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"body\",\"data\":\"imsi\"}", JsonObject.class);
            JsonObject jsonObject41 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"query\",\"data\":\"bluetooth\"}", JsonObject.class);
            JsonObject jsonObject42 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"body\",\"data\":\"mac_address\"}", JsonObject.class);
            JsonObject jsonObject43 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"query\",\"data\":\"clipboard\"}", JsonObject.class);
            JsonObject jsonObject44 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"body\",\"data\":\"clipboard\"}", JsonObject.class);
            JsonObject jsonObject45 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"query\",\"data\":\"location\"}", JsonObject.class);
            JsonObject jsonObject46 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"detect\",\"data\":\"applist_process_name\"}", JsonObject.class);
            JsonObject jsonObject47 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"header\",\"data\":\"imsi\"}", JsonObject.class);
            JsonObject jsonObject48 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"detect\",\"data\":\"applist_time\"}", JsonObject.class);
            JsonObject jsonObject49 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"body\",\"data\":\"storage_systemSize\"}", JsonObject.class);
            JsonObject jsonObject50 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"header\",\"data\":\"storage_systemSize\"}", JsonObject.class);
            JsonObject jsonObject51 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"header\",\"data\":\"android_id\"}", JsonObject.class);
            JsonObject jsonObject52 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"header\",\"data\":\"bssid\"}", JsonObject.class);
            JsonObject jsonObject53 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"query\",\"data\":\"contact\"}", JsonObject.class);
            JsonObject jsonObject54 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"body\",\"data\":\"ssid\"}", JsonObject.class);
            JsonObject jsonObject55 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"body\",\"data\":\"applist_process_name\"}", JsonObject.class);
            JsonObject jsonObject56 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"query\",\"data\":\"storage_systemFreeSize\"}", JsonObject.class);
            JsonObject jsonObject57 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"query\",\"data\":\"oaid\"}", JsonObject.class);
            JsonObject jsonObject58 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"body\",\"data\":\"location\"}", JsonObject.class);
            JsonObject jsonObject59 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"header\",\"data\":\"applist_process_name\"}", JsonObject.class);
            JsonObject jsonObject60 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"detect\",\"data\":\"bssid\"}", JsonObject.class);
            JsonObject jsonObject61 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"query\",\"data\":\"applist_time\"}", JsonObject.class);
            JsonObject jsonObject62 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"query\",\"data\":\"storage_systemSize\"}", JsonObject.class);
            JsonObject jsonObject63 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"detect\",\"data\":\"clipboard\"}", JsonObject.class);
            JsonObject jsonObject64 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"query\",\"data\":\"mac_address\"}", JsonObject.class);
            JsonObject jsonObject65 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"query\",\"data\":\"ssid\"}", JsonObject.class);
            JsonObject jsonObject66 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"detect\",\"data\":\"mac_address\"}", JsonObject.class);
            JsonObject jsonObject67 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"header\",\"data\":\"iccid\"}", JsonObject.class);
            JsonObject jsonObject68 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"detect\",\"data\":\"storage_systemFreeSize\"}", JsonObject.class);
            JsonObject jsonObject69 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"header\",\"data\":\"location\"}", JsonObject.class);
            JsonObject jsonObject70 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"body\",\"data\":\"contact\"}", JsonObject.class);
            JsonObject jsonObject71 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"header\",\"data\":\"bluetooth\"}", JsonObject.class);
            JsonObject jsonObject72 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"report\",\"loc\":\"body\",\"data\":\"station\"}", JsonObject.class);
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
            Intrinsics.checkNotNull(jsonObject54);
            Intrinsics.checkNotNull(jsonObject55);
            Intrinsics.checkNotNull(jsonObject56);
            Intrinsics.checkNotNull(jsonObject57);
            Intrinsics.checkNotNull(jsonObject58);
            Intrinsics.checkNotNull(jsonObject59);
            Intrinsics.checkNotNull(jsonObject60);
            Intrinsics.checkNotNull(jsonObject61);
            Intrinsics.checkNotNull(jsonObject62);
            Intrinsics.checkNotNull(jsonObject63);
            Intrinsics.checkNotNull(jsonObject64);
            Intrinsics.checkNotNull(jsonObject65);
            Intrinsics.checkNotNull(jsonObject66);
            Intrinsics.checkNotNull(jsonObject67);
            Intrinsics.checkNotNull(jsonObject68);
            Intrinsics.checkNotNull(jsonObject69);
            Intrinsics.checkNotNull(jsonObject70);
            Intrinsics.checkNotNull(jsonObject71);
            Intrinsics.checkNotNull(jsonObject72);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("ruleModel0", new RuleHardCodeModel("query bssid 检查", jsonObject, "(query_string contains bssid_items)", "bssid_query", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("bssid_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel1", new RuleHardCodeModel("通用地理位置检测", jsonObject2, "(detect_string matches location_items)", "location_detect", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("matches");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("location_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel2", new RuleHardCodeModel("query ICCID检查", jsonObject3, "(query_string contains iccid_items)", "iccid_query", (AnonymousClass3) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("iccid_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel3", new RuleHardCodeModel("body AppList时间检查", jsonObject4, "((body_string contains applist_package_name_items) && (body_string contains first_install_time_items)) || ((body_string contains applist_package_name_items) && (body_string contains last_update_time_items))", "applist_time_body", (AnonymousClass4) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.4
                /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x00be  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r12) {
                    /*
                        r11 = this;
                        X.027W r12 = (X.C027W) r12
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                        java.lang.String r7 = "contains"
                        com.bytedance.ruler.base.interfaces.Operator r2 = r12.LIZ(r7)
                        java.lang.String r8 = "applist_package_name_items"
                        java.lang.String r5 = "body_string"
                        r6 = 2
                        r4 = 0
                        r10 = 1
                        r9 = 0
                        if (r2 == 0) goto Lc0
                        java.lang.Object[] r1 = new java.lang.Object[r6]
                        java.lang.Object r0 = r12.getValue(r5)
                        r1[r9] = r0
                        java.lang.Object r0 = r12.getValue(r8)
                        r1[r10] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r0 = r2.execute(r0)
                    L2d:
                        java.lang.String r3 = "null cannot be cast to non-null type kotlin.Boolean"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L6b
                        com.bytedance.ruler.base.interfaces.Operator r2 = r12.LIZ(r7)
                        if (r2 == 0) goto L69
                        java.lang.Object[] r1 = new java.lang.Object[r6]
                        java.lang.Object r0 = r12.getValue(r5)
                        r1[r9] = r0
                        java.lang.String r0 = "first_install_time_items"
                        java.lang.Object r0 = r12.getValue(r0)
                        r1[r10] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r0 = r2.execute(r0)
                    L59:
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L6b
                    L64:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r10)
                        return r0
                    L69:
                        r0 = r4
                        goto L59
                    L6b:
                        com.bytedance.ruler.base.interfaces.Operator r2 = r12.LIZ(r7)
                        if (r2 == 0) goto Lbc
                        java.lang.Object[] r1 = new java.lang.Object[r6]
                        java.lang.Object r0 = r12.getValue(r5)
                        r1[r9] = r0
                        java.lang.Object r0 = r12.getValue(r8)
                        r1[r10] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r0 = r2.execute(r0)
                    L87:
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto Lbe
                        com.bytedance.ruler.base.interfaces.Operator r2 = r12.LIZ(r7)
                        if (r2 == 0) goto Lb0
                        java.lang.Object[] r1 = new java.lang.Object[r6]
                        java.lang.Object r0 = r12.getValue(r5)
                        r1[r9] = r0
                        java.lang.String r0 = "last_update_time_items"
                        java.lang.Object r0 = r12.getValue(r0)
                        r1[r10] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r4 = r2.execute(r0)
                    Lb0:
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r3)
                        java.lang.Boolean r4 = (java.lang.Boolean) r4
                        boolean r0 = r4.booleanValue()
                        if (r0 == 0) goto Lbe
                        goto L64
                    Lbc:
                        r0 = r4
                        goto L87
                    Lbe:
                        r10 = 0
                        goto L64
                    Lc0:
                        r0 = r4
                        goto L2d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.AnonymousClass4.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel4", new RuleHardCodeModel("通用tac检查", jsonObject5, "(detect_string contains tac_items)", "tac_detect", (AnonymousClass5) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.5
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("tac_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel5", new RuleHardCodeModel("body AppList包名检查", jsonObject6, "(body_string contains applist_package_name_items)", "applist_package_name_body", (AnonymousClass6) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.6
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("applist_package_name_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel6", new RuleHardCodeModel("header 基站检查", jsonObject7, "(header_string contains station_items)", "station_header", (AnonymousClass7) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.7
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("station_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel7", new RuleHardCodeModel("body oaid检查", jsonObject8, "(body_string contains oaid_items)", "oaid_body", (AnonymousClass8) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.8
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("oaid_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel8", new RuleHardCodeModel("header 剩余存储空间检查", jsonObject9, "(header_string contains systemFreeSize_B_items) || (header_string contains systemFreeSize_KB_items) || (header_string contains systemFreeSize_MB_items)", "storage_systemFreeSize_header", (AnonymousClass9) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.9
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    Object objExecute2;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    Object objExecute3 = null;
                    boolean z = true;
                    if (operatorLIZ != null) {
                        objExecute = operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("systemFreeSize_B_items")));
                    } else {
                        objExecute = null;
                    }
                    Intrinsics.checkNotNull(objExecute, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) objExecute).booleanValue()) {
                        Operator operatorLIZ2 = it.LIZ("contains");
                        if (operatorLIZ2 != null) {
                            objExecute2 = operatorLIZ2.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("systemFreeSize_KB_items")));
                        } else {
                            objExecute2 = null;
                        }
                        Intrinsics.checkNotNull(objExecute2, "null cannot be cast to non-null type kotlin.Boolean");
                        if (!((Boolean) objExecute2).booleanValue()) {
                            Operator operatorLIZ3 = it.LIZ("contains");
                            if (operatorLIZ3 != null) {
                                objExecute3 = operatorLIZ3.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("systemFreeSize_MB_items")));
                            }
                            Intrinsics.checkNotNull(objExecute3, "null cannot be cast to non-null type kotlin.Boolean");
                            if (!((Boolean) objExecute3).booleanValue()) {
                                z = false;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel9", new RuleHardCodeModel("通用iccid检查", jsonObject10, "(detect_string contains iccid_items)", "iccid_detect", (AnonymousClass10) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.10
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("iccid_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel10", new RuleHardCodeModel("通用蓝牙检查", jsonObject11, "(detect_string contains bluetooth_items)", "bluetooth_detect", (AnonymousClass11) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.11
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("bluetooth_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel11", new RuleHardCodeModel("通用AndroidID检查", jsonObject12, "(detect_string contains android_id_items)", "android_id_detect", (AnonymousClass12) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.12
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("android_id_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel12", new RuleHardCodeModel("header 剪切板检查", jsonObject13, "(header_string contains clipboard_items)", "clipboard_header", (AnonymousClass13) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.13
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("clipboard_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel13", new RuleHardCodeModel("header tac检查", jsonObject14, "(header_string contains tac_items)", "tac_header", (AnonymousClass14) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.14
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("tac_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel14", new RuleHardCodeModel("header AppList时间检查", jsonObject15, "((header_string contains applist_package_name_items) && (header_string contains first_install_time_items)) || ((header_string contains applist_package_name_items) && (header_string contains last_update_time_items))", "applist_time_header", (AnonymousClass15) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.15
                /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x00be  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r12) {
                    /*
                        r11 = this;
                        X.027W r12 = (X.C027W) r12
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                        java.lang.String r7 = "contains"
                        com.bytedance.ruler.base.interfaces.Operator r2 = r12.LIZ(r7)
                        java.lang.String r8 = "applist_package_name_items"
                        java.lang.String r5 = "header_string"
                        r6 = 2
                        r4 = 0
                        r10 = 1
                        r9 = 0
                        if (r2 == 0) goto Lc0
                        java.lang.Object[] r1 = new java.lang.Object[r6]
                        java.lang.Object r0 = r12.getValue(r5)
                        r1[r9] = r0
                        java.lang.Object r0 = r12.getValue(r8)
                        r1[r10] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r0 = r2.execute(r0)
                    L2d:
                        java.lang.String r3 = "null cannot be cast to non-null type kotlin.Boolean"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L6b
                        com.bytedance.ruler.base.interfaces.Operator r2 = r12.LIZ(r7)
                        if (r2 == 0) goto L69
                        java.lang.Object[] r1 = new java.lang.Object[r6]
                        java.lang.Object r0 = r12.getValue(r5)
                        r1[r9] = r0
                        java.lang.String r0 = "first_install_time_items"
                        java.lang.Object r0 = r12.getValue(r0)
                        r1[r10] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r0 = r2.execute(r0)
                    L59:
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L6b
                    L64:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r10)
                        return r0
                    L69:
                        r0 = r4
                        goto L59
                    L6b:
                        com.bytedance.ruler.base.interfaces.Operator r2 = r12.LIZ(r7)
                        if (r2 == 0) goto Lbc
                        java.lang.Object[] r1 = new java.lang.Object[r6]
                        java.lang.Object r0 = r12.getValue(r5)
                        r1[r9] = r0
                        java.lang.Object r0 = r12.getValue(r8)
                        r1[r10] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r0 = r2.execute(r0)
                    L87:
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto Lbe
                        com.bytedance.ruler.base.interfaces.Operator r2 = r12.LIZ(r7)
                        if (r2 == 0) goto Lb0
                        java.lang.Object[] r1 = new java.lang.Object[r6]
                        java.lang.Object r0 = r12.getValue(r5)
                        r1[r9] = r0
                        java.lang.String r0 = "last_update_time_items"
                        java.lang.Object r0 = r12.getValue(r0)
                        r1[r10] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r4 = r2.execute(r0)
                    Lb0:
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r3)
                        java.lang.Boolean r4 = (java.lang.Boolean) r4
                        boolean r0 = r4.booleanValue()
                        if (r0 == 0) goto Lbe
                        goto L64
                    Lbc:
                        r0 = r4
                        goto L87
                    Lbe:
                        r10 = 0
                        goto L64
                    Lc0:
                        r0 = r4
                        goto L2d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.AnonymousClass15.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel15", new RuleHardCodeModel("query 基站检查", jsonObject16, "(query_string contains station_items)", "station_query", (AnonymousClass16) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.16
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("station_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel16", new RuleHardCodeModel("body tac检查", jsonObject17, "(body_string contains tac_items)", "tac_body", (AnonymousClass17) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.17
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("tac_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel17", new RuleHardCodeModel("body 剩余存储空间检查", jsonObject18, "(body_string contains systemFreeSize_B_items) || (body_string contains systemFreeSize_KB_items) || (body_string contains systemFreeSize_MB_items)", "storage_systemFreeSize_body", (AnonymousClass18) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.18
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    Object objExecute2;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    Object objExecute3 = null;
                    boolean z = true;
                    if (operatorLIZ != null) {
                        objExecute = operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("systemFreeSize_B_items")));
                    } else {
                        objExecute = null;
                    }
                    Intrinsics.checkNotNull(objExecute, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) objExecute).booleanValue()) {
                        Operator operatorLIZ2 = it.LIZ("contains");
                        if (operatorLIZ2 != null) {
                            objExecute2 = operatorLIZ2.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("systemFreeSize_KB_items")));
                        } else {
                            objExecute2 = null;
                        }
                        Intrinsics.checkNotNull(objExecute2, "null cannot be cast to non-null type kotlin.Boolean");
                        if (!((Boolean) objExecute2).booleanValue()) {
                            Operator operatorLIZ3 = it.LIZ("contains");
                            if (operatorLIZ3 != null) {
                                objExecute3 = operatorLIZ3.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("systemFreeSize_MB_items")));
                            }
                            Intrinsics.checkNotNull(objExecute3, "null cannot be cast to non-null type kotlin.Boolean");
                            if (!((Boolean) objExecute3).booleanValue()) {
                                z = false;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel18", new RuleHardCodeModel("query IMSI检查", jsonObject19, "(query_string contains imsi_items)", "imsi_query", (AnonymousClass19) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.19
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("imsi_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel19", new RuleHardCodeModel("通用oaid检查", jsonObject20, "(detect_string contains oaid_items)", "oaid_detect", (AnonymousClass20) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.20
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("oaid_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel20", new RuleHardCodeModel("header ssid检查", jsonObject21, "(header_string contains ssid_items)", "ssid_header", (AnonymousClass21) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.21
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("ssid_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel21", new RuleHardCodeModel("通用AppList包名检查", jsonObject22, "(detect_string contains applist_package_name_items)", "applist_package_name_detect", (AnonymousClass22) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.22
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("applist_package_name_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel22", new RuleHardCodeModel("query AndroidID检查", jsonObject23, "(query_string contains android_id_items)", "android_id_query", (AnonymousClass23) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.23
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("android_id_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel23", new RuleHardCodeModel("通用IMSI检查", jsonObject24, "(detect_string contains imsi_items)", "imsi_detect", (AnonymousClass24) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.24
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("imsi_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel24", new RuleHardCodeModel("body bssid 检查", jsonObject25, "(body_string contains bssid_items)", "bssid_body", (AnonymousClass25) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.25
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("bssid_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel25", new RuleHardCodeModel("通用存储空间检查", jsonObject26, "(detect_string contains systemSize_B_items) || (detect_string contains systemSize_KB_items) || (detect_string contains systemSize_MB_items)", "storage_systemSize_detect", (AnonymousClass26) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.26
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    Object objExecute2;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    Object objExecute3 = null;
                    boolean z = true;
                    if (operatorLIZ != null) {
                        objExecute = operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("systemSize_B_items")));
                    } else {
                        objExecute = null;
                    }
                    Intrinsics.checkNotNull(objExecute, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) objExecute).booleanValue()) {
                        Operator operatorLIZ2 = it.LIZ("contains");
                        if (operatorLIZ2 != null) {
                            objExecute2 = operatorLIZ2.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("systemSize_KB_items")));
                        } else {
                            objExecute2 = null;
                        }
                        Intrinsics.checkNotNull(objExecute2, "null cannot be cast to non-null type kotlin.Boolean");
                        if (!((Boolean) objExecute2).booleanValue()) {
                            Operator operatorLIZ3 = it.LIZ("contains");
                            if (operatorLIZ3 != null) {
                                objExecute3 = operatorLIZ3.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("systemSize_MB_items")));
                            }
                            Intrinsics.checkNotNull(objExecute3, "null cannot be cast to non-null type kotlin.Boolean");
                            if (!((Boolean) objExecute3).booleanValue()) {
                                z = false;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel26", new RuleHardCodeModel("通用通讯录检查", jsonObject27, "(detect_string contains contact_items)", "detect_contact", (AnonymousClass27) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.27
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("contact_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel27", new RuleHardCodeModel("通用ssid检查", jsonObject28, "(detect_string contains ssid_items)", "ssid_detect", (AnonymousClass28) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.28
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("ssid_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel28", new RuleHardCodeModel("header MacAddress检查", jsonObject29, "(header_string contains mac_address_items)", "mac_address_header", (AnonymousClass29) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.29
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("mac_address_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel29", new RuleHardCodeModel("query AppList进程名检查", jsonObject30, "(query_string contains applist_process_name_items)", "applist_process_name_query", (AnonymousClass30) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.30
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("applist_process_name_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel30", new RuleHardCodeModel("header AppList包名检查", jsonObject31, "(header_string contains applist_package_name_items)", "applist_package_name_header", (AnonymousClass31) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.31
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("applist_package_name_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel31", new RuleHardCodeModel("header oaid检查", jsonObject32, "(header_string contains oaid_items)", "oaid_header", (AnonymousClass32) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.32
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("oaid_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel32", new RuleHardCodeModel("通用基站检查", jsonObject33, "(detect_string contains station_items)", "station_detect", (AnonymousClass33) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.33
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("station_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel33", new RuleHardCodeModel("query AppList包名检查", jsonObject34, "(query_string contains applist_package_name_items)", "applist_package_name_query", (AnonymousClass34) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.34
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("applist_package_name_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel34", new RuleHardCodeModel("body iccid 检查", jsonObject35, "(body_string contains iccid_items)", "iccid_body", (AnonymousClass35) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.35
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("iccid_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel35", new RuleHardCodeModel("body AndroidID检查", jsonObject36, "(body_string contains android_id_items)", "andorid_id_body", (AnonymousClass36) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.36
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("android_id_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel36", new RuleHardCodeModel("body 蓝牙检查", jsonObject37, "(body_string contains bluetooth_items)", "bluetooth_body", (AnonymousClass37) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.37
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("bluetooth_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel37", new RuleHardCodeModel("query tac检查", jsonObject38, "(query_string contains tac_items)", "tac_query", (AnonymousClass38) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.38
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("tac_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel38", new RuleHardCodeModel("header 通讯录检查", jsonObject39, "(header_string contains contact_items)", "contact_header", (AnonymousClass39) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.39
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("contact_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel39", new RuleHardCodeModel("body IMSI检查", jsonObject40, "(body_string contains imsi_items)", "imsi_body", (AnonymousClass40) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.40
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("imsi_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel40", new RuleHardCodeModel("query 蓝牙检查", jsonObject41, "(query_string contains bluetooth_items)", "bluetooth_query", (AnonymousClass41) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.41
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("bluetooth_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel41", new RuleHardCodeModel("body MacAddesss检查", jsonObject42, "(body_string contains mac_address_items)", "mac_address_body", (AnonymousClass42) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.42
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("mac_address_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel42", new RuleHardCodeModel("query 剪切板检查", jsonObject43, "(query_string contains clipboard_items)", "clipboard_query", (AnonymousClass43) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.43
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("clipboard_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel43", new RuleHardCodeModel("body 剪切板检查", jsonObject44, "(body_string contains clipboard_items)", "clipboard_body", (AnonymousClass44) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.44
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("clipboard_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel44", new RuleHardCodeModel("query 地理位置检查", jsonObject45, "(query_string matches location_items)", "location_query", (AnonymousClass45) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.45
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("matches");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("location_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel45", new RuleHardCodeModel("通用 AppList进程名检查", jsonObject46, "(detect_string contains applist_process_name_items)", "applist_process_name_detect", (AnonymousClass46) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.46
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("applist_process_name_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel46", new RuleHardCodeModel("header IMSI检查", jsonObject47, "(header_string contains imsi_items)", "imsi_header", (AnonymousClass47) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.47
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("imsi_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel47", new RuleHardCodeModel("通用 AppList时间检查", jsonObject48, "((detect_string contains applist_package_name_items) && (detect_string contains first_install_time_items)) || ((detect_string contains applist_package_name_items) && (detect_string contains last_update_time_items))", "applist_time_detect", (AnonymousClass48) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.48
                /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x00be  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r12) {
                    /*
                        r11 = this;
                        X.027W r12 = (X.C027W) r12
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                        java.lang.String r7 = "contains"
                        com.bytedance.ruler.base.interfaces.Operator r2 = r12.LIZ(r7)
                        java.lang.String r8 = "applist_package_name_items"
                        java.lang.String r5 = "detect_string"
                        r6 = 2
                        r4 = 0
                        r10 = 1
                        r9 = 0
                        if (r2 == 0) goto Lc0
                        java.lang.Object[] r1 = new java.lang.Object[r6]
                        java.lang.Object r0 = r12.getValue(r5)
                        r1[r9] = r0
                        java.lang.Object r0 = r12.getValue(r8)
                        r1[r10] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r0 = r2.execute(r0)
                    L2d:
                        java.lang.String r3 = "null cannot be cast to non-null type kotlin.Boolean"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L6b
                        com.bytedance.ruler.base.interfaces.Operator r2 = r12.LIZ(r7)
                        if (r2 == 0) goto L69
                        java.lang.Object[] r1 = new java.lang.Object[r6]
                        java.lang.Object r0 = r12.getValue(r5)
                        r1[r9] = r0
                        java.lang.String r0 = "first_install_time_items"
                        java.lang.Object r0 = r12.getValue(r0)
                        r1[r10] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r0 = r2.execute(r0)
                    L59:
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L6b
                    L64:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r10)
                        return r0
                    L69:
                        r0 = r4
                        goto L59
                    L6b:
                        com.bytedance.ruler.base.interfaces.Operator r2 = r12.LIZ(r7)
                        if (r2 == 0) goto Lbc
                        java.lang.Object[] r1 = new java.lang.Object[r6]
                        java.lang.Object r0 = r12.getValue(r5)
                        r1[r9] = r0
                        java.lang.Object r0 = r12.getValue(r8)
                        r1[r10] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r0 = r2.execute(r0)
                    L87:
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto Lbe
                        com.bytedance.ruler.base.interfaces.Operator r2 = r12.LIZ(r7)
                        if (r2 == 0) goto Lb0
                        java.lang.Object[] r1 = new java.lang.Object[r6]
                        java.lang.Object r0 = r12.getValue(r5)
                        r1[r9] = r0
                        java.lang.String r0 = "last_update_time_items"
                        java.lang.Object r0 = r12.getValue(r0)
                        r1[r10] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r4 = r2.execute(r0)
                    Lb0:
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r3)
                        java.lang.Boolean r4 = (java.lang.Boolean) r4
                        boolean r0 = r4.booleanValue()
                        if (r0 == 0) goto Lbe
                        goto L64
                    Lbc:
                        r0 = r4
                        goto L87
                    Lbe:
                        r10 = 0
                        goto L64
                    Lc0:
                        r0 = r4
                        goto L2d
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.AnonymousClass48.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel48", new RuleHardCodeModel("body 存储空间检查", jsonObject49, "(body_string contains systemSize_B_items) || (body_string contains systemSize_KB_items) || (body_string contains systemSize_MB_items)", "storage_systemSize_body", (AnonymousClass49) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.49
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    Object objExecute2;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    Object objExecute3 = null;
                    boolean z = true;
                    if (operatorLIZ != null) {
                        objExecute = operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("systemSize_B_items")));
                    } else {
                        objExecute = null;
                    }
                    Intrinsics.checkNotNull(objExecute, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) objExecute).booleanValue()) {
                        Operator operatorLIZ2 = it.LIZ("contains");
                        if (operatorLIZ2 != null) {
                            objExecute2 = operatorLIZ2.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("systemSize_KB_items")));
                        } else {
                            objExecute2 = null;
                        }
                        Intrinsics.checkNotNull(objExecute2, "null cannot be cast to non-null type kotlin.Boolean");
                        if (!((Boolean) objExecute2).booleanValue()) {
                            Operator operatorLIZ3 = it.LIZ("contains");
                            if (operatorLIZ3 != null) {
                                objExecute3 = operatorLIZ3.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("systemSize_MB_items")));
                            }
                            Intrinsics.checkNotNull(objExecute3, "null cannot be cast to non-null type kotlin.Boolean");
                            if (!((Boolean) objExecute3).booleanValue()) {
                                z = false;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel49", new RuleHardCodeModel("header 存储空间检查", jsonObject50, "(header_string contains systemSize_B_items) || (header_string contains systemSize_KB_items) || (header_string contains systemSize_MB_items)", "storage_systemSize_header", (AnonymousClass50) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.50
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    Object objExecute2;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    Object objExecute3 = null;
                    boolean z = true;
                    if (operatorLIZ != null) {
                        objExecute = operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("systemSize_B_items")));
                    } else {
                        objExecute = null;
                    }
                    Intrinsics.checkNotNull(objExecute, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) objExecute).booleanValue()) {
                        Operator operatorLIZ2 = it.LIZ("contains");
                        if (operatorLIZ2 != null) {
                            objExecute2 = operatorLIZ2.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("systemSize_KB_items")));
                        } else {
                            objExecute2 = null;
                        }
                        Intrinsics.checkNotNull(objExecute2, "null cannot be cast to non-null type kotlin.Boolean");
                        if (!((Boolean) objExecute2).booleanValue()) {
                            Operator operatorLIZ3 = it.LIZ("contains");
                            if (operatorLIZ3 != null) {
                                objExecute3 = operatorLIZ3.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("systemSize_MB_items")));
                            }
                            Intrinsics.checkNotNull(objExecute3, "null cannot be cast to non-null type kotlin.Boolean");
                            if (!((Boolean) objExecute3).booleanValue()) {
                                z = false;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel50", new RuleHardCodeModel("header AndroidID检查", jsonObject51, "(header_string contains android_id_items)", "android_id_header", (AnonymousClass51) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.51
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("android_id_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel51", new RuleHardCodeModel("header bssid 检查", jsonObject52, "(header_string contains bssid_items)", "bssid_header", (AnonymousClass52) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.52
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("bssid_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel52", new RuleHardCodeModel("query 通讯录检查", jsonObject53, "(query_string contains contact_items)", "contact_query", (AnonymousClass53) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.53
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("contact_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel53", new RuleHardCodeModel("body ssid检查", jsonObject54, "(body_string contains ssid_items)", "ssid_body", (AnonymousClass54) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.54
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("ssid_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel54", new RuleHardCodeModel("body AppList进程名检查", jsonObject55, "(body_string contains applist_process_name_items)", "applist_process_name_body", (AnonymousClass55) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.55
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("applist_process_name_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel55", new RuleHardCodeModel("query 剩余存储空间检查", jsonObject56, "(query_string contains systemFreeSize_B_items) || (query_string contains systemFreeSize_KB_items) || (query_string contains systemFreeSize_MB_items)", "storage_systemFreeSize_query", (AnonymousClass56) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.56
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    Object objExecute2;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    Object objExecute3 = null;
                    boolean z = true;
                    if (operatorLIZ != null) {
                        objExecute = operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("systemFreeSize_B_items")));
                    } else {
                        objExecute = null;
                    }
                    Intrinsics.checkNotNull(objExecute, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) objExecute).booleanValue()) {
                        Operator operatorLIZ2 = it.LIZ("contains");
                        if (operatorLIZ2 != null) {
                            objExecute2 = operatorLIZ2.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("systemFreeSize_KB_items")));
                        } else {
                            objExecute2 = null;
                        }
                        Intrinsics.checkNotNull(objExecute2, "null cannot be cast to non-null type kotlin.Boolean");
                        if (!((Boolean) objExecute2).booleanValue()) {
                            Operator operatorLIZ3 = it.LIZ("contains");
                            if (operatorLIZ3 != null) {
                                objExecute3 = operatorLIZ3.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("systemFreeSize_MB_items")));
                            }
                            Intrinsics.checkNotNull(objExecute3, "null cannot be cast to non-null type kotlin.Boolean");
                            if (!((Boolean) objExecute3).booleanValue()) {
                                z = false;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel56", new RuleHardCodeModel("query oaid检查", jsonObject57, "(query_string contains oaid_items)", "oaid_query", (AnonymousClass57) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.57
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("oaid_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel57", new RuleHardCodeModel("body 地理位置检查", jsonObject58, "(body_string matches location_items)", "location_body", (AnonymousClass58) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.58
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("matches");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("location_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel58", new RuleHardCodeModel("header AppList进程名检查", jsonObject59, "(header_string contains applist_process_name_items)", "applist_process_name_header", (AnonymousClass59) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.59
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("applist_process_name_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel59", new RuleHardCodeModel("通用bssid检查", jsonObject60, "(detect_string contains bssid_items)", "bssid_detect", (AnonymousClass60) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.60
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("bssid_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel60", new RuleHardCodeModel("query AppList时间检查", jsonObject61, "((query_string contains applist_package_name_items) && (query_string contains first_install_time_items)) || ((query_string contains applist_package_name_items) && (query_string contains last_update_time_items))", "applist_time_query", (AnonymousClass61) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.61
                /* JADX WARN: Removed duplicated region for block: B:15:0x006c  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x00bf  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r12) {
                    /*
                        r11 = this;
                        X.027W r12 = (X.C027W) r12
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                        java.lang.String r7 = "contains"
                        com.bytedance.ruler.base.interfaces.Operator r2 = r12.LIZ(r7)
                        java.lang.String r8 = "applist_package_name_items"
                        java.lang.String r5 = "query_string"
                        r6 = 2
                        r4 = 0
                        r10 = 1
                        r9 = 0
                        if (r2 == 0) goto Lc1
                        java.lang.Object[] r1 = new java.lang.Object[r6]
                        java.lang.Object r0 = r12.getValue(r5)
                        r1[r9] = r0
                        java.lang.Object r0 = r12.getValue(r8)
                        r1[r10] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r0 = r2.execute(r0)
                    L2e:
                        java.lang.String r3 = "null cannot be cast to non-null type kotlin.Boolean"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L6c
                        com.bytedance.ruler.base.interfaces.Operator r2 = r12.LIZ(r7)
                        if (r2 == 0) goto L6a
                        java.lang.Object[] r1 = new java.lang.Object[r6]
                        java.lang.Object r0 = r12.getValue(r5)
                        r1[r9] = r0
                        java.lang.String r0 = "first_install_time_items"
                        java.lang.Object r0 = r12.getValue(r0)
                        r1[r10] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r0 = r2.execute(r0)
                    L5a:
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L6c
                    L65:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r10)
                        return r0
                    L6a:
                        r0 = r4
                        goto L5a
                    L6c:
                        com.bytedance.ruler.base.interfaces.Operator r2 = r12.LIZ(r7)
                        if (r2 == 0) goto Lbd
                        java.lang.Object[] r1 = new java.lang.Object[r6]
                        java.lang.Object r0 = r12.getValue(r5)
                        r1[r9] = r0
                        java.lang.Object r0 = r12.getValue(r8)
                        r1[r10] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r0 = r2.execute(r0)
                    L88:
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto Lbf
                        com.bytedance.ruler.base.interfaces.Operator r2 = r12.LIZ(r7)
                        if (r2 == 0) goto Lb1
                        java.lang.Object[] r1 = new java.lang.Object[r6]
                        java.lang.Object r0 = r12.getValue(r5)
                        r1[r9] = r0
                        java.lang.String r0 = "last_update_time_items"
                        java.lang.Object r0 = r12.getValue(r0)
                        r1[r10] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r4 = r2.execute(r0)
                    Lb1:
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r3)
                        java.lang.Boolean r4 = (java.lang.Boolean) r4
                        boolean r0 = r4.booleanValue()
                        if (r0 == 0) goto Lbf
                        goto L65
                    Lbd:
                        r0 = r4
                        goto L88
                    Lbf:
                        r10 = 0
                        goto L65
                    Lc1:
                        r0 = r4
                        goto L2e
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.AnonymousClass61.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel61", new RuleHardCodeModel("query 存储空间检查", jsonObject62, "(query_string contains systemSize_B_items) || (query_string contains systemSize_KB_items) || (query_string contains systemSize_MB_items)", "storage_systemSize_query", (AnonymousClass62) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.62
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    Object objExecute2;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    Object objExecute3 = null;
                    boolean z = true;
                    if (operatorLIZ != null) {
                        objExecute = operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("systemSize_B_items")));
                    } else {
                        objExecute = null;
                    }
                    Intrinsics.checkNotNull(objExecute, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) objExecute).booleanValue()) {
                        Operator operatorLIZ2 = it.LIZ("contains");
                        if (operatorLIZ2 != null) {
                            objExecute2 = operatorLIZ2.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("systemSize_KB_items")));
                        } else {
                            objExecute2 = null;
                        }
                        Intrinsics.checkNotNull(objExecute2, "null cannot be cast to non-null type kotlin.Boolean");
                        if (!((Boolean) objExecute2).booleanValue()) {
                            Operator operatorLIZ3 = it.LIZ("contains");
                            if (operatorLIZ3 != null) {
                                objExecute3 = operatorLIZ3.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("systemSize_MB_items")));
                            }
                            Intrinsics.checkNotNull(objExecute3, "null cannot be cast to non-null type kotlin.Boolean");
                            if (!((Boolean) objExecute3).booleanValue()) {
                                z = false;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel62", new RuleHardCodeModel("通用剪切板检查", jsonObject63, "(detect_string contains clipboard_items)", "clipboard_detect", (AnonymousClass63) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.63
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("clipboard_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel63", new RuleHardCodeModel("query MacAddress检测", jsonObject64, "(query_string contains mac_address_items)", "mac_address_query", (AnonymousClass64) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.64
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("mac_address_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel64", new RuleHardCodeModel("query ssid检查", jsonObject65, "(query_string contains ssid_items)", "ssid_query", (AnonymousClass65) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.65
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query_string"), it.getValue("ssid_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel65", new RuleHardCodeModel("通用MacAddress检查", jsonObject66, "(detect_string contains mac_address_items)", "mac_address_detect", (AnonymousClass66) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.66
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("mac_address_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel66", new RuleHardCodeModel("header iccid检查", jsonObject67, "(header_string contains iccid_items)", "iccid_header", (AnonymousClass67) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.67
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("iccid_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel67", new RuleHardCodeModel("通用剩余存储空间检查", jsonObject68, "(detect_string contains systemFreeSize_B_items) || (detect_string contains systemFreeSize_KB_items) || (detect_string contains systemFreeSize_MB_items)", "storage_systemFreeSize_detect", (AnonymousClass68) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.68
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    Object objExecute2;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    Object objExecute3 = null;
                    boolean z = true;
                    if (operatorLIZ != null) {
                        objExecute = operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("systemFreeSize_B_items")));
                    } else {
                        objExecute = null;
                    }
                    Intrinsics.checkNotNull(objExecute, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) objExecute).booleanValue()) {
                        Operator operatorLIZ2 = it.LIZ("contains");
                        if (operatorLIZ2 != null) {
                            objExecute2 = operatorLIZ2.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("systemFreeSize_KB_items")));
                        } else {
                            objExecute2 = null;
                        }
                        Intrinsics.checkNotNull(objExecute2, "null cannot be cast to non-null type kotlin.Boolean");
                        if (!((Boolean) objExecute2).booleanValue()) {
                            Operator operatorLIZ3 = it.LIZ("contains");
                            if (operatorLIZ3 != null) {
                                objExecute3 = operatorLIZ3.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("detect_string"), it.getValue("systemFreeSize_MB_items")));
                            }
                            Intrinsics.checkNotNull(objExecute3, "null cannot be cast to non-null type kotlin.Boolean");
                            if (!((Boolean) objExecute3).booleanValue()) {
                                z = false;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel68", new RuleHardCodeModel("header 地理位置检查", jsonObject69, "(header_string matches location_items)", "location_header", (AnonymousClass69) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.69
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("matches");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("location_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel69", new RuleHardCodeModel("body 通讯录检查", jsonObject70, "(body_string contains contact_items)", "body_contact", (AnonymousClass70) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.70
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("contact_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel70", new RuleHardCodeModel("header 蓝牙检查", jsonObject71, "(header_string contains bluetooth_items)", "bluetooth_header", (AnonymousClass71) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.71
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("header_string"), it.getValue("bluetooth_items")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel71", new RuleHardCodeModel("body 基站检查", jsonObject72, "(body_string contains station_items)", "station_body", (AnonymousClass72) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$policies$2.72
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("body_string"), it.getValue("station_items")));
                    }
                    return null;
                }
            })));
        }
    });
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((TransmissionDetectionRules$strategies$2) new Function0<LinkedHashMap<String, ArrayList<String>>>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$strategies$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, ArrayList<String>> invoke() {
            LinkedHashMap<String, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put("bssid_detection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0", "ruleModel24", "ruleModel51", "ruleModel59"));
            linkedHashMap.put("bluetooth_detection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel40", "ruleModel36", "ruleModel70", "ruleModel10"));
            linkedHashMap.put("clipboard_detection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel42", "ruleModel12", "ruleModel43", "ruleModel62"));
            linkedHashMap.put("storage_detection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel61", "ruleModel49", "ruleModel48", "ruleModel55", "ruleModel8", "ruleModel17", "ruleModel25", "ruleModel67"));
            linkedHashMap.put("contact_detection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel52", "ruleModel38", "ruleModel69", "ruleModel26"));
            linkedHashMap.put("mac_address", CollectionsKt__CollectionsKt.arrayListOf("ruleModel41", "ruleModel28", "ruleModel65", "ruleModel63"));
            linkedHashMap.put("tac_detecion", CollectionsKt__CollectionsKt.arrayListOf("ruleModel37", "ruleModel16", "ruleModel13", "ruleModel4"));
            linkedHashMap.put("station_detection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel15", "ruleModel71", "ruleModel6", "ruleModel32"));
            linkedHashMap.put("location_detection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel44", "ruleModel68", "ruleModel57", "ruleModel1"));
            linkedHashMap.put("applist_detection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel33", "ruleModel30", "ruleModel5", "ruleModel29", "ruleModel58", "ruleModel54", "ruleModel60", "ruleModel3", "ruleModel14", "ruleModel45", "ruleModel21", "ruleModel47"));
            linkedHashMap.put("android_id_detection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel22", "ruleModel35", "ruleModel50", "ruleModel11"));
            linkedHashMap.put("imsi_detection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel18", "ruleModel39", "ruleModel46", "ruleModel23"));
            linkedHashMap.put("oaid_detection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel56", "ruleModel7", "ruleModel31", "ruleModel19"));
            linkedHashMap.put("iccid_detection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel2", "ruleModel34", "ruleModel66", "ruleModel9"));
            linkedHashMap.put("ssid_detection", CollectionsKt__CollectionsKt.arrayListOf("ruleModel64", "ruleModel53", "ruleModel20", "ruleModel27"));
            return linkedHashMap;
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy((TransmissionDetectionRules$constPool$2) new Function0<LinkedHashMap<String, Object>>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$constPool$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, Object> invoke() {
            return new LinkedHashMap<>();
        }
    });
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy((TransmissionDetectionRules$fastSelectIds$2) new Function0<LinkedHashMap<Integer, ArrayList<String>>>() { // from class: com.bytedance.hardcode.TransmissionDetectionRules$fastSelectIds$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<Integer, ArrayList<String>> invoke() {
            LinkedHashMap<Integer, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put(-1, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0", "strategyModel1", "strategyModel2", "strategyModel3", "strategyModel4", "strategyModel5", "strategyModel6", "strategyModel7", "strategyModel8", "strategyModel9", "strategyModel10", "strategyModel11", "strategyModel12", "strategyModel13", "strategyModel14"));
            return linkedHashMap;
        }
    });
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS884S0100000_53(this, 29));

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
        return "3ceb3c9a0cc88c956d29ac91f11f77ad";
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
