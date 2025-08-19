package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group;

import X.C19909112oI;
import X.C408230Fso;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupEnterChatRequestServiceLogic$onCreate$1$1", f = "GroupEnterChatRequestServiceLogic.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_4}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class GroupEnterChatRequestServiceLogic$onCreate$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Conversation $conversation;
    public int label;
    public final /* synthetic */ GroupEnterChatRequestServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupEnterChatRequestServiceLogic$onCreate$1$1(Conversation conversation, GroupEnterChatRequestServiceLogic groupEnterChatRequestServiceLogic, Continuation<? super GroupEnterChatRequestServiceLogic$onCreate$1$1> continuation) {
        super(2, continuation);
        this.$conversation = conversation;
        this.this$0 = groupEnterChatRequestServiceLogic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupEnterChatRequestServiceLogic$onCreate$1$1(this.$conversation, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                ChatRoomApiKt.LIZ.getClass();
                ChatRoomApiKt chatRoomApiKtLIZ = ChatRoomApiKt.Companion.LIZ();
                String strLIZ = C19909112oI.LIZ();
                C408230Fso c408230Fso = new C408230Fso(this.$conversation.getConversationShortId(), this.$conversation.getConversationId(), this.$conversation.getConversationType(), 100, null, null, null, null, null);
                this.label = 1;
                if (chatRoomApiKtLIZ.enterChat(strLIZ, c408230Fso, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.roo.servicelogic.gr.GroupEnterChatRequestServiceLogic$onCreate$1$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            this.this$0.d = null;
            IMModuleTag iMModuleTag = IMModuleTag.ENTER_CHAT_REQUEST;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("group enter_chat request failed with ");
            sb.append(th);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }
}
