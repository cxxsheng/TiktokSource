package com.ss.android.ugc.aweme.closefriends;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

/* loaded from: classes13.dex */
public final class CloseFriendsRelationKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(405));

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append(' ');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
