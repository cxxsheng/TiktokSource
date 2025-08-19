package com.ss.android.ugc.aweme.profile.panda.network;

import X.C411430Fxy;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt$callProfileApiV2$3", f = "PandaNetwork.kt", i = {}, l = {105, 120, NitaOptAB.OPEN_ALL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PandaNetworkKt$callProfileApiV2$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ PandaNetApi $api;

    /* JADX INFO: Incorrect field signature: TReq; */
    public final /* synthetic */ C411430Fxy $reqParam;
    public final /* synthetic */ Function1<PandaNetWithReqParam<Req, Res>, Unit> $workBlock;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Incorrect types in method signature: (Lkotlin/jvm/functions/Function1<-Lcom/ss/android/ugc/aweme/profile/panda/network/PandaNetWithReqParam<TReq;TRes;>;Lkotlin/Unit;>;TReq;Lcom/ss/android/ugc/aweme/profile/panda/network/PandaNetApi;Lkotlin/coroutines/Continuation<-Lcom/ss/android/ugc/aweme/profile/panda/network/PandaNetworkKt$callProfileApiV2$3;>;)V */
    public PandaNetworkKt$callProfileApiV2$3(Function1 function1, C411430Fxy c411430Fxy, PandaNetApi pandaNetApi, Continuation continuation) {
        super(2, continuation);
        this.$workBlock = function1;
        this.$reqParam = c411430Fxy;
        this.$api = pandaNetApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PandaNetworkKt$callProfileApiV2$3(this.$workBlock, this.$reqParam, this.$api, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt$callProfileApiV2$3$2", f = "PandaNetwork.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt$callProfileApiV2$3$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: Incorrect field signature: TReq; */
        public final /* synthetic */ C411430Fxy $reqParam;
        public final /* synthetic */ Throwable $t;
        public final /* synthetic */ PandaNetWithReqParam<Req, Res> $workFlow;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Incorrect types in method signature: (Lcom/ss/android/ugc/aweme/profile/panda/network/PandaNetWithReqParam<TReq;TRes;>;TReq;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation<-Lcom/ss/android/ugc/aweme/profile/panda/network/PandaNetworkKt$callProfileApiV2$3$2;>;)V */
        public AnonymousClass2(PandaNetWithReqParam pandaNetWithReqParam, C411430Fxy c411430Fxy, Throwable th, Continuation continuation) {
            super(2, continuation);
            this.$workFlow = pandaNetWithReqParam;
            this.$reqParam = c411430Fxy;
            this.$t = th;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$workFlow, this.$reqParam, this.$t, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Function2<? super Req, ? super Throwable, Unit> function2 = this.$workFlow.LJ;
                if (function2 != 0) {
                    function2.invoke(this.$reqParam, this.$t);
                }
                Function1<? super Req, Unit> function1 = this.$workFlow.LJFF;
                if (function1 != 0) {
                    function1.invoke(this.$reqParam);
                    return Unit.INSTANCE;
                }
                return null;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt$callProfileApiV2$3$3", f = "PandaNetwork.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt$callProfileApiV2$3$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ PandaNetApi $api;

        /* JADX INFO: Incorrect field signature: TReq; */
        public final /* synthetic */ C411430Fxy $reqParam;
        public final /* synthetic */ Object $response;
        public final /* synthetic */ long $startTime;
        public final /* synthetic */ PandaNetWithReqParam<Req, Res> $workFlow;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Incorrect types in method signature: (Ljava/lang/Object;Lcom/ss/android/ugc/aweme/profile/panda/network/PandaNetWithReqParam<TReq;TRes;>;TReq;Lcom/ss/android/ugc/aweme/profile/panda/network/PandaNetApi;JLkotlin/coroutines/Continuation<-Lcom/ss/android/ugc/aweme/profile/panda/network/PandaNetworkKt$callProfileApiV2$3$3;>;)V */
        public AnonymousClass3(Object obj, PandaNetWithReqParam pandaNetWithReqParam, C411430Fxy c411430Fxy, PandaNetApi pandaNetApi, long j, Continuation continuation) {
            super(2, continuation);
            this.$response = obj;
            this.$workFlow = pandaNetWithReqParam;
            this.$reqParam = c411430Fxy;
            this.$api = pandaNetApi;
            this.$startTime = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$response, this.$workFlow, this.$reqParam, this.$api, this.$startTime, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x003a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r6.label
                if (r0 != 0) goto L89
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r2 = r6.$response
                if (r2 != 0) goto L42
                r2 = 0
            Lf:
                java.lang.Object r0 = r6.$response
                java.lang.Class r0 = r0.getClass()
                java.lang.String r1 = r0.getName()
                java.lang.String r0 = "getName(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                com.ss.android.ugc.aweme.profile.panda.network.IPandaNetResult r2 = com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt.LIZJ(r2, r1)
                X.0Fxy r1 = r6.$reqParam
                com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi r0 = r6.$api
                com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt.LIZLLL(r1, r0, r2)
                com.ss.android.ugc.aweme.profile.panda.network.PandaNetWithReqParam<Req, Res> r0 = r6.$workFlow
                kotlin.jvm.functions.Function2<? super Req, ? super java.lang.Throwable, kotlin.Unit> r1 = r0.LJ
                if (r1 == 0) goto L34
                X.0Fxy r0 = r6.$reqParam
                r1.invoke(r0, r2)
            L34:
                com.ss.android.ugc.aweme.profile.panda.network.PandaNetWithReqParam<Req, Res> r0 = r6.$workFlow
                kotlin.jvm.functions.Function1<? super Req, kotlin.Unit> r1 = r0.LJFF
                if (r1 == 0) goto L3f
                X.0Fxy r0 = r6.$reqParam
                r1.invoke(r0)
            L3f:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L42:
                com.ss.android.ugc.aweme.profile.panda.network.PandaNetWithReqParam<Req, Res> r0 = r6.$workFlow
                kotlin.jvm.functions.Function2<? super Req, ? super Res, java.lang.Boolean> r1 = r0.LIZLLL
                X.0Fxy r0 = r6.$reqParam
                java.lang.Object r0 = r1.invoke(r0, r2)
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto Lf
                com.ss.android.ugc.aweme.profile.panda.network.PandaNetWithReqParam<Req, Res> r0 = r6.$workFlow
                kotlin.jvm.functions.Function2<? super Req, ? super Res, kotlin.Unit> r1 = r0.LIZJ
                if (r1 == 0) goto L5f
                X.0Fxy r0 = r6.$reqParam
                r1.invoke(r0, r2)
            L5f:
                java.lang.Class<com.ss.android.ugc.aweme.profile.panda.network.IPandaNetUrl> r0 = com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkRetrofitMaker.LIZ
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi r0 = r6.$api
                java.lang.String r0 = r0.name()
                r1.append(r0)
                java.lang.String r0 = " request successful!"
                r1.append(r0)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkRetrofitMaker.LIZ(r0)
                X.0Fxy r5 = r6.$reqParam
                com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi r4 = r6.$api
                long r2 = java.lang.System.currentTimeMillis()
                long r0 = r6.$startTime
                long r2 = r2 - r0
                com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt.LJ(r5, r4, r2)
                goto L34
            L89:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt$callProfileApiV2$3.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt$callProfileApiV2$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
