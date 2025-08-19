package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import X.C0KOM;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.db.IncentiveChatDatabase;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.db.IncentiveChatDbHelper;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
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
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$syncSingleRelation2DB$1", f = "IncentiveChatModelImpl.kt", i = {}, l = {2648}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class IncentiveChatModelImpl$syncSingleRelation2DB$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $conversationId;
    public final /* synthetic */ ChatRelation $newRelation;
    public final /* synthetic */ String $source;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatModelImpl$syncSingleRelation2DB$1(String str, String str2, ChatRelation chatRelation, Continuation<? super IncentiveChatModelImpl$syncSingleRelation2DB$1> continuation) {
        super(2, continuation);
        this.$conversationId = str;
        this.$source = str2;
        this.$newRelation = chatRelation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveChatModelImpl$syncSingleRelation2DB$1(this.$conversationId, this.$source, this.$newRelation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IncentiveChatDatabase incentiveChatDatabaseLIZJ;
        String relationId;
        String relationId2;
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
            this.label = 1;
            if (DelayKt.delay(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cid=");
        sb.append(this.$conversationId);
        sb.append(",source=");
        sb.append(this.$source);
        IMLog.i(StringBuilderCache.release(sb));
        try {
            incentiveChatDatabaseLIZJ = IncentiveChatDbHelper.LIZ.LIZJ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.incentive_chat.im.IncentiveChatModelImpl$syncSingleRelation2DB$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
        if (incentiveChatDatabaseLIZJ == null) {
            return Unit.INSTANCE;
        }
        C0KOM c0komLIZJ = incentiveChatDatabaseLIZJ.LIZJ();
        ChatRelation chatRelationLJIILJJIL = c0komLIZJ.LJIILJJIL(this.$conversationId);
        if (this.$newRelation == null) {
            if (chatRelationLJIILJJIL != null && (relationId2 = chatRelationLJIILJJIL.getRelationId()) != null) {
                c0komLIZJ.LJ(relationId2);
            }
            return Unit.INSTANCE;
        }
        if (chatRelationLJIILJJIL != null) {
            relationId = chatRelationLJIILJJIL.getRelationId();
        } else {
            relationId = null;
        }
        if (relationId != null && !Intrinsics.areEqual(chatRelationLJIILJJIL.getRelationId(), this.$newRelation.getRelationId())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("relationId changed delete, old=");
            sb2.append(chatRelationLJIILJJIL.getRelationId());
            sb2.append(" new=");
            sb2.append(this.$newRelation.getRelationId());
            IMLog.LIZJ(StringBuilderCache.release(sb2));
            String relationId3 = chatRelationLJIILJJIL.getRelationId();
            Intrinsics.checkNotNull(relationId3);
            c0komLIZJ.LJ(relationId3);
        }
        c0komLIZJ.LJIIJ(this.$newRelation);
        return Unit.INSTANCE;
    }
}
