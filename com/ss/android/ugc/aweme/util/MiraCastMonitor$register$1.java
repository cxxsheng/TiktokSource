package com.ss.android.ugc.aweme.util;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.util.MiraCastMonitor$register$1", f = "MiraCastMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MiraCastMonitor$register$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public MiraCastMonitor$register$1(Continuation<? super MiraCastMonitor$register$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MiraCastMonitor$register$1(continuation);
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
            if (MiraCastMonitor.LIZJ == null) {
                MiraCastMonitor.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("MiraCastState", 1);
                Keva keva = MiraCastMonitor.LIZJ;
                if (keva != null) {
                    long j = keva.getLong("mirrorTime", 0L);
                    if (j != 0) {
                        BuildersKt__Builders_commonKt.launch$default(MiraCastMonitor.LIZLLL, Dispatchers.getMain(), null, new MiraCastMonitor$notifyRestoreStop$1(j, null), 2, null);
                        Keva keva2 = MiraCastMonitor.LIZJ;
                        if (keva2 != null) {
                            keva2.storeLong("mirrorTime", 0L);
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
