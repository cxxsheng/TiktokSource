package com.ss.android.ugc.aweme.share_fission.request_api.reflow_api;

import X.C1038603v3;
import X.C1139710feg;
import X.C1141560fhf;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes19.dex */
public interface ReflowDoneApi {
    public static final C1141560fhf LIZ = C1141560fhf.LIZ;

    @POST("/luckycat/activity/i/api/v1/i/invite/ack_invite/")
    Observable<C1139710feg<C1038603v3>> request(@Body JsonObject jsonObject);
}
