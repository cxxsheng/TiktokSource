package com.ss.android.ugc.aweme.im.sdk.servicechat;

import X.C1726060uuP;
import X.C1730410v1Q;
import X.C1730420v1R;
import X.InterfaceC1745400vPb;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.account.IMAccountVerifyType;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImServiceMedicalChatExp;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import java.util.List;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;

/* loaded from: classes29.dex */
public final class ServiceChatManager {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LJ(IMUser iMUser) {
        if (((Number) ImServiceMedicalChatExp.LIZ.getValue()).intValue() != 1 || !LIZLLL(iMUser)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZLLL(IMUser iMUser) {
        if (iMUser != null) {
            List<Long> roleIds = iMUser.getRoleIds();
            if (roleIds != null && roleIds.contains(27L)) {
                return true;
            }
            List<Long> roleIds2 = iMUser.getRoleIds();
            if (roleIds2 != null && roleIds2.contains(28L)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static Triple LIZJ(IMUser iMUser) {
        IMAccountVerifyType iMAccountVerifyType;
        UserCertInfo userCertInfoFromJsonString;
        if (iMUser == null) {
            return new Triple(null, null, null);
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1745400vPb account = platformAbility.getAccount();
        IMUser.Companion.getClass();
        C1730410v1Q accountVerifyInfoFromUser = account.getAccountVerifyInfoFromUser(IMUser.Companion.LIZLLL(iMUser), AFLambdaS392S0000000_34.get$arr$(262));
        if (accountVerifyInfoFromUser != null) {
            if (Integer.valueOf(accountVerifyInfoFromUser.LIZIZ) != null && (userCertInfoFromJsonString = UserCertInfo.Companion.fromJsonString(iMUser.getAccountCertInfo())) != null) {
                platformAbility.getAccount().LJII(userCertInfoFromJsonString, iMUser.getUid());
            }
            if (accountVerifyInfoFromUser != null && (iMAccountVerifyType = accountVerifyInfoFromUser.LIZ) != null) {
                int i = C1730420v1R.LIZ[iMAccountVerifyType.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        return new Triple(23L, accountVerifyInfoFromUser.LIZJ, Integer.valueOf(accountVerifyInfoFromUser.LIZIZ));
                    }
                } else {
                    return new Triple(15L, accountVerifyInfoFromUser.LIZJ, Integer.valueOf(accountVerifyInfoFromUser.LIZIZ));
                }
            }
        }
        return new Triple(null, null, null);
    }

    @JvmStatic
    public static final void LIZIZ(IMUser iMUser, Function3<? super Long, ? super String, ? super Integer, Unit> function3) {
        Triple tripleLIZJ = LIZJ(iMUser);
        function3.invoke(tripleLIZJ.getFirst(), tripleLIZJ.getSecond(), tripleLIZJ.getThird());
    }

    @JvmStatic
    public static final void LIZ(Long l, String str) {
        C1726060uuP.LIZJ(Uri.parse("aweme://im/parse_schema").buildUpon().appendQueryParameter("type", "10").appendQueryParameter("rule", "0").appendQueryParameter("source", "2").appendQueryParameter("jump_target_type", "10").appendQueryParameter("role_id", String.valueOf(l)).appendQueryParameter("to_user_id", str).appendQueryParameter("transfer_with_loading_page", ProfileManager.VERSION).build().toString(), "custom_schema_redirect", "smart_router");
    }
}
