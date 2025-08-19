package com.ss.android.ugc.aweme.im.incentive_chat.impl.fake;

import X.C1745320vPT;
import X.C560320LrX;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.ConversationUtilKt;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.incentive_chat.impl.fake.IncentiveFakeNoticeHelper$tryShowCommonNotice$1", f = "IncentiveFakeNoticeHelper.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class IncentiveFakeNoticeHelper$tryShowCommonNotice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $conversationId;
    public final /* synthetic */ Integer $noticeType;
    public final /* synthetic */ String $scene;
    public final /* synthetic */ String $text;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveFakeNoticeHelper$tryShowCommonNotice$1(String str, String str2, Integer num, String str3, Continuation<? super IncentiveFakeNoticeHelper$tryShowCommonNotice$1> continuation) {
        super(2, continuation);
        this.$conversationId = str;
        this.$text = str2;
        this.$noticeType = num;
        this.$scene = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IncentiveFakeNoticeHelper$tryShowCommonNotice$1(this.$conversationId, this.$text, this.$noticeType, this.$scene, continuation);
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
            String str = this.$conversationId;
            if (str != null && str.length() != 0 && this.$text != null && this.$noticeType != null) {
                String str2 = this.$conversationId;
                this.label = 1;
                obj = ConversationUtilKt.LIZIZ(str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                IMModuleTag iMModuleTag = IMModuleTag.MANGO_INCENTIVE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.$conversationId);
                sb.append(" notice: ");
                sb.append(this.$noticeType);
                sb.append(" is filtered by params");
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                return Unit.INSTANCE;
            }
        }
        Conversation conversation = (Conversation) obj;
        if (conversation == null) {
            return Unit.INSTANCE;
        }
        C1745320vPT.LIZ().LIZ(new C560320LrX(conversation, this.$text, this.$scene).LIZ, null);
        return Unit.INSTANCE;
    }
}
