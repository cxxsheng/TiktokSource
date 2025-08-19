package com.ss.android.ugc.aweme.compliance.protection.teenmode;

import X.C0V36;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.compliance.protection.teenmode.TerminalTeenageManagerNew$listener$1$onMinorModeChange$1", f = "TerminalTeenageManagerNew.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes22.dex */
public final class TerminalTeenageManagerNew$listener$1$onMinorModeChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isTeenMode;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TerminalTeenageManagerNew$listener$1$onMinorModeChange$1(boolean z, Continuation<? super TerminalTeenageManagerNew$listener$1$onMinorModeChange$1> continuation) {
        super(2, continuation);
        this.$isTeenMode = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TerminalTeenageManagerNew$listener$1$onMinorModeChange$1(this.$isTeenMode, continuation);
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
                boolean z = TerminalTeenageManagerNew.LIZ;
                TeenageModeApi teenageModeApi = (TeenageModeApi) TerminalTeenageManagerNew.LJIIJ.getValue();
                boolean z2 = this.$isTeenMode;
                this.label = 1;
                obj = teenageModeApi.syncTerminalTeenMode(z2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("syncTerminalTeenMode response=");
            sb.append((TerminalTeenModeResp) obj);
            C0V36.LIZ("DeviceTeenageManagerNew", StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee.TerminalTeenageManagerNew$listener$1$onMinorModeChange$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "DeviceTeenageManagerNew: syncTerminalTeenMode error");
        }
        return Unit.INSTANCE;
    }
}
