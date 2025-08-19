package com.ss.android.ugc.aweme.specact.pendant;

import X.C421101de;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface TaskReportAPI {
    @FormUrlEncoded
    @POST("/pineapple/task/do_action/")
    Observable<C421101de> report(@Field("token") String str, @Field(MiPushMessage.KEY_EXTRA) String str2);
}
