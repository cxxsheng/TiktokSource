package com.bytedance.libcore.network;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.Multipart;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Part;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.google.gson.Gson;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* loaded from: classes21.dex */
public interface IFeedbackApi {
    public static final Companion LIZ = Companion.LIZ;

    @Headers({"Content-Type: application/json"})
    @POST("/perf/api/v1/feedback")
    Call<String> feedback(@Body RequestBody requestBody, @HeaderList List<Header> list);

    @Multipart
    @POST("/storage/api/v1/memory")
    Call<String> memory(@Part MultipartBody.Part part, @HeaderList List<Header> list);

    @POST("/perf/api/v1/monitor")
    Observable<String> post(@Body TypedOutput typedOutput, @MaxLength int i, @HeaderList List<Header> list);

    @Headers({"Content-Type: application/json"})
    @POST("/metrics/api/v1/feedback")
    Call<String> requestNlp(@Body RequestBody requestBody, @HeaderList List<Header> list);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ;
        public static final /* synthetic */ KProperty<Object>[] LIZIZ;
        public static final Gson LIZJ;
        public static final Lazy<IFeedbackApi> LIZLLL;

        static {
            PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(Companion.class), "api", "getApi()Lcom/bytedance/libcore/network/IFeedbackApi;");
            Reflection.property1(propertyReference1Impl);
            LIZIZ = new KProperty[]{propertyReference1Impl};
            LIZ = new Companion();
            LIZJ = new Gson();
            LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(140));
        }
    }
}
