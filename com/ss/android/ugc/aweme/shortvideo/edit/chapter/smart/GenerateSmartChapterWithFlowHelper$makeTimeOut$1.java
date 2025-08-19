package com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart;

import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterMobUtil;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.GenerateSmartChapterWithFlowHelper$makeTimeOut$1", f = "GenerateSmartChapterWithFlowHelper.kt", i = {}, l = {122, 126}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GenerateSmartChapterWithFlowHelper$makeTimeOut$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ GenerateSmartChapterWithFlowHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenerateSmartChapterWithFlowHelper$makeTimeOut$1(GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper, Continuation<? super GenerateSmartChapterWithFlowHelper$makeTimeOut$1> continuation) {
        super(2, continuation);
        this.this$0 = generateSmartChapterWithFlowHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GenerateSmartChapterWithFlowHelper$makeTimeOut$1(this.this$0, continuation);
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
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            long jLJIIIIZZ = SmartChapterConfigSettings.LIZIZ().LJIIIIZZ();
            this.label = 1;
            if (DelayKt.delay(jLJIIIIZZ, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        GenerateSmartChapterWithFlowHelper generateSmartChapterWithFlowHelper = this.this$0;
        generateSmartChapterWithFlowHelper.LJIILLIIL = true;
        generateSmartChapterWithFlowHelper.LJIILL = true;
        SmartChapterMobUtil.ResultType resultType = SmartChapterMobUtil.ResultType.TIME_OUT;
        this.label = 2;
        if (generateSmartChapterWithFlowHelper.LJIILL(resultType, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
