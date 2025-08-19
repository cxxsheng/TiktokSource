package com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene$showNotEnoughStorageSpaceDialog$1", f = "DraftTransActivity.kt", i = {}, l = {1029}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class DraftTransDoingScene$showNotEnoughStorageSpaceDialog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ float $draftSize;
    public int label;
    public final /* synthetic */ DraftTransDoingScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftTransDoingScene$showNotEnoughStorageSpaceDialog$1(DraftTransDoingScene draftTransDoingScene, float f, Continuation<? super DraftTransDoingScene$showNotEnoughStorageSpaceDialog$1> continuation) {
        super(2, continuation);
        this.this$0 = draftTransDoingScene;
        this.$draftSize = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftTransDoingScene$showNotEnoughStorageSpaceDialog$1(this.this$0, this.$draftSize, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Context contextRequireSceneContext = this.this$0.requireSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
            float f = this.$draftSize;
            this.label = 1;
            if (DraftTransDialog.LIZLLL(contextRequireSceneContext, f, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.LLJJIJIIJIL().hl1(true);
        return Unit.INSTANCE;
    }
}
