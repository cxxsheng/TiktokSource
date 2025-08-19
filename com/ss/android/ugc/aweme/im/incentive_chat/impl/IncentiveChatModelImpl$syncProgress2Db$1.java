package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import X.C0KOM;
import X.C1855820yHh;
import X.C1855850yHk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.db.IncentiveChatDatabase;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.db.IncentiveChatDbHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$syncProgress2Db$1", f = "IncentiveChatModelImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class IncentiveChatModelImpl$syncProgress2Db$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $conversationId;
    public final /* synthetic */ C1855820yHh $progress;
    public final /* synthetic */ String $source;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatModelImpl$syncProgress2Db$1(String str, String str2, C1855820yHh c1855820yHh, Continuation<? super IncentiveChatModelImpl$syncProgress2Db$1> continuation) {
        super(2, continuation);
        this.$conversationId = str;
        this.$source = str2;
        this.$progress = c1855820yHh;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveChatModelImpl$syncProgress2Db$1(this.$conversationId, this.$source, this.$progress, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IncentiveChatDatabase incentiveChatDatabaseLIZJ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("syncProgress2Db conversationId=");
                sb.append(this.$conversationId);
                sb.append(",source=");
                sb.append(this.$source);
                IMLog.i(StringBuilderCache.release(sb));
                incentiveChatDatabaseLIZJ = IncentiveChatDbHelper.LIZ.LIZJ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.IncentiveChatModelImpl$syncProgress2Db$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("syncProgress2Db fail: ");
                sb2.append(e.getMessage());
                IMLog.LIZJ(StringBuilderCache.release(sb2));
            }
            if (incentiveChatDatabaseLIZJ == null) {
                return Unit.INSTANCE;
            }
            C0KOM c0komLIZJ = incentiveChatDatabaseLIZJ.LIZJ();
            C1855820yHh c1855820yHh = this.$progress;
            if (c1855820yHh == null) {
                c0komLIZJ.LIZIZ(this.$conversationId);
            } else {
                c0komLIZJ.LJIIIIZZ(C1855850yHk.LIZ(c1855820yHh));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
