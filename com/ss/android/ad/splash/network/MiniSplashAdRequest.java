package com.ss.android.ad.splash.network;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MiniSplashAdRequest {
    public static String LIZ(String str, HashMap map) {
        StringBuilder sb = new StringBuilder(str);
        if (!map.isEmpty()) {
            sb.append("?");
            Set setEntrySet = map.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "params.entries");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(setEntrySet, "&", null, null, 0, null, (MiniSplashAdRequest$buildUrl$1) new Function1<Map.Entry<String, Object>, CharSequence>() { // from class: com.ss.android.ad.splash.network.MiniSplashAdRequest$buildUrl$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<String, Object> entry) {
                    Map.Entry<String, Object> it = entry;
                    Intrinsics.checkNotNullParameter(it, "it");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(it.getKey());
                    sb2.append('=');
                    sb2.append(it.getValue());
                    return StringBuilderCache.release(sb2);
                }
            }, 30, null));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "stringBuilder.toString()");
        return string;
    }
}
