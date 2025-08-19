package com.ss.android.ugc.aweme.account.credential;

import X.C807370Vf2;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.credential.AccountCredentialPopManager$requestLoadPopRule$1$popRule$1", f = "AccountCredentialPopManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class AccountCredentialPopManager$requestLoadPopRule$1$popRule$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C807370Vf2>, Object> {
    public final /* synthetic */ String $requestScene;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountCredentialPopManager$requestLoadPopRule$1$popRule$1(String str, Continuation<? super AccountCredentialPopManager$requestLoadPopRule$1$popRule$1> continuation) {
        super(2, continuation);
        this.$requestScene = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AccountCredentialPopManager$requestLoadPopRule$1$popRule$1(this.$requestScene, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C807370Vf2> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0090  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.credential.AccountCredentialPopManager$requestLoadPopRule$1$popRule$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
