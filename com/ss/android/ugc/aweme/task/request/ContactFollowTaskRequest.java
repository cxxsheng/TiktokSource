package com.ss.android.ugc.aweme.task.request;

import X.C1104760ekJ;
import android.graphics.drawable.Drawable;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS201S1100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ContactFollowTaskRequest {
    public static final API LIZ = (API) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(API.class);

    public interface API {
        @GET("/aweme/ughun/incentive/query_task/")
        Observable<C1104760ekJ> getFollowTask(@Query("req_from") String str);
    }

    public static void LIZ(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
        ALambdaS201S1100000_25 aLambdaS201S1100000_25 = new ALambdaS201S1100000_25("address_book", (String) block, (Function1<? super Drawable, Unit>) 14);
        threadPoolUtils.getClass();
        ThreadPoolUtils.LIZJ(aLambdaS201S1100000_25);
    }
}
