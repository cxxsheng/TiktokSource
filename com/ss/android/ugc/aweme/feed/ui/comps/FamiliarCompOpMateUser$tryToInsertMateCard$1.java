package com.ss.android.ugc.aweme.feed.ui.comps;

import X.AbstractC1023740cdd;
import X.C1023480cdD;
import X.C1023730cdc;
import X.C1025110cfq;
import X.InterfaceC1023790cdi;
import com.ss.android.ugc.aweme.familiar.card.FamiliarFeedMateInserter;
import com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.exp.FTFeedOptExp;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompOpMateUser$tryToInsertMateCard$1", f = "FamiliarCompOpMateUser.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class FamiliarCompOpMateUser$tryToInsertMateCard$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<FamiliarFeed> $data;
    public int label;
    public final /* synthetic */ FamiliarCompOpMateUser this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FamiliarCompOpMateUser$tryToInsertMateCard$1(List<? extends FamiliarFeed> list, FamiliarCompOpMateUser familiarCompOpMateUser, Continuation<? super FamiliarCompOpMateUser$tryToInsertMateCard$1> continuation) {
        super(2, continuation);
        this.$data = list;
        this.this$0 = familiarCompOpMateUser;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FamiliarCompOpMateUser$tryToInsertMateCard$1(this.$data, this.this$0, continuation);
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
            FamiliarFeedMateInserter familiarFeedMateInserter = FamiliarFeedMateInserter.LIZ;
            List<FamiliarFeed> list = this.$data;
            int currentPosition = this.this$0.a.feedDataContext().getCurrentPosition();
            this.label = 1;
            obj = familiarFeedMateInserter.LIZ(list, null, currentPosition, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AbstractC1023740cdd abstractC1023740cdd = (AbstractC1023740cdd) obj;
        if (abstractC1023740cdd instanceof C1023730cdc) {
            if (FTFeedOptExp.LIZ()) {
                C1023480cdD c1023480cdDLJLIL = this.this$0.LJLIL();
                if (c1023480cdDLJLIL != null) {
                    C1023730cdc c1023730cdc = (C1023730cdc) abstractC1023740cdd;
                    c1023480cdDLJLIL.rN(c1023730cdc.LIZ, c1023730cdc.LIZIZ, 0, FTFeedCRUDScene.FAMILIAR_COMP_OP_MATE_USER);
                }
            } else {
                InterfaceC1023790cdi interfaceC1023790cdiLIZJ = C1025110cfq.LIZJ();
                if (interfaceC1023790cdiLIZJ != null) {
                    C1023730cdc c1023730cdc2 = (C1023730cdc) abstractC1023740cdd;
                    interfaceC1023790cdiLIZJ.rN(c1023730cdc2.LIZ, c1023730cdc2.LIZIZ, 0, FTFeedCRUDScene.FAMILIAR_COMP_OP_MATE_USER);
                }
            }
            this.this$0.LJLJJLL();
        }
        return Unit.INSTANCE;
    }
}
