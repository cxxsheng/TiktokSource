package com.ss.android.ugc.aweme.im.incentive;

import X.C1737530vCu;
import X.C1749190vVi;
import X.C1749990vX0;
import X.C1752220vab;
import X.C1855070yGU;
import X.C1855780yHd;
import X.C522410KUa;
import X.InterfaceC1855770yHc;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.Iterator;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive.IIMFeedShareTaskServiceImpl$onContactsViewDetach$1", f = "IIMFeedShareTaskServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class IIMFeedShareTaskServiceImpl$onContactsViewDetach$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Set<IMContact> $flushContacts;
    public int label;
    public final /* synthetic */ IIMFeedShareTaskServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IIMFeedShareTaskServiceImpl$onContactsViewDetach$1(Set<IMContact> set, IIMFeedShareTaskServiceImpl iIMFeedShareTaskServiceImpl, Continuation<? super IIMFeedShareTaskServiceImpl$onContactsViewDetach$1> continuation) {
        super(2, continuation);
        this.$flushContacts = set;
        this.this$0 = iIMFeedShareTaskServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IIMFeedShareTaskServiceImpl$onContactsViewDetach$1(this.$flushContacts, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Long lLIZJ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Set<IMContact> set = this.$flushContacts;
            IIMFeedShareTaskServiceImpl iIMFeedShareTaskServiceImpl = this.this$0;
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                long jLJ = C522410KUa.LJ(C1749190vVi.LIZIZ(it.next()));
                iIMFeedShareTaskServiceImpl.getClass();
                C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
                C1855780yHd c1855780yHd = (C1855780yHd) GsonUtil.LJII(C1855780yHd.class, c1855070yGU.storage().LIZIZ(jLJ));
                C1855780yHd c1855780yHdLIZ = null;
                if (c1855780yHd != null) {
                    lLIZJ = c1855780yHd.LIZJ();
                } else {
                    lLIZJ = null;
                }
                if (C1749990vX0.LIZJ(lLIZJ) == C1752220vab.LIZ(C1737530vCu.LIZJ())) {
                    InterfaceC1855770yHc interfaceC1855770yHcStorage = c1855070yGU.storage();
                    if (c1855780yHd != null) {
                        c1855780yHdLIZ = C1855780yHd.LIZ(c1855780yHd, Boxing.boxInt(C1749990vX0.LIZIZ(c1855780yHd.LIZIZ()) + 1));
                    }
                    interfaceC1855770yHcStorage.LJIIIIZZ(jLJ, GsonUtil.LJIIJJI(c1855780yHdLIZ));
                } else {
                    c1855070yGU.storage().LJIIIIZZ(jLJ, GsonUtil.LJIIJJI(new C1855780yHd(Boxing.boxLong(C1752220vab.LIZ(C1737530vCu.LIZJ())), Boxing.boxInt(1))));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
