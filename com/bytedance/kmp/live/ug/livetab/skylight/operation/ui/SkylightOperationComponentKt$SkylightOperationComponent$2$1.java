package com.bytedance.kmp.live.ug.livetab.skylight.operation.ui;

import X.C0EV9;
import X.C384540Evh;
import androidx.compose.foundation.lazy.LazyListState;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.SkylightOperationComponentKt$SkylightOperationComponent$2$1", f = "SkylightOperationComponent.kt", i = {0}, l = {60}, m = "invokeSuspend", n = {"defaultIndex"}, s = {"I$0"})
/* loaded from: classes54.dex */
public final class SkylightOperationComponentKt$SkylightOperationComponent$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LazyListState $listState;
    public final /* synthetic */ C0EV9<C384540Evh> $uiState$delegate;
    public final /* synthetic */ ICommonOperationViewModel $viewModel;
    public int I$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkylightOperationComponentKt$SkylightOperationComponent$2$1(ICommonOperationViewModel iCommonOperationViewModel, LazyListState lazyListState, C0EV9<C384540Evh> c0ev9, Continuation<? super SkylightOperationComponentKt$SkylightOperationComponent$2$1> continuation) {
        super(2, continuation);
        this.$viewModel = iCommonOperationViewModel;
        this.$listState = lazyListState;
        this.$uiState$delegate = c0ev9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SkylightOperationComponentKt$SkylightOperationComponent$2$1(this.$viewModel, this.$listState, this.$uiState$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ce  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.SkylightOperationComponentKt$SkylightOperationComponent$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
