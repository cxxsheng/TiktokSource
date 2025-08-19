package com.ss.android.ugc.aweme.goldbooster.api;

import X.C1017903ri;
import X.C1139710feg;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface IGuideStatusApi {
    @GET("/aweme/ug/lite/v1/innovation/update_newbie/guide_status")
    Observable<C1139710feg<C1017903ri>> getGuideStatus(@Query("task_id") Integer num, @Query("task_clean_limit") Integer num2);
}
