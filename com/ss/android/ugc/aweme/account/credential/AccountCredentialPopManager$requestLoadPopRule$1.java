package com.ss.android.ugc.aweme.account.credential;

import X.InterfaceC370550EXy;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.credential.AccountCredentialPopManager$requestLoadPopRule$1", f = "AccountCredentialPopManager.kt", i = {}, l = {GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AccountCredentialPopManager$requestLoadPopRule$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC370550EXy $callback;
    public final /* synthetic */ String $requestScene;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountCredentialPopManager$requestLoadPopRule$1(InterfaceC370550EXy interfaceC370550EXy, String str, Continuation<? super AccountCredentialPopManager$requestLoadPopRule$1> continuation) {
        super(2, continuation);
        this.$callback = interfaceC370550EXy;
        this.$requestScene = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccountCredentialPopManager$requestLoadPopRule$1(this.$callback, this.$requestScene, continuation);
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AccountCredentialPopManager$requestLoadPopRule$1$popRule$1 accountCredentialPopManager$requestLoadPopRule$1$popRule$1 = new AccountCredentialPopManager$requestLoadPopRule$1$popRule$1(this.$requestScene, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, accountCredentialPopManager$requestLoadPopRule$1$popRule$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (obj != null) {
            InterfaceC370550EXy interfaceC370550EXy = this.$callback;
            if (interfaceC370550EXy != null) {
                interfaceC370550EXy.onLoadSuccess();
            }
        } else {
            InterfaceC370550EXy interfaceC370550EXy2 = this.$callback;
            if (interfaceC370550EXy2 != null) {
                interfaceC370550EXy2.onLoadFail();
            }
        }
        return Unit.INSTANCE;
    }
}
