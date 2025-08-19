package com.ss.android.ugc.aweme.im.share.bullet;

import X.C967160bAN;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import retrofit2.http.Body;

/* loaded from: classes26.dex */
public interface IIMBulletApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<IIMBulletApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(321));
    }

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST("/aweme/v1/im/bullet/msg_vo/")
    Observable<BulletContentModel> fetchBulletContent(@Body C967160bAN c967160bAN);
}
