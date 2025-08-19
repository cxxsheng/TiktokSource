package com.ss.android.ugc.aweme.dsp.common.api;

import X.C2198161Atn;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.ss.android.ugc.aweme.apibean.DislikeRequest;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.share.MediaMappingParam;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.ClipMappingResponse;
import io.reactivex.Observable;

/* loaded from: classes18.dex */
public interface LunaApi {
    public static final C2198161Atn LIZ = C2198161Atn.LIZ;

    @POST("/luna/dislike")
    Observable<BaseResponse> dislike(@Body DislikeRequest dislikeRequest);

    @POST("/luna/media_mapping")
    Observable<ClipMappingResponse> mediaMapping(@Body MediaMappingParam mediaMappingParam);
}
