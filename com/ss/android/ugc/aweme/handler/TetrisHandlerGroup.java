package com.ss.android.ugc.aweme.handler;

import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import androidx.core.view.MotionEventCompat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes17.dex */
public class TetrisHandlerGroup<PARAM, MODEL> implements InterfaceC1020310cY6<PARAM, MODEL> {
    public CoroutineDispatcher asyncDispatcher;
    public final List<InterfaceC1020310cY6<PARAM, MODEL>> asyncHandlers;
    public final List<InterfaceC1020310cY6<PARAM, MODEL>> handlers;
    public final boolean proceedNext;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.handler.TetrisHandlerGroup", f = "TetrisHandlerGroup.kt", i = {0, 0, 1, 1}, l = {19, 20, MotionEventCompat.AXIS_GAS}, m = "handle$suspendImpl", n = {"$this", "chain", "$this", "chain"}, s = {"L$0", "L$1", "L$0", "L$1"})
    /* renamed from: com.ss.android.ugc.aweme.handler.TetrisHandlerGroup$handle$1, reason: invalid class name */
    public static final class AnonymousClass1<PARAM, MODEL> extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;
        public final /* synthetic */ TetrisHandlerGroup<PARAM, MODEL> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TetrisHandlerGroup<PARAM, MODEL> tetrisHandlerGroup, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = tetrisHandlerGroup;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TetrisHandlerGroup.handle$suspendImpl(this.this$0, null, this);
        }
    }

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<PARAM, MODEL> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        return handle$suspendImpl(this, interfaceC1020340cY9, continuation);
    }

    public Object handleSelf(InterfaceC1020340cY9<PARAM, MODEL> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        return handleSelf$suspendImpl(this, interfaceC1020340cY9, continuation);
    }

    public TetrisHandlerGroup() {
        this(true);
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<PARAM, MODEL> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    public final TetrisHandlerGroup<PARAM, MODEL> bind(InterfaceC1020310cY6<PARAM, MODEL>... handlers) {
        Intrinsics.checkNotNullParameter(handlers, "handlers");
        CollectionsKt__MutableCollectionsKt.addAll(this.handlers, handlers);
        return this;
    }

    public TetrisHandlerGroup(boolean z) {
        this.proceedNext = z;
        this.handlers = new ArrayList();
        this.asyncHandlers = new ArrayList();
    }

    public final Object triggerChildren(InterfaceC1020340cY9<PARAM, MODEL> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        Object objLIZ = new TetrisChain(this.handlers, interfaceC1020340cY9.request(), interfaceC1020340cY9.LIZIZ(), 0, interfaceC1020340cY9.logger(), 24).LIZ(interfaceC1020340cY9.request(), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ <PARAM, MODEL> Object handleSelf$suspendImpl(TetrisHandlerGroup<PARAM, MODEL> tetrisHandlerGroup, InterfaceC1020340cY9<PARAM, MODEL> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ <PARAM, MODEL> java.lang.Object handle$suspendImpl(com.ss.android.ugc.aweme.handler.TetrisHandlerGroup<PARAM, MODEL> r7, X.InterfaceC1020340cY9<PARAM, MODEL> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.handler.TetrisHandlerGroup.AnonymousClass1
            if (r0 == 0) goto L74
            r6 = r9
            com.ss.android.ugc.aweme.handler.TetrisHandlerGroup$handle$1 r6 = (com.ss.android.ugc.aweme.handler.TetrisHandlerGroup.AnonymousClass1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L74
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r5 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r6.label
            r2 = 3
            r1 = 2
            r0 = 1
            if (r3 == 0) goto L2b
            if (r3 == r0) goto L3b
            if (r3 == r1) goto L53
            if (r3 != r2) goto L7a
            kotlin.ResultKt.throwOnFailure(r5)
        L28:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L2b:
            kotlin.ResultKt.throwOnFailure(r5)
            r6.L$0 = r7
            r6.L$1 = r8
            r6.label = r0
            java.lang.Object r0 = r7.handleSelf(r8, r6)
            if (r0 != r4) goto L46
            return r4
        L3b:
            java.lang.Object r8 = r6.L$1
            X.0cY9 r8 = (X.InterfaceC1020340cY9) r8
            java.lang.Object r7 = r6.L$0
            com.ss.android.ugc.aweme.handler.TetrisHandlerGroup r7 = (com.ss.android.ugc.aweme.handler.TetrisHandlerGroup) r7
            kotlin.ResultKt.throwOnFailure(r5)
        L46:
            r6.L$0 = r7
            r6.L$1 = r8
            r6.label = r1
            java.lang.Object r0 = r7.triggerChildren(r8, r6)
            if (r0 != r4) goto L5e
            return r4
        L53:
            java.lang.Object r8 = r6.L$1
            X.0cY9 r8 = (X.InterfaceC1020340cY9) r8
            java.lang.Object r7 = r6.L$0
            com.ss.android.ugc.aweme.handler.TetrisHandlerGroup r7 = (com.ss.android.ugc.aweme.handler.TetrisHandlerGroup) r7
            kotlin.ResultKt.throwOnFailure(r5)
        L5e:
            boolean r0 = r7.proceedNext
            if (r0 == 0) goto L82
            java.lang.Object r1 = r8.request()
            r0 = 0
            r6.L$0 = r0
            r6.L$1 = r0
            r6.label = r2
            java.lang.Object r0 = r8.LIZ(r1, r6)
            if (r0 != r4) goto L28
            return r4
        L74:
            com.ss.android.ugc.aweme.handler.TetrisHandlerGroup$handle$1 r6 = new com.ss.android.ugc.aweme.handler.TetrisHandlerGroup$handle$1
            r6.<init>(r7, r9)
            goto L12
        L7a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L82:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.handler.TetrisHandlerGroup.handle$suspendImpl(com.ss.android.ugc.aweme.handler.TetrisHandlerGroup, X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
