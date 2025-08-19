package com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2;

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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene$showTemplateSelectLoading$1", f = "NewInfiniSubtitleScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NewInfiniSubtitleScene$showTemplateSelectLoading$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isFromChooseAudio;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ NewInfiniSubtitleScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewInfiniSubtitleScene$showTemplateSelectLoading$1(NewInfiniSubtitleScene newInfiniSubtitleScene, boolean z, Continuation<? super NewInfiniSubtitleScene$showTemplateSelectLoading$1> continuation) {
        super(2, continuation);
        this.this$0 = newInfiniSubtitleScene;
        this.$isFromChooseAudio = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NewInfiniSubtitleScene$showTemplateSelectLoading$1 newInfiniSubtitleScene$showTemplateSelectLoading$1 = new NewInfiniSubtitleScene$showTemplateSelectLoading$1(this.this$0, this.$isFromChooseAudio, continuation);
        newInfiniSubtitleScene$showTemplateSelectLoading$1.L$0 = obj;
        return newInfiniSubtitleScene$showTemplateSelectLoading$1;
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
            BuildersKt__Builders_commonKt.launch$default((CoroutineScope) this.L$0, null, null, new NewInfiniSubtitleScene$showTemplateSelectLoading$1$loadingCoroutine$1(this.this$0, this.$isFromChooseAudio, null), 3, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
