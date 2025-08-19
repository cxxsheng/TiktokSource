package com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class EmojiGifReplyCommentStrategy {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(222));
        LIZ = lazy;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(224));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(223));
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((Keva) value).getInt("count_no_continuous_click", 0);
        Object value2 = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((Keva) value2).getInt("count_no_continuous_show", 0);
    }
}
