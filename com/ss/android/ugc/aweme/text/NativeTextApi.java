package com.ss.android.ugc.aweme.text;

import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelResp;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import io.reactivex.Observable;
import java.util.Map;
import retrofit2.http.FormUrlEncoded;

/* loaded from: classes24.dex */
public interface NativeTextApi {
    @FormUrlEncoded
    @POST("/aweme/v1/gen/pic_from_text/")
    Observable<NativeTextResponse> fetch(@Field("text") String str, @FieldMap Map<String, String> map, @Field("time_zone") String str2, @Field("width") int i, @Field("height") int i2);

    @POST("/templates/panel/v2")
    Observable<GenericTemplatePanelResp> requestPanel(@Body TemplateRequestModel templateRequestModel);
}
