package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import X.C504930JkO;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl$recoverDataFromCache$1", f = "IncentiveChatModelImpl.kt", i = {}, l = {1057}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class IncentiveChatModelImpl$recoverDataFromCache$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $recoverGroup;
    public final /* synthetic */ boolean $recoverPrivate;
    public int label;
    public final /* synthetic */ IncentiveChatModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveChatModelImpl$recoverDataFromCache$1(IncentiveChatModelImpl incentiveChatModelImpl, boolean z, boolean z2, Continuation<? super IncentiveChatModelImpl$recoverDataFromCache$1> continuation) {
        super(2, continuation);
        this.this$0 = incentiveChatModelImpl;
        this.$recoverGroup = z;
        this.$recoverPrivate = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveChatModelImpl$recoverDataFromCache$1(this.this$0, this.$recoverGroup, this.$recoverPrivate, continuation);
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
            IncentiveChatModelImpl$recoverDataFromCache$1$relationList$1 incentiveChatModelImpl$recoverDataFromCache$1$relationList$1 = new IncentiveChatModelImpl$recoverDataFromCache$1$relationList$1(this.$recoverGroup, this.$recoverPrivate, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, incentiveChatModelImpl$recoverDataFromCache$1$relationList$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<ChatRelation> list = (List) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("relationList.len=");
        sb.append(list.size());
        IMLog.LIZ(StringBuilderCache.release(sb));
        for (ChatRelation chatRelation : list) {
            String conversationId = chatRelation.getConversationId();
            if (conversationId != null) {
                this.this$0.LJJJJIZL(chatRelation.isGroupChat()).put(conversationId, new MutableLiveData<>(chatRelation));
            }
        }
        ((LiveData) this.this$0.LJII.getValue()).postValue(new C504930JkO());
        return Unit.INSTANCE;
    }
}
