package com.bytedance.android.livesdk.official.sendpacket;

import X.C06SE;
import X.C06SH;
import X.C941030aUE;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface DouyinSendPacketService {
    @POST("/webcast/activity_api/query_rp_delay_time/")
    Observable<C941030aUE<C06SH>> queryRedPacket(@Query("room_id") long j, @Query("activity_id") String str);

    @POST
    Observable<C941030aUE<C06SE>> queryTaskStatus(@Url String str, @Query("room_id") long j);

    @POST("/webcast/activity_api/query_rp_delay_time/")
    Observable<C941030aUE<C06SH>> queryWelfareRedPacket(@Query("room_id") long j, @Query("activity_id") String str);
}
