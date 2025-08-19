package com.ss.android.ugc.aweme.account.business.subaccount;

import X.C0VGO;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes13.dex */
public interface SubAccountInfoPreCheckApi {
    public static final C0VGO LIZ = C0VGO.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/profile/params/check/")
    Observable<PreCheckSubAccountUserInfo> preCheckSubAccountUserInfo(@FieldMap Map<String, String> map);
}
