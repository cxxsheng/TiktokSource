package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import X.C1855820yHh;
import X.C1855890yHo;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.db.IncentiveChatDatabase;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.db.IncentiveChatDbHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$queryDbRelationProgress$1$relationProgress$1", f = "IncentiveChatModelImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class IncentiveChatModelImpl$queryDbRelationProgress$1$relationProgress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1855820yHh>, Object> {
    public final /* synthetic */ String $relationId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatModelImpl$queryDbRelationProgress$1$relationProgress$1(String str, Continuation<? super IncentiveChatModelImpl$queryDbRelationProgress$1$relationProgress$1> continuation) {
        super(2, continuation);
        this.$relationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveChatModelImpl$queryDbRelationProgress$1$relationProgress$1(this.$relationId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1855820yHh> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IncentiveChatDatabase incentiveChatDatabaseLIZJ = IncentiveChatDbHelper.LIZ.LIZJ();
            if (incentiveChatDatabaseLIZJ != null) {
                C1855890yHo c1855890yHoLJI = incentiveChatDatabaseLIZJ.LIZJ().LJI(this.$relationId);
                if (c1855890yHoLJI != null) {
                    C1855820yHh c1855820yHh = new C1855820yHh(null, null, null, 0L, 0L, false, 0L, 0L, 0, null, null, null, null);
                    c1855820yHh.LJIJJ(c1855890yHoLJI.LIZ);
                    c1855820yHh.LJIJI(c1855890yHoLJI.LIZLLL);
                    c1855820yHh.LJIILL(c1855890yHoLJI.LIZIZ);
                    c1855820yHh.LJIILLIIL(c1855890yHoLJI.LIZJ);
                    c1855820yHh.LJIJ(c1855890yHoLJI.LJFF);
                    c1855820yHh.LJJ(c1855890yHoLJI.LJ);
                    c1855820yHh.LJJI(c1855890yHoLJI.LJI);
                    c1855820yHh.LJIJJLI(c1855890yHoLJI.LJII);
                    c1855820yHh.LJIIZILJ(c1855890yHoLJI.LJIIIIZZ);
                    c1855820yHh.LJIILJJIL(c1855890yHoLJI.LJIIIZ);
                    c1855820yHh.LJIL(c1855890yHoLJI.LJIIJ);
                    return c1855820yHh;
                }
                return null;
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
