package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchHistoryDataManagerForService {
    public static final SearchHistoryDataManagerForService INSTANCE = new SearchHistoryDataManagerForService();

    public static String LIZ() {
        AccountService.LIZLLL();
        IAccountUserService iAccountUserServiceUserService = AccountService.LIZLLL().userService();
        Intrinsics.checkNotNullExpressionValue(iAccountUserServiceUserService, "userService(...)");
        if (iAccountUserServiceUserService.isLogin()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iAccountUserServiceUserService.getCurUserId());
            sb.append("IS_NORMAL_SEARCH_HISTORY_WORD_CHANGED");
            return StringBuilderCache.release(sb);
        }
        return "FAKE_USERIS_NORMAL_SEARCH_HISTORY_WORD_CHANGED";
    }
}
