package com.ss.android.ugc.aweme.familiar.card;

import X.AbstractC1023740cdd;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.aweme.familiar.card.FamiliarFeedMateInserter$getInsertResult$insertActions$1", f = "FamiliarFeedMateInserter.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class FamiliarFeedMateInserter$getInsertResult$insertActions$1 extends SuspendLambda implements Function1<Continuation<? super AbstractC1023740cdd>, Object> {
    public final /* synthetic */ List<FamiliarFeed> $allList;
    public final /* synthetic */ boolean $isRecoup;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FamiliarFeedMateInserter$getInsertResult$insertActions$1(List<? extends FamiliarFeed> list, boolean z, Continuation<? super FamiliarFeedMateInserter$getInsertResult$insertActions$1> continuation) {
        super(1, continuation);
        this.$allList = list;
        this.$isRecoup = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new FamiliarFeedMateInserter$getInsertResult$insertActions$1(this.$allList, this.$isRecoup, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super AbstractC1023740cdd> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
            FamiliarFeedMateInserter familiarFeedMateInserter = FamiliarFeedMateInserter.LIZ;
            List<FamiliarFeed> list = this.$allList;
            boolean z = this.$isRecoup;
            this.label = 1;
            obj = familiarFeedMateInserter.LIZJ(list, z, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
