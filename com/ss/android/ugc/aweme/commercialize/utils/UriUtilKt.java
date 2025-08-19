package com.ss.android.ugc.aweme.commercialize.utils;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class UriUtilKt {
    public static final boolean LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "ec_goods_detail", false, 2, (Object) null);
    }

    public static final Uri LIZLLL(Uri uri, String queryParameterName) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(queryParameterName, "queryParameterName");
        if (!uri.isHierarchical()) {
            return uri;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNullExpressionValue(builderClearQuery, "clearQuery(...)");
        for (String str : uri.getQueryParameterNames()) {
            if (!Intrinsics.areEqual(str, queryParameterName)) {
                Iterator<String> it = uri.getQueryParameters(str).iterator();
                while (it.hasNext()) {
                    builderClearQuery.appendQueryParameter(str, it.next());
                }
            }
        }
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public static final Uri LIZ(Uri uri, String key, String str) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (TextUtils.isEmpty(str)) {
            return uri;
        }
        if (uri.getQueryParameterNames().contains(key)) {
            return LJ(uri, key, str);
        }
        return uri.buildUpon().appendQueryParameter(key, str).build();
    }

    public static final Uri appendQueryParameterIfNotExistKey(Uri uri, String key, String str) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (TextUtils.isEmpty(str) || uri.getQueryParameterNames().contains(key)) {
            return uri;
        }
        Uri uriBuild = uri.buildUpon().appendQueryParameter(key, str).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public static final Uri LJ(Uri uri, String str, String str2) {
        if (!TextUtils.isEmpty(str) && uri != null && !TextUtils.isEmpty(uri.toString())) {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.clearQuery();
            for (String str3 : uri.getQueryParameterNames()) {
                if (!TextUtils.equals(str3, str)) {
                    Iterator<String> it = uri.getQueryParameters(str3).iterator();
                    while (it.hasNext()) {
                        builderBuildUpon.appendQueryParameter(str3, it.next());
                    }
                } else {
                    builderBuildUpon.appendQueryParameter(str3, str2);
                }
            }
            return builderBuildUpon.build();
        }
        return uri;
    }

    public static final Uri LIZIZ(Uri uri, String key, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (TextUtils.isEmpty(str)) {
            return uri;
        }
        if (uri.getQueryParameterNames().contains(key)) {
            List<String> queryParameters = uri.getQueryParameters(key);
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObject2 = new JSONObject();
                Intrinsics.checkNotNull(queryParameters);
                Iterator<T> it = queryParameters.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObject3 = new JSONObject((String) it.next());
                    Iterator<String> itKeys = jSONObject3.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject2.put(next, jSONObject3.get(next));
                    }
                }
                Iterator<String> itKeys2 = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    jSONObject2.put(next2, jSONObject.get(next2));
                }
                return LJ(uri, key, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.uri3", "apqpar1ifexi1k", "java/lang/Exception", ProfileManager.VERSION);
                return uri;
            }
        }
        return uri.buildUpon().appendQueryParameter(key, str).build();
    }
}
