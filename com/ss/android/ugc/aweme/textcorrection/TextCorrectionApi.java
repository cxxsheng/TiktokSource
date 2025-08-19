package com.ss.android.ugc.aweme.textcorrection;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

/* loaded from: classes24.dex */
public interface TextCorrectionApi {
    @FormUrlEncoded
    @POST("/aweme/v3/text/error/correction/")
    Observable<TextCorrectionResponse> getErrorText(@Field("texts") String str, @Field("version") String str2, @Field("scene_type") int i);

    @FormUrlEncoded
    @POST("/data/ai/userIgnore/")
    Observable<BaseResponse> setIgnoreText(@Field("offset") int i, @Field("source_text") String str);
}
