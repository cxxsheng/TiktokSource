package com.ss.android.ugc.aweme.contact.synccontactnames.model;

import X.C102J;
import X.C411760FyV;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.UserLiteStruct;
import io.reactivex.Observable;
import java.util.List;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes33.dex */
public interface SyncContactFriendNamesApi {
    public static final C102J LIZ = C102J.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/user/unremark/contact/")
    Observable<NotRemarkFriendsListResponse> getNotRemarkFriendsList(@Query("address_book_access") int i, @Field("user_id") long j);

    @POST("/aweme/v1/user/multi/remark/name/")
    Observable<SetFriendRemarksResponse> setContactFriendRemarks(@Body C411760FyV c411760FyV);

    public static final class NotRemarkFriendsListResponse extends BaseResponse {

        @SerializedName("user_list")
        public List<UserLiteStruct> a;

        public final List<UserLiteStruct> getUserList() {
            return this.a;
        }

        public final void setUserList(List<UserLiteStruct> list) {
            this.a = list;
        }
    }

    public static final class SetFriendRemarksResponse extends BaseResponse {

        @SerializedName("fail_uids")
        public List<String> a;

        @SerializedName("biz_fail_uids")
        public List<String> b;

        public final List<String> LJJLIIIJLJLI() {
            return this.b;
        }

        public final List<String> LJJLIIIJLLLLLLLZ() {
            return this.a;
        }

        public final void LJJLIIJ(List<String> list) {
            this.b = list;
        }

        public final void LJJLJ(List<String> list) {
            this.a = list;
        }
    }
}
