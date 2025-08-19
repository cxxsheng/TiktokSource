package com.ss.android.ugc.campaign.coin.util;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class DailyFrequencyUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(287));

    public static int LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = new SimpleDateFormat("yyyyMMdd", Locale.CHINA).format(Calendar.getInstance().getTime());
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Intrinsics.checkNotNull(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(key);
        return ((Keva) value).getInt(StringBuilderCache.release(sb), 0);
    }

    public static void LIZIZ(int i, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = new SimpleDateFormat("yyyyMMdd", Locale.CHINA).format(Calendar.getInstance().getTime());
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Intrinsics.checkNotNull(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(key);
        ((Keva) value).storeInt(StringBuilderCache.release(sb), i);
    }
}
