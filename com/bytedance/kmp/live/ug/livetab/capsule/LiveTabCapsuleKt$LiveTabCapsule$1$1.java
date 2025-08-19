package com.bytedance.kmp.live.ug.livetab.capsule;

import X.C0EV9;
import com.bytedance.kmp.live.ug.livetab.capsule.vm.CapsuleViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.SkylightTabsViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.capsule.LiveTabCapsuleKt$LiveTabCapsule$1$1", f = "LiveTabCapsule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LiveTabCapsuleKt$LiveTabCapsule$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0EV9<Boolean> $showLongCapsule$delegate;
    public final /* synthetic */ CapsuleViewModel $viewModel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTabCapsuleKt$LiveTabCapsule$1$1(CapsuleViewModel capsuleViewModel, C0EV9<Boolean> c0ev9, Continuation<? super LiveTabCapsuleKt$LiveTabCapsule$1$1> continuation) {
        super(2, continuation);
        this.$viewModel = capsuleViewModel;
        this.$showLongCapsule$delegate = c0ev9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LiveTabCapsuleKt$LiveTabCapsule$1$1(this.$viewModel, this.$showLongCapsule$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SkylightTabsViewModel skylightTabsViewModel;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$showLongCapsule$delegate.getValue().booleanValue() && (skylightTabsViewModel = this.$viewModel.LIZIZ) != null) {
                skylightTabsViewModel.LJII();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
