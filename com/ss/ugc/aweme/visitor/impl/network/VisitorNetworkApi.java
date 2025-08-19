package com.ss.ugc.aweme.visitor.impl.network;

import X.C407470Fra;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.teen.api.ITeenRetrofitFactoryService;
import com.ss.ugc.aweme.visitor.impl.ui.model.DiggAwemeListResponse;
import com.ss.ugc.aweme.visitor.impl.ui.model.FollowAuthorListResponse;
import com.ss.ugc.aweme.visitor.impl.ui.model.UserProfileInfoResponse;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public interface VisitorNetworkApi {
    public static final Companion LIZ = Companion.LIZJ;

    public static final class Companion implements VisitorNetworkApi {
        public static final /* synthetic */ Companion LIZJ = new Companion();
        public final /* synthetic */ VisitorNetworkApi LIZIZ = (VisitorNetworkApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addInterceptor(ITeenRetrofitFactoryService.ApiMonitorIntercept.b).build().create(VisitorNetworkApi.class);

        @Override // com.ss.ugc.aweme.visitor.impl.network.VisitorNetworkApi
        @POST("/aweme/v1/guest/clear/")
        public Observable<BaseResponse> clear() {
            return this.LIZIZ.clear();
        }

        @Override // com.ss.ugc.aweme.visitor.impl.network.VisitorNetworkApi
        @FormUrlEncoded
        @POST("/aweme/v1/guest/item/like/")
        public Observable<BaseResponse> digg(@Field("channel_id") String channelId, @Field("item_id") String itemId, @Field("is_cancel") int i, @Field("aweme_type") int i2) {
            Intrinsics.checkNotNullParameter(channelId, "channelId");
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            return this.LIZIZ.digg(channelId, itemId, i, i2);
        }

        @Override // com.ss.ugc.aweme.visitor.impl.network.VisitorNetworkApi
        @FormUrlEncoded
        @POST("/aweme/v1/guest/item/like_list/")
        public Observable<DiggAwemeListResponse> fetchDiggAwemeList(@Field("page_token") String pageToken, @Field("page_size") int i) {
            Intrinsics.checkNotNullParameter(pageToken, "pageToken");
            return this.LIZIZ.fetchDiggAwemeList(pageToken, i);
        }

        @Override // com.ss.ugc.aweme.visitor.impl.network.VisitorNetworkApi
        @FormUrlEncoded
        @POST("/aweme/v1/guest/author/follow_list/")
        public Observable<FollowAuthorListResponse> fetchFollowAuthorList(@Field("page_token") String pageToken, @Field("page_size") int i) {
            Intrinsics.checkNotNullParameter(pageToken, "pageToken");
            return this.LIZIZ.fetchFollowAuthorList(pageToken, i);
        }

        @Override // com.ss.ugc.aweme.visitor.impl.network.VisitorNetworkApi
        @POST("/aweme/v1/guest/user/profile/")
        public Observable<UserProfileInfoResponse> fetchUserProfileInfo() {
            return this.LIZIZ.fetchUserProfileInfo();
        }

        @Override // com.ss.ugc.aweme.visitor.impl.network.VisitorNetworkApi
        @FormUrlEncoded
        @POST("/aweme/v1/guest/author/follow/")
        public Observable<BaseResponse> follow(@Field("channel_id") String channelId, @Field("sec_user_id") String secUid, @Field("is_cancel") int i) {
            Intrinsics.checkNotNullParameter(channelId, "channelId");
            Intrinsics.checkNotNullParameter(secUid, "secUid");
            return this.LIZIZ.follow(channelId, secUid, i);
        }

        @Override // com.ss.ugc.aweme.visitor.impl.network.VisitorNetworkApi
        @FormUrlEncoded
        @POST("/aweme/v1/guest/follow/feed/")
        public Observable<FollowFeedResponse> followFeed(@Field("page_token") String pageToken, @Field("page_size") int i) {
            Intrinsics.checkNotNullParameter(pageToken, "pageToken");
            return this.LIZIZ.followFeed(pageToken, i);
        }
    }

    @POST("/aweme/v1/guest/clear/")
    Observable<BaseResponse> clear();

    @FormUrlEncoded
    @POST("/aweme/v1/guest/item/like/")
    Observable<BaseResponse> digg(@Field("channel_id") String str, @Field("item_id") String str2, @Field("is_cancel") int i, @Field("aweme_type") int i2);

    @FormUrlEncoded
    @POST("/aweme/v1/guest/item/like_list/")
    Observable<DiggAwemeListResponse> fetchDiggAwemeList(@Field("page_token") String str, @Field("page_size") int i);

    @FormUrlEncoded
    @POST("/aweme/v1/guest/author/follow_list/")
    Observable<FollowAuthorListResponse> fetchFollowAuthorList(@Field("page_token") String str, @Field("page_size") int i);

    @POST("/aweme/v1/guest/user/profile/")
    Observable<UserProfileInfoResponse> fetchUserProfileInfo();

    @FormUrlEncoded
    @POST("/aweme/v1/guest/author/follow/")
    Observable<BaseResponse> follow(@Field("channel_id") String str, @Field("sec_user_id") String str2, @Field("is_cancel") int i);

    @FormUrlEncoded
    @POST("/aweme/v1/guest/follow/feed/")
    Observable<FollowFeedResponse> followFeed(@Field("page_token") String str, @Field("page_size") int i);

    public static final class FollowFeedResponse extends BaseResponse {

        @SerializedName("data")
        public final C407470Fra a;

        @SerializedName("log_pb")
        public final LogPbBean b;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FollowFeedResponse)) {
                return false;
            }
            FollowFeedResponse followFeedResponse = (FollowFeedResponse) obj;
            return Intrinsics.areEqual(this.a, followFeedResponse.a) && Intrinsics.areEqual(this.b, followFeedResponse.b);
        }

        public final int hashCode() {
            C407470Fra c407470Fra = this.a;
            int iHashCode = (c407470Fra == null ? 0 : c407470Fra.hashCode()) * 31;
            LogPbBean logPbBean = this.b;
            return iHashCode + (logPbBean != null ? logPbBean.hashCode() : 0);
        }

        @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FollowFeedResponse(data=");
            sb.append(this.a);
            sb.append(", logPb=");
            sb.append(this.b);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final C407470Fra LJJLIIIJLJLI() {
            return this.a;
        }

        public final LogPbBean getLogPb() {
            return this.b;
        }

        public FollowFeedResponse() {
            this(null, null);
        }

        public FollowFeedResponse(C407470Fra c407470Fra, LogPbBean logPbBean) {
            this.a = c407470Fra;
            this.b = logPbBean;
        }
    }
}
