package com.ss.android.ugc.aweme.feed.danmaku.utils;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DanmakuInputUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS310S0000000_13.get$arr$(109));

    public static boolean LIZ(Aweme aweme) {
        String authorUid;
        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
            return Intrinsics.areEqual(AccountProxyService.userService().getCurUserId(), authorUid);
        }
        return false;
    }
}
