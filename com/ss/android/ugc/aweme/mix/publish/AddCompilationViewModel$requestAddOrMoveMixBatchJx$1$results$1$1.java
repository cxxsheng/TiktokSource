package com.ss.android.ugc.aweme.mix.publish;

import X.C090P;
import Y.AConsumerS92S0100000_4;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mix.api.MixDetailApi;
import com.ss.android.ugc.aweme.mix.model.MixItemMoveResponse;
import io.reactivex.schedulers.Schedulers;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel$requestAddOrMoveMixBatchJx$1$results$1$1", f = "AddCompilationViewModel.kt", i = {0}, l = {217}, m = "invokeSuspend", n = {"type"}, s = {"I$0"})
/* loaded from: classes45.dex */
public final class AddCompilationViewModel$requestAddOrMoveMixBatchJx$1$results$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C090P>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ boolean $isAdd;
    public final /* synthetic */ String $itemId;
    public final /* synthetic */ String $targetMixId;
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ AddCompilationViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddCompilationViewModel$requestAddOrMoveMixBatchJx$1$results$1$1(boolean z, Aweme aweme, String str, AddCompilationViewModel addCompilationViewModel, String str2, Continuation<? super AddCompilationViewModel$requestAddOrMoveMixBatchJx$1$results$1$1> continuation) {
        super(2, continuation);
        this.$isAdd = z;
        this.$aweme = aweme;
        this.$itemId = str;
        this.this$0 = addCompilationViewModel;
        this.$targetMixId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddCompilationViewModel$requestAddOrMoveMixBatchJx$1$results$1$1(this.$isAdd, this.$aweme, this.$itemId, this.this$0, this.$targetMixId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C090P> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        Object result = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    i = this.I$0;
                    ResultKt.throwOnFailure(result);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(result);
                if (this.$isAdd) {
                    i = 0;
                } else {
                    i = 1;
                }
                AddCompilationViewModel addCompilationViewModel = this.this$0;
                String str = this.$itemId;
                String str2 = this.$targetMixId;
                this.L$0 = addCompilationViewModel;
                this.L$1 = str;
                this.L$2 = str2;
                this.I$0 = i;
                this.label = 1;
                final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                cancellableContinuationImpl.invokeOnCancellation(new ALambdaS888S0100000_4(((MixDetailApi) addCompilationViewModel.a.getValue()).addOrMoveMix(str, str2, i).subscribeOn(Schedulers.io()).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS888S0100000_4((CancellableContinuation) cancellableContinuationImpl, (CancellableContinuation<? super Boolean>) 587), 26), new AConsumerS92S0100000_4((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.mix.publish.AddCompilationViewModel$requestAddOrMoveMixBatchJx$1$results$1$1$response$1$disposable$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        Throwable th2 = th;
                        CancellableContinuation<MixItemMoveResponse> cancellableContinuation = cancellableContinuationImpl;
                        Intrinsics.checkNotNull(th2);
                        Object objCreateFailure = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure);
                        cancellableContinuation.resumeWith(objCreateFailure);
                        return Unit.INSTANCE;
                    }
                }, 26)), 586));
                result = cancellableContinuationImpl.getResult();
                if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(this);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new C090P((MixItemMoveResponse) result, this.$aweme, this.$itemId, i, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.pu.AddCompilationViewModel$requestAddOrMoveMixBatchJx$1$results$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            return new C090P(null, this.$aweme, this.$itemId, !this.$isAdd ? 1 : 0, false);
        }
    }
}
