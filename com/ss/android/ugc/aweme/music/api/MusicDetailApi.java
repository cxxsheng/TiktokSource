package com.ss.android.ugc.aweme.music.api;

import bolts.Task;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.model.MusicMultiDetail;
import com.ss.android.ugc.aweme.music.network.MusicAPIServiceImpl;
import com.ss.android.ugc.aweme.music.network.TeenMusicInterceptor;
import io.reactivex.Observable;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes38.dex */
public final class MusicDetailApi {
    public static DetailApi LIZ;

    /* loaded from: classes22.dex */
    public interface DetailApi {
        @GET("/aweme/v1/music/detail/")
        ListenableFuture<MusicDetail> queryMusic(@Query("music_id") String str, @Query("click_reason") int i, @Query("music_diversion_req") String str2, @Query("show_prior_pgc_info") int i2);

        @GET("/aweme/v1/music/detail/")
        Task<MusicDetail> queryMusicById(@Query("music_id") String str);

        @GET("/aweme/v1/music/multi/detail/")
        Observable<MusicMultiDetail> queryMusicMultiDetail(@QueryMap Map<String, Object> map);

        @GET("/aweme/v1/music/detail/")
        ListenableFuture<MusicDetail> queryMusicWithPolicy(@Query("music_id") String str, @Query("click_reason") int i, @ExtraInfo Object obj, @Query("music_diversion_req") String str2, @Query("show_prior_pgc_info") int i2);

        @GET("/aweme/v1/music/detail/")
        ListenableFuture<MusicDetail> queryMusicWithScene(@QueryMap Map<String, Object> map);

        @GET("/aweme/v1/music/detail/")
        ListenableFuture<MusicDetail> queryMusicWithSceneAndPolicy(@QueryMap Map<String, Object> map, @ExtraInfo Object obj);

        @GET("/aweme/v1/music/partner/detail/")
        ListenableFuture<MusicDetail> queryPartnerMusic(@Query("partner_music_id") String str, @Query("partner_name") String str2, @Query("music_diversion_req") String str3);

        @GET("/aweme/v1/music/partner/detail/")
        ListenableFuture<MusicDetail> queryPartnerMusicWithPolicy(@Query("partner_music_id") String str, @Query("partner_name") String str2, @ExtraInfo Object obj, @Query("music_diversion_req") String str3);
    }

    public static DetailApi LIZ() {
        if (LIZ == null) {
            LIZ = (DetailApi) MusicAPIServiceImpl.LIZJ().LIZIZ(DetailApi.class, Collections.singletonList(new TeenMusicInterceptor()));
        }
        return LIZ;
    }
}
