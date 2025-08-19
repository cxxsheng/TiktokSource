package com.bytedance.android.replay.util;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes3.dex */
public final class StackUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(int i) {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "Throwable().stackTrace");
        return CollectionsKt___CollectionsKt.joinToString$default(ArraysKt___ArraysKt.take(stackTrace, i), "\n", null, null, 0, null, AFLambdaS363S0000000_10.get$arr$(12), 30, null);
    }

    public static String LIZ(int i, String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(ArraysKt___ArraysKt.joinToString$default(args, "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, AFLambdaS363S0000000_10.get$arr$(11), 30, (Object) null), Constants.ACCEPT_TIME_SEPARATOR_SP, "", false, 4, (Object) null);
        String strLIZIZ = LIZIZ(15);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(jCurrentTimeMillis);
        sb.append(',');
        sb.append(i);
        sb.append(',');
        sb.append(strReplace$default);
        sb.append(',');
        sb.append(strLIZIZ);
        return StringBuilderCache.release(sb);
    }
}
