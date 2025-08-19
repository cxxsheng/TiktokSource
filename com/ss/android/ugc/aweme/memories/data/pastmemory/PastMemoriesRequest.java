package com.ss.android.ugc.aweme.memories.data.pastmemory;

import X.C01OI;
import X.C01YC;
import X.C368201Oj;
import X.C368301Ok;
import X.C368401Ol;
import X.C408390Ft4;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.RemoteFlashbackEntranceInfo;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes24.dex */
public interface PastMemoriesRequest {
    @FormUrlEncoded
    @POST("/aweme/v1/past_memory/cancel/daily/")
    Observable<C368201Oj> deleteMemoryAlbum(@Field("cancel_date") String str);

    @GET("/aweme/v1/activity/schema/")
    Observable<C01YC> getAnnualActivitySchema(@Query(Scene.SCENE_SERVICE) String str);

    @GET("/aweme/v1/past_memory/entrance/")
    ListenableFuture<RemoteFlashbackEntranceInfo> getPastMemoryEntranceInfo();

    @GET("/aweme/v1/past_memory/list/")
    Observable<MemoryStruct> getPastMemoryList(@Query("type") int i, @Query("cursor") int i2, @Query("count") int i3, @Query("entrance") int i4);

    @GET("/aweme/v1/past_memory/material/")
    Observable<C408390Ft4> getPastMemoryMaterial(@Query("entrance") int i);

    @FormUrlEncoded
    @POST("/aweme/v1/past_memory/show_record/")
    Observable<C01OI> pastMemoryShowRecord(@Field("past_memory_type") int i, @Field("show_entrance") int i2, @Field("version") long j, @Field("theme_id") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/past_memory/report/local/info/")
    Observable<C368301Ok> reportLocalMemoryAlbums(@Field("local_date_list") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/past_memory/report/permission/info/")
    Observable<C368401Ol> reportLocalPermission(@Field("permission_cancelled") int i);
}
