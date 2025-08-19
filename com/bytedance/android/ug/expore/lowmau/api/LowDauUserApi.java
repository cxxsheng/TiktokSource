package com.bytedance.android.ug.expore.lowmau.api;

import X.C1122210fCS;
import X.C409180FuL;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes19.dex */
public interface LowDauUserApi {
    @FormUrlEncoded
    @POST("/aweme/ug/survey/submit")
    Observable<C409180FuL<C1122210fCS>> getQuestionAward(@Field("token") String str, @Field("item_id") String str2, @Field("ug_id") String str3, @Field("task_id") String str4);
}
