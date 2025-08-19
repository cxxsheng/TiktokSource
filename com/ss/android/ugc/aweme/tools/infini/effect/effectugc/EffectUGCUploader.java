package com.ss.android.ugc.aweme.tools.infini.effect.effectugc;

import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.shortvideo.UploadCustomizedPropConfig;
import defpackage.EffectUGCIDRequestModel;
import defpackage.EffectUGCIDResp;
import io.reactivex.Observable;

/* loaded from: classes2.dex */
public final class EffectUGCUploader {
    public static UploadCustomizedPropConfig LIZ;

    public interface EffectUGCApi {
        @POST("/effect/api/effectugc/add")
        Observable<EffectUGCIDResp> requestEffectUGCId(@Body EffectUGCIDRequestModel effectUGCIDRequestModel);
    }
}
