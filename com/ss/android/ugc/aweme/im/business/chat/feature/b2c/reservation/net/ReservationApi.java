package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation.net;

import X.C20585215a3;
import X.C20585415a5;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes38.dex */
public interface ReservationApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<ReservationApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(132));
    }

    @POST("/aweme/v1/saiyan/im/user/code/send/")
    Observable<BaseResponse> sendSms(@Body C20585415a5 c20585415a5);

    @POST("/aweme/v1/saiyan/im/user/phone/submit/")
    Observable<PhoneSubmitResponse> submitAcbPhone(@Body C20585215a3 c20585215a3);

    @POST("/aweme/v1/saiyan/im/save/card/clue/")
    Observable<BaseResponse> submitCard(@Body JsonObject jsonObject);

    @POST("/aweme/v1/saiyan/im/phone/send/")
    Observable<BaseResponse> submitTextPhone(@Body JsonObject jsonObject);
}
