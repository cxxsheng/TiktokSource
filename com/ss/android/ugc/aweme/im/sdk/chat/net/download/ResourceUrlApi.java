package com.ss.android.ugc.aweme.im.sdk.chat.net.download;

import X.C01L4;
import X.C364301Mw;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.im.service.Cacheable;
import com.ss.android.ugc.aweme.im.service.netapi.BatchResourceUrlResponse;
import com.ss.android.ugc.aweme.im.service.netapi.ResourceUrlResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public interface ResourceUrlApi {
    public static final Companion LIZ = Companion.LIZ;

    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.net.download.ResourceUrlApi$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        static {
            Companion companion = ResourceUrlApi.LIZ;
        }

        public static ResourceUrlApi getApi() {
            ResourceUrlApi.LIZ.getClass();
            return Companion.LIZ();
        }
    }

    @POST("/aweme/privacy/batch_build_image/")
    Observable<BatchResourceUrlResponse> batchBuildUrlListForOid(@Body C364301Mw c364301Mw);

    @POST("/aweme/privacy/batch_convert_file/")
    Observable<BatchResourceUrlResponse> batchGetNewFileUrl(@Body C01L4 c01l4);

    @POST("/aweme/privacy/batch_convert_image/")
    Observable<BatchResourceUrlResponse> batchGetNewImageUrl(@Body C01L4 c01l4);

    @Cacheable(cacheTime = 604800)
    @GET("/aweme/privacy/build_privacy_image/")
    Observable<ResourceUrlResponse> buildUrlListForOid(@Query("uri") String str, @Query("format") String str2, @Query("image_expire_second") long j);

    @GET("/aweme/privacy/build_privacy_image/")
    Observable<ResourceUrlResponse> buildUrlListForOid(@Query("uri") String str, @Query("format") String str2, @Query("image_expire_second") long j, @Query("tpl") String str3);

    @GET("/aweme/privacy/convert_privacy_file/")
    Observable<ResourceUrlResponse> getNewFileUrl(@Query("url") String str, @Query("file_expire_second") long j);

    @GET("/aweme/privacy/convert_privacy_image/")
    Observable<ResourceUrlResponse> getNewImageUrl(@Query("url") String str, @Query("image_expire_second") long j);

    /* loaded from: classes5.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<String> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(245));
        public static final Lazy<ResourceUrlApi> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(246));

        public static ResourceUrlApi LIZ() {
            ResourceUrlApi value = LIZJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
    }
}
