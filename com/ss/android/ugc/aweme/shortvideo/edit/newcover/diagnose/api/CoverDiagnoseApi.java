package com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api;

import X.C01OF;
import X.C0L8S;
import X.C369001Or;
import X.C372401Pz;
import X.C617950O5m;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

/* loaded from: classes44.dex */
public interface CoverDiagnoseApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/aweme/v1/cover/quality/")
    Object GetCoverDiagnoseQualityResponse(@Query("cover_uri") String str, @Query("frame_uri") String str2, @Query("crop_box") String str3, @Query("frame_image_width") Long l, @Query("frame_image_height") Long l2, @Query("video_tag_id") Long l3, @Query("video_tag_name") String str4, Continuation<? super C617950O5m> continuation);

    @POST("/aweme/v1/cover/optimization/delete")
    Object deleteCoverOptimization(@Body C369001Or c369001Or, Continuation<? super C01OF> continuation);

    @GET("/aweme/v1/cover/optimization/get")
    Object getCoverDiagnoseOptimization(@Query("item_id") Long l, @Query("card_strategy") Integer num, Continuation<? super C617950O5m> continuation);

    @POST("/aweme/v1/cover/optimization/update")
    Object updateCoverOptimize(@Body C0L8S c0l8s, Continuation<? super C372401Pz> continuation);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<CoverDiagnoseApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));

        /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZ(X.C369001Or r7, kotlin.coroutines.Continuation<? super X.C01OF> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion$deleteCoverOptimization$1
                if (r0 == 0) goto L20
                r3 = r8
                com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion$deleteCoverOptimization$1 r3 = (com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion$deleteCoverOptimization$1) r3
                int r2 = r3.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L20
                int r2 = r2 - r1
                r3.label = r2
            L12:
                java.lang.Object r2 = r3.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r3.label
                r5 = 1
                if (r0 == 0) goto L32
                if (r0 != r5) goto L2a
                goto L26
            L20:
                com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion$deleteCoverOptimization$1 r3 = new com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion$deleteCoverOptimization$1
                r3.<init>(r6, r8)
                goto L12
            L26:
                kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Exception -> L47
                return r2
            L2a:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L32:
                kotlin.ResultKt.throwOnFailure(r2)
                kotlin.Lazy<com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi> r0 = com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi.Companion.LIZIZ     // Catch: java.lang.Exception -> L47
                java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L47
                com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi r0 = (com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi) r0     // Catch: java.lang.Exception -> L47
                r3.label = r5     // Catch: java.lang.Exception -> L47
                java.lang.Object r2 = r0.deleteCoverOptimization(r7, r3)     // Catch: java.lang.Exception -> L47
                if (r2 != r1) goto L46
                return r1
            L46:
                return r2
            L47:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.sho.edi.new4.dia1.api.cov2"
                java.lang.String r2 = "delcovopt4"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                X.01OF r2 = new X.01OF
                java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
                r0 = 0
                r2.<init>(r1, r0)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi.Companion.LIZ(X.01Or, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZLLL(X.C0L8S r7, kotlin.coroutines.Continuation<? super X.C372401Pz> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion$updateCoverOptimize$1
                if (r0 == 0) goto L20
                r3 = r8
                com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion$updateCoverOptimize$1 r3 = (com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion$updateCoverOptimize$1) r3
                int r2 = r3.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L20
                int r2 = r2 - r1
                r3.label = r2
            L12:
                java.lang.Object r2 = r3.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r3.label
                r5 = 1
                if (r0 == 0) goto L32
                if (r0 != r5) goto L2a
                goto L26
            L20:
                com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion$updateCoverOptimize$1 r3 = new com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion$updateCoverOptimize$1
                r3.<init>(r6, r8)
                goto L12
            L26:
                kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Exception -> L47
                return r2
            L2a:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L32:
                kotlin.ResultKt.throwOnFailure(r2)
                kotlin.Lazy<com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi> r0 = com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi.Companion.LIZIZ     // Catch: java.lang.Exception -> L47
                java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L47
                com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi r0 = (com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi) r0     // Catch: java.lang.Exception -> L47
                r3.label = r5     // Catch: java.lang.Exception -> L47
                java.lang.Object r2 = r0.updateCoverOptimize(r7, r3)     // Catch: java.lang.Exception -> L47
                if (r2 != r1) goto L46
                return r1
            L46:
                return r2
            L47:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.sho.edi.new4.dia1.api.cov2"
                java.lang.String r2 = "ucovopt3"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                X.01Pz r2 = new X.01Pz
                java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
                r0 = 0
                r2.<init>(r1, r0)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi.Companion.LIZLLL(X.0L8S, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZIZ(java.lang.Long r20, kotlin.coroutines.Continuation<? super X.C617950O5m> r21) {
            /*
                r19 = this;
                r4 = r21
                boolean r0 = r4 instanceof com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion$getCoverDiagnoseOptimization$1
                if (r0 == 0) goto L22
                r3 = r4
                com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion$getCoverDiagnoseOptimization$1 r3 = (com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion$getCoverDiagnoseOptimization$1) r3
                int r2 = r3.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L22
                int r2 = r2 - r1
                r3.label = r2
            L14:
                java.lang.Object r1 = r3.result
                java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r3.label
                r5 = 1
                if (r0 == 0) goto L36
                if (r0 != r5) goto L2e
                goto L2a
            L22:
                com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion$getCoverDiagnoseOptimization$1 r3 = new com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion$getCoverDiagnoseOptimization$1
                r0 = r19
                r3.<init>(r0, r4)
                goto L14
            L2a:
                kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L73
                return r1
            L2e:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L36:
                kotlin.ResultKt.throwOnFailure(r1)
                r4 = r20
                if (r4 != 0) goto L54
                X.0O5m r6 = new X.0O5m     // Catch: java.lang.Exception -> L73
                r7 = 0
                java.lang.Integer r16 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)     // Catch: java.lang.Exception -> L73
                java.lang.String r18 = ""
                r8 = r7
                r9 = r7
                r10 = r7
                r11 = r7
                r12 = r7
                r13 = r7
                r14 = r7
                r15 = r7
                r17 = r7
                r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Exception -> L73
                return r6
            L54:
                kotlin.Lazy<com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi> r0 = com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi.Companion.LIZIZ     // Catch: java.lang.Exception -> L73
                java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Exception -> L73
                com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi r1 = (com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi) r1     // Catch: java.lang.Exception -> L73
                boolean r0 = com.ss.android.ugc.aweme.property.CoverDiagnosisFullEnable.LIZ()     // Catch: java.lang.Exception -> L73
                if (r0 == 0) goto L64
                r0 = 2
                goto L65
            L64:
                r0 = 0
            L65:
                java.lang.Integer r0 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)     // Catch: java.lang.Exception -> L73
                r3.label = r5     // Catch: java.lang.Exception -> L73
                java.lang.Object r1 = r1.getCoverDiagnoseOptimization(r4, r0, r3)     // Catch: java.lang.Exception -> L73
                if (r1 != r2) goto L72
                return r2
            L72:
                return r1
            L73:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.sho.edi.new4.dia1.api.cov2"
                java.lang.String r2 = "gcovdiaopt4"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                X.0O5m r0 = new X.0O5m
                r1 = 0
                java.lang.Integer r10 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
                java.lang.String r12 = ""
                r2 = r1
                r3 = r1
                r4 = r1
                r5 = r1
                r6 = r1
                r7 = r1
                r8 = r1
                r9 = r1
                r11 = r1
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi.Companion.LIZIZ(java.lang.Long, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZJ(com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.CoverQualityParams r22, kotlin.coroutines.Continuation<? super X.C617950O5m> r23) {
            /*
                r21 = this;
                r4 = r23
                boolean r0 = r4 instanceof com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion$getCoverDiagnoseQuality$1
                if (r0 == 0) goto L22
                r2 = r4
                com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion$getCoverDiagnoseQuality$1 r2 = (com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion$getCoverDiagnoseQuality$1) r2
                int r3 = r2.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r3 & r1
                if (r0 == 0) goto L22
                int r3 = r3 - r1
                r2.label = r3
            L14:
                java.lang.Object r4 = r2.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r3 = r2.label
                r0 = 1
                if (r3 == 0) goto L36
                if (r3 != r0) goto L2e
                goto L2a
            L22:
                com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion$getCoverDiagnoseQuality$1 r2 = new com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi$Companion$getCoverDiagnoseQuality$1
                r0 = r21
                r2.<init>(r0, r4)
                goto L14
            L2a:
                kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L7d
                return r4
            L2e:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L36:
                kotlin.ResultKt.throwOnFailure(r4)
                kotlin.Lazy<com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi> r3 = com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi.Companion.LIZIZ     // Catch: java.lang.Exception -> L7d
                java.lang.Object r12 = r3.getValue()     // Catch: java.lang.Exception -> L7d
                com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi r12 = (com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi) r12     // Catch: java.lang.Exception -> L7d
                java.lang.String r13 = r22.getCoverUri()     // Catch: java.lang.Exception -> L7d
                java.lang.String r14 = r22.getFrameUri()     // Catch: java.lang.Exception -> L7d
                java.util.List r3 = r22.getCropBox()     // Catch: java.lang.Exception -> L7d
                if (r3 == 0) goto L5f
                java.lang.String r4 = ","
                r5 = 0
                r7 = 0
                r10 = 62
                r6 = r5
                r8 = r5
                r9 = r5
                r11 = r5
                java.lang.String r15 = kotlin.collections.CollectionsKt.joinToString$default(r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L7d
                if (r15 != 0) goto L61
            L5f:
                java.lang.String r15 = ""
            L61:
                java.lang.Long r16 = r22.getFrameImageWidth()     // Catch: java.lang.Exception -> L7d
                java.lang.Long r17 = r22.getFrameImageHeight()     // Catch: java.lang.Exception -> L7d
                java.lang.Long r18 = r22.getVideoTagId()     // Catch: java.lang.Exception -> L7d
                java.lang.String r19 = r22.getVideoTagName()     // Catch: java.lang.Exception -> L7d
                r2.label = r0     // Catch: java.lang.Exception -> L7d
                r20 = r2
                java.lang.Object r4 = r12.GetCoverDiagnoseQualityResponse(r13, r14, r15, r16, r17, r18, r19, r20)     // Catch: java.lang.Exception -> L7d
                if (r4 != r1) goto L7c
                return r1
            L7c:
                return r4
            L7d:
                r5 = move-exception
                java.lang.String r4 = "c.s.a.u.aw.sho.edi.new4.dia1.api.cov2"
                java.lang.String r3 = "gcovdiaqua"
                java.lang.String r2 = "java/lang/Exception"
                java.lang.String r1 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r3, r2, r1)
                X.0O5m r1 = new X.0O5m
                r2 = 0
                java.lang.Integer r11 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
                java.lang.String r13 = ""
                r3 = r2
                r4 = r2
                r5 = r2
                r6 = r2
                r7 = r2
                r8 = r2
                r9 = r2
                r10 = r2
                r12 = r2
                r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.api.CoverDiagnoseApi.Companion.LIZJ(com.ss.android.ugc.aweme.shortvideo.edit.newcover.diagnose.CoverQualityParams, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
