package com.ss.android.ugc.aweme.marketing.impl.extension;

import android.content.Intent;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class Extensions {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(242));

    public static int LIZIZ(Intent intent) {
        if (intent == null) {
            return 0;
        }
        return intent.getIntExtra("appWidgetId", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LIZJ(java.lang.String r4) {
        /*
            if (r4 == 0) goto La
            int r0 = r4.length()     // Catch: java.lang.Exception -> L13
            if (r0 == 0) goto La
            r0 = 0
            goto Lb
        La:
            r0 = 1
        Lb:
            if (r0 != 0) goto L1f
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L13
            r0.<init>(r4)     // Catch: java.lang.Exception -> L13
            return r0
        L13:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.mar.im.ext1.Extensions"
            java.lang.String r2 = "tjsonobornu"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L1f:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.marketing.impl.extension.Extensions.LIZJ(java.lang.String):org.json.JSONObject");
    }

    public static String LIZ(String schema, boolean z) {
        String strRelease;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Uri uri = Uri.parse(schema);
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        String queryParameter = uri.getQueryParameter("enter_from");
        if (queryParameter == null) {
            if (z) {
                queryParameter = "ecom_shopping_icon";
                StringBuilder sb = StringBuilderCache.get();
                sb.append(queryParameter);
                sb.append(".outside_widget_11");
                strRelease = StringBuilderCache.release(sb);
            } else {
                queryParameter = "ug_ecom_widget";
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(queryParameter);
                sb2.append(".outside_widget_22");
                strRelease = StringBuilderCache.release(sb2);
            }
        } else if (z) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(queryParameter);
            sb3.append(".outside_widget_11");
            strRelease = StringBuilderCache.release(sb3);
        } else {
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append(queryParameter);
            sb22.append(".outside_widget_22");
            strRelease = StringBuilderCache.release(sb22);
        }
        builderClearQuery.appendQueryParameter("enter_from", strRelease);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            if (!Intrinsics.areEqual(str, "enter_from")) {
                builderClearQuery.appendQueryParameter(str, uri.getQueryParameter(str));
            }
        }
        builderClearQuery.appendQueryParameter("force_reuse_request", ProfileManager.VERSION);
        String string = builderClearQuery.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
