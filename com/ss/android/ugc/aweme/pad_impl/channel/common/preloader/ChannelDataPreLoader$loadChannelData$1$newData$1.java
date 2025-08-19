package com.ss.android.ugc.aweme.pad_impl.channel.common.preloader;

import X.AnonymousClass1090;
import X.C10BJ;
import androidx.core.view.MotionEventCompat;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.api.PadCardChannelApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.common.preloader.ChannelDataPreLoader$loadChannelData$1$newData$1", f = "ChannelDataPreLoader.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_5}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ChannelDataPreLoader$loadChannelData$1$newData$1 extends SuspendLambda implements Function1<Continuation<? super C10BJ>, Object> {
    public final /* synthetic */ String $pageKey;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelDataPreLoader$loadChannelData$1$newData$1(String str, Continuation<? super ChannelDataPreLoader$loadChannelData$1$newData$1> continuation) {
        super(1, continuation);
        this.$pageKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ChannelDataPreLoader$loadChannelData$1$newData$1(this.$pageKey, continuation);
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
            PadCardChannelApi padCardChannelApi = ChannelDataPreLoader.LIZ;
            int iLIZ = AnonymousClass1090.LIZ(this.$pageKey);
            String str = this.$pageKey;
            this.label = 1;
            obj = padCardChannelApi.getPadCardChannelList(str, 0, 0, iLIZ, null, null, null, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
