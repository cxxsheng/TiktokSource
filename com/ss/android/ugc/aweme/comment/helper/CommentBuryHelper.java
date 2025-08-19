package com.ss.android.ugc.aweme.comment.helper;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class CommentBuryHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS317S0000000_19.get$arr$(413));

    public static boolean LIZ(String str) {
        if (str == null) {
            return true;
        }
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is_toast_shown");
        sb.append(str);
        return ((Keva) value).getBoolean(StringBuilderCache.release(sb), false);
    }

    public static void LIZIZ(String str) {
        if (str == null) {
            return;
        }
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is_toast_shown");
        sb.append(str);
        ((Keva) value).storeBoolean(StringBuilderCache.release(sb), true);
    }
}
