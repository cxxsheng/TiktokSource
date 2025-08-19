package com.ss.android.ugc.aweme.image_template.api;

import X.C1342220kvJ;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.image_template.model.ImageTemplateDetailListModel;

/* loaded from: classes2.dex */
public final class ImageTemplateDetailAPi {
    public static final String LIZ = Api.LIZIZ;
    public static final int LIZIZ = 10;

    public interface ImageTempDetail {
        @GET("/aweme/v1/image/template/detail/")
        ListenableFuture<C1342220kvJ> getImageTempDetail(@Query("template_id") String str);

        @GET("/aweme/v1/image/template/aweme/")
        ListenableFuture<ImageTemplateDetailListModel> getImageTempDetailList(@Query("template_id") String str, @Query("cursor") long j, @Query("count") int i);
    }
}
