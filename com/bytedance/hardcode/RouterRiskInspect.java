package com.bytedance.hardcode;

import X.AbstractC716202k9;
import X.C027W;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ruler.base.models.RuleHardCodeModel;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RouterRiskInspect extends AbstractC716202k9 {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.RouterRiskInspect$strategyMap$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"external_traffic\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"first_landing_route\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"highrisk_route_from_external\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"lowrisk_route_from_external\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"unknownrisk_route_from_external\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"default\"}", JsonObject.class);
            Intrinsics.checkNotNull(jsonObject);
            Intrinsics.checkNotNull(jsonObject2);
            Intrinsics.checkNotNull(jsonObject3);
            Intrinsics.checkNotNull(jsonObject4);
            Intrinsics.checkNotNull(jsonObject5);
            Intrinsics.checkNotNull(jsonObject6);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("strategyModel0", new RuleHardCodeModel("唤入流量自身", jsonObject, "(is_external_self == true)", "唤入流量自身", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$strategyMap$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("is_external_self");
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
            })), TuplesKt.to("strategyModel1", new RuleHardCodeModel("唤入流量一跳路由", jsonObject2, "(first_landing == true)", "唤入流量一跳路由", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$strategyMap$2.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("first_landing");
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
            })), TuplesKt.to("strategyModel2", new RuleHardCodeModel("唤入高风险链路的后继流量", jsonObject3, "(follow_external == true) && (prev_risk >= 700)", "唤入高风险链路的后继流量", (AnonymousClass3) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$strategyMap$2.3
                /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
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
                        java.lang.String r0 = "follow_external"
                        java.lang.Object r2 = r7.getValue(r0)
                        boolean r1 = r2 instanceof java.lang.Boolean
                        r0 = 0
                        if (r1 == 0) goto L59
                        java.lang.Boolean r2 = (java.lang.Boolean) r2
                    L14:
                        r5 = 1
                        if (r2 == 0) goto L1d
                        boolean r0 = r2.booleanValue()
                        if (r0 != r5) goto L57
                    L1d:
                        java.lang.String r2 = "prev_risk"
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Long
                        if (r0 == 0) goto L3b
                        java.lang.Long r1 = (java.lang.Long) r1
                        if (r1 == 0) goto L3b
                        long r3 = r1.longValue()
                    L30:
                        r1 = 700(0x2bc, double:3.46E-321)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 < 0) goto L57
                    L36:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
                        return r0
                    L3b:
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto L57
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto L57
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        if (r0 == 0) goto L57
                        long r3 = r0.longValue()
                        goto L30
                    L57:
                        r5 = 0
                        goto L36
                    L59:
                        r2 = r0
                        goto L14
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.RouterRiskInspect$strategyMap$2.AnonymousClass3.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("strategyModel3", new RuleHardCodeModel("唤入低风险链路的后继流量", jsonObject4, "(follow_external == true) && (prev_risk <= 300)", "唤入低风险链路的后继流量", (AnonymousClass4) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$strategyMap$2.4
                /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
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
                        java.lang.String r0 = "follow_external"
                        java.lang.Object r2 = r7.getValue(r0)
                        boolean r1 = r2 instanceof java.lang.Boolean
                        r0 = 0
                        if (r1 == 0) goto L59
                        java.lang.Boolean r2 = (java.lang.Boolean) r2
                    L14:
                        r5 = 1
                        if (r2 == 0) goto L1d
                        boolean r0 = r2.booleanValue()
                        if (r0 != r5) goto L57
                    L1d:
                        java.lang.String r2 = "prev_risk"
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Long
                        if (r0 == 0) goto L3b
                        java.lang.Long r1 = (java.lang.Long) r1
                        if (r1 == 0) goto L3b
                        long r3 = r1.longValue()
                    L30:
                        r1 = 300(0x12c, double:1.48E-321)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 > 0) goto L57
                    L36:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
                        return r0
                    L3b:
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto L36
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto L36
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        if (r0 == 0) goto L36
                        long r3 = r0.longValue()
                        goto L30
                    L57:
                        r5 = 0
                        goto L36
                    L59:
                        r2 = r0
                        goto L14
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.RouterRiskInspect$strategyMap$2.AnonymousClass4.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("strategyModel4", new RuleHardCodeModel("唤入未知链路的后继流量", jsonObject5, "(follow_external == true) && (prev_risk == 500)", "唤入未知链路的后继流量", (AnonymousClass5) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$strategyMap$2.5
                /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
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
                        java.lang.String r0 = "follow_external"
                        java.lang.Object r2 = r7.getValue(r0)
                        boolean r1 = r2 instanceof java.lang.Boolean
                        r0 = 0
                        if (r1 == 0) goto L59
                        java.lang.Boolean r2 = (java.lang.Boolean) r2
                    L14:
                        r5 = 1
                        if (r2 == 0) goto L1d
                        boolean r0 = r2.booleanValue()
                        if (r0 != r5) goto L57
                    L1d:
                        java.lang.String r2 = "prev_risk"
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Long
                        if (r0 == 0) goto L3b
                        java.lang.Long r1 = (java.lang.Long) r1
                        if (r1 == 0) goto L3b
                        long r3 = r1.longValue()
                    L30:
                        r1 = 500(0x1f4, double:2.47E-321)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 != 0) goto L57
                    L36:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
                        return r0
                    L3b:
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto L57
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto L57
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        if (r0 == 0) goto L57
                        long r3 = r0.longValue()
                        goto L30
                    L57:
                        r5 = 0
                        goto L36
                    L59:
                        r2 = r0
                        goto L14
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.RouterRiskInspect$strategyMap$2.AnonymousClass5.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("strategyModel5", new RuleHardCodeModel("默认", jsonObject6, "true", "默认", (AnonymousClass6) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$strategyMap$2.6
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })));
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.RouterRiskInspect$policies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"risk\":300}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"risk\":700}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"risk\":500}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"webcast_room", "webcast_room_draw"});
            final List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf("im_");
            final List listListOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"", "/"});
            final List listListOf4 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"webview", "webview_popup", "adwebview", "webcast_webview"});
            final List listListOf5 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https", "http"});
            Intrinsics.checkNotNull(jsonObject);
            Intrinsics.checkNotNull(jsonObject2);
            Intrinsics.checkNotNull(jsonObject3);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("ruleModel0", new RuleHardCodeModel("低风险", jsonObject, "true", "low_risk", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$policies$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel1", new RuleHardCodeModel("携带url路由", jsonObject2, "((isNull(query) == false) && (query hasKey \"url\")) || ((isNull(query) == false) && (query hasKey \"surl\")) || ((isNull(query) == false) && (query hasKey \"redirect_url\")) || ((isNull(query) == false) && (query hasKey \"fallback_url\"))", "url_router", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$policies$2.2
                /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
                /* JADX WARN: Removed duplicated region for block: B:38:0x00b1  */
                /* JADX WARN: Removed duplicated region for block: B:55:0x00ff  */
                /* JADX WARN: Removed duplicated region for block: B:71:0x014a  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r12) {
                    /*
                        Method dump skipped, instructions count: 342
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.RouterRiskInspect$policies$2.AnonymousClass2.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel2", new RuleHardCodeModel("直播间路由", jsonObject2, "(isNull(\"host\") == false) && (host in [\"webcast_room\",\"webcast_room_draw\"]) && (query hasKey \"schema\")", "webcast_room", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$policies$2.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:20:0x0072  */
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
                        java.lang.String r0 = "isNull"
                        com.bytedance.ruler.base.interfaces.Func r1 = r7.getFunc(r0)
                        java.lang.String r2 = "host"
                        r5 = 0
                        if (r1 == 0) goto L74
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r2)
                        java.lang.Object r1 = r1.execute(r0)
                    L1a:
                        boolean r0 = r1 instanceof java.lang.Boolean
                        if (r0 == 0) goto L72
                        java.lang.Boolean r1 = (java.lang.Boolean) r1
                        r4 = 1
                        if (r1 == 0) goto L72
                        boolean r0 = r1.booleanValue()
                        r0 = r0 ^ 1
                        r3 = 0
                        if (r0 == 0) goto L72
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.Object r0 = r7.getValue(r2)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L72
                        java.lang.String r0 = "hasKey"
                        com.bytedance.ruler.base.interfaces.Operator r2 = r7.LIZ(r0)
                        if (r2 == 0) goto L5f
                        r0 = 2
                        java.lang.Object[] r1 = new java.lang.Object[r0]
                        java.lang.String r0 = "query"
                        java.lang.Object r0 = r7.getValue(r0)
                        r1[r3] = r0
                        java.lang.String r0 = "schema"
                        r1[r4] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r5 = r2.execute(r0)
                    L5f:
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r0)
                        java.lang.Boolean r5 = (java.lang.Boolean) r5
                        boolean r0 = r5.booleanValue()
                        if (r0 == 0) goto L72
                    L6d:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
                        return r0
                    L72:
                        r4 = 0
                        goto L6d
                    L74:
                        r1 = r5
                        goto L1a
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.RouterRiskInspect$policies$2.AnonymousClass3.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel3", new RuleHardCodeModel("未知风险", jsonObject3, "true", "unknown_risk", (AnonymousClass4) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$policies$2.4
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel4", new RuleHardCodeModel("高风险", jsonObject2, "true", "high_risk", (AnonymousClass5) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$policies$2.5
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel5", new RuleHardCodeModel("exemption_external_safety_im", jsonObject, "((biz_token startwith [\"im_\"]) && (biz_token != \"im_share_web\")) || ((biz_token startwith [\"im_\"]) && (!(url contains \"http\") == true))", "exemption_external_safety_im", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$policies$2.6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
                /* JADX WARN: Removed duplicated region for block: B:16:0x0054  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r10) {
                    /*
                        r9 = this;
                        X.027W r10 = (X.C027W) r10
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                        java.lang.String r2 = "startwith"
                        com.bytedance.ruler.base.interfaces.Operator r3 = r10.LIZ(r2)
                        java.lang.String r7 = "biz_token"
                        r6 = 2
                        r5 = 0
                        r8 = 0
                        r4 = 1
                        if (r3 == 0) goto Lb9
                        java.lang.Object[] r1 = new java.lang.Object[r6]
                        java.lang.Object r0 = r10.getValue(r7)
                        r1[r8] = r0
                        java.util.List<java.lang.String> r0 = r2
                        r1[r4] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r0 = r3.execute(r0)
                    L2a:
                        java.lang.String r3 = "null cannot be cast to non-null type kotlin.Boolean"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L54
                        java.lang.Object r1 = r10.getValue(r7)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L42
                        if (r1 != 0) goto L44
                    L42:
                        java.lang.String r1 = ""
                    L44:
                        java.lang.String r0 = "im_share_web"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        r0 = r0 ^ 1
                        if (r0 == 0) goto L54
                    L4e:
                        r8 = 1
                    L4f:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r8)
                        return r0
                    L54:
                        com.bytedance.ruler.base.interfaces.Operator r2 = r10.LIZ(r2)
                        if (r2 == 0) goto Lb7
                        java.lang.Object[] r1 = new java.lang.Object[r6]
                        java.lang.Object r0 = r10.getValue(r7)
                        r1[r8] = r0
                        java.util.List<java.lang.String> r0 = r2
                        r1[r4] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r0 = r2.execute(r0)
                    L6e:
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L4f
                        java.lang.String r0 = "!"
                        com.bytedance.ruler.base.interfaces.Operator r3 = r10.LIZ(r0)
                        if (r3 == 0) goto La8
                        java.lang.String r0 = "contains"
                        com.bytedance.ruler.base.interfaces.Operator r2 = r10.LIZ(r0)
                        if (r2 == 0) goto La0
                        java.lang.Object[] r1 = new java.lang.Object[r6]
                        java.lang.String r0 = "url"
                        java.lang.Object r0 = r10.getValue(r0)
                        r1[r8] = r0
                        java.lang.String r0 = "http"
                        r1[r4] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r5 = r2.execute(r0)
                    La0:
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r5)
                        java.lang.Object r5 = r3.execute(r0)
                    La8:
                        boolean r0 = r5 instanceof java.lang.Boolean
                        if (r0 == 0) goto L4e
                        java.lang.Boolean r5 = (java.lang.Boolean) r5
                        if (r5 == 0) goto L4e
                        boolean r0 = r5.booleanValue()
                        if (r0 != r4) goto L4f
                        goto L4e
                    Lb7:
                        r0 = r5
                        goto L6e
                    Lb9:
                        r0 = r5
                        goto L2a
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.RouterRiskInspect$policies$2.AnonymousClass6.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel6", new RuleHardCodeModel("schema_main", jsonObject2, "(host == \"main\") && (path in [\"\",\"/\"])", "schema_main", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$policies$2.7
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
                        java.lang.String r0 = "host"
                        java.lang.Object r1 = r3.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L13
                        if (r1 != 0) goto L15
                    L13:
                        java.lang.String r1 = ""
                    L15:
                        java.lang.String r0 = "main"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L38
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "path"
                        java.lang.Object r0 = r3.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L38
                        r0 = 1
                    L33:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L38:
                        r0 = 0
                        goto L33
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.RouterRiskInspect$policies$2.AnonymousClass7.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel7", new RuleHardCodeModel("webview路由", jsonObject2, "(isNull(host) == false) && (host in [\"webview\",\"webview_popup\",\"adwebview\",\"webcast_webview\"])", "webview_router", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$policies$2.8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r5) {
                    /*
                        r4 = this;
                        X.027W r5 = (X.C027W) r5
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                        java.lang.String r0 = "isNull"
                        com.bytedance.ruler.base.interfaces.Func r2 = r5.getFunc(r0)
                        java.lang.String r3 = "host"
                        r1 = 0
                        if (r2 == 0) goto L1e
                        java.lang.Object r0 = r5.getValue(r3)
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                        java.lang.Object r1 = r2.execute(r0)
                    L1e:
                        boolean r0 = r1 instanceof java.lang.Boolean
                        if (r0 == 0) goto L46
                        java.lang.Boolean r1 = (java.lang.Boolean) r1
                        r2 = 1
                        if (r1 == 0) goto L46
                        boolean r0 = r1.booleanValue()
                        r0 = r0 ^ 1
                        if (r0 == 0) goto L46
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.Object r0 = r5.getValue(r3)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L46
                    L41:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
                        return r0
                    L46:
                        r2 = 0
                        goto L41
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.RouterRiskInspect$policies$2.AnonymousClass8.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel8", new RuleHardCodeModel("跳转内容为https", jsonObject2, "(scheme in [\"https\",\"http\"])", "https_data", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$policies$2.9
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
                    return Boolean.valueOf(list.contains(it.getValue("scheme")));
                }
            })));
        }
    });
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((RouterRiskInspect$strategies$2) new Function0<LinkedHashMap<String, ArrayList<String>>>() { // from class: com.bytedance.hardcode.RouterRiskInspect$strategies$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, ArrayList<String>> invoke() {
            LinkedHashMap<String, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put("first_landing_route", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5", "ruleModel7", "ruleModel1", "ruleModel2", "ruleModel8", "ruleModel6", "ruleModel0", "ruleModel3"));
            linkedHashMap.put("default", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0"));
            linkedHashMap.put("external_traffic", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5", "ruleModel4"));
            linkedHashMap.put("unknownrisk_route_from_external", CollectionsKt__CollectionsKt.arrayListOf("ruleModel3"));
            linkedHashMap.put("highrisk_route_from_external", CollectionsKt__CollectionsKt.arrayListOf("ruleModel7", "ruleModel1", "ruleModel2", "ruleModel8", "ruleModel0", "ruleModel3"));
            linkedHashMap.put("lowrisk_route_from_external", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0"));
            return linkedHashMap;
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy((RouterRiskInspect$constPool$2) new Function0<LinkedHashMap<String, Object>>() { // from class: com.bytedance.hardcode.RouterRiskInspect$constPool$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, Object> invoke() {
            return new LinkedHashMap<>();
        }
    });
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy((RouterRiskInspect$fastSelectIds$2) new Function0<LinkedHashMap<Integer, ArrayList<String>>>() { // from class: com.bytedance.hardcode.RouterRiskInspect$fastSelectIds$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<Integer, ArrayList<String>> invoke() {
            LinkedHashMap<Integer, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put(-1, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0", "strategyModel1", "strategyModel2", "strategyModel3", "strategyModel4", "strategyModel5"));
            return linkedHashMap;
        }
    });
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new Function0<ArrayList<RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.RouterRiskInspect$ruleHardCodeModelList$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"external_traffic\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"first_landing_route\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"highrisk_route_from_external\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"lowrisk_route_from_external\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"unknownrisk_route_from_external\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"default\"}", JsonObject.class);
            Intrinsics.checkNotNull(jsonObject);
            Intrinsics.checkNotNull(jsonObject2);
            Intrinsics.checkNotNull(jsonObject3);
            Intrinsics.checkNotNull(jsonObject4);
            Intrinsics.checkNotNull(jsonObject5);
            Intrinsics.checkNotNull(jsonObject6);
            return CollectionsKt__CollectionsKt.arrayListOf(new RuleHardCodeModel("唤入流量自身", jsonObject, "(is_external_self == true)", "唤入流量自身", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$ruleHardCodeModelList$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("is_external_self");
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
            }), new RuleHardCodeModel("唤入流量一跳路由", jsonObject2, "(first_landing == true)", "唤入流量一跳路由", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$ruleHardCodeModelList$2.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("first_landing");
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
            }), new RuleHardCodeModel("唤入高风险链路的后继流量", jsonObject3, "(follow_external == true) && (prev_risk >= 700)", "唤入高风险链路的后继流量", (AnonymousClass3) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$ruleHardCodeModelList$2.3
                /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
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
                        java.lang.String r0 = "follow_external"
                        java.lang.Object r2 = r7.getValue(r0)
                        boolean r1 = r2 instanceof java.lang.Boolean
                        r0 = 0
                        if (r1 == 0) goto L59
                        java.lang.Boolean r2 = (java.lang.Boolean) r2
                    L14:
                        r5 = 1
                        if (r2 == 0) goto L1d
                        boolean r0 = r2.booleanValue()
                        if (r0 != r5) goto L57
                    L1d:
                        java.lang.String r2 = "prev_risk"
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Long
                        if (r0 == 0) goto L3b
                        java.lang.Long r1 = (java.lang.Long) r1
                        if (r1 == 0) goto L3b
                        long r3 = r1.longValue()
                    L30:
                        r1 = 700(0x2bc, double:3.46E-321)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 < 0) goto L57
                    L36:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
                        return r0
                    L3b:
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto L57
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto L57
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        if (r0 == 0) goto L57
                        long r3 = r0.longValue()
                        goto L30
                    L57:
                        r5 = 0
                        goto L36
                    L59:
                        r2 = r0
                        goto L14
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.RouterRiskInspect$ruleHardCodeModelList$2.AnonymousClass3.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("唤入低风险链路的后继流量", jsonObject4, "(follow_external == true) && (prev_risk <= 300)", "唤入低风险链路的后继流量", (AnonymousClass4) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$ruleHardCodeModelList$2.4
                /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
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
                        java.lang.String r0 = "follow_external"
                        java.lang.Object r2 = r7.getValue(r0)
                        boolean r1 = r2 instanceof java.lang.Boolean
                        r0 = 0
                        if (r1 == 0) goto L59
                        java.lang.Boolean r2 = (java.lang.Boolean) r2
                    L14:
                        r5 = 1
                        if (r2 == 0) goto L1d
                        boolean r0 = r2.booleanValue()
                        if (r0 != r5) goto L57
                    L1d:
                        java.lang.String r2 = "prev_risk"
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Long
                        if (r0 == 0) goto L3b
                        java.lang.Long r1 = (java.lang.Long) r1
                        if (r1 == 0) goto L3b
                        long r3 = r1.longValue()
                    L30:
                        r1 = 300(0x12c, double:1.48E-321)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 > 0) goto L57
                    L36:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
                        return r0
                    L3b:
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto L36
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto L36
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        if (r0 == 0) goto L36
                        long r3 = r0.longValue()
                        goto L30
                    L57:
                        r5 = 0
                        goto L36
                    L59:
                        r2 = r0
                        goto L14
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.RouterRiskInspect$ruleHardCodeModelList$2.AnonymousClass4.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("唤入未知链路的后继流量", jsonObject5, "(follow_external == true) && (prev_risk == 500)", "唤入未知链路的后继流量", (AnonymousClass5) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$ruleHardCodeModelList$2.5
                /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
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
                        java.lang.String r0 = "follow_external"
                        java.lang.Object r2 = r7.getValue(r0)
                        boolean r1 = r2 instanceof java.lang.Boolean
                        r0 = 0
                        if (r1 == 0) goto L59
                        java.lang.Boolean r2 = (java.lang.Boolean) r2
                    L14:
                        r5 = 1
                        if (r2 == 0) goto L1d
                        boolean r0 = r2.booleanValue()
                        if (r0 != r5) goto L57
                    L1d:
                        java.lang.String r2 = "prev_risk"
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Long
                        if (r0 == 0) goto L3b
                        java.lang.Long r1 = (java.lang.Long) r1
                        if (r1 == 0) goto L3b
                        long r3 = r1.longValue()
                    L30:
                        r1 = 500(0x1f4, double:2.47E-321)
                        int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                        if (r0 != 0) goto L57
                    L36:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
                        return r0
                    L3b:
                        java.lang.Object r1 = r7.getValue(r2)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto L57
                        java.lang.Integer r1 = (java.lang.Integer) r1
                        if (r1 == 0) goto L57
                        int r0 = r1.intValue()
                        long r0 = (long) r0
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        if (r0 == 0) goto L57
                        long r3 = r0.longValue()
                        goto L30
                    L57:
                        r5 = 0
                        goto L36
                    L59:
                        r2 = r0
                        goto L14
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.RouterRiskInspect$ruleHardCodeModelList$2.AnonymousClass5.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("默认", jsonObject6, "true", "默认", (AnonymousClass6) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterRiskInspect$ruleHardCodeModelList$2.6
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
        return true;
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
        return "4700c8a4b778bbd14cd6dfc64a03f567";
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
