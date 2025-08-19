package com.ss.android.ugc.aweme.search.common.tab;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.commodity.helper.VideoInfoExtraHelper;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class ECSearchContext {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(687));
    public static int LIZIZ;

    public static boolean LIZIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static String LIZ(ECSearchParam eCSearchParam) {
        boolean z;
        Boolean bool;
        boolean zBooleanValue;
        String str;
        Object obj;
        Object obj2;
        Object obj3;
        Boolean bool2;
        boolean zBooleanValue2;
        Boolean bool3;
        String str2;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        String videoInfoExtra = eCSearchParam.getVideoInfoExtra();
        boolean zBooleanValue3 = false;
        if (videoInfoExtra != null && !StringsKt__StringsKt.isBlank(videoInfoExtra)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                String groupId = eCSearchParam.getGroupId();
                String videoInfoExtra2 = eCSearchParam.getVideoInfoExtra();
                if (videoInfoExtra2 == null) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(videoInfoExtra2);
                Lazy lazy = VideoInfoExtraHelper.LIZ;
                try {
                    Object obj9 = jSONObject.get("enable_log");
                    if (!(obj9 instanceof Boolean)) {
                        obj9 = null;
                    }
                    bool = (Boolean) obj9;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.tab.ecs2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                    bool = null;
                }
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    return null;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("enter_group_id", groupId);
                Lazy lazy2 = VideoInfoExtraHelper.LIZ;
                try {
                    Object obj10 = jSONObject.get("content_type");
                    if (!(obj10 instanceof String)) {
                        obj10 = null;
                    }
                    str = (String) obj10;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.com.tab.ecs2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                    str = null;
                }
                if (Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
                    Lazy lazy3 = VideoInfoExtraHelper.LIZ;
                    try {
                        Object obj11 = jSONObject.get("is_livehead");
                        if (!(obj11 instanceof Boolean)) {
                            obj11 = null;
                        }
                        bool2 = (Boolean) obj11;
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.sea.com.tab.ecs2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                        bool2 = null;
                    }
                    if (bool2 == null) {
                        zBooleanValue2 = false;
                    } else {
                        zBooleanValue2 = bool2.booleanValue();
                    }
                    Lazy lazy4 = VideoInfoExtraHelper.LIZ;
                    try {
                        Object obj12 = jSONObject.get("is_ecom_cart");
                        if (!(obj12 instanceof Boolean)) {
                            obj12 = null;
                        }
                        bool3 = (Boolean) obj12;
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.sea.com.tab.ecs2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                        bool3 = null;
                    }
                    if (bool3 != null) {
                        zBooleanValue3 = bool3.booleanValue();
                    }
                    if (zBooleanValue3) {
                        str2 = "cart_video";
                    } else {
                        str2 = "other_video";
                    }
                    jSONObject2.putOpt("content_type", str2);
                    Lazy lazy5 = VideoInfoExtraHelper.LIZ;
                    try {
                        obj4 = jSONObject.get("author_id");
                    } catch (Throwable th5) {
                        CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.sea.com.tab.ecs2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    if (!(obj4 instanceof Object)) {
                        obj4 = null;
                    }
                    jSONObject2.putOpt("author_id", obj4);
                    Lazy lazy6 = VideoInfoExtraHelper.LIZ;
                    try {
                        obj5 = jSONObject.get("duration");
                    } catch (Throwable th6) {
                        CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.sea.com.tab.ecs2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    if (!(obj5 instanceof Object)) {
                        obj5 = null;
                    }
                    jSONObject2.putOpt("duration", obj5);
                    Lazy lazy7 = VideoInfoExtraHelper.LIZ;
                    try {
                        obj6 = jSONObject.get("feed_duration");
                    } catch (Throwable th7) {
                        CatcherTrace.reportThrowable(th7, "c.s.a.u.aw.sea.com.tab.ecs2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    if (!(obj6 instanceof Object)) {
                        obj6 = null;
                    }
                    jSONObject2.putOpt("feed_duration", obj6);
                    if (zBooleanValue3) {
                        Lazy lazy8 = VideoInfoExtraHelper.LIZ;
                        try {
                            obj8 = jSONObject.get("product_id");
                        } catch (Throwable th8) {
                            CatcherTrace.reportThrowable(th8, "c.s.a.u.aw.sea.com.tab.ecs2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        if (!(obj8 instanceof Object)) {
                            obj8 = null;
                        }
                        jSONObject2.putOpt("product_id", obj8);
                    }
                    if (zBooleanValue2) {
                        Lazy lazy9 = VideoInfoExtraHelper.LIZ;
                        try {
                            obj7 = jSONObject.get("room_id");
                        } catch (Throwable th9) {
                            CatcherTrace.reportThrowable(th9, "c.s.a.u.aw.sea.com.tab.ecs2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        if (!(obj7 instanceof Object)) {
                            obj7 = null;
                        }
                        jSONObject2.putOpt("livehead_room_id", obj7);
                    }
                } else if (Intrinsics.areEqual(str, "live")) {
                    jSONObject2.putOpt("content_type", "live_cell");
                    Lazy lazy10 = VideoInfoExtraHelper.LIZ;
                    try {
                        obj = jSONObject.get("author_id");
                    } catch (Throwable th10) {
                        CatcherTrace.reportThrowable(th10, "c.s.a.u.aw.sea.com.tab.ecs2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    if (!(obj instanceof Object)) {
                        obj = null;
                    }
                    jSONObject2.putOpt("author_id", obj);
                    Lazy lazy11 = VideoInfoExtraHelper.LIZ;
                    try {
                        obj2 = jSONObject.get("duration");
                    } catch (Throwable th11) {
                        CatcherTrace.reportThrowable(th11, "c.s.a.u.aw.sea.com.tab.ecs2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    if (!(obj2 instanceof Object)) {
                        obj2 = null;
                    }
                    jSONObject2.putOpt("duration", obj2);
                    Lazy lazy12 = VideoInfoExtraHelper.LIZ;
                    try {
                        obj3 = jSONObject.get("product_id");
                    } catch (Throwable th12) {
                        CatcherTrace.reportThrowable(th12, "c.s.a.u.aw.sea.com.tab.ecs2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    if (!(obj3 instanceof Object)) {
                        obj3 = null;
                    }
                    jSONObject2.putOpt("product_id", obj3);
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            } catch (Throwable th13) {
                CatcherTrace.reportThrowable(th13, "c.s.a.u.aw.sea.com.tab.ecs2", "gaffep", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e3  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(int r9, java.lang.String r10, java.lang.String r11, X.InterfaceC1175140gZp r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, com.ss.android.ugc.aweme.search.common.bean.ECSearchParam r16) {
        /*
            java.lang.String r4 = ""
            r1 = 0
            if (r12 == 0) goto La
            X.0gTU r8 = r12.Ml()
            goto Lb
        La:
            r8 = r1
        Lb:
            com.google.gson.Gson r2 = new com.google.gson.Gson     // Catch: java.lang.Throwable -> L28
            r2.<init>()     // Catch: java.lang.Throwable -> L28
            if (r8 == 0) goto L13
            goto L15
        L13:
            r0 = r1
            goto L19
        L15:
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r8.LIZ()     // Catch: java.lang.Throwable -> L28
        L19:
            java.lang.String r6 = r2.toJson(r0)     // Catch: java.lang.Throwable -> L28
            java.lang.String r0 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Throwable -> L28
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2b
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L2b
            goto L3e
        L28:
            r7 = move-exception
            r6 = r4
            goto L2c
        L2b:
            r7 = move-exception
        L2c:
            java.lang.String r5 = "c.s.a.u.aw.sea.com.tab.ecs2"
            java.lang.String r3 = "mcom16tabsw"
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r5, r3, r2, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r7)
            kotlin.Result.m1866constructorimpl(r0)
        L3e:
            X.0gTW r2 = new X.0gTW
            r2.<init>()
            java.lang.String r0 = "log_pb"
            r2.LIZJ(r0, r6)
            if (r8 == 0) goto Le3
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r8.LIZ()
            if (r0 == 0) goto Le3
            java.lang.String r3 = r0.getImprId()
        L54:
            java.lang.String r0 = "impr_id"
            r2.LIZJ(r0, r3)
            r0 = 0
            java.lang.String r3 = X.C1171180gTR.LIZIZ(r0)
            java.lang.String r0 = "search_id"
            r2.LIZJ(r0, r3)
            if (r16 == 0) goto Le1
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r16.getSearchResultParam()
            if (r0 == 0) goto Le1
            java.lang.String r3 = r0.getKeyword()
        L6f:
            java.lang.String r0 = "search_keyword"
            r2.LIZJ(r0, r3)
            if (r8 == 0) goto Ldf
            java.lang.Integer r0 = r8.LIZLLL()
        L7a:
            java.lang.String r3 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "rank"
            r2.LIZJ(r0, r3)
            if (r16 == 0) goto Ldd
            java.lang.String r3 = r16.getEnterFrom()
        L89:
            java.lang.String r0 = "shop"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r0)
            if (r0 == 0) goto Lce
            java.lang.String r4 = "search_order_center_tab_shop"
        L93:
            java.lang.String r0 = "enter_from"
            r2.LIZJ(r0, r4)
            java.lang.String r0 = "tab_key"
            r2.LIZJ(r0, r15)
            java.lang.String r0 = "pre_tab_key"
            r2.LIZJ(r0, r14)
            java.lang.String r0 = "switch_type"
            r2.LIZJ(r0, r13)
            if (r8 == 0) goto Lad
            java.lang.String r1 = r8.LIZIZ()
        Lad:
            java.lang.String r0 = "show_format"
            r2.LIZJ(r0, r1)
            java.lang.String r1 = java.lang.String.valueOf(r9)
            java.lang.String r0 = "tab_position"
            r2.LIZJ(r0, r1)
            java.lang.String r0 = "tab_type"
            r2.LIZJ(r0, r15)
            java.lang.String r0 = "tab_name"
            r2.LIZJ(r0, r10)
            java.lang.String r0 = "show_impr_id"
            r2.LIZJ(r0, r11)
            r2.LIZLLL()
            return
        Lce:
            java.lang.String r0 = "ecom_live"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r0)
            if (r0 == 0) goto Ld9
            java.lang.String r4 = "search_order_center_tab_live"
            goto L93
        Ld9:
            if (r3 == 0) goto L93
            r4 = r3
            goto L93
        Ldd:
            r3 = r1
            goto L89
        Ldf:
            r0 = r1
            goto L7a
        Le1:
            r3 = r1
            goto L6f
        Le3:
            r3 = r1
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.tab.ECSearchContext.LIZJ(int, java.lang.String, java.lang.String, X.0gZp, java.lang.String, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.search.common.bean.ECSearchParam):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:260:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0253  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(int r19, com.ss.android.ugc.aweme.search.common.bean.ECSearchParam r20, com.ss.android.ugc.aweme.search.model.SearchResultParam r21, com.ss.android.ugc.aweme.search.common.ECSearchResultFragment r22, com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse r23, com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam r24, long r25, java.lang.String r27, com.ss.android.ugc.aweme.search.ecommerce.api.srp.ECSearchBizScene r28) {
        /*
            Method dump skipped, instructions count: 1609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.tab.ECSearchContext.LIZLLL(int, com.ss.android.ugc.aweme.search.common.bean.ECSearchParam, com.ss.android.ugc.aweme.search.model.SearchResultParam, com.ss.android.ugc.aweme.search.common.ECSearchResultFragment, com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse, com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam, long, java.lang.String, com.ss.android.ugc.aweme.search.ecommerce.api.srp.ECSearchBizScene):void");
    }
}
