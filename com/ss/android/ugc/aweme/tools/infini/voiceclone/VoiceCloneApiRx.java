package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import X.C2238021Cbt;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes44.dex */
public interface VoiceCloneApiRx {
    public static final C2238021Cbt LIZ = C2238021Cbt.LIZ;

    @POST("/media/api/text/speech/clone")
    Observable<VoiceCloneResponse> requestVoiceClone(@Body VoiceCloneRequestBody voiceCloneRequestBody);

    @POST("/media/api/text/speech/clone")
    Call<VoiceCloneResponse> requestVoiceCloneSync(@Body VoiceCloneRequestBody voiceCloneRequestBody);
}
