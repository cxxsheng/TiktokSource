package com.ss.android.ugc.aweme.huolongguo.redpacket.api;

import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes54.dex */
public interface IRedPacketApi {
    @GET("/pitaya/social/group_play/get_red_packet_record/")
    Observable<Object> getRedPacketRecord(@Query("cid") String str, @Query("task_id") String str2, @Query("page") String str3, @Query("enter_from") String str4, @Query("c_type") String str5);

    @GET("/pitaya/social/group_play/get_red_packet_status/")
    Observable<Object> getRedPacketStatus(@Query("cid") String str, @Query("task_id") String str2, @Query("enter_from") String str3, @Query("c_type") String str4, @Query("sponsor_id") String str5);

    @POST("/pitaya/social/group_play/open_red_packet/")
    Observable<Object> openRedPacket(@Query("cid") String str, @Query("task_id") String str2, @Query("enter_from") String str3, @Query("c_type") String str4, @Query("sponsor_id") String str5);
}
