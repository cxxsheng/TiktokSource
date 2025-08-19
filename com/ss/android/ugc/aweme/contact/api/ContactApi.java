package com.ss.android.ugc.aweme.contact.api;

import bolts.Task;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.contact.api.bean.FetchUserMobileKeyResponse;
import com.ss.android.ugc.aweme.contact.bean.ContactFriendList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface ContactApi {
    @GET("/aweme/v1/user/contact/")
    Task<ContactFriendList<User>> queryContactsFriends(@Query("cursor") int i, @Query("count") int i2, @Query("type") int i3, @Query("sort_type") int i4);

    @GET("/aweme/v1/contact/mkey/")
    Observable<FetchUserMobileKeyResponse> queryUserMobileKey(@Query("address_book_access") int i, @Query("uid") String str);

    @FormUrlEncoded
    @POST("/aweme/v1/contact/dislike/")
    Observable<BaseResponse> removeContactFriend(@Field("user_id") String str);

    /* renamed from: com.ss.android.ugc.aweme.contact.api.ContactApi$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static ContactApi instance() {
            return (ContactApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(ContactApi.class);
        }
    }
}
