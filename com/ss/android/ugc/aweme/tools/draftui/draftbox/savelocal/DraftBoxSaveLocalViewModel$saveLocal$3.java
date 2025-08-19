package com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal;

import X.C0GCD;
import X.C0GCE;
import X.C0GCI;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel$saveLocal$3", f = "DraftBoxSaveLocalViewModel.kt", i = {0, 0}, l = {149}, m = "invokeSuspend", n = {"it", "status"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class DraftBoxSaveLocalViewModel$saveLocal$3 extends SuspendLambda implements Function3<FlowCollector<? super C0GCI>, Throwable, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0GCD $callback;
    public final /* synthetic */ List<BriefAwemeDraft> $drafts;
    public final /* synthetic */ List<C0GCI> $results;
    public final /* synthetic */ String $session;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ DraftBoxSaveLocalViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DraftBoxSaveLocalViewModel$saveLocal$3(List<? extends BriefAwemeDraft> list, List<C0GCI> list2, DraftBoxSaveLocalViewModel draftBoxSaveLocalViewModel, String str, C0GCD c0gcd, Continuation<? super DraftBoxSaveLocalViewModel$saveLocal$3> continuation) {
        super(3, continuation);
        this.$drafts = list;
        this.$results = list2;
        this.this$0 = draftBoxSaveLocalViewModel;
        this.$session = str;
        this.$callback = c0gcd;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super C0GCI> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        DraftBoxSaveLocalViewModel$saveLocal$3 draftBoxSaveLocalViewModel$saveLocal$3 = new DraftBoxSaveLocalViewModel$saveLocal$3(this.$drafts, this.$results, this.this$0, this.$session, this.$callback, continuation);
        draftBoxSaveLocalViewModel$saveLocal$3.L$0 = th;
        return draftBoxSaveLocalViewModel$saveLocal$3.invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel$saveLocal$3$1", f = "DraftBoxSaveLocalViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel$saveLocal$3$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0GCD $callback;
        public final /* synthetic */ List<BriefAwemeDraft> $drafts;
        public final /* synthetic */ List<C0GCI> $results;
        public final /* synthetic */ C0GCE $status;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(C0GCD c0gcd, C0GCE c0gce, List<C0GCI> list, List<? extends BriefAwemeDraft> list2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = c0gcd;
            this.$status = c0gce;
            this.$results = list;
            this.$drafts = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$callback, this.$status, this.$results, this.$drafts, continuation);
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
                this.$callback.LIZ(this.$status, this.$results, this.$drafts);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ab  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r4 = 1
            if (r0 == 0) goto L50
            if (r0 != r4) goto Lae
            java.lang.Object r8 = r12.L$1
            java.lang.Object r3 = r12.L$0
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            kotlin.ResultKt.throwOnFailure(r13)
        L14:
            com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel r2 = r12.this$0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r12.$session
            r1.append(r0)
            java.lang.String r0 = " | status="
            r1.append(r0)
            java.lang.Class r0 = r8.getClass()
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            java.lang.String r0 = " | throwable="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = " | "
            r1.append(r0)
            java.lang.String r0 = android.util.Log.getStackTraceString(r3)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.getClass()
            com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel.Zk1(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L50:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r3 = r12.L$0
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            boolean r0 = r3 instanceof java.util.concurrent.CancellationException
            if (r0 == 0) goto L7a
            X.0GCF r8 = X.C0GCF.LIZ
        L5d:
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel$saveLocal$3$1 r6 = new com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel$saveLocal$3$1
            X.0GCD r7 = r12.$callback
            java.util.List<X.0GCI> r9 = r12.$results
            java.util.List<com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft> r10 = r12.$drafts
            r11 = 0
            r6.<init>(r7, r8, r9, r10, r11)
            r12.L$0 = r3
            r12.L$1 = r8
            r12.label = r4
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r6, r12)
            if (r0 != r5) goto L14
            return r5
        L7a:
            if (r3 != 0) goto Lab
            java.util.List<com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft> r0 = r12.$drafts
            int r7 = r0.size()
            java.util.List<X.0GCI> r0 = r12.$results
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r2 = r0.iterator()
        L8d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La2
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0GCI r0 = (X.C0GCI) r0
            boolean r0 = r0.LIZIZ
            if (r0 == 0) goto L8d
            r6.add(r1)
            goto L8d
        La2:
            int r0 = r6.size()
            if (r7 != r0) goto Lab
            X.0GCH r8 = X.C0GCH.LIZ
            goto L5d
        Lab:
            X.0GCG r8 = X.C0GCG.LIZ
            goto L5d
        Lae:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel$saveLocal$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
