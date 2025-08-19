package com.ss.android.ugc.aweme.privacy.commonpanel;

import X.C1316330kFY;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.friends.friendlist.RelationList;
import com.ss.android.ugc.aweme.privacy.model.DontShareAndRelationListBean;
import com.ss.android.ugc.aweme.privacy.model.PartSeeListBean;
import io.reactivex.Observable;

/* loaded from: classes22.dex */
public interface CommonPanelApi {
    public static final C1316330kFY LIZ = C1316330kFY.LIZ;

    @GET("/aweme/v1/user_status/dont_share_and_relation_list/")
    Observable<DontShareAndRelationListBean> getDontShareAndRelationList(@Query("aweme_id") String str);

    @GET("aweme/v1/dontshare/list/")
    Observable<ExcludeUserResponse> getExcludeUserList(@Query("is_digest") int i, @Query("aweme_id") String str);

    @GET("aweme/v1/partsee/list/")
    Observable<PartSeeListBean> getNewPartSeeList(@Query(Scene.SCENE_SERVICE) int i, @Query("aweme_id") String str, @Query("dont_need_conv") Boolean bool);

    @GET("/aweme/v1/relation/list/")
    Observable<RelationList> getRelationList(@retrofit2.http.Query("relation_type") String str, @retrofit2.http.Query("request_source") String str2);

    @GET("/aweme/v1/user/follower/list/")
    Observable<FollowerItemList> queryFollowerList(@Query("user_id") String str, @Query("sec_user_id") String str2, @Query("max_time") long j, @Query("count") int i, @Query("offset") int i2, @Query("source_type") int i3, @Query("address_book_access") int i4, @Query("gps_access") int i5, @Query("vcd_count") int i6, @Query("store_page") String str3);
}
