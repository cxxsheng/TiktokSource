package com.ss.android.ugc.aweme.closefriends.relation;

import X.C1149160ftv;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes33.dex */
public interface ICloseFriendsDataCompactService {
    int LIZ();

    void LIZIZ(int i, String str, String str2, boolean z);

    void LIZJ(List<CommitCFStruct> list);

    void LIZLLL(User user);

    C1149160ftv LJ();

    Observable<Boolean> ensureCacheLoaded();

    int getMyCfCount();
}
