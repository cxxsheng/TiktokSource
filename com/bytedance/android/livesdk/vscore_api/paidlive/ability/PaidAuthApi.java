package com.bytedance.android.livesdk.vscore_api.paidlive.ability;

import X.C07W3;
import X.C941030aUE;
import com.bytedance.android.livesdkapi.roomplayer.PaidLivePingV2Response;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface PaidAuthApi {
    @GET("/webcast/room/paid_live_share_ticket/")
    Observable<C941030aUE<C07W3>> checkHasShareTicket(@Query("id") String str, @Query("id_type") String str2, @Query("from_where") String str3, @Query("owner_user_id") String str4);

    @GET("/webcast/paid_live/ping/")
    Observable<C941030aUE<PaidLivePingV2Response>> paidLivePing(@Query("id") String str, @Query("id_type") String str2, @Query("ping_type") int i, @Query("timestamp") long j, @Query("paid_live_type") int i2, @Query("entity_id") long j2);
}
