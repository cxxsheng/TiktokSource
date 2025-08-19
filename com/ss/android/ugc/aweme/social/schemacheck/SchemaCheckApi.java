package com.ss.android.ugc.aweme.social.schemacheck;

import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Single;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

/* loaded from: classes44.dex */
public interface SchemaCheckApi {
    public static final Companion Companion = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<SchemaCheckApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(614));
    }

    @POST("/aweme/v1/creation/schema/check/")
    Single<Response> check(@Body JsonObject jsonObject);

    public static final class Response extends BaseResponse {

        @SerializedName("result")
        public final String a;

        public final String LJJLIIIJLJLI() {
            return this.a;
        }
    }
}
