package com.ss.android.ugc.aweme.hotspot.utils;

import X.C552720LfH;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.hotspot.utils.HotSpotChannelBackgroundUtil$getHotSpotChannelBackgroundConfig$3", f = "HotSpotChannelBackgroundUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class HotSpotChannelBackgroundUtil$getHotSpotChannelBackgroundConfig$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C552720LfH $curConfig;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotChannelBackgroundUtil$getHotSpotChannelBackgroundConfig$3(C552720LfH c552720LfH, Continuation<? super HotSpotChannelBackgroundUtil$getHotSpotChannelBackgroundConfig$3> continuation) {
        super(2, continuation);
        this.$curConfig = c552720LfH;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HotSpotChannelBackgroundUtil$getHotSpotChannelBackgroundConfig$3(this.$curConfig, continuation);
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
            HotSpotChannelBackgroundUtil.LIZ.storeString("fe_config", this.$curConfig.LIZIZ());
            HotSpotChannelBackgroundUtil.LJFF(false, true);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
