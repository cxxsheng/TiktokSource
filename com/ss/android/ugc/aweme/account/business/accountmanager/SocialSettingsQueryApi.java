package com.ss.android.ugc.aweme.account.business.accountmanager;

import io.reactivex.Observable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface SocialSettingsQueryApi {
    @GET("/aweme/v1/social/settings/query/")
    Observable<SocialSettingsQueryData> request(@Query("setting_keys") String str);
}
