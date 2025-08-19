package com.ss.android.ugc.aweme.discover.api;

import X.C2343811Gi8;
import bolts.Task;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.discover.model.LiveReserveResult;

/* loaded from: classes48.dex */
public final class LiveReservationApi {
    public static final /* synthetic */ int LIZ = 0;

    public interface RealApi {
        public static final C2343811Gi8 LIZ = C2343811Gi8.LIZ;

        @FormUrlEncoded
        @POST("/webcast/appointment/cancel/")
        Task<LiveReserveResult> cancelReserve(@Field("appointment_id") String str, @Field("source") int i);

        @FormUrlEncoded
        @POST("/webcast/appointment/make/")
        Task<LiveReserveResult> reserve(@Field("appointment_id") String str, @Field("source") int i);

        @FormUrlEncoded
        @POST("/webcast/user/announcement/subscribe/")
        Task<LiveReserveResult> reserveMulti(@Field("sec_anchor_user_id") String str, @Field("subscribed") boolean z);
    }
}
