package com.bytedance.hardcode;

import X.AbstractC716202k9;
import X.C027W;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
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
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class HttpDetectionRules extends AbstractC716202k9 {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.HttpDetectionRules$strategyMap$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"http_detection_filter\"}", JsonObject.class);
            Intrinsics.checkNotNull(jsonObject);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("strategyModel0", new RuleHardCodeModel("http检测前置过滤策略", jsonObject, "true", "http检测前置过滤策略", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.HttpDetectionRules$strategyMap$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })));
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.HttpDetectionRules$policies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"filter\"}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"tos-cn", "/tos-boe-", "/mmopen/", "/obj/"});
            final List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"thirdwx.qlogo.cn", "thirdqq.qlogo.cn", "wx.qlogo.cn", "q.qlogo.cn"});
            final List listListOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"-tos.", "-tos-", "tosv.", "douyinpic", "toutiaoimg", ".byteimg.com", ".pstatp.com", ".douyinvod.com"});
            final List listListOf4 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"192.168.", "10.", "127.0.0.1"});
            Intrinsics.checkNotNull(jsonObject);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("ruleModel0", new RuleHardCodeModel("路径子串黑名单过滤", jsonObject, "(path contains [\"tos-cn\",\"/tos-boe-\",\"/mmopen/\",\"/obj/\"])", "path_sub_black_filter", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.HttpDetectionRules$policies$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), listListOf));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel1", new RuleHardCodeModel("主机和路径为空过滤", jsonObject, "(path == \"\") && (host == \"\")", "both_path_host_null", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.HttpDetectionRules$policies$2.2
                /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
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
                        java.lang.String r0 = "path"
                        java.lang.Object r3 = r5.getValue(r0)
                        boolean r1 = r3 instanceof java.lang.String
                        r0 = 0
                        if (r1 != 0) goto L14
                        r3 = r0
                    L14:
                        java.lang.String r2 = ""
                        if (r3 != 0) goto L19
                        r3 = r2
                    L19:
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
                        if (r0 == 0) goto L38
                        java.lang.String r0 = "host"
                        java.lang.Object r1 = r5.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L2b
                        if (r1 != 0) goto L2c
                    L2b:
                        r1 = r2
                    L2c:
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
                        if (r0 == 0) goto L38
                        r0 = 1
                    L33:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L38:
                        r0 = 0
                        goto L33
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.HttpDetectionRules$policies$2.AnonymousClass2.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel2", new RuleHardCodeModel("域名黑名单过滤", jsonObject, "(host in [\"thirdwx.qlogo.cn\",\"thirdqq.qlogo.cn\",\"wx.qlogo.cn\",\"q.qlogo.cn\"])", "host_black_filter", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.HttpDetectionRules$policies$2.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf2;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("host")));
                }
            })), TuplesKt.to("ruleModel3", new RuleHardCodeModel("域名子串黑名单过滤", jsonObject, "(host contains [\"-tos.\",\"-tos-\",\"tosv.\",\"douyinpic\",\"toutiaoimg\",\".byteimg.com\",\".pstatp.com\",\".douyinvod.com\"])", "host_sub_black_filter", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.HttpDetectionRules$policies$2.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("contains");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("host"), listListOf3));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel4", new RuleHardCodeModel("资源文件后缀名过滤", jsonObject, "(path endwith resource_suffix)", "resource_file_suffix_filter", (AnonymousClass5) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.HttpDetectionRules$policies$2.5
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("endwith");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH), it.getValue("resource_suffix")));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel5", new RuleHardCodeModel("局域网主机过滤", jsonObject, "(host startwith [\"192.168.\",\"10.\",\"127.0.0.1\"])", "host_lan_filter", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.HttpDetectionRules$policies$2.6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("startwith");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("host"), listListOf4));
                    }
                    return null;
                }
            })));
        }
    });
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((HttpDetectionRules$strategies$2) new Function0<LinkedHashMap<String, ArrayList<String>>>() { // from class: com.bytedance.hardcode.HttpDetectionRules$strategies$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, ArrayList<String>> invoke() {
            LinkedHashMap<String, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put("http_detection_filter", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4", "ruleModel2", "ruleModel0", "ruleModel3", "ruleModel5", "ruleModel1"));
            return linkedHashMap;
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(113));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy((HttpDetectionRules$fastSelectIds$2) new Function0<LinkedHashMap<Integer, ArrayList<String>>>() { // from class: com.bytedance.hardcode.HttpDetectionRules$fastSelectIds$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<Integer, ArrayList<String>> invoke() {
            LinkedHashMap<Integer, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put(-1, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0"));
            return linkedHashMap;
        }
    });
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new Function0<ArrayList<RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.HttpDetectionRules$ruleHardCodeModelList$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"http_detection_filter\"}", JsonObject.class);
            Intrinsics.checkNotNull(jsonObject);
            return CollectionsKt__CollectionsKt.arrayListOf(new RuleHardCodeModel("http检测前置过滤策略", jsonObject, "true", "http检测前置过滤策略", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.HttpDetectionRules$ruleHardCodeModelList$2.1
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
        return false;
    }

    @Override // X.AbstractC716202k9
    public final void LJII() {
    }

    @Override // X.AbstractC716202k9
    public final String LJIIJ() {
        return "1e60a852ecc6ba24e918f90d58389949";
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
