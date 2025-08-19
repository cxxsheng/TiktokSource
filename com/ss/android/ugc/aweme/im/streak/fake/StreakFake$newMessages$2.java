package com.ss.android.ugc.aweme.im.streak.fake;

import androidx.core.view.MotionEventCompat;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.streak.fake.ext.FakeExtKt;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.fake.StreakFake$newMessages$2", f = "StreakFake.kt", i = {}, l = {40, MotionEventCompat.AXIS_GENERIC_10, MotionEventCompat.AXIS_GENERIC_16, 51}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class StreakFake$newMessages$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $cid;
    public final /* synthetic */ List<Message> $messages;
    public final /* synthetic */ String $source;
    public int label;
    public final /* synthetic */ StreakFake this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreakFake$newMessages$2(String str, StreakFake streakFake, List<Message> list, String str2, Continuation<? super StreakFake$newMessages$2> continuation) {
        super(2, continuation);
        this.$cid = str;
        this.this$0 = streakFake;
        this.$messages = list;
        this.$source = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StreakFake$newMessages$2(this.$cid, this.this$0, this.$messages, this.$source, continuation);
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
            if (i != 1) {
                if (i != 2) {
                    if (i != 3 && i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            String str = this.$cid;
            this.label = 1;
            obj = FakeExtKt.LIZIZ(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Conversation conversation = (Conversation) obj;
        if (conversation == null) {
            String str2 = this.$cid;
            String str3 = this.$source;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conversation ");
            sb.append(str2);
            sb.append(" get failed: ");
            sb.append(str3);
            String strRelease = StringBuilderCache.release(sb);
            this.label = 2;
            if (FakeExtKt.LIZ(strRelease, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        int conversationType = conversation.getConversationType();
        if (conversationType != IMEnum.ConversationType.SINGLE_CHAT && conversationType != IMEnum.ConversationType.GROUP_CHAT) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startMock filtered conversation: ");
            sb2.append(conversation.getConversationType());
            String strRelease2 = StringBuilderCache.release(sb2);
            this.label = 4;
            if (FakeExtKt.LIZ(strRelease2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            StreakFake streakFake = this.this$0;
            List<Message> list = this.$messages;
            this.label = 3;
            if (streakFake.LJ(list, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
