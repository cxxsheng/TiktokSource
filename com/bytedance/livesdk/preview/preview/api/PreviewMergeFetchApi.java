package com.bytedance.livesdk.preview.preview.api;

import X.C925740a5Z;
import X.C941030aUE;
import com.bytedance.android.livesdkapi.depend.model.live.FeedPreviewData;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface PreviewMergeFetchApi {
    public static final C925740a5Z LIZ = C925740a5Z.LIZ;

    @POST("/webcast/preview/info/")
    Observable<C941030aUE<FeedPreviewData>> fetchRoomInfo(@Query("room_id") long j, @Query("enter_source") String str, @Query("ad_source_type") int i, @Query("webcast_sdk_version") int i2);
}
