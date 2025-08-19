package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.vc;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.google.gson.JsonObject;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* loaded from: classes32.dex */
public final class VoiceConversionApi {
    public static final /* synthetic */ int LIZ = 0;

    public interface Api {
        @POST("/internal/api/v1/vc")
        Call<VCAudioResponse> downloadVoiceConversion(@Body JsonObject jsonObject, @ExtraInfo Object obj);
    }
}
