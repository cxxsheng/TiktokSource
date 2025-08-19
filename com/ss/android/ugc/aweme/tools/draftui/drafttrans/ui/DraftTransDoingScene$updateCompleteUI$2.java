package com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransScanerKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene$updateCompleteUI$2", f = "DraftTransActivity.kt", i = {0}, l = {1074}, m = "invokeSuspend", n = {"firstDraft"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class DraftTransDoingScene$updateCompleteUI$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $sucCount;
    public Object L$0;
    public int label;
    public final /* synthetic */ DraftTransDoingScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftTransDoingScene$updateCompleteUI$2(int i, DraftTransDoingScene draftTransDoingScene, Continuation<? super DraftTransDoingScene$updateCompleteUI$2> continuation) {
        super(2, continuation);
        this.$sucCount = i;
        this.this$0 = draftTransDoingScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftTransDoingScene$updateCompleteUI$2(this.$sucCount, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene$updateCompleteUI$2$1", f = "DraftTransActivity.kt", i = {}, l = {1074}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene$updateCompleteUI$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super AwemeDraft>, Object> {
        public final /* synthetic */ Ref.ObjectRef<AwemeDraft> $firstDraft;
        public Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef<AwemeDraft> objectRef, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.$firstDraft = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.$firstDraft, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super AwemeDraft> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef<AwemeDraft> objectRef;
            T t2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    t2 = obj;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                objectRef = this.$firstDraft;
                this.L$0 = objectRef;
                this.label = 1;
                Object objLIZIZ = DraftTransScanerKt.LIZIZ(this);
                t2 = objLIZIZ;
                if (objLIZIZ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objectRef.element = t2;
            return this.$firstDraft.element;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            java.lang.String r6 = "clCompletePrompt"
            r5 = 0
            r4 = 1
            java.lang.String r3 = "tv2Box"
            r2 = 0
            if (r0 == 0) goto L54
            if (r0 != r4) goto L99
            java.lang.Object r1 = r8.L$0
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            kotlin.ResultKt.throwOnFailure(r9)
        L18:
            if (r9 != 0) goto L70
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene r0 = r8.this$0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.r
            if (r0 != 0) goto L24
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r0 = r2
        L24:
            r0.setVisibility(r5)
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene r0 = r8.this$0
            android.widget.TextView r0 = r0.s
            if (r0 != 0) goto L31
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r0 = r2
        L31:
            r0.setEnabled(r5)
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene r0 = r8.this$0
            android.widget.TextView r0 = r0.s
            if (r0 != 0) goto L52
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
        L3d:
            X.C948403gV.LIZ(r2)
        L40:
            T r1 = r1.element
            com.ss.android.ugc.aweme.draft.model.AwemeDraft r1 = (com.ss.android.ugc.aweme.draft.model.AwemeDraft) r1
            if (r1 == 0) goto L4f
            com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld r0 = com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld.LIZ
            com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher r0 = r0.getDataWatcher()
            r0.notifyDraftUpdate(r1)
        L4f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L52:
            r2 = r0
            goto L3d
        L54:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
            int r0 = r8.$sucCount
            if (r0 > 0) goto L70
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene$updateCompleteUI$2$1 r0 = new com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene$updateCompleteUI$2$1
            r0.<init>(r1, r2)
            r8.L$0 = r1
            r8.label = r4
            java.lang.Object r9 = r0.invoke(r8)
            if (r9 != r7) goto L18
            return r7
        L70:
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene r0 = r8.this$0
            androidx.constraintlayout.widget.ConstraintLayout r0 = r0.r
            if (r0 != 0) goto L7a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r0 = r2
        L7a:
            r0.setVisibility(r5)
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene r0 = r8.this$0
            android.widget.TextView r0 = r0.s
            if (r0 != 0) goto L87
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r0 = r2
        L87:
            r0.setEnabled(r4)
            com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene r0 = r8.this$0
            android.widget.TextView r0 = r0.s
            if (r0 != 0) goto L97
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
        L93:
            X.C948403gV.LIZ(r2)
            goto L40
        L97:
            r2 = r0
            goto L93
        L99:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene$updateCompleteUI$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
