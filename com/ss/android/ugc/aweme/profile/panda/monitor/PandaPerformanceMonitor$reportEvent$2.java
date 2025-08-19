package com.ss.android.ugc.aweme.profile.panda.monitor;

import X.C192232102h;
import com.GlobalProxyLancet;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.panda.monitor.PandaPerformanceMonitor$reportEvent$2", f = "PandaPerformanceMonitor.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PandaPerformanceMonitor$reportEvent$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $costTime;
    public final /* synthetic */ String $funcName;
    public final /* synthetic */ String $pageName;
    public int label;
    public final /* synthetic */ C192232102h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PandaPerformanceMonitor$reportEvent$2(C192232102h c192232102h, String str, String str2, long j, Continuation<? super PandaPerformanceMonitor$reportEvent$2> continuation) {
        super(2, continuation);
        this.this$0 = c192232102h;
        this.$funcName = str;
        this.$pageName = str2;
        this.$costTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PandaPerformanceMonitor$reportEvent$2(this.this$0, this.$funcName, this.$pageName, this.$costTime, continuation);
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
            C192232102h c192232102h = this.this$0;
            HashMap<String, Long> map = this.this$0.LIZJ.get(this.$funcName);
            Intrinsics.checkNotNull(map);
            HashMap map2 = new HashMap(map);
            String str = this.$pageName;
            String str2 = this.$funcName;
            long j = this.$costTime;
            this.label = 1;
            c192232102h.getClass();
            if (BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new PandaPerformanceMonitor$reportEventReal$2(c192232102h, str2, str, j, map2, null), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        HashMap<String, Long> map3 = this.this$0.LIZJ.get(this.$funcName);
        Intrinsics.checkNotNull(map3);
        map3.clear();
        return Unit.INSTANCE;
    }
}
