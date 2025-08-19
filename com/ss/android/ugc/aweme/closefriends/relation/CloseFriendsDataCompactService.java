package com.ss.android.ugc.aweme.closefriends.relation;

import X.C1149160ftv;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.closefriends.service.CloseFriendsDataCompactServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CloseFriendsDataCompactService implements ICloseFriendsDataCompactService {
    public static final CloseFriendsDataCompactService INSTANCE = new CloseFriendsDataCompactService();
    public final /* synthetic */ ICloseFriendsDataCompactService LIZ;

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsDataCompactService
    public final int LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsDataCompactService
    public final void LIZIZ(int i, String str, String str2, boolean z) {
        this.LIZ.LIZIZ(i, str, str2, z);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsDataCompactService
    public final void LIZJ(List<CommitCFStruct> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZ.LIZJ(items);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsDataCompactService
    public final void LIZLLL(User user) {
        this.LIZ.LIZLLL(user);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsDataCompactService
    public final C1149160ftv LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsDataCompactService
    public Observable<Boolean> ensureCacheLoaded() {
        return this.LIZ.ensureCacheLoaded();
    }

    @Override // com.ss.android.ugc.aweme.closefriends.relation.ICloseFriendsDataCompactService
    public int getMyCfCount() {
        return this.LIZ.getMyCfCount();
    }

    public CloseFriendsDataCompactService() {
        ICloseFriendsDataCompactService iCloseFriendsDataCompactServiceLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICloseFriendsDataCompactService.class, false);
        if (serviceFromMap != null) {
            iCloseFriendsDataCompactServiceLJFF = (ICloseFriendsDataCompactService) serviceFromMap;
        } else {
            iCloseFriendsDataCompactServiceLJFF = CloseFriendsDataCompactServiceImpl.LJFF();
        }
        this.LIZ = iCloseFriendsDataCompactServiceLJFF;
    }
}
