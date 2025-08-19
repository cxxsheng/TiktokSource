package com.ss.android.ugc.aweme.aigc.net;

import X.C0GF5;
import com.bytedance.retrofit2.http.Body;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.port.in.common.model.AIGCInspirationRecommendResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public interface AigcCoreNetInterface {
    public static final Companion LIZ = Companion.LIZ;

    @POST("/aweme/v1/ai/process/")
    Object aiProcess(@Body AigcProcessRequest aigcProcessRequest, Continuation<? super AigcProcessResponse> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/ai/common/generate/")
    Observable<C0GF5> aigcCommonGenerate(@Field("aigc_type") int i, @Field("param") String str, @Field("scene_id") String str2, @Field("task_id") String str3, @Field("event_tracking_info") String str4);

    @GET("/aweme/v1/ai/inspiration/recommend/")
    Object getAIGCInspirationRecommendResponse(@Query("required_main_part") String str, @Query("cursor") int i, @Query("count") int i2, @Query("creation_id") String str2, @Query("gender") String str3, @Query("sdk_version") String str4, Continuation<? super AIGCInspirationRecommendResponse> continuation);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<String> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(105));
        public static final Lazy<AigcCoreNetInterface> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(104));

        /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZ(java.lang.String r15, java.util.List<? extends com.ss.android.ugc.aweme.port.in.common.model.AiCreationMainPartEnum> r16, int r17, int r18, java.lang.String r19, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.port.in.common.model.AIGCInspirationRecommendResponse> r20) {
            /*
                r14 = this;
                r3 = r20
                boolean r0 = r3 instanceof com.ss.android.ugc.aweme.aigc.net.AigcCoreNetInterface$Companion$getAIGCInspirationRecommendResponse$1
                if (r0 == 0) goto L22
                r13 = r3
                com.ss.android.ugc.aweme.aigc.net.AigcCoreNetInterface$Companion$getAIGCInspirationRecommendResponse$1 r13 = (com.ss.android.ugc.aweme.aigc.net.AigcCoreNetInterface$Companion$getAIGCInspirationRecommendResponse$1) r13
                int r2 = r13.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L22
                int r2 = r2 - r1
                r13.label = r2
            L14:
                java.lang.Object r1 = r13.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r13.label
                r2 = 1
                if (r0 == 0) goto L30
                if (r0 != r2) goto L28
                goto L96
            L22:
                com.ss.android.ugc.aweme.aigc.net.AigcCoreNetInterface$Companion$getAIGCInspirationRecommendResponse$1 r13 = new com.ss.android.ugc.aweme.aigc.net.AigcCoreNetInterface$Companion$getAIGCInspirationRecommendResponse$1
                r13.<init>(r14, r3)
                goto L14
            L28:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L30:
                kotlin.ResultKt.throwOnFailure(r1)
                kotlin.Lazy<com.ss.android.ugc.aweme.aigc.net.AigcCoreNetInterface> r0 = com.ss.android.ugc.aweme.aigc.net.AigcCoreNetInterface.Companion.LIZJ     // Catch: java.lang.Throwable -> L9f
                java.lang.Object r6 = r0.getValue()     // Catch: java.lang.Throwable -> L9f
                com.ss.android.ugc.aweme.aigc.net.AigcCoreNetInterface r6 = (com.ss.android.ugc.aweme.aigc.net.AigcCoreNetInterface) r6     // Catch: java.lang.Throwable -> L9f
                X.0Tsv r0 = X.C2268221DjV.LIZ()     // Catch: java.lang.Throwable -> L9f
                X.0RSX r0 = r0.LJJLIIIJLJLI()     // Catch: java.lang.Throwable -> L9f
                com.google.gson.Gson r5 = r0.getGson()     // Catch: java.lang.Throwable -> L9f
                java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L9f
                r0 = 10
                r1 = r16
                int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)     // Catch: java.lang.Throwable -> L9f
                r4.<init>(r0)     // Catch: java.lang.Throwable -> L9f
                java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L9f
            L58:
                boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L9f
                if (r0 == 0) goto L70
                java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L9f
                com.ss.android.ugc.aweme.port.in.common.model.AiCreationMainPartEnum r0 = (com.ss.android.ugc.aweme.port.in.common.model.AiCreationMainPartEnum) r0     // Catch: java.lang.Throwable -> L9f
                int r0 = r0.getValue()     // Catch: java.lang.Throwable -> L9f
                java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Throwable -> L9f
                r4.add(r0)     // Catch: java.lang.Throwable -> L9f
                goto L58
            L70:
                java.lang.String r7 = r5.toJson(r4)     // Catch: java.lang.Throwable -> L9f
                java.lang.String r0 = "toJson(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)     // Catch: java.lang.Throwable -> L9f
                kotlin.Lazy<java.lang.String> r0 = com.ss.android.ugc.aweme.aigc.net.AigcCoreNetInterface.Companion.LIZIZ     // Catch: java.lang.Throwable -> L9f
                java.lang.Object r12 = r0.getValue()     // Catch: java.lang.Throwable -> L9f
                java.lang.String r12 = (java.lang.String) r12     // Catch: java.lang.Throwable -> L9f
                java.lang.String r0 = "<get-effectVersion>(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r0)     // Catch: java.lang.Throwable -> L9f
                r13.label = r2     // Catch: java.lang.Throwable -> L9f
                r11 = r19
                r9 = r18
                r8 = r17
                r10 = r15
                java.lang.Object r1 = r6.getAIGCInspirationRecommendResponse(r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Throwable -> L9f
                if (r1 != r3) goto L99
                return r3
            L96:
                kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Throwable -> L9f
            L99:
                com.ss.android.ugc.aweme.port.in.common.model.AIGCInspirationRecommendResponse r1 = (com.ss.android.ugc.aweme.port.in.common.model.AIGCInspirationRecommendResponse) r1     // Catch: java.lang.Throwable -> L9f
                kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L9f
                goto Lb2
            L9f:
                r4 = move-exception
                java.lang.String r3 = "java/lang/Throwable"
                java.lang.String r2 = "1"
                java.lang.String r1 = "c.s.a.u.aw.aig.ne.aig1"
                java.lang.String r0 = "getAIGCInspirationRecommendResponse"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                kotlin.Result.m1866constructorimpl(r1)
            Lb2:
                boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
                if (r0 == 0) goto Lb9
                r1 = 0
            Lb9:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.net.AigcCoreNetInterface.Companion.LIZ(java.lang.String, java.util.List, int, int, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
