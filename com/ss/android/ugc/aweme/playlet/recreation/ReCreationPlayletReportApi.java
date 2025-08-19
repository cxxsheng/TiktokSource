package com.ss.android.ugc.aweme.playlet.recreation;

import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes24.dex */
public interface ReCreationPlayletReportApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ReCreationPlayletReportApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(449));
    }

    @FormUrlEncoded
    @POST("/aweme/v1/series/re_creation/watch/record/")
    Observable<ReCreationReportResponse> reportReCreationPlaylet(@Field("re_creation_item_id") String str, @Field("watched_progress") long j, @Field("tag_id") long j2);
}
