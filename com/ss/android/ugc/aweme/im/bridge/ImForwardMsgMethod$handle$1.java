package com.ss.android.ugc.aweme.im.bridge;

import X.C1745320vPT;
import X.C528670Kha;
import X.InterfaceC528680Khb;
import X.InterfaceC528690Khc;
import android.content.Context;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.bridge.ImForwardMsgMethod$handle$1", f = "ImForwardMsgMethod.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_4}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class ImForwardMsgMethod$handle$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ CompletionBlock<InterfaceC528690Khc> $callback;
    public final /* synthetic */ InterfaceC528680Khb $params;
    public final /* synthetic */ String $scene;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C528670Kha this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImForwardMsgMethod$handle$1(InterfaceC528680Khb interfaceC528680Khb, CompletionBlock<InterfaceC528690Khc> completionBlock, C528670Kha c528670Kha, String str, Continuation<? super ImForwardMsgMethod$handle$1> continuation) {
        super(2, continuation);
        this.$params = interfaceC528680Khb;
        this.$callback = completionBlock;
        this.this$0 = c528670Kha;
        this.$scene = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ImForwardMsgMethod$handle$1 imForwardMsgMethod$handle$1 = new ImForwardMsgMethod$handle$1(this.$params, this.$callback, this.this$0, this.$scene, continuation);
        imForwardMsgMethod$handle$1.L$0 = obj;
        return imForwardMsgMethod$handle$1;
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
            Object obj2 = this.L$0;
            String conversationId = this.$params.getConversationId();
            this.L$0 = obj2;
            this.label = 1;
            obj = ConversationUtilKt.LIZIZ(conversationId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Conversation conversation = (Conversation) obj;
        if (conversation == null) {
            CompletionBlock.DefaultImpls.onFailure$default(this.$callback, 0, "no conversation", null, 4, null);
            return Unit.INSTANCE;
        }
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(this.$params.getMsgId());
        if (longOrNull != null) {
            final long jLongValue = longOrNull.longValue();
            MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
            final CompletionBlock<InterfaceC528690Khc> completionBlock = this.$callback;
            final C528670Kha c528670Kha = this.this$0;
            final String str = this.$scene;
            messageOperatorImplLIZ.LJFF(jLongValue, conversation, new IRequestListener<Message>() { // from class: X.0KhY
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    CompletionBlock<InterfaceC528690Khc> completionBlock2 = completionBlock;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("not found message,msgid=");
                    sb.append(jLongValue);
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, StringBuilderCache.release(sb), null, 4, null);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message) {
                    Message message2 = message;
                    if (message2 == null) {
                        CompletionBlock<InterfaceC528690Khc> completionBlock2 = completionBlock;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("not found message,msgid=");
                        sb.append(jLongValue);
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, StringBuilderCache.release(sb), null, 4, null);
                        return;
                    }
                    C528670Kha c528670Kha2 = c528670Kha;
                    String str2 = str;
                    CompletionBlock<InterfaceC528690Khc> completionBlock3 = completionBlock;
                    c528670Kha2.getClass();
                    BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message2, true);
                    if (baseContentLJLIL == null) {
                        return;
                    }
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    Context topActivity = platformAbility.getApplication().getTopActivity();
                    if (topActivity == null) {
                        topActivity = platformAbility.getApplication().getApplication();
                    }
                    C1731240v2l.LJFF(topActivity, baseContentLJLIL, message2, str2, null, 16);
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock3, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC528690Khc.class), null, 2, null);
                }
            });
            return Unit.INSTANCE;
        }
        CompletionBlock.DefaultImpls.onFailure$default(this.$callback, 0, "msgId is not long", null, 4, null);
        return Unit.INSTANCE;
    }
}
