package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre;

import X.C20456814uR;
import X.C527780Kg9;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper$onUpdateMessage$1", f = "GroupPFPHelper.kt", i = {}, l = {751}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class GroupPFPHelper$onUpdateMessage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<Message> $list;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupPFPHelper$onUpdateMessage$1(List<Message> list, Continuation<? super GroupPFPHelper$onUpdateMessage$1> continuation) {
        super(2, continuation);
        this.$list = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupPFPHelper$onUpdateMessage$1(this.$list, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        String string;
        boolean z;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                it = (Iterator) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            List<Message> list = this.$list;
            if (list != null) {
                it = list.iterator();
            }
            return Unit.INSTANCE;
        }
        while (it.hasNext()) {
            Message message = (Message) it.next();
            if (C20456814uR.LIZIZ(message) && (message.getMsgType() == 111 || message.getMsgType() == 116)) {
                GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                C527780Kg9 c527780Kg9LJ = GroupPFPHelper.LJ(message);
                if (c527780Kg9LJ == null || (string = Boxing.boxLong(c527780Kg9LJ.LIZ()).toString()) == null) {
                    string = "";
                }
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("batchId = ");
                sb.append(string);
                sb.append(" msgid = ");
                sb.append(message.getMsgId());
                sb.append(" groupPFPMsgInfo = ");
                sb.append(c527780Kg9LJ);
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (IMExtensionsKt.isNonNullOrEmpty(string) && c527780Kg9LJ != null) {
                    String conversationId = message.getConversationId();
                    if (message.isSelf() && !message.isRecalled()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.L$0 = it;
                    this.label = 1;
                    if (groupPFPHelper.LJIJJ(conversationId, c527780Kg9LJ, z, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
