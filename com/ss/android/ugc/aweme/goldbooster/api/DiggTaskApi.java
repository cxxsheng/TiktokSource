package com.ss.android.ugc.aweme.goldbooster.api;

import X.C1139710feg;
import X.C1140040ffD;
import X.C964100b5R;
import com.google.gson.JsonObject;
import io.reactivex.Single;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes19.dex */
public interface DiggTaskApi {
    public static final C1140040ffD LIZ = C1140040ffD.LIZ;

    @POST("/aweme/lite/v1/creation/done/digg_task")
    Single<C1139710feg<C964100b5R>> requestDiggTaskDone(@Body JsonObject jsonObject);
}
