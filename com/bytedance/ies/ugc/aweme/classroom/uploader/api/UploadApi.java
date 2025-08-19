package com.bytedance.ies.ugc.aweme.classroom.uploader.api;

import X.C0X0O;
import X.C21328218Rx;
import X.InterfaceC859530Xgy;
import com.bytedance.ies.ugc.aweme.classroom.api.ClassroomApiResponse;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Reflection;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes14.dex */
public final class UploadApi {
    public static final UploaderApi LIZ = (UploaderApi) ((InterfaceC859530Xgy) C0X0O.LIZLLL(Reflection.getOrCreateKotlinClass(InterfaceC859530Xgy.class))).create(UploaderApi.class);

    public interface UploaderApi {
        @GET("/ep/aweme/auth/imagex_upload")
        Object getImageXUploadTokenRequest(@Query("service_id") String str, Continuation<? super ClassroomApiResponse<GetImageXUploadTokenResponse>> continuation);

        @GET("/ep/aweme/auth/video_upload")
        Object getVideoUploadToken(Continuation<? super ClassroomApiResponse<C21328218Rx>> continuation);
    }
}
