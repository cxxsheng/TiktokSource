package com.ss.android.ugc.aweme.homepage.touch;

import X.C547510LSo;
import androidx.lifecycle.LifecycleCoroutineScope;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MFMsgReachComponent$followTabSwitchOff$1$1", f = "MFMsgReachComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MFMsgReachComponent$followTabSwitchOff$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MFMsgReachComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MFMsgReachComponent$followTabSwitchOff$1$1(MFMsgReachComponent mFMsgReachComponent, Continuation<? super MFMsgReachComponent$followTabSwitchOff$1$1> continuation) {
        super(2, continuation);
        this.this$0 = mFMsgReachComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MFMsgReachComponent$followTabSwitchOff$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MFMsgReachComponent$followTabSwitchOff$1$1$1", f = "MFMsgReachComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.homepage.touch.MFMsgReachComponent$followTabSwitchOff$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ MsgReachHandlerRecord $followTabHost;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MsgReachHandlerRecord msgReachHandlerRecord, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$followTabHost = msgReachHandlerRecord;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$followTabHost, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$followTabHost.LIZIZ(new C547510LSo("notice switch set off", 9));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleCoroutineScope lifecycleCoroutineScopeLLI;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MsgReachHandlerRecord msgReachHandlerRecordLIZJ = this.this$0.c.LIZJ("homepage_follow");
            if (msgReachHandlerRecordLIZJ != null && (lifecycleCoroutineScopeLLI = this.this$0.LLI()) != null) {
                lifecycleCoroutineScopeLLI.launchWhenCreated(new AnonymousClass1(msgReachHandlerRecordLIZJ, null));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
