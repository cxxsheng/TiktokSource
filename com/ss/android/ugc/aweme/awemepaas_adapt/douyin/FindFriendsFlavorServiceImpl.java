package com.ss.android.ugc.aweme.awemepaas_adapt.douyin;

import com.ss.android.ugc.aweme.awemepaas_adapt.service.IFindFriendsFlavorService;

/* loaded from: classes12.dex */
public final class FindFriendsFlavorServiceImpl implements IFindFriendsFlavorService {
    public static volatile FindFriendsFlavorServiceImpl LIZ;

    public static FindFriendsFlavorServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (FindFriendsFlavorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FindFriendsFlavorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFindFriendsFlavorService
    public final boolean backBtnForceBack() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.IFindFriendsFlavorService
    public final boolean tvSearchActionToCancel() {
        return false;
    }
}
