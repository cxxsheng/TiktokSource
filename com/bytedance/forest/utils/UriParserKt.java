package com.bytedance.forest.utils;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class UriParserKt {
    public static final String LIZIZ(String str) {
        Integer numValueOf = Integer.valueOf(StringsKt__StringsKt.indexOf$default((CharSequence) str, "?", 0, false, 6, (Object) null));
        if (numValueOf.intValue() == -1) {
            return str;
        }
        String strSubstring = str.substring(0, numValueOf.intValue());
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final Map<String, String> LIZ(Uri uri) {
        String[] strArr = {"x-use-ppe", "x-use-boe", "x-tt-env"};
        ArrayList arrayList = new ArrayList(3);
        int i = 0;
        do {
            String str = strArr[i];
            arrayList.add(TuplesKt.to(str, safeGetQueryParameter(uri, str)));
            i++;
        } while (i < 3);
        Map map = MapsKt__MapsKt.toMap(arrayList);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (!TextUtils.isEmpty((CharSequence) entry.getValue())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public static final String safeGetQueryParameter(Uri uri, String str) {
        try {
            return uri.getQueryParameter(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.for2.ut.UriParserKt", "safgqpar1", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
