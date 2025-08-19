package com.ss.android.ugc.aweme.memories.ui.guide;

import X.C0LCN;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.memories.ui.guide.AnnualMemoryGuideFragment;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.ui.guide.AnnualMemoryGuideFragment$Companion$ensureCanShow$2$1", f = "AnnualMemoryGuideFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AnnualMemoryGuideFragment$Companion$ensureCanShow$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ BizDataSchemaCompat $bizData;
    public final /* synthetic */ CancellableContinuation<C0LCN> $con;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AnnualMemoryGuideFragment$Companion$ensureCanShow$2$1(FragmentActivity fragmentActivity, BizDataSchemaCompat bizDataSchemaCompat, CancellableContinuation<? super C0LCN> cancellableContinuation, Continuation<? super AnnualMemoryGuideFragment$Companion$ensureCanShow$2$1> continuation) {
        super(2, continuation);
        this.$activity = fragmentActivity;
        this.$bizData = bizDataSchemaCompat;
        this.$con = cancellableContinuation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnnualMemoryGuideFragment$Companion$ensureCanShow$2$1(this.$activity, this.$bizData, this.$con, continuation);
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
            AnnualMemoryGuideFragment.Companion companion = AnnualMemoryGuideFragment.Companion;
            FragmentActivity fragmentActivity = this.$activity;
            BizDataSchemaCompat bizDataSchemaCompat = this.$bizData;
            ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12((CancellableContinuation) this.$con, (CancellableContinuation<Object>) 547);
            ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12((CancellableContinuation) this.$con, (CancellableContinuation<? super Boolean>) 216);
            companion.getClass();
            AnnualMemoryGuideFragment.Companion.LIZIZ(fragmentActivity, 0, bizDataSchemaCompat, aLambdaS896S0100000_12, aLambdaS843S0100000_12);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
