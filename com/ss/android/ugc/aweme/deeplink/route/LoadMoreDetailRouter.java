package com.ss.android.ugc.aweme.deeplink.route;

import X.C1279510jIA;
import android.content.Context;
import android.net.Uri;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class LoadMoreDetailRouter extends BaseDeeplinkRouter {
    public static final C1279510jIA Companion = new Object() { // from class: X.0jIA
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("LoadMoreDetailRouter", "com.ss.android.ugc.aweme.detail.ui.DetailActivity"));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "LoadMoreDetailRouter";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        return new DeeplinkHandlerV2() { // from class: X.0jI9
            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final boolean checkSafety(Uri uri, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final String selectTag(Context context, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "LoadMoreDetailRouter";
            }

            /* JADX WARN: Removed duplicated region for block: B:31:0x00c7  */
            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.os.Bundle buildExtra(android.content.Context r9, java.util.Map<java.lang.String, ? extends java.lang.Object> r10, java.lang.String r11, com.ss.android.ugc.aweme.deeplink.IntentWriteProxy r12) {
                /*
                    r8 = this;
                    java.lang.String r2 = "enter_from"
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    java.lang.String r0 = "tag"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                    java.lang.String r0 = "intentWriteProxy"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    java.util.HashMap r6 = new java.util.HashMap
                    r6.<init>()
                    java.lang.String r3 = "item_list"
                    java.lang.String r0 = com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt.LIZ(r10, r3)
                    boolean r0 = X.C1146530fpg.LIZIZ(r0)
                    if (r0 != 0) goto L3e
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r0 = 91
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt.LIZ(r10, r3)
                    r1.append(r0)
                    r0 = 93
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r6.put(r3, r0)
                L3e:
                    java.lang.String r1 = "url"
                    java.lang.String r0 = com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt.LIZ(r10, r1)
                    java.lang.String r7 = ""
                    if (r0 != 0) goto L49
                    r0 = r7
                L49:
                    r6.put(r1, r0)
                    java.lang.String r1 = "offset"
                    java.lang.String r0 = com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt.LIZ(r10, r1)
                    if (r0 != 0) goto L55
                    r0 = r7
                L55:
                    r6.put(r1, r0)
                    android.os.Bundle r5 = new android.os.Bundle
                    r5.<init>()
                    java.lang.String r0 = "item_id"
                    java.lang.String r1 = com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt.LIZ(r10, r0)
                    java.lang.String r0 = "id"
                    r5.putString(r0, r1)
                    java.lang.String r3 = "refer"
                    java.lang.String r0 = com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt.LIZ(r10, r3)
                    java.lang.String r1 = "from_olympic"
                    if (r0 != 0) goto L73
                    r0 = r1
                L73:
                    r5.putString(r3, r0)
                    java.lang.String r0 = "video_from"
                    r5.putString(r0, r1)
                    java.lang.String r4 = "need_scroll"
                    java.lang.Object r1 = r10.get(r4)
                    if (r1 == 0) goto Lc7
                    kotlin.jvm.internal.BooleanCompanionObject r0 = kotlin.jvm.internal.BooleanCompanionObject.INSTANCE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Lb4
                    java.lang.Boolean r1 = (java.lang.Boolean) r1
                L8d:
                    if (r1 == 0) goto Lb2
                    boolean r0 = r1.booleanValue()
                L93:
                    r5.putBoolean(r4, r0)
                    java.lang.String r1 = "bottom_bar_lynx_url"
                    java.lang.String r0 = com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt.LIZ(r10, r1)
                    if (r0 == 0) goto L9f
                    r7 = r0
                L9f:
                    r5.putString(r1, r7)
                    java.lang.String r0 = "feed_param_log_extra"
                    java.lang.String r1 = com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt.LIZ(r10, r0)
                    r5.putString(r0, r1)
                    boolean r0 = android.text.TextUtils.isEmpty(r1)
                    if (r0 != 0) goto Leb
                    goto Lc9
                Lb2:
                    r0 = 1
                    goto L93
                Lb4:
                    kotlin.jvm.internal.StringCompanionObject r0 = kotlin.jvm.internal.StringCompanionObject.INSTANCE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Lc7
                    java.lang.String r1 = (java.lang.String) r1
                    boolean r0 = java.lang.Boolean.parseBoolean(r1)
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                    goto L8d
                Lc7:
                    r1 = 0
                    goto L8d
                Lc9:
                    org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> Ldf
                    r0.<init>(r1)     // Catch: java.lang.Exception -> Ldf
                    java.lang.String r1 = r0.optString(r2)     // Catch: java.lang.Exception -> Ldf
                    boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> Ldf
                    if (r0 != 0) goto Leb
                    r5.putString(r2, r1)     // Catch: java.lang.Exception -> Ldf
                    r5.putString(r3, r1)     // Catch: java.lang.Exception -> Ldf
                    goto Leb
                Ldf:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.dee.rou.loa30"
                    java.lang.String r0 = "buex"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                Leb:
                    java.lang.String r0 = "feed_param_extra"
                    r5.putSerializable(r0, r6)
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1279500jI9.buildExtra(android.content.Context, java.util.Map, java.lang.String, com.ss.android.ugc.aweme.deeplink.IntentWriteProxy):android.os.Bundle");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, Object> parseParamsFromUri(Uri uri) {
        if (uri == null) {
            return super.parseParamsFromUri(uri);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        safelyPutValue(linkedHashMap, "item_id", uri.getQueryParameter("item_id"));
        safelyPutValue(linkedHashMap, "item_list", uri.getQueryParameter("item_list"));
        safelyPutValue(linkedHashMap, "url", uri.getQueryParameter("url"));
        safelyPutValue(linkedHashMap, "offset", uri.getQueryParameter("offset"));
        safelyPutValue(linkedHashMap, "feed_param_log_extra", uri.getQueryParameter("feed_param_log_extra"));
        return linkedHashMap;
    }
}
