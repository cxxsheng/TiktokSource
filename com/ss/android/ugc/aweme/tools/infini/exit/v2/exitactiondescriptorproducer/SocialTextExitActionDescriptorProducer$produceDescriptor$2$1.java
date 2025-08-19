package com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.SocialTextExitActionDescriptorProducer$produceDescriptor$2$1", f = "SocialTextExitActionDescriptorProducer.kt", i = {}, l = {90, 94}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class SocialTextExitActionDescriptorProducer$produceDescriptor$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SocialTextExitActionDescriptorProducer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SocialTextExitActionDescriptorProducer$produceDescriptor$2$1(SocialTextExitActionDescriptorProducer socialTextExitActionDescriptorProducer, Continuation<? super SocialTextExitActionDescriptorProducer$produceDescriptor$2$1> continuation) {
        super(2, continuation);
        this.this$0 = socialTextExitActionDescriptorProducer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SocialTextExitActionDescriptorProducer$produceDescriptor$2$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.SocialTextExitActionDescriptorProducer$produceDescriptor$2$1$2", f = "SocialTextExitActionDescriptorProducer.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.SocialTextExitActionDescriptorProducer$produceDescriptor$2$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;
        public final /* synthetic */ SocialTextExitActionDescriptorProducer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(SocialTextExitActionDescriptorProducer socialTextExitActionDescriptorProducer, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = socialTextExitActionDescriptorProducer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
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
                this.this$0.b.LIZJ().LJ();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0086 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 2
            r3 = 1
            if (r0 == 0) goto L14
            if (r0 == r3) goto L66
            if (r0 != r5) goto L87
            kotlin.ResultKt.throwOnFailure(r8)
        L11:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L14:
            kotlin.ResultKt.throwOnFailure(r8)
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.SocialTextExitActionDescriptorProducer r0 = r7.this$0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r6 = r0.LIZIZ()
            if (r6 == 0) goto L72
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.SocialTextExitActionDescriptorProducer r2 = r7.this$0
            X.0QfL r1 = r2.e
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.SocialTextExitActionDescriptorProducer.g
            r0 = r0[r5]
            java.lang.Object r1 = r1.getValue(r2, r0)
            X.0m4l r1 = (X.InterfaceC1386520m4l) r1
            if (r1 == 0) goto L33
            r0 = 0
            r1.LIZ(r0)
        L33:
            X.0Tpu r0 = X.C763150Tpu.LIZIZ
            X.0GZj r1 = r0.LIZJ()
            if (r1 == 0) goto L46
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r6.getEditContextModel()
            java.lang.String r0 = r0.getCreationId()
            r1.LIZJ(r0)
        L46:
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            r0.LJJLIIIJL()
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService r2 = X.C0GGK.LIZIZ
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r1 = com.ss.android.ugc.aweme.draft.model.DraftSaveFrom.SOCIAL_TEXT
            r0 = 540(0x21c, float:7.57E-43)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r0
            com.ss.android.ugc.aweme.services.external.draft.model.InvisibleSaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.invisibleSave(r1, r0)
            r7.label = r3
            java.lang.Object r0 = r2.mo960saveDraft0E7RQCE(r6, r0, r7)
            if (r0 != r4) goto L6f
            return r4
        L66:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r0 = r8.m1875unboximpl()
        L6f:
            kotlin.Result.m1865boximpl(r0)
        L72:
            kotlinx.coroutines.MainCoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.SocialTextExitActionDescriptorProducer$produceDescriptor$2$1$2 r2 = new com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.SocialTextExitActionDescriptorProducer$produceDescriptor$2$1$2
            com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.SocialTextExitActionDescriptorProducer r1 = r7.this$0
            r0 = 0
            r2.<init>(r1, r0)
            r7.label = r5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r2, r7)
            if (r0 != r4) goto L11
            return r4
        L87:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.exit.v2.exitactiondescriptorproducer.SocialTextExitActionDescriptorProducer$produceDescriptor$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
