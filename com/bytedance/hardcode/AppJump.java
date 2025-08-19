package com.bytedance.hardcode;

import X.AbstractC716202k9;
import X.C027W;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.base.interfaces.Operator;
import com.bytedance.ruler.base.models.RuleHardCodeModel;
import com.google.gson.JsonObject;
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
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AppJump extends AbstractC716202k9 {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.AppJump$strategyMap$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"app_jump_global_strategies\"}", JsonObject.class);
            Intrinsics.checkNotNull(jsonObject);
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("strategyModel0", new RuleHardCodeModel("唤出策略集合", jsonObject, "true", "唤出策略集合", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$strategyMap$2.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })));
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<LinkedHashMap<String, RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.AppJump$policies$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"scene_escape_alipay_by_weibo\",\"value\":40000900}", JsonObject.class);
            JsonObject jsonObject2 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"alipay_url_with_risk\",\"value\":35000800}", JsonObject.class);
            JsonObject jsonObject3 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"im_high_risk_block\",\"value\":40000900}", JsonObject.class);
            JsonObject jsonObject4 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"scene_enterprise_with_homepage\",\"value\":25000750}", JsonObject.class);
            JsonObject jsonObject5 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"scene_with_commerce_czjz\",\"value\":40000900}", JsonObject.class);
            JsonObject jsonObject6 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"illegal_pay_block\",\"value\":40000900}", JsonObject.class);
            JsonObject jsonObject7 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"fabricate_wpay\",\"value\":40000900}", JsonObject.class);
            JsonObject jsonObject8 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"scene_enterprise_with_qr_scan\",\"value\":25000750}", JsonObject.class);
            JsonObject jsonObject9 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"scene_with_ad_live_windmill_active_block_14\",\"value\":40000900}", JsonObject.class);
            JsonObject jsonObject10 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"test_black_url\",\"value\":40000900}", JsonObject.class);
            JsonObject jsonObject11 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"fans_group_illegal_enter_alipay\",\"value\":40000900}", JsonObject.class);
            JsonObject jsonObject12 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"scene_enterprise_with_chat\",\"value\":25000750}", JsonObject.class);
            JsonObject jsonObject13 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"all_bullet_reconfirm\",\"value\":30000700}", JsonObject.class);
            JsonObject jsonObject14 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"uncaught_by_dynamic\",\"value\":15000300}", JsonObject.class);
            JsonObject jsonObject15 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"white_list_check\",\"value\":90000100}", JsonObject.class);
            JsonObject jsonObject16 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"illegal_shopcart_anchor_click\",\"value\":40000750}", JsonObject.class);
            JsonObject jsonObject17 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"body\":\"因为页面中部分功能目前会引导您跳出抖音app进入下载或其他页面，请确认是否继续跳出\",\"rule_name\":\"search_synthesis_reconfirm\",\"style\":\"search\",\"heading\":\"温馨提示\",\"value\":30000700}", JsonObject.class);
            JsonObject jsonObject18 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"uncaught_by_fixed\",\"value\":15000500}", JsonObject.class);
            JsonObject jsonObject19 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"uncaught_by_default\",\"value\":10000300}", JsonObject.class);
            JsonObject jsonObject20 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"scene_with_ad_live_windmill_active_block\",\"value\":40000900}", JsonObject.class);
            JsonObject jsonObject21 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"precision_check\",\"value\":70000100}", JsonObject.class);
            JsonObject jsonObject22 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"scene_enterprise_with_anchor\",\"value\":25000750}", JsonObject.class);
            JsonObject jsonObject23 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"probe_check_auto_launch\",\"value\":30000500}", JsonObject.class);
            JsonObject jsonObject24 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"fans_group_private_transactions\",\"value\":25000750}", JsonObject.class);
            JsonObject jsonObject25 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"scene_enterprise_with_live_windmill\",\"value\":25000750}", JsonObject.class);
            JsonObject jsonObject26 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"value\":90000100}", JsonObject.class);
            JsonObject jsonObject27 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"im_bullet_seclink\",\"value\":35000800}", JsonObject.class);
            JsonObject jsonObject28 = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"rule_name\":\"uncaught_by_internal\",\"value\":15000500}", JsonObject.class);
            final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"10000007", "20000067", "68687748", "68687811"});
            final List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"&url=http:", "&url=https:", "&url=http%3A", "&url=https%3A", "?url=http:", "?url=https:", "?url=http%3A", "?url=https%3A", "&qrcode=http:", "&qrcode=https:", "&qrcode=http%3A", "&qrcode=https%3A", "?qrcode=http:", "?qrcode=https:", "?qrcode=http%3A", "?qrcode=https%3A"});
            final List listListOf3 = CollectionsKt__CollectionsJVMKt.listOf("^((?!render\\.alipay\\.com|notify_url|alipay_sdk|zhongan\\.com|epicc\\.com\\.cn).)*$");
            final List listListOf4 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.tencent.mm", "com.eg.android.AlipayGphone"});
            final List listListOf5 = CollectionsKt__CollectionsJVMKt.listOf(".volces.com");
            final List listListOf6 = CollectionsKt__CollectionsJVMKt.listOf("com.tencent.mm");
            final List listListOf7 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{".pstatp.com", ".oceanplayable.com", ".pglstatp-toutiao.com", ".bytescm.com"});
            final List listListOf8 = CollectionsKt__CollectionsJVMKt.listOf("^/obj/union-fe/playable/[A-Za-z0-9]+/index\\.html$");
            final List listListOf9 = CollectionsKt__CollectionsJVMKt.listOf("com.eg.android.AlipayGphone");
            final List listListOf10 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"&url=http:", "&url=http%3A", "?url=http:", "?url=http%3A", "&qrcode=http:", "&qrcode=http%3A", "?qrcode=http:", "?qrcode=http%3A"});
            final List listListOf11 = CollectionsKt__CollectionsJVMKt.listOf("/v3/programme/python_assets/");
            final List listListOf12 = CollectionsKt__CollectionsJVMKt.listOf(".html");
            final List listListOf13 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"bpea-bda_app_link_sdk", "bpea-bullet_open_appjump"});
            final List listListOf14 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https://dev.pgp1024.com/h5/cash", "http://dev.pgp1024.com/h5/cash", "http://hndypay.oss-accelerate.aliyuncs.com", "https://hndypay.oss-accelerate.aliyuncs.com"});
            final List listListOf15 = CollectionsKt__CollectionsJVMKt.listOf("/pay");
            final List listListOf16 = CollectionsKt__CollectionsJVMKt.listOf("prepayid");
            final List listListOf17 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"wx.tenpay.com", ".qq.com"});
            final List listListOf18 = CollectionsKt__CollectionsJVMKt.listOf("bpea-bullet_open_appjump");
            final List listListOf19 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"weixin://dl/business/?t=B6abLqV0002", "weixin://dl/business/?t=B6abLqV0004"});
            final List listListOf20 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"hndypay.oss-accelerate.aliyuncs.com", "dev.pgp1024.com"});
            final List listListOf21 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"url", "qrcode"});
            final List listListOf22 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"20000067", "10000007", "68687748", "68687811"});
            final List listListOf23 = CollectionsKt__CollectionsJVMKt.listOf("weixin://dl/business/?t=");
            final List listListOf24 = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"tt_stock", "channel_stock", "futures_pic", "tt_fund", "tt_market_value", "lightapp_caibao", "tt_bankuai"});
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
            return MapsKt__MapsKt.linkedMapOf(TuplesKt.to("ruleModel0", new RuleHardCodeModel("scene_escape_alipay_by_weibo", jsonObject, "(cert_token == \"bpea-ad_alipay_appjump\") && (target_pkg == \"com.eg.android.AlipayGphone\") && (scene_identify(BD,\"scene_escape_alipay_by_weibo\") == true) && (uri_host(uri_parameter(url,\"url\")) != \"openauth.alipay.com\") && (uri_host(uri_parameter(url,\"qrcode\")) != \"openauth.alipay.com\") && (query contains [\"10000007\",\"20000067\",\"68687748\",\"68687811\"])", "scene_escape_alipay_by_weibo", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:68:0x0126  */
                /* JADX WARN: Removed duplicated region for block: B:69:0x0129  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r14) {
                    /*
                        Method dump skipped, instructions count: 300
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.AppJump$policies$2.AnonymousClass1.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel1", new RuleHardCodeModel("支付宝全局强校验", jsonObject2, "(cert_token == \"bpea-ad_alipay_appjump\") && (target_pkg == \"com.eg.android.AlipayGphone\") && (url contains [\"&url=http:\",\"&url=https:\",\"&url=http%3A\",\"&url=https%3A\",\"?url=http:\",\"?url=https:\",\"?url=http%3A\",\"?url=https%3A\",\"&qrcode=http:\",\"&qrcode=https:\",\"&qrcode=http%3A\",\"&qrcode=https%3A\",\"?qrcode=http:\",\"?qrcode=https:\",\"?qrcode=http%3A\",\"?qrcode=https%3A\"]) && (url matches [\"^((?!render\\\\.alipay\\\\.com|notify_url|alipay_sdk|zhongan\\\\.com|epicc\\\\.com\\\\.cn).)*$\"])", "alipay_url_with_risk", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:32:0x0097  */
                /* JADX WARN: Removed duplicated region for block: B:33:0x0099  */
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
                        java.lang.String r0 = "cert_token"
                        java.lang.Object r1 = r10.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        r6 = 0
                        if (r0 != 0) goto L13
                        r1 = r6
                    L13:
                        java.lang.String r2 = ""
                        if (r1 != 0) goto L18
                        r1 = r2
                    L18:
                        java.lang.String r0 = "bpea-ad_alipay_appjump"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        r8 = 1
                        r7 = 0
                        if (r0 == 0) goto L99
                        java.lang.String r0 = "target_pkg"
                        java.lang.Object r1 = r10.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L30
                        if (r1 == 0) goto L30
                        r2 = r1
                    L30:
                        java.lang.String r0 = "com.eg.android.AlipayGphone"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                        if (r0 == 0) goto L99
                        r0 = 1
                    L39:
                        java.lang.String r3 = "null cannot be cast to non-null type kotlin.Boolean"
                        java.lang.String r5 = "url"
                        r4 = 2
                        if (r0 == 0) goto L97
                        java.lang.String r0 = "contains"
                        com.bytedance.ruler.base.interfaces.Operator r2 = r10.LIZ(r0)
                        if (r2 == 0) goto L95
                        java.lang.Object[] r1 = new java.lang.Object[r4]
                        java.lang.Object r0 = r10.getValue(r5)
                        r1[r7] = r0
                        java.util.List<java.lang.String> r0 = r2
                        r1[r8] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r0 = r2.execute(r0)
                    L5e:
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto L97
                        java.lang.String r0 = "matches"
                        com.bytedance.ruler.base.interfaces.Operator r2 = r10.LIZ(r0)
                        if (r2 == 0) goto L85
                        java.lang.Object[] r1 = new java.lang.Object[r4]
                        java.lang.Object r0 = r10.getValue(r5)
                        r1[r7] = r0
                        java.util.List<java.lang.String> r0 = r3
                        r1[r8] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r6 = r2.execute(r0)
                    L85:
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r3)
                        java.lang.Boolean r6 = (java.lang.Boolean) r6
                        boolean r0 = r6.booleanValue()
                        if (r0 == 0) goto L97
                    L90:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r8)
                        return r0
                    L95:
                        r0 = r6
                        goto L5e
                    L97:
                        r8 = 0
                        goto L90
                    L99:
                        r0 = 0
                        goto L39
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.AppJump$policies$2.AnonymousClass2.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel2", new RuleHardCodeModel("高风险链接拦截", jsonObject3, "((cert_token == \"bpea-bullet_open_appjump\") && (target_pkg in [\"com.tencent.mm\",\"com.eg.android.AlipayGphone\"]) && (uri_host(Biz__CONTAINER_LOAD_URL__) endwith [\".volces.com\"])) || ((cert_token == \"bpea-bullet_open_appjump\") && (target_pkg in [\"com.tencent.mm\"]) && (uri_host(Biz__CONTAINER_LOAD_URL__) endwith [\".pstatp.com\",\".oceanplayable.com\",\".pglstatp-toutiao.com\",\".bytescm.com\"]) && ((uri_path(Biz__CONTAINER_LOAD_URL__) matches [\"^/obj/union-fe/playable/[A-Za-z0-9]+/index\\\\.html$\"]) == false)) || ((cert_token == \"bpea-bullet_open_appjump\") && (target_pkg in [\"com.eg.android.AlipayGphone\"]) && (url contains [\"&url=http:\",\"&url=http%3A\",\"?url=http:\",\"?url=http%3A\",\"&qrcode=http:\",\"&qrcode=http%3A\",\"?qrcode=http:\",\"?qrcode=http%3A\"]) && (url matches [\"^((?!render\\\\.alipay\\\\.com|notify_url|alipay_sdk|zhongan\\\\.com|epicc\\\\.com\\\\.cn).)*$\"])) || ((cert_token == \"bpea-bullet_open_appjump\") && (target_pkg == \"com.tencent.mm\") && (uri_host(Biz__CONTAINER_LOAD_URL__) == \"upload.xueersi.com\") && (uri_path(Biz__CONTAINER_LOAD_URL__) startwith [\"/v3/programme/python_assets/\"]) && (uri_path(Biz__CONTAINER_LOAD_URL__) contains [\".html\"]))", "im_high_risk_block", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:127:0x0260  */
                /* JADX WARN: Removed duplicated region for block: B:135:0x0279  */
                /* JADX WARN: Removed duplicated region for block: B:136:0x027c  */
                /* JADX WARN: Removed duplicated region for block: B:54:0x0114  */
                /* JADX WARN: Removed duplicated region for block: B:78:0x0190  */
                /* JADX WARN: Removed duplicated region for block: B:83:0x019a  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r18) {
                    /*
                        Method dump skipped, instructions count: 639
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.AppJump$policies$2.AnonymousClass3.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel3", new RuleHardCodeModel("scene_enterprise_with_homepage", jsonObject4, "(cert_token in [\"bpea-bda_app_link_sdk\",\"bpea-bullet_open_appjump\"]) && (scene_identify(BD,\"scene_enterprise_with_homepage\") == true) && (target_pkg == \"com.tencent.mm\")", "scene_enterprise_with_homepage", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf13;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    boolean zContains = list.contains(it.getValue("cert_token"));
                    Object objExecute = null;
                    boolean z = false;
                    if (zContains) {
                        Func func = it.getFunc("scene_identify");
                        if (func != null) {
                            objExecute = func.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("BD"), "scene_enterprise_with_homepage"));
                        }
                        if (!(objExecute instanceof Boolean) || (bool = (Boolean) objExecute) == null || bool.booleanValue()) {
                            Object value = it.getValue("target_pkg");
                            if (!(value instanceof String) || value == null) {
                                value = "";
                            }
                            if (Intrinsics.areEqual(value, "com.tencent.mm")) {
                                z = true;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel4", new RuleHardCodeModel("scene_with_commerce_czjz", jsonObject5, "((target_pkg == \"com.tencent.mm\") && (scene_identify(BD,\"scene_with_commerce_czjz_in_chat_for_block\") == true)) || ((target_pkg == \"com.tencent.mm\") && (scene_identify(BD,\"scene_with_commerce_czjz_in_qr_for_block\") == true)) || ((target_pkg == \"com.tencent.mm\") && (scene_identify(BD,\"scene_with_commerce_czjz_in_qrchat_for_block\") == true))", "scene_with_commerce_czjz", (AnonymousClass5) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.5
                /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
                /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
                /* JADX WARN: Removed duplicated region for block: B:40:0x0097  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r13) {
                    /*
                        r12 = this;
                        X.027W r13 = (X.C027W) r13
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                        java.lang.String r9 = "target_pkg"
                        java.lang.Object r2 = r13.getValue(r9)
                        boolean r0 = r2 instanceof java.lang.String
                        r1 = 0
                        if (r0 != 0) goto L14
                        r2 = r1
                    L14:
                        java.lang.String r8 = ""
                        if (r2 != 0) goto L19
                        r2 = r8
                    L19:
                        java.lang.String r7 = "com.tencent.mm"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r7)
                        java.lang.String r5 = "BD"
                        r6 = 2
                        java.lang.String r4 = "scene_identify"
                        r11 = 0
                        r3 = 1
                        if (r0 == 0) goto L5a
                        com.bytedance.ruler.base.interfaces.Func r10 = r13.getFunc(r4)
                        if (r10 == 0) goto L58
                        java.lang.Object[] r2 = new java.lang.Object[r6]
                        java.lang.Object r0 = r13.getValue(r5)
                        r2[r11] = r0
                        java.lang.String r0 = "scene_with_commerce_czjz_in_chat_for_block"
                        r2[r3] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r2)
                        java.lang.Object r2 = r10.execute(r0)
                    L44:
                        boolean r0 = r2 instanceof java.lang.Boolean
                        if (r0 == 0) goto L52
                        java.lang.Boolean r2 = (java.lang.Boolean) r2
                        if (r2 == 0) goto L52
                        boolean r0 = r2.booleanValue()
                        if (r0 != r3) goto L5a
                    L52:
                        r11 = 1
                    L53:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r11)
                        return r0
                    L58:
                        r2 = r1
                        goto L44
                    L5a:
                        java.lang.Object r2 = r13.getValue(r9)
                        boolean r0 = r2 instanceof java.lang.String
                        if (r0 == 0) goto L64
                        if (r2 != 0) goto L65
                    L64:
                        r2 = r8
                    L65:
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r7)
                        if (r0 == 0) goto L97
                        com.bytedance.ruler.base.interfaces.Func r10 = r13.getFunc(r4)
                        if (r10 == 0) goto L95
                        java.lang.Object[] r2 = new java.lang.Object[r6]
                        java.lang.Object r0 = r13.getValue(r5)
                        r2[r11] = r0
                        java.lang.String r0 = "scene_with_commerce_czjz_in_qr_for_block"
                        r2[r3] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r2)
                        java.lang.Object r2 = r10.execute(r0)
                    L86:
                        boolean r0 = r2 instanceof java.lang.Boolean
                        if (r0 == 0) goto L52
                        java.lang.Boolean r2 = (java.lang.Boolean) r2
                        if (r2 == 0) goto L52
                        boolean r0 = r2.booleanValue()
                        if (r0 != r3) goto L97
                        goto L52
                    L95:
                        r2 = r1
                        goto L86
                    L97:
                        java.lang.Object r2 = r13.getValue(r9)
                        boolean r0 = r2 instanceof java.lang.String
                        if (r0 == 0) goto La2
                        if (r2 == 0) goto La2
                        r8 = r2
                    La2:
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r7)
                        if (r0 == 0) goto L53
                        com.bytedance.ruler.base.interfaces.Func r2 = r13.getFunc(r4)
                        if (r2 == 0) goto Lc3
                        java.lang.Object[] r1 = new java.lang.Object[r6]
                        java.lang.Object r0 = r13.getValue(r5)
                        r1[r11] = r0
                        java.lang.String r0 = "scene_with_commerce_czjz_in_qrchat_for_block"
                        r1[r3] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r1 = r2.execute(r0)
                    Lc3:
                        boolean r0 = r1 instanceof java.lang.Boolean
                        if (r0 == 0) goto L52
                        java.lang.Boolean r1 = (java.lang.Boolean) r1
                        if (r1 == 0) goto L52
                        boolean r0 = r1.booleanValue()
                        if (r0 != r3) goto L53
                        goto L52
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.AppJump$policies$2.AnonymousClass5.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel5", new RuleHardCodeModel("illegal_pay_block_for_alipay", jsonObject6, "(uri_parameter(url,\"qrcode\") startwith [\"https://dev.pgp1024.com/h5/cash\",\"http://dev.pgp1024.com/h5/cash\",\"http://hndypay.oss-accelerate.aliyuncs.com\",\"https://hndypay.oss-accelerate.aliyuncs.com\"])", "illegal_pay_block_for_alipay", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("startwith");
                    Object objExecute = null;
                    if (operatorLIZ == null) {
                        return null;
                    }
                    Object[] objArr = new Object[2];
                    Func func = it.getFunc("uri_parameter");
                    if (func != null) {
                        objExecute = func.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("url"), "qrcode"));
                    }
                    objArr[0] = objExecute;
                    objArr[1] = listListOf14;
                    return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(objArr));
                }
            })), TuplesKt.to("ruleModel6", new RuleHardCodeModel("fabricate_wpay", jsonObject7, "(scheme == \"weixin\") && (host == \"wap\") && (path startwith [\"/pay\"]) && (cert_token == \"bpea-bullet_open_appjump\") && (query contains [\"prepayid\"]) && (app_id == 1128) && (((!isNull(Biz__CONTAINER_LOAD_URL__)) && (!(uri_host(Biz__CONTAINER_LOAD_URL__) endwith [\"wx.tenpay.com\", \".qq.com\"]))) == true)", "fabricate_wpay", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.7
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:72:0x0165  */
                /* JADX WARN: Removed duplicated region for block: B:75:0x016b  */
                /* JADX WARN: Removed duplicated region for block: B:86:0x0191  */
                /* JADX WARN: Removed duplicated region for block: B:88:0x0197  */
                /* JADX WARN: Removed duplicated region for block: B:89:0x019a  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r13) {
                    /*
                        Method dump skipped, instructions count: 413
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.AppJump$policies$2.AnonymousClass7.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel7", new RuleHardCodeModel("scene_enterprise_with_qr_scan", jsonObject8, "(cert_token in [\"bpea-bullet_open_appjump\"]) && (scene_identify(BD,\"scene_enterprise_with_qr_scan\") == true) && (target_pkg == \"com.tencent.mm\")", "scene_enterprise_with_qr_scan", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf18;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    boolean zContains = list.contains(it.getValue("cert_token"));
                    Object objExecute = null;
                    boolean z = false;
                    if (zContains) {
                        Func func = it.getFunc("scene_identify");
                        if (func != null) {
                            objExecute = func.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("BD"), "scene_enterprise_with_qr_scan"));
                        }
                        if (!(objExecute instanceof Boolean) || (bool = (Boolean) objExecute) == null || bool.booleanValue()) {
                            Object value = it.getValue("target_pkg");
                            if (!(value instanceof String) || value == null) {
                                value = "";
                            }
                            if (Intrinsics.areEqual(value, "com.tencent.mm")) {
                                z = true;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel8", new RuleHardCodeModel("scene_with_ad_live_windmill_active_block_14", jsonObject9, "((scene_identify(BD,\"scene_with_ad_live_windmill_active_block_14\") == true) && (cert_token == \"bpea-bullet_open_appjump\") && (target_pkg == \"com.tencent.mm\")) || ((scene_identify(BD,\"scene_with_ad_live_card_active_block_14\") == true) && (cert_token == \"bpea-bullet_open_appjump\") && (target_pkg == \"com.tencent.mm\"))", "scene_with_ad_live_windmill_active_block_14", (AnonymousClass9) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.9
                /* JADX WARN: Removed duplicated region for block: B:29:0x006c  */
                /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
                /* JADX WARN: Removed duplicated region for block: B:54:0x00be  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r14) {
                    /*
                        r13 = this;
                        X.027W r14 = (X.C027W) r14
                        java.lang.String r0 = "it"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                        java.lang.String r11 = "scene_identify"
                        com.bytedance.ruler.base.interfaces.Func r3 = r14.getFunc(r11)
                        java.lang.String r9 = "BD"
                        r10 = 2
                        r1 = 0
                        r12 = 0
                        r8 = 1
                        if (r3 == 0) goto Lc3
                        java.lang.Object[] r2 = new java.lang.Object[r10]
                        java.lang.Object r0 = r14.getValue(r9)
                        r2[r12] = r0
                        java.lang.String r0 = "scene_with_ad_live_windmill_active_block_14"
                        r2[r8] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r2)
                        java.lang.Object r2 = r3.execute(r0)
                    L2b:
                        boolean r0 = r2 instanceof java.lang.Boolean
                        if (r0 == 0) goto Lc0
                        java.lang.Boolean r2 = (java.lang.Boolean) r2
                        if (r2 == 0) goto Lc0
                        boolean r0 = r2.booleanValue()
                        if (r0 == r8) goto Lc0
                        r0 = 0
                    L3a:
                        java.lang.String r6 = "bpea-bullet_open_appjump"
                        java.lang.String r7 = "cert_token"
                        java.lang.String r4 = ""
                        if (r0 == 0) goto Lbe
                        java.lang.Object r2 = r14.getValue(r7)
                        boolean r0 = r2 instanceof java.lang.String
                        if (r0 == 0) goto L4c
                        if (r2 != 0) goto L4d
                    L4c:
                        r2 = r4
                    L4d:
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r6)
                        if (r0 == 0) goto Lbe
                        r0 = 1
                    L54:
                        java.lang.String r3 = "com.tencent.mm"
                        java.lang.String r5 = "target_pkg"
                        if (r0 == 0) goto L72
                        java.lang.Object r2 = r14.getValue(r5)
                        boolean r0 = r2 instanceof java.lang.String
                        if (r0 == 0) goto L65
                        if (r2 != 0) goto L66
                    L65:
                        r2 = r4
                    L66:
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
                        if (r0 == 0) goto L72
                    L6c:
                        r12 = 1
                    L6d:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r12)
                        return r0
                    L72:
                        com.bytedance.ruler.base.interfaces.Func r2 = r14.getFunc(r11)
                        if (r2 == 0) goto L8d
                        java.lang.Object[] r1 = new java.lang.Object[r10]
                        java.lang.Object r0 = r14.getValue(r9)
                        r1[r12] = r0
                        java.lang.String r0 = "scene_with_ad_live_card_active_block_14"
                        r1[r8] = r0
                        java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                        java.lang.Object r1 = r2.execute(r0)
                    L8d:
                        boolean r0 = r1 instanceof java.lang.Boolean
                        if (r0 == 0) goto L9b
                        java.lang.Boolean r1 = (java.lang.Boolean) r1
                        if (r1 == 0) goto L9b
                        boolean r0 = r1.booleanValue()
                        if (r0 != r8) goto L6d
                    L9b:
                        java.lang.Object r1 = r14.getValue(r7)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto La5
                        if (r1 != 0) goto La6
                    La5:
                        r1 = r4
                    La6:
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
                        if (r0 == 0) goto L6d
                        java.lang.Object r1 = r14.getValue(r5)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto Lb7
                        if (r1 == 0) goto Lb7
                        r4 = r1
                    Lb7:
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r3)
                        if (r0 == 0) goto L6d
                        goto L6c
                    Lbe:
                        r0 = 0
                        goto L54
                    Lc0:
                        r0 = 1
                        goto L3a
                    Lc3:
                        r2 = r1
                        goto L2b
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.AppJump$policies$2.AnonymousClass9.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel9", new RuleHardCodeModel("test-黑链接", jsonObject10, "(url startwith [\"weixin://dl/business/?t=B6abLqV0002\",\"weixin://dl/business/?t=B6abLqV0004\"])", "test_black_url", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.10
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
                        return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("url"), listListOf19));
                    }
                    return null;
                }
            })), TuplesKt.to("ruleModel10", new RuleHardCodeModel("illegal_pay_block", jsonObject6, "(uri_host(Biz__CONTAINER_LOAD_URL__) in [\"hndypay.oss-accelerate.aliyuncs.com\",\"dev.pgp1024.com\"])", "illegal_pay_block", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.11
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf20;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    Func func = it.getFunc("uri_host");
                    if (func != null) {
                        objExecute = func.execute(CollectionsKt__CollectionsJVMKt.listOf(it.getValue("Biz__CONTAINER_LOAD_URL__")));
                    } else {
                        objExecute = null;
                    }
                    return Boolean.valueOf(list.contains(objExecute));
                }
            })), TuplesKt.to("ruleModel11", new RuleHardCodeModel("fans_group_illegal_enter_alipay", jsonObject11, "((target_pkg == \"com.eg.android.AlipayGphone\") && (query contains [\"url\",\"qrcode\"]) && ((query contains \".alipay.com\") == false) && (scene_identify(BD,\"scene_qr_scan_by_fans_group\") == true) && (query contains [\"10000007\",\"20000067\",\"68687748\",\"68687811\"])) || ((target_pkg == \"com.eg.android.AlipayGphone\") && (query contains [\"url\",\"qrcode\"]) && ((query contains \".alipay.com\") == false) && (scene_identify(BD,\"scene_with_fans_group\") == true) && (query contains [\"20000067\",\"10000007\",\"68687748\",\"68687811\"]))", "fans_group_illegal_enter_alipay", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.12
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:44:0x00d8  */
                /* JADX WARN: Removed duplicated region for block: B:49:0x00e2  */
                /* JADX WARN: Removed duplicated region for block: B:90:0x01a3  */
                /* JADX WARN: Removed duplicated region for block: B:92:0x01a9  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r18) {
                    /*
                        Method dump skipped, instructions count: 428
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.AppJump$policies$2.AnonymousClass12.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel12", new RuleHardCodeModel("scene_enterprise_with_chat", jsonObject12, "(cert_token == \"bpea-bullet_open_appjump\") && (scene_identify(BD,\"scene_enterprise_chat\") == true) && (target_pkg == \"com.tencent.mm\")", "scene_enterprise_with_chat", (AnonymousClass13) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.13
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("cert_token");
                    Object objExecute = null;
                    if (!(value instanceof String)) {
                        value = null;
                    }
                    Object obj = "";
                    if (value == null) {
                        value = "";
                    }
                    boolean z = false;
                    if (Intrinsics.areEqual(value, "bpea-bullet_open_appjump")) {
                        Func func = it.getFunc("scene_identify");
                        if (func != null) {
                            objExecute = func.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("BD"), "scene_enterprise_chat"));
                        }
                        if (!(objExecute instanceof Boolean) || (bool = (Boolean) objExecute) == null || bool.booleanValue()) {
                            Object value2 = it.getValue("target_pkg");
                            if ((value2 instanceof String) && value2 != null) {
                                obj = value2;
                            }
                            if (Intrinsics.areEqual(obj, "com.tencent.mm")) {
                                z = true;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel13", new RuleHardCodeModel("Bullet证书唤出二次确认", jsonObject13, "(cert_token == \"bpea-bullet_open_appjump\") && (uri_host(Biz__CONTAINER_LOAD_URL__) out reconfirm_out) && ((Biz__CONTAINER_LOAD_URL__ startwith third_link_out) == false)", "im_bullet_reconfirm", (AnonymousClass14) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.14
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Object objExecute;
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("cert_token");
                    Object objExecute2 = null;
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    boolean z = false;
                    if (Intrinsics.areEqual(value, "bpea-bullet_open_appjump")) {
                        Object value2 = it.getValue("reconfirm_!in");
                        Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                        Collection collection = (Collection) value2;
                        Func func = it.getFunc("uri_host");
                        if (func != null) {
                            objExecute = func.execute(CollectionsKt__CollectionsJVMKt.listOf(it.getValue("Biz__CONTAINER_LOAD_URL__")));
                        } else {
                            objExecute = null;
                        }
                        if (!collection.contains(objExecute)) {
                            Operator operatorLIZ = it.LIZ("startwith");
                            if (operatorLIZ != null) {
                                objExecute2 = operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("Biz__CONTAINER_LOAD_URL__"), it.getValue("third_link_out")));
                            }
                            if ((objExecute2 instanceof Boolean) && (bool = (Boolean) objExecute2) != null && (!bool.booleanValue())) {
                                z = true;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel14", new RuleHardCodeModel("兜底检查-发现dynamic未匹配流量", jsonObject14, "(cert_control == \"dynamic\")", "uncaught_by_dynamic", (AnonymousClass15) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.15
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("cert_control");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(value, "dynamic"));
                }
            })), TuplesKt.to("ruleModel15", new RuleHardCodeModel("全局白名单检测", jsonObject15, "(target_pkg in global_white_pkg_list) || (scheme in global_white_scheme_list) || (scheme_to_host in global_white_host_list) || (scheme_to_path in global_white_path_list) || (url in global_white_url_list) || (action in global_white_action_list) || (category in global_white_category_list)", "white_list_check", (AnonymousClass16) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.16
                /* JADX WARN: Removed duplicated region for block: B:16:0x00b1  */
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
                        java.lang.String r0 = "global_white_pkg_list"
                        java.lang.Object r1 = r5.getValue(r0)
                        java.lang.String r2 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.util.Collection r1 = (java.util.Collection) r1
                        java.lang.String r0 = "target_pkg"
                        java.lang.Object r0 = r5.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        r3 = 0
                        if (r0 != 0) goto Lb1
                        java.lang.String r0 = "global_white_scheme_list"
                        java.lang.Object r1 = r5.getValue(r0)
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.util.Collection r1 = (java.util.Collection) r1
                        java.lang.String r0 = "scheme"
                        java.lang.Object r0 = r5.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 != 0) goto Lb1
                        java.lang.String r0 = "global_white_host_list"
                        java.lang.Object r1 = r5.getValue(r0)
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.util.Collection r1 = (java.util.Collection) r1
                        java.lang.String r0 = "scheme_to_host"
                        java.lang.Object r0 = r5.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 != 0) goto Lb1
                        java.lang.String r0 = "global_white_path_list"
                        java.lang.Object r1 = r5.getValue(r0)
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.util.Collection r1 = (java.util.Collection) r1
                        java.lang.String r0 = "scheme_to_path"
                        java.lang.Object r0 = r5.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 != 0) goto Lb1
                        java.lang.String r0 = "global_white_url_list"
                        java.lang.Object r1 = r5.getValue(r0)
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.util.Collection r1 = (java.util.Collection) r1
                        java.lang.String r0 = "url"
                        java.lang.Object r0 = r5.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 != 0) goto Lb1
                        java.lang.String r0 = "global_white_action_list"
                        java.lang.Object r1 = r5.getValue(r0)
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.util.Collection r1 = (java.util.Collection) r1
                        java.lang.String r0 = "action"
                        java.lang.Object r0 = r5.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 != 0) goto Lb1
                        java.lang.String r0 = "global_white_category_list"
                        java.lang.Object r1 = r5.getValue(r0)
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
                        java.util.Collection r1 = (java.util.Collection) r1
                        java.lang.String r0 = "category"
                        java.lang.Object r0 = r5.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto Lb2
                    Lb1:
                        r3 = 1
                    Lb2:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.AppJump$policies$2.AnonymousClass16.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel16", new RuleHardCodeModel("illegal_shopcart_anchor_click", jsonObject16, "(cert_token == \"bpea-bullet_open_appjump\") && (scene_identify(BD,\"scene_with_illegal_shopcart_anchor_click\") == true) && (target_pkg == \"com.eg.android.AlipayGphone\")", "illegal_shopcart_anchor_click", (AnonymousClass17) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.17
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("cert_token");
                    Object objExecute = null;
                    if (!(value instanceof String)) {
                        value = null;
                    }
                    Object obj = "";
                    if (value == null) {
                        value = "";
                    }
                    boolean z = false;
                    if (Intrinsics.areEqual(value, "bpea-bullet_open_appjump")) {
                        Func func = it.getFunc("scene_identify");
                        if (func != null) {
                            objExecute = func.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("BD"), "scene_with_illegal_shopcart_anchor_click"));
                        }
                        if (!(objExecute instanceof Boolean) || (bool = (Boolean) objExecute) == null || bool.booleanValue()) {
                            Object value2 = it.getValue("target_pkg");
                            if ((value2 instanceof String) && value2 != null) {
                                obj = value2;
                            }
                            if (Intrinsics.areEqual(obj, "com.eg.android.AlipayGphone")) {
                                z = true;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel17", new RuleHardCodeModel("全网搜场景二次确认弹窗", jsonObject17, "(cert_token == \"bpea_appjump_search_synthesis\") && ((Biz__CONTAINER_LOAD_URL__ matches search_page_id_out_regex) == false)", "search_synthesis_reconfirm", (AnonymousClass18) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.18
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("cert_token");
                    Object objExecute = null;
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    boolean z = false;
                    if (Intrinsics.areEqual(value, "bpea_appjump_search_synthesis")) {
                        Operator operatorLIZ = it.LIZ("matches");
                        if (operatorLIZ != null) {
                            objExecute = operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("Biz__CONTAINER_LOAD_URL__"), it.getValue("search_page_id_out_regex")));
                        }
                        if ((objExecute instanceof Boolean) && (bool = (Boolean) objExecute) != null && (!bool.booleanValue())) {
                            z = true;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel18", new RuleHardCodeModel("兜底检查-发现fixed未匹配流量", jsonObject18, "(cert_control == \"fixed\")", "uncaught_by_fixed", (AnonymousClass19) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.19
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("cert_control");
                    if (!(value instanceof String) || value == null) {
                        value = "";
                    }
                    return Boolean.valueOf(Intrinsics.areEqual(value, "fixed"));
                }
            })), TuplesKt.to("ruleModel19", new RuleHardCodeModel("兜底检查-纯兜底", jsonObject19, "true", "uncaught_by_default", (AnonymousClass20) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.20
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            })), TuplesKt.to("ruleModel20", new RuleHardCodeModel("scene_with_ad_live_windmill_active_block", jsonObject20, "(cert_token == \"bpea-bda_app_link_sdk\") && (target_pkg == \"com.tencent.mm\") && (scene_identify(BD,\"scene_with_ad_live_windmill_active_block\") == true)", "scene_with_ad_live_windmill_active_block", (AnonymousClass21) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.21
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("cert_token");
                    Object objExecute = null;
                    if (!(value instanceof String)) {
                        value = null;
                    }
                    Object obj = "";
                    if (value == null) {
                        value = "";
                    }
                    boolean z = false;
                    if (Intrinsics.areEqual(value, "bpea-bda_app_link_sdk")) {
                        Object value2 = it.getValue("target_pkg");
                        if ((value2 instanceof String) && value2 != null) {
                            obj = value2;
                        }
                        if (Intrinsics.areEqual(obj, "com.tencent.mm")) {
                            Func func = it.getFunc("scene_identify");
                            if (func != null) {
                                objExecute = func.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("BD"), "scene_with_ad_live_windmill_active_block"));
                            }
                            if (!(objExecute instanceof Boolean) || (bool = (Boolean) objExecute) == null || bool.booleanValue()) {
                                z = true;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel21", new RuleHardCodeModel("精准检测", jsonObject21, "((cert_control == \"fixed\") && (target_pkg in cert_trust_package)) || ((cert_control == \"fixed\") && (scheme in cert_trust_scheme)) || ((cert_control == \"fixed\") && (scheme_to_host in cert_trust_host)) || ((cert_control == \"fixed\") && (scheme_to_path in cert_trust_path)) || ((cert_control == \"fixed\") && (url in cert_trust_url)) || ((cert_control == \"fixed\") && (action in cert_trust_action))", "precision_check", (AnonymousClass22) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.22
                /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
                /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
                /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
                /* JADX WARN: Removed duplicated region for block: B:41:0x00c0  */
                /* JADX WARN: Removed duplicated region for block: B:50:0x00eb  */
                /* JADX WARN: Removed duplicated region for block: B:59:0x0115  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r8) {
                    /*
                        Method dump skipped, instructions count: 280
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.AppJump$policies$2.AnonymousClass22.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel22", new RuleHardCodeModel("scene_enterprise_with_anchor", jsonObject22, "(cert_token in [\"bpea-bda_app_link_sdk\",\"bpea-bullet_open_appjump\"]) && (scene_identify(BD,\"scene_entrance_with_anchor\") == true) && (target_pkg == \"com.tencent.mm\")", "scene_enterprise_with_anchor", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.23
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<String> list = listListOf13;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.Collection<*>");
                    boolean zContains = list.contains(it.getValue("cert_token"));
                    Object objExecute = null;
                    boolean z = false;
                    if (zContains) {
                        Func func = it.getFunc("scene_identify");
                        if (func != null) {
                            objExecute = func.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("BD"), "scene_entrance_with_anchor"));
                        }
                        if (!(objExecute instanceof Boolean) || (bool = (Boolean) objExecute) == null || bool.booleanValue()) {
                            Object value = it.getValue("target_pkg");
                            if (!(value instanceof String) || value == null) {
                                value = "";
                            }
                            if (Intrinsics.areEqual(value, "com.tencent.mm")) {
                                z = true;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel23", new RuleHardCodeModel("illegal_pay_block_for_alipay_url", jsonObject6, "(uri_parameter(url,\"url\") startwith [\"https://dev.pgp1024.com/h5/cash\",\"http://dev.pgp1024.com/h5/cash\",\"http://hndypay.oss-accelerate.aliyuncs.com\",\"https://hndypay.oss-accelerate.aliyuncs.com\"])", "illegal_pay_block_for_alipay_url", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.24
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Operator operatorLIZ = it.LIZ("startwith");
                    Object objExecute = null;
                    if (operatorLIZ == null) {
                        return null;
                    }
                    Object[] objArr = new Object[2];
                    Func func = it.getFunc("uri_parameter");
                    if (func != null) {
                        objExecute = func.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("url"), "url"));
                    }
                    objArr[0] = objExecute;
                    objArr[1] = listListOf14;
                    return operatorLIZ.execute(CollectionsKt__CollectionsKt.listOf(objArr));
                }
            })), TuplesKt.to("ruleModel24", new RuleHardCodeModel("黑名单-自动跳转外部应用", jsonObject23, "(silent_mode_duration > 2000)", "probe_check_auto_launch", (AnonymousClass25) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.25
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Integer num;
                    Long lValueOf;
                    long jLongValue;
                    boolean z;
                    Long l;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("silent_mode_duration");
                    if ((value instanceof Long) && (l = (Long) value) != null) {
                        jLongValue = l.longValue();
                    } else {
                        Object value2 = it.getValue("silent_mode_duration");
                        if ((value2 instanceof Integer) && (num = (Integer) value2) != null && (lValueOf = Long.valueOf(num.intValue())) != null) {
                            jLongValue = lValueOf.longValue();
                        }
                        z = false;
                        return Boolean.valueOf(z);
                    }
                    if (jLongValue > 2000) {
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel25", new RuleHardCodeModel("fans_group_private_transactions", jsonObject24, "((scheme == \"weixin\") && (host == \"wap\") && (path == \"/pay\") && (scene_identify(BD,\"scene_qr_scan_by_fans_group\") == true) && (cert_token == \"bpea-bullet_open_appjump\")) || ((scheme == \"alipayqr\") && (scene_identify(BD,\"scene_qr_scan_by_fans_group\") == true) && (cert_token == \"bpea-bullet_open_appjump\")) || ((url startwith [\"weixin://dl/business/?t=\"]) && (scene_identify(BD,\"scene_qr_scan_by_fans_group\") == true) && (cert_token == \"bpea-bullet_open_appjump\"))", "fans_group_private_transactions", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.26
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:43:0x009a  */
                /* JADX WARN: Removed duplicated region for block: B:46:0x00a0  */
                /* JADX WARN: Removed duplicated region for block: B:69:0x00ed  */
                /* JADX WARN: Removed duplicated region for block: B:92:0x0159  */
                /* JADX WARN: Removed duplicated region for block: B:93:0x015c  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Object invoke(X.C027W r14) {
                    /*
                        Method dump skipped, instructions count: 351
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.AppJump$policies$2.AnonymousClass26.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel26", new RuleHardCodeModel("scene_enterprise_with_live_windmill", jsonObject25, "(cert_token == \"bpea-bda_app_link_sdk\") && (scene_identify(BD,\"scene_enterprise_with_live_windmill\") == true) && (target_pkg == \"com.tencent.mm\")", "scene_enterprise_with_live_windmill", (AnonymousClass27) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.27
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(C027W c027w) {
                    Boolean bool;
                    C027W it = c027w;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object value = it.getValue("cert_token");
                    Object objExecute = null;
                    if (!(value instanceof String)) {
                        value = null;
                    }
                    Object obj = "";
                    if (value == null) {
                        value = "";
                    }
                    boolean z = false;
                    if (Intrinsics.areEqual(value, "bpea-bda_app_link_sdk")) {
                        Func func = it.getFunc("scene_identify");
                        if (func != null) {
                            objExecute = func.execute(CollectionsKt__CollectionsKt.listOf(it.getValue("BD"), "scene_enterprise_with_live_windmill"));
                        }
                        if (!(objExecute instanceof Boolean) || (bool = (Boolean) objExecute) == null || bool.booleanValue()) {
                            Object value2 = it.getValue("target_pkg");
                            if ((value2 instanceof String) && value2 != null) {
                                obj = value2;
                            }
                            if (Intrinsics.areEqual(obj, "com.tencent.mm")) {
                                z = true;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            })), TuplesKt.to("ruleModel27", new RuleHardCodeModel("search_synthesis_escape", jsonObject26, "(cert_token == \"bpea_appjump_search_synthesis\") && (Biztoken_type in [\"tt_stock\",\"channel_stock\",\"futures_pic\",\"tt_fund\",\"tt_market_value\",\"lightapp_caibao\",\"tt_bankuai\"])", "search_synthesis_escape", new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.28
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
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
                        java.lang.String r0 = "cert_token"
                        java.lang.Object r1 = r3.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L13
                        if (r1 != 0) goto L15
                    L13:
                        java.lang.String r1 = ""
                    L15:
                        java.lang.String r0 = "bpea_appjump_search_synthesis"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L37
                        java.util.List<java.lang.String> r1 = r2
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.Collection<*>"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        java.lang.String r0 = "Biztoken_type"
                        java.lang.Object r0 = r3.getValue(r0)
                        boolean r0 = r1.contains(r0)
                        if (r0 == 0) goto L37
                        r0 = 1
                    L32:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L37:
                        r0 = 0
                        goto L32
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.AppJump$policies$2.AnonymousClass28.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel28", new RuleHardCodeModel("IM Bullet 唤出 Seclink 检测", jsonObject27, "(Bizsqr_id == \"im\") && (cert_token == \"bpea-bullet_open_appjump\")", "im_bullet_seclink", (AnonymousClass29) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.29
                /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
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
                        java.lang.String r0 = "Bizsqr_id"
                        java.lang.Object r3 = r5.getValue(r0)
                        boolean r1 = r3 instanceof java.lang.String
                        r0 = 0
                        if (r1 != 0) goto L13
                        r3 = r0
                    L13:
                        java.lang.String r2 = ""
                        if (r3 != 0) goto L18
                        r3 = r2
                    L18:
                        java.lang.String r0 = "im"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
                        if (r0 == 0) goto L3b
                        java.lang.String r0 = "cert_token"
                        java.lang.Object r1 = r5.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L2d
                        if (r1 == 0) goto L2d
                        r2 = r1
                    L2d:
                        java.lang.String r0 = "bpea-bullet_open_appjump"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                        if (r0 == 0) goto L3b
                        r0 = 1
                    L36:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L3b:
                        r0 = 0
                        goto L36
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.AppJump$policies$2.AnonymousClass29.invoke(java.lang.Object):java.lang.Object");
                }
            })), TuplesKt.to("ruleModel29", new RuleHardCodeModel("兜底检查-内部流量", jsonObject28, "(cert_token == \"\") || (cert_control == \"internal\")", "uncaught_by_internal", (AnonymousClass30) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$policies$2.30
                /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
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
                        java.lang.String r0 = "cert_token"
                        java.lang.Object r3 = r5.getValue(r0)
                        boolean r1 = r3 instanceof java.lang.String
                        r0 = 0
                        if (r1 != 0) goto L13
                        r3 = r0
                    L13:
                        java.lang.String r2 = ""
                        if (r3 != 0) goto L18
                        r3 = r2
                    L18:
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
                        if (r0 != 0) goto L39
                        java.lang.String r0 = "cert_control"
                        java.lang.Object r1 = r5.getValue(r0)
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L2b
                        if (r1 == 0) goto L2b
                        r2 = r1
                    L2b:
                        java.lang.String r0 = "internal"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                        if (r0 != 0) goto L39
                        r0 = 0
                    L34:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        return r0
                    L39:
                        r0 = 1
                        goto L34
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.hardcode.AppJump$policies$2.AnonymousClass30.invoke(java.lang.Object):java.lang.Object");
                }
            })));
        }
    });
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((AppJump$strategies$2) new Function0<LinkedHashMap<String, ArrayList<String>>>() { // from class: com.bytedance.hardcode.AppJump$strategies$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<String, ArrayList<String>> invoke() {
            LinkedHashMap<String, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put("app_jump_global_strategies", CollectionsKt__CollectionsKt.arrayListOf("ruleModel15", "ruleModel21", "ruleModel27", "ruleModel2", "ruleModel4", "ruleModel6", "ruleModel10", "ruleModel5", "ruleModel23", "ruleModel0", "ruleModel11", "ruleModel20", "ruleModel16", "ruleModel8", "ruleModel9", "ruleModel28", "ruleModel1", "ruleModel13", "ruleModel17", "ruleModel12", "ruleModel22", "ruleModel26", "ruleModel3", "ruleModel7", "ruleModel25", "ruleModel24", "ruleModel18", "ruleModel14", "ruleModel29", "ruleModel19"));
            return linkedHashMap;
        }
    });
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(62));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy((AppJump$fastSelectIds$2) new Function0<LinkedHashMap<Integer, ArrayList<String>>>() { // from class: com.bytedance.hardcode.AppJump$fastSelectIds$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ LinkedHashMap<Integer, ArrayList<String>> invoke() {
            LinkedHashMap<Integer, ArrayList<String>> linkedHashMap = new LinkedHashMap<>();
            linkedHashMap.put(-1, CollectionsKt__CollectionsKt.arrayListOf("strategyModel0"));
            return linkedHashMap;
        }
    });
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new Function0<ArrayList<RuleHardCodeModel>>() { // from class: com.bytedance.hardcode.AppJump$ruleHardCodeModelList$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ArrayList<RuleHardCodeModel> invoke() {
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(this.this$0.LIZ, "{\"strategy\":\"app_jump_global_strategies\"}", JsonObject.class);
            Intrinsics.checkNotNull(jsonObject);
            return CollectionsKt__CollectionsKt.arrayListOf(new RuleHardCodeModel("唤出策略集合", jsonObject, "true", "唤出策略集合", (AnonymousClass1) new Function1<C027W, Object>() { // from class: com.bytedance.hardcode.AppJump$ruleHardCodeModelList$2.1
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
        return "670d2e0e267a8e64f3f7f7c5beaa7727";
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
