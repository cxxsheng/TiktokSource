package com.ss.android.ugc.aweme.openplatform.im;

import X.C099P;
import X.C0LK4;
import X.C535900KtF;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.im.AuthIMMessageHandler$handle$1", f = "AuthIMMessageHandler.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AuthIMMessageHandler$handle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public int label;
    public final /* synthetic */ AuthIMMessageHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthIMMessageHandler$handle$1(AuthIMMessageHandler authIMMessageHandler, FragmentActivity fragmentActivity, Continuation<? super AuthIMMessageHandler$handle$1> continuation) {
        super(2, continuation);
        this.this$0 = authIMMessageHandler;
        this.$activity = fragmentActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthIMMessageHandler$handle$1(this.this$0, this.$activity, continuation);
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
            Bundle bundle = new Bundle();
            bundle.putString("auth_from_app", (String) this.this$0.LIZJ.getValue());
            new C099P();
            FragmentActivity fragmentActivity = this.$activity;
            this.label = 1;
            obj = C099P.LIZ("imAuthMessage", fragmentActivity, bundle, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            C535900KtF.LJ("AuthIMMessageHandler", "user cancel login");
            this.this$0.LIZJ("User not login", 20004, null, false);
            return Unit.INSTANCE;
        }
        AuthIMMessageHandler authIMMessageHandler = this.this$0;
        authIMMessageHandler.LJII = new C0LK4(new ALambdaS485S0200000_12(authIMMessageHandler, this.$activity, 195));
        FragmentTransaction fragmentTransactionBeginTransaction = this.$activity.getSupportFragmentManager().beginTransaction();
        C0LK4 c0lk4 = this.this$0.LJII;
        Intrinsics.checkNotNull(c0lk4);
        fragmentTransactionBeginTransaction.add(c0lk4, C0LK4.class.getSimpleName());
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        return Unit.INSTANCE;
    }
}
