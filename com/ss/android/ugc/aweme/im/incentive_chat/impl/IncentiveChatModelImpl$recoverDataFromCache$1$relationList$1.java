package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import O.O;
import X.C0KOM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.db.IncentiveChatDatabase;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.db.IncentiveChatDbHelper;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$recoverDataFromCache$1$relationList$1", f = "IncentiveChatModelImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class IncentiveChatModelImpl$recoverDataFromCache$1$relationList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends ChatRelation>>, Object> {
    public final /* synthetic */ boolean $recoverGroup;
    public final /* synthetic */ boolean $recoverPrivate;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatModelImpl$recoverDataFromCache$1$relationList$1(boolean z, boolean z2, Continuation<? super IncentiveChatModelImpl$recoverDataFromCache$1$relationList$1> continuation) {
        super(2, continuation);
        this.$recoverGroup = z;
        this.$recoverPrivate = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveChatModelImpl$recoverDataFromCache$1$relationList$1(this.$recoverGroup, this.$recoverPrivate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends ChatRelation>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<ChatRelation>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<ChatRelation>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IncentiveChatDatabase incentiveChatDatabaseLIZJ = IncentiveChatDbHelper.LIZ.LIZJ();
            if (incentiveChatDatabaseLIZJ == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            try {
                C0KOM c0komLIZJ = incentiveChatDatabaseLIZJ.LIZJ();
                boolean z = this.$recoverGroup;
                if (z && this.$recoverPrivate) {
                    i = 2;
                } else if (this.$recoverPrivate) {
                    i = 1;
                } else if (z) {
                    i = 0;
                } else {
                    i = -1;
                }
                return c0komLIZJ.LJIIIZ(i);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.incentive_chat.im.IncentiveChatModelImpl$recoverDataFromCache$1$relationList$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog.LIZ(O.C("queryAllRelations t=", th.getMessage()));
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
