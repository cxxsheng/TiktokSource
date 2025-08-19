package com.ss.android.ugc.aweme.miniluna.api;

import X.C2198171Ato;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.miniluna.idl.share.GetShareInfoResponse;
import com.ss.android.ugc.aweme.miniluna.idl.share.OpenAnchorInfo;
import com.ss.android.ugc.aweme.miniluna.idl.share.ReportActionsResponse;
import com.ss.android.ugc.aweme.miniluna.idl.share.ShareCountRequest;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface ShareApi {
    public static final C2198171Ato LIZ = C2198171Ato.LIZ;

    @GET("/luna/share_info")
    Observable<GetShareInfoResponse> getShareInfo(@Query("item_type") String str, @Query("item_id") String str2, @Query("open_anchor_info") OpenAnchorInfo openAnchorInfo);

    @POST("/luna/count/shared")
    Observable<ReportActionsResponse> reportShareCount(@Body ShareCountRequest shareCountRequest);
}
