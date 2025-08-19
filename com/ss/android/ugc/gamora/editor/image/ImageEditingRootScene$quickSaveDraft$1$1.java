package com.ss.android.ugc.gamora.editor.image;

import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene$quickSaveDraft$1$1", f = "ImageEditingRootScene.kt", i = {1, 2}, l = {1835, 2568, 2574}, m = "invokeSuspend", n = {"$this$onComplete$iv", "$this$onError$iv"}, s = {"L$0", "L$0"})
/* loaded from: classes2.dex */
public final class ImageEditingRootScene$quickSaveDraft$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DraftSaveFrom $draftSaveFrom;
    public final /* synthetic */ boolean $willJumpOut;
    public Object L$0;
    public int label;
    public final /* synthetic */ ImageEditingRootScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageEditingRootScene$quickSaveDraft$1$1(ImageEditingRootScene imageEditingRootScene, DraftSaveFrom draftSaveFrom, boolean z, Continuation<? super ImageEditingRootScene$quickSaveDraft$1$1> continuation) {
        super(2, continuation);
        this.this$0 = imageEditingRootScene;
        this.$draftSaveFrom = draftSaveFrom;
        this.$willJumpOut = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImageEditingRootScene$quickSaveDraft$1$1(this.this$0, this.$draftSaveFrom, this.$willJumpOut, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r7 = 3
            r8 = 2
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L18
            if (r0 == r4) goto L41
            if (r0 == r8) goto L68
            if (r0 != r7) goto L87
            kotlin.ResultKt.throwOnFailure(r10)
        L15:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L18:
            kotlin.ResultKt.throwOnFailure(r10)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            r0.LJJLIIIJL()
            com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService r3 = X.C0GGK.LIZIZ
            com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene r0 = r9.this$0
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r2 = r0.LLLIIL()
            com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r1 = r9.$draftSaveFrom
            r0 = 584(0x248, float:8.18E-43)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r0
            com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.visibleSave(r1, r0)
            r9.label = r4
            java.lang.Object r4 = r3.mo960saveDraft0E7RQCE(r2, r0, r9)
            if (r4 != r6) goto L4a
            return r6
        L41:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.Result r10 = (kotlin.Result) r10
            java.lang.Object r4 = r10.m1875unboximpl()
        L4a:
            kotlinx.coroutines.android.HandlerDispatcher r3 = X.C0MDO.LIZ
            boolean r2 = r9.$willJumpOut
            com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene r1 = r9.this$0
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 != 0) goto L6d
            if (r4 == 0) goto L6d
            com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene$quickSaveDraft$1$1$invokeSuspend$$inlined$onComplete$1 r0 = new com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene$quickSaveDraft$1$1$invokeSuspend$$inlined$onComplete$1
            r0.<init>(r4, r5, r2, r1)
            r9.L$0 = r4
            r9.label = r8
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r0, r9)
            if (r0 != r6) goto L6d
            return r6
        L68:
            java.lang.Object r4 = r9.L$0
            kotlin.ResultKt.throwOnFailure(r10)
        L6d:
            kotlinx.coroutines.android.HandlerDispatcher r3 = X.C0MDO.LIZ
            com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene r2 = r9.this$0
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r4)
            if (r1 == 0) goto L15
            com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene$quickSaveDraft$1$1$invokeSuspend$$inlined$onError$1 r0 = new com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene$quickSaveDraft$1$1$invokeSuspend$$inlined$onError$1
            r0.<init>(r1, r5, r2)
            r9.L$0 = r4
            r9.label = r7
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r0, r9)
            if (r0 != r6) goto L15
            return r6
        L87:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.image.ImageEditingRootScene$quickSaveDraft$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
