package com.ss.android.ugc.aweme.helper.adpop;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.helper.adpop.SearchAdPopHelper$launchCountDown$1", f = "SearchAdPopHelper.kt", i = {0}, l = {334, 341}, m = "invokeSuspend", n = {"tickDuration"}, s = {"J$0"})
/* loaded from: classes2.dex */
public final class SearchAdPopHelper$launchCountDown$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public long J$0;
    public int label;
    public final /* synthetic */ SearchAdPopHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAdPopHelper$launchCountDown$1(SearchAdPopHelper searchAdPopHelper, Continuation<? super SearchAdPopHelper$launchCountDown$1> continuation) {
        super(2, continuation);
        this.this$0 = searchAdPopHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchAdPopHelper$launchCountDown$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.helper.adpop.SearchAdPopHelper$launchCountDown$1$1", f = "SearchAdPopHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.helper.adpop.SearchAdPopHelper$launchCountDown$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ SearchAdPopHelper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SearchAdPopHelper searchAdPopHelper, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = searchAdPopHelper;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
                SearchAdPopHelper searchAdPopHelper = this.this$0;
                if (searchAdPopHelper.j >= 0) {
                    searchAdPopHelper.bl1(1.0f, 0.0f);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019 A[PHI: r3
      0x0019: PHI (r3v2 long) = (r3v0 long), (r3v3 long) binds: [B:9:0x0014, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x002b -> B:16:0x0033). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r5 = 2
            r9 = 1
            if (r0 == 0) goto L14
            if (r0 == r9) goto L2e
            if (r0 != r5) goto L53
            kotlin.ResultKt.throwOnFailure(r11)
        L11:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L14:
            kotlin.ResultKt.throwOnFailure(r11)
            r3 = 1000(0x3e8, double:4.94E-321)
        L19:
            com.ss.android.ugc.aweme.helper.adpop.SearchAdPopHelper r0 = r10.this$0
            long r1 = r0.j
            r7 = 0
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 <= 0) goto L3e
            r10.J$0 = r3
            r10.label = r9
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r3, r10)
            if (r0 != r6) goto L33
            return r6
        L2e:
            long r3 = r10.J$0
            kotlin.ResultKt.throwOnFailure(r11)
        L33:
            com.ss.android.ugc.aweme.helper.adpop.SearchAdPopHelper r2 = r10.this$0
            long r0 = r2.j
            long r0 = r0 - r3
            r2.j = r0
            boolean r0 = r2.i
            if (r0 == 0) goto L19
        L3e:
            kotlinx.coroutines.MainCoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.helper.adpop.SearchAdPopHelper$launchCountDown$1$1 r2 = new com.ss.android.ugc.aweme.helper.adpop.SearchAdPopHelper$launchCountDown$1$1
            com.ss.android.ugc.aweme.helper.adpop.SearchAdPopHelper r1 = r10.this$0
            r0 = 0
            r2.<init>(r1, r0)
            r10.label = r5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r2, r10)
            if (r0 != r6) goto L11
            return r6
        L53:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.helper.adpop.SearchAdPopHelper$launchCountDown$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
