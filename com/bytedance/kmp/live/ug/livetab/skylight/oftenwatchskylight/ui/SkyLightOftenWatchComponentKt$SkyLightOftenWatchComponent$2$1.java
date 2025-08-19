package com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.ui;

import X.C0EV9;
import X.C384590Evm;
import androidx.compose.foundation.lazy.LazyListState;
import com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.vm.SkyLightOftenWatchViewModel;
import com.bytedance.kmp.live.util.LiveKMPWrapperKt;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.oftenwatchskylight.ui.SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$2$1", f = "SkyLightOftenWatchComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CoroutineScope $coroutineScope;
    public final /* synthetic */ LazyListState $listState;
    public final /* synthetic */ SkyLightOftenWatchViewModel $oftenWatchVm;
    public final /* synthetic */ C0EV9<C384590Evm> $uiState$delegate;
    public final /* synthetic */ C0EV9<List<Integer>> $visibleItemsIndices$delegate;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$2$1(C0EV9<C384590Evm> c0ev9, SkyLightOftenWatchViewModel skyLightOftenWatchViewModel, LazyListState lazyListState, CoroutineScope coroutineScope, C0EV9<? extends List<Integer>> c0ev92, Continuation<? super SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$2$1> continuation) {
        super(2, continuation);
        this.$uiState$delegate = c0ev9;
        this.$oftenWatchVm = skyLightOftenWatchViewModel;
        this.$listState = lazyListState;
        this.$coroutineScope = coroutineScope;
        this.$visibleItemsIndices$delegate = c0ev92;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$2$1 skyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$2$1 = new SkyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$2$1(this.$uiState$delegate, this.$oftenWatchVm, this.$listState, this.$coroutineScope, this.$visibleItemsIndices$delegate, continuation);
        skyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$2$1.L$0 = obj;
        return skyLightOftenWatchComponentKt$SkyLightOftenWatchComponent$2$1;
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
            Object obj2 = this.L$0;
            if ((!SkyLightOftenWatchComponentKt.LIZIZ(this.$uiState$delegate).LIZ.isEmpty()) && obj2 != null) {
                SkyLightOftenWatchViewModel skyLightOftenWatchViewModel = this.$oftenWatchVm;
                C0EV9<C384590Evm> c0ev9 = this.$uiState$delegate;
                LazyListState lazyListState = this.$listState;
                CoroutineScope coroutineScope = this.$coroutineScope;
                C0EV9<List<Integer>> c0ev92 = this.$visibleItemsIndices$delegate;
                if (SkyLightOftenWatchComponentKt.LIZIZ(c0ev9).LIZIZ) {
                    LiveKMPWrapperKt.LIZIZ(new ALambdaS839S0100000_8(lazyListState, 107), new ALambdaS533S0200000_8(coroutineScope, lazyListState, 18));
                }
                List<Integer> indexList = c0ev92.getValue();
                skyLightOftenWatchViewModel.getClass();
                Intrinsics.checkNotNullParameter(indexList, "indexList");
                skyLightOftenWatchViewModel.LJIIIIZZ.getValue().LIZJ = indexList;
                skyLightOftenWatchViewModel.LJII();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
