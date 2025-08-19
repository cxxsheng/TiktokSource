package com.ss.android.ecom.pigeon.base.monitor;

import X.C1100850ee0;
import X.InterfaceC1100100ecn;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ecom.pigeon.base.debug.PigeonDebugUtils;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.base.monitor.PigeonChainMonitor$reportChain$1", f = "PigeonChainMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class PigeonChainMonitor$reportChain$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC1100100ecn $depContext;
    public final /* synthetic */ C1100850ee0 $extra;
    public final /* synthetic */ IMessageModel $message;
    public final /* synthetic */ int $msgSource;
    public int label;
    public final /* synthetic */ PigeonChainMonitor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PigeonChainMonitor$reportChain$1(PigeonChainMonitor pigeonChainMonitor, IMessageModel iMessageModel, int i, C1100850ee0 c1100850ee0, InterfaceC1100100ecn interfaceC1100100ecn, Continuation<? super PigeonChainMonitor$reportChain$1> continuation) {
        super(2, continuation);
        this.this$0 = pigeonChainMonitor;
        this.$message = iMessageModel;
        this.$msgSource = i;
        this.$extra = c1100850ee0;
        this.$depContext = interfaceC1100100ecn;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PigeonChainMonitor$reportChain$1(this.this$0, this.$message, this.$msgSource, this.$extra, this.$depContext, continuation);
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
            try {
                this.this$0.LIZLLL(this.$message, this.$msgSource, this.$extra, this.$depContext);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.ba.mon.PigeonChainMonitor$reportChain$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                PigeonDebugUtils.LIZIZ(this.$depContext, e);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
