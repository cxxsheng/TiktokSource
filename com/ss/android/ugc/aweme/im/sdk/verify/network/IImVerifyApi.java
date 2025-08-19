package com.ss.android.ugc.aweme.im.sdk.verify.network;

import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public interface IImVerifyApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<IImVerifyApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(730));
    }

    @GET("aweme/v1/im/verify/face/ticket")
    Observable<VerifyTicketModel> fetchVerifyTicket();
}
