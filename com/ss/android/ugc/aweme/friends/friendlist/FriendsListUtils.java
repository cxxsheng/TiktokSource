package com.ss.android.ugc.aweme.friends.friendlist;

import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.UserVerify;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class FriendsListUtils {
    public static final FriendsListUtils LIZ = new FriendsListUtils();

    public static OldFriendListMode LIZ() {
        if (MateListUtils.LJ()) {
            if (ABManager.getInstance().getBooleanValue(true, "mutual_list_use_follow_enable", 31744, false)) {
                return OldFriendListMode.MutualPageMutualData;
            }
            return OldFriendListMode.MutualPageFriendsData;
        }
        return OldFriendListMode.FriendsPageFriendsData;
    }

    public static String LIZIZ() {
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1133f5);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("this=");
        sb.append(hashCode());
        sb.append(", ");
        sb.append(msg);
        RelationLog.i("friends_list_log", StringBuilderCache.release(sb));
    }

    public static boolean LIZLLL(UserVerify userVerify) {
        String customVerify;
        Integer verificationType;
        Integer verificationType2;
        if (userVerify == null) {
            return false;
        }
        if (TextUtils.isEmpty(userVerify.getCustomVerify())) {
            customVerify = userVerify.getWeiboVerify();
        } else {
            customVerify = userVerify.getCustomVerify();
        }
        UserCertInfo userCertInfo = userVerify.getUserCertInfo();
        if ((userCertInfo == null || AccountProxyService.accountPrivilegesService().getAccountVerifyInfoFromCertInfo(userCertInfo, AFLambdaS391S0000000_33.get$arr$(144)) == null) && TextUtils.isEmpty(userVerify.getCustomVerify()) && TextUtils.isEmpty(userVerify.getEnterpriseVerifyReason()) && (((verificationType = userVerify.getVerificationType()) == null || verificationType.intValue() != 2) && (((verificationType2 = userVerify.getVerificationType()) == null || verificationType2.intValue() != 3) && TextUtils.isEmpty(customVerify)))) {
            return false;
        }
        return true;
    }
}
