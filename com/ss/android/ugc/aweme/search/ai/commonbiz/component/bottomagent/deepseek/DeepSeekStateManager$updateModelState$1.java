package com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.DeepSeekStateManager$updateModelState$1", f = "DeepSeekStateManager.kt", i = {}, l = {283}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class DeepSeekStateManager$updateModelState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Boolean $enableEngineDeepModel;
    public final /* synthetic */ String $modelName;
    public final /* synthetic */ Boolean $useDeepSeekDeepModel;
    public int label;
    public final /* synthetic */ DeepSeekStateManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeepSeekStateManager$updateModelState$1(DeepSeekStateManager deepSeekStateManager, String str, Boolean bool, Boolean bool2, Continuation<? super DeepSeekStateManager$updateModelState$1> continuation) {
        super(2, continuation);
        this.this$0 = deepSeekStateManager;
        this.$modelName = str;
        this.$enableEngineDeepModel = bool;
        this.$useDeepSeekDeepModel = bool2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeepSeekStateManager$updateModelState$1(this.this$0, this.$modelName, this.$enableEngineDeepModel, this.$useDeepSeekDeepModel, continuation);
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
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$modelName, this.$enableEngineDeepModel, this.$useDeepSeekDeepModel, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.DeepSeekStateManager$updateModelState$1$1", f = "DeepSeekStateManager.kt", i = {}, l = {284}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.DeepSeekStateManager$updateModelState$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Boolean $enableEngineDeepModel;
        public final /* synthetic */ String $modelName;
        public final /* synthetic */ Boolean $useDeepSeekDeepModel;
        public int label;
        public final /* synthetic */ DeepSeekStateManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DeepSeekStateManager deepSeekStateManager, String str, Boolean bool, Boolean bool2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = deepSeekStateManager;
            this.$modelName = str;
            this.$enableEngineDeepModel = bool;
            this.$useDeepSeekDeepModel = bool2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$modelName, this.$enableEngineDeepModel, this.$useDeepSeekDeepModel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:51:0x0111  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instructions count: 312
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.commonbiz.component.bottomagent.deepseek.DeepSeekStateManager$updateModelState$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
