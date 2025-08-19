package com.ss.android.ugc.aweme.utils;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;

/* loaded from: classes18.dex */
public final class FriendsDailyUtils {
    public static final FriendsDailyUtils INSTANCE = new FriendsDailyUtils();

    public static boolean LIZ() {
        if ((!AccountProxyService.userService().getCurUser().isBusinessAccount() && !AccountProxyService.userService().isBusinessAccount()) || !ABManager.getInstance().getBooleanValue(true, "studio_create_24_story_business_type_account_not_has_entrance", 31744, false)) {
            return false;
        }
        return true;
    }
}
