package com.ss.android.ugc.aweme.discover.api;

import X.C08EV;
import bolts.Task;
import com.ss.android.ugc.aweme.app.api.Api;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes33.dex */
public final class MediumApi {
    public static final MediumDataApi LIZ;

    public interface MediumDataApi {
        @GET("/aweme/v1/anchor/medium/collect/")
        Task<C08EV> changeMediumState(@Query("medium_id") String str, @Query("action") int i);
    }

    static {
        String str = Api.LIZ;
        LIZ = (MediumDataApi) SearchApi.LJ().create(MediumDataApi.class);
    }
}
