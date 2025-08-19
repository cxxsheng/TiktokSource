package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("follow_feed_empty_rec_user_opt")
/* loaded from: classes33.dex */
public final class FollowFeedEmptyRecUserOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(280));

    public static boolean LIZ() {
        User curUser;
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn() || (curUser = AccountProxyService.userService().getCurUser()) == null || curUser.getFollowingCount() <= 80) {
            return false;
        }
        return true;
    }
}
