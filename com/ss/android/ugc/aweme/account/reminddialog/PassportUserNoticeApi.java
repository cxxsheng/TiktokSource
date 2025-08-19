package com.ss.android.ugc.aweme.account.reminddialog;

import X.C803070VVm;
import io.reactivex.Single;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes13.dex */
public interface PassportUserNoticeApi {
    @GET("/safe_info/user/passport/notice/")
    Single<C803070VVm> safeInfoUserNotice(@Query("adolescent_model") String str);
}
