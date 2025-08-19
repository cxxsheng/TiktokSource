package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.presenter;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface ButtonRequestAPI {
    @FormUrlEncoded
    @POST
    Observable<ButtonClickResponse> doRequest(@Url String str, @Field("sec_uid") String str2, @Field("activity_id") String str3, @Field("aid") String str4);
}
