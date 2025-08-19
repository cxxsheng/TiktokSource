package com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.util;

import X.C1898007Ot;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface VSLinkedRoomApi {
    @GET
    Observable<C941030aUE<C1898007Ot>> getLinkedRoom(@Url String str, @Query("room_id") long j);
}
