package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.api;

import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.milestone.CheckDetailResponse;
import com.ss.android.ugc.aweme.im.sdk.group.model.MemberListResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes31.dex */
public interface LiveApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<LiveApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(536));
    }

    @FormUrlEncoded
    @POST("webcast/anchor_day/check_in_detail/")
    Observable<CheckDetailResponse> getLiveActivityStatus(@Field("anchor_day_type") int i);

    @GET("/webcast/privilege/subscribe/member_list/")
    Observable<MemberListResponse> getVipList(@Query("anchor_id") long j, @Query("sort_type") int i, @Query("count") int i2, @Query("room_id") String str, @Query("page") int i3, @Query("list_type") int i4);

    /* renamed from: com.ss.android.ugc.aweme.im.sdk.group.fansgroup.api.LiveApi$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        static {
            Companion companion = LiveApi.LIZ;
        }

        public static LiveApi getAPI() {
            LiveApi.LIZ.getClass();
            return Companion.LIZIZ.getValue();
        }
    }
}
