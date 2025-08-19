package com.ss.android.ugc.aweme.spi;

import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionCloseFriendsService;

/* loaded from: classes12.dex */
public final class PrivacyPermissionCloseFriendsServiceImpl implements IPrivacyPermissionCloseFriendsService {
    public static volatile PrivacyPermissionCloseFriendsServiceImpl LIZ;

    public static PrivacyPermissionCloseFriendsServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (PrivacyPermissionCloseFriendsServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PrivacyPermissionCloseFriendsServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionCloseFriendsService
    public final int LIZIZ() {
        if (CloseFriendsRelationService.LIZIZ.LIZLLL()) {
            return 162;
        }
        return 161;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyPermissionCloseFriendsService
    public final boolean LIZ(Integer num) {
        if (num != null && num.intValue() == 161) {
            return true;
        }
        return false;
    }
}
