package com.ss.android.ugc.aweme.teen.discovery.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.teen.discovery.model.AlbumFeedResponse;
import com.ss.android.ugc.aweme.teen.discovery.model.AlbumProfileResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class AlbumFeedApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(570));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(571));

    public interface IAlbumFeedApi {
        @GET("/aweme/v1/minor/album/resource/profile/")
        Observable<AlbumProfileResponse> getAlbumProfile(@Query("resource_id") String str, @Query("cursor") long j, @Query("count") int i, @Query("page_token") String str2);

        @GET("/aweme/v1/minor/ky_teen/album/channel/feed/")
        Observable<AlbumFeedResponse> getGeneralCards(@Query("cursor") long j, @Query("age") int i, @Query("channel_id") String str, @Query("count") int i2, @Query("pull_type") int i3, @Query("card_cursor") long j2, @Query("total_count") long j3, @Query("kind") int i4, @Query("page_token") String str2);
    }

    public static IAlbumFeedApi LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IAlbumFeedApi) value;
    }
}
