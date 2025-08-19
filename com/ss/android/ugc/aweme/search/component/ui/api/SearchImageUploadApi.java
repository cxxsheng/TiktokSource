package com.ss.android.ugc.aweme.search.component.ui.api;

import X.C1201480hGJ;
import bolts.Task;
import com.bytedance.retrofit2.http.Part;
import com.bytedance.retrofit2.http.Priority;
import com.bytedance.retrofit2.mime.TypedOutput;
import retrofit2.http.Multipart;
import retrofit2.http.POST;

/* loaded from: classes20.dex */
public interface SearchImageUploadApi {
    @POST("/aweme/v1/search/ai_vision/image/upload/")
    @Priority(3)
    @Multipart
    Task<C1201480hGJ> uploadImage(@Part("image") TypedOutput typedOutput, @Part("image_height") int i, @Part("image_width") int i2);
}
