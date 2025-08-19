package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("chat_room_strict_safe_mode")
/* loaded from: classes29.dex */
public final class ABTestMultiChatStrictMode {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(139));
        LIZ = lazy;
        LIZIZ = ((Boolean) lazy.getValue()).booleanValue();
    }
}
