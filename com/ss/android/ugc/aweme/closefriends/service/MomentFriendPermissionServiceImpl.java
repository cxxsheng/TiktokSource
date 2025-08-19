package com.ss.android.ugc.aweme.closefriends.service;

import com.ss.android.ugc.aweme.closefriends.experiment.MomentPublishMateDowngradeSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes24.dex */
public final class MomentFriendPermissionServiceImpl implements IMomentFriendPermissionService {
    public static volatile MomentFriendPermissionServiceImpl LIZ;

    public static MomentFriendPermissionServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (MomentFriendPermissionServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MomentFriendPermissionServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentFriendPermissionService
    public final int LIZJ() {
        if (MomentPublishMateDowngradeSetting.LIZ()) {
            return 163;
        }
        return 2;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentFriendPermissionService
    public final List<Integer> LIZIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{163, 2});
    }

    @Override // com.ss.android.ugc.aweme.closefriends.service.IMomentFriendPermissionService
    public final boolean LIZ(Aweme aweme) {
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (!privacyPermissionService.LJIIJJI(aweme) && !privacyPermissionService.LJJIJIIJIL(aweme)) {
            return false;
        }
        return true;
    }
}
