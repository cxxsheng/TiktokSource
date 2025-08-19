package com.ss.android.ugc.aweme.setting.api;

import X.C820810W1s;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.GET;
import retrofit2.http.QueryMap;

/* loaded from: classes13.dex */
public interface PrivacySettingApi {
    public static final C820810W1s LIZ = C820810W1s.LIZ;

    @GET("/aweme/v1/user/private/settings/")
    Observable<PrivacySettingInfoResponse> getPrivateSettingInfo(@QueryMap Map<String, Boolean> map);
}
