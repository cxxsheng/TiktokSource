package com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges;

import X.C1745320vPT;
import com.bytedance.im.core.model.Message;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges.JumpToMessageMethod$handle$1$message$1", f = "JumpToMessageMethod.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class JumpToMessageMethod$handle$1$message$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Message>, Object> {
    public final /* synthetic */ String $conversationShortId;
    public final /* synthetic */ boolean $isSingleChat;
    public final /* synthetic */ String $messageUuid;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JumpToMessageMethod$handle$1$message$1(boolean z, String str, String str2, Continuation<? super JumpToMessageMethod$handle$1$message$1> continuation) {
        super(2, continuation);
        this.$isSingleChat = z;
        this.$messageUuid = str;
        this.$conversationShortId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new JumpToMessageMethod$handle$1$message$1(this.$isSingleChat, this.$messageUuid, this.$conversationShortId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Message> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$isSingleChat) {
                return C1745320vPT.LIZ().LJI(this.$messageUuid);
            }
            return C1745320vPT.LIZ().LJII(this.$conversationShortId, this.$messageUuid);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
