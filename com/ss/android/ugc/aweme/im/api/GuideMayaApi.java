package com.ss.android.ugc.aweme.im.api;

import X.C269890AbA;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

/* loaded from: classes38.dex */
public interface GuideMayaApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<GuideMayaApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(130));
    }

    @POST("/aweme/v1/im/service/maya/misc/")
    Observable<GuideMayaMiscResponse> guideMayaMisc(@Body JsonObject jsonObject);

    @POST("/aweme/v1/im/service/maya/do_attracting_traffic/")
    Observable<BaseResponse> uploadTask(@Body C269890AbA c269890AbA);
}
