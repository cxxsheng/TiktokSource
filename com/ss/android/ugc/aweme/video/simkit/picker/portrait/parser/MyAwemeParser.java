package com.ss.android.ugc.aweme.video.simkit.picker.portrait.parser;

import X.C13OU;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.player.sdk.api.IPublishByCurrentUser;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MyAwemeParser implements C13OU, IPublishByCurrentUser {
    public static final MyAwemeParser INSTANCE = new MyAwemeParser();
    public static final IAwemeService awemeService = AwemeService.LJIJI();

    @Override // X.C13OU
    public String key() {
        return "my_aweme";
    }

    @Override // X.C13OU
    public String parseAndNormalize(String str) {
        if (isPublishByCurrentUser(str)) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.IPublishByCurrentUser
    public boolean isPublishByCurrentUser(String str) {
        String authorUid;
        Aweme awemeById;
        IAwemeService iAwemeService = awemeService;
        if (iAwemeService == null || (awemeById = iAwemeService.getAwemeById(str)) == null || (authorUid = awemeById.getAuthorUid()) == null) {
            authorUid = "_null_";
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "";
        }
        return Intrinsics.areEqual(authorUid, curUserId);
    }
}
