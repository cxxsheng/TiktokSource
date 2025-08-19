package com.ss.android.ugc.aweme.campaign_impl.cross_diversion.api;

import X.C01UN;
import X.C543570LDk;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public interface CrossDiversionApi {
    @FormUrlEncoded
    @POST("/aweme/growth/diversion/double_check/")
    Observable<C01UN<C543570LDk>> doubleCheck(@Field("scene_id") String str, @Field("diversion_token") String str2);
}
