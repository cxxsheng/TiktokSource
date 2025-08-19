package com.ss.android.ugc.aweme.mix.flow;

import com.ss.android.ugc.aweme.mix.api.MixDetailApi;
import com.ss.android.ugc.aweme.mix.model.MixInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mix.flow.CompilationCollectionListFlow$insertCompilation$response$1", f = "CompilationCollectionListFlow.kt", i = {}, l = {146}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class CompilationCollectionListFlow$insertCompilation$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super MixInfo>, Object> {
    public final /* synthetic */ String $mixId;
    public int label;
    public final /* synthetic */ CompilationCollectionListFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompilationCollectionListFlow$insertCompilation$response$1(CompilationCollectionListFlow compilationCollectionListFlow, String str, Continuation<? super CompilationCollectionListFlow$insertCompilation$response$1> continuation) {
        super(2, continuation);
        this.this$0 = compilationCollectionListFlow;
        this.$mixId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CompilationCollectionListFlow$insertCompilation$response$1(this.this$0, this.$mixId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super MixInfo> continuation) {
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
            MixDetailApi mixDetailApi = (MixDetailApi) this.this$0.B.getValue();
            String str = this.$mixId;
            this.label = 1;
            obj = mixDetailApi.getSuspendMixInfo(str, false, "app", this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
