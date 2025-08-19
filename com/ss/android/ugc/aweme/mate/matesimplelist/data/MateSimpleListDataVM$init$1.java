package com.ss.android.ugc.aweme.mate.matesimplelist.data;

import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM$init$1", f = "MateSimpleListDataVM.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class MateSimpleListDataVM$init$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MateSimpleListDataVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateSimpleListDataVM$init$1(MateSimpleListDataVM mateSimpleListDataVM, Continuation<? super MateSimpleListDataVM$init$1> continuation) {
        super(2, continuation);
        this.this$0 = mateSimpleListDataVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MateSimpleListDataVM$init$1(this.this$0, continuation);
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
            final MateSimpleListDataVM mateSimpleListDataVM = this.this$0;
            MutableSharedFlow<User> mutableSharedFlow = mateSimpleListDataVM.f.LJIIIIZZ;
            FlowCollector<? super User> flowCollector = new FlowCollector() { // from class: X.0EZF
                /* JADX WARN: Removed duplicated region for block: B:20:0x006c A[LOOP:0: B:3:0x0013->B:20:0x006c, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:28:0x0039 A[SYNTHETIC] */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
                    /*
                        r8 = this;
                        com.ss.android.ugc.aweme.profile.model.User r9 = (com.ss.android.ugc.aweme.profile.model.User) r9
                        com.ss.android.ugc.aweme.mate.matesimplelist.data.MateSimpleListDataVM r3 = r1
                        X.0X7q r0 = r3.getData()
                        java.util.List r0 = r0.getData()
                        java.util.Iterator r7 = r0.iterator()
                        r6 = 0
                        r5 = 0
                        r2 = r6
                    L13:
                        boolean r0 = r7.hasNext()
                        if (r0 == 0) goto L72
                        java.lang.Object r1 = r7.next()
                        X.0EgV r1 = (X.InterfaceC375120EgV) r1
                        boolean r0 = r1 instanceof X.C375070EgQ
                        if (r0 == 0) goto L6f
                        X.0EgQ r1 = (X.C375070EgQ) r1
                        if (r1 == 0) goto L6f
                        com.ss.android.ugc.aweme.profile.model.User r4 = r1.LIZ
                        if (r4 == 0) goto L70
                        java.lang.String r1 = r4.getUid()
                    L2f:
                        java.lang.String r0 = r9.getUid()
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 == 0) goto L6c
                        r2 = r4
                        if (r5 < 0) goto L72
                        if (r2 == 0) goto L72
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "updateItem index:"
                        r1.append(r0)
                        r1.append(r5)
                        java.lang.String r0 = ", uid:"
                        r1.append(r0)
                        java.lang.String r0 = r2.getUid()
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r3.cl1(r0)
                        X.0X7q r1 = r3.getData()
                        X.0EgQ r0 = new X.0EgQ
                        r0.<init>(r2)
                        r1.LIZLLL(r5, r0)
                    L69:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L6c:
                        int r5 = r5 + 1
                        goto L13
                    L6f:
                        r4 = r6
                    L70:
                        r1 = r6
                        goto L2f
                    L72:
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "updateItem failed, uid:"
                        r1.append(r0)
                        if (r2 == 0) goto L81
                        java.lang.String r6 = r2.getUid()
                    L81:
                        r1.append(r6)
                        java.lang.String r0 = " not found"
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r3.cl1(r0)
                        goto L69
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0EZF.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            };
            this.label = 1;
            if (mutableSharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
