package com.ss.android.ugc.aweme.livephoto;

import X.InterfaceC691210QxA;
import X.InterfaceC699930RQu;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.ttm.player.MediaPlayer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.livephoto.BaseLivePhotoComponent$stopWithDelay$1", f = "BaseLivePhotoComponent.kt", i = {}, l = {MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class BaseLivePhotoComponent$stopWithDelay$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $delay;
    public int label;
    public final /* synthetic */ BaseLivePhotoComponent<InterfaceC691210QxA> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLivePhotoComponent$stopWithDelay$1(long j, BaseLivePhotoComponent<InterfaceC691210QxA> baseLivePhotoComponent, Continuation<? super BaseLivePhotoComponent$stopWithDelay$1> continuation) {
        super(2, continuation);
        this.$delay = j;
        this.this$0 = baseLivePhotoComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseLivePhotoComponent$stopWithDelay$1(this.$delay, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            long j = this.$delay;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Object value = this.this$0.e.LIZJ.getValue();
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livephoto stopWithDelay:");
        sb.append(this.$delay);
        sb.append(", status:");
        sb.append(value);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        if (value == LivePhotoState.AFTER_RECORDING || value == LivePhotoState.PHOTO_TAKING) {
            BaseLivePhotoComponent<InterfaceC691210QxA> baseLivePhotoComponent = this.this$0;
            baseLivePhotoComponent.E0(new ALambdaS900S0100000_16(baseLivePhotoComponent, 303));
        }
        return Unit.INSTANCE;
    }
}
