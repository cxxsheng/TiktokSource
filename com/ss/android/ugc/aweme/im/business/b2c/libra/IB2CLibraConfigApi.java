package com.ss.android.ugc.aweme.im.business.b2c.libra;

import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import retrofit2.http.Query;

/* loaded from: classes31.dex */
public interface IB2CLibraConfigApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<IB2CLibraConfigApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(326));
    }

    @GET("/aweme/v1/im/platform/service/libra_config")
    Observable<GetServiceLibraConfigResponse> getServiceLibraConfig(@Query("config_scene") String str);
}
