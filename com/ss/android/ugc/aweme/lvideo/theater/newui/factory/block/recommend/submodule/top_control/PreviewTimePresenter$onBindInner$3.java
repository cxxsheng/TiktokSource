package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.top_control;

import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.top_control.PreviewTimePresenter$onBindInner$3", f = "TopLabelModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PreviewTimePresenter$onBindInner$3 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ PreviewTimePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewTimePresenter$onBindInner$3(PreviewTimePresenter previewTimePresenter, Continuation<? super PreviewTimePresenter$onBindInner$3> continuation) {
        super(2, continuation);
        this.this$0 = previewTimePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PreviewTimePresenter$onBindInner$3 previewTimePresenter$onBindInner$3 = new PreviewTimePresenter$onBindInner$3(this.this$0, continuation);
        previewTimePresenter$onBindInner$3.Z$0 = ((Boolean) obj).booleanValue();
        return previewTimePresenter$onBindInner$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DuxTextView duxTextViewB0;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.Z$0 && (duxTextViewB0 = this.this$0.b0()) != null) {
                ViewExtensionsKt.makeGone(duxTextViewB0);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
