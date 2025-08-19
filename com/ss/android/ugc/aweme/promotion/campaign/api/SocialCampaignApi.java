package com.ss.android.ugc.aweme.promotion.campaign.api;

import X.C1105670elm;
import X.C959820ayX;
import com.ss.android.ugc.aweme.promotion.campaign.bean.FamiliarActivityTriggerParam;
import com.ss.android.ugc.aweme.promotion.campaign.bean.FamiliarActivityTriggerResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* loaded from: classes19.dex */
public final class SocialCampaignApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS323S0000000_25.get$arr$(401));

    public interface ApiInterface {
        @Headers({"Content-Type:application/json; charset=utf-8"})
        @POST("/aweme/v1/fpp/trigger/")
        Observable<FamiliarActivityTriggerResponse> familiarActivityTrigger(@Body C959820ayX c959820ayX);
    }

    public static Observable LIZ(FamiliarActivityTriggerParam params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ApiInterface apiInterface = (ApiInterface) LIZ.getValue();
        String activityId = params.getActivityId();
        String topic = params.getTopic();
        String taskToken = params.getTaskToken();
        String toUserId = params.getToUserId();
        boolean z = true;
        if (params.isSecret() != 1) {
            z = false;
        }
        return apiInterface.familiarActivityTrigger(new C959820ayX(activityId, topic, new C1105670elm(taskToken, toUserId, z, params.getItemId(), null, params.getEnterFrom())));
    }
}
