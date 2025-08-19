package com.ss.android.ugc.aweme.detect;

import X.C420640GUp;
import X.C549030LYk;
import X.InterfaceC549040LYl;
import com.bytedance.byted_bach_sdk.BachAlgorithmSystem;
import com.bytedance.byted_bach_sdk.buffer.BachAlgorithmOutput;
import com.ss.android.ugc.aweme.mob.DetectServiceMob;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.detect.DetectServiceImpl$processImages$2$1$1$1", f = "DetectServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DetectServiceImpl$processImages$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC549040LYl $callback;
    public final /* synthetic */ C549030LYk $detectConfig;
    public final /* synthetic */ BachAlgorithmSystem.BachErrorCode $error;
    public final /* synthetic */ int $index;
    public final /* synthetic */ String $path;
    public final /* synthetic */ BachAlgorithmOutput $result;
    public int label;
    public final /* synthetic */ DetectServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetectServiceImpl$processImages$2$1$1$1(DetectServiceImpl detectServiceImpl, InterfaceC549040LYl interfaceC549040LYl, int i, C549030LYk c549030LYk, String str, BachAlgorithmOutput bachAlgorithmOutput, BachAlgorithmSystem.BachErrorCode bachErrorCode, Continuation<? super DetectServiceImpl$processImages$2$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = detectServiceImpl;
        this.$callback = interfaceC549040LYl;
        this.$index = i;
        this.$detectConfig = c549030LYk;
        this.$path = str;
        this.$result = bachAlgorithmOutput;
        this.$error = bachErrorCode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DetectServiceImpl$processImages$2$1$1$1(this.this$0, this.$callback, this.$index, this.$detectConfig, this.$path, this.$result, this.$error, continuation);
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
            this.this$0.LIZLLL = true;
            this.$callback.onProgress(this.$index);
            int i = C420640GUp.LIZ[this.$detectConfig.LIZ.getType().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    DetectServiceImpl detectServiceImpl = this.this$0;
                    String str = this.$path;
                    BachAlgorithmOutput bachAlgorithmOutput = this.$result;
                    InterfaceC549040LYl interfaceC549040LYl = this.$callback;
                    detectServiceImpl.getClass();
                    DetectServiceImpl.LIZLLL(str, bachAlgorithmOutput, interfaceC549040LYl);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                DetectServiceMob detectServiceMobLIZJ = this.this$0.LIZJ();
                detectServiceMobLIZJ.LJ = System.currentTimeMillis();
                detectServiceMobLIZJ.LIZIZ(true);
                DetectServiceImpl detectServiceImpl2 = this.this$0;
                String str2 = this.$path;
                BachAlgorithmOutput bachAlgorithmOutput2 = this.$result;
                BachAlgorithmSystem.BachErrorCode bachErrorCode = this.$error;
                InterfaceC549040LYl interfaceC549040LYl2 = this.$callback;
                detectServiceImpl2.getClass();
                DetectServiceImpl.LJFF(str2, bachAlgorithmOutput2, bachErrorCode, interfaceC549040LYl2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
