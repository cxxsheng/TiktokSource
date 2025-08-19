package com.ss.android.ugc.aweme.account.service;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes28.dex */
public interface IAccountPrivilegesService {
    void LIZ(UserCertInfo userCertInfo, String str, VipIconSource vipIconSource, String str2);

    AccountVerifyInfo LIZIZ(Aweme aweme, Function1<? super VerifyStyleParams, Unit> function1);

    AccountVerifyInfo getAccountVerifyInfoFromCertInfo(UserCertInfo userCertInfo, Function1<? super VerifyStyleParams, Unit> function1);

    AccountVerifyInfo getAccountVerifyInfoFromUser(User user, Function1<? super VerifyStyleParams, Unit> function1);
}
