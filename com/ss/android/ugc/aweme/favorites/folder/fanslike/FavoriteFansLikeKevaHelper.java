package com.ss.android.ugc.aweme.favorites.folder.fanslike;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FavoriteFansLikeKevaHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(243));

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }

    public static void LIZIZ() {
        LIZ().storeLong(LIZJ("close_or_create_fail_num"), LIZ().getLong(LIZJ("close_or_create_fail_num"), 0L) + 1);
        LIZ().storeLong(LIZJ("close_or_create_fail_timestamp"), System.currentTimeMillis());
    }

    public static String LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(AccountProxyService.userService().getCurUserId());
        return StringBuilderCache.release(sb);
    }
}
