package com.ss.android.ugc.aweme.profile.tab3.core;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment$doRealLoadMoreRequestOpt$2", f = "FireFoxAwemeListFragment.kt", i = {}, l = {1053, 1055}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class FireFoxAwemeListFragment$doRealLoadMoreRequestOpt$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ FireFoxAwemeListFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FireFoxAwemeListFragment$doRealLoadMoreRequestOpt$2(FireFoxAwemeListFragment fireFoxAwemeListFragment, Continuation<? super FireFoxAwemeListFragment$doRealLoadMoreRequestOpt$2> continuation) {
        super(2, continuation);
        this.this$0 = fireFoxAwemeListFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FireFoxAwemeListFragment$doRealLoadMoreRequestOpt$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047 A[RETURN] */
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
            if (r0 == r2) goto L2d
            if (r0 != r4) goto L48
            kotlin.ResultKt.throwOnFailure(r7)
        L12:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L15:
            kotlin.ResultKt.throwOnFailure(r7)
            com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment r0 = r6.this$0
            r0.PV()
            com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment r0 = r6.this$0
            X.1DaY r1 = r0.x
            if (r1 == 0) goto L33
            r6.label = r2
            r0 = 0
            java.lang.Object r7 = r1.LJJJI(r0)
            if (r7 != r5) goto L30
            return r5
        L2d:
            kotlin.ResultKt.throwOnFailure(r7)
        L30:
            java.util.List r7 = (java.util.List) r7
            goto L34
        L33:
            r7 = r3
        L34:
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment$doRealLoadMoreRequestOpt$2$1 r1 = new com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment$doRealLoadMoreRequestOpt$2$1
            com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment r0 = r6.this$0
            r1.<init>(r0, r7, r3)
            r6.label = r4
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r6)
            if (r0 != r5) goto L12
            return r5
        L48:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment$doRealLoadMoreRequestOpt$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment$doRealLoadMoreRequestOpt$2$1", f = "FireFoxAwemeListFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment$doRealLoadMoreRequestOpt$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ List<Aweme> $result;
        public int label;
        public final /* synthetic */ FireFoxAwemeListFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FireFoxAwemeListFragment fireFoxAwemeListFragment, List<Aweme> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = fireFoxAwemeListFragment;
            this.$result = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x0075  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x008d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instructions count: 249
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment$doRealLoadMoreRequestOpt$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
