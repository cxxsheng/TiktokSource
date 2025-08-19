package com.ss.android.ugc.aweme.following.qa.profile;

import X.C21538519Au;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes40.dex */
public interface QACardSubTitleApi {
    public static final C21538519Au LIZ = C21538519Au.LIZ;

    @GET("/aweme/v1/question/center/card/entrance/info/")
    Observable<QASubTitleResponse> getEntranceSubTitle(@Query("to_uid") String str);
}
