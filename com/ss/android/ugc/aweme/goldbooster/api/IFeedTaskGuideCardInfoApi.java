package com.ss.android.ugc.aweme.goldbooster.api;

import X.C1139710feg;
import X.C1146680fpv;
import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;

/* loaded from: classes19.dex */
public interface IFeedTaskGuideCardInfoApi {
    @GET("/aweme/ug/lite/feed/task_card")
    Observable<C1139710feg<C1146680fpv>> getTaskGuideCardInfo();
}
