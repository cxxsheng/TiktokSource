package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.im.service.Cacheable;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Query;

/* loaded from: classes29.dex */
public interface ImFansGroupActiveApi {
    public static final Companion LIZ = Companion.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/im/group/active_info/get")
    Observable<GroupMemberTagAdditionalModel> getFansGroupActiveInfo(@Field("group_id") String str, @Field("sec_member_ids") String str2, @Field("with_active_info") Integer num, @Field("with_fans_info") Integer num2, @Field("with_common_label_info") Integer num3, @Field("fans_info_last_updated_at") Long l, @Field("with_im_user_label_info") Boolean bool);

    @Cacheable(cacheTime = 0)
    @GET("/aweme/v1/im/group/active_info/scan")
    Observable<GroupMemberTagPageModel> getFansGroupActiveInfoPage(@Query("group_id") String str, @Query("cursor") Long l, @Query("with_active_info") Integer num, @Query("with_fans_info") Integer num2, @Query("with_common_label_info") Integer num3, @Query("with_fans_icon_config") Integer num4, @Query("need_config") Integer num5, @Query("with_webcast_subscribe_info") Boolean bool, @Query("with_im_user_label_info") Boolean bool2, @Query("not_enter_group_label") Integer num6, @Query("limit") Integer num7, @Query("query_type") Integer num8);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ImFansGroupActiveApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(641));

        public static ImFansGroupActiveApi LIZ() {
            ImFansGroupActiveApi value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
    }
}
