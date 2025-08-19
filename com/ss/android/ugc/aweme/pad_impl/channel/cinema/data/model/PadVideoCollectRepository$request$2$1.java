package com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model;

import X.C1830380xcf;
import X.C192426109t;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoCollectRepository$request$2$1", f = "PadVideoCollectRepository.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class PadVideoCollectRepository$request$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C192426109t $holderData;
    public int label;
    public final /* synthetic */ PadVideoCollectRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadVideoCollectRepository$request$2$1(C192426109t c192426109t, PadVideoCollectRepository padVideoCollectRepository, Continuation<? super PadVideoCollectRepository$request$2$1> continuation) {
        super(2, continuation);
        this.$holderData = c192426109t;
        this.this$0 = padVideoCollectRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PadVideoCollectRepository$request$2$1(this.$holderData, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                int i2 = !this.$holderData.LIZ.LJIIIZ ? 1 : 0;
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                PadVideoCollectRepository$request$2$1$response$1 padVideoCollectRepository$request$2$1$response$1 = new PadVideoCollectRepository$request$2$1$response$1(this.this$0, this.$holderData, i2, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, padVideoCollectRepository$request$2$1$response$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C1830380xcf c1830380xcf = (C1830380xcf) obj;
            if (c1830380xcf == null) {
                z = false;
            }
            if (z && c1830380xcf.LIZ() == 0) {
                Function0<Unit> function0 = this.this$0.LIZIZ;
                if (function0 != null) {
                    function0.invoke();
                }
            } else {
                ALog.e("PadVideoCollectRepository", "data is null or error.");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.cin.dat.mo.PadVideoCollectRepository$request$2$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request failed: ");
            sb.append(e.getMessage());
            ALog.e("PadVideoCollectRepository", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }
}
