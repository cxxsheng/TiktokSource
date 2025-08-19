package com.ss.android.ugc.aweme.enterprise.service;

import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.EnterprisePermission;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.profile.model.CommercePermissionStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DouyinEnterpriseInfoService implements IEnterpriseInfoService {
    public static volatile DouyinEnterpriseInfoService LIZ;

    public static DouyinEnterpriseInfoService LJII() {
        if (LIZ == null) {
            synchronized (DouyinEnterpriseInfoService.class) {
                if (LIZ == null) {
                    LIZ = new DouyinEnterpriseInfoService();
                }
            }
        }
        return LIZ;
    }

    public static IEnterpriseInfoService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IEnterpriseInfoService.class, false);
        if (serviceFromMap != null) {
            return (IEnterpriseInfoService) serviceFromMap;
        }
        return LJII();
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseInfoService
    public final boolean LIZIZ(User user) {
        if (user != null && user.getCommerceUserLevel() > 0 && !TextUtils.isEmpty(user.getEnterpriseVerifyReason())) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseInfoService
    public final boolean LIZLLL(User user) {
        if (user == null) {
            return false;
        }
        if (user.getCommercePermission() != null) {
            CommercePermissionStruct commercePermission = user.getCommercePermission();
            Intrinsics.checkNotNull(commercePermission);
            if (commercePermission.enterprise != 1) {
                return false;
            }
            return true;
        }
        return LIZIZ(user);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseInfoService
    public final boolean LJFF(String str) {
        if (ABManager.getInstance().getBooleanValue(true, "show_enterprise_verify_tag", 31744, false) && str != null && str.length() != 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseInfoService
    public final boolean isEnterpriseVerified(User user) {
        if (user == null) {
            return false;
        }
        if (user.getCommercePermission() != null) {
            CommercePermissionStruct commercePermission = user.getCommercePermission();
            Intrinsics.checkNotNull(commercePermission);
            if (commercePermission.enterprise != 1) {
                return false;
            }
            return true;
        }
        return LIZIZ(user);
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseInfoService
    public final String LIZJ(User user) {
        if (user != null && user.getEnterpriseUserInfo() != null) {
            EnterpriseUserInfo enterpriseUserInfo = user.getEnterpriseUserInfo();
            Intrinsics.checkNotNull(enterpriseUserInfo);
            if (enterpriseUserInfo.getERoleKey() != null) {
                EnterpriseUserInfo enterpriseUserInfo2 = user.getEnterpriseUserInfo();
                Intrinsics.checkNotNull(enterpriseUserInfo2);
                String eRoleKey = enterpriseUserInfo2.getERoleKey();
                if (eRoleKey != null) {
                    return eRoleKey;
                }
            }
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseInfoService
    public final boolean LIZ(User user, String str) {
        List<EnterprisePermission> permissions;
        String key;
        EnterpriseUserInfo enterpriseUserInfo;
        if (user != null && (enterpriseUserInfo = user.getEnterpriseUserInfo()) != null) {
            permissions = enterpriseUserInfo.getPermissions();
        } else {
            permissions = null;
        }
        if (str.length() == 0 || permissions == null || permissions.isEmpty()) {
            return false;
        }
        for (Object obj : permissions) {
            EnterprisePermission enterprisePermission = (EnterprisePermission) obj;
            if (enterprisePermission != null) {
                key = enterprisePermission.getKey();
            } else {
                key = null;
            }
            if (Intrinsics.areEqual(str, key)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.enterprise.service.IEnterpriseInfoService
    public final boolean LJ(User user, String str) {
        List<EnterprisePermission> permissions;
        String key;
        EnterpriseUserInfo enterpriseUserInfo;
        if (user != null && (enterpriseUserInfo = user.getEnterpriseUserInfo()) != null) {
            permissions = enterpriseUserInfo.getPermissions();
        } else {
            permissions = null;
        }
        if (str.length() == 0 || permissions == null || permissions.isEmpty()) {
            return false;
        }
        for (Object obj : permissions) {
            EnterprisePermission enterprisePermission = (EnterprisePermission) obj;
            if (enterprisePermission != null) {
                key = enterprisePermission.getKey();
            } else {
                key = null;
            }
            if (Intrinsics.areEqual(str, key)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }
}
