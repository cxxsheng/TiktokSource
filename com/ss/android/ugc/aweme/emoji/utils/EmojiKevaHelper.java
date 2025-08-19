package com.ss.android.ugc.aweme.emoji.utils;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EmojiKevaHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(85));

    public static Keva LIZIZ() {
        return (Keva) LIZ.getValue();
    }

    public static String LIZ() {
        String string = LIZIZ().getString("last_landing_emoji_type_key", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
