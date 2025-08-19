package com.ss.android.ugc.aweme.tools.infini.im;

import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface ImNetWorkApi {
    @POST("/aweme/v1/im_communication/effect_game/report_played")
    Observable<BaseResponse> reportSocialEffectPlayed(@Query("effect_id") String str);
}
