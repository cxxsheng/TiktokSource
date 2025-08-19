package com.ss.android.ugc.aweme.choosemusic.discoverynew;

import X.C391070FEw;
import com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryRepo;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryFragment$onViewCreated$1$1$1$1$1", f = "NewMusicDiscoveryFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NewMusicDiscoveryFragment$onViewCreated$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Pair<C391070FEw, NewMusicDiscoveryRepo.LoadStatus> $it;
    public int label;
    public final /* synthetic */ NewMusicDiscoveryFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NewMusicDiscoveryFragment$onViewCreated$1$1$1$1$1(NewMusicDiscoveryFragment newMusicDiscoveryFragment, Pair<C391070FEw, ? extends NewMusicDiscoveryRepo.LoadStatus> pair, Continuation<? super NewMusicDiscoveryFragment$onViewCreated$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = newMusicDiscoveryFragment;
        this.$it = pair;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewMusicDiscoveryFragment$onViewCreated$1$1$1$1$1(this.this$0, this.$it, continuation);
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
            this.this$0.uV().setData(this.$it.getFirst().LIZ);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
