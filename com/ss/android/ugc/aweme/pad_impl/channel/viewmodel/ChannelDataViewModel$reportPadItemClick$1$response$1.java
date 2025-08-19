package com.ss.android.ugc.aweme.pad_impl.channel.viewmodel;

import X.C20983083u;
import com.ss.android.ugc.aweme.pad_impl.channel.child.data.api.PadChildrenApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel$reportPadItemClick$1$response$1", f = "ChannelDataViewModel.kt", i = {}, l = {421}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ChannelDataViewModel$reportPadItemClick$1$response$1 extends SuspendLambda implements Function1<Continuation<? super C20983083u>, Object> {
    public final /* synthetic */ int $dataType;
    public final /* synthetic */ String $id;
    public final /* synthetic */ String $pageKey;
    public int label;
    public final /* synthetic */ ChannelDataViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelDataViewModel$reportPadItemClick$1$response$1(ChannelDataViewModel channelDataViewModel, int i, String str, String str2, Continuation<? super ChannelDataViewModel$reportPadItemClick$1$response$1> continuation) {
        super(1, continuation);
        this.this$0 = channelDataViewModel;
        this.$dataType = i;
        this.$pageKey = str;
        this.$id = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ChannelDataViewModel$reportPadItemClick$1$response$1(this.this$0, this.$dataType, this.$pageKey, this.$id, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super C20983083u> continuation) {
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
            PadChildrenApi padChildrenApi = this.this$0.q;
            int i2 = this.$dataType;
            String str = this.$pageKey;
            String str2 = this.$id;
            this.label = 1;
            obj = padChildrenApi.reportCoverClick(i2, str, str2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
