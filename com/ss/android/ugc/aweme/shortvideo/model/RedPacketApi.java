package com.ss.android.ugc.aweme.shortvideo.model;

import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface RedPacketApi {
    @POST("webcast/openapi/wallet_red_packets/query_rp_recv_status/")
    Observable<QueryRpRecvStatusResult> queryRpRecvStatus(@Query("aid") int i, @Query("rp_order_no") String str);
}
