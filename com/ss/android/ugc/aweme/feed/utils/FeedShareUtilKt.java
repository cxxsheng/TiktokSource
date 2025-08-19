package com.ss.android.ugc.aweme.feed.utils;

import com.bytedance.common.utility.StringUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;

/* loaded from: classes18.dex */
public final class FeedShareUtilKt {
    public static final boolean LIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        Boolean cache = SharePrefCache.inst().getIsPrivateAvailable().getCache();
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        boolean zLJIIJJI = privacyPermissionService.LJIIJJI(aweme);
        if (!cache.booleanValue() || zLJIIJJI || privacyPermissionService.LJJJIL(aweme) || aweme.getAuthor() == null || !StringUtils.equal(AccountProxyService.userService().getCurUserId(), aweme.getAuthorUid())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.os.Bundle constructShareBundle(com.ss.android.ugc.aweme.feed.model.Aweme r6, X.C1093680eSR r7, com.ss.android.ugc.aweme.feed.param.FeedParam r8, java.lang.String r9, androidx.fragment.app.Fragment r10) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.utils.FeedShareUtilKt.constructShareBundle(com.ss.android.ugc.aweme.feed.model.Aweme, X.0eSR, com.ss.android.ugc.aweme.feed.param.FeedParam, java.lang.String, androidx.fragment.app.Fragment):android.os.Bundle");
    }
}
