package com.ss.android.ugc.aweme.im.business.chat.feature.audio;

import X.C1751430vZK;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import retrofit2.http.Body;

/* loaded from: classes29.dex */
public interface AudioToTextApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<AudioToTextApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(307));
    }

    @Headers({"Content-Type:application/json; charset=utf-8"})
    @POST("im/message/audio/recognition/")
    Observable<VoiceRecognitionResponse> recognitionVoice(@Body C1751430vZK c1751430vZK);
}
