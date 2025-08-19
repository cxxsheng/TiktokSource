package com.ss.android.ugc.aweme.pad_impl.channel.viewmodel;

import X.C10BJ;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.api.PadCardChannelApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel$loadMore$1$1$newData$1", f = "ChannelDataViewModel.kt", i = {}, l = {331}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ChannelDataViewModel$loadMore$1$1$newData$1 extends SuspendLambda implements Function1<Continuation<? super C10BJ>, Object> {
    public final /* synthetic */ int $count;
    public final /* synthetic */ String $filterMap;
    public final /* synthetic */ int $offset;
    public int label;
    public final /* synthetic */ ChannelDataViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelDataViewModel$loadMore$1$1$newData$1(ChannelDataViewModel channelDataViewModel, int i, int i2, String str, Continuation<? super ChannelDataViewModel$loadMore$1$1$newData$1> continuation) {
        super(1, continuation);
        this.this$0 = channelDataViewModel;
        this.$offset = i;
        this.$count = i2;
        this.$filterMap = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ChannelDataViewModel$loadMore$1$1$newData$1(this.this$0, this.$offset, this.$count, this.$filterMap, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super C10BJ> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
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
            ChannelDataViewModel channelDataViewModel = this.this$0;
            PadCardChannelApi padCardChannelApi = channelDataViewModel.g;
            String str = channelDataViewModel.a;
            String str2 = channelDataViewModel.c;
            int i2 = this.$offset;
            int i3 = this.$count;
            String str3 = this.$filterMap;
            this.label = 1;
            obj = padCardChannelApi.getPadCardChannelList(str, 1, i2, i3, null, str2, str3, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
