package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.api;

import com.bytedance.scene.Scene;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.CardEntryResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GetCreatePanelInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.GroupActionCheckResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.OtherPublicGroupResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFansGroupResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.RecommendFansResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.SelfFansGroupResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes29.dex */
public interface CreatorFansGroupApi {
    public static final Companion LIZ = Companion.LIZ;

    /* renamed from: com.ss.android.ugc.aweme.im.sdk.group.fansgroup.api.CreatorFansGroupApi$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        static {
            Companion companion = CreatorFansGroupApi.LIZ;
        }

        public static CreatorFansGroupApi getAPI() {
            CreatorFansGroupApi.LIZ.getClass();
            return Companion.LIZ();
        }
    }

    @FormUrlEncoded
    @POST("im/group/set_user_group_list/")
    ListenableFuture<BaseResponse> changeSelfFansGroupShowStatus(@Field("show_group_list") String str, @Query("source") String str2);

    @GET("im/group/get_fans_group_card/")
    Observable<CardEntryResponse> getCardItemStatusRx(@Query("from") int i, @Query("to_sec_uid") String str, @Query("is_new_style") boolean z);

    @GET("im/group_v2/action/check")
    Object getGroupActionCheck(@Query("action_check_type") Integer num, @Query("action_check_source") Integer num2, @Query("group_type") Integer num3, Continuation<? super GroupActionCheckResponse> continuation);

    @GET("im/group_v2/creation_panel_info/get")
    Object getGroupPanelInfo(@Query("user_id") long j, @Query(Scene.SCENE_SERVICE) String str, @Query("need_entry_limit") Boolean bool, Continuation<? super GetCreatePanelInfoResponse> continuation);

    @GET("im/group/joined_fans_group_list/")
    ListenableFuture<OtherPublicGroupResponse> getJoinedFansGroupList(@Query("sec_owner_uid") String str);

    @GET("im/group/list/other/")
    ListenableFuture<OtherPublicGroupResponse> getOtherPublicGroup(@Query("sec_owner_uid") String str, @Query("ext") String str2, @Query("optional_group_types") String str3);

    @GET("im/group/list/other/")
    ListenableFuture<OtherPublicGroupResponse> getRecGroup(@Query("sec_owner_uid") String str, @Query("ext") String str2, @Query("optional_group_types") String str3, @Query("source") Integer num, @Query("cursor") Integer num2, @Query("item_id") Long l);

    @GET("im/group/invite/fans_list/")
    ListenableFuture<RecommendFansResponse> getRecommendFansGroupList(@Query("limit") int i, @Query(Scene.SCENE_SERVICE) int i2);

    @GET("im/group/recommend")
    Observable<RecommendFansGroupResponse> getRecommendOtherFansGroup(@Query("cur_author_sec_uid") String str, @Query("recommend_group_ids") String str2);

    @GET("im/group/list/self/")
    ListenableFuture<SelfFansGroupResponse> getSelfFansGroup(@Query("cursor") Long l, @Query("source") String str, @Query("fans_number") Integer num, @Query("optional_group_types") String str2, @Query("entry_conv_id") String str3, @Query(Scene.SCENE_SERVICE) Integer num2);

    @FormUrlEncoded
    @POST("im/group/invite/fans_list/remove")
    Observable<BaseResponse> removeRecommendFansList(@Field("sec_uids") String str);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<CreatorFansGroupApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(642));

        public static CreatorFansGroupApi LIZ() {
            CreatorFansGroupApi value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
    }
}
