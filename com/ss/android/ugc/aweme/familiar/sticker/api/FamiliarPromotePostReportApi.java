package com.ss.android.ugc.aweme.familiar.sticker.api;

import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public interface FamiliarPromotePostReportApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<FamiliarPromotePostReportApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(292));
    }

    @POST("/aweme/v1/promote/post/report/")
    Observable<PostPromoteReportResponse> reportPromotePost(@Query("report_type") int i, @Query("object_ids") String str);
}
