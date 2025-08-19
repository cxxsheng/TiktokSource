package com.ss.android.ugc.aweme.interaction.mention.list.api;

import com.ss.android.ugc.aweme.interaction.mention.feed.bean.MentionListResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class MentionListApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS305S0000000_9.get$arr$(314));

    public interface Api {
        @GET("/aweme/v1/mention/list/")
        Observable<MentionListResponse> getMentionList(@Query("count") int i, @Query("cursor") long j);
    }

    public static Observable LIZ(long j) {
        return ((Api) LIZ.getValue()).getMentionList(20, j);
    }
}
