package com.ss.android.ugc.aweme.profile.tab3.core.common;

import X.C0LQB;
import X.C0LQG;
import X.InterfaceC2262671DaY;
import com.ss.android.ugc.aweme.feed.model.Aweme;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent$doRealLoadMoreRequestOpt$2", f = "FireFoxCommonDataComponent.kt", i = {}, l = {82, 84}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FireFoxCommonDataComponent$doRealLoadMoreRequestOpt$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0LQB $callback;
    public int label;
    public final /* synthetic */ FireFoxCommonDataComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FireFoxCommonDataComponent$doRealLoadMoreRequestOpt$2(FireFoxCommonDataComponent fireFoxCommonDataComponent, C0LQB c0lqb, Continuation<? super FireFoxCommonDataComponent$doRealLoadMoreRequestOpt$2> continuation) {
        super(2, continuation);
        this.this$0 = fireFoxCommonDataComponent;
        this.$callback = c0lqb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FireFoxCommonDataComponent$doRealLoadMoreRequestOpt$2(this.this$0, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent$doRealLoadMoreRequestOpt$2$1", f = "FireFoxCommonDataComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent$doRealLoadMoreRequestOpt$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0LQB $callback;
        public final /* synthetic */ List<Aweme> $result;
        public int label;
        public final /* synthetic */ FireFoxCommonDataComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FireFoxCommonDataComponent fireFoxCommonDataComponent, C0LQB c0lqb, List<Aweme> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = fireFoxCommonDataComponent;
            this.$callback = c0lqb;
            this.$result = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$callback, this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C0LQG c0lqgLJJJJJL;
            C0LQG c0lqgLJJJJJL2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                InterfaceC2262671DaY interfaceC2262671DaY = this.this$0.d;
                Throwable th = null;
                if (interfaceC2262671DaY != null && (c0lqgLJJJJJL = interfaceC2262671DaY.LJJJJJL()) != null && c0lqgLJJJJJL.LJII != null) {
                    InterfaceC2262671DaY interfaceC2262671DaY2 = this.this$0.d;
                    if (interfaceC2262671DaY2 != null && (c0lqgLJJJJJL2 = interfaceC2262671DaY2.LJJJJJL()) != null) {
                        th = c0lqgLJJJJJL2.LJII;
                    }
                    Exception exc = new Exception(th);
                    this.$callback.LIZIZ(exc);
                    this.this$0.LJIIJ(exc, false);
                } else {
                    this.$callback.onLoadMoreResult(this.$result);
                    this.this$0.LJIIJ(null, true);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 2
            r4 = 0
            r2 = 1
            if (r0 == 0) goto L15
            if (r0 == r2) goto L2d
            if (r0 != r5) goto L4a
            kotlin.ResultKt.throwOnFailure(r8)
        L12:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L15:
            kotlin.ResultKt.throwOnFailure(r8)
            com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent r0 = r7.this$0
            r0.LJIIIZ()
            com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent r0 = r7.this$0
            X.1DaY r1 = r0.d
            if (r1 == 0) goto L33
            r7.label = r2
            r0 = 0
            java.lang.Object r8 = r1.LJJJI(r0)
            if (r8 != r6) goto L30
            return r6
        L2d:
            kotlin.ResultKt.throwOnFailure(r8)
        L30:
            java.util.List r8 = (java.util.List) r8
            goto L34
        L33:
            r8 = r4
        L34:
            kotlinx.coroutines.MainCoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent$doRealLoadMoreRequestOpt$2$1 r2 = new com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent$doRealLoadMoreRequestOpt$2$1
            com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent r1 = r7.this$0
            X.0LQB r0 = r7.$callback
            r2.<init>(r1, r0, r8, r4)
            r7.label = r5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r2, r7)
            if (r0 != r6) goto L12
            return r6
        L4a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab3.core.common.FireFoxCommonDataComponent$doRealLoadMoreRequestOpt$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
