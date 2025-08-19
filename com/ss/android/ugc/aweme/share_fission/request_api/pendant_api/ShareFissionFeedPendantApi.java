package com.ss.android.ugc.aweme.share_fission.request_api.pendant_api;

import X.C1040003vH;
import X.C1139710feg;
import X.C1141390fhO;
import io.reactivex.Observable;
import retrofit2.http.GET;

/* loaded from: classes19.dex */
public interface ShareFissionFeedPendantApi {
    public static final C1040003vH LIZ = C1040003vH.LIZ;

    @GET("/aweme/ug/lite/luckyapi/v1/awemelite/fission_share/pendant")
    Observable<C1139710feg<C1141390fhO>> request();
}
