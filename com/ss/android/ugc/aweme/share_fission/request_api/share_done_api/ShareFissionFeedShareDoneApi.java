package com.ss.android.ugc.aweme.share_fission.request_api.share_done_api;

import X.C1040103vI;
import X.C1139710feg;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes19.dex */
public interface ShareFissionFeedShareDoneApi {
    public static final C1040103vI LIZ = C1040103vI.LIZ;

    @POST("/aweme/ug/lite/luckyapi/v1/awemelite/fission_share/share_done")
    Observable<C1139710feg<Object>> request(@Body JsonObject jsonObject);
}
