package com.ss.android.ugc.aweme.privatestatussetting.privacysettingdialog;

import X.C024C;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface PublishPermissionApi {
    public static final C024C LIZ = C024C.LIZ;

    @GET("aweme/v1/dontshare/list/")
    Observable<ExcludeUserResponse> getExcludeUserList(@Query("is_digest") int i, @Query("aweme_id") String str);
}
