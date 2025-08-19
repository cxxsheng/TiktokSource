package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ChatThemeKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(227));

    public static void LIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        ((Keva) LIZ.getValue()).storeString(key, value);
    }
}
