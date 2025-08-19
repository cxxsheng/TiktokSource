package com.bytedance.hardcode;

import X.AbstractC716202k9;
import X.C027W;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.base.models.RuleHardCodeModel;
import com.google.gson.JsonObject;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RouterSceneDetect extends AbstractC716202k9 {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.RouterSceneDetect$strategyMap$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"search_synthesis_container\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"webview\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"lynxview\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"unknown\"}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"webview", "webcast_webview", "webview_popup"});
            final List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"http", "https"});
            final List listListOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"lynxview", "lynxview_popup", "webcast_lynxview", "hunter_lynxview"});
            final List listListOf4 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"webview", "webcast_webview", "lynxview", "webcast_lynxview", "webview_popup"});
            Intrinsics.checkNotNull(jsonObject);
            Intrinsics.checkNotNull(jsonObject2);
            Intrinsics.checkNotNull(jsonObject3);
            Intrinsics.checkNotNull(jsonObject4);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("strategyModel0", new RuleHardCodeModel("全网搜场景", jsonObject, "(to_page == \"com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity\")", "全网搜场景", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterSceneDetect$strategyMap$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("to_page");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(value, "com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity"));
                }
            })), TuplesKt.to("strategyModel1", new RuleHardCodeModel("webview", jsonObject2, "(host in [\"webview\",\"webcast_webview\",\"webview_popup\"]) || (scheme in [\"http\",\"https\"])", "webview", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterSceneDetect$strategyMap$2.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r4) {
                    /*
                        r3 = this;
                        X.027W r4 = (X.C027W) r4
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r2 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "host"
                        java.lang.Object r0 = r4.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 != 0) goto L33
                        java.util.List<java.lang.String> r1 = r3
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "scheme"
                        java.lang.Object r0 = r4.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 != 0) goto L33
                        r0 = 0
                    L2e:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L33:
                        r0 = 1
                        goto L2e
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.RouterSceneDetect$strategyMap$2.AnonymousClass2.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("strategyModel2", new RuleHardCodeModel("lynxview", jsonObject3, "(host in [\"lynxview\",\"lynxview_popup\",\"webcast_lynxview\",\"hunter_lynxview\"])", "lynxview", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterSceneDetect$strategyMap$2.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf3;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("host")));
                }
            })), TuplesKt.to("strategyModel3", new RuleHardCodeModel("未知场景", jsonObject4, "(host out [\"webview\",\"webcast_webview\",\"lynxview\",\"webcast_lynxview\",\"webview_popup\"]) && (current_scene_name != \"unknown\") && (isNull(current_scene_name) == false)", "未知场景", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterSceneDetect$strategyMap$2.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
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
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "host"
                        java.lang.Object r0 = r6.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        r4 = 1
                        r0 = r0 ^ 1
                        java.lang.String r3 = "current_scene_name"
                        r1 = 0
                        if (r0 == 0) goto L61
                        java.lang.Object r2 = r6.getValue(r3)
                        boolean r0 = r2 instanceof java.lang.String
                        if (r0 == 0) goto L2b
                        if (r2 != 0) goto L2d
                    L2b:
                        java.lang.String r2 = ""
                    L2d:
                        java.lang.String r0 = "unknown"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                        r0 = r0 ^ 1
                        if (r0 == 0) goto L61
                        java.lang.String r0 = "isNull"
                        com.bytedance.ruler.base.interfaces.Func r2 = r6.getFunc(r0)
                        if (r2 == 0) goto L4c
                        java.lang.Object r0 = r6.getValue(r3)
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                        java.lang.Object r1 = r2.execute(r0)
                    L4c:
                        boolean r0 = r1 instanceof java.lang.Boolean
                        if (r0 == 0) goto L61
                        java.lang.Boolean r1 = (java.lang.Boolean) r1
                        if (r1 == 0) goto L61
                        boolean r0 = r1.booleanValue()
                        r0 = r0 ^ 1
                        if (r0 == 0) goto L61
                    L5c:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
                        return r0
                    L61:
                        r4 = 0
                        goto L5c
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.RouterSceneDetect$strategyMap$2.AnonymousClass4.invoke(java.lang.Object):java.lang.Object");
                }
            })));
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.RouterSceneDetect$policies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"scene\":\"search_synthesis\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"picked_params\":[\"query:bid\",\"query:sqr_id\",\"query:from_app\",\"query:sec_link_scene\"],\"scene\":\"third_app_share_to_story\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"hit_sfw_scene\":[\"scene_in_search\"],\"scene\":\"search\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"scene\":\"unknown\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"hit_sfw_scene\":[\"scene_external_from_qr_code\"],\"scene\":\"scene_external_from_qr_code\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"hit_sfw_scene\":[\"scene_in_im_chat\"],\"scene\":\"im_chat_wide\"}", JsonObject.class);
            Intrinsics.checkNotNull(jsonObject);
            Intrinsics.checkNotNull(jsonObject2);
            Intrinsics.checkNotNull(jsonObject3);
            Intrinsics.checkNotNull(jsonObject4);
            Intrinsics.checkNotNull(jsonObject5);
            Intrinsics.checkNotNull(jsonObject6);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("ruleModel0", new RuleHardCodeModel("全网搜命中", jsonObject, "true", "search_synthesis", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterSceneDetect$policies$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel1", new RuleHardCodeModel("工具线转发场景", jsonObject2, "(getProperty(query,\"sqr_id\") == \"third_app_share_to_story\")", "third_app_share_to_story_scene", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterSceneDetect$policies$2.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Func func = it.getFunc("getProperty");
                    Object objExecute = null;
                    if (func != null) {
                        objExecute = func.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("query"), "sqr_id"));
                    }
                    if (!(objExecute instanceof String) || objExecute == null) {
                        objExecute = "";
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(objExecute, "third_app_share_to_story"));
                }
            })), TuplesKt.to("ruleModel2", new RuleHardCodeModel("搜索泛化场景", jsonObject3, "(scene_identify(BD,\"scene_in_search\") == true)", "scene_in_search", (AnonymousClass3) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterSceneDetect$policies$2.3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Func func = it.getFunc("scene_identify");
                    boolean z = false;
                    Object objExecute = null;
                    if (func != null) {
                        objExecute = func.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("BD"), "scene_in_search"));
                    }
                    if (!(objExecute instanceof Boolean) || (bool = (Boolean) objExecute) == null || bool.booleanValue()) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel3", new RuleHardCodeModel("未知场景", jsonObject4, "true", " unknown_scene", (AnonymousClass4) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterSceneDetect$policies$2.4
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel4", new RuleHardCodeModel("scene_external_from_qr_code", jsonObject5, "(scene_identify(BD,\"scene_external_from_qr_code\") == true) && (biz_token == \"fake\")", "scene_external_from_qr_code", (AnonymousClass5) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterSceneDetect$policies$2.5
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Func func = it.getFunc("scene_identify");
                    boolean z = false;
                    Object objExecute = null;
                    if (func != null) {
                        objExecute = func.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("BD"), "scene_external_from_qr_code"));
                    }
                    if (!(objExecute instanceof Boolean) || (bool = (Boolean) objExecute) == null || bool.booleanValue()) {
                        Object value = it.getValue("biz_token");
                        if (!(value instanceof String) || value == null) {
                            value = "";
                        }
                        if (Intrinsics.areEqual(value, "fake")) {
                            z = true;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel5", new RuleHardCodeModel("IM 会话页泛场景", jsonObject6, "(scene_identify(BD,\"scene_in_im_chat\") == true) && (scene_identify(BD,\"scene_in_chat_search\") != true)", "im_chat_wide", (AnonymousClass6) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterSceneDetect$policies$2.6
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    Boolean bool;
                    Boolean bool2;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Func func = it.getFunc("scene_identify");
                    Object objExecute2 = null;
                    boolean z = false;
                    if (func != null) {
                        objExecute = func.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("BD"), "scene_in_im_chat"));
                    } else {
                        objExecute = null;
                    }
                    if (!(objExecute instanceof Boolean) || (bool2 = (Boolean) objExecute) == null || bool2.booleanValue()) {
                        Func func2 = it.getFunc("scene_identify");
                        if (func2 != null) {
                            objExecute2 = func2.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("BD"), "scene_in_chat_search"));
                        }
                        if ((objExecute2 instanceof Boolean) && (bool = (Boolean) objExecute2) != null && !bool.booleanValue()) {
                            z = true;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })));
        }
    });
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((RouterSceneDetect$strategies$2) new Function0<LinkedHashMap<String, ArrayList<String>>>() { // from class: com.bytedance.hardcode.RouterSceneDetect$strategies$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, ArrayList<String>> invoke() {
            LinkedHashMap<String, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put("unknown", CollectionsKt__CollectionsKt.arrayListOf("ruleModel3"));
            linkedHashMap.put("webview", CollectionsKt__CollectionsKt.arrayListOf("ruleModel1", "ruleModel2", "ruleModel5", "ruleModel4"));
            linkedHashMap.put("lynxview", CollectionsKt__CollectionsKt.arrayListOf("ruleModel2", "ruleModel5"));
            linkedHashMap.put("search_synthesis_container", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0"));
            return linkedHashMap;
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy((RouterSceneDetect$constPool$2) new Function0<LinkedHashMap<String, Object>>() { // from class: com.bytedance.hardcode.RouterSceneDetect$constPool$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, Object> invoke() {
            return new LinkedHashMap<>();
        }
    });
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy((RouterSceneDetect$fastSelectIds$2) new Function0<LinkedHashMap<Integer, ArrayList<String>>>() { // from class: com.bytedance.hardcode.RouterSceneDetect$fastSelectIds$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<Integer, ArrayList<String>> invoke() {
            LinkedHashMap<Integer, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put(-1, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0", "strategyModel1", "strategyModel2", "strategyModel3"));
            return linkedHashMap;
        }
    });
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new Function0<ArrayList<RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.RouterSceneDetect$ruleHardCodeModelList$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"search_synthesis_container\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"webview\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"lynxview\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"unknown\"}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"webview", "webcast_webview", "webview_popup"});
            final List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"http", "https"});
            final List listListOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"lynxview", "lynxview_popup", "webcast_lynxview", "hunter_lynxview"});
            final List listListOf4 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"webview", "webcast_webview", "lynxview", "webcast_lynxview", "webview_popup"});
            Intrinsics.checkNotNull(jsonObject);
            Intrinsics.checkNotNull(jsonObject2);
            Intrinsics.checkNotNull(jsonObject3);
            Intrinsics.checkNotNull(jsonObject4);
            return CollectionsKt__CollectionsKt.arrayListOf(new RuleHardCodeModel("全网搜场景", jsonObject, "(to_page == \"com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity\")", "全网搜场景", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterSceneDetect$ruleHardCodeModelList$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("to_page");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(value, "com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity"));
                }
            }), new RuleHardCodeModel("webview", jsonObject2, "(host in [\"webview\",\"webcast_webview\",\"webview_popup\"]) || (scheme in [\"http\",\"https\"])", "webview", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterSceneDetect$ruleHardCodeModelList$2.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r4) {
                    /*
                        r3 = this;
                        X.027W r4 = (X.C027W) r4
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r2 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "host"
                        java.lang.Object r0 = r4.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 != 0) goto L33
                        java.util.List<java.lang.String> r1 = r3
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.lang.String r0 = "scheme"
                        java.lang.Object r0 = r4.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 != 0) goto L33
                        r0 = 0
                    L2e:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L33:
                        r0 = 1
                        goto L2e
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.RouterSceneDetect$ruleHardCodeModelList$2.AnonymousClass2.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("lynxview", jsonObject3, "(host in [\"lynxview\",\"lynxview_popup\",\"webcast_lynxview\",\"hunter_lynxview\"])", "lynxview", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterSceneDetect$ruleHardCodeModelList$2.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf3;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    return Boolean.valueOf(list.contains(it.getValue("host")));
                }
            }), new RuleHardCodeModel("未知场景", jsonObject4, "(host out [\"webview\",\"webcast_webview\",\"lynxview\",\"webcast_lynxview\",\"webview_popup\"]) && (current_scene_name != \"unknown\") && (isNull(current_scene_name) == false)", "未知场景", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterSceneDetect$ruleHardCodeModelList$2.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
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
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "host"
                        java.lang.Object r0 = r6.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        r4 = 1
                        r0 = r0 ^ 1
                        java.lang.String r3 = "current_scene_name"
                        r1 = 0
                        if (r0 == 0) goto L61
                        java.lang.Object r2 = r6.getValue(r3)
                        boolean r0 = r2 instanceof java.lang.String
                        if (r0 == 0) goto L2b
                        if (r2 != 0) goto L2d
                    L2b:
                        java.lang.String r2 = ""
                    L2d:
                        java.lang.String r0 = "unknown"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                        r0 = r0 ^ 1
                        if (r0 == 0) goto L61
                        java.lang.String r0 = "isNull"
                        com.bytedance.ruler.base.interfaces.Func r2 = r6.getFunc(r0)
                        if (r2 == 0) goto L4c
                        java.lang.Object r0 = r6.getValue(r3)
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                        java.lang.Object r1 = r2.execute(r0)
                    L4c:
                        boolean r0 = r1 instanceof java.lang.Boolean
                        if (r0 == 0) goto L61
                        java.lang.Boolean r1 = (java.lang.Boolean) r1
                        if (r1 == 0) goto L61
                        boolean r0 = r1.booleanValue()
                        r0 = r0 ^ 1
                        if (r0 == 0) goto L61
                    L5c:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
                        return r0
                    L61:
                        r4 = 0
                        goto L5c
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.RouterSceneDetect$ruleHardCodeModelList$2.AnonymousClass4.invoke(java.lang.Object):java.lang.Object");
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
        return "6c713f940e4889c19a16e7bbbd17e7fe";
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
