package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import X.C02QB;
import X.C529720KjH;
import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.SyncCMD;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.pb.ChatAIPetMemorySyncMessage;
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
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemorySyncHelper$handleFrontierPushMsg$1", f = "MemorySyncHelper.kt", i = {}, l = {708}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class MemorySyncHelper$handleFrontierPushMsg$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SyncCMD $cmd;
    public final /* synthetic */ C02QB $cmdData;
    public final /* synthetic */ Conversation $conversation;
    public final /* synthetic */ String $encryptKey;
    public final /* synthetic */ ChatAIPetMemorySyncMessage $msg;
    public int label;
    public final /* synthetic */ MemorySyncHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemorySyncHelper$handleFrontierPushMsg$1(MemorySyncHelper memorySyncHelper, ChatAIPetMemorySyncMessage chatAIPetMemorySyncMessage, SyncCMD syncCMD, C02QB c02qb, Conversation conversation, String str, Continuation<? super MemorySyncHelper$handleFrontierPushMsg$1> continuation) {
        super(2, continuation);
        this.this$0 = memorySyncHelper;
        this.$msg = chatAIPetMemorySyncMessage;
        this.$cmd = syncCMD;
        this.$cmdData = c02qb;
        this.$conversation = conversation;
        this.$encryptKey = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemorySyncHelper$handleFrontierPushMsg$1(this.this$0, this.$msg, this.$cmd, this.$cmdData, this.$conversation, this.$encryptKey, continuation);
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
            MutableSharedFlow<C529720KjH> mutableSharedFlow = this.this$0.LIZLLL;
            ChatAIPetMemorySyncMessage chatAIPetMemorySyncMessage = this.$msg;
            SyncCMD syncCMD = this.$cmd;
            C02QB c02qb = this.$cmdData;
            Conversation conversation = this.$conversation;
            String SyncGroupID = chatAIPetMemorySyncMessage.SyncGroupID;
            Intrinsics.checkNotNullExpressionValue(SyncGroupID, "SyncGroupID");
            Long SeqNum = this.$msg.SeqNum;
            Intrinsics.checkNotNullExpressionValue(SeqNum, "SeqNum");
            C529720KjH c529720KjH = new C529720KjH(chatAIPetMemorySyncMessage, syncCMD, c02qb, conversation, SyncGroupID, SeqNum.longValue(), this.$msg.Ticket, this.$encryptKey, PlatformAbility.LIZIZ.getAccount().getCurUserId());
            this.label = 1;
            if (mutableSharedFlow.emit(c529720KjH, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
