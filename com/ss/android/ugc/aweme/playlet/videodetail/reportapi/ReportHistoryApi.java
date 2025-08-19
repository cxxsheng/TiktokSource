package com.ss.android.ugc.aweme.playlet.videodetail.reportapi;

import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes28.dex */
public interface ReportHistoryApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ReportHistoryApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(774));
    }

    @FormUrlEncoded
    @POST("/aweme/v1/series/watch/record/")
    Observable<ReportHistoryResponse> reportPlayletPlayedHistory(@Field("episode") long j, @Field("series_id") String str, @Field("item_id") String str2);

    @FormUrlEncoded
    @POST("/aweme/v1/series/watch/record/")
    Observable<ReportHistoryResponse> reportPlayletPlayedHistoryWithPosition(@Field("episode") long j, @Field("series_id") String str, @Field("item_id") String str2, @Field("watch_time_ms") long j2, @Field("material_type") int i);
}
