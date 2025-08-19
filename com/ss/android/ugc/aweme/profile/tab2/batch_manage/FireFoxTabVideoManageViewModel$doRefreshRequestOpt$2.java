package com.ss.android.ugc.aweme.profile.tab2.batch_manage;

import X.AbstractC1328450kZ6;
import X.C0LRZ;
import X.C546830LPy;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doRefreshRequestOpt$2", f = "FireFoxTabVideoManageViewModel.kt", i = {}, l = {104, 106}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FireFoxTabVideoManageViewModel$doRefreshRequestOpt$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C546830LPy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FireFoxTabVideoManageViewModel$doRefreshRequestOpt$2(C546830LPy c546830LPy, Continuation<? super FireFoxTabVideoManageViewModel$doRefreshRequestOpt$2> continuation) {
        super(2, continuation);
        this.this$0 = c546830LPy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FireFoxTabVideoManageViewModel$doRefreshRequestOpt$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doRefreshRequestOpt$2$1", f = "FireFoxTabVideoManageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doRefreshRequestOpt$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<Aweme> $result;
        public int label;
        public final /* synthetic */ C546830LPy this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List<Aweme> list, C546830LPy c546830LPy, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$result = list;
            this.this$0 = c546830LPy;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$result, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AbstractC1328450kZ6 adapter;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$result == null) {
                    this.this$0.a.setValue(new C0LRZ(LoadStatus.FAILED, null, 14));
                    return Unit.INSTANCE;
                }
                InterfaceC2262671DaY interfaceC2262671DaY = this.this$0.c;
                if (interfaceC2262671DaY != null && (adapter = interfaceC2262671DaY.getAdapter()) != null) {
                    adapter.setData(this.$result);
                }
                if (this.$result.isEmpty()) {
                    this.this$0.a.setValue(new C0LRZ(LoadStatus.EMPTY, null, 14));
                    return Unit.INSTANCE;
                }
                this.this$0.a.setValue(new C0LRZ(LoadStatus.SUCCESS, this.$result, 12));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0041 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r4 = 0
            r3 = 2
            r1 = 1
            if (r0 == 0) goto L15
            if (r0 == r1) goto L27
            if (r0 != r3) goto L42
            kotlin.ResultKt.throwOnFailure(r7)
        L12:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L15:
            kotlin.ResultKt.throwOnFailure(r7)
            X.0LPy r0 = r6.this$0
            X.1DaY r0 = r0.c
            if (r0 == 0) goto L2d
            r6.label = r1
            java.lang.Object r7 = r0.LJJJJJ()
            if (r7 != r5) goto L2a
            return r5
        L27:
            kotlin.ResultKt.throwOnFailure(r7)
        L2a:
            java.util.List r7 = (java.util.List) r7
            goto L2e
        L2d:
            r7 = r4
        L2e:
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doRefreshRequestOpt$2$1 r1 = new com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doRefreshRequestOpt$2$1
            X.0LPy r0 = r6.this$0
            r1.<init>(r7, r0, r4)
            r6.label = r3
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r6)
            if (r0 != r5) goto L12
            return r5
        L42:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doRefreshRequestOpt$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
