package com.ss.android.ugc.aweme.aicreation.utils;

import X.C418370GLw;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aicreation.utils.AICreationLoraJumpUtils$generateLoadingCover$1", f = "AICreationLoraJumpUtils.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AICreationLoraJumpUtils$generateLoadingCover$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C418370GLw>, Object> {
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ List<String> $joinedModelIdList;
    public final /* synthetic */ String $modelId;
    public final /* synthetic */ boolean $portraitModelIsNotFinished;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationLoraJumpUtils$generateLoadingCover$1(List<String> list, String str, boolean z, String str2, Continuation<? super AICreationLoraJumpUtils$generateLoadingCover$1> continuation) {
        super(2, continuation);
        this.$joinedModelIdList = list;
        this.$modelId = str;
        this.$portraitModelIsNotFinished = z;
        this.$creationId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AICreationLoraJumpUtils$generateLoadingCover$1 aICreationLoraJumpUtils$generateLoadingCover$1 = new AICreationLoraJumpUtils$generateLoadingCover$1(this.$joinedModelIdList, this.$modelId, this.$portraitModelIsNotFinished, this.$creationId, continuation);
        aICreationLoraJumpUtils$generateLoadingCover$1.L$0 = obj;
        return aICreationLoraJumpUtils$generateLoadingCover$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C418370GLw> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r4 = 2
            r3 = -100
            r2 = 0
            r5 = 1
            if (r0 == 0) goto L1d
            if (r0 != r5) goto L6d
            kotlin.ResultKt.throwOnFailure(r14)
        L12:
            java.lang.String r14 = (java.lang.String) r14
        L14:
            X.0GLw r1 = new X.0GLw
            if (r14 == 0) goto L19
            r3 = 0
        L19:
            r1.<init>(r14, r2, r3, r4)
            return r1
        L1d:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r7 = r13.L$0
            kotlinx.coroutines.CoroutineScope r7 = (kotlinx.coroutines.CoroutineScope) r7
            java.util.List<java.lang.String> r0 = r13.$joinedModelIdList
            if (r0 == 0) goto L42
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L42
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader r1 = com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader.LIZ
            java.lang.String r0 = r13.$modelId
            r1.getClass()
            java.lang.String r0 = com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader.LJI(r0)
            X.0GLw r1 = new X.0GLw
            if (r0 == 0) goto L3e
            r3 = 0
        L3e:
            r1.<init>(r0, r2, r3, r4)
            return r1
        L42:
            r8 = 0
            com.ss.android.ugc.aweme.aicreation.utils.AICreationLoraJumpUtils$generateLoadingCover$1$downloadTask$1 r10 = new com.ss.android.ugc.aweme.aicreation.utils.AICreationLoraJumpUtils$generateLoadingCover$1$downloadTask$1
            java.lang.String r0 = r13.$creationId
            r14 = 0
            r10.<init>(r0, r8)
            r11 = 3
            r9 = r8
            r12 = r8
            kotlinx.coroutines.Deferred r1 = kotlinx.coroutines.BuildersKt.async$default(r7, r8, r9, r10, r11, r12)
            boolean r0 = r13.$portraitModelIsNotFinished
            if (r0 == 0) goto L61
            if (r1 == 0) goto L14
            r13.label = r5
            java.lang.Object r14 = r1.await(r13)
            if (r14 != r6) goto L12
            return r6
        L61:
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader r1 = com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader.LIZ
            java.lang.String r0 = r13.$modelId
            r1.getClass()
            java.lang.String r14 = com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader.LJI(r0)
            goto L14
        L6d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aicreation.utils.AICreationLoraJumpUtils$generateLoadingCover$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
