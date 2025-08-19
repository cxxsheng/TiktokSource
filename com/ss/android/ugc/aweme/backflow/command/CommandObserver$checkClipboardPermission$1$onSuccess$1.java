package com.ss.android.ugc.aweme.backflow.command;

import android.content.Context;
import android.os.Bundle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.backflow.command.CommandObserver$checkClipboardPermission$1$onSuccess$1", f = "CommandObserver.kt", i = {}, l = {277}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class CommandObserver$checkClipboardPermission$1$onSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $application;
    public final /* synthetic */ Bundle $params;
    public final /* synthetic */ String $smsInviteCode;
    public int label;
    public final /* synthetic */ CommandObserver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommandObserver$checkClipboardPermission$1$onSuccess$1(CommandObserver commandObserver, String str, Bundle bundle, Context context, Continuation<? super CommandObserver$checkClipboardPermission$1$onSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = commandObserver;
        this.$smsInviteCode = str;
        this.$params = bundle;
        this.$application = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommandObserver$checkClipboardPermission$1$onSuccess$1(this.this$0, this.$smsInviteCode, this.$params, this.$application, continuation);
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
            CommandObserver commandObserver = this.this$0;
            String str = this.$smsInviteCode;
            Bundle bundle = this.$params;
            this.label = 1;
            if (commandObserver.LJ(str, bundle, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (this.this$0.g) {
            CommandObserver commandObserver2 = CommandObserver.j;
            CommandObserver.n.getAndSet(true);
            this.this$0.LJFF(this.$application, this.$params);
        }
        return Unit.INSTANCE;
    }
}
