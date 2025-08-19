package com.ss.android.ugc.aweme.homepage.touch;

import X.AbstractC547520LSp;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachHandlerRecord$processFlow$2", f = "MFMsgReachComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MsgReachHandlerRecord$processFlow$2 extends SuspendLambda implements Function2<IndexedValue<? extends AbstractC547520LSp>, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ MsgReachHandlerRecord this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgReachHandlerRecord$processFlow$2(MsgReachHandlerRecord msgReachHandlerRecord, Continuation<? super MsgReachHandlerRecord$processFlow$2> continuation) {
        super(2, continuation);
        this.this$0 = msgReachHandlerRecord;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MsgReachHandlerRecord$processFlow$2 msgReachHandlerRecord$processFlow$2 = new MsgReachHandlerRecord$processFlow$2(this.this$0, continuation);
        msgReachHandlerRecord$processFlow$2.L$0 = obj;
        return msgReachHandlerRecord$processFlow$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(IndexedValue<? extends AbstractC547520LSp> indexedValue, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(indexedValue, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IndexedValue indexedValue = (IndexedValue) this.L$0;
            int index = indexedValue.getIndex();
            Object value = indexedValue.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(">>>  [");
            sb.append(index);
            sb.append("]: ");
            sb.append(this.this$0.LIZ);
            sb.append(" receive new data ");
            sb.append(value);
            sb.append("  <<<");
            ALog.e("MsgReachComponent", StringBuilderCache.release(sb));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
