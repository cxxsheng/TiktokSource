package com.ss.android.ugc.aweme.servicimpl.aicreation.data;

import X.C418430GMc;
import com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getValidRemoteRefImageExtra$fixRemoteRefImageUri512PJob$1", f = "AIGCUgcFusionToolsRefImageProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AIGCUgcFusionToolsRefImageProcessor$getValidRemoteRefImageExtra$fixRemoteRefImageUri512PJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Deferred<? extends C418430GMc>>, Object> {
    public final /* synthetic */ String $cover;
    public final /* synthetic */ String $coverLocalPath;
    public final /* synthetic */ C418430GMc $originRemoteRefImageExtra;
    public final /* synthetic */ AigcRemoteRefImageResource $remoteRefImageResource;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AIGCUgcFusionToolsRefImageProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsRefImageProcessor$getValidRemoteRefImageExtra$fixRemoteRefImageUri512PJob$1(String str, String str2, C418430GMc c418430GMc, AIGCUgcFusionToolsRefImageProcessor aIGCUgcFusionToolsRefImageProcessor, AigcRemoteRefImageResource aigcRemoteRefImageResource, Continuation<? super AIGCUgcFusionToolsRefImageProcessor$getValidRemoteRefImageExtra$fixRemoteRefImageUri512PJob$1> continuation) {
        super(2, continuation);
        this.$coverLocalPath = str;
        this.$cover = str2;
        this.$originRemoteRefImageExtra = c418430GMc;
        this.this$0 = aIGCUgcFusionToolsRefImageProcessor;
        this.$remoteRefImageResource = aigcRemoteRefImageResource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AIGCUgcFusionToolsRefImageProcessor$getValidRemoteRefImageExtra$fixRemoteRefImageUri512PJob$1 aIGCUgcFusionToolsRefImageProcessor$getValidRemoteRefImageExtra$fixRemoteRefImageUri512PJob$1 = new AIGCUgcFusionToolsRefImageProcessor$getValidRemoteRefImageExtra$fixRemoteRefImageUri512PJob$1(this.$coverLocalPath, this.$cover, this.$originRemoteRefImageExtra, this.this$0, this.$remoteRefImageResource, continuation);
        aIGCUgcFusionToolsRefImageProcessor$getValidRemoteRefImageExtra$fixRemoteRefImageUri512PJob$1.L$0 = obj;
        return aIGCUgcFusionToolsRefImageProcessor$getValidRemoteRefImageExtra$fixRemoteRefImageUri512PJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Deferred<? extends C418430GMc>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Deferred<C418430GMc>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Deferred<C418430GMc>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new AnonymousClass1(this.$coverLocalPath, this.$cover, this.$originRemoteRefImageExtra, this.this$0, this.$remoteRefImageResource, null), 3, null);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getValidRemoteRefImageExtra$fixRemoteRefImageUri512PJob$1$1", f = "AIGCUgcFusionToolsRefImageProcessor.kt", i = {1, 2, 2, 3, 3}, l = {255, 277, 293, 296}, m = "invokeSuspend", n = {"fixedLocalPath", "fixedLocalPath", "checkResult", "checkResult", "resizeCoverServerPath512P"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getValidRemoteRefImageExtra$fixRemoteRefImageUri512PJob$1$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C418430GMc>, Object> {
        public final /* synthetic */ String $cover;
        public final /* synthetic */ String $coverLocalPath;
        public final /* synthetic */ C418430GMc $originRemoteRefImageExtra;
        public final /* synthetic */ AigcRemoteRefImageResource $remoteRefImageResource;
        public Object L$0;
        public Object L$1;
        public int label;
        public final /* synthetic */ AIGCUgcFusionToolsRefImageProcessor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, C418430GMc c418430GMc, AIGCUgcFusionToolsRefImageProcessor aIGCUgcFusionToolsRefImageProcessor, AigcRemoteRefImageResource aigcRemoteRefImageResource, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$coverLocalPath = str;
            this.$cover = str2;
            this.$originRemoteRefImageExtra = c418430GMc;
            this.this$0 = aIGCUgcFusionToolsRefImageProcessor;
            this.$remoteRefImageResource = aigcRemoteRefImageResource;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$coverLocalPath, this.$cover, this.$originRemoteRefImageExtra, this.this$0, this.$remoteRefImageResource, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C418430GMc> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0042  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x0125 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0133  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x0144 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0145  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0158  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x01a3 A[RETURN] */
        /* JADX WARN: Type inference failed for: r13v0 */
        /* JADX WARN: Type inference failed for: r13v17 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            /*
                Method dump skipped, instructions count: 428
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor$getValidRemoteRefImageExtra$fixRemoteRefImageUri512PJob$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
