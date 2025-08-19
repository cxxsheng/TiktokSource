package com.ss.android.ugc.aweme.bullet.transcode.net;

import bolts.Task;
import com.ss.android.ugc.aweme.search.model.TranscodingResponse;
import com.ss.android.ugc.aweme.search.model.WebFeedbackResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes43.dex */
public interface TranscodingApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/aweme/v1/search/transcoding")
    Task<TranscodingResponse> getTranscodingUrl(@Query("url") String str, @Query("alasrc") String str2);

    @GET("/aweme/v1/search/feedback/submit")
    Task<WebFeedbackResponse> requestFeedback(@Query("feedback_id") int i, @Query(MiPushMessage.KEY_CONTENT) String str);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<TranscodingApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(94));

        public static TranscodingApi LIZ() {
            TranscodingApi value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value;
        }
    }
}
