package com.bytedance.hardcode;

import X.AbstractC716202k9;
import X.C027W;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ruler.base.interfaces.Operator;
import com.bytedance.ruler.base.models.RuleHardCodeModel;
import com.google.gson.JsonObject;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NetworkCommonParams extends AbstractC716202k9 {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"strategy_disable_oaid_uuid_mark\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"strategy_disable_uuid_mark\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_uuid_eq\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_mac_address_oaid_openudid\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_mac_address_oaid_uuid_match\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_mac_address_oaid_uuid_eq\"}", JsonObject.class);
            JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_mac_address_oaid_match\"}", JsonObject.class);
            JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_mac_address_oaid_eq\"}", JsonObject.class);
            JsonObject jsonObject9 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_mac_address_openudid_match\"}", JsonObject.class);
            JsonObject jsonObject10 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_mac_address_openudid_eq\"}", JsonObject.class);
            JsonObject jsonObject11 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_mac_address_uuid_eq\"}", JsonObject.class);
            JsonObject jsonObject12 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_mac_address_uuid_match\"}", JsonObject.class);
            JsonObject jsonObject13 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_mac_address\"}", JsonObject.class);
            JsonObject jsonObject14 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_oaid_eq\"}", JsonObject.class);
            JsonObject jsonObject15 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_match\"}", JsonObject.class);
            JsonObject jsonObject16 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_eq\"}", JsonObject.class);
            JsonObject jsonObject17 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_mac_address\"}", JsonObject.class);
            JsonObject jsonObject18 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_oaid\"}", JsonObject.class);
            JsonObject jsonObject19 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_none_match\"}", JsonObject.class);
            JsonObject jsonObject20 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_none_eq\"}", JsonObject.class);
            JsonObject jsonObject21 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_none_eq_host\"}", JsonObject.class);
            JsonObject jsonObject22 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_all_l0\"}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsJVMKt.listOf("zlink.toutiao.com");
            final List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf("z-qishui.activity");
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
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("strategyModel0", new RuleHardCodeModel("标记 oaid、uuid 使用场景 ", jsonObject, "(path in array_disable_oaid_uuid_mark)", "标记 oaid、uuid 使用场景 ", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_oaid_uuid_mark");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            })), TuplesKt.to("strategyModel1", new RuleHardCodeModel("标记 uuid 使用场景", jsonObject2, "(path in array_disable_uuid_mark)", "标记 uuid 使用场景", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_uuid_mark");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            })), TuplesKt.to("strategyModel2", new RuleHardCodeModel("禁用 aliyun_uuid、uuid", jsonObject3, "(path in disable_aliyun_uuid_uuid_eq)", "禁用 aliyun_uuid、uuid", (AnonymousClass3) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("disable_aliyun_uuid_uuid_eq");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            })), TuplesKt.to("strategyModel3", new RuleHardCodeModel("禁用 aliyun_uuid_mac_address_oaid_openudid", jsonObject4, "(path in array_disable_aliyun_uuid_mac_address_oaid_openudid)", "禁用 aliyun_uuid_mac_address_oaid_openudid", (AnonymousClass4) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.4
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_aliyun_uuid_mac_address_oaid_openudid");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            })), TuplesKt.to("strategyModel4", new RuleHardCodeModel("禁用 aliyun_uuid_mac_address_oaid_uuid_match", jsonObject5, "(path matches array_disable_aliyun_uuid_mac_address_oaid_uuid_match)", "禁用 aliyun_uuid_mac_address_oaid_uuid_match", (AnonymousClass5) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.5
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("matches");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), it.getValue("array_disable_aliyun_uuid_mac_address_oaid_uuid_match")));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel5", new RuleHardCodeModel("禁用 aliyun_uuid_mac_address_oaid_uuid_eq", jsonObject6, "(path in array_disable_aliyun_uuid_mac_address_oaid_uuid_eq)", "禁用 aliyun_uuid_mac_address_oaid_uuid_eq", (AnonymousClass6) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.6
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_aliyun_uuid_mac_address_oaid_uuid_eq");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            })), TuplesKt.to("strategyModel6", new RuleHardCodeModel("禁用 aliyun_uuid_mac_address_oaid_match", jsonObject7, "(path matches array_disable_aliyun_uuid_mac_address_oaid_match)", "禁用 aliyun_uuid_mac_address_oaid_match", (AnonymousClass7) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.7
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("matches");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), it.getValue("array_disable_aliyun_uuid_mac_address_oaid_match")));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel7", new RuleHardCodeModel("禁用 aliyun_uuid_mac_address_oaid_eq", jsonObject8, "(path in array_disable_aliyun_uuid_mac_address_oaid_eq)", "禁用 aliyun_uuid_mac_address_oaid_eq", (AnonymousClass8) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.8
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_aliyun_uuid_mac_address_oaid_eq");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            })), TuplesKt.to("strategyModel8", new RuleHardCodeModel("禁用 aliyun_uuid_mac_address_openudid_match", jsonObject9, "(path matches array_disable_aliyun_uuid_mac_address_openudid_match)", "禁用 aliyun_uuid_mac_address_openudid_match", (AnonymousClass9) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.9
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("matches");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), it.getValue("array_disable_aliyun_uuid_mac_address_openudid_match")));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel9", new RuleHardCodeModel("禁用 aliyun_uuid_mac_address_openudid_eq", jsonObject10, "(path in array_disable_aliyun_uuid_mac_address_openudid_eq)", "禁用 aliyun_uuid_mac_address_openudid_eq", (AnonymousClass10) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.10
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_aliyun_uuid_mac_address_openudid_eq");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            })), TuplesKt.to("strategyModel10", new RuleHardCodeModel("禁用 aliyun_uuid_mac_address_uuid_eq", jsonObject11, "(path in array_disable_aliyun_uuid_mac_address_uuid_eq)", "禁用 aliyun_uuid_mac_address_uuid_eq", (AnonymousClass11) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.11
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_aliyun_uuid_mac_address_uuid_eq");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            })), TuplesKt.to("strategyModel11", new RuleHardCodeModel("禁用 aliyun_uuid_mac_address_uuid_match", jsonObject12, "(path matches array_disable_aliyun_uuid_mac_address_uuid_match)", "禁用 aliyun_uuid_mac_address_uuid_match", (AnonymousClass12) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.12
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("matches");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), it.getValue("array_disable_aliyun_uuid_mac_address_uuid_match")));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel12", new RuleHardCodeModel("禁用 aliyun_uuid_mac_address", jsonObject13, "(path in array_disable_aliyun_uuid_mac_address)", "禁用 aliyun_uuid_mac_address", (AnonymousClass13) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.13
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_aliyun_uuid_mac_address");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            })), TuplesKt.to("strategyModel13", new RuleHardCodeModel("禁用 aliyun_uuid_oaid_eq", jsonObject14, "(path in array_disable_aliyun_uuid_oaid_eq)", "禁用 aliyun_uuid_oaid_eq", (AnonymousClass14) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.14
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_aliyun_uuid_oaid_eq");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            })), TuplesKt.to("strategyModel14", new RuleHardCodeModel("禁用 aliyun_uuid_match", jsonObject15, "(path matches array_disable_aliyun_uuid_match)", "禁用 aliyun_uuid_match", (AnonymousClass15) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.15
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("matches");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), it.getValue("array_disable_aliyun_uuid_match")));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel15", new RuleHardCodeModel("禁用 aliyun_uuid_eq", jsonObject16, "(path in array_disable_aliyun_uuid_eq)", "禁用 aliyun_uuid_eq", (AnonymousClass16) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.16
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_aliyun_uuid_eq");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            })), TuplesKt.to("strategyModel16", new RuleHardCodeModel("禁用 mac_address", jsonObject17, "(path matches array_disable_mac_address)", "禁用 mac_address", (AnonymousClass17) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.17
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("matches");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), it.getValue("array_disable_mac_address")));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel17", new RuleHardCodeModel("禁用 oaid", jsonObject18, "(path in array_disable_oaid)", "禁用 oaid", (AnonymousClass18) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.18
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_oaid");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            })), TuplesKt.to("strategyModel18", new RuleHardCodeModel("禁用 none_match", jsonObject19, "(path matches array_disable_none_match)", "禁用 none_match", (AnonymousClass19) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.19
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("matches");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), it.getValue("array_disable_none_match")));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel19", new RuleHardCodeModel("禁用 none_eq", jsonObject20, "(path in array_disable_none_eq)", "禁用 none_eq", (AnonymousClass20) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.20
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_none_eq");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            })), TuplesKt.to("strategyModel20", new RuleHardCodeModel("禁用 none_eq_host", jsonObject21, "(host endwith [\"zlink.toutiao.com\"]) || (host startwith [\"z-qishui.activity\"])", "禁用 none_eq_host", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.21
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("endwith");
                    Object objExecute2 = null;
                    boolean z = true;
                    if (operatorLIZ != null) {
                        objExecute = operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("host"), listListOf));
                    } else {
                        objExecute = null;
                    }
                    Intrinsics.checkNotNull(objExecute, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) objExecute).booleanValue()) {
                        Operator operatorLIZ2 = it.LIZ("startwith");
                        if (operatorLIZ2 != null) {
                            objExecute2 = operatorLIZ2.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("host"), listListOf2));
                        }
                        Intrinsics.checkNotNull(objExecute2, "null cannot be cast to non-null type kotlin.Boolean");
                        if (!((Boolean) objExecute2).booleanValue()) {
                            z = false;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("strategyModel21", new RuleHardCodeModel("禁用 all_l0", jsonObject22, "true", "禁用 all_l0", (AnonymousClass22) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategyMap$2.22
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })));
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.NetworkCommonParams$policies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"rm\",\"params\":[\"aliyun_uuid\",\"mac_address\",\"uuid\"]}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"rm\",\"params\":[\"aliyun_uuid\",\"mac_address\",\"oaid\",\"uuid\"]}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"rm\",\"params\":[\"aliyun_uuid\"]}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"rm\",\"params\":[\"aliyun_uuid\",\"mac_address\",\"oaid\"]}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"mark\",\"params\":[\"uuid\",\"oaid\"]}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"rm\",\"params\":[]}", JsonObject.class);
            JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"mark\",\"params\":[\"imei\",\"mac_address\",\"openudid\",\"uuid\",\"device_id\",\"locale\"]}", JsonObject.class);
            JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"rm\",\"params\":[\"aliyun_uuid\",\"mac_address\"]}", JsonObject.class);
            JsonObject jsonObject9 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"rm\",\"params\":[\"aliyun_uuid\",\"oaid\"]}", JsonObject.class);
            JsonObject jsonObject10 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"rm\",\"params\":[\"aliyun_uuid\",\"uuid\"]}", JsonObject.class);
            JsonObject jsonObject11 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"rm\",\"params\":[\"aliyun_uuid\",\"mac_address\",\"openudid\"]}", JsonObject.class);
            JsonObject jsonObject12 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"mark\",\"params\":[\"uuid\"]}", JsonObject.class);
            JsonObject jsonObject13 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"rm\",\"params\":[\"oaid\"]}", JsonObject.class);
            JsonObject jsonObject14 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"rm\",\"params\":[\"aliyun_uuid\",\"mac_address\",\"oaid\",\"openudid\"]}", JsonObject.class);
            JsonObject jsonObject15 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"mark\",\"params\":[\"imei\",\"mac_address\",\"uuid\",\"device_id\"]}", JsonObject.class);
            JsonObject jsonObject16 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"rm\",\"params\":[\"imei\",\"mac_address\",\"uuid\"]}", JsonObject.class);
            JsonObject jsonObject17 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"rm\",\"params\":[\"aliyun_uuid\",\"mac_address\",\"oaid\",\"openudid\",\"uuid\"]}", JsonObject.class);
            JsonObject jsonObject18 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"rm\",\"params\":[\"mac_address\"]}", JsonObject.class);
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
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("ruleModel0", new RuleHardCodeModel("禁用aliyun_uuid、mac_address、uuid规则", jsonObject, "true", "disable_aliyun_uuid_mac_address_uuid", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$policies$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel1", new RuleHardCodeModel("禁用aliyun_uuid、mac_address、oaid、uuid规则", jsonObject2, "true", "disable_aliyun_uuid_mac_address_oaid_uuid", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$policies$2.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel2", new RuleHardCodeModel("禁用aliyun_uuid规则", jsonObject3, "true", "disable_aliyun_uuid", (AnonymousClass3) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$policies$2.3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel3", new RuleHardCodeModel("禁用aliyun_uuid、mac_address、oaid规则", jsonObject4, "true", "disable_aliyun_uuid_mac_address_oaid", (AnonymousClass4) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$policies$2.4
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel4", new RuleHardCodeModel("标记 uuid、oaid 禁用场景", jsonObject5, "true", "rule_disable_oaid_uuid_mark", (AnonymousClass5) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$policies$2.5
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel5", new RuleHardCodeModel("无禁用规则", jsonObject6, "true", "disable_none", (AnonymousClass6) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$policies$2.6
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel6", new RuleHardCodeModel("隐私协议不同意禁用", jsonObject7, "(has_agreed_privacy == false)", "disable_for_privacy_alert", (AnonymousClass7) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$policies$2.7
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
            })), TuplesKt.to("ruleModel7", new RuleHardCodeModel("禁用aliyun_uuid、mac_address规则", jsonObject8, "true", "disable_aliyun_uuid_mac_address", (AnonymousClass8) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$policies$2.8
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel8", new RuleHardCodeModel("禁用aliyun_uuid、oaid规则", jsonObject9, "true", "disable_aliyun_uuid_oaid", (AnonymousClass9) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$policies$2.9
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel9", new RuleHardCodeModel("禁用 aliyun_uuid、uuid", jsonObject10, "true", "disable_aliyun_uuid_uuid", (AnonymousClass10) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$policies$2.10
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel10", new RuleHardCodeModel("禁用aliyun_uuid、mac_address、openudid规则", jsonObject11, "true", "disable_aliyun_uuid_mac_address_openudid", (AnonymousClass11) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$policies$2.11
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel11", new RuleHardCodeModel("标记 uuid 禁用场景", jsonObject12, "true", "rule_disable_uuid_mark", (AnonymousClass12) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$policies$2.12
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel12", new RuleHardCodeModel("禁用oaid规则", jsonObject13, "true", "disable_oaid", (AnonymousClass13) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$policies$2.13
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel13", new RuleHardCodeModel("禁用aliyun_uuid、mac_address、oaid、uuid、openudid", jsonObject14, "true", "disable_aliyun_uuid_mac_address_oaid_openudid", (AnonymousClass14) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$policies$2.14
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel14", new RuleHardCodeModel("青少年模式禁用", jsonObject15, "(is_teen_mode == true)", "disable_in_teenmode", (AnonymousClass15) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$policies$2.15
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
            })), TuplesKt.to("ruleModel15", new RuleHardCodeModel("基本模式禁用", jsonObject16, "(is_basic_mode == true)", "disable_in_basic_mode", (AnonymousClass16) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$policies$2.16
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
            })), TuplesKt.to("ruleModel16", new RuleHardCodeModel("禁用所有l0", jsonObject17, "true", "disable_all_l0", (AnonymousClass17) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$policies$2.17
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel17", new RuleHardCodeModel("禁用mac_address规则", jsonObject18, "true", "disable_mac_address", (AnonymousClass18) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$policies$2.18
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })));
        }
    });
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((NetworkCommonParams$strategies$2) new Function0<LinkedHashMap<String, ArrayList<String>>>() { // from class: com.bytedance.hardcode.NetworkCommonParams$strategies$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, ArrayList<String>> invoke() {
            LinkedHashMap<String, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put("disable_aliyun_uuid_eq", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel2"));
            linkedHashMap.put("disable_aliyun_uuid_oaid_eq", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel8"));
            linkedHashMap.put("disable_mac_address", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel17"));
            linkedHashMap.put("disable_aliyun_uuid_mac_address_oaid_uuid_eq", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel1"));
            linkedHashMap.put("disable_none_match", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel5"));
            linkedHashMap.put("disable_aliyun_uuid_mac_address_openudid_match", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel10"));
            linkedHashMap.put("disable_none_eq_host", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel5"));
            linkedHashMap.put("disable_aliyun_uuid_mac_address_openudid_eq", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel10"));
            linkedHashMap.put("disable_aliyun_uuid_mac_address_oaid_match", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel3"));
            linkedHashMap.put("strategy_disable_oaid_uuid_mark", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel4"));
            linkedHashMap.put("disable_aliyun_uuid_uuid_eq", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel9"));
            linkedHashMap.put("disable_aliyun_uuid_mac_address_oaid_openudid", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel13"));
            linkedHashMap.put("strategy_disable_uuid_mark", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel11"));
            linkedHashMap.put("disable_aliyun_uuid_mac_address_oaid_eq", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel3"));
            linkedHashMap.put("disable_none_eq", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel5"));
            linkedHashMap.put("disable_aliyun_uuid_mac_address_uuid_eq", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel0"));
            linkedHashMap.put("disable_aliyun_uuid_match", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel2"));
            linkedHashMap.put("disable_aliyun_uuid_mac_address_oaid_uuid_match", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel1"));
            linkedHashMap.put("disable_oaid", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel12"));
            linkedHashMap.put("disable_aliyun_uuid_mac_address", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel7"));
            linkedHashMap.put("disable_aliyun_uuid_mac_address_uuid_match", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel15", "ruleModel14", "ruleModel0"));
            linkedHashMap.put("disable_all_l0", CollectionsKt__CollectionsKt.arrayListOf("ruleModel16"));
            return linkedHashMap;
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(91));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy((NetworkCommonParams$fastSelectIds$2) new Function0<LinkedHashMap<Integer, ArrayList<String>>>() { // from class: com.bytedance.hardcode.NetworkCommonParams$fastSelectIds$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<Integer, ArrayList<String>> invoke() {
            LinkedHashMap<Integer, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put(-1, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0", "strategyModel1", "strategyModel2", "strategyModel3", "strategyModel4", "strategyModel5", "strategyModel6", "strategyModel7", "strategyModel8", "strategyModel9", "strategyModel10", "strategyModel11", "strategyModel12", "strategyModel13", "strategyModel14", "strategyModel15", "strategyModel16", "strategyModel17", "strategyModel18", "strategyModel19", "strategyModel20", "strategyModel21"));
            return linkedHashMap;
        }
    });
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new Function0<ArrayList<RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"strategy_disable_oaid_uuid_mark\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"strategy_disable_uuid_mark\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_uuid_eq\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_mac_address_oaid_openudid\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_mac_address_oaid_uuid_match\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_mac_address_oaid_uuid_eq\"}", JsonObject.class);
            JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_mac_address_oaid_match\"}", JsonObject.class);
            JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_mac_address_oaid_eq\"}", JsonObject.class);
            JsonObject jsonObject9 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_mac_address_openudid_match\"}", JsonObject.class);
            JsonObject jsonObject10 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_mac_address_openudid_eq\"}", JsonObject.class);
            JsonObject jsonObject11 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_mac_address_uuid_eq\"}", JsonObject.class);
            JsonObject jsonObject12 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_mac_address_uuid_match\"}", JsonObject.class);
            JsonObject jsonObject13 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_mac_address\"}", JsonObject.class);
            JsonObject jsonObject14 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_oaid_eq\"}", JsonObject.class);
            JsonObject jsonObject15 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_match\"}", JsonObject.class);
            JsonObject jsonObject16 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_aliyun_uuid_eq\"}", JsonObject.class);
            JsonObject jsonObject17 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_mac_address\"}", JsonObject.class);
            JsonObject jsonObject18 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_oaid\"}", JsonObject.class);
            JsonObject jsonObject19 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_none_match\"}", JsonObject.class);
            JsonObject jsonObject20 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_none_eq\"}", JsonObject.class);
            JsonObject jsonObject21 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_none_eq_host\"}", JsonObject.class);
            JsonObject jsonObject22 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"disable_all_l0\"}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsJVMKt.listOf("zlink.toutiao.com");
            final List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf("z-qishui.activity");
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
            return CollectionsKt__CollectionsKt.arrayListOf(new RuleHardCodeModel("标记 oaid、uuid 使用场景 ", jsonObject, "(path in array_disable_oaid_uuid_mark)", "标记 oaid、uuid 使用场景 ", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_oaid_uuid_mark");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            }), new RuleHardCodeModel("标记 uuid 使用场景", jsonObject2, "(path in array_disable_uuid_mark)", "标记 uuid 使用场景", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_uuid_mark");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            }), new RuleHardCodeModel("禁用 aliyun_uuid、uuid", jsonObject3, "(path in disable_aliyun_uuid_uuid_eq)", "禁用 aliyun_uuid、uuid", (AnonymousClass3) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("disable_aliyun_uuid_uuid_eq");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            }), new RuleHardCodeModel("禁用 aliyun_uuid_mac_address_oaid_openudid", jsonObject4, "(path in array_disable_aliyun_uuid_mac_address_oaid_openudid)", "禁用 aliyun_uuid_mac_address_oaid_openudid", (AnonymousClass4) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.4
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_aliyun_uuid_mac_address_oaid_openudid");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            }), new RuleHardCodeModel("禁用 aliyun_uuid_mac_address_oaid_uuid_match", jsonObject5, "(path matches array_disable_aliyun_uuid_mac_address_oaid_uuid_match)", "禁用 aliyun_uuid_mac_address_oaid_uuid_match", (AnonymousClass5) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.5
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("matches");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), it.getValue("array_disable_aliyun_uuid_mac_address_oaid_uuid_match")));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("禁用 aliyun_uuid_mac_address_oaid_uuid_eq", jsonObject6, "(path in array_disable_aliyun_uuid_mac_address_oaid_uuid_eq)", "禁用 aliyun_uuid_mac_address_oaid_uuid_eq", (AnonymousClass6) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.6
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_aliyun_uuid_mac_address_oaid_uuid_eq");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            }), new RuleHardCodeModel("禁用 aliyun_uuid_mac_address_oaid_match", jsonObject7, "(path matches array_disable_aliyun_uuid_mac_address_oaid_match)", "禁用 aliyun_uuid_mac_address_oaid_match", (AnonymousClass7) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.7
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("matches");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), it.getValue("array_disable_aliyun_uuid_mac_address_oaid_match")));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("禁用 aliyun_uuid_mac_address_oaid_eq", jsonObject8, "(path in array_disable_aliyun_uuid_mac_address_oaid_eq)", "禁用 aliyun_uuid_mac_address_oaid_eq", (AnonymousClass8) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.8
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_aliyun_uuid_mac_address_oaid_eq");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            }), new RuleHardCodeModel("禁用 aliyun_uuid_mac_address_openudid_match", jsonObject9, "(path matches array_disable_aliyun_uuid_mac_address_openudid_match)", "禁用 aliyun_uuid_mac_address_openudid_match", (AnonymousClass9) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.9
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("matches");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), it.getValue("array_disable_aliyun_uuid_mac_address_openudid_match")));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("禁用 aliyun_uuid_mac_address_openudid_eq", jsonObject10, "(path in array_disable_aliyun_uuid_mac_address_openudid_eq)", "禁用 aliyun_uuid_mac_address_openudid_eq", (AnonymousClass10) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.10
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_aliyun_uuid_mac_address_openudid_eq");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            }), new RuleHardCodeModel("禁用 aliyun_uuid_mac_address_uuid_eq", jsonObject11, "(path in array_disable_aliyun_uuid_mac_address_uuid_eq)", "禁用 aliyun_uuid_mac_address_uuid_eq", (AnonymousClass11) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.11
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_aliyun_uuid_mac_address_uuid_eq");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            }), new RuleHardCodeModel("禁用 aliyun_uuid_mac_address_uuid_match", jsonObject12, "(path matches array_disable_aliyun_uuid_mac_address_uuid_match)", "禁用 aliyun_uuid_mac_address_uuid_match", (AnonymousClass12) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.12
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("matches");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), it.getValue("array_disable_aliyun_uuid_mac_address_uuid_match")));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("禁用 aliyun_uuid_mac_address", jsonObject13, "(path in array_disable_aliyun_uuid_mac_address)", "禁用 aliyun_uuid_mac_address", (AnonymousClass13) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.13
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_aliyun_uuid_mac_address");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            }), new RuleHardCodeModel("禁用 aliyun_uuid_oaid_eq", jsonObject14, "(path in array_disable_aliyun_uuid_oaid_eq)", "禁用 aliyun_uuid_oaid_eq", (AnonymousClass14) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.14
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_aliyun_uuid_oaid_eq");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            }), new RuleHardCodeModel("禁用 aliyun_uuid_match", jsonObject15, "(path matches array_disable_aliyun_uuid_match)", "禁用 aliyun_uuid_match", (AnonymousClass15) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.15
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("matches");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), it.getValue("array_disable_aliyun_uuid_match")));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("禁用 aliyun_uuid_eq", jsonObject16, "(path in array_disable_aliyun_uuid_eq)", "禁用 aliyun_uuid_eq", (AnonymousClass16) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.16
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_aliyun_uuid_eq");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            }), new RuleHardCodeModel("禁用 mac_address", jsonObject17, "(path matches array_disable_mac_address)", "禁用 mac_address", (AnonymousClass17) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.17
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("matches");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), it.getValue("array_disable_mac_address")));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("禁用 oaid", jsonObject18, "(path in array_disable_oaid)", "禁用 oaid", (AnonymousClass18) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.18
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_oaid");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            }), new RuleHardCodeModel("禁用 none_match", jsonObject19, "(path matches array_disable_none_match)", "禁用 none_match", (AnonymousClass19) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.19
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("matches");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), it.getValue("array_disable_none_match")));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("禁用 none_eq", jsonObject20, "(path in array_disable_none_eq)", "禁用 none_eq", (AnonymousClass20) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.20
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("array_disable_none_eq");
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(((Collection) value).contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                }
            }), new RuleHardCodeModel("禁用 none_eq_host", jsonObject21, "(host endwith [\"zlink.toutiao.com\"]) || (host startwith [\"z-qishui.activity\"])", "禁用 none_eq_host", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.21
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("endwith");
                    Object objExecute2 = null;
                    boolean z = true;
                    if (operatorLIZ != null) {
                        objExecute = operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("host"), listListOf));
                    } else {
                        objExecute = null;
                    }
                    Intrinsics.checkNotNull(objExecute, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) objExecute).booleanValue()) {
                        Operator operatorLIZ2 = it.LIZ("startwith");
                        if (operatorLIZ2 != null) {
                            objExecute2 = operatorLIZ2.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("host"), listListOf2));
                        }
                        Intrinsics.checkNotNull(objExecute2, "null cannot be cast to non-null type kotlin.Boolean");
                        if (!((Boolean) objExecute2).booleanValue()) {
                            z = false;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            }), new RuleHardCodeModel("禁用 all_l0", jsonObject22, "true", "禁用 all_l0", (AnonymousClass22) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.NetworkCommonParams$ruleHardCodeModelList$2.22
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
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
        return true;
    }

    @Override // X.AbstractC716202k9
    public final void LJII() {
    }

    @Override // X.AbstractC716202k9
    public final String LJIIJ() {
        return "60b0331333fa4200462c98c1a6f21cd1";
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
