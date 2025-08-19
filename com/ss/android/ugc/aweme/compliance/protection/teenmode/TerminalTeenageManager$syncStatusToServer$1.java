package com.ss.android.ugc.aweme.compliance.protection.teenmode;

import X.C1314690kCu;
import X.C1314950kDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.api.TeenageModeApi;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.api.TerminalTeenModeResp;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.compliance.protection.teenmode.TerminalTeenageManager$syncStatusToServer$1", f = "TerminalTeenageManager.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes22.dex */
public final class TerminalTeenageManager$syncStatusToServer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public TerminalTeenageManager$syncStatusToServer$1(Continuation<? super TerminalTeenageManager$syncStatusToServer$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TerminalTeenageManager$syncStatusToServer$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                TeenageModeApi.LIZ.getClass();
                TeenageModeApi teenageModeApiLIZ = C1314950kDK.LIZ();
                C1314690kCu c1314690kCu = C1314690kCu.LIZ;
                boolean z = C1314690kCu.LIZIZ;
                this.label = 1;
                obj = teenageModeApiLIZ.syncTerminalTeenMode(z, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("syncTerminalTeenMode response=");
            sb.append((TerminalTeenModeResp) obj);
            ALog.i("DeviceTeenageManager", StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.TerminalTeenageManager$syncStatusToServer$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("DeviceTeenageManager", e);
        }
        return Unit.INSTANCE;
    }
}
