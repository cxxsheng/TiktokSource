package com.ss.android.ugc.aweme.playlet.center.api;

import X.C411190Fxa;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public interface PlayletCenterApi {
    public static final C411190Fxa LIZ = C411190Fxa.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/series/aweme/feed/")
    Observable<PlayletCenterSingleColumnResponse> requestSingleColumnData(@Field("offset") long j, @Field("count") int i, @Field("req_type") String str, @Field(Scene.SCENE_SERVICE) String str2, @Field("guide_aweme_id_list") String str3, @Field("force_encharge") Integer num, @Field("enter_from") String str4, @Field("force_insert_source") String str5, @Field("page_name") String str6);
}
