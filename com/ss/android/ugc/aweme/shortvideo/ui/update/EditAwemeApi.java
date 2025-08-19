package com.ss.android.ugc.aweme.shortvideo.ui.update;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import java.util.LinkedHashMap;

/* loaded from: classes11.dex */
public interface EditAwemeApi {
    @FormUrlEncoded
    @POST("/aweme/v1/edit/aweme/")
    Call<CreateAwemeResponse> editAweme(@FieldMap LinkedHashMap<String, String> linkedHashMap);
}
