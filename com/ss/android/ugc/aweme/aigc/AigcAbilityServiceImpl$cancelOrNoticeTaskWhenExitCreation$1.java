package com.ss.android.ugc.aweme.aigc;

import X.C0GFI;
import X.C2268221DjV;
import com.ss.android.ugc.aweme.aicreation.lora.AITaskDeleteScene;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.AigcAbilityServiceImpl$cancelOrNoticeTaskWhenExitCreation$1", f = "AigcAbilityServiceImpl.kt", i = {}, l = {630}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AigcAbilityServiceImpl$cancelOrNoticeTaskWhenExitCreation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $taskId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AigcAbilityServiceImpl$cancelOrNoticeTaskWhenExitCreation$1(String str, Continuation<? super AigcAbilityServiceImpl$cancelOrNoticeTaskWhenExitCreation$1> continuation) {
        super(2, continuation);
        this.$taskId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AigcAbilityServiceImpl$cancelOrNoticeTaskWhenExitCreation$1(this.$taskId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C0GFI c0gfiLIZ = C2268221DjV.LIZ().LJJJI().LIZ();
            List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(this.$taskId);
            AITaskDeleteScene aITaskDeleteScene = AITaskDeleteScene.PUBLISH;
            this.label = 1;
            if (c0gfiLIZ.LIZJ(listListOf, aITaskDeleteScene, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
