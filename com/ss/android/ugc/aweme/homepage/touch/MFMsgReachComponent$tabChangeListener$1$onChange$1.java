package com.ss.android.ugc.aweme.homepage.touch;

import X.AbstractC547520LSp;
import com.bytedance.memoryx.StringBuilderCache;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MFMsgReachComponent$tabChangeListener$1$onChange$1", f = "MFMsgReachComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MFMsgReachComponent$tabChangeListener$1$onChange$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $leaveTabId;
    public final /* synthetic */ String $tabId;
    public final /* synthetic */ MsgReachHandlerRecord $targetHost;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MFMsgReachComponent$tabChangeListener$1$onChange$1(MsgReachHandlerRecord msgReachHandlerRecord, String str, String str2, Continuation<? super MFMsgReachComponent$tabChangeListener$1$onChange$1> continuation) {
        super(2, continuation);
        this.$targetHost = msgReachHandlerRecord;
        this.$leaveTabId = str;
        this.$tabId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MFMsgReachComponent$tabChangeListener$1$onChange$1(this.$targetHost, this.$leaveTabId, this.$tabId, continuation);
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
            MsgReachHandlerRecord msgReachHandlerRecord = this.$targetHost;
            final String str = this.$leaveTabId;
            final String str2 = this.$tabId;
            msgReachHandlerRecord.LIZIZ(new AbstractC547520LSp(str, str2) { // from class: X.0LSq
                public final String LIZIZ;
                public final String LIZJ;

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("EnterTab { from ");
                    sb.append(this.LIZIZ);
                    sb.append(" to ");
                    sb.append(this.LIZJ);
                    sb.append(" }");
                    return StringBuilderCache.release(sb);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null);
                    Intrinsics.checkNotNullParameter(str, "fromTab");
                    Intrinsics.checkNotNullParameter(str2, "toTab");
                    this.LIZIZ = str;
                    this.LIZJ = str2;
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
