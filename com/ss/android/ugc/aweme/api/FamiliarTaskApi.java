package com.ss.android.ugc.aweme.api;

import com.ss.android.ugc.aweme.familiar.model.FamiliarTaskResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes40.dex */
public interface FamiliarTaskApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<FamiliarTaskApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(211));
    }

    @POST("/aweme/ughun/incentive/town/house/task_done/")
    Observable<FamiliarTaskResponse> fetchFamiliarTaskResponse(@Query("req_from") String str, @Query("token") String str2, @Query("launch_method") String str3);
}
