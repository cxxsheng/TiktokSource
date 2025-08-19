package com.ss.android.ugc.aweme.article;

import android.app.Activity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class ArticleDetailParamsKt {
    public static final Lazy<ArticleDetailParams> LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        return LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(activity, 183));
    }

    public static final List<Object> LIZJ(JSONArray jSONArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objLIZLLL = jSONArray.get(i);
            if (objLIZLLL instanceof JSONArray) {
                objLIZLLL = LIZJ((JSONArray) objLIZLLL);
            } else if (objLIZLLL instanceof JSONObject) {
                objLIZLLL = LIZLLL((JSONObject) objLIZLLL);
            }
            Intrinsics.checkNotNull(objLIZLLL);
            arrayList.add(objLIZLLL);
        }
        return arrayList;
    }

    public static final Map<String, Object> LIZLLL(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objLIZLLL = jSONObject.get(next);
            if (objLIZLLL instanceof JSONArray) {
                objLIZLLL = LIZJ((JSONArray) objLIZLLL);
            } else if (objLIZLLL instanceof JSONObject) {
                objLIZLLL = LIZLLL((JSONObject) objLIZLLL);
            }
            map.put(next, objLIZLLL);
        }
        return map;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x001a, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.article.ArticleDetailParams LIZIZ(android.net.Uri r10) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            X.0drK r2 = new X.0drK
            r2.<init>()
            java.util.Set r1 = r10.getQueryParameterNames()
            java.lang.String r0 = "getQueryParameterNames(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Iterator r9 = r1.iterator()
        L17:
            java.lang.String r8 = ""
            r1 = r8
        L1a:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Laf
            java.lang.Object r4 = r9.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r3 = r10.getQueryParameter(r4)
            if (r4 == 0) goto L1a
            int r0 = r4.hashCode()
            switch(r0) {
                case -2012801195: goto L72;
                case -818786127: goto L64;
                case 80559620: goto L56;
                case 222921574: goto L4b;
                case 1364878333: goto L40;
                case 2116204999: goto L34;
                default: goto L33;
            }
        L33:
            goto L1a
        L34:
            java.lang.String r0 = "item_id"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L1a
            if (r3 == 0) goto L17
            r1 = r3
            goto L1a
        L40:
            java.lang.String r0 = "search_params"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L1a
            r2.LJ = r3
            goto L1a
        L4b:
            java.lang.String r0 = "highlight_comment_id"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L1a
            r2.LIZJ = r3
            goto L1a
        L56:
            java.lang.String r0 = "from_page"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L1a
            if (r3 != 0) goto L61
            r3 = r8
        L61:
            r2.LIZIZ = r3
            goto L1a
        L64:
            java.lang.String r0 = "enter_from"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L1a
            if (r3 != 0) goto L6f
            r3 = r8
        L6f:
            r2.LIZ = r3
            goto L1a
        L72:
            java.lang.String r0 = "log_extra"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L1a
            r7 = 0
            if (r3 == 0) goto L1a
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L8a
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L8a
            java.util.Map r3 = LIZLLL(r0)     // Catch: java.lang.Throwable -> L8a
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L8a
            goto L9d
        L8a:
            r6 = move-exception
            java.lang.String r5 = "java/lang/Throwable"
            java.lang.String r4 = "1"
            java.lang.String r3 = "c.s.a.u.aw.art1.ArticleDetailParamsKt"
            java.lang.String r0 = "gtrap"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r3, r0, r5, r4)
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r6)
            kotlin.Result.m1866constructorimpl(r3)
        L9d:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r3)
            if (r0 != 0) goto La4
            r7 = r3
        La4:
            java.util.Map r7 = (java.util.Map) r7
            if (r7 == 0) goto L1a
            java.util.Map<java.lang.String, java.lang.Object> r0 = r2.LIZLLL
            r0.putAll(r7)
            goto L1a
        Laf:
            com.ss.android.ugc.aweme.article.ArticleDetailParams r0 = r2.LIZ(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.article.ArticleDetailParamsKt.LIZIZ(android.net.Uri):com.ss.android.ugc.aweme.article.ArticleDetailParams");
    }
}
