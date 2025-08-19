package com.ss.android.ugc.aweme.feed.experiment;

import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;

@ABKey("open_push_feed_request_exp")
/* loaded from: classes21.dex */
public final class OpenPushFeedRequestExp {
    public static boolean LIZIZ;
    public static boolean LIZLLL;
    public static Map<String, String> LIZ = new LinkedHashMap();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(867));

    public static boolean LIZIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static void LIZ(HttpUrl.Builder urlBuilder) {
        Intrinsics.checkNotNullParameter(urlBuilder, "urlBuilder");
        if (LIZLLL) {
            return;
        }
        LIZLLL = true;
        Map<String, String> map = LIZ;
        LIZ = null;
        if (map != null) {
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                urlBuilder.setQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    public static boolean LIZJ(Intent activityIntent) {
        Intrinsics.checkNotNullParameter(activityIntent, "activityIntent");
        String stringExtra = activityIntent.getStringExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB");
        if (stringExtra != null && stringExtra.length() != 0 && !Intrinsics.areEqual(stringExtra, "HOME") && !Intrinsics.areEqual(stringExtra, "RECOMMEND")) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(String str, String str2) {
        Map<String, String> map;
        if (!TextUtils.isEmpty(str2) && (map = LIZ) != null) {
            Intrinsics.checkNotNull(str2);
            map.put(str, str2);
        }
    }
}
