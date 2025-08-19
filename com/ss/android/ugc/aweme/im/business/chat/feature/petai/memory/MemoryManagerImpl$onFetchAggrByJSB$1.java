package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import X.C0KQN;
import X.C1723450uqC;
import X.C529380Kij;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.exp.ImPetAIAggrOptSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.model.AggrInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.Map;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl$onFetchAggrByJSB$1", f = "MemoryManagerImpl.kt", i = {0, 0}, l = {1304, 1314, 1316}, m = "invokeSuspend", n = {"conversation", "convShortId"}, s = {"L$0", "J$0"})
/* loaded from: classes5.dex */
public final class MemoryManagerImpl$onFetchAggrByJSB$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $conversationId;
    public final /* synthetic */ boolean $isSyncData;
    public final /* synthetic */ Map<String, Object> $requestBody;
    public final /* synthetic */ String $responseStr;
    public final /* synthetic */ String $scene;
    public long J$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ MemoryManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryManagerImpl$onFetchAggrByJSB$1(String str, String str2, Map<String, ? extends Object> map, MemoryManagerImpl memoryManagerImpl, String str3, boolean z, Continuation<? super MemoryManagerImpl$onFetchAggrByJSB$1> continuation) {
        super(2, continuation);
        this.$conversationId = str;
        this.$responseStr = str2;
        this.$requestBody = map;
        this.this$0 = memoryManagerImpl;
        this.$scene = str3;
        this.$isSyncData = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemoryManagerImpl$onFetchAggrByJSB$1(this.$conversationId, this.$responseStr, this.$requestBody, this.this$0, this.$scene, this.$isSyncData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Conversation conversationLJII;
        long conversationShortId;
        C529380Kij c529380Kij;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            conversationShortId = this.J$0;
            conversationLJII = (Conversation) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            conversationLJII = C1723450uqC.LIZ().LJII(this.$conversationId);
            if (conversationLJII == null) {
                return Unit.INSTANCE;
            }
            conversationShortId = conversationLJII.getConversationShortId();
            AggrInfoResponse aggrInfoResponse = (AggrInfoResponse) GsonUtil.LJII(AggrInfoResponse.class, this.$responseStr);
            if (aggrInfoResponse != null) {
                aggrInfoResponse.status_code = 0;
            }
            Object obj2 = this.$requestBody.get("secret_key_request");
            if (obj2 instanceof C529380Kij) {
                c529380Kij = (C529380Kij) obj2;
            } else {
                c529380Kij = null;
            }
            MemoryManagerImpl memoryManagerImpl = this.this$0;
            String strValueOf = String.valueOf(conversationShortId);
            String str = this.$conversationId;
            boolean zAreEqual = Intrinsics.areEqual(this.$scene, "im_enter_conversation_page");
            this.L$0 = conversationLJII;
            this.J$0 = conversationShortId;
            this.label = 1;
            if (memoryManagerImpl.LJIIZILJ(aggrInfoResponse, strValueOf, str, zAreEqual, c529380Kij, "onFetchAggrByJSB", this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (Intrinsics.areEqual(this.$scene, "im_enter_conversation_page") && ((Number) ImPetAIAggrOptSetting.LIZ.getValue()).intValue() > 0) {
            MemoryManagerImpl memoryManagerImpl2 = this.this$0;
            this.L$0 = null;
            this.label = 2;
            if (memoryManagerImpl2.LJJII(conversationLJII, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (this.$isSyncData) {
            MemoryManagerImpl memoryManagerImpl3 = this.this$0;
            C0KQN c0kqn = new C0KQN(conversationShortId);
            this.L$0 = null;
            this.label = 3;
            if (memoryManagerImpl3.LIZJ(c0kqn, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
