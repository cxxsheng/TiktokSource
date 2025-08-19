package com.ss.android.ugc.aweme.aicreation.lora;

import X.C01OQ;
import X.C474801mJ;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* loaded from: classes2.dex */
public interface AICreationLoraRequestApi {
    public static final Companion LIZ = Companion.LIZ;

    @POST("/aweme/v1/ai/portrait/delete/model/")
    Object deleteAiPortraitModel(Continuation<? super C474801mJ> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/ai/portrait/generate/image/")
    Object generateAiStyle(@Field("style_id") String str, @Field("sticker_id") String str2, @Field("retry_task_id") String str3, @Field("device_score") String str4, @Field("shoot_way") String str5, @Field("is_ugc_lora") Boolean bool, @Field("is_sync_generate") Boolean bool2, @Field("prompt") String str6, @Field("need_generate_sticker") Boolean bool3, @Field("loki_param_str") String str7, @Field("model_id") String str8, Continuation<? super AiProfileTaskResponse> continuation);

    @GET("/aweme/v1/ai/portrait/profile/model/")
    Object getAiProfileModel(Continuation<? super AiProfileModelResponse> continuation);

    @FormUrlEncoded
    @POST("/aweme/v1/ai/portrait/update/record/status/")
    Object updateAIPortraitRecordStatus(@Field("record_list") String str, Continuation<? super C01OQ> continuation);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<AICreationLoraRequestApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(65));

        /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZ(kotlin.coroutines.Continuation<? super X.C474801mJ> r7) {
            /*
                r6 = this;
                boolean r0 = r7 instanceof com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion$deleteAiPortraitModel$1
                if (r0 == 0) goto L20
                r4 = r7
                com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion$deleteAiPortraitModel$1 r4 = (com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion$deleteAiPortraitModel$1) r4
                int r2 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L20
                int r2 = r2 - r1
                r4.label = r2
            L12:
                java.lang.Object r3 = r4.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                r1 = 1
                if (r0 == 0) goto L2e
                if (r0 != r1) goto L26
                goto L42
            L20:
                com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion$deleteAiPortraitModel$1 r4 = new com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion$deleteAiPortraitModel$1
                r4.<init>(r6, r7)
                goto L12
            L26:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L2e:
                kotlin.ResultKt.throwOnFailure(r3)
                kotlin.Lazy<com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi> r0 = com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi.Companion.LIZIZ     // Catch: java.lang.Exception -> L48
                java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L48
                com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi r0 = (com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi) r0     // Catch: java.lang.Exception -> L48
                r4.label = r1     // Catch: java.lang.Exception -> L48
                java.lang.Object r3 = r0.deleteAiPortraitModel(r4)     // Catch: java.lang.Exception -> L48
                if (r3 != r2) goto L45
                return r2
            L42:
                kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Exception -> L48
            L45:
                X.01mJ r3 = (X.C474801mJ) r3     // Catch: java.lang.Exception -> L48
                return r3
            L48:
                r5 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.aic.lor.aic1"
                java.lang.String r2 = "delaipormod"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
                X.0wDM r4 = X.C1776250wDM.LIZIZ
                java.lang.String r3 = "lora delete profile failed, logId="
                java.lang.String r2 = X.C0GF8.LIZIZ(r5)
                java.lang.String r1 = ", errorMsg="
                java.lang.String r0 = X.C0GF8.LIZ(r5)
                java.lang.String r1 = O.O.C(r3, r2, r1, r0)
                java.lang.String r0 = "ai_creation_async"
                X.C1G59.LJII(r4, r0, r1)
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi.Companion.LIZ(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZJ(kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse> r7) {
            /*
                r6 = this;
                boolean r0 = r7 instanceof com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion$getAiProfileModel$1
                if (r0 == 0) goto L20
                r4 = r7
                com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion$getAiProfileModel$1 r4 = (com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion$getAiProfileModel$1) r4
                int r2 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L20
                int r2 = r2 - r1
                r4.label = r2
            L12:
                java.lang.Object r3 = r4.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                r1 = 1
                if (r0 == 0) goto L2e
                if (r0 != r1) goto L26
                goto L42
            L20:
                com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion$getAiProfileModel$1 r4 = new com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion$getAiProfileModel$1
                r4.<init>(r6, r7)
                goto L12
            L26:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L2e:
                kotlin.ResultKt.throwOnFailure(r3)
                kotlin.Lazy<com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi> r0 = com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi.Companion.LIZIZ     // Catch: java.lang.Exception -> L48
                java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L48
                com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi r0 = (com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi) r0     // Catch: java.lang.Exception -> L48
                r4.label = r1     // Catch: java.lang.Exception -> L48
                java.lang.Object r3 = r0.getAiProfileModel(r4)     // Catch: java.lang.Exception -> L48
                if (r3 != r2) goto L45
                return r2
            L42:
                kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Exception -> L48
            L45:
                com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse r3 = (com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse) r3     // Catch: java.lang.Exception -> L48
                return r3
            L48:
                r5 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.aic.lor.aic1"
                java.lang.String r2 = "gaipromod"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
                X.0wDM r4 = X.C1776250wDM.LIZIZ
                java.lang.String r3 = "lora profile failed, logId="
                java.lang.String r2 = X.C0GF8.LIZIZ(r5)
                java.lang.String r1 = ", errorMsg="
                java.lang.String r0 = X.C0GF8.LIZ(r5)
                java.lang.String r1 = O.O.C(r3, r2, r1, r0)
                java.lang.String r0 = "ai_creation_async"
                X.C1G59.LJII(r4, r0, r1)
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi.Companion.LIZJ(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZLLL(java.util.List<X.C0GGJ> r7, kotlin.coroutines.Continuation<? super X.C01OQ> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion$updateAIPortraitRecordStatus$1
                if (r0 == 0) goto L20
                r5 = r8
                com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion$updateAIPortraitRecordStatus$1 r5 = (com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion$updateAIPortraitRecordStatus$1) r5
                int r2 = r5.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L20
                int r2 = r2 - r1
                r5.label = r2
            L12:
                java.lang.Object r1 = r5.result
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r5.label
                r3 = 1
                if (r0 == 0) goto L2e
                if (r0 != r3) goto L26
                goto L57
            L20:
                com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion$updateAIPortraitRecordStatus$1 r5 = new com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion$updateAIPortraitRecordStatus$1
                r5.<init>(r6, r8)
                goto L12
            L26:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L2e:
                kotlin.ResultKt.throwOnFailure(r1)
                kotlin.Lazy<com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi> r0 = com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi.Companion.LIZIZ     // Catch: java.lang.Exception -> L5d
                java.lang.Object r2 = r0.getValue()     // Catch: java.lang.Exception -> L5d
                com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi r2 = (com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi) r2     // Catch: java.lang.Exception -> L5d
                X.0Tsv r0 = X.C2268221DjV.LIZ()     // Catch: java.lang.Exception -> L5d
                X.0RSX r0 = r0.LJJLIIIJLJLI()     // Catch: java.lang.Exception -> L5d
                com.google.gson.Gson r0 = r0.getGson()     // Catch: java.lang.Exception -> L5d
                java.lang.String r1 = r0.toJson(r7)     // Catch: java.lang.Exception -> L5d
                java.lang.String r0 = "toJson(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L5d
                r5.label = r3     // Catch: java.lang.Exception -> L5d
                java.lang.Object r1 = r2.updateAIPortraitRecordStatus(r1, r5)     // Catch: java.lang.Exception -> L5d
                if (r1 != r4) goto L5a
                return r4
            L57:
                kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L5d
            L5a:
                X.01OQ r1 = (X.C01OQ) r1     // Catch: java.lang.Exception -> L5d
                return r1
            L5d:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.aic.lor.aic1"
                java.lang.String r2 = "uaiporrecsta"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                X.0wDM r2 = X.C1776250wDM.LIZIZ
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "lora update portrait record request failed, logId="
                r1.append(r0)
                java.lang.String r0 = X.C0GF8.LIZIZ(r4)
                r1.append(r0)
                java.lang.String r0 = ", errorMsg="
                r1.append(r0)
                java.lang.String r0 = X.C0GF8.LIZ(r4)
                r1.append(r0)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.lang.String r0 = "aigc_sync"
                X.C1G59.LJII(r2, r0, r1)
                r1 = 0
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi.Companion.LIZLLL(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x006a  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x006e  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x006f  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x007b A[Catch: Exception -> 0x0097, TryCatch #0 {Exception -> 0x0097, blocks: (B:43:0x0091, B:44:0x0094, B:30:0x0060, B:36:0x0071, B:37:0x0075, B:39:0x007b, B:40:0x007f), top: B:49:0x0020 }] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0090 A[RETURN] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZIZ(java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.Boolean r20, java.lang.Boolean r21, com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt r22, java.lang.Boolean r23, java.lang.String r24, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse> r25) {
            /*
                r16 = this;
                r3 = r25
                r4 = r17
                boolean r0 = r3 instanceof com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion$generateAiStyle$1
                if (r0 == 0) goto L25
                r15 = r3
                com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion$generateAiStyle$1 r15 = (com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion$generateAiStyle$1) r15
                int r2 = r15.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L25
                int r2 = r2 - r1
                r15.label = r2
            L16:
                java.lang.Object r0 = r15.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r15.label
                r6 = 0
                r1 = 1
                if (r3 == 0) goto L35
                if (r3 != r1) goto L2d
                goto L91
            L25:
                com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion$generateAiStyle$1 r15 = new com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi$Companion$generateAiStyle$1
                r0 = r16
                r15.<init>(r0, r3)
                goto L16
            L2d:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L35:
                kotlin.ResultKt.throwOnFailure(r0)
                r3 = 0
                if (r4 == 0) goto L5e
                int r0 = r4.length()
                if (r0 == 0) goto L5e
                r0 = 0
            L42:
                r9 = r20
                r5 = r18
                if (r0 != 0) goto L53
                if (r5 == 0) goto L50
                int r0 = r5.length()
                if (r0 != 0) goto L51
            L50:
                r3 = 1
            L51:
                if (r3 == 0) goto L60
            L53:
                java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r0)
                if (r0 != 0) goto L60
                return r6
            L5e:
                r0 = 1
                goto L42
            L60:
                kotlin.Lazy<com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi> r0 = com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi.Companion.LIZIZ     // Catch: java.lang.Exception -> L97
                java.lang.Object r3 = r0.getValue()     // Catch: java.lang.Exception -> L97
                com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi r3 = (com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi) r3     // Catch: java.lang.Exception -> L97
                if (r4 != 0) goto L6c
                java.lang.String r4 = ""
            L6c:
                if (r22 == 0) goto L6f
                goto L71
            L6f:
                r11 = r6
                goto L75
            L71:
                java.lang.String r11 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r22)     // Catch: java.lang.Exception -> L97
            L75:
                java.lang.String r14 = X.C0GJP.LIZLLL()     // Catch: java.lang.Exception -> L97
                if (r14 != 0) goto L7f
                java.lang.String r14 = X.C0GJP.LIZIZ()     // Catch: java.lang.Exception -> L97
            L7f:
                r15.label = r1     // Catch: java.lang.Exception -> L97
                r13 = r24
                r12 = r23
                r10 = r21
                r7 = r19
                r8 = r6
                java.lang.Object r0 = r3.generateAiStyle(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)     // Catch: java.lang.Exception -> L97
                if (r0 != r2) goto L94
                return r2
            L91:
                kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Exception -> L97
            L94:
                com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse r0 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse) r0     // Catch: java.lang.Exception -> L97
                return r0
            L97:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.aic.lor.aic1"
                java.lang.String r2 = "geaisty"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                X.0wDM r2 = X.C1776250wDM.LIZIZ
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "lora queue request failed, logId="
                r1.append(r0)
                java.lang.String r0 = X.C0GF8.LIZIZ(r4)
                r1.append(r0)
                java.lang.String r0 = ", errorMsg="
                r1.append(r0)
                java.lang.String r0 = X.C0GF8.LIZ(r4)
                r1.append(r0)
                java.lang.String r0 = ", e="
                r1.append(r0)
                r1.append(r4)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.lang.String r0 = "ai_creation_async"
                X.C1G59.LJII(r2, r0, r1)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraRequestApi.Companion.LIZIZ(java.lang.String, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Boolean, com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt, java.lang.Boolean, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
