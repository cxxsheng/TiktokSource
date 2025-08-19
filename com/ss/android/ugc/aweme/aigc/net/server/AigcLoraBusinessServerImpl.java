package com.ss.android.ugc.aweme.aigc.net.server;

import X.C0GH9;
import X.C0GI9;
import com.ss.android.ugc.aweme.aigc.exper.AIGCRetryConfig;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.services.external.IAIGCLoraService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

/* loaded from: classes2.dex */
public final class AigcLoraBusinessServerImpl {
    public static final /* synthetic */ int LIZ = 0;

    public static final class InnerAigcLoraPortraitServerApi {
        public static final InnerAigcLoraPortraitServerApi LIZ = new InnerAigcLoraPortraitServerApi();
        public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(115));
        public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(117));
        public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(116));

        public static IAigcLoraRetrofitApi LJI() {
            return (IAigcLoraRetrofitApi) LIZIZ.getValue();
        }

        public static C0GH9 LJII() {
            return (C0GH9) LIZLLL.getValue();
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LJ(kotlin.coroutines.Continuation<? super X.C0GPD> r7) {
            /*
                r6 = this;
                boolean r0 = r7 instanceof com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$getAIRecordTipInfo$1
                if (r0 == 0) goto L20
                r4 = r7
                com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$getAIRecordTipInfo$1 r4 = (com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$getAIRecordTipInfo$1) r4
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
                com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$getAIRecordTipInfo$1 r4 = new com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$getAIRecordTipInfo$1
                r4.<init>(r6, r7)
                goto L12
            L26:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L2e:
                kotlin.ResultKt.throwOnFailure(r3)
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl.InnerAigcLoraPortraitServerApi.LIZJ     // Catch: java.lang.Exception -> L48
                java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L48
                com.ss.android.ugc.aweme.aigc.net.server.IAigcRecordApi r0 = (com.ss.android.ugc.aweme.aigc.net.server.IAigcRecordApi) r0     // Catch: java.lang.Exception -> L48
                r4.label = r1     // Catch: java.lang.Exception -> L48
                java.lang.Object r3 = r0.getAIRecordTipInfo(r4)     // Catch: java.lang.Exception -> L48
                if (r3 != r2) goto L45
                return r2
            L42:
                kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Exception -> L48
            L45:
                X.0GPD r3 = (X.C0GPD) r3     // Catch: java.lang.Exception -> L48
                return r3
            L48:
                r5 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.aig.ne.ser4.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi"
                java.lang.String r2 = "getAIRecordTipInfo"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
                X.0GDz r4 = X.C416320GDz.LIZIZ
                java.lang.String r3 = "ai ugc fusion get record tip info failed, logId="
                java.lang.String r2 = X.C0GF8.LIZIZ(r5)
                java.lang.String r1 = ", errorMsg="
                java.lang.String r0 = X.C0GF8.LIZ(r5)
                java.lang.String r1 = O.O.C(r3, r2, r1, r0)
                java.lang.String r0 = "aigc_sync"
                X.C1G59.LJII(r4, r0, r1)
                r3 = 0
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl.InnerAigcLoraPortraitServerApi.LJ(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LJFF(kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.aigc_kmp.server.model.AiLoraRecommendKeywordResponse> r7) {
            /*
                r6 = this;
                boolean r0 = r7 instanceof com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$getAiLoraRecommendKeywords$1
                if (r0 == 0) goto L23
                r5 = r7
                com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$getAiLoraRecommendKeywords$1 r5 = (com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$getAiLoraRecommendKeywords$1) r5
                int r2 = r5.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L23
                int r2 = r2 - r1
                r5.label = r2
            L12:
                java.lang.Object r4 = r5.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r5.label
                r1 = 2
                r2 = 1
                if (r0 == 0) goto L31
                if (r0 == r2) goto L4d
                if (r0 != r1) goto L29
                goto L60
            L23:
                com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$getAiLoraRecommendKeywords$1 r5 = new com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$getAiLoraRecommendKeywords$1
                r5.<init>(r6, r7)
                goto L12
            L29:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L31:
                kotlin.ResultKt.throwOnFailure(r4)
                boolean r0 = com.ss.android.ugc.aweme.aigc.ab.AigcRequestUseKmp.LIZ()     // Catch: java.lang.Exception -> L66
                if (r0 == 0) goto L53
                com.bytedance.kmp.aweme.AwemeV1AigcRecommendKeywordRequest r1 = new com.bytedance.kmp.aweme.AwemeV1AigcRecommendKeywordRequest     // Catch: java.lang.Exception -> L66
                r0 = 0
                r1.<init>(r0)     // Catch: java.lang.Exception -> L66
                X.0GH9 r0 = LJII()     // Catch: java.lang.Exception -> L66
                r5.label = r2     // Catch: java.lang.Exception -> L66
                java.lang.Object r4 = com.bytedance.kmp.aweme.AwemeCreationRecommendApiApi.LIZ(r1, r0, r5)     // Catch: java.lang.Exception -> L66
                if (r4 != r3) goto L50
                return r3
            L4d:
                kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L66
            L50:
                com.ss.android.ugc.aweme.aigc_kmp.server.model.AiLoraRecommendKeywordResponse r4 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiLoraRecommendKeywordResponse) r4     // Catch: java.lang.Exception -> L66
                return r4
            L53:
                com.ss.android.ugc.aweme.aigc.net.server.IAigcLoraRetrofitApi r0 = LJI()     // Catch: java.lang.Exception -> L66
                r5.label = r1     // Catch: java.lang.Exception -> L66
                java.lang.Object r4 = r0.getAiLoraRecommendKeywords(r5)     // Catch: java.lang.Exception -> L66
                if (r4 != r3) goto L63
                return r3
            L60:
                kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L66
            L63:
                com.ss.android.ugc.aweme.aigc_kmp.server.model.AiLoraRecommendKeywordResponse r4 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiLoraRecommendKeywordResponse) r4     // Catch: java.lang.Exception -> L66
                return r4
            L66:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.aig.ne.ser4.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi"
                java.lang.String r2 = "gailorrec2key6"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                X.0wDM r2 = X.C1776250wDM.LIZIZ
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "lora ugc recommend keywords request failed, logId="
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
                r4 = 0
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl.InnerAigcLoraPortraitServerApi.LJFF(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LJIIIIZZ(kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse> r7) {
            /*
                r6 = this;
                boolean r0 = r7 instanceof com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$getAiPortraitModelList$1
                if (r0 == 0) goto L23
                r5 = r7
                com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$getAiPortraitModelList$1 r5 = (com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$getAiPortraitModelList$1) r5
                int r2 = r5.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L23
                int r2 = r2 - r1
                r5.label = r2
            L12:
                java.lang.Object r4 = r5.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r5.label
                r1 = 2
                r2 = 1
                if (r0 == 0) goto L31
                if (r0 == r2) goto L4c
                if (r0 != r1) goto L29
                goto L5f
            L23:
                com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$getAiPortraitModelList$1 r5 = new com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$getAiPortraitModelList$1
                r5.<init>(r6, r7)
                goto L12
            L29:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L31:
                kotlin.ResultKt.throwOnFailure(r4)
                boolean r0 = com.ss.android.ugc.aweme.aigc.ab.AigcRequestUseKmp.LIZ()     // Catch: java.lang.Exception -> L65
                if (r0 == 0) goto L52
                com.bytedance.kmp.aweme.AwemeV1AiPortraitProfileModelListRequest r1 = new com.bytedance.kmp.aweme.AwemeV1AiPortraitProfileModelListRequest     // Catch: java.lang.Exception -> L65
                r1.<init>()     // Catch: java.lang.Exception -> L65
                X.0GH9 r0 = LJII()     // Catch: java.lang.Exception -> L65
                r5.label = r2     // Catch: java.lang.Exception -> L65
                java.lang.Object r4 = com.bytedance.kmp.aweme.AwemeCreationAigcApiApi.LIZLLL(r1, r0, r5)     // Catch: java.lang.Exception -> L65
                if (r4 != r3) goto L4f
                return r3
            L4c:
                kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L65
            L4f:
                com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse r4 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse) r4     // Catch: java.lang.Exception -> L65
                return r4
            L52:
                com.ss.android.ugc.aweme.aigc.net.server.IAigcLoraRetrofitApi r0 = LJI()     // Catch: java.lang.Exception -> L65
                r5.label = r1     // Catch: java.lang.Exception -> L65
                java.lang.Object r4 = r0.getAiPortraitModelList(r5)     // Catch: java.lang.Exception -> L65
                if (r4 != r3) goto L62
                return r3
            L5f:
                kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L65
            L62:
                com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse r4 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse) r4     // Catch: java.lang.Exception -> L65
                return r4
            L65:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.aig.ne.ser4.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi"
                java.lang.String r2 = "gaipormodli"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                X.0wDM r2 = X.C1776250wDM.LIZIZ
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "lora profile list failed, logId="
                r1.append(r0)
                java.lang.String r0 = X.C0GF8.LIZIZ(r4)
                r1.append(r0)
                java.lang.String r0 = ", errorMsg="
                r1.append(r0)
                java.lang.String r0 = X.C0GF8.LIZ(r4)
                r1.append(r0)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.lang.String r0 = "ai_creation_async"
                X.C1G59.LJII(r2, r0, r1)
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl.InnerAigcLoraPortraitServerApi.LJIIIIZZ(kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LJIIIZ(com.ss.android.ugc.aweme.aigc_kmp.server.model.AIReportRecordViewedRequest r6, kotlin.coroutines.Continuation<? super X.C084C> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$reportAIRecordViewed$1
                if (r0 == 0) goto L20
                r4 = r7
                com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$reportAIRecordViewed$1 r4 = (com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$reportAIRecordViewed$1) r4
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
                com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$reportAIRecordViewed$1 r4 = new com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$reportAIRecordViewed$1
                r4.<init>(r5, r7)
                goto L12
            L26:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L2e:
                kotlin.ResultKt.throwOnFailure(r3)
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl.InnerAigcLoraPortraitServerApi.LIZJ     // Catch: java.lang.Exception -> L48
                java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> L48
                com.ss.android.ugc.aweme.aigc.net.server.IAigcRecordApi r0 = (com.ss.android.ugc.aweme.aigc.net.server.IAigcRecordApi) r0     // Catch: java.lang.Exception -> L48
                r4.label = r1     // Catch: java.lang.Exception -> L48
                java.lang.Object r3 = r0.reportRecordViewed(r6, r4)     // Catch: java.lang.Exception -> L48
                if (r3 != r2) goto L45
                return r2
            L42:
                kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Exception -> L48
            L45:
                X.084C r3 = (X.C084C) r3     // Catch: java.lang.Exception -> L48
                return r3
            L48:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.aig.ne.ser4.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi"
                java.lang.String r2 = "reportAIRecordViewed"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                X.0GDz r2 = X.C416320GDz.LIZIZ
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "ai ugc fusion report record viewed failed, logId="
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
                r3 = 0
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl.InnerAigcLoraPortraitServerApi.LJIIIZ(com.ss.android.ugc.aweme.aigc_kmp.server.model.AIReportRecordViewedRequest, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZ(X.C0GI9 r7, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$createAiPortraitModel$1
                if (r0 == 0) goto L23
                r5 = r8
                com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$createAiPortraitModel$1 r5 = (com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$createAiPortraitModel$1) r5
                int r2 = r5.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L23
                int r2 = r2 - r1
                r5.label = r2
            L12:
                java.lang.Object r4 = r5.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r5.label
                r2 = 2
                r1 = 1
                if (r0 == 0) goto L31
                if (r0 == r1) goto L47
                if (r0 != r2) goto L29
                goto L5a
            L23:
                com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$createAiPortraitModel$1 r5 = new com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$createAiPortraitModel$1
                r5.<init>(r6, r8)
                goto L12
            L29:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L31:
                kotlin.ResultKt.throwOnFailure(r4)
                boolean r0 = com.ss.android.ugc.aweme.aigc.ab.AigcRequestUseKmp.LIZ()     // Catch: java.lang.Exception -> L60
                if (r0 == 0) goto L4d
                X.0GH9 r0 = LJII()     // Catch: java.lang.Exception -> L60
                r5.label = r1     // Catch: java.lang.Exception -> L60
                java.lang.Object r4 = com.bytedance.kmp.aweme.AwemeCreationAigcApiApi.LIZIZ(r7, r0, r5)     // Catch: java.lang.Exception -> L60
                if (r4 != r3) goto L4a
                return r3
            L47:
                kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L60
            L4a:
                com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse r4 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse) r4     // Catch: java.lang.Exception -> L60
                return r4
            L4d:
                com.ss.android.ugc.aweme.aigc.net.server.IAigcLoraRetrofitApi r0 = LJI()     // Catch: java.lang.Exception -> L60
                r5.label = r2     // Catch: java.lang.Exception -> L60
                java.lang.Object r4 = r0.createAiProfileModel(r7, r5)     // Catch: java.lang.Exception -> L60
                if (r4 != r3) goto L5d
                return r3
            L5a:
                kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L60
            L5d:
                com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse r4 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AiProfileTaskResponse) r4     // Catch: java.lang.Exception -> L60
                return r4
            L60:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.aig.ne.ser4.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi"
                java.lang.String r2 = "createAiPortraitModel"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                X.0wDM r2 = X.C1776250wDM.LIZIZ
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "lora create portrait failed, logId="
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
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl.InnerAigcLoraPortraitServerApi.LIZ(X.0GI9, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZIZ(com.ss.android.ugc.aweme.aigc_kmp.server.model.AITaskDeleteRequest r7, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.aigc_kmp.server.model.AITaskDeleteResponse> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$deleteAITask$1
                if (r0 == 0) goto L23
                r5 = r8
                com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$deleteAITask$1 r5 = (com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$deleteAITask$1) r5
                int r2 = r5.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L23
                int r2 = r2 - r1
                r5.label = r2
            L12:
                java.lang.Object r4 = r5.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r5.label
                r2 = 2
                r1 = 1
                if (r0 == 0) goto L31
                if (r0 == r1) goto L47
                if (r0 != r2) goto L29
                goto L5a
            L23:
                com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$deleteAITask$1 r5 = new com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$deleteAITask$1
                r5.<init>(r6, r8)
                goto L12
            L29:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L31:
                kotlin.ResultKt.throwOnFailure(r4)
                boolean r0 = com.ss.android.ugc.aweme.aigc.ab.AigcRequestUseKmp.LIZ()     // Catch: java.lang.Exception -> L60
                if (r0 == 0) goto L4d
                X.0GH9 r0 = LJII()     // Catch: java.lang.Exception -> L60
                r5.label = r1     // Catch: java.lang.Exception -> L60
                java.lang.Object r4 = com.bytedance.kmp.aweme.AwemeCreationAigcApiApi.LIZ(r7, r0, r5)     // Catch: java.lang.Exception -> L60
                if (r4 != r3) goto L4a
                return r3
            L47:
                kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L60
            L4a:
                com.ss.android.ugc.aweme.aigc_kmp.server.model.AITaskDeleteResponse r4 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AITaskDeleteResponse) r4     // Catch: java.lang.Exception -> L60
                return r4
            L4d:
                com.ss.android.ugc.aweme.aigc.net.server.IAigcLoraRetrofitApi r0 = LJI()     // Catch: java.lang.Exception -> L60
                r5.label = r2     // Catch: java.lang.Exception -> L60
                java.lang.Object r4 = r0.deleteAITask(r7, r5)     // Catch: java.lang.Exception -> L60
                if (r4 != r3) goto L5d
                return r3
            L5a:
                kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L60
            L5d:
                com.ss.android.ugc.aweme.aigc_kmp.server.model.AITaskDeleteResponse r4 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AITaskDeleteResponse) r4     // Catch: java.lang.Exception -> L60
                return r4
            L60:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.aig.ne.ser4.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi"
                java.lang.String r2 = "deleteAITask"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                X.0wDM r2 = X.C1776250wDM.LIZIZ
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "delete ai task request failed, logId="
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
                r4 = 0
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl.InnerAigcLoraPortraitServerApi.LIZIZ(com.ss.android.ugc.aweme.aigc_kmp.server.model.AITaskDeleteRequest, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZJ(X.C0GIO r8, kotlin.coroutines.Continuation<? super X.C474801mJ> r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$deleteAiPortraitModelList$1
                if (r0 == 0) goto L24
                r4 = r9
                com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$deleteAiPortraitModelList$1 r4 = (com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$deleteAiPortraitModelList$1) r4
                int r2 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L24
                int r2 = r2 - r1
                r4.label = r2
            L12:
                java.lang.Object r1 = r4.result
                java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                r5 = 0
                r3 = 2
                r2 = 1
                if (r0 == 0) goto L32
                if (r0 == r2) goto L51
                if (r0 != r3) goto L2a
                goto L7b
            L24:
                com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$deleteAiPortraitModelList$1 r4 = new com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$deleteAiPortraitModelList$1
                r4.<init>(r7, r9)
                goto L12
            L2a:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L32:
                kotlin.ResultKt.throwOnFailure(r1)
                boolean r0 = com.ss.android.ugc.aweme.aigc.ab.AigcRequestUseKmp.LIZ()     // Catch: java.lang.Exception -> L81
                if (r0 == 0) goto L57
                java.util.List r0 = r8.LIZ()     // Catch: java.lang.Exception -> L81
                X.0GIO r1 = new X.0GIO     // Catch: java.lang.Exception -> L81
                r1.<init>(r0, r5)     // Catch: java.lang.Exception -> L81
                X.0GH9 r0 = LJII()     // Catch: java.lang.Exception -> L81
                r4.label = r2     // Catch: java.lang.Exception -> L81
                java.lang.Object r1 = com.bytedance.kmp.aweme.AwemeCreationAigcApiApi.LIZJ(r1, r0, r4)     // Catch: java.lang.Exception -> L81
                if (r1 != r6) goto L54
                return r6
            L51:
                kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L81
            L54:
                X.01mJ r1 = (X.C474801mJ) r1     // Catch: java.lang.Exception -> L81
                return r1
            L57:
                X.0Tsv r0 = X.C2268221DjV.LIZ()     // Catch: java.lang.Exception -> L81
                X.0RSX r0 = r0.LJJLIIIJLJLI()     // Catch: java.lang.Exception -> L81
                com.google.gson.Gson r1 = r0.getGson()     // Catch: java.lang.Exception -> L81
                java.util.List r0 = r8.LIZ()     // Catch: java.lang.Exception -> L81
                java.lang.String r1 = r1.toJson(r0)     // Catch: java.lang.Exception -> L81
                com.ss.android.ugc.aweme.aigc.net.server.IAigcLoraRetrofitApi r0 = LJI()     // Catch: java.lang.Exception -> L81
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Exception -> L81
                r4.label = r3     // Catch: java.lang.Exception -> L81
                java.lang.Object r1 = r0.deleteAiPortraitModelList(r1, r4)     // Catch: java.lang.Exception -> L81
                if (r1 != r6) goto L7e
                return r6
            L7b:
                kotlin.ResultKt.throwOnFailure(r1)     // Catch: java.lang.Exception -> L81
            L7e:
                X.01mJ r1 = (X.C474801mJ) r1     // Catch: java.lang.Exception -> L81
                return r1
            L81:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.aig.ne.ser4.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi"
                java.lang.String r2 = "delaipormodli"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                X.0wDM r2 = X.C1776250wDM.LIZIZ
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "lora delete profile failed, logId="
                r1.append(r0)
                java.lang.String r0 = X.C0GF8.LIZIZ(r4)
                r1.append(r0)
                java.lang.String r0 = ", errorMsg="
                r1.append(r0)
                java.lang.String r0 = X.C0GF8.LIZ(r4)
                r1.append(r0)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.lang.String r0 = "ai_creation_async"
                X.C1G59.LJII(r2, r0, r1)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl.InnerAigcLoraPortraitServerApi.LIZJ(X.0GIO, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LJIIJ(X.C417480GIl r7, kotlin.coroutines.Continuation<? super X.C01QH> r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$updateAiPortraitModelInfo$1
                if (r0 == 0) goto L23
                r5 = r8
                com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$updateAiPortraitModelInfo$1 r5 = (com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$updateAiPortraitModelInfo$1) r5
                int r2 = r5.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L23
                int r2 = r2 - r1
                r5.label = r2
            L12:
                java.lang.Object r2 = r5.result
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r5.label
                r3 = 2
                r1 = 1
                if (r0 == 0) goto L31
                if (r0 == r1) goto L47
                if (r0 != r3) goto L29
                goto L66
            L23:
                com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$updateAiPortraitModelInfo$1 r5 = new com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi$updateAiPortraitModelInfo$1
                r5.<init>(r6, r8)
                goto L12
            L29:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L31:
                kotlin.ResultKt.throwOnFailure(r2)
                boolean r0 = com.ss.android.ugc.aweme.aigc.ab.AigcRequestUseKmp.LIZ()     // Catch: java.lang.Exception -> L6c
                if (r0 == 0) goto L4d
                X.0GH9 r0 = LJII()     // Catch: java.lang.Exception -> L6c
                r5.label = r1     // Catch: java.lang.Exception -> L6c
                java.lang.Object r2 = com.bytedance.kmp.aweme.AwemeCreationAigcApiApi.LJFF(r7, r0, r5)     // Catch: java.lang.Exception -> L6c
                if (r2 != r4) goto L4a
                return r4
            L47:
                kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Exception -> L6c
            L4a:
                X.01QH r2 = (X.C01QH) r2     // Catch: java.lang.Exception -> L6c
                return r2
            L4d:
                com.ss.android.ugc.aweme.aigc.net.server.IAigcLoraRetrofitApi r2 = LJI()     // Catch: java.lang.Exception -> L6c
                int r1 = r7.LIZIZ()     // Catch: java.lang.Exception -> L6c
                java.lang.String r0 = r7.LIZ()     // Catch: java.lang.Exception -> L6c
                if (r0 != 0) goto L5d
                java.lang.String r0 = ""
            L5d:
                r5.label = r3     // Catch: java.lang.Exception -> L6c
                java.lang.Object r2 = r2.updateAiPortraitModelInfo(r1, r0, r5)     // Catch: java.lang.Exception -> L6c
                if (r2 != r4) goto L69
                return r4
            L66:
                kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Exception -> L6c
            L69:
                X.01QH r2 = (X.C01QH) r2     // Catch: java.lang.Exception -> L6c
                return r2
            L6c:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.aig.ne.ser4.AigcLoraBusinessServerImpl$InnerAigcLoraPortraitServerApi"
                java.lang.String r2 = "uaipormodi"
                java.lang.String r1 = "java/lang/Exception"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                X.0wDM r2 = X.C1776250wDM.LIZIZ
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "update lora portrait failed, logId="
                r1.append(r0)
                java.lang.String r0 = X.C0GF8.LIZIZ(r4)
                r1.append(r0)
                java.lang.String r0 = ", errorMsg="
                r1.append(r0)
                java.lang.String r0 = X.C0GF8.LIZ(r4)
                r1.append(r0)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                java.lang.String r0 = "ai_creation_async"
                X.C1G59.LJII(r2, r0, r1)
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl.InnerAigcLoraPortraitServerApi.LJIIJ(X.0GIl, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object LIZLLL(X.C0GQD r14, kotlin.coroutines.Continuation<? super X.C0GPC> r15) {
            /*
                Method dump skipped, instructions count: 283
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.net.server.AigcLoraBusinessServerImpl.InnerAigcLoraPortraitServerApi.LIZLLL(X.0GQD, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public static Object LIZJ(Continuation continuation) {
        return InnerAigcLoraPortraitServerApi.LIZ.LJIIIIZZ(continuation);
    }

    public static Object LIZLLL(String str, Continuation continuation) {
        InnerAigcLoraPortraitServerApi innerAigcLoraPortraitServerApi = InnerAigcLoraPortraitServerApi.LIZ;
        C0GI9 c0gi9 = new C0GI9(CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, Boxing.boxBoolean(true), null, null, null, null, null, null, str, null);
        if (AIGCRetryConfig.LIZ()) {
            c0gi9.LIZ(Boxing.boxBoolean(false));
        }
        return innerAigcLoraPortraitServerApi.LIZ(c0gi9, continuation);
    }

    public static Object LIZ(List list, String str, String str2, String str3, Boolean bool, Boolean bool2, LoraUgcPrompt loraUgcPrompt, Boolean bool3, IAIGCLoraService.Business business, String str4, boolean z, Continuation continuation) {
        int i;
        InnerAigcLoraPortraitServerApi innerAigcLoraPortraitServerApi = InnerAigcLoraPortraitServerApi.LIZ;
        if (business != IAIGCLoraService.Business.IM_EXTERNAL_SHARE && business != IAIGCLoraService.Business.IM_GROUP_CHAT) {
            i = 0;
        } else {
            i = 1;
        }
        C0GI9 c0gi9 = new C0GI9(list, str, str2, str3, null, bool, bool2, loraUgcPrompt, bool3, null, null, null, str4, Boxing.boxInt(i));
        if (AIGCRetryConfig.LIZ()) {
            c0gi9.LIZ(Boxing.boxBoolean(z));
        }
        return innerAigcLoraPortraitServerApi.LIZ(c0gi9, continuation);
    }
}
