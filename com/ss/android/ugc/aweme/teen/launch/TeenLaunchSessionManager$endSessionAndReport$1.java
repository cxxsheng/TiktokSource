package com.ss.android.ugc.aweme.teen.launch;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager$endSessionAndReport$1", f = "TeenLaunchSessionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TeenLaunchSessionManager$endSessionAndReport$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ TeenLaunchSession $session;
    public final /* synthetic */ long $sessionId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenLaunchSessionManager$endSessionAndReport$1(long j, TeenLaunchSession teenLaunchSession, Continuation<? super TeenLaunchSessionManager$endSessionAndReport$1> continuation) {
        super(2, continuation);
        this.$sessionId = j;
        this.$session = teenLaunchSession;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TeenLaunchSessionManager$endSessionAndReport$1(this.$sessionId, this.$session, continuation);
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
                TeenLaunchSessionManager.LIZIZ.remove(Boxing.boxLong(this.$sessionId));
                TeenLaunchSessionManager teenLaunchSessionManager = TeenLaunchSessionManager.LIZ;
                TeenLaunchSession teenLaunchSession = this.$session;
                teenLaunchSessionManager.getClass();
                TeenLaunchSessionManager.LJ(teenLaunchSession);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.lau.TeenLaunchSessionManager$endSessionAndReport$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "teen_launch_endSessionAndReport");
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
