package com.ss.android.ugc.aweme.closefriends.widget;

import X.C1119940f8n;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.widget.exeception.UpdateWidgetToEmptyException;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager$checkFeatureEnv$2", f = "CloseFriendsWidgetManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class CloseFriendsWidgetManager$checkFeatureEnv$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;

    public CloseFriendsWidgetManager$checkFeatureEnv$2(Continuation<? super CloseFriendsWidgetManager$checkFeatureEnv$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CloseFriendsWidgetManager$checkFeatureEnv$2 closeFriendsWidgetManager$checkFeatureEnv$2 = new CloseFriendsWidgetManager$checkFeatureEnv$2(continuation);
        closeFriendsWidgetManager$checkFeatureEnv$2.L$0 = obj;
        return closeFriendsWidgetManager$checkFeatureEnv$2;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            if (!C1119940f8n.LIZ()) {
                CoroutineScopeKt.cancel(coroutineScope, "feature close", new UpdateWidgetToEmptyException("feature close", null));
            }
            if (ComplianceServiceProvider.teenModeService().isTeenModeON()) {
                CoroutineScopeKt.cancel(coroutineScope, "teen mode open", new UpdateWidgetToEmptyException("teen mode open", null));
            }
            if (!AccountProxyService.get().userService().isLogin()) {
                CoroutineScopeKt.cancel(coroutineScope, "user not login", new UpdateWidgetToEmptyException("user not login", null));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
