package com.ss.android.ugc.gamora.editor.sticker.read;

import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

/* loaded from: classes32.dex */
public final class ReadTextApi {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(767));

    public interface Api {
        @POST("/media/api/text/speech/invoke/")
        Observable<FetchTextAudioResponse> fetchTextAudio(@Query("req_text") String str, @Query("text_speaker") String str2, @Query("speech_rate") float f);
    }
}
