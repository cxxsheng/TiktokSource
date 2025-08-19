package com.ss.android.ugc.aweme.compliance.protection.teenintropage.ballsquare.api;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface TeenIntroBallSquareDetailApi {

    public static final class Companion implements TeenIntroBallSquareDetailApi {
        public final /* synthetic */ TeenIntroBallSquareDetailApi LIZ = (TeenIntroBallSquareDetailApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(TeenIntroBallSquareDetailApi.class);

        static {
            new Companion();
        }

        @Override // com.ss.android.ugc.aweme.compliance.protection.teenintropage.ballsquare.api.TeenIntroBallSquareDetailApi
        @GET("/aweme/v1/minor/external/album/resource/profile/")
        public Observable<AlbumResourceProfileResponse> getAlbumResourceProfile(@Query("resource_id") String resourceId, @Query("cursor") long j, @Query("count") int i, @Query("page_token") String str) {
            Intrinsics.checkNotNullParameter(resourceId, "resourceId");
            return this.LIZ.getAlbumResourceProfile(resourceId, j, i, str);
        }
    }

    @GET("/aweme/v1/minor/external/album/resource/profile/")
    Observable<AlbumResourceProfileResponse> getAlbumResourceProfile(@Query("resource_id") String str, @Query("cursor") long j, @Query("count") int i, @Query("page_token") String str2);
}
