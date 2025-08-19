package com.ss.android.ugc.aweme.choosemusic.discoverynew;

import X.C391070FEw;
import com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryRepo;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.ss.android.ugc.aweme.choosemusic.discoverynew.NewMusicDiscoveryRepo$combinationState$2$1", f = "NewMusicDiscoveryRepo.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NewMusicDiscoveryRepo$combinationState$2$1 extends SuspendLambda implements Function3<C391070FEw, NewMusicDiscoveryRepo.LoadStatus, Continuation<? super Pair<? extends C391070FEw, ? extends NewMusicDiscoveryRepo.LoadStatus>>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    public NewMusicDiscoveryRepo$combinationState$2$1(Continuation<? super NewMusicDiscoveryRepo$combinationState$2$1> continuation) {
        super(3, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(C391070FEw c391070FEw, NewMusicDiscoveryRepo.LoadStatus loadStatus, Continuation<? super Pair<C391070FEw, ? extends NewMusicDiscoveryRepo.LoadStatus>> continuation) {
        NewMusicDiscoveryRepo$combinationState$2$1 newMusicDiscoveryRepo$combinationState$2$1 = new NewMusicDiscoveryRepo$combinationState$2$1(continuation);
        newMusicDiscoveryRepo$combinationState$2$1.L$0 = c391070FEw;
        newMusicDiscoveryRepo$combinationState$2$1.L$1 = loadStatus;
        return newMusicDiscoveryRepo$combinationState$2$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(C391070FEw c391070FEw, NewMusicDiscoveryRepo.LoadStatus loadStatus, Continuation<? super Pair<? extends C391070FEw, ? extends NewMusicDiscoveryRepo.LoadStatus>> continuation) {
        return invoke2(c391070FEw, loadStatus, (Continuation<? super Pair<C391070FEw, ? extends NewMusicDiscoveryRepo.LoadStatus>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return new Pair(this.L$0, this.L$1);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
