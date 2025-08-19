package com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges;

import X.C0LKR;
import X.C1727680ux1;
import X.C517030K9i;
import X.InterfaceC517000K9f;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.enter.ChatRoomEnterAction;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges.JumpToMessageMethod$handle$1", f = "JumpToMessageMethod.kt", i = {}, l = {49}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class JumpToMessageMethod$handle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ IBDXBridgeContext $bridgeContext;
    public final /* synthetic */ CompletionBlock<InterfaceC517000K9f> $callback;
    public final /* synthetic */ String $conversationShortId;
    public final /* synthetic */ boolean $isSingleChat;
    public final /* synthetic */ String $messageUuid;
    public final /* synthetic */ String $targetUserId;
    public int label;
    public final /* synthetic */ C517030K9i this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JumpToMessageMethod$handle$1(CompletionBlock<InterfaceC517000K9f> completionBlock, C517030K9i c517030K9i, IBDXBridgeContext iBDXBridgeContext, boolean z, String str, String str2, String str3, Continuation<? super JumpToMessageMethod$handle$1> continuation) {
        super(2, continuation);
        this.$callback = completionBlock;
        this.this$0 = c517030K9i;
        this.$bridgeContext = iBDXBridgeContext;
        this.$isSingleChat = z;
        this.$targetUserId = str;
        this.$conversationShortId = str2;
        this.$messageUuid = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JumpToMessageMethod$handle$1(this.$callback, this.this$0, this.$bridgeContext, this.$isSingleChat, this.$targetUserId, this.$conversationShortId, this.$messageUuid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int intValue;
        String str;
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String str2 = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objWithContext);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            JumpToMessageMethod$handle$1$message$1 jumpToMessageMethod$handle$1$message$1 = new JumpToMessageMethod$handle$1$message$1(this.$isSingleChat, this.$messageUuid, this.$conversationShortId, null);
            this.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, jumpToMessageMethod$handle$1$message$1, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Message message = (Message) objWithContext;
        if (message == null) {
            IMLog.LIZJ("message not found");
            CompletionBlock.DefaultImpls.onFailure$default(this.$callback, 0, "message not found", null, 4, null);
            return Unit.INSTANCE;
        }
        if (message.isDeleted()) {
            IMLog.LIZJ("message has been deleted");
            CompletionBlock.DefaultImpls.onFailure$default(this.$callback, 0, "message has been deleted", null, 4, null);
            return Unit.INSTANCE;
        }
        ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12((CompletionBlock) this.$callback, (CompletionBlock<Object>) 389);
        C1727680ux1 c1727680ux1 = ChatRoomEnterAction.Companion;
        C517030K9i c517030K9i = this.this$0;
        IBDXBridgeContext iBDXBridgeContext = this.$bridgeContext;
        c517030K9i.getClass();
        Context ownerActivity = iBDXBridgeContext.getOwnerActivity();
        if (ownerActivity == null && (ownerActivity = ActivityStack.getValidTopActivity()) == null) {
            ownerActivity = PlatformAbility.LIZIZ.getApplication().getApplicationContext();
        }
        if (this.$isSingleChat) {
            intValue = ChatRoomEnterType.TypeFriend.getIntValue();
        } else {
            intValue = ChatRoomEnterType.TypeGroup.getIntValue();
        }
        C0LKR c0lkr = new C0LKR(intValue);
        boolean z = this.$isSingleChat;
        if (z) {
            str = this.$targetUserId;
        } else {
            str = "";
        }
        c0lkr.LIZIZ = str;
        if (!z) {
            str2 = this.$conversationShortId;
        }
        c0lkr.LIZLLL = str2;
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        businessExtra.setTargetMsgOrderIndex(message.getOrderIndex());
        c0lkr.LJIIIIZZ = businessExtra;
        EnterChatParamsV2 enterChatParamsV2LIZ = c0lkr.LIZ();
        c1727680ux1.getClass();
        C1727680ux1.LIZJ(ownerActivity, enterChatParamsV2LIZ, aLambdaS896S0100000_12);
        return Unit.INSTANCE;
    }
}
