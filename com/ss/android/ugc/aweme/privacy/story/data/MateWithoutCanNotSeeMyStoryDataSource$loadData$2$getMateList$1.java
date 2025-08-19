package com.ss.android.ugc.aweme.privacy.story.data;

import X.C1DCZ;
import X.C381860ErN;
import Y.AConsumerS96S0100000_8;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.socialrelation.read.query.LocalizedDataSupportNetworkQueryImpl;
import java.util.List;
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
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.privacy.story.data.MateWithoutCanNotSeeMyStoryDataSource$loadData$2$getMateList$1", f = "MateWithoutCanNotSeeMyStoryDataSource.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateWithoutCanNotSeeMyStoryDataSource$loadData$2$getMateList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends IMUser>>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ MateWithoutCanNotSeeMyStoryDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateWithoutCanNotSeeMyStoryDataSource$loadData$2$getMateList$1(MateWithoutCanNotSeeMyStoryDataSource mateWithoutCanNotSeeMyStoryDataSource, Continuation<? super MateWithoutCanNotSeeMyStoryDataSource$loadData$2$getMateList$1> continuation) {
        super(2, continuation);
        this.this$0 = mateWithoutCanNotSeeMyStoryDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateWithoutCanNotSeeMyStoryDataSource$loadData$2$getMateList$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends IMUser>> continuation) {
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
            MateWithoutCanNotSeeMyStoryDataSource mateWithoutCanNotSeeMyStoryDataSource = this.this$0;
            this.L$0 = mateWithoutCanNotSeeMyStoryDataSource;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            LocalizedDataSupportNetworkQueryImpl localizedDataSupportNetworkQueryImplLIZIZ = C1DCZ.LIZIZ.LIZLLL().LIZIZ();
            String name = mateWithoutCanNotSeeMyStoryDataSource.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            cancellableContinuationImpl.invokeOnCancellation(new ALambdaS888S0100000_4(localizedDataSupportNetworkQueryImplLIZIZ.LJFF(new C381860ErN(name)).LIZ.subscribe(new AConsumerS96S0100000_8(new ALambdaS892S0100000_8(cancellableContinuationImpl, (CancellableContinuation<? super Boolean>) 350), 25), new AConsumerS96S0100000_8(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.privacy.story.data.MateWithoutCanNotSeeMyStoryDataSource$loadData$2$getMateList$1$1$disposable$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    CancellableContinuation<List<? extends IMUser>> cancellableContinuation = cancellableContinuationImpl;
                    Intrinsics.checkNotNull(th2);
                    Object objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                    cancellableContinuation.resumeWith(objCreateFailure);
                    return Unit.INSTANCE;
                }
            }, 25)), 653));
            obj = cancellableContinuationImpl.getResult();
            if (obj == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
