package com.ss.android.ugc.aweme.commercialize.track;

import X.C1570240qr5;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AutoTrackerHostTrackServiceKt {
    public static final boolean isNotEmptyStr(Object obj) {
        boolean z = false;
        if (obj == null || !(obj instanceof String)) {
            return false;
        }
        if (((CharSequence) obj).length() == 0) {
            z = true;
        }
        return !z;
    }

    public static final String LIZ(String key, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map.get(key);
        if (isNotEmptyStr(obj)) {
            return String.valueOf(obj);
        }
        if (obj instanceof Long) {
            return String.valueOf(((Number) obj).longValue());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append(" is null");
        C1570240qr5.LIZJ("AutoTrackerHostTrackService", StringBuilderCache.release(sb));
        return "";
    }
}
