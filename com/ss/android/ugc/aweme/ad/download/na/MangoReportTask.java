package com.ss.android.ugc.aweme.ad.download.na;

import X.C08EM;
import Y.AConsumerS92S0100000_4;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class MangoReportTask {
    public static final Api LIZ;

    public interface Api {
        @FormUrlEncoded
        @POST("/polaris/task/do_action")
        Observable<C08EM> completeMangoTasks(@Query("group") String str, @Query("task_id") String str2, @Field("token") String str3, @Field("unique_id") String str4, @Field("group") String str5, @Field("task_id") String str6);
    }

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://polaris.zijieapi.com").create(Api.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (Api) objCreate;
    }

    @JvmStatic
    public static final void LIZ(String str, String str2, String str3, String str4) {
        LIZ.completeMangoTasks(str3, str4, str, str2, str3, str4).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(162), 7), new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(163), 7));
    }
}
