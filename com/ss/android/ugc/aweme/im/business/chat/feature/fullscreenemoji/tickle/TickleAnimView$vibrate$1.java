package com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle;

import X.C559490LqC;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle.TickleAnimView$vibrate$1", f = "TickleAnimView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class TickleAnimView$vibrate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $duration;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TickleAnimView$vibrate$1(long j, Continuation<? super TickleAnimView$vibrate$1> continuation) {
        super(2, continuation);
        this.$duration = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TickleAnimView$vibrate$1(this.$duration, continuation);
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
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.$duration;
            if (Build.VERSION.SDK_INT >= 26) {
                Vibrator vibratorLIZ = C559490LqC.LIZ();
                if (vibratorLIZ != null) {
                    vibratorLIZ.vibrate(VibrationEffect.createOneShot(j, -1));
                }
            } else {
                Vibrator vibratorLIZ2 = C559490LqC.LIZ();
                if (vibratorLIZ2 != null) {
                    vibratorLIZ2.vibrate(j);
                }
            }
            IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("vibrate duration: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
