package com.ss.android.ugc.aweme.teen.commonfeed.flashmob;

import X.C412130Fz6;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface FlashMobDetailApi {
    public static final C412130Fz6 LIZ = C412130Fz6.LIZ;

    @FormUrlEncoded
    @POST("/aweme/v1/minor/creation/resource/detail/")
    Observable<CreationResourceDetailResponse> getCreationResourceDetail(@Field("resource_id") String str, @Field("page_token") String str2);
}
