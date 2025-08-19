package com.bytedance.forest.utils;

import android.content.Context;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.pollyfill.ForestNetAPI;
import com.bytedance.geckox.GkFSUtils;
import com.bytedance.gkfs.GeckoFileSystem;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class OfflineUtil {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"no-store", "no-cache", "max-age=0", "max-age=0", "must-revalidate", "proxy-revalidate"});
    public static final Gson LIZIZ = new Gson();
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    public static void LIZ(Context context) {
        LIZJ.set(true);
        if (GkFSUtils.LIZJ()) {
            GeckoFileSystem.LIZIZ(context);
        }
        LogUtils.INSTANCE.getClass();
        LogUtils.LJFF("GkFS", "gkfs clean start", false, null, "", null);
        GkFSUtils.LIZ(AFLambdaS329S0000000_31.get$arr$(111));
    }

    public static long LJFF(ForestNetAPI.HttpResponse httpResponse) {
        Long lValueOf;
        String str;
        if (httpResponse != null) {
            Map<String, String> map = httpResponse.LIZJ;
            if ((map != null && (str = map.get("forest-append-on-request")) != null && (lValueOf = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) || (lValueOf = Long.valueOf(httpResponse.LJ)) != null) {
                return lValueOf.longValue();
            }
            return 0L;
        }
        return 0L;
    }

    public static Map LJI(Map map) {
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (!StringsKt__StringsJVMKt.startsWith$default((String) entry.getKey(), "forest-append-", false, 2, null)) {
                map2.put(entry.getKey(), entry.getValue());
            }
        }
        return map2;
    }

    public static Long LIZLLL(ForestNetAPI.HttpResponse httpResponse) {
        Map<String, String> map;
        Object objCreateFailure;
        String strSubstringAfter$default;
        String strSubstringBefore$default;
        Integer intOrNull;
        int iIntValue;
        Integer intOrNull2;
        Object obj = null;
        if (httpResponse == null || (map = httpResponse.LIZJ) == null) {
            return null;
        }
        long jLJFF = LJFF(httpResponse);
        String str = map.get("cache-control");
        if (str != null && (strSubstringAfter$default = StringsKt__StringsKt.substringAfter$default(str, "max-age=", (String) null, 2, (Object) null)) != null && (strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(strSubstringAfter$default, ',', (String) null, 2, (Object) null)) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strSubstringBefore$default)) != null) {
            int iIntValue2 = intOrNull.intValue();
            String str2 = map.get("age");
            if (str2 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
                iIntValue = intOrNull2.intValue();
            } else {
                iIntValue = 0;
            }
            return Long.valueOf(jLJFF + ((iIntValue2 - iIntValue) * 1000));
        }
        String str3 = map.get("expires");
        if (str3 == null) {
            return null;
        }
        try {
            Date date = new SimpleDateFormat("EEE, dd MMM yyyy hh:mm:ss z", Locale.ENGLISH).parse(str3);
            Intrinsics.checkExpressionValueIsNotNull(date, "SimpleDateFormat(\n      …              ).parse(it)");
            objCreateFailure = Long.valueOf(date.getTime());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.for2.ut.OfflineUtil", "gexp1ti", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Long) obj;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static String LJ(String str) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case 3401:
                if (str.equals("js")) {
                    return "application/x-javascript";
                }
                break;
            case 98819:
                if (str.equals("css")) {
                    return "text/css";
                }
                break;
            case 102340:
                if (str.equals("gif")) {
                    return "image/gif";
                }
                break;
            case 104085:
                if (str.equals("ico")) {
                    return "image/x-icon";
                }
                break;
            case 105441:
                if (str.equals("jpg")) {
                    return "image/jpeg";
                }
                break;
            case 111145:
                if (str.equals("png")) {
                    return "image/png";
                }
                break;
            case 114276:
                if (str.equals("svg")) {
                    return "image/svg+xml";
                }
                break;
            case 115174:
                if (str.equals("ttf")) {
                    return "font/ttf";
                }
                break;
            case 3213227:
                if (str.equals("html")) {
                    return "text/html";
                }
                break;
            case 3268712:
                if (str.equals("jpeg")) {
                    return "image/jpeg";
                }
                break;
            case 3271912:
                if (str.equals("json")) {
                    return "application/json";
                }
                break;
            case 3645340:
                if (str.equals(LiveAudienceAvatarConfig.V2)) {
                    return "image/webp";
                }
                break;
            case 3655064:
                if (str.equals("woff")) {
                    return "font/woff";
                }
                break;
            case 113307034:
                if (str.equals("woff2")) {
                    return "font/woff2";
                }
                break;
        }
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.String r3, boolean r4) {
        /*
            if (r4 == 0) goto L1d
            r1 = 46
            java.lang.String r0 = ""
            java.lang.String r2 = kotlin.text.StringsKt.substringAfterLast(r3, r1, r0)
            java.util.Locale r1 = java.util.Locale.ENGLISH
            java.lang.String r0 = "Locale.ENGLISH"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            if (r2 == 0) goto L3e
            java.lang.String r1 = r2.toLowerCase(r1)
            java.lang.String r0 = "(this as java.lang.String).toLowerCase(locale)"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
        L1c:
            return r1
        L1d:
            java.lang.String r1 = android.webkit.MimeTypeMap.getFileExtensionFromUrl(r3)     // Catch: java.lang.Throwable -> L2c
            if (r1 == 0) goto L2a
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto L2a
            goto L39
        L2a:
            r0 = 1
            goto L3a
        L2c:
            r4 = move-exception
            java.lang.String r3 = "c.b.for2.ut.OfflineUtil"
            java.lang.String r2 = "extractExtension"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            goto L3c
        L39:
            r0 = 0
        L3a:
            if (r0 == 0) goto L1c
        L3c:
            r1 = 0
            return r1
        L3e:
            kotlin.TypeCastException r1 = new kotlin.TypeCastException
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.String"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.forest.utils.OfflineUtil.LIZIZ(java.lang.String, boolean):java.lang.String");
    }

    public static WebResourceResponse LIZJ(String str, String str2, InputStream inputStream, String str3, Map map) {
        String strJoinToString$default;
        Set setEntrySet;
        if (Intrinsics.areEqual(str, "unknown")) {
            LogUtils logUtils = LogUtils.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str3);
            sb.append(", cannot resolve mimetype, ");
            sb.append(str3);
            sb.append(", headers: ");
            if (map != null && (setEntrySet = map.entrySet()) != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(setEntrySet, null, null, null, 0, null, AFLambdaS377S0000000_19.get$arr$(100), 31, null);
            } else {
                strJoinToString$default = null;
            }
            sb.append(strJoinToString$default);
            String strRelease = StringBuilderCache.release(sb);
            logUtils.getClass();
            LogUtils.LIZJ("header", strRelease, null, true, null, "", null);
            return null;
        }
        if (inputStream != null) {
            try {
                HashMap map2 = new HashMap();
                if (map != null) {
                    map2.putAll(map);
                }
                if (map2.get("Access-Control-Allow-Origin") == null && map2.get("access-control-allow-origin") == null) {
                    map2.put("access-control-allow-origin", "*");
                }
                if (Intrinsics.areEqual("font/ttf", str)) {
                    return new WebResourceResponse(str, str2, CameraPositionSearchWaitTime.DEFAULT, "OK", map2, inputStream);
                }
                WebResourceResponse webResourceResponse = new WebResourceResponse(str, str2, inputStream);
                webResourceResponse.setResponseHeaders(map2);
                return webResourceResponse;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.for2.ut.OfflineUtil", "generateWebResourceResponse", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return null;
    }
}
