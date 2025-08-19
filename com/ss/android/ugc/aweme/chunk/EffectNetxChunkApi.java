package com.ss.android.ugc.aweme.chunk;

import X.C1290650ja8;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Streaming;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

/* loaded from: classes17.dex */
public interface EffectNetxChunkApi {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<EffectNetxChunkApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(399));
    }

    @POST("/aweme/v1/ai/stream/chat/")
    @Streaming
    Observable<C1290650ja8> fetchAIStreamChatChunk(@Header("x-nx-chunk") String str, @Header("Use-Fall-Stream") boolean z, @Body Map<String, Object> map);
}
