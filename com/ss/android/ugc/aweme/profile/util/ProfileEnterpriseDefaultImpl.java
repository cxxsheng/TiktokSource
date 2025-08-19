package com.ss.android.ugc.aweme.profile.util;

import X.C10W6;
import android.text.TextUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.profile.model.CommercePermissionStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileEnterpriseDefaultImpl implements IProfileEnterprise {
    public static volatile ProfileEnterpriseDefaultImpl LIZ;

    public static ProfileEnterpriseDefaultImpl LJI() {
        if (LIZ == null) {
            synchronized (ProfileEnterpriseDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new ProfileEnterpriseDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    public static IProfileEnterprise LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IProfileEnterprise.class, false);
        if (serviceFromMap != null) {
            return (IProfileEnterprise) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.profile.util.IProfileEnterprise
    public final boolean isEnterpriseVerified(User user) {
        return C10W6.LJIIJJI(user);
    }

    @Override // com.ss.android.ugc.aweme.profile.util.IProfileEnterprise
    public final boolean LIZIZ(User user) {
        return EnterpriseServiceImpl.LJJJJLL().LIZIZ(user);
    }

    @Override // com.ss.android.ugc.aweme.profile.util.IProfileEnterprise
    public final boolean LIZLLL(User user) {
        return EnterpriseServiceImpl.LJJJJLL().LIZLLL(user);
    }

    @Override // com.ss.android.ugc.aweme.profile.util.IProfileEnterprise
    public final boolean LIZJ(User user) {
        if (Intrinsics.areEqual("identity_tag", "identity_tag")) {
            if (user.getCommercePermission() != null) {
                CommercePermissionStruct commercePermission = user.getCommercePermission();
                Intrinsics.checkNotNull(commercePermission);
                if (commercePermission.enterprise == 1) {
                    return true;
                }
                return false;
            }
            if (user.getCommerceUserLevel() > 0 && !TextUtils.isEmpty(user.getEnterpriseVerifyReason())) {
                return true;
            }
            return false;
        }
        return C10W6.LJIIJJI(user);
    }

    @Override // com.ss.android.ugc.aweme.profile.util.IProfileEnterprise
    public final boolean LIZ(User user, String str) {
        return EnterpriseServiceImpl.LJJJJLL().LIZ(user, str);
    }

    @Override // com.ss.android.ugc.aweme.profile.util.IProfileEnterprise
    public final boolean LJ(User user, String str) {
        return EnterpriseServiceImpl.LJJJJLL().LJ(user, str);
    }
}
