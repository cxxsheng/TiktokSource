package com.ss.android.ugc.aweme.checkpoint;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import com.ss.android.ugc.aweme.checkpoint.CheckPointExitInfoHelper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.checkpoint.CheckPointExitInfoHelper$getExitInfoAndResetRepo$1", f = "CheckPointExitInfoService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class CheckPointExitInfoHelper$getExitInfoAndResetRepo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckPointExitInfoHelper$getExitInfoAndResetRepo$1(Context context, Continuation<? super CheckPointExitInfoHelper$getExitInfoAndResetRepo$1> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CheckPointExitInfoHelper$getExitInfoAndResetRepo$1(this.$context, continuation);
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
            CheckPointExitInfoHelper checkPointExitInfoHelper = CheckPointExitInfoHelper.LIZ;
            Context context = this.$context;
            int i = Build.VERSION.SDK_INT;
            if (i >= 26 && i < 30) {
                CheckPointExitInfoHelper.LIZJ().storeBoolean("exit_request_by_user", true);
            } else {
                CheckPointExitInfoHelper.LIZJ().clear();
            }
            Npth.registerCrashCallback(new ICrashCallback() { // from class: X.0HQJ
                @Override // com.bytedance.crash.ICrashCallback
                public final void onCrash(CrashType type, String str, Thread thread) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    CheckPointExitInfoHelper checkPointExitInfoHelper2 = CheckPointExitInfoHelper.LIZ;
                    CheckPointExitInfoHelper.LIZJ().storeBoolean("exit_request_by_user", false);
                }
            }, CrashType.ALL);
            if (i < 26 && context != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, new Intent(context, (Class<?>) CheckPointExitInfoService.class));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
