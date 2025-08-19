package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$saveDraftListener$1", f = "UnifyAIGCEditTaskLogicComponent.kt", i = {0, 1}, l = {540, 552, 563}, m = "invokeSuspend", n = {"$this$launch", "creationId"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class UnifyAIGCEditTaskLogicComponent$saveDraftListener$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ UnifyAIGCEditTaskLogicComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnifyAIGCEditTaskLogicComponent$saveDraftListener$1(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, Continuation<? super UnifyAIGCEditTaskLogicComponent$saveDraftListener$1> continuation) {
        super(2, continuation);
        this.this$0 = unifyAIGCEditTaskLogicComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UnifyAIGCEditTaskLogicComponent$saveDraftListener$1 unifyAIGCEditTaskLogicComponent$saveDraftListener$1 = new UnifyAIGCEditTaskLogicComponent$saveDraftListener$1(this.this$0, continuation);
        unifyAIGCEditTaskLogicComponent$saveDraftListener$1.L$0 = obj;
        return unifyAIGCEditTaskLogicComponent$saveDraftListener$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$saveDraftListener$1$1", f = "UnifyAIGCEditTaskLogicComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$saveDraftListener$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $coverToUse;
        public int label;
        public final /* synthetic */ UnifyAIGCEditTaskLogicComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = unifyAIGCEditTaskLogicComponent;
            this.$coverToUse = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$coverToUse, continuation);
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
                this.this$0.E0("notice show");
                UnifyAIGCEditTaskLogicComponent.I0(this.this$0.d.getEffect(), this.$coverToUse);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00cd  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r10 = r18
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r5 = r17
            int r0 = r5.label
            r3 = 3
            r15 = 2
            r2 = 1
            r13 = 0
            if (r0 == 0) goto L1c
            if (r0 == r2) goto L36
            if (r0 == r15) goto Lb1
            if (r0 != r3) goto Lda
            kotlin.ResultKt.throwOnFailure(r10)
        L19:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L1c:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r11 = r5.L$0
            kotlinx.coroutines.CoroutineScope r11 = (kotlinx.coroutines.CoroutineScope) r11
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent r1 = r5.this$0
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r1.d
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            r5.L$0 = r11
            r5.label = r2
            java.lang.Object r10 = r1.A0(r0, r5)
            if (r10 != r4) goto L3d
            return r4
        L36:
            java.lang.Object r11 = r5.L$0
            kotlinx.coroutines.CoroutineScope r11 = (kotlinx.coroutines.CoroutineScope) r11
            kotlin.ResultKt.throwOnFailure(r10)
        L3d:
            X.0GIP r10 = (X.C0GIP) r10
            if (r10 == 0) goto L45
            java.lang.String r9 = r10.LIZLLL
            if (r9 != 0) goto L68
        L45:
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent r0 = r5.this$0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            java.util.List r0 = r0.getPackData()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            java.util.List r0 = r0.getOriginDataList()
            java.lang.Object r0 = r0.get(r1)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData) r0
            java.lang.String r9 = r0.getDraftDirFilePath()
        L68:
            kotlinx.coroutines.MainCoroutineDispatcher r12 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$saveDraftListener$1$1 r14 = new com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$saveDraftListener$1$1
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent r0 = r5.this$0
            r14.<init>(r0, r9, r13)
            r16 = r13
            kotlinx.coroutines.BuildersKt.launch$default(r11, r12, r13, r14, r15, r16)
            if (r10 == 0) goto L19
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent r0 = r5.this$0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = r0.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r1 = r1.getEditContextModel()
            java.lang.String r2 = r1.getCreationId()
            if (r2 != 0) goto L8e
            java.lang.String r2 = X.C500380Jd3.LIZ()
        L8e:
            X.0Tsv r1 = X.C2268221DjV.LIZ()
            r1.LJJLIIIJL()
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService r8 = X.C0GGK.LIZIZ
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r7 = com.ss.android.ugc.aweme.draft.model.DraftSaveFrom.AIGC
            kotlin.jvm.internal.ALambdaS91S1200000_9 r6 = new kotlin.jvm.internal.ALambdaS91S1200000_9
            r1 = 47
            r6.<init>(r9, r10, r10, r1)
            com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest r1 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.save(r7, r6)
            r5.L$0 = r0
            r5.L$1 = r2
            r5.label = r15
            java.lang.Object r1 = r8.mo962updateDraft0E7RQCE(r2, r1, r5)
            if (r1 != r4) goto Lc1
            return r4
        Lb1:
            java.lang.Object r2 = r5.L$1
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r0 = r5.L$0
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent r0 = (com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent) r0
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.Result r10 = (kotlin.Result) r10
            r10.m1875unboximpl()
        Lc1:
            com.bytedance.objectcontainer.ObjectContainer r1 = r0.a
            java.lang.Class<X.0GLq> r0 = X.InterfaceC418310GLq.class
            X.0Ety r0 = com.bytedance.als.extensions.ObjectContainerExtensionsKt.LIZ(r1, r0)
            X.0GLq r0 = (X.InterfaceC418310GLq) r0
            if (r0 == 0) goto L19
            r5.L$0 = r13
            r5.L$1 = r13
            r5.label = r3
            java.lang.Object r0 = r0.Uu0(r2, r5)
            if (r0 != r4) goto L19
            return r4
        Lda:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent$saveDraftListener$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
