package com.bytedance.bdp.app.miniapp.krypton;

import X.C464190I2c;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;

@DebugMetadata(c = "com.bytedance.bdp.app.miniapp.krypton.KryptonVECameraType1List$downloadAndParseType1List$job$1", f = "KryptonVECameraType1List.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class KryptonVECameraType1List$downloadAndParseType1List$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ BdpAppContext $appContext;
    public int label;
    public final /* synthetic */ C464190I2c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KryptonVECameraType1List$downloadAndParseType1List$job$1(C464190I2c c464190I2c, BdpAppContext bdpAppContext, Continuation<? super KryptonVECameraType1List$downloadAndParseType1List$job$1> continuation) {
        super(2, continuation);
        this.this$0 = c464190I2c;
        this.$appContext = bdpAppContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new KryptonVECameraType1List$downloadAndParseType1List$job$1(this.this$0, this.$appContext, continuation);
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
            KryptonVECameraType1List$downloadAndParseType1List$job$1$result$1 kryptonVECameraType1List$downloadAndParseType1List$job$1$result$1 = new KryptonVECameraType1List$downloadAndParseType1List$job$1$result$1(this.this$0, this.$appContext, null);
            this.label = 1;
            obj = TimeoutKt.withTimeoutOrNull(300L, kryptonVECameraType1List$downloadAndParseType1List$job$1$result$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (obj == null) {
            BdpLogger.i("VECameraType1List", "Download timed out after 300 ms, task will continue on background");
        }
        return Unit.INSTANCE;
    }
}
