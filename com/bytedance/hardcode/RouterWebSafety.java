package com.bytedance.hardcode;

import X.AbstractC716202k9;
import X.C027W;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.base.interfaces.Operator;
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
public final class RouterWebSafety extends AbstractC716202k9 {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.RouterWebSafety$strategyMap$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"cjpay_weixin\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ruler_web_microapp\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ruler_web_ad_traffic\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"search_synthesis\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ruler_web_enterprise\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ruler_web_no_first\"}", JsonObject.class);
            JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ruler_web_url_not_http\"}", JsonObject.class);
            JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ruler_web_not_3rdparty\"}", JsonObject.class);
            JsonObject jsonObject9 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"im_chat_wide\"}", JsonObject.class);
            JsonObject jsonObject10 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ruler_web_seclink_installed\"}", JsonObject.class);
            JsonObject jsonObject11 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ruler_web_route_low_risk\"}", JsonObject.class);
            JsonObject jsonObject12 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ruler_web_route_high_risk\"}", JsonObject.class);
            JsonObject jsonObject13 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"pass\"}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"rifle", "sif"});
            final List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"search_synthesis", "search"});
            final List listListOf3 = CollectionsKt__CollectionsJVMKt.listOf("traffic_source=aweme_enterprise");
            final List listListOf4 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"http", "https"});
            final List listListOf5 = CollectionsKt__CollectionsJVMKt.listOf("im_chat_wide");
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
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("strategyModel0", new RuleHardCodeModel("财经微信支付", jsonObject, "(hybrid_url_host == \"wx.tenpay.com\")", "财经微信支付", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$strategyMap$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("hybrid_url_host");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(value, "wx.tenpay.com"));
                }
            })), TuplesKt.to("strategyModel1", new RuleHardCodeModel("小程序", jsonObject2, "(uri_host(native_trace_url) == \"microapp\") || (hybrid_container == \"com.tt.miniapp.component.nativeview.webview.NativeWebView$WebViewWrapper\")", "小程序", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$strategyMap$2.2
                /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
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
                        java.lang.String r0 = "uri_host"
                        com.bytedance.ruler.base.interfaces.Func r1 = r4.getFunc(r0)
                        r2 = 0
                        if (r1 == 0) goto L4f
                        java.lang.String r0 = "native_trace_url"
                        java.lang.Object r0 = r4.getValue(r0)
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                        java.lang.Object r1 = r1.execute(r0)
                    L20:
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 != 0) goto L25
                        r1 = r2
                    L25:
                        java.lang.String r2 = ""
                        if (r1 != 0) goto L2a
                        r1 = r2
                    L2a:
                        java.lang.String r0 = "microapp"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 != 0) goto L4d
                        java.lang.String r0 = "hybrid_container"
                        java.lang.Object r1 = r4.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L3f
                        if (r1 == 0) goto L3f
                        r2 = r1
                    L3f:
                        java.lang.String r0 = "com.tt.miniapp.component.nativeview.webview.NativeWebView$WebViewWrapper"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                        if (r0 != 0) goto L4d
                        r0 = 0
                    L48:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L4d:
                        r0 = 1
                        goto L48
                    L4f:
                        r1 = r2
                        goto L20
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.RouterWebSafety$strategyMap$2.AnonymousClass2.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("strategyModel2", new RuleHardCodeModel("商业化", jsonObject3, "(lowcase(hybrid_biz_tag) in [\"rifle\",\"sif\"])", "商业化", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$strategyMap$2.3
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
                    Func func = it.getFunc("lowcase");
                    if (func != null) {
                        objExecute = func.execute(CollectionsKt__CollectionsJVMKt.listOf(it.getValue("hybrid_biz_tag")));
                    } else {
                        objExecute = null;
                    }
                    return Boolean.valueOf(list.contains(objExecute));
                }
            })), TuplesKt.to("strategyModel3", new RuleHardCodeModel("全网搜", jsonObject4, "(native_scene_list isIntersect [\"search_synthesis\",\"search\"])", "全网搜", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$strategyMap$2.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("isIntersect");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("native_scene_list"), listListOf2));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel4", new RuleHardCodeModel("企业号", jsonObject5, "(native_url_query contains [\"traffic_source=aweme_enterprise\"])", "企业号", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$strategyMap$2.5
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("native_url_query"), listListOf3));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel5", new RuleHardCodeModel("非首跳不开启Seclink", jsonObject6, "(hybrid_method != \"load_url\")", "非首跳不开启Seclink", (AnonymousClass6) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$strategyMap$2.6
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("hybrid_method");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    return Boolean.valueOf(!Intrinsics.areEqual(value, "load_url"));
                }
            })), TuplesKt.to("strategyModel6", new RuleHardCodeModel("非 http 跨端节点", jsonObject7, "(lowcase(hybrid_url_scheme) out [\"http\",\"https\"])", "非 http 跨端节点", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$strategyMap$2.7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Intrinsics.checkNotNull(listListOf4, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    Func func = it.getFunc("lowcase");
                    if (func != null) {
                        objExecute = func.execute(CollectionsKt__CollectionsJVMKt.listOf(it.getValue("hybrid_url_scheme")));
                    } else {
                        objExecute = null;
                    }
                    return Boolean.valueOf(!r2.contains(objExecute));
                }
            })), TuplesKt.to("strategyModel7", new RuleHardCodeModel("非三方页面", jsonObject8, "(hybrid_from_third_party == false)", "非三方页面", (AnonymousClass8) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$strategyMap$2.8
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    boolean zBooleanValue;
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("hybrid_from_third_party");
                    if ((value instanceof Boolean) && (bool = (Boolean) value) != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    return Boolean.valueOf(!zBooleanValue);
                }
            })), TuplesKt.to("strategyModel8", new RuleHardCodeModel("IM 会话页泛场景", jsonObject9, "(native_scene_list isIntersect [\"im_chat_wide\"])", "IM 会话页泛场景", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$strategyMap$2.9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("isIntersect");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("native_scene_list"), listListOf5));
                    }
                    return null;
                }
            })), TuplesKt.to("strategyModel9", new RuleHardCodeModel("已经安装 SecLink", jsonObject10, "(seclink_installed == true)", "已经安装 SecLink", (AnonymousClass10) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$strategyMap$2.10
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("seclink_installed");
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
            })), TuplesKt.to("strategyModel10", new RuleHardCodeModel("Native 路由低风险", jsonObject11, "(native_trace_risk <= 500)", "Native 路由低风险", (AnonymousClass11) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$strategyMap$2.11
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Integer num;
                    Long lValueOf;
                    long jLongValue;
                    boolean z;
                    Long l;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("native_trace_risk");
                    if ((value instanceof Long) && (l = (Long) value) != null) {
                        jLongValue = l.longValue();
                    } else {
                        Object value2 = it.getValue("native_trace_risk");
                        if ((value2 instanceof Integer) && (num = (Integer) value2) != null && (lValueOf = Long.valueOf(num.intValue())) != null) {
                            jLongValue = lValueOf.longValue();
                        }
                        z = true;
                        return Boolean.valueOf(z);
                    }
                    if (jLongValue > 500) {
                        z = false;
                    } else {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("strategyModel11", new RuleHardCodeModel("Native 路由高风险", jsonObject12, "(native_trace_risk >= 700)", "Native 路由高风险", (AnonymousClass12) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$strategyMap$2.12
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Integer num;
                    Long lValueOf;
                    long jLongValue;
                    boolean z;
                    Long l;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("native_trace_risk");
                    if ((value instanceof Long) && (l = (Long) value) != null) {
                        jLongValue = l.longValue();
                    } else {
                        Object value2 = it.getValue("native_trace_risk");
                        if ((value2 instanceof Integer) && (num = (Integer) value2) != null && (lValueOf = Long.valueOf(num.intValue())) != null) {
                            jLongValue = lValueOf.longValue();
                        }
                        z = false;
                        return Boolean.valueOf(z);
                    }
                    if (jLongValue >= 700) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("strategyModel12", new RuleHardCodeModel("放行", jsonObject13, "true", "放行", (AnonymousClass13) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$strategyMap$2.13
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })));
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.RouterWebSafety$policies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"enable_seclink\",\"seclink_scene\":\"deeplink\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"enable_seclink\",\"seclink_scene\":\"im\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"enable_seclink\",\"seclink_scene\":\"qrcode\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"action\":\"pass\"}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsJVMKt.listOf("im");
            Intrinsics.checkNotNull(jsonObject);
            Intrinsics.checkNotNull(jsonObject2);
            Intrinsics.checkNotNull(jsonObject3);
            Intrinsics.checkNotNull(jsonObject4);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("ruleModel0", new RuleHardCodeModel("开启 deeplink 场景 Seclink 拦截", jsonObject, "(native_biz_token == \"deeplink\") || (native_biz_token == \"deeplink-push\")", "seclink_deeplink", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$policies$2.1
                /* JADX WARN: Removed duplicated region for block: B:19:0x003a  */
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
                        java.lang.String r4 = "native_biz_token"
                        java.lang.Object r3 = r6.getValue(r4)
                        boolean r1 = r3 instanceof java.lang.String
                        r0 = 0
                        if (r1 != 0) goto L14
                        r3 = r0
                    L14:
                        java.lang.String r2 = ""
                        if (r3 != 0) goto L19
                        r3 = r2
                    L19:
                        java.lang.String r0 = "deeplink"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
                        if (r0 != 0) goto L3a
                        java.lang.Object r1 = r6.getValue(r4)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L2c
                        if (r1 == 0) goto L2c
                        r2 = r1
                    L2c:
                        java.lang.String r0 = "deeplink-push"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                        if (r0 != 0) goto L3a
                        r0 = 0
                    L35:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L3a:
                        r0 = 1
                        goto L35
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.RouterWebSafety$policies$2.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel1", new RuleHardCodeModel("强制 IM 场景 seclink", jsonObject2, "true", "force_seclink_im", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$policies$2.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel2", new RuleHardCodeModel("开启 IM 场景 Seclink 拦截", jsonObject2, "(native_biz_token startwith [\"im\"])", "seclink_im", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$policies$2.3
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("native_biz_token"), listListOf));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel3", new RuleHardCodeModel("开启 qrcode 场景 Seclink 拦截", jsonObject3, "(native_biz_token == \"qrcode\")", "seclink_qrcode", (AnonymousClass4) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$policies$2.4
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("native_biz_token");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(value, "qrcode"));
                }
            })), TuplesKt.to("ruleModel4", new RuleHardCodeModel("放行", jsonObject4, "true", "pass", (AnonymousClass5) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$policies$2.5
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })));
        }
    });
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((RouterWebSafety$strategies$2) new Function0<LinkedHashMap<String, ArrayList<String>>>() { // from class: com.bytedance.hardcode.RouterWebSafety$strategies$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, ArrayList<String>> invoke() {
            LinkedHashMap<String, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put("ruler_web_url_not_http", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("ruler_web_enterprise", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("search_synthesis", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("ruler_web_microapp", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("ruler_web_not_3rdparty", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("ruler_web_route_high_risk", CollectionsKt__CollectionsKt.arrayListOf("ruleModel0", "ruleModel3", "ruleModel2", "ruleModel4"));
            linkedHashMap.put("ruler_web_seclink_installed", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("ruler_web_ad_traffic", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("pass", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("ruler_web_route_low_risk", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("im_chat_wide", CollectionsKt__CollectionsKt.arrayListOf("ruleModel1"));
            linkedHashMap.put("cjpay_weixin", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            linkedHashMap.put("ruler_web_no_first", CollectionsKt__CollectionsKt.arrayListOf("ruleModel4"));
            return linkedHashMap;
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy((RouterWebSafety$constPool$2) new Function0<LinkedHashMap<String, Object>>() { // from class: com.bytedance.hardcode.RouterWebSafety$constPool$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, Object> invoke() {
            return new LinkedHashMap<>();
        }
    });
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy((RouterWebSafety$fastSelectIds$2) new Function0<LinkedHashMap<Integer, ArrayList<String>>>() { // from class: com.bytedance.hardcode.RouterWebSafety$fastSelectIds$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<Integer, ArrayList<String>> invoke() {
            LinkedHashMap<Integer, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put(-1, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0", "strategyModel1", "strategyModel2", "strategyModel3", "strategyModel4", "strategyModel5", "strategyModel6", "strategyModel7", "strategyModel8", "strategyModel9", "strategyModel10", "strategyModel11", "strategyModel12"));
            return linkedHashMap;
        }
    });
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new Function0<ArrayList<RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.RouterWebSafety$ruleHardCodeModelList$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"cjpay_weixin\"}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ruler_web_microapp\"}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ruler_web_ad_traffic\"}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"search_synthesis\"}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ruler_web_enterprise\"}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ruler_web_no_first\"}", JsonObject.class);
            JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ruler_web_url_not_http\"}", JsonObject.class);
            JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ruler_web_not_3rdparty\"}", JsonObject.class);
            JsonObject jsonObject9 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"im_chat_wide\"}", JsonObject.class);
            JsonObject jsonObject10 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ruler_web_seclink_installed\"}", JsonObject.class);
            JsonObject jsonObject11 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ruler_web_route_low_risk\"}", JsonObject.class);
            JsonObject jsonObject12 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"ruler_web_route_high_risk\"}", JsonObject.class);
            JsonObject jsonObject13 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"pass\"}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"rifle", "sif"});
            final List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"search_synthesis", "search"});
            final List listListOf3 = CollectionsKt__CollectionsJVMKt.listOf("traffic_source=aweme_enterprise");
            final List listListOf4 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"http", "https"});
            final List listListOf5 = CollectionsKt__CollectionsJVMKt.listOf("im_chat_wide");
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
            return CollectionsKt__CollectionsKt.arrayListOf(new RuleHardCodeModel("财经微信支付", jsonObject, "(hybrid_url_host == \"wx.tenpay.com\")", "财经微信支付", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$ruleHardCodeModelList$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("hybrid_url_host");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(value, "wx.tenpay.com"));
                }
            }), new RuleHardCodeModel("小程序", jsonObject2, "(uri_host(native_trace_url) == \"microapp\") || (hybrid_container == \"com.tt.miniapp.component.nativeview.webview.NativeWebView$WebViewWrapper\")", "小程序", (AnonymousClass2) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$ruleHardCodeModelList$2.2
                /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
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
                        java.lang.String r0 = "uri_host"
                        com.bytedance.ruler.base.interfaces.Func r1 = r4.getFunc(r0)
                        r2 = 0
                        if (r1 == 0) goto L4f
                        java.lang.String r0 = "native_trace_url"
                        java.lang.Object r0 = r4.getValue(r0)
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
                        java.lang.Object r1 = r1.execute(r0)
                    L20:
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 != 0) goto L25
                        r1 = r2
                    L25:
                        java.lang.String r2 = ""
                        if (r1 != 0) goto L2a
                        r1 = r2
                    L2a:
                        java.lang.String r0 = "microapp"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 != 0) goto L4d
                        java.lang.String r0 = "hybrid_container"
                        java.lang.Object r1 = r4.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L3f
                        if (r1 == 0) goto L3f
                        r2 = r1
                    L3f:
                        java.lang.String r0 = "com.tt.miniapp.component.nativeview.webview.NativeWebView$WebViewWrapper"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                        if (r0 != 0) goto L4d
                        r0 = 0
                    L48:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L4d:
                        r0 = 1
                        goto L48
                    L4f:
                        r1 = r2
                        goto L20
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.RouterWebSafety$ruleHardCodeModelList$2.AnonymousClass2.invoke(java.lang.Object):java.lang.Object");
                }
            }), new RuleHardCodeModel("商业化", jsonObject3, "(lowcase(hybrid_biz_tag) in [\"rifle\",\"sif\"])", "商业化", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$ruleHardCodeModelList$2.3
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
                    Func func = it.getFunc("lowcase");
                    if (func != null) {
                        objExecute = func.execute(CollectionsKt__CollectionsJVMKt.listOf(it.getValue("hybrid_biz_tag")));
                    } else {
                        objExecute = null;
                    }
                    return Boolean.valueOf(list.contains(objExecute));
                }
            }), new RuleHardCodeModel("全网搜", jsonObject4, "(native_scene_list isIntersect [\"search_synthesis\",\"search\"])", "全网搜", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$ruleHardCodeModelList$2.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("isIntersect");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("native_scene_list"), listListOf2));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("企业号", jsonObject5, "(native_url_query contains [\"traffic_source=aweme_enterprise\"])", "企业号", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$ruleHardCodeModelList$2.5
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("native_url_query"), listListOf3));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("非首跳不开启Seclink", jsonObject6, "(hybrid_method != \"load_url\")", "非首跳不开启Seclink", (AnonymousClass6) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$ruleHardCodeModelList$2.6
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("hybrid_method");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    return Boolean.valueOf(!Intrinsics.areEqual(value, "load_url"));
                }
            }), new RuleHardCodeModel("非 http 跨端节点", jsonObject7, "(lowcase(hybrid_url_scheme) out [\"http\",\"https\"])", "非 http 跨端节点", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$ruleHardCodeModelList$2.7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Intrinsics.checkNotNull(listListOf4, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    Func func = it.getFunc("lowcase");
                    if (func != null) {
                        objExecute = func.execute(CollectionsKt__CollectionsJVMKt.listOf(it.getValue("hybrid_url_scheme")));
                    } else {
                        objExecute = null;
                    }
                    return Boolean.valueOf(!r2.contains(objExecute));
                }
            }), new RuleHardCodeModel("非三方页面", jsonObject8, "(hybrid_from_third_party == false)", "非三方页面", (AnonymousClass8) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$ruleHardCodeModelList$2.8
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    boolean zBooleanValue;
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("hybrid_from_third_party");
                    if ((value instanceof Boolean) && (bool = (Boolean) value) != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    return Boolean.valueOf(!zBooleanValue);
                }
            }), new RuleHardCodeModel("IM 会话页泛场景", jsonObject9, "(native_scene_list isIntersect [\"im_chat_wide\"])", "IM 会话页泛场景", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$ruleHardCodeModelList$2.9
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("isIntersect");
                    if (operatorLIZ != null) {
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("native_scene_list"), listListOf5));
                    }
                    return null;
                }
            }), new RuleHardCodeModel("已经安装 SecLink", jsonObject10, "(seclink_installed == true)", "已经安装 SecLink", (AnonymousClass10) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$ruleHardCodeModelList$2.10
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("seclink_installed");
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
            }), new RuleHardCodeModel("Native 路由低风险", jsonObject11, "(native_trace_risk <= 500)", "Native 路由低风险", (AnonymousClass11) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$ruleHardCodeModelList$2.11
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Integer num;
                    Long lValueOf;
                    long jLongValue;
                    boolean z;
                    Long l;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("native_trace_risk");
                    if ((value instanceof Long) && (l = (Long) value) != null) {
                        jLongValue = l.longValue();
                    } else {
                        Object value2 = it.getValue("native_trace_risk");
                        if ((value2 instanceof Integer) && (num = (Integer) value2) != null && (lValueOf = Long.valueOf(num.intValue())) != null) {
                            jLongValue = lValueOf.longValue();
                        }
                        z = true;
                        return Boolean.valueOf(z);
                    }
                    if (jLongValue > 500) {
                        z = false;
                    } else {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
            }), new RuleHardCodeModel("Native 路由高风险", jsonObject12, "(native_trace_risk >= 700)", "Native 路由高风险", (AnonymousClass12) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$ruleHardCodeModelList$2.12
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Integer num;
                    Long lValueOf;
                    long jLongValue;
                    boolean z;
                    Long l;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("native_trace_risk");
                    if ((value instanceof Long) && (l = (Long) value) != null) {
                        jLongValue = l.longValue();
                    } else {
                        Object value2 = it.getValue("native_trace_risk");
                        if ((value2 instanceof Integer) && (num = (Integer) value2) != null && (lValueOf = Long.valueOf(num.intValue())) != null) {
                            jLongValue = lValueOf.longValue();
                        }
                        z = false;
                        return Boolean.valueOf(z);
                    }
                    if (jLongValue >= 700) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            }), new RuleHardCodeModel("放行", jsonObject13, "true", "放行", (AnonymousClass13) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.RouterWebSafety$ruleHardCodeModelList$2.13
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
        return "c71c1bee038a1076640ab91bf809d382";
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
