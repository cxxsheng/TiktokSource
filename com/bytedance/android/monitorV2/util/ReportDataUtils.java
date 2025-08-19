package com.bytedance.android.monitorV2.util;

import X.C1563800qgh;
import X.C2337791GWg;
import android.text.TextUtils;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.RegexMatcher;
import com.bytedance.android.monitorV2.base.BaseNativeInfo;
import com.bytedance.android.monitorV2.entity.ContainerBase;
import com.bytedance.android.monitorV2.entity.ContainerInfo;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class ReportDataUtils {
    public static final ReportDataUtils INSTANCE = new ReportDataUtils();
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("jsb_bid", "regex_bid", "config_bid");
    public static final ArrayList<String> LIZIZ = CollectionsKt__CollectionsKt.arrayListOf("[?&]bd_hybrid_monitor_bid=([^&#]+)", "[?&]bdhm_bid=([^&#]+)");
    public static final ArrayList<String> LIZJ = CollectionsKt__CollectionsKt.arrayListOf("[?&]bdhm_pid=([^&#]+)");

    public final BidInfo.BidConfig determineBidConfig(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        BidInfo.BidConfig bidConfig = HybridMultiMonitor.getInstance().getHybridSettingManager().getBidInfo().get(bid);
        Intrinsics.checkNotNullExpressionValue(bidConfig, "getInstance().hybridSett…gManager.bidInfo.get(bid)");
        return bidConfig;
    }

    public final JSONObject eventToJsonObj(HybridEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof CommonEvent) {
            return commonEventToJsonObj((CommonEvent) event);
        }
        if (event instanceof CustomEvent) {
            return customEventToJsonObj((CustomEvent) event);
        }
        return new JSONObject();
    }

    public static String LIZ(HybridEvent hybridEvent) throws JSONException {
        Map<String, Object> map = hybridEvent.LJ;
        Iterator<String> it = LIZ.iterator();
        while (true) {
            Object obj = "";
            if (it.hasNext()) {
                String key = it.next();
                Object obj2 = ((LinkedHashMap) map).get(key);
                if ((obj2 instanceof String) && (!StringsKt__StringsKt.isBlank((CharSequence) obj2))) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    if (Intrinsics.areEqual("regex_bid", key)) {
                        Map<String, Object> extra = hybridEvent.getExtra();
                        Object obj3 = null;
                        if (extra != null) {
                            obj3 = extra.get("regex_source");
                        }
                        if ((obj3 instanceof String) && obj3 != null) {
                            obj = obj3;
                        }
                    } else {
                        obj = key;
                    }
                    hybridEvent.getNativeBase().addContext("bid_source", obj);
                    return (String) obj2;
                }
            } else {
                hybridEvent.getNativeBase().addContext("bid_source", "default_bid");
                return "";
            }
        }
    }

    public static void LIZLLL(HybridEvent event) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullExpressionValue(JsonUtils.safeOptStr(event.LJI, "pid"), "safeOptStr(event.jsBase, \"pid\")");
        if (!StringsKt__StringsKt.isBlank(r1)) {
            return;
        }
        if (event.LJI == null) {
            event.LJI = new JSONObject();
        }
        C2337791GWg c2337791GWg = new C2337791GWg(event);
        LinkedList linkedList = new LinkedList();
        linkedList.add(c2337791GWg.LIZIZ);
        linkedList.add(c2337791GWg.LIZJ);
        String strLIZIZ = LIZIZ(linkedList, LIZJ);
        if ((!StringsKt__StringsKt.isBlank(strLIZIZ)) && (jSONObject = event.LJI) != null) {
            jSONObject.put("pid", strLIZIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.bytedance.android.monitorV2.event.HybridEvent r4) throws org.json.JSONException {
        /*
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.1GWg r3 = new X.1GWg
            r3.<init>(r4)
            boolean r0 = X.C1563800qgh.LIZ
            if (r0 != 0) goto L56
            LJ(r4, r3)
        L11:
            org.json.JSONObject r0 = r4.LJI
            java.lang.String r2 = "pid"
            java.lang.String r1 = com.bytedance.android.monitorV2.util.JsonUtils.safeOptStr(r0, r2)
            java.lang.String r0 = "safeOptStr(event.jsBase, \"pid\")"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            r0 = r0 ^ 1
            if (r0 != 0) goto L55
            org.json.JSONObject r0 = r4.LJI
            if (r0 != 0) goto L31
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r4.LJI = r0
        L31:
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            java.lang.String r0 = r3.LIZIZ
            r1.add(r0)
            java.lang.String r0 = r3.LIZJ
            r1.add(r0)
            java.util.ArrayList<java.lang.String> r0 = com.bytedance.android.monitorV2.util.ReportDataUtils.LIZJ
            java.lang.String r1 = LIZIZ(r1, r0)
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            r0 = r0 ^ 1
            if (r0 == 0) goto L55
            org.json.JSONObject r0 = r4.LJI
            if (r0 == 0) goto L55
            r0.put(r2, r1)
        L55:
            return
        L56:
            boolean r0 = r4 instanceof com.bytedance.android.monitorV2.event.CustomEvent
            if (r0 == 0) goto L70
            r0 = r4
            com.bytedance.android.monitorV2.event.CustomEvent r0 = (com.bytedance.android.monitorV2.event.CustomEvent) r0
            com.bytedance.android.monitorV2.entity.CustomInfo r0 = r0.getCustomInfo()
            if (r0 == 0) goto L6e
            java.lang.String r0 = r0.getBid()
        L67:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L70
            goto L11
        L6e:
            r0 = 0
            goto L67
        L70:
            java.util.ArrayList<java.lang.String> r0 = com.bytedance.android.monitorV2.util.ReportDataUtils.LIZ
            java.util.Iterator r2 = r0.iterator()
        L76:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L11
            java.lang.Object r1 = r2.next()
            java.lang.String r0 = "regex_bid"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L8b
            LJ(r4, r3)
        L8b:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r4.LJ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r1 = r0.get(r1)
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L76
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            r0 = r0 ^ 1
            if (r0 == 0) goto L76
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitorV2.util.ReportDataUtils.LIZJ(com.bytedance.android.monitorV2.event.HybridEvent):void");
    }

    public final JSONObject commonEventToJsonObj(CommonEvent event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        JSONObject jSONObject = new JSONObject();
        String strDetermineBid = determineBid(event);
        BidInfo.BidConfig bidConfigDetermineBidConfig = determineBidConfig(strDetermineBid);
        JSONObject jSONObject2 = new JSONObject();
        Object obj = ((LinkedHashMap) event.LJ).get("config_bid");
        if (obj == null) {
            obj = "";
        }
        event.getNativeBase().addContext("bid_source", event.LJIIL);
        JsonUtils.safePut(jSONObject, "event_type", event.getEventType());
        JsonUtils.safePut(jSONObject, "full_link_id", event.LIZJ);
        JSONObject jsonObject = event.getNativeBase().toJsonObject();
        JsonUtils.safePut(jSONObject, "nativeBase", jsonObject);
        JsonUtils.safePut(jsonObject, "bid_info", jSONObject2);
        JsonUtils.safePut(jSONObject2, "bid", strDetermineBid);
        JsonUtils.safePut(jSONObject2, "setting_bid", bidConfigDetermineBidConfig.bid);
        JsonUtils.safePut(jSONObject2, "hit_sample", bidConfigDetermineBidConfig.hitSample);
        JsonUtils.safePut(jSONObject2, "setting_id", bidConfigDetermineBidConfig.settingId);
        JsonUtils.safePut(jSONObject2, "config_bid", obj);
        JSONObject jsonObject2 = null;
        if (event.getNativeInfo() != null) {
            BaseNativeInfo nativeInfo = event.getNativeInfo();
            if (nativeInfo != null) {
                jsonObject2 = nativeInfo.toJsonObject();
            }
            JsonUtils.safePut(jSONObject, "nativeInfo", jsonObject2);
        }
        JSONObject jSONObject3 = event.LJIIZILJ;
        if (jSONObject3 != null) {
            JsonUtils.safePut(jSONObject, "jsInfo", jSONObject3);
        }
        JSONObject jSONObject4 = event.LJI;
        if (jSONObject4 != null) {
            JsonUtils.safePut(jSONObject, "jsBase", jSONObject4);
        }
        ContainerBase containerBase = event.LJII;
        if (containerBase != null) {
            JsonUtils.safePut(jSONObject, "containerBase", containerBase.toJsonObject());
        }
        ContainerInfo containerInfo = event.LJIILLIIL;
        if (containerInfo != null) {
            JsonUtils.safePut(jSONObject, "containerInfo", containerInfo.toJsonObject());
        }
        Map<String, Object> extra = event.getExtra();
        if (extra != null) {
            JsonUtils.safePut(jSONObject, MiPushMessage.KEY_EXTRA, new JSONObject(extra));
        }
        return jSONObject;
    }

    public final String determineBid(Object event) {
        HybridEvent hybridEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        String bid = "";
        if (C1563800qgh.LIZJ && (event instanceof HybridEvent) && (hybridEvent = (HybridEvent) event) != null && hybridEvent.LJIIJ) {
            if (event instanceof CommonEvent) {
                return ((HybridEvent) event).LJIIJJI;
            }
            if (!(event instanceof CustomEvent)) {
                return "";
            }
            HybridEvent hybridEvent2 = (HybridEvent) event;
            if (!Intrinsics.areEqual(hybridEvent2.LJIIJJI, BidInfo.DEFAULT)) {
                bid = hybridEvent2.LJIIJJI;
            } else {
                CustomEvent customEvent = (CustomEvent) event;
                if (!TextUtils.isEmpty(customEvent.getCustomInfo().getBid())) {
                    bid = customEvent.getCustomInfo().getBid();
                }
            }
            Intrinsics.checkNotNullExpressionValue(bid, "{\n                if (ev…         }\n\n            }");
            return bid;
        }
        if (event instanceof CommonEvent) {
            return LIZ((HybridEvent) event);
        }
        if (!(event instanceof CustomEvent)) {
            return "";
        }
        CustomEvent customEvent2 = (CustomEvent) event;
        if (!TextUtils.isEmpty(customEvent2.getCustomInfo().getBid())) {
            String bid2 = customEvent2.getCustomInfo().getBid();
            Intrinsics.checkNotNullExpressionValue(bid2, "event.customInfo.bid");
            return bid2;
        }
        return LIZ((HybridEvent) event);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject customEventToJsonObj(com.bytedance.android.monitorV2.event.CustomEvent r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitorV2.util.ReportDataUtils.customEventToJsonObj(com.bytedance.android.monitorV2.event.CustomEvent):org.json.JSONObject");
    }

    public static void LJ(HybridEvent hybridEvent, C2337791GWg c2337791GWg) {
        Map<String, Object> map = hybridEvent.LJ;
        LinkedList linkedList = new LinkedList();
        linkedList.add(c2337791GWg.LIZIZ);
        linkedList.add(c2337791GWg.LIZJ);
        String strLIZIZ = LIZIZ(linkedList, LIZIZ);
        hybridEvent.LJFF("regex_source", "regex_param_bid");
        if (StringsKt__StringsKt.isBlank(strLIZIZ) && (!StringsKt__StringsKt.isBlank(c2337791GWg.LIZIZ))) {
            strLIZIZ = RegexMatcher.INSTANCE.matchBid(c2337791GWg.LIZIZ, HybridMultiMonitor.getInstance().getHybridSettingManager().getRexList(), true);
            hybridEvent.LJFF("regex_source", "regex_list_bid");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("regexMatcher: ");
        sb.append(strLIZIZ);
        MonitorLog.i("ReportDataUtils", StringBuilderCache.release(sb));
        map.put("regex_bid", strLIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.util.List r10, java.util.List r11) {
        /*
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            java.lang.String r6 = ""
            r7.element = r6
            java.util.Iterator r10 = r10.iterator()
        Ld:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Lb9
            java.lang.Object r5 = r10.next()
            java.lang.String r5 = (java.lang.String) r5
            java.util.Iterator r9 = r11.iterator()
        L1d:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Ld
            java.lang.Object r1 = r9.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)
            r2 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto L1d
            java.util.regex.Pattern r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r1)     // Catch: java.lang.Throwable -> L97
            java.util.regex.Matcher r1 = r0.matcher(r5)     // Catch: java.lang.Throwable -> L97
            boolean r0 = r1.find()     // Catch: java.lang.Throwable -> L97
            if (r0 == 0) goto L80
            java.lang.String r8 = r1.group(r2)     // Catch: java.lang.Throwable -> L97
            if (r8 == 0) goto L7d
            int r4 = r8.length()     // Catch: java.lang.Throwable -> L97
            int r4 = r4 - r2
            r3 = 0
            r2 = 0
        L4d:
            if (r3 > r4) goto L71
            if (r2 != 0) goto L53
            r0 = r3
            goto L54
        L53:
            r0 = r4
        L54:
            char r1 = r8.charAt(r0)     // Catch: java.lang.Throwable -> L97
            r0 = 32
            int r0 = kotlin.jvm.internal.Intrinsics.compare(r1, r0)     // Catch: java.lang.Throwable -> L97
            if (r0 > 0) goto L62
            r0 = 1
            goto L63
        L62:
            r0 = 0
        L63:
            if (r2 != 0) goto L6c
            if (r0 != 0) goto L69
            r2 = 1
            goto L4d
        L69:
            int r3 = r3 + 1
            goto L4d
        L6c:
            if (r0 == 0) goto L71
            int r4 = r4 + (-1)
            goto L4d
        L71:
            int r0 = r4 + 1
            java.lang.CharSequence r0 = r8.subSequence(r3, r0)     // Catch: java.lang.Throwable -> L97
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L97
            if (r0 != 0) goto L7e
        L7d:
            r0 = r6
        L7e:
            r7.element = r0     // Catch: java.lang.Throwable -> L97
        L80:
            T r0 = r7.element     // Catch: java.lang.Throwable -> L97
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch: java.lang.Throwable -> L97
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)     // Catch: java.lang.Throwable -> L97
            r0 = r0 ^ 1
            if (r0 == 0) goto L91
            T r0 = r7.element     // Catch: java.lang.Throwable -> L97
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L97
            return r0
        L91:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L97
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L97
            goto Laa
        L97:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.mon1.uti.rep19"
            java.lang.String r2 = "mat"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        Laa:
            java.lang.Throwable r2 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r2 == 0) goto L1d
            java.lang.String r1 = "ReportDataUtils"
            java.lang.String r0 = "match error"
            com.bytedance.android.monitorV2.logger.MonitorLog.e(r1, r0, r2)
            goto L1d
        Lb9:
            T r0 = r7.element
            java.lang.String r0 = (java.lang.String) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitorV2.util.ReportDataUtils.LIZIZ(java.util.List, java.util.List):java.lang.String");
    }
}
