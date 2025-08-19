package com.ss.android.ugc.aweme.pad_impl.channel.common.page;

import X.C10CQ;
import X.C1765910vwg;
import X.C1765920vwh;
import X.InterfaceC19248110Bw;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.common.page.BasePadGridTabFragment$initDataExposureListener$1", f = "BasePadGridTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class BasePadGridTabFragment$initDataExposureListener$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ BasePadGridTabFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePadGridTabFragment$initDataExposureListener$1(BasePadGridTabFragment basePadGridTabFragment, Continuation<? super BasePadGridTabFragment$initDataExposureListener$1> continuation) {
        super(2, continuation);
        this.this$0 = basePadGridTabFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BasePadGridTabFragment$initDataExposureListener$1(this.this$0, continuation);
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
            BasePadGridTabFragment basePadGridTabFragment = this.this$0;
            C10CQ c10cq = new C10CQ(basePadGridTabFragment.w, new InterfaceC19248110Bw() { // from class: X.10BU
                @Override // X.InterfaceC19248110Bw
                public final void LIZIZ(AbstractC192398108r abstractC192398108r) {
                    if (abstractC192398108r instanceof C10BO) {
                        ((C10BO) abstractC192398108r).j2();
                    } else if (!(abstractC192398108r instanceof C10BY) && !(abstractC192398108r instanceof C19246510Bg) && !(abstractC192398108r instanceof AbstractC19245310Au)) {
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC19248110Bw
                public final void LIZ(AbstractC192398108r abstractC192398108r) {
                    String strLIZLLL;
                    if (abstractC192398108r instanceof C10BO) {
                        ((C10BO) abstractC192398108r).k2();
                        return;
                    }
                    if (abstractC192398108r instanceof C10BY) {
                        C19246010Bb c19246010Bb = (C19246010Bb) abstractC192398108r.a;
                        if (c19246010Bb == null) {
                            return;
                        }
                        String str = c19246010Bb.LIZIZ;
                        C19245910Ba c19245910Ba = (C19245910Ba) c19246010Bb.LIZ.LIZJ();
                        String strLJ = null;
                        if (c19245910Ba != null) {
                            strLIZLLL = c19245910Ba.LIZLLL();
                        } else {
                            strLIZLLL = null;
                        }
                        C19245910Ba c19245910Ba2 = (C19245910Ba) c19246010Bb.LIZ.LIZJ();
                        if (c19245910Ba2 != null) {
                            strLJ = c19245910Ba2.LJ();
                        }
                        C19248510Ca.LIZLLL(str, strLIZLLL, strLJ);
                        return;
                    }
                    if ((abstractC192398108r instanceof C19246510Bg) || !(abstractC192398108r instanceof AbstractC19245310Au)) {
                        return;
                    }
                    AbstractC19245310Au abstractC19245310Au = (AbstractC19245310Au) abstractC192398108r;
                    C192424109r c192424109r = abstractC19245310Au.g;
                    C10CF.LIZLLL(c192424109r.LJ, c192424109r.LJFF, c192424109r.LJI, (C19244810Ap) abstractC19245310Au.a);
                }
            }, basePadGridTabFragment.n.LIZ, true);
            C1765910vwg c1765910vwgLIZ = C1765920vwh.LIZ(this.this$0.n.LIZ);
            if (c1765910vwgLIZ != null) {
                c1765910vwgLIZ.LIZ(c10cq);
            }
            basePadGridTabFragment.z = c10cq;
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
