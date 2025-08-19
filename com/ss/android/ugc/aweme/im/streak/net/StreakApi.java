package com.ss.android.ugc.aweme.im.streak.net;

import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

/* loaded from: classes38.dex */
public interface StreakApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<StreakApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(193));
    }

    @POST("/aweme/v1/im/growth/consecutive_chat/send_push")
    Observable<JsonObject> postConsecutiveChatSendPush(@Body JsonObject jsonObject);

    @POST("/aweme/v1/im/growth/pet_elf/screenshot/save")
    Observable<BaseResponse> saveStreakPetScreenshotImage(@Body JsonObject jsonObject);
}
