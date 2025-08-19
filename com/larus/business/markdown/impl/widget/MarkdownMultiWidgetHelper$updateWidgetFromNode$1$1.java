package com.larus.business.markdown.impl.widget;

import android.view.ViewGroup;
import com.larus.business.markdown.api.widget.IMarkdownWidgetCallback;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.larus.business.markdown.impl.widget.MarkdownMultiWidgetHelper$updateWidgetFromNode$1$1", f = "MarkdownMultiWidgetHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class MarkdownMultiWidgetHelper$updateWidgetFromNode$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IMarkdownWidgetCallback $callback;
    public final /* synthetic */ ViewGroup $currentParentViewGroup;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkdownMultiWidgetHelper$updateWidgetFromNode$1$1(IMarkdownWidgetCallback iMarkdownWidgetCallback, ViewGroup viewGroup, Continuation<? super MarkdownMultiWidgetHelper$updateWidgetFromNode$1$1> continuation) {
        super(2, continuation);
        this.$callback = iMarkdownWidgetCallback;
        this.$currentParentViewGroup = viewGroup;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MarkdownMultiWidgetHelper$updateWidgetFromNode$1$1(this.$callback, this.$currentParentViewGroup, continuation);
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
            IMarkdownWidgetCallback iMarkdownWidgetCallback = this.$callback;
            if (iMarkdownWidgetCallback != null) {
                iMarkdownWidgetCallback.updateHandle(0, this.$currentParentViewGroup);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
