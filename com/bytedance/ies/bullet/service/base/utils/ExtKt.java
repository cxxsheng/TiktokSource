package com.bytedance.ies.bullet.service.base.utils;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ExtKt {
    public static final String removeQuery(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        String string = uri.buildUpon().clearQuery().toString();
        Intrinsics.checkNotNullExpressionValue(string, "this.buildUpon().clearQuery().toString()");
        return string;
    }

    public static final Long safeToLong(String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        Long lValueOf = null;
        if (z) {
            return null;
        }
        try {
            lValueOf = Long.valueOf(Long.parseLong(str));
            return lValueOf;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.ba.ut.ExtKt", "saftlon", "java/lang/Throwable", ProfileManager.VERSION);
            return lValueOf;
        }
    }

    public static final String safeGetQueryParameter(Uri uri, String key) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return uri.getQueryParameter(key);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.ba.ut.ExtKt", "safgqpar1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static final String getCDN(Uri uri, String bid) {
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(bid, "bid");
        if (!Intrinsics.areEqual(uri.getScheme(), "http") && !Intrinsics.areEqual(uri.getScheme(), "https")) {
            String strSafeGetQueryParameter = safeGetQueryParameter(uri, "a_surl");
            if (strSafeGetQueryParameter == null) {
                String strSafeGetQueryParameter2 = safeGetQueryParameter(uri, "surl");
                if (strSafeGetQueryParameter2 == null) {
                    return safeGetQueryParameter(uri, "url");
                }
                return strSafeGetQueryParameter2;
            }
            return strSafeGetQueryParameter;
        }
        return uri.toString();
    }

    public static final JSONObject merge(JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        if (jSONObject2 != null) {
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "other.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!jSONObject.has(next) || z) {
                    jSONObject.put(next, jSONObject2.get(next));
                }
            }
        }
        return jSONObject;
    }
}
