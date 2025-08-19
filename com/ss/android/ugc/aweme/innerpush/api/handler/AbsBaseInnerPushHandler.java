package com.ss.android.ugc.aweme.innerpush.api.handler;

import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class AbsBaseInnerPushHandler implements InnerPushHandler {
    public final Lazy innerPushService$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS346S0000000_48.get$arr$(358));
    public InnerPushMessage lastShowMsg;

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public void receiveInnerPush(InnerPushMessage message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public final InnerPushMessage getLastShowMsg() {
        return this.lastShowMsg;
    }

    private final IInnerPushService getInnerPushService() {
        return (IInnerPushService) this.innerPushService$delegate.getValue();
    }

    public final void setLastShowMsg(InnerPushMessage innerPushMessage) {
        this.lastShowMsg = innerPushMessage;
    }

    public final void realShowInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.lastShowMsg = message;
        showInnerPush(message);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        return getInnerPushService().shouldAddToAssembleList().and(getInnerPushService().checkShowAssembleNotification());
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public CheckResult shouldShowInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return getInnerPushService().shouldAddToAssembleList().and(getInnerPushService().checkShowNotification());
    }
}
