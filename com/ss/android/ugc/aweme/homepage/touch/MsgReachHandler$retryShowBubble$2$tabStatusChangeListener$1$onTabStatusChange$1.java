package com.ss.android.ugc.aweme.homepage.touch;

import X.AbstractC1022050cau;
import X.AbstractC1022140cb3;
import X.C1021060cZJ;
import X.C1021970cam;
import X.C1022060cav;
import X.C1022070caw;
import X.C1022080cax;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachHandler$retryShowBubble$2$tabStatusChangeListener$1$onTabStatusChange$1", f = "MsgReachHandler.kt", i = {}, l = {891, 909}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class MsgReachHandler$retryShowBubble$2$tabStatusChangeListener$1$onTabStatusChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<C1021060cZJ, DismissReason, Unit> $bubbleDismissCallback;
    public final /* synthetic */ int $id;
    public final /* synthetic */ C1021970cam $newState;
    public final /* synthetic */ AbstractC1022050cau $originResult;
    public final /* synthetic */ Channel<AbstractC1022050cau> $retryResultChannel;
    public int label;
    public final /* synthetic */ MsgReachHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MsgReachHandler$retryShowBubble$2$tabStatusChangeListener$1$onTabStatusChange$1(MsgReachHandler msgReachHandler, C1021970cam c1021970cam, int i, Function2<? super C1021060cZJ, ? super DismissReason, Unit> function2, AbstractC1022050cau abstractC1022050cau, Channel<AbstractC1022050cau> channel, Continuation<? super MsgReachHandler$retryShowBubble$2$tabStatusChangeListener$1$onTabStatusChange$1> continuation) {
        super(2, continuation);
        this.this$0 = msgReachHandler;
        this.$newState = c1021970cam;
        this.$id = i;
        this.$bubbleDismissCallback = function2;
        this.$originResult = abstractC1022050cau;
        this.$retryResultChannel = channel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MsgReachHandler$retryShowBubble$2$tabStatusChangeListener$1$onTabStatusChange$1(this.this$0, this.$newState, this.$id, this.$bubbleDismissCallback, this.$originResult, this.$retryResultChannel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String string;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            MsgReachHandler msgReachHandler = this.this$0;
            C1021970cam c1021970cam = this.$newState;
            int i2 = this.$id;
            Function2<C1021060cZJ, DismissReason, Unit> function2 = this.$bubbleDismissCallback;
            this.label = 1;
            obj = msgReachHandler.LJIJI(c1021970cam, i2, function2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AbstractC1022050cau c1022060cav = (AbstractC1022050cau) obj;
        if (c1022060cav instanceof C1022080cax) {
            ALog.d("MsgReachHandler", "retryShowBubble, retry show bubble success");
        } else {
            if (!(c1022060cav instanceof C1022060cav) && !(c1022060cav instanceof C1022070caw)) {
                throw new NoWhenBranchMatchedException();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("retryShowBubble, retry show bubble failed, result:");
            sb.append(c1022060cav.LIZ);
            sb.append(",reason: ");
            AbstractC1022140cb3 abstractC1022140cb3 = c1022060cav.LIZIZ;
            if (abstractC1022140cb3 == null || (string = abstractC1022140cb3.toString()) == null) {
                string = c1022060cav.LIZ;
            }
            sb.append(string);
            ALog.d("MsgReachHandler", StringBuilderCache.release(sb));
            AbstractC1022050cau abstractC1022050cau = this.$originResult;
            c1022060cav = new C1022060cav(abstractC1022050cau.LIZ, abstractC1022050cau.LIZIZ, c1022060cav.LIZIZ);
        }
        if (!this.$retryResultChannel.isClosedForSend()) {
            Channel<AbstractC1022050cau> channel = this.$retryResultChannel;
            this.label = 2;
            if (channel.send(c1022060cav, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            ALog.e("MsgReachHandler", "retryShowBubble, retryResultChannel is closed for send");
        }
        return Unit.INSTANCE;
    }
}
