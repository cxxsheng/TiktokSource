package com.bytedance.hardcode;

import X.AbstractC716202k9;
import X.C027W;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.base.interfaces.Operator;
import com.bytedance.ruler.base.models.RuleHardCodeModel;
import com.google.gson.JsonObject;
import com.tt.miniapphost.AppbrandHostConstants;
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
public final class Zijieapi extends AbstractC716202k9 {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.Zijieapi$strategyMap$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"exemption_list\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"zijieurl.cn\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"awemeughun.com\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"jinritemai.com\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ecombdapi.com\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"zijieapi.com\"}", JsonObject.class);
            JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"amemv.com\"}", JsonObject.class);
            JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"default\"}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"favicon.ico", ".html", ".gif"});
            final List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf("dig");
            final List listListOf3 = CollectionsKt__CollectionsJVMKt.listOf("activity");
            final List listListOf4 = CollectionsKt__CollectionsJVMKt.listOf("imapi");
            final List listListOf5 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ec", "ecom", "lianmengapi"});
            final List listListOf6 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ma", "minigame", "mon", "imapi", "mssdk", "abtest", "polaris", "bsync", "tnc"});
            final List listListOf7 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"api", "webcast", "log", "tsearch", "rtlog"});
            Intrinsics.checkNotNull(jsonObject);
            Intrinsics.checkNotNull(jsonObject2);
            Intrinsics.checkNotNull(jsonObject3);
            Intrinsics.checkNotNull(jsonObject4);
            Intrinsics.checkNotNull(jsonObject5);
            Intrinsics.checkNotNull(jsonObject6);
            Intrinsics.checkNotNull(jsonObject7);
            Intrinsics.checkNotNull(jsonObject8);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("strategyModel0", new RuleHardCodeModel("快速豁免", jsonObject, "(path endwith [\"favicon.ico\",\".html\",\".gif\"])", "快速豁免", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$strategyMap$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("endwith");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), listListOf));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel1", new RuleHardCodeModel("zijieurl.cn", jsonObject2, "(suffixDomain == \".zijieurl.cn\") && (bizid in [\"dig\"])", "zijieurl.cn", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$strategyMap$2.2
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
                        java.lang.String r0 = "suffixDomain"
                        java.lang.Object r1 = r3.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L14
                        if (r1 != 0) goto L16
                    L14:
                        java.lang.String r1 = ""
                    L16:
                        java.lang.String r0 = ".zijieurl.cn"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L38
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "bizid"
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Zijieapi$strategyMap$2.AnonymousClass2.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("strategyModel2", new RuleHardCodeModel("awemeughun.com", jsonObject3, "(suffixDomain == \".awemeughun.com\") && (bizid in [\"activity\"])", "awemeughun.com", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$strategyMap$2.3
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
                        java.lang.String r0 = "suffixDomain"
                        java.lang.Object r1 = r3.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L14
                        if (r1 != 0) goto L16
                    L14:
                        java.lang.String r1 = ""
                    L16:
                        java.lang.String r0 = ".awemeughun.com"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L38
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "bizid"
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Zijieapi$strategyMap$2.AnonymousClass3.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("strategyModel3", new RuleHardCodeModel("jinritemai.com", jsonObject4, "(suffixDomain == \".jinritemai.com\") && (bizid in [\"imapi\"])", "jinritemai.com", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$strategyMap$2.4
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
                        java.lang.String r0 = "suffixDomain"
                        java.lang.Object r1 = r3.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L14
                        if (r1 != 0) goto L16
                    L14:
                        java.lang.String r1 = ""
                    L16:
                        java.lang.String r0 = ".jinritemai.com"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L38
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "bizid"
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Zijieapi$strategyMap$2.AnonymousClass4.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("strategyModel4", new RuleHardCodeModel("ecombdapi.com", jsonObject5, "(suffixDomain == \".ecombdapi.com\") && (bizid in [\"ec\",\"ecom\",\"lianmengapi\"])", "ecombdapi.com", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$strategyMap$2.5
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
                        java.lang.String r0 = "suffixDomain"
                        java.lang.Object r1 = r3.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L14
                        if (r1 != 0) goto L16
                    L14:
                        java.lang.String r1 = ""
                    L16:
                        java.lang.String r0 = ".ecombdapi.com"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L38
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "bizid"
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Zijieapi$strategyMap$2.AnonymousClass5.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("strategyModel5", new RuleHardCodeModel("zijieapi.com", jsonObject6, "(suffixDomain == \".zijieapi.com\") && (bizid in [\"ma\",\"minigame\",\"mon\",\"imapi\",\"mssdk\",\"abtest\",\"polaris\",\"bsync\",\"tnc\"])", "zijieapi.com", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$strategyMap$2.6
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
                        java.lang.String r0 = "suffixDomain"
                        java.lang.Object r1 = r3.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L14
                        if (r1 != 0) goto L16
                    L14:
                        java.lang.String r1 = ""
                    L16:
                        java.lang.String r0 = ".zijieapi.com"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L38
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "bizid"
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Zijieapi$strategyMap$2.AnonymousClass6.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("strategyModel6", new RuleHardCodeModel("amemv.com", jsonObject7, "(suffixDomain == \".amemv.com\") && (bizid in [\"api\",\"webcast\",\"log\",\"tsearch\",\"rtlog\"])", "amemv.com", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$strategyMap$2.7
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
                        java.lang.String r0 = "suffixDomain"
                        java.lang.Object r1 = r3.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L14
                        if (r1 != 0) goto L16
                    L14:
                        java.lang.String r1 = ""
                    L16:
                        java.lang.String r0 = ".amemv.com"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L38
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "bizid"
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Zijieapi$strategyMap$2.AnonymousClass7.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("strategyModel7", new RuleHardCodeModel("默认", jsonObject8, "true", "默认", (AnonymousClass8) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$strategyMap$2.8
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })));
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.Zijieapi$policies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"result\":false}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"result\":true}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsJVMKt.listOf("polaris");
            final List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf("mon");
            final List listListOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/index/", "/index"});
            final List listListOf4 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/", ""});
            final List listListOf5 = CollectionsKt__CollectionsJVMKt.listOf("minigame");
            final List listListOf6 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/feoffline/", "/falcon/"});
            final List listListOf7 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{".js", ".html", ".gif", ".png"});
            Intrinsics.checkNotNull(jsonObject);
            Intrinsics.checkNotNull(jsonObject2);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("ruleModel0", new RuleHardCodeModel("is_polaris_res", jsonObject, "(bizid in [\"polaris\"]) && (path startwith polaris_page)", "is_polaris_res", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$policies$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    boolean z = false;
                    if (list.contains(it.getValue("bizid"))) {
                        Operator operatorLIZ = it.LIZ("startwith");
                        if (operatorLIZ != null) {
                            objExecute = operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), it.getValue("polaris_page")));
                        } else {
                            objExecute = null;
                        }
                        Intrinsics.checkNotNull(objExecute, "null cannot be cast to non-null type kotlin.Boolean");
                        if (((Boolean) objExecute).booleanValue()) {
                            z = true;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel1", new RuleHardCodeModel("slardar_api", jsonObject, "(path startwith slardar) && (bizid in [\"mon\"])", "slardar_api", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$policies$2.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x0056  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r6) {
                    /*
                        r5 = this;
                        X.027W r6 = (X.C027W) r6
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        java.lang.String r0 = "startwith"
                        com.bytedance.ruler.base.interfaces.Operator r4 = r6.LIZ(r0)
                        r3 = 1
                        r2 = 0
                        if (r4 == 0) goto L58
                        r0 = 2
                        java.lang.Object[] r1 = new java.lang.Object[r0]
                        java.lang.String r0 = "path"
                        java.lang.Object r0 = r6.getValue(r0)
                        r1[r2] = r0
                        java.lang.String r0 = "slardar"
                        java.lang.Object r0 = r6.getValue(r0)
                        r1[r3] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r1 = r4.execute(r0)
                    L2f:
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.Boolean r1 = (java.lang.Boolean) r1
                        boolean r0 = r1.booleanValue()
                        if (r0 == 0) goto L56
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "bizid"
                        java.lang.Object r0 = r6.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L56
                    L51:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
                        return r0
                    L56:
                        r3 = 0
                        goto L51
                    L58:
                        r1 = 0
                        goto L2f
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Zijieapi$policies$2.AnonymousClass2.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel2", new RuleHardCodeModel("amemv_res", jsonObject, "(path startwith amemv_pages) || (path endwith [\"/index/\",\"/index\"])", "amemv_res", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$policies$2.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("startwith");
                    Object objExecute2 = null;
                    boolean z = true;
                    if (operatorLIZ != null) {
                        objExecute = operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), it.getValue("amemv_pages")));
                    } else {
                        objExecute = null;
                    }
                    Intrinsics.checkNotNull(objExecute, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) objExecute).booleanValue()) {
                        Operator operatorLIZ2 = it.LIZ("endwith");
                        if (operatorLIZ2 != null) {
                            objExecute2 = operatorLIZ2.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), listListOf3));
                        }
                        Intrinsics.checkNotNull(objExecute2, "null cannot be cast to non-null type kotlin.Boolean");
                        if (!((Boolean) objExecute2).booleanValue()) {
                            z = false;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel3", new RuleHardCodeModel("microapp_pages", jsonObject, "(bizid == \"ma\") && (path startwith microapp_page)", "microapp_pages", (AnonymousClass4) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$policies$2.4
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("bizid");
                    Object objExecute = null;
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    boolean z = false;
                    if (Intrinsics.areEqual(value, "ma")) {
                        Operator operatorLIZ = it.LIZ("startwith");
                        if (operatorLIZ != null) {
                            objExecute = operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), it.getValue("microapp_page")));
                        }
                        Intrinsics.checkNotNull(objExecute, "null cannot be cast to non-null type kotlin.Boolean");
                        if (((Boolean) objExecute).booleanValue()) {
                            z = true;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel4", new RuleHardCodeModel("empty_path", jsonObject, "(path in [\"/\",\"\"]) || (isNull(path) == true)", "empty_path", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$policies$2.5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf4;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    boolean z = true;
                    if (!list.contains(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH))) {
                        Func func = it.getFunc("isNull");
                        Object objExecute = null;
                        if (func != null) {
                            objExecute = func.execute(CollectionsKt__CollectionsJVMKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)));
                        }
                        if ((objExecute instanceof Boolean) && (bool = (Boolean) objExecute) != null && !bool.booleanValue()) {
                            z = false;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel5", new RuleHardCodeModel("NO", jsonObject, "true", "isnot_zijie_api", (AnonymousClass6) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$policies$2.6
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel6", new RuleHardCodeModel("minigame_feedback_page", jsonObject, "(path startwith microgame_pages) && (bizid in [\"minigame\"])", "minigame_feedback_page", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$policies$2.7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x0055  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r6) {
                    /*
                        r5 = this;
                        X.027W r6 = (X.C027W) r6
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        java.lang.String r0 = "startwith"
                        com.bytedance.ruler.base.interfaces.Operator r4 = r6.LIZ(r0)
                        r3 = 1
                        r2 = 0
                        if (r4 == 0) goto L57
                        r0 = 2
                        java.lang.Object[] r1 = new java.lang.Object[r0]
                        java.lang.String r0 = "path"
                        java.lang.Object r0 = r6.getValue(r0)
                        r1[r2] = r0
                        java.lang.String r0 = "microgame_pages"
                        java.lang.Object r0 = r6.getValue(r0)
                        r1[r3] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r1 = r4.execute(r0)
                    L2e:
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.Boolean r1 = (java.lang.Boolean) r1
                        boolean r0 = r1.booleanValue()
                        if (r0 == 0) goto L55
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "bizid"
                        java.lang.Object r0 = r6.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L55
                    L50:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
                        return r0
                    L55:
                        r3 = 0
                        goto L50
                    L57:
                        r1 = 0
                        goto L2e
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Zijieapi$policies$2.AnonymousClass7.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel7", new RuleHardCodeModel("offline_path", jsonObject, "(path startwith [\"/feoffline/\",\"/falcon/\"]) || (path endwith [\".js\",\".html\",\".gif\",\".png\"])", "offline_res_path", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$policies$2.8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("startwith");
                    Object objExecute2 = null;
                    boolean z = true;
                    if (operatorLIZ != null) {
                        objExecute = operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), listListOf6));
                    } else {
                        objExecute = null;
                    }
                    Intrinsics.checkNotNull(objExecute, "null cannot be cast to non-null type kotlin.Boolean");
                    if (!((Boolean) objExecute).booleanValue()) {
                        Operator operatorLIZ2 = it.LIZ("endwith");
                        if (operatorLIZ2 != null) {
                            objExecute2 = operatorLIZ2.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), listListOf7));
                        }
                        Intrinsics.checkNotNull(objExecute2, "null cannot be cast to non-null type kotlin.Boolean");
                        if (!((Boolean) objExecute2).booleanValue()) {
                            z = false;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel8", new RuleHardCodeModel("YES", jsonObject2, "true", "is_zijie_api", (AnonymousClass9) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$policies$2.9
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })));
        }
    });
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((Zijieapi$strategies$2) new Function0<LinkedHashMap<String, ArrayList<String>>>() { // from class: com.bytedance.hardcode.Zijieapi$strategies$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, ArrayList<String>> invoke() {
            LinkedHashMap<String, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put("zijieapi.com", CollectionsKt__CollectionsKt.arrayListOf("ruleModel6", "ruleModel1", "ruleModel3", "ruleModel0", "ruleModel8"));
            linkedHashMap.put("default", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5"));
            linkedHashMap.put("amemv.com", CollectionsKt__CollectionsKt.arrayListOf("ruleModel7", "ruleModel2", "ruleModel4", "ruleModel8"));
            linkedHashMap.put("exemption_list", CollectionsKt__CollectionsKt.arrayListOf("ruleModel5"));
            linkedHashMap.put("awemeughun.com", CollectionsKt__CollectionsKt.arrayListOf("ruleModel8"));
            linkedHashMap.put("ecombdapi.com", CollectionsKt__CollectionsKt.arrayListOf("ruleModel8"));
            linkedHashMap.put("zijieurl.cn", CollectionsKt__CollectionsKt.arrayListOf("ruleModel8"));
            linkedHashMap.put("jinritemai.com", CollectionsKt__CollectionsKt.arrayListOf("ruleModel8"));
            return linkedHashMap;
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy((Zijieapi$constPool$2) new Function0<LinkedHashMap<String, Object>>() { // from class: com.bytedance.hardcode.Zijieapi$constPool$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, Object> invoke() {
            LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put("amemv_pages", CollectionsKt__CollectionsKt.arrayListOf("/wsos_v2/", "/live/data", "/webcast/reflow/", "/magic/page/", "/luckycat/aweme_fission/page/", "/insights/product/page", "/insights/rn/", "/insights/elite/", "/insights/lynx_web/", "/goofy/douyin/protection_tools", "/topic/pages/", "/ky/web/h5/", "/ky/h5/", "/insights/lite/", "/insights/elite/", "/insights/activity/", "/m/", "/tetris/", "/douyin/webcast/reflow", "/douyin/creator/fe/", "/passport/cancel/page", "/creative_intermedia/enterprise/", "/aweme/v2/douplus/item/redirect", "/cashdesk_talent/upgrade/status", "/pssresource/external/download", "/caijing_tax/upgrade", "/cashdesk_talent/talentWithdraw", "/aweme/music/storm-gw/storage", "/local/grouponapply/groupon", "/magic/eco/", "/dou_plus_support/mobile", "/ins-fe-camp-platform/camp", "/key_user_spu_list/user_page", "/policy/match", "/ins-fe-camp-claim/", "/ucenter_web/app", "/ucenter_web/douyin", "/draft/douyin_agreement"));
            linkedHashMap.put("slardar", CollectionsKt__CollectionsKt.arrayListOf("/monitor_browser/collect/", "/monitor_web/settings/", "/slardar/sdk_setting"));
            linkedHashMap.put("microgame_pages", CollectionsKt__CollectionsKt.arrayListOf("/feedback/feedback/list", "/feedback/report/feedback", "/feedback/report/reportSecondary", "/feedback/feedback/detail", "/micro_game_activity/rank", "/micro_game_info/about", "/feedback/report/list"));
            linkedHashMap.put("microapp_page", CollectionsKt__CollectionsKt.arrayListOf("/api/apps/v1/reveal/not_odr"));
            linkedHashMap.put("polaris_page", CollectionsKt__CollectionsKt.arrayListOf("/luckycat/super_inviter/qrcode/transfer"));
            return linkedHashMap;
        }
    });
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy((Zijieapi$fastSelectIds$2) new Function0<LinkedHashMap<Integer, ArrayList<String>>>() { // from class: com.bytedance.hardcode.Zijieapi$fastSelectIds$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<Integer, ArrayList<String>> invoke() {
            LinkedHashMap<Integer, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put(-1, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0", "strategyModel1", "strategyModel2", "strategyModel3", "strategyModel4", "strategyModel5", "strategyModel6", "strategyModel7"));
            return linkedHashMap;
        }
    });
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new Function0<ArrayList<RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.Zijieapi$ruleHardCodeModelList$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"exemption_list\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"zijieurl.cn\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"awemeughun.com\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"jinritemai.com\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ecombdapi.com\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"zijieapi.com\"}", JsonObject.class);
            JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"amemv.com\"}", JsonObject.class);
            JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"default\"}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"favicon.ico", ".html", ".gif"});
            final List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf("dig");
            final List listListOf3 = CollectionsKt__CollectionsJVMKt.listOf("activity");
            final List listListOf4 = CollectionsKt__CollectionsJVMKt.listOf("imapi");
            final List listListOf5 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ec", "ecom", "lianmengapi"});
            final List listListOf6 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ma", "minigame", "mon", "imapi", "mssdk", "abtest", "polaris", "bsync", "tnc"});
            final List listListOf7 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"api", "webcast", "log", "tsearch", "rtlog"});
            Intrinsics.checkNotNull(jsonObject);
            Intrinsics.checkNotNull(jsonObject2);
            Intrinsics.checkNotNull(jsonObject3);
            Intrinsics.checkNotNull(jsonObject4);
            Intrinsics.checkNotNull(jsonObject5);
            Intrinsics.checkNotNull(jsonObject6);
            Intrinsics.checkNotNull(jsonObject7);
            Intrinsics.checkNotNull(jsonObject8);
            return CollectionsKt__CollectionsKt.arrayListOf(new RuleHardCodeModel("快速豁免", jsonObject, "(path endwith [\"favicon.ico\",\".html\",\".gif\"])", "快速豁免", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$ruleHardCodeModelList$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("endwith");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), listListOf));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("zijieurl.cn", jsonObject2, "(suffixDomain == \".zijieurl.cn\") && (bizid in [\"dig\"])", "zijieurl.cn", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$ruleHardCodeModelList$2.2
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
                        java.lang.String r0 = "suffixDomain"
                        java.lang.Object r1 = r3.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L14
                        if (r1 != 0) goto L16
                    L14:
                        java.lang.String r1 = ""
                    L16:
                        java.lang.String r0 = ".zijieurl.cn"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L38
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "bizid"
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Zijieapi$ruleHardCodeModelList$2.AnonymousClass2.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("awemeughun.com", jsonObject3, "(suffixDomain == \".awemeughun.com\") && (bizid in [\"activity\"])", "awemeughun.com", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$ruleHardCodeModelList$2.3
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
                        java.lang.String r0 = "suffixDomain"
                        java.lang.Object r1 = r3.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L14
                        if (r1 != 0) goto L16
                    L14:
                        java.lang.String r1 = ""
                    L16:
                        java.lang.String r0 = ".awemeughun.com"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L38
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "bizid"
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Zijieapi$ruleHardCodeModelList$2.AnonymousClass3.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("jinritemai.com", jsonObject4, "(suffixDomain == \".jinritemai.com\") && (bizid in [\"imapi\"])", "jinritemai.com", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$ruleHardCodeModelList$2.4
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
                        java.lang.String r0 = "suffixDomain"
                        java.lang.Object r1 = r3.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L14
                        if (r1 != 0) goto L16
                    L14:
                        java.lang.String r1 = ""
                    L16:
                        java.lang.String r0 = ".jinritemai.com"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L38
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "bizid"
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Zijieapi$ruleHardCodeModelList$2.AnonymousClass4.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("ecombdapi.com", jsonObject5, "(suffixDomain == \".ecombdapi.com\") && (bizid in [\"ec\",\"ecom\",\"lianmengapi\"])", "ecombdapi.com", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$ruleHardCodeModelList$2.5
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
                        java.lang.String r0 = "suffixDomain"
                        java.lang.Object r1 = r3.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L14
                        if (r1 != 0) goto L16
                    L14:
                        java.lang.String r1 = ""
                    L16:
                        java.lang.String r0 = ".ecombdapi.com"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L38
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "bizid"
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Zijieapi$ruleHardCodeModelList$2.AnonymousClass5.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("zijieapi.com", jsonObject6, "(suffixDomain == \".zijieapi.com\") && (bizid in [\"ma\",\"minigame\",\"mon\",\"imapi\",\"mssdk\",\"abtest\",\"polaris\",\"bsync\",\"tnc\"])", "zijieapi.com", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$ruleHardCodeModelList$2.6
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
                        java.lang.String r0 = "suffixDomain"
                        java.lang.Object r1 = r3.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L14
                        if (r1 != 0) goto L16
                    L14:
                        java.lang.String r1 = ""
                    L16:
                        java.lang.String r0 = ".zijieapi.com"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L38
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "bizid"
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Zijieapi$ruleHardCodeModelList$2.AnonymousClass6.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("amemv.com", jsonObject7, "(suffixDomain == \".amemv.com\") && (bizid in [\"api\",\"webcast\",\"log\",\"tsearch\",\"rtlog\"])", "amemv.com", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$ruleHardCodeModelList$2.7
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
                        java.lang.String r0 = "suffixDomain"
                        java.lang.Object r1 = r3.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L14
                        if (r1 != 0) goto L16
                    L14:
                        java.lang.String r1 = ""
                    L16:
                        java.lang.String r0 = ".amemv.com"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L38
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "bizid"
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
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.Zijieapi$ruleHardCodeModelList$2.AnonymousClass7.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("默认", jsonObject8, "true", "默认", (AnonymousClass8) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.Zijieapi$ruleHardCodeModelList$2.8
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
        return "5fe77f10ecbc4352e96650c29cd521d6";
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
