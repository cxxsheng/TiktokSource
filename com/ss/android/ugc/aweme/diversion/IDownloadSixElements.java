package com.ss.android.ugc.aweme.diversion;

import com.ss.android.ugc.aweme.diversion.model.VideoCutComplianceInfoResponse;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes40.dex */
public interface IDownloadSixElements {
    @GET("/safe")
    Observable<VideoCutComplianceInfoResponse> getSixElements(@Query("Token") String str);
}
