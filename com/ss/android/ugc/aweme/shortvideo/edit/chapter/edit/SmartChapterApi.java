package com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit;

import X.C407540Frh;
import X.C407880FsF;
import X.C412710G0c;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

/* loaded from: classes6.dex */
public interface SmartChapterApi {
    public static final Companion LIZ = Companion.LIZ;

    @GET("/aweme/v1/chapter/recommend/get")
    Object getRecommendChapter(@Query("token") String str, Continuation<? super C407540Frh> continuation);

    @POST("/aweme/v1/chapter/recommend/post")
    Object uploadDataForSmartChapter(@Body C412710G0c c412710G0c, Continuation<? super C407880FsF> continuation);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<SmartChapterApi> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(401));

        /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZ(java.lang.String r7, kotlin.coroutines.Continuation<? super X.C407540Frh> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion$getRecommendChapter$1
                if (r0 == 0) goto L20
                r4 = r8
                com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion$getRecommendChapter$1 r4 = (com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion$getRecommendChapter$1) r4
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
                if (r0 == 0) goto L32
                if (r0 != r1) goto L2a
                goto L26
            L20:
                com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion$getRecommendChapter$1 r4 = new com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion$getRecommendChapter$1
                r4.<init>(r6, r8)
                goto L12
            L26:
                kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Exception -> L5f
                return r3
            L2a:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L32:
                kotlin.ResultKt.throwOnFailure(r3)
                int r0 = r7.length()     // Catch: java.lang.Exception -> L5f
                if (r0 != 0) goto L3c
                goto L3e
            L3c:
                r0 = 0
                goto L3f
            L3e:
                r0 = 1
            L3f:
                if (r0 == 0) goto L4d
                X.0Frh r0 = new X.0Frh     // Catch: java.lang.Exception -> L5f
                r3 = 0
                r1 = 2
                java.lang.String r5 = ""
                r2 = r5
                r4 = r3
                r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Exception -> L5f
                return r0
            L4d:
                kotlin.Lazy<com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi> r0 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi.Companion.LIZIZ     // Catch: java.lang.Exception -> L5f
                java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L5f
                com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi r0 = (com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi) r0     // Catch: java.lang.Exception -> L5f
                r4.label = r1     // Catch: java.lang.Exception -> L5f
                java.lang.Object r3 = r0.getRecommendChapter(r7, r4)     // Catch: java.lang.Exception -> L5f
                if (r3 != r2) goto L5e
                return r2
            L5e:
                return r3
            L5f:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.sho.edi.cha3.edi.sma4"
                java.lang.String r2 = "grec2cha5"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                X.0Frh r0 = new X.0Frh
                r3 = 0
                r1 = 2
                java.lang.String r5 = ""
                r2 = r5
                r4 = r3
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi.Companion.LIZ(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZIZ(long r16, kotlin.coroutines.Continuation<? super X.C407880FsF> r18) {
            /*
                r15 = this;
                r3 = r18
                boolean r0 = r3 instanceof com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion$requestToken$1
                if (r0 == 0) goto L24
                r6 = r3
                com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion$requestToken$1 r6 = (com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion$requestToken$1) r6
                int r2 = r6.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L24
                int r2 = r2 - r1
                r6.label = r2
            L14:
                java.lang.Object r5 = r6.result
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r6.label
                r3 = 1
                if (r0 == 0) goto L32
                if (r0 != r3) goto L2a
                long r0 = r6.J$0
                goto L61
            L24:
                com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion$requestToken$1 r6 = new com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion$requestToken$1
                r6.<init>(r15, r3)
                goto L14
            L2a:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L32:
                kotlin.ResultKt.throwOnFailure(r5)
                long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L6f
                kotlin.Lazy<com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi> r2 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi.Companion.LIZIZ     // Catch: java.lang.Exception -> L6f
                java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Exception -> L6f
                com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi r2 = (com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi) r2     // Catch: java.lang.Exception -> L6f
                X.0G0c r7 = new X.0G0c     // Catch: java.lang.Exception -> L6f
                r8 = 0
                r9 = 0
                java.lang.Long r12 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)     // Catch: java.lang.Exception -> L6f
                java.lang.Long r13 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r16)     // Catch: java.lang.Exception -> L6f
                boolean r14 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterOptExperiment.LIZ()     // Catch: java.lang.Exception -> L6f
                r10 = r9
                r11 = r9
                r7.<init>(r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Exception -> L6f
                r6.J$0 = r0     // Catch: java.lang.Exception -> L6f
                r6.label = r3     // Catch: java.lang.Exception -> L6f
                java.lang.Object r5 = r2.uploadDataForSmartChapter(r7, r6)     // Catch: java.lang.Exception -> L6f
                if (r5 != r4) goto L64
                return r4
            L61:
                kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Exception -> L6f
            L64:
                r2 = r5
                X.0FsF r2 = (X.C407880FsF) r2     // Catch: java.lang.Exception -> L6f
                long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L6f
                long r2 = r2 - r0
                com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.LIZLLL = r2     // Catch: java.lang.Exception -> L6f
                return r5
            L6f:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.sho.edi.cha3.edi.sma4"
                java.lang.String r2 = "retok"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                X.0FsF r2 = new X.0FsF
                r1 = 2
                java.lang.String r0 = ""
                r0 = r0
                r2.<init>(r1, r0, r0)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi.Companion.LIZIZ(long, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZJ(java.lang.String r15, long r16, java.lang.String r18, kotlin.coroutines.Continuation r19) {
            /*
                r14 = this;
                r3 = r19
                boolean r0 = r3 instanceof com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion$uploadAudioTosUri$1
                if (r0 == 0) goto L24
                r5 = r3
                com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion$uploadAudioTosUri$1 r5 = (com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion$uploadAudioTosUri$1) r5
                int r2 = r5.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L24
                int r2 = r2 - r1
                r5.label = r2
            L14:
                java.lang.Object r6 = r5.result
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r5.label
                r3 = 1
                if (r0 == 0) goto L32
                if (r0 != r3) goto L2a
                long r0 = r5.J$0
                goto L77
            L24:
                com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion$uploadAudioTosUri$1 r5 = new com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion$uploadAudioTosUri$1
                r5.<init>(r14, r3)
                goto L14
            L2a:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L32:
                kotlin.ResultKt.throwOnFailure(r6)
                r10 = r15
                int r0 = r10.length()     // Catch: java.lang.Exception -> L8f
                r1 = 0
                if (r0 != 0) goto L3f
                r0 = 1
                goto L40
            L3f:
                r0 = 0
            L40:
                if (r0 != 0) goto L85
                r9 = r18
                int r0 = r9.length()     // Catch: java.lang.Exception -> L8f
                if (r0 != 0) goto L4b
                r1 = 1
            L4b:
                if (r1 != 0) goto L85
                long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L8f
                X.0G0c r6 = new X.0G0c     // Catch: java.lang.Exception -> L8f
                r8 = 0
                java.lang.Long r11 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)     // Catch: java.lang.Exception -> L8f
                java.lang.Long r12 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r16)     // Catch: java.lang.Exception -> L8f
                boolean r13 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterOptExperiment.LIZ()     // Catch: java.lang.Exception -> L8f
                r7 = 2
                r6.<init>(r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Exception -> L8f
                kotlin.Lazy<com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi> r2 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi.Companion.LIZIZ     // Catch: java.lang.Exception -> L8f
                java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Exception -> L8f
                com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi r2 = (com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi) r2     // Catch: java.lang.Exception -> L8f
                r5.J$0 = r0     // Catch: java.lang.Exception -> L8f
                r5.label = r3     // Catch: java.lang.Exception -> L8f
                java.lang.Object r6 = r2.uploadDataForSmartChapter(r6, r5)     // Catch: java.lang.Exception -> L8f
                if (r6 != r4) goto L7a
                return r4
            L77:
                kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L8f
            L7a:
                r2 = r6
                X.0FsF r2 = (X.C407880FsF) r2     // Catch: java.lang.Exception -> L8f
                long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L8f
                long r2 = r2 - r0
                com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.LJIIIIZZ = r2     // Catch: java.lang.Exception -> L8f
                return r6
            L85:
                X.0FsF r2 = new X.0FsF     // Catch: java.lang.Exception -> L8f
                r1 = 2
                java.lang.String r0 = ""
                r0 = r0
                r2.<init>(r1, r0, r0)     // Catch: java.lang.Exception -> L8f
                return r2
            L8f:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.sho.edi.cha3.edi.sma4"
                java.lang.String r2 = "upautos1uri"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                X.0FsF r2 = new X.0FsF
                r1 = 2
                java.lang.String r0 = ""
                r0 = r0
                r2.<init>(r1, r0, r0)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi.Companion.LIZJ(java.lang.String, long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZLLL(java.lang.String r15, java.util.List<java.lang.String> r16, long r17, boolean r19, kotlin.coroutines.Continuation<? super X.C407880FsF> r20) {
            /*
                r14 = this;
                r3 = r20
                r8 = r16
                boolean r0 = r3 instanceof com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion$uploadFrameTosUriList$1
                if (r0 == 0) goto L26
                r5 = r3
                com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion$uploadFrameTosUriList$1 r5 = (com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion$uploadFrameTosUriList$1) r5
                int r2 = r5.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L26
                int r2 = r2 - r1
                r5.label = r2
            L16:
                java.lang.Object r6 = r5.result
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r5.label
                r3 = 1
                if (r0 == 0) goto L34
                if (r0 != r3) goto L2c
                long r0 = r5.J$0
                goto L7b
            L26:
                com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion$uploadFrameTosUriList$1 r5 = new com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi$Companion$uploadFrameTosUriList$1
                r5.<init>(r14, r3)
                goto L16
            L2c:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L34:
                kotlin.ResultKt.throwOnFailure(r6)
                r10 = r15
                int r0 = r10.length()     // Catch: java.lang.Exception -> L89
                if (r0 != 0) goto L40
                r0 = 1
                goto L41
            L40:
                r0 = 0
            L41:
                if (r0 == 0) goto L4d
                X.0FsF r2 = new X.0FsF     // Catch: java.lang.Exception -> L89
                r1 = 2
                java.lang.String r0 = ""
                r0 = r0
                r2.<init>(r1, r0, r0)     // Catch: java.lang.Exception -> L89
                return r2
            L4d:
                long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L89
                X.0G0c r6 = new X.0G0c     // Catch: java.lang.Exception -> L89
                if (r19 == 0) goto L56
                r8 = 0
            L56:
                r9 = 0
                java.lang.Long r11 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)     // Catch: java.lang.Exception -> L89
                java.lang.Long r12 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r17)     // Catch: java.lang.Exception -> L89
                if (r19 == 0) goto L63
                r13 = 1
                goto L64
            L63:
                r13 = 0
            L64:
                r7 = 1
                r6.<init>(r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Exception -> L89
                kotlin.Lazy<com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi> r2 = com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi.Companion.LIZIZ     // Catch: java.lang.Exception -> L89
                java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Exception -> L89
                com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi r2 = (com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi) r2     // Catch: java.lang.Exception -> L89
                r5.J$0 = r0     // Catch: java.lang.Exception -> L89
                r5.label = r3     // Catch: java.lang.Exception -> L89
                java.lang.Object r6 = r2.uploadDataForSmartChapter(r6, r5)     // Catch: java.lang.Exception -> L89
                if (r6 != r4) goto L7e
                return r4
            L7b:
                kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L89
            L7e:
                r2 = r6
                X.0FsF r2 = (X.C407880FsF) r2     // Catch: java.lang.Exception -> L89
                long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L89
                long r2 = r2 - r0
                com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil.LJIIIZ = r2     // Catch: java.lang.Exception -> L89
                return r6
            L89:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.sho.edi.cha3.edi.sma4"
                java.lang.String r2 = "upfratos1urili"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                X.0FsF r2 = new X.0FsF
                r1 = 2
                java.lang.String r0 = ""
                r0 = r0
                r2.<init>(r1, r0, r0)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.SmartChapterApi.Companion.LIZLLL(java.lang.String, java.util.List, long, boolean, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
