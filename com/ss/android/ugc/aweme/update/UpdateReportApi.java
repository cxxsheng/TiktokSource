package com.ss.android.ugc.aweme.update;

import X.C12FT;
import X.C19765412Ev;
import com.bytedance.retrofit2.http.Body;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.POST;

/* loaded from: classes35.dex */
public interface UpdateReportApi {
    public static final C12FT LIZ = C12FT.LIZ;

    @POST("/check_version/report/")
    Observable<BaseResponse> reportInfo(@Body C19765412Ev c19765412Ev);
}
