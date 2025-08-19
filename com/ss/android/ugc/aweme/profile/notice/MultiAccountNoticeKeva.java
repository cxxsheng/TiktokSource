package com.ss.android.ugc.aweme.profile.notice;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MultiAccountNoticeKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MultiAccountNoticeKeva$kevaNormal$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.profile.notice.MultiAccountNoticeKeva$kevaNormal$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("multi_account_notice_keva");
        }
    });

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append("multi_account_notice_keva");
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }
}
