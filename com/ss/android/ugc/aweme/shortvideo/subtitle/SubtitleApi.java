package com.ss.android.ugc.aweme.shortvideo.subtitle;

import X.C409090FuC;
import bolts.Task;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

/* loaded from: classes24.dex */
public interface SubtitleApi {
    public static final Companion LIZ = Companion.LIZ;

    @Headers({"Content-Type: application/json"})
    @POST("/aweme/v1/videocaption/feedback/")
    Task<Object> feedback(@Query("vid") String str, @Query("aweme_id") String str2, @Query("task_id") String str3, @Body C409090FuC c409090FuC);

    @Headers({"Content-Type: application/json"})
    @POST("/aweme/v1/videocaption/highlight/")
    Task<HighlightResponse> highlight(@Body RequestHighlightParams requestHighlightParams);

    @Headers({"Content-Type: application/json"})
    @POST("/aweme/v1/videocaption/intelligentPack/")
    Task<IntelligentPackResult> intelligentPack(@Body RequestIntelligentPackParams requestIntelligentPackParams);

    @GET("/aweme/v1/videocaption/query/")
    Task<SubmitAudioBody> query(@Query("task_id") String str, @Query("mandarin_translation") Boolean bool);

    @GET("/aweme/v1/videocaption/submit/")
    Task<SubmitAudioBody> submit(@Query("tos_key") String str, @Query("max_lines") int i, @Query("words_per_line") int i2);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<SubtitleApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(534));

        public static SubtitleApi LIZ() {
            return LIZIZ.getValue();
        }
    }
}
