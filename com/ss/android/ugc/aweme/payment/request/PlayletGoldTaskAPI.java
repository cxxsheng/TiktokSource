package com.ss.android.ugc.aweme.payment.request;

import X.C0GAR;
import X.C0GAS;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;

/* loaded from: classes2.dex */
public interface PlayletGoldTaskAPI {
    @POST("/aweme/ug/lite/mini_series/original_task/done")
    Object doTaskDone(@Body JsonObject jsonObject, Continuation<? super C0GAS> continuation);

    @GET("/aweme/ug/lite/mini_series/original_task/get")
    Object getTaskConfig(@Query("enter_from") String str, @Query("inspire_type") int i, @Query(Scene.SCENE_SERVICE) String str2, Continuation<? super C0GAR> continuation);
}
