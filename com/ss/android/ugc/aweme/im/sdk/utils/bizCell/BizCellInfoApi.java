package com.ss.android.ugc.aweme.im.sdk.utils.bizCell;

import X.C01NB;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes5.dex */
public interface BizCellInfoApi {
    @POST("/aweme/v1/im/service/msg_tab/enter")
    Observable<BizCellInfoResponse> getCellInfo(@Body C01NB c01nb);

    @POST("/aweme/v1/im/service/msg_tab/cell/update")
    Observable<BaseResponse> updateCellInfo(@Query("cell_type") String str, @Query("action") int i, @Query("source") String str2);
}
