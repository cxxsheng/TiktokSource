package com.bytedance.hardcode;

import X.AbstractC716202k9;
import X.C027W;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ExportedComposeMgr extends AbstractC716202k9 {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.ExportedComposeMgr$strategyMap$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"launch_in_white_list\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"launch_for_launcher\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"launch_by_activity_in_cold\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"launch_by_activity_in_background\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"launch_by_activity\"}", JsonObject.class);
            Intrinsics.checkNotNull(jsonObject);
            Intrinsics.checkNotNull(jsonObject2);
            Intrinsics.checkNotNull(jsonObject3);
            Intrinsics.checkNotNull(jsonObject4);
            Intrinsics.checkNotNull(jsonObject5);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("strategyModel0", new RuleHardCodeModel("命中白名单组件", jsonObject, "(compose_type == \"activity\") && (compose_name in activity_compose_white_list)", "命中白名单组件", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ExportedComposeMgr$strategyMap$2.1
                /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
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
                        java.lang.String r0 = "compose_type"
                        java.lang.Object r1 = r3.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L13
                        if (r1 != 0) goto L15
                    L13:
                        java.lang.String r1 = ""
                    L15:
                        java.lang.String r0 = "activity"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L3d
                        java.lang.String r0 = "activity_compose_white_list"
                        java.lang.Object r1 = r3.getValue(r0)
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.util.Collection r1 = (java.util.Collection) r1
                        java.lang.String r0 = "compose_name"
                        java.lang.Object r0 = r3.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L3d
                        r0 = 1
                    L38:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L3d:
                        r0 = 0
                        goto L38
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ExportedComposeMgr$strategyMap$2.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("strategyModel1", new RuleHardCodeModel("手机桌面不做上报", jsonObject2, "(launcher_pkg == refer)", "手机桌面不做上报", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ExportedComposeMgr$strategyMap$2.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("launcher_pkg");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    Object value2 = it.getValue("refer");
                    Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.String");
                    return Boolean.valueOf(Intrinsics.areEqual(value, value2));
                }
            })), TuplesKt.to("strategyModel2", new RuleHardCodeModel("activity冷启动唤入", jsonObject3, "(compose_type == \"activity\") && (is_cold_start == true)", "activity冷启动唤入", (AnonymousClass3) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ExportedComposeMgr$strategyMap$2.3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("compose_type");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    boolean z = false;
                    if (Intrinsics.areEqual(value, "activity")) {
                        Object value2 = it.getValue("is_cold_start");
                        if (!(value2 instanceof Boolean) || (bool = (Boolean) value2) == null || bool.booleanValue()) {
                            z = true;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("strategyModel3", new RuleHardCodeModel("activity 后台唤入流量", jsonObject4, "(compose_type == \"activity\") && (is_in_background == true)", "activity 后台唤入流量", (AnonymousClass4) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ExportedComposeMgr$strategyMap$2.4
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("compose_type");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    boolean z = false;
                    if (Intrinsics.areEqual(value, "activity")) {
                        Object value2 = it.getValue("is_in_background");
                        if (!(value2 instanceof Boolean) || (bool = (Boolean) value2) == null || bool.booleanValue()) {
                            z = true;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("strategyModel4", new RuleHardCodeModel("activity唤入流量", jsonObject5, "(compose_type == \"activity\")", "activity唤入流量", (AnonymousClass5) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ExportedComposeMgr$strategyMap$2.5
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("compose_type");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(value, "activity"));
                }
            })));
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.ExportedComposeMgr$policies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"sample\":100000}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"sample\":1000}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"sample\":100}", JsonObject.class);
            Intrinsics.checkNotNull(jsonObject);
            Intrinsics.checkNotNull(jsonObject2);
            Intrinsics.checkNotNull(jsonObject3);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("ruleModel0", new RuleHardCodeModel("采样率100000", jsonObject, "true", "rate_100000", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ExportedComposeMgr$policies$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel1", new RuleHardCodeModel("采样率1000", jsonObject2, "true", "rate_1000", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ExportedComposeMgr$policies$2.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel2", new RuleHardCodeModel("采样率100", jsonObject3, "true", "rate_100", (AnonymousClass3) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ExportedComposeMgr$policies$2.3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })));
        }
    });
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((ExportedComposeMgr$strategies$2) new Function0<LinkedHashMap<String, ArrayList<String>>>() { // from class: com.bytedance.hardcode.ExportedComposeMgr$strategies$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, ArrayList<String>> invoke() {
            LinkedHashMap<String, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put("launch_by_activity_in_background", CollectionsKt__CollectionsKt.arrayListOf("ruleModel2"));
            linkedHashMap.put("launch_for_launcher", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0"));
            linkedHashMap.put("launch_by_activity_in_cold", CollectionsKt__CollectionsKt.arrayListOf("ruleModel2"));
            linkedHashMap.put("launch_in_white_list", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0"));
            linkedHashMap.put("launch_by_activity", CollectionsKt__CollectionsKt.arrayListOf("ruleModel1"));
            return linkedHashMap;
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy((ExportedComposeMgr$constPool$2) new Function0<LinkedHashMap<String, Object>>() { // from class: com.bytedance.hardcode.ExportedComposeMgr$constPool$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, Object> invoke() {
            LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put("activity_compose_white_list", CollectionsKt__CollectionsKt.arrayListOf("com.ss.android.ugc.aweme.app.DeepLinkHandlerActivity", "com.ss.android.ugc.aweme.app.AppLinkHandler"));
            return linkedHashMap;
        }
    });
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy((ExportedComposeMgr$fastSelectIds$2) new Function0<LinkedHashMap<Integer, ArrayList<String>>>() { // from class: com.bytedance.hardcode.ExportedComposeMgr$fastSelectIds$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<Integer, ArrayList<String>> invoke() {
            LinkedHashMap<Integer, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put(-1, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0", "strategyModel1", "strategyModel2", "strategyModel3", "strategyModel4"));
            return linkedHashMap;
        }
    });
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new Function0<ArrayList<RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.ExportedComposeMgr$ruleHardCodeModelList$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"launch_in_white_list\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"launch_for_launcher\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"launch_by_activity_in_cold\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"launch_by_activity_in_background\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"launch_by_activity\"}", JsonObject.class);
            Intrinsics.checkNotNull(jsonObject);
            Intrinsics.checkNotNull(jsonObject2);
            Intrinsics.checkNotNull(jsonObject3);
            Intrinsics.checkNotNull(jsonObject4);
            Intrinsics.checkNotNull(jsonObject5);
            return CollectionsKt__CollectionsKt.arrayListOf(new RuleHardCodeModel("命中白名单组件", jsonObject, "(compose_type == \"activity\") && (compose_name in activity_compose_white_list)", "命中白名单组件", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ExportedComposeMgr$ruleHardCodeModelList$2.1
                /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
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
                        java.lang.String r0 = "compose_type"
                        java.lang.Object r1 = r3.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L13
                        if (r1 != 0) goto L15
                    L13:
                        java.lang.String r1 = ""
                    L15:
                        java.lang.String r0 = "activity"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L3d
                        java.lang.String r0 = "activity_compose_white_list"
                        java.lang.Object r1 = r3.getValue(r0)
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.util.Collection r1 = (java.util.Collection) r1
                        java.lang.String r0 = "compose_name"
                        java.lang.Object r0 = r3.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L3d
                        r0 = 1
                    L38:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L3d:
                        r0 = 0
                        goto L38
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.ExportedComposeMgr$ruleHardCodeModelList$2.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("手机桌面不做上报", jsonObject2, "(launcher_pkg == refer)", "手机桌面不做上报", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ExportedComposeMgr$ruleHardCodeModelList$2.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("launcher_pkg");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    Object value2 = it.getValue("refer");
                    Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.String");
                    return Boolean.valueOf(Intrinsics.areEqual(value, value2));
                }
            }), new RuleHardCodeModel("activity冷启动唤入", jsonObject3, "(compose_type == \"activity\") && (is_cold_start == true)", "activity冷启动唤入", (AnonymousClass3) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ExportedComposeMgr$ruleHardCodeModelList$2.3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("compose_type");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    boolean z = false;
                    if (Intrinsics.areEqual(value, "activity")) {
                        Object value2 = it.getValue("is_cold_start");
                        if (!(value2 instanceof Boolean) || (bool = (Boolean) value2) == null || bool.booleanValue()) {
                            z = true;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            }), new RuleHardCodeModel("activity 后台唤入流量", jsonObject4, "(compose_type == \"activity\") && (is_in_background == true)", "activity 后台唤入流量", (AnonymousClass4) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ExportedComposeMgr$ruleHardCodeModelList$2.4
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("compose_type");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    boolean z = false;
                    if (Intrinsics.areEqual(value, "activity")) {
                        Object value2 = it.getValue("is_in_background");
                        if (!(value2 instanceof Boolean) || (bool = (Boolean) value2) == null || bool.booleanValue()) {
                            z = true;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            }), new RuleHardCodeModel("activity唤入流量", jsonObject5, "(compose_type == \"activity\")", "activity唤入流量", (AnonymousClass5) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.ExportedComposeMgr$ruleHardCodeModelList$2.5
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("compose_type");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(value, "activity"));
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
        return "5ccd93be7a3f8c22f86002737bca6699";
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
