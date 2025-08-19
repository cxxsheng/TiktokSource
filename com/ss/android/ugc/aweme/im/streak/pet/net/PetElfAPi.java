package com.ss.android.ugc.aweme.im.streak.pet.net;

import X.C1746650vRc;
import X.C972130bIO;
import X.C972150bIQ;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import org.json.JSONArray;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes17.dex */
public interface PetElfAPi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<PetElfAPi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(716));
    }

    @GET("/aweme/v1/im_communication/flame_achieve/get/")
    Observable<JsonObject> getFlameAchieveInfo(@Query("conversation_short_id") long j, @Query("need_pet_elf") Boolean bool, @Query("widget_info") String str, @Query("need_data_list") JSONArray jSONArray, @Query("need_pet_space") Boolean bool2);

    @GET("/aweme/v1/im_communication/pet_elf/invite_card/get/")
    Observable<JsonObject> getInviteCardInfo(@Query("conv_short_id") long j);

    @POST("/aweme/v1/im_communication/pet_elf/invite_card/operation/")
    Observable<BaseResponse> invitePetElf(@Body C1746650vRc c1746650vRc);

    @POST("/aweme/v1/im/growth/pet_elf/space/conf/set")
    Observable<BaseResponse> petSpaceConfSet(@Body C972150bIQ c972150bIQ);

    @POST("/aweme/v1/im/growth/consistency/report/")
    Object postConsistencyReport(@Body C972130bIO c972130bIO, Continuation<? super ConsistencyCheckResponse> continuation);

    @POST("/aweme/v1/im_communication/pet_elf/conf/set/")
    Observable<BaseResponse> postQuitPetElf(@Body JsonObject jsonObject);
}
