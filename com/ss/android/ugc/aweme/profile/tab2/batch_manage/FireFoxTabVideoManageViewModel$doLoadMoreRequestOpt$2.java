package com.ss.android.ugc.aweme.profile.tab2.batch_manage;

import X.C546830LPy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doLoadMoreRequestOpt$2", f = "FireFoxTabVideoManageViewModel.kt", i = {}, l = {165, 167}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FireFoxTabVideoManageViewModel$doLoadMoreRequestOpt$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C546830LPy this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FireFoxTabVideoManageViewModel$doLoadMoreRequestOpt$2(C546830LPy c546830LPy, Continuation<? super FireFoxTabVideoManageViewModel$doLoadMoreRequestOpt$2> continuation) {
        super(2, continuation);
        this.this$0 = c546830LPy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FireFoxTabVideoManageViewModel$doLoadMoreRequestOpt$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0042 A[RETURN] */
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
            r4 = 2
            r3 = 0
            r2 = 1
            if (r0 == 0) goto L15
            if (r0 == r2) goto L28
            if (r0 != r4) goto L43
            kotlin.ResultKt.throwOnFailure(r7)
        L12:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L15:
            kotlin.ResultKt.throwOnFailure(r7)
            X.0LPy r0 = r6.this$0
            X.1DaY r1 = r0.c
            if (r1 == 0) goto L2e
            r6.label = r2
            r0 = 0
            java.lang.Object r7 = r1.LJJJI(r0)
            if (r7 != r5) goto L2b
            return r5
        L28:
            kotlin.ResultKt.throwOnFailure(r7)
        L2b:
            java.util.List r7 = (java.util.List) r7
            goto L2f
        L2e:
            r7 = r3
        L2f:
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doLoadMoreRequestOpt$2$1 r1 = new com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doLoadMoreRequestOpt$2$1
            X.0LPy r0 = r6.this$0
            r1.<init>(r7, r0, r3)
            r6.label = r4
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r6)
            if (r0 != r5) goto L12
            return r5
        L43:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doLoadMoreRequestOpt$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doLoadMoreRequestOpt$2$1", f = "FireFoxTabVideoManageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doLoadMoreRequestOpt$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r5.label
                if (r0 != 0) goto L93
                kotlin.ResultKt.throwOnFailure(r6)
                java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r5.$result
                r4 = 14
                r3 = 0
                if (r0 != 0) goto L22
                X.0LPy r0 = r5.this$0
                X.0M64 r2 = r0.a
                X.0LRZ r1 = new X.0LRZ
                com.ss.android.ugc.aweme.profile.tab2.batch_manage.LoadStatus r0 = com.ss.android.ugc.aweme.profile.tab2.batch_manage.LoadStatus.LOADING_MORE_FAILED
                r1.<init>(r0, r3, r4)
                r2.setValue(r1)
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L22:
                X.0LPy r0 = r5.this$0
                X.1DaY r0 = r0.c
                if (r0 == 0) goto L52
                X.0kZ6 r0 = r0.getAdapter()
                if (r0 == 0) goto L52
                java.util.List r0 = r0.getData()
                if (r0 == 0) goto L52
                java.util.List r2 = kotlin.collections.CollectionsKt.toMutableList(r0)
                if (r2 == 0) goto L52
                java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r5.$result
                X.0LPy r0 = r5.this$0
                r2.addAll(r1)
                X.1DaY r0 = r0.c
                if (r0 == 0) goto L52
                X.0kZ6 r0 = r0.getAdapter()
                if (r0 == 0) goto L52
                r0.LLLLZI(r2)
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                if (r0 != 0) goto L63
            L52:
                X.0LPy r0 = r5.this$0
                java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r5.$result
                X.1DaY r0 = r0.c
                if (r0 == 0) goto L63
                X.0kZ6 r0 = r0.getAdapter()
                if (r0 == 0) goto L63
                r0.setData(r1)
            L63:
                java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r5.$result
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L7c
                X.0LPy r0 = r5.this$0
                X.0M64 r2 = r0.a
                X.0LRZ r1 = new X.0LRZ
                com.ss.android.ugc.aweme.profile.tab2.batch_manage.LoadStatus r0 = com.ss.android.ugc.aweme.profile.tab2.batch_manage.LoadStatus.LOADING_MORE_EMPTY
                r1.<init>(r0, r3, r4)
                r2.setValue(r1)
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L7c:
                X.0LPy r0 = r5.this$0
                X.0M64 r4 = r0.a
                X.0LRZ r3 = new X.0LRZ
                com.ss.android.ugc.aweme.profile.tab2.batch_manage.LoadStatus r2 = com.ss.android.ugc.aweme.profile.tab2.batch_manage.LoadStatus.LOADING_MORE_SUCCESS
                java.util.List r1 = r0.getItems()
                r0 = 12
                r3.<init>(r2, r1, r0)
                r4.setValue(r3)
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L93:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doLoadMoreRequestOpt$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
