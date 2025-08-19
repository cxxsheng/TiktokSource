package com.ss.android.ugc.aweme.profile.panda.network;

import X.C0GB4;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse;
import com.ss.android.ugc.aweme.profile.panda.network.response.OrderCenterSubtitleResponse;
import com.ss.android.ugc.aweme.profile.panda.network.response.OrderGuideResponse;
import com.ss.android.ugc.aweme.profile.presenter.UserResponse;
import com.ss.android.ugc.aweme.profile.tab.api.data.WeakPostAwemeList;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public interface IPandaNetUrl {
    @GET("/aweme/v1/aweme/listcollection/")
    Object fetchCollectVideoList(@MaxLength int i, @QueryMap Map<String, String> map, Continuation<? super FeedItemList> continuation);

    @GET("/aweme/v1/aweme/favorite/")
    Object fetchFavoriteList(@MaxLength int i, @QueryMap Map<String, String> map, Continuation<? super FeedItemList> continuation);

    @GET("/aweme/v1/aweme/weak/post/")
    Object fetchWeakPost(@QueryMap Map<String, String> map, Continuation<? super WeakPostAwemeList> continuation);

    @GET("/aweme/v1/combine/mix_list/")
    Object getCombineMixList(@QueryMap Map<String, String> map, Continuation<? super CombineMixListResponse> continuation);

    @GET("/aweme/v1/mentioned/list/")
    Object getMentionedData(@QueryMap Map<String, String> map, Continuation<? super FeedItemList> continuation);

    @GET("/aweme/v1/user/profile/self/")
    Object getMyUser(@QueryMap Map<String, String> map, Continuation<? super UserResponse> continuation);

    @POST("/aweme/v1/order/tool_bar")
    Object getOrderCenterGuideInfo(@Body C0GB4 c0gb4, Continuation<? super OrderGuideResponse> continuation);

    @GET("/aweme/v1/order/entrance/sidebar/sub_title")
    Object getOrderCenterSubtitleInfo(Continuation<? super OrderCenterSubtitleResponse> continuation);

    @GET("/aweme/v1/user/profile/other/")
    Object getOtherUser(@QueryMap Map<String, String> map, Continuation<? super UserResponse> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/profile/record/")
    Object recordEnterProfile(@Field(Scene.SCENE_SERVICE) String str, @FieldMap Map<String, Object> map, @Header("x-tt-request-tag") String str2, Continuation<? super BaseResponse> continuation);
}
