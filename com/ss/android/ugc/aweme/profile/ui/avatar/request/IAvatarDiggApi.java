package com.ss.android.ugc.aweme.profile.ui.avatar.request;

import X.C2371009Ar;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes45.dex */
public interface IAvatarDiggApi {
    public static final C2371009Ar LIZ = C2371009Ar.LIZ;

    @GET("/aweme/v1/commit/avatar/digg/")
    Observable<AvatarDiggResponse> fetchAvatarDiggResponse(@Query("avatar_uri") String str, @Query("to_user_id") String str2, @Query("sec_to_user_id") String str3, @Query("type") int i);
}
