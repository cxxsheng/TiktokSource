package com.ss.android.ugc.aweme.shortvideo.recordrule.api;

import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface RecordRuleRequestApi$AlertApi {
    @GET("/aweme/v3/user/punish/count/")
    Observable<RecordRuleResponse> getUserPublishCount();
}
