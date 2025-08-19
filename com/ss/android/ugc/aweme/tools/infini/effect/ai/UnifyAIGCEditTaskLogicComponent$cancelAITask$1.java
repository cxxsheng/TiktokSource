package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GO5;
import X.C2274291DtI;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$cancelAITask$1", f = "UnifyAIGCEditTaskLogicComponent.kt", i = {}, l = {452, 461}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class UnifyAIGCEditTaskLogicComponent$cancelAITask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Boolean, Unit> $callback;
    public final /* synthetic */ String $taskId;
    public int label;
    public final /* synthetic */ UnifyAIGCEditTaskLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UnifyAIGCEditTaskLogicComponent$cancelAITask$1(String str, UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, Function1<? super Boolean, Unit> function1, Continuation<? super UnifyAIGCEditTaskLogicComponent$cancelAITask$1> continuation) {
        super(2, continuation);
        this.$taskId = str;
        this.this$0 = unifyAIGCEditTaskLogicComponent;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UnifyAIGCEditTaskLogicComponent$cancelAITask$1(this.$taskId, this.this$0, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$cancelAITask$1$1", f = "UnifyAIGCEditTaskLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$cancelAITask$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ UnifyAIGCEditTaskLogicComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = unifyAIGCEditTaskLogicComponent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
                C0GO5.LJI(C2274291DtI.LJ(this.this$0));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 2
            r3 = 1
            if (r0 == 0) goto L20
            if (r0 == r3) goto L40
            if (r0 != r5) goto L7a
            kotlin.ResultKt.throwOnFailure(r7)
        L11:
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r1 = r6.$callback
            if (r1 == 0) goto L1d
            r0 = 0
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            r1.invoke(r0)
        L1d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L20:
            kotlin.ResultKt.throwOnFailure(r7)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0GDy r0 = r0.LJJJI()
            X.0GFI r2 = r0.LIZ()
            java.lang.String r0 = r6.$taskId
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r0)
            com.ss.android.ugc.aweme.aicreation.lora.AITaskDeleteScene r0 = com.ss.android.ugc.aweme.aicreation.lora.AITaskDeleteScene.Loading
            r6.label = r3
            java.lang.Object r7 = r2.LIZJ(r1, r0, r6)
            if (r7 != r4) goto L43
            return r4
        L40:
            kotlin.ResultKt.throwOnFailure(r7)
        L43:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r0 = r7.booleanValue()
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent r1 = r6.this$0
            java.lang.String r0 = "terminateAITask: cancel aigc task"
            r1.E0(r0)
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent r1 = r6.this$0
            java.lang.String r0 = r6.$taskId
            r1.X8(r0)
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r1 = r6.$callback
            if (r1 == 0) goto L1d
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            r1.invoke(r0)
            goto L1d
        L65:
            kotlinx.coroutines.MainCoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$cancelAITask$1$1 r2 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$cancelAITask$1$1
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent r1 = r6.this$0
            r0 = 0
            r2.<init>(r1, r0)
            r6.label = r5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r2, r6)
            if (r0 != r4) goto L11
            return r4
        L7a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$cancelAITask$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
