package com.ss.android.ugc.aweme.account.business.accountmanager.thirdGame;

import X.C428001el;
import X.C802300VSn;
import io.reactivex.Observable;
import retrofit2.http.GET;

/* loaded from: classes13.dex */
public interface ThirdGamePlatformApi {
    public static final C802300VSn LIZ = C802300VSn.LIZ;

    @GET("/webcast/game/doulink/get_user_bound_games")
    Observable<C428001el> fetchGameBindRelation();
}
