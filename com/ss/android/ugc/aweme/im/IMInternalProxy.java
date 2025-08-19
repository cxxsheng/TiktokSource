package com.ss.android.ugc.aweme.im;

import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;

/* loaded from: classes29.dex */
public class IMInternalProxy {
    public static IIMInternalService get() {
        return IMInternalService.createIIMInternalServicebyMonsterPlugin(false);
    }

    public static IMUser convert(User user) {
        if (user == null) {
            return null;
        }
        return IMUser.fromUser(user);
    }
}
