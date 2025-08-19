package com.bytedance.ies.ugc.aweme.classroom.utils.hostutil;

import com.bytedance.classroom.hostapi.business.base.IBaseHostAccount;
import com.bytedance.classroom.hostapi.dependency.user.UserProfile;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

/* loaded from: classes14.dex */
public final class AccountUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(79));

    public static String LIZ() {
        UserProfile userProfileUser;
        String userId;
        IBaseHostAccount iBaseHostAccount = (IBaseHostAccount) LIZ.getValue();
        if (iBaseHostAccount == null || (userProfileUser = iBaseHostAccount.user()) == null || (userId = userProfileUser.getUserId()) == null) {
            return "";
        }
        return userId;
    }

    public static boolean LIZIZ(String str) {
        IBaseHostAccount iBaseHostAccount = (IBaseHostAccount) LIZ.getValue();
        if (iBaseHostAccount != null) {
            return iBaseHostAccount.isNullUid(str);
        }
        return true;
    }
}
