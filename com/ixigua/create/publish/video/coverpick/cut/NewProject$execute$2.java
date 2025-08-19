package com.ixigua.create.publish.video.coverpick.cut;

import X.C1777350wF8;
import X.C1777400wFD;
import com.GlobalProxyLancet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.ixigua.create.publish.video.coverpick.cut.NewProject$execute$2", f = "NewProject.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NewProject$execute$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {
    public final /* synthetic */ C1777350wF8 $project;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C1777400wFD this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewProject$execute$2(C1777400wFD c1777400wFD, C1777350wF8 c1777350wF8, Continuation<? super NewProject$execute$2> continuation) {
        super(2, continuation);
        this.this$0 = c1777400wFD;
        this.$project = c1777350wF8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NewProject$execute$2 newProject$execute$2 = new NewProject$execute$2(this.this$0, this.$project, continuation);
        newProject$execute$2.L$0 = obj;
        return newProject$execute$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Job> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.L$0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(this.this$0, this.$project, null), 2, null);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @DebugMetadata(c = "com.ixigua.create.publish.video.coverpick.cut.NewProject$execute$2$1", f = "NewProject.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ixigua.create.publish.video.coverpick.cut.NewProject$execute$2$1, reason: invalid class name */
    /* loaded from: classes30.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C1777350wF8 $project;
        public int label;
        public final /* synthetic */ C1777400wFD this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(C1777400wFD c1777400wFD, C1777350wF8 c1777350wF8, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = c1777400wFD;
            this.$project = c1777350wF8;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$project, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:45:0x0153  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0195  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x01e4 A[PHI: r10 r14
          0x01e4: PHI (r10v9 int) = (r10v7 int), (r10v2 int) binds: [B:44:0x0151, B:38:0x0144] A[DONT_GENERATE, DONT_INLINE]
          0x01e4: PHI (r14v7 int) = (r14v5 int), (r14v1 int) binds: [B:44:0x0151, B:38:0x0144] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 682
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ixigua.create.publish.video.coverpick.cut.NewProject$execute$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
