package com.ss.android.ugc.aweme.method_trace;

import X.C0I25;
import X.C1258490ikG;
import X.C442250HFs;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.retrofit2.http.Url;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.UUID;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* loaded from: classes21.dex */
public final class MethodTraceLauncher {
    public static final String LIZ = UUID.randomUUID().toString();
    public static int LIZIZ = 0;
    public static C0I25 LIZJ;

    public static class BuildInfoStruct extends BaseResponse {

        @SerializedName("extra_info")
        public C1258490ikG a;
    }

    public interface GetMrIdApi {
        @GET
        ListenableFuture<BuildInfoStruct> getMrId(@Url String str);
    }

    public interface MethodTraceApi {
        @POST("/api/coco/coco_startup_method_trace")
        ListenableFuture<BaseResponse> postMethodTrace(@Body RequestBody requestBody);

        @POST("/api/coco/coco_startup_method_trace_v2")
        ListenableFuture<BaseResponse> postMethodTraceV2(@Body RequestBody requestBody);
    }

    public static boolean LIZ(Context context) {
        String strLIZ = C442250HFs.LIZIZ(context).LIZ("build_branch");
        String strLIZ2 = C442250HFs.LIZIZ(context).LIZ("target_branch");
        if (TextUtils.isEmpty(strLIZ) && TextUtils.isEmpty(strLIZ2)) {
            return false;
        }
        return true;
    }
}
