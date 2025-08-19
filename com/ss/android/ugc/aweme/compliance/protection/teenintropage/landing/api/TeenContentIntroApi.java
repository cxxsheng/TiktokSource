package com.ss.android.ugc.aweme.compliance.protection.teenintropage.landing.api;

import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.teen.host.service.net.TeenRetrofitFactoryServiceImpl;
import io.reactivex.Observable;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes22.dex */
public interface TeenContentIntroApi {
    public static final Companion LIZ = Companion.LIZJ;

    public static final class Companion implements TeenContentIntroApi {
        public static final /* synthetic */ Companion LIZJ = new Companion();
        public final /* synthetic */ TeenContentIntroApi LIZIZ = (TeenContentIntroApi) TeenRetrofitFactoryServiceImpl.LIZJ().LIZIZ().create(CommonConstants.LIZIZ).create(TeenContentIntroApi.class);

        @Override // com.ss.android.ugc.aweme.compliance.protection.teenintropage.landing.api.TeenContentIntroApi
        @GET("/aweme/v1/minor/external/album/items/")
        public Observable<TeenContentAlbumListResponse> getAlbumItems(@Query("album_id") String albumId, @Query("cursor") int i, @Query("count") int i2, @Query("pull_type") int i3, @Query("anchor_episode_id") String anchorEpisodeId, @Query("fake_album_type") int i4) {
            Intrinsics.checkNotNullParameter(albumId, "albumId");
            Intrinsics.checkNotNullParameter(anchorEpisodeId, "anchorEpisodeId");
            return this.LIZIZ.getAlbumItems(albumId, i, i2, i3, anchorEpisodeId, i4);
        }

        @Override // com.ss.android.ugc.aweme.compliance.protection.teenintropage.landing.api.TeenContentIntroApi
        @FormUrlEncoded
        @POST("/aweme/v1/minor/external/album/record/")
        public Observable<BaseResponse> recordMinorAlbumProgress(@Field("album_id") String albumId, @Field("item_id") String itemId, @Field("episode") int i, @Field("progress") long j, @Field("finished") boolean z, @Field("fake_album_type") int i2) {
            Intrinsics.checkNotNullParameter(albumId, "albumId");
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            return this.LIZIZ.recordMinorAlbumProgress(albumId, itemId, i, j, z, i2);
        }

        @Override // com.ss.android.ugc.aweme.compliance.protection.teenintropage.landing.api.TeenContentIntroApi
        @POST("/aweme/v1/minor/external/age/update/")
        public Object updateUserAge(@Query("ub") String str, @Query("page_from") Integer num, @Query("age_scope") Integer num2, Continuation<? super TeenAgeUpdateResponse> continuation) {
            return this.LIZIZ.updateUserAge(str, num, num2, continuation);
        }
    }

    @GET("/aweme/v1/minor/external/album/items/")
    Observable<TeenContentAlbumListResponse> getAlbumItems(@Query("album_id") String str, @Query("cursor") int i, @Query("count") int i2, @Query("pull_type") int i3, @Query("anchor_episode_id") String str2, @Query("fake_album_type") int i4);

    @FormUrlEncoded
    @POST("/aweme/v1/minor/external/album/record/")
    Observable<BaseResponse> recordMinorAlbumProgress(@Field("album_id") String str, @Field("item_id") String str2, @Field("episode") int i, @Field("progress") long j, @Field("finished") boolean z, @Field("fake_album_type") int i2);

    @POST("/aweme/v1/minor/external/age/update/")
    Object updateUserAge(@Query("ub") String str, @Query("page_from") Integer num, @Query("age_scope") Integer num2, Continuation<? super TeenAgeUpdateResponse> continuation);
}
