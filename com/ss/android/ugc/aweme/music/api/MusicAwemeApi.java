package com.ss.android.ugc.aweme.music.api;

import X.C1292890jdk;
import X.C1338870kpu;
import com.bytedance.frameworks.baselib.netx.cache.CachePolicy;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.ext.RetrofitFactoryExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.music.ab.MusicApiCacheOpt;
import com.ss.android.ugc.aweme.music.model.MusicAwemeList;
import com.ss.android.ugc.aweme.music.model.MusicPerformanceResponse;
import com.ss.android.ugc.aweme.music.model.MusicRelatedDetailInfo;
import com.ss.android.ugc.aweme.music.model.OriginalMusicList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicAwemeApi {
    public static final MusicService LIZ;
    public static final MusicService LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;

    public interface MusicService {
        @GET("/aweme/v1/original/performance/list/")
        ListenableFuture<MusicPerformanceResponse> fetchMusicPerformance(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("cursor") String str3, @Query("count") int i);

        @GET("/aweme/v1/original/music/list/")
        ListenableFuture<OriginalMusicList> fetchOriginalNewStyleMusicList(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query(Scene.SCENE_SERVICE) int i, @Query("filter") int i2, @Query("load_options") String str3);

        @GET
        ListenableFuture<MusicAwemeList> queryMusicAwemeList(@Url String str, @QueryMap Map<String, Object> map);

        @GET
        ListenableFuture<MusicRelatedDetailInfo> queryMusicRelatedDetailInfo(@Url String str, @QueryMap Map<String, Object> map);
    }

    static {
        String str;
        String str2 = Api.LIZIZ;
        Intrinsics.checkNotNullParameter(str2, "<this>");
        LIZ = (MusicService) RetrofitFactoryExtKt.LIZ().create(str2).create(MusicService.class);
        IBuilder iBuilderCreateRetrofitBuilder = RetrofitFactoryExtKt.createRetrofitBuilder(str2);
        C1292890jdk c1292890jdk = new C1292890jdk();
        int iLIZ = MusicApiCacheOpt.LIZ();
        if (((Number) MusicApiCacheOpt.LIZ.getValue()).intValue() > -1) {
            str = "network_music_detail_api_group";
        } else {
            str = null;
        }
        c1292890jdk.LIZ(CachePolicy.class, new CachePolicy(15000, 1, iLIZ, str));
        LIZIZ = (MusicService) iBuilderCreateRetrofitBuilder.setCommonExtraInfo(c1292890jdk).build().create(MusicService.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("/aweme/v1/music/aweme/");
        LIZJ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str2);
        sb2.append("/aweme/v1/music/fresh/aweme/");
        LIZLLL = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str2);
        sb3.append("/aweme/v1/music/aweme/related/");
        LJ = StringBuilderCache.release(sb3);
    }

    public static MusicAwemeList LIZ(C1338870kpu c1338870kpu) {
        String str;
        if (c1338870kpu.LJI() == 0) {
            str = LIZJ;
        } else {
            str = LIZLLL;
        }
        return LIZIZ.queryMusicAwemeList(str, c1338870kpu.LJ()).get();
    }
}
