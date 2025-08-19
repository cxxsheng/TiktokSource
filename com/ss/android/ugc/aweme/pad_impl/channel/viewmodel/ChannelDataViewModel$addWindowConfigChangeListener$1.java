package com.ss.android.ugc.aweme.pad_impl.channel.viewmodel;

import X.C0LR4;
import X.C546770LPs;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel$addWindowConfigChangeListener$1", f = "ChannelDataViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ChannelDataViewModel$addWindowConfigChangeListener$1 extends SuspendLambda implements Function2<C0LR4, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<BreakPointUpdate, Unit> $onWindowConfigChangeAction;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ChannelDataViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChannelDataViewModel$addWindowConfigChangeListener$1(ChannelDataViewModel channelDataViewModel, Function1<? super BreakPointUpdate, Unit> function1, Continuation<? super ChannelDataViewModel$addWindowConfigChangeListener$1> continuation) {
        super(2, continuation);
        this.this$0 = channelDataViewModel;
        this.$onWindowConfigChangeAction = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ChannelDataViewModel$addWindowConfigChangeListener$1 channelDataViewModel$addWindowConfigChangeListener$1 = new ChannelDataViewModel$addWindowConfigChangeListener$1(this.this$0, this.$onWindowConfigChangeAction, continuation);
        channelDataViewModel$addWindowConfigChangeListener$1.L$0 = obj;
        return channelDataViewModel$addWindowConfigChangeListener$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C0LR4 c0lr4, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c0lr4, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0LR4 c0lr4 = (C0LR4) this.L$0;
            String str = this.this$0.n;
            if (str == null || str.length() == 0 || Intrinsics.areEqual(str, C546770LPs.LIZ)) {
                ChannelDataViewModel channelDataViewModel = this.this$0;
                BreakPointUpdate breakPointUpdate = c0lr4.LIZ;
                channelDataViewModel.o = breakPointUpdate;
                this.$onWindowConfigChangeAction.invoke(breakPointUpdate);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
