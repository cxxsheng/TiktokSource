package com.bytedance.ies.hunter.utils;

import X.C1523540pdl;
import X.C1561920qdf;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.ies.hunter.model.HunterConfigCollection;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class HunterUtilsKt {
    public static final Pair<String, String> LIZIZ(Uri uri) {
        if (uri == null) {
            return null;
        }
        String queryParameter = uri.getQueryParameter("channel");
        String queryParameter2 = uri.getQueryParameter("bundle");
        LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
        if (loaderUtils.isNotNullOrEmpty(queryParameter) && loaderUtils.isNotNullOrEmpty(queryParameter2)) {
            Intrinsics.checkNotNull(queryParameter);
            Intrinsics.checkNotNull(queryParameter2);
            return TuplesKt.to(queryParameter, queryParameter2);
        }
        String queryParameter3 = uri.getQueryParameter("surl");
        if (queryParameter3 == null) {
            queryParameter3 = uri.getQueryParameter("url");
        }
        return C1523540pdl.LIZ(queryParameter3);
    }

    public static final Set<HunterConfigCollection> LIZJ(Uri uri) {
        boolean z;
        Pair<String, String> pairLIZIZ = LIZIZ(uri);
        if (pairLIZIZ == null) {
            pairLIZIZ = TuplesKt.to("", "");
        }
        String first = pairLIZIZ.getFirst();
        String second = pairLIZIZ.getSecond();
        if (first.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || second.length() == 0) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(first);
        sb.append('/');
        sb.append(second);
        String strRelease = StringBuilderCache.release(sb);
        Map<String, Set<HunterConfigCollection>> map = C1561920qdf.LJI.LIZ;
        if (map == null) {
            return null;
        }
        return map.get(strRelease);
    }

    public static final Uri LIZ(Uri uri, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "queryParameterNames");
        for (String str : queryParameterNames) {
            if (!params.keySet().contains(str)) {
                builderBuildUpon.appendQueryParameter(str, uri.getQueryParameter(str));
            }
        }
        for (Map.Entry<String, String> entry : params.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "with(buildUpon()) {\n    …  }\n        build()\n    }");
        return uriBuild;
    }

    public static final Uri.Builder LJ(Uri.Builder builder, String str) {
        List listSplit$default;
        List mutableList;
        Intrinsics.checkNotNullParameter(builder, "<this>");
        String query = builder.build().getQuery();
        if (query != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) query, new String[]{"&"}, false, 0, 6, (Object) null)) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listSplit$default)) != null) {
            Iterator it = mutableList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('=');
                if (StringsKt__StringsJVMKt.startsWith$default(str2, StringBuilderCache.release(sb), false, 2, null)) {
                    it.remove();
                }
            }
            builder.encodedQuery(CollectionsKt___CollectionsKt.joinToString$default(mutableList, "&", null, null, 0, null, null, 62, null));
        }
        return builder;
    }

    public static final Uri LJFF(Uri uri, String newHost) {
        String strRelease;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(newHost, "newHost");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(newHost);
        if (uri.getPort() != -1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(':');
            sb2.append(uri.getPort());
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        Uri uriBuild = uri.buildUpon().authority(StringBuilderCache.release(sb)).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "buildUpon().authority(authority).build()");
        return uriBuild;
    }

    public static void LIZLLL(Object obj, String str, Function3 putFunction) {
        Intrinsics.checkNotNullParameter(putFunction, "putFunction");
        if (str.length() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "initData.keys()");
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    putFunction.invoke(obj, key, jSONObject.opt(key));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.hu.ut.HunterUtilsKt", "mergeInitialDataToTemplate", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public static final Uri.Builder addQueryParameter(Uri.Builder builder, String str, String str2) {
        String query;
        List listSplit$default;
        List mutableList;
        Intrinsics.checkNotNullParameter(builder, "<this>");
        if (str != null && (query = builder.build().getQuery()) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) query, new String[]{"&"}, false, 0, 6, (Object) null)) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listSplit$default)) != null) {
            Iterator it = mutableList.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('=');
                if (StringsKt__StringsJVMKt.startsWith$default(str3, StringBuilderCache.release(sb), false, 2, null)) {
                    it.remove();
                }
            }
            if (str2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append('=');
                sb2.append(str2);
                mutableList.add(StringBuilderCache.release(sb2));
            }
            builder.encodedQuery(CollectionsKt___CollectionsKt.joinToString$default(mutableList, "&", null, null, 0, null, null, 62, null));
        }
        return builder;
    }
}
