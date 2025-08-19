package com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component;

import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcGenerationStruct;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitRootComponent$preloadLoraWallData$1", f = "AIProfilePortraitRootComponent.kt", i = {}, l = {549}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIProfilePortraitRootComponent$preloadLoraWallData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IAICreationQueueService $aiCreationQueueService;
    public final /* synthetic */ List<AigcGenerationStruct> $recordList;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIProfilePortraitRootComponent$preloadLoraWallData$1(List<AigcGenerationStruct> list, IAICreationQueueService iAICreationQueueService, Continuation<? super AIProfilePortraitRootComponent$preloadLoraWallData$1> continuation) {
        super(2, continuation);
        this.$recordList = list;
        this.$aiCreationQueueService = iAICreationQueueService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIProfilePortraitRootComponent$preloadLoraWallData$1(this.$recordList, this.$aiCreationQueueService, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x027b A[PHI: r5
      0x027b: PHI (r5v5 java.lang.String) = (r5v1 java.lang.String), (r5v7 java.lang.String) binds: [B:130:0x0235, B:127:0x022b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 669
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitRootComponent$preloadLoraWallData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
