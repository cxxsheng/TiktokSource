package com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji;

import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiCacheManager$realWarmup$4", f = "AutoEmojiCacheManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AutoEmojiCacheManager$realWarmup$4 extends SuspendLambda implements Function3<FlowCollector<? super String>, Throwable, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public AutoEmojiCacheManager$realWarmup$4(Continuation<? super AutoEmojiCacheManager$realWarmup$4> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(FlowCollector<? super String> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
        AutoEmojiCacheManager$realWarmup$4 autoEmojiCacheManager$realWarmup$4 = new AutoEmojiCacheManager$realWarmup$4(continuation);
        autoEmojiCacheManager$realWarmup$4.L$0 = th;
        return autoEmojiCacheManager$realWarmup$4.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IMLog.LIZLLL("AutoEmojiCache", "warmup error", (Throwable) this.L$0);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
