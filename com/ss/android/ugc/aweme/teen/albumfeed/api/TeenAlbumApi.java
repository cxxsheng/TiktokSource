package com.ss.android.ugc.aweme.teen.albumfeed.api;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenAlbumStatus;
import com.ss.android.ugc.aweme.teen.albumfeed.model.TeenAlbumCollectResponse;
import com.ss.android.ugc.aweme.teen.albumfeed.model.TeenAlbumInfoResponse;
import com.ss.android.ugc.aweme.teen.albumfeed.model.TeenAlbumModel;
import com.ss.android.ugc.aweme.teen.albumfeed.model.TeenRecommendAlbumModel;
import com.ss.android.ugc.aweme.teen.base.model.TeenCollectAlbumsResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenAlbumApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(537));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(538));

    public interface ITeenAlbumApi {
        @GET("/aweme/v1/minor/album/items/")
        Observable<TeenAlbumModel> fetchAlbumFeed(@Query("album_id") String str, @Query("cursor") int i, @Query("count") int i2, @Query("pull_type") int i3, @Query("fake_album_type") int i4);

        @GET("/aweme/v1/minor/ky_teen/multi/album/info/")
        Observable<TeenAlbumInfoResponse> fetchAlbumInfo(@Query("album_ids") String str);

        @GET("/aweme/v1/minor/album/recommend/")
        Observable<TeenRecommendAlbumModel> fetchRecommendAlbum(@Query("album_id") String str, @Query("from") String str2);

        @GET("/aweme/v1/minor/album/collect_list/")
        Observable<TeenCollectAlbumsResponse> getCollectedAlbums(@Query("cursor") long j, @Query("count") int i, @Query("page_token") String str);

        @POST("/aweme/v1/minor/album/collect/")
        Observable<TeenAlbumCollectResponse> updateAlbumCollectStatus(@Query("album_id") String str, @Query("action_type") int i, @Query("fake_album_type") int i2);

        @FormUrlEncoded
        @POST("/aweme/v1/minor/album/record/")
        Observable<BaseResponse> updateAlbumPlayRecord(@Field("album_id") String str, @Field("item_id") String str2, @Field("episode") int i, @Field("progress") long j, @Field("finished") boolean z, @Field("fake_album_type") int i2);
    }

    public static int LIZ(TeenAlbumInfo teenAlbumInfo) {
        int iIntValue;
        int iIntValue2;
        Integer totalEpisode;
        Integer currentEpisode;
        if (teenAlbumInfo == null) {
            return 0;
        }
        TeenAlbumStatus status = teenAlbumInfo.getStatus();
        if (status != null && (currentEpisode = status.getCurrentEpisode()) != null) {
            iIntValue = currentEpisode.intValue();
        } else {
            iIntValue = 0;
        }
        TeenAlbumStatus status2 = teenAlbumInfo.getStatus();
        if (status2 != null && (totalEpisode = status2.getTotalEpisode()) != null) {
            iIntValue2 = totalEpisode.intValue();
        } else {
            iIntValue2 = 0;
        }
        int i = iIntValue - 7;
        if (i <= 1) {
            i = 1;
        }
        int i2 = (iIntValue2 - i) + 1;
        if (i2 < 15) {
            i -= 15 - i2;
        }
        if (i <= 1) {
            return 0;
        }
        return i - 1;
    }

    public static Observable LIZIZ(int i, int i2, int i3, String albumId, boolean z) {
        ITeenAlbumApi iTeenAlbumApi;
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        if (z) {
            iTeenAlbumApi = (ITeenAlbumApi) LIZIZ.getValue();
        } else {
            iTeenAlbumApi = (ITeenAlbumApi) LIZ.getValue();
        }
        return iTeenAlbumApi.fetchAlbumFeed(albumId, i, 15, i2, i3);
    }
}
