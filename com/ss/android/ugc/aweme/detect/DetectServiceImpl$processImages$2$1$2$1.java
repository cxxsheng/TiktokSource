package com.ss.android.ugc.aweme.detect;

import X.C420650GUq;
import X.C549030LYk;
import X.InterfaceC549040LYl;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.detect.DetectServiceImpl$processImages$2$1$2$1", f = "DetectServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DetectServiceImpl$processImages$2$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC549040LYl $callback;
    public final /* synthetic */ C549030LYk $detectConfig;
    public final /* synthetic */ String $path;
    public int label;
    public final /* synthetic */ DetectServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetectServiceImpl$processImages$2$1$2$1(DetectServiceImpl detectServiceImpl, C549030LYk c549030LYk, String str, InterfaceC549040LYl interfaceC549040LYl, Continuation<? super DetectServiceImpl$processImages$2$1$2$1> continuation) {
        super(2, continuation);
        this.this$0 = detectServiceImpl;
        this.$detectConfig = c549030LYk;
        this.$path = str;
        this.$callback = interfaceC549040LYl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DetectServiceImpl$processImages$2$1$2$1(this.this$0, this.$detectConfig, this.$path, this.$callback, continuation);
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
            int i = C420650GUq.LIZ[this.$detectConfig.LIZ.getType().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    DetectServiceImpl detectServiceImpl = this.this$0;
                    String str = this.$path;
                    InterfaceC549040LYl interfaceC549040LYl = this.$callback;
                    detectServiceImpl.getClass();
                    DetectServiceImpl.LIZLLL(str, null, interfaceC549040LYl);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                DetectServiceMob detectServiceMobLIZJ = this.this$0.LIZJ();
                detectServiceMobLIZJ.LJ = System.currentTimeMillis();
                detectServiceMobLIZJ.LIZIZ(false);
                DetectServiceImpl detectServiceImpl2 = this.this$0;
                String str2 = this.$path;
                InterfaceC549040LYl interfaceC549040LYl2 = this.$callback;
                detectServiceImpl2.getClass();
                DetectServiceImpl.LJFF(str2, null, null, interfaceC549040LYl2);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
